package id.teduh.ibadah;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.GeomagneticField;
import android.view.Surface;
import android.view.WindowManager;
import com.getcapacitor.JSObject;
import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.annotation.CapacitorPlugin;

/** Supplies a display-rotation aware, declination-corrected heading to the WebView. */
@CapacitorPlugin(name = "TeduhCompass")
public class TeduhCompassPlugin extends Plugin implements SensorEventListener {
    private SensorManager sensors;
    private Sensor rotationVector;
    private boolean listening;
    private float declination;

    @Override public void load() {
        sensors = (SensorManager) getContext().getSystemService(Context.SENSOR_SERVICE);
        rotationVector = sensors == null ? null : sensors.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR);
    }

    @PluginMethod public void start(PluginCall call) {
        if (sensors == null || rotationVector == null) {
            call.reject("Sensor kompas tidak tersedia");
            return;
        }
        double lat = call.getDouble("lat", 0d), lon = call.getDouble("lon", 0d), altitude = call.getDouble("altitude", 0d);
        if (!Double.isFinite(lat) || !Double.isFinite(lon) || Math.abs(lat) > 90d || Math.abs(lon) > 180d) {
            call.reject("Koordinat tidak valid");
            return;
        }
        declination = new GeomagneticField((float) lat, (float) lon, (float) altitude, System.currentTimeMillis()).getDeclination();
        if (!listening) {
            if (!sensors.registerListener(this, rotationVector, SensorManager.SENSOR_DELAY_GAME)) {
                call.reject("Sensor kompas tidak dapat dimulai");
                return;
            }
            listening = true;
        }
        JSObject result = new JSObject();
        result.put("available", true);
        result.put("declination", declination);
        call.resolve(result);
    }

    @PluginMethod public void stop(PluginCall call) {
        stopListening();
        call.resolve();
    }

    @Override public void handleOnDestroy() {
        stopListening();
        super.handleOnDestroy();
    }

    private void stopListening() {
        if (listening && sensors != null) sensors.unregisterListener(this);
        listening = false;
    }

    @Override public void onSensorChanged(SensorEvent event) {
        if (event.sensor.getType() != Sensor.TYPE_ROTATION_VECTOR) return;
        float[] rotation = new float[9];
        SensorManager.getRotationMatrixFromVector(rotation, event.values);
        float[] adjusted = new float[9];
        int displayRotation = ((WindowManager) getActivity().getSystemService(Context.WINDOW_SERVICE)).getDefaultDisplay().getRotation();
        if (displayRotation == Surface.ROTATION_90) SensorManager.remapCoordinateSystem(rotation, SensorManager.AXIS_Y, SensorManager.AXIS_MINUS_X, adjusted);
        else if (displayRotation == Surface.ROTATION_180) SensorManager.remapCoordinateSystem(rotation, SensorManager.AXIS_MINUS_X, SensorManager.AXIS_MINUS_Y, adjusted);
        else if (displayRotation == Surface.ROTATION_270) SensorManager.remapCoordinateSystem(rotation, SensorManager.AXIS_MINUS_Y, SensorManager.AXIS_X, adjusted);
        else adjusted = rotation;
        float[] values = new float[3];
        SensorManager.getOrientation(adjusted, values);
        float heading = CompassMath.normalize((float) Math.toDegrees(values[0]) + declination);
        boolean tilted = Math.abs(Math.toDegrees(values[1])) > 45d || Math.abs(Math.toDegrees(values[2])) > 45d;
        JSObject data = new JSObject();
        data.put("heading", heading);
        data.put("accuracy", event.accuracy);
        data.put("tilted", tilted);
        notifyListeners("headingChange", data);
    }

    @Override public void onAccuracyChanged(Sensor sensor, int accuracy) {}
}
