package id.teduh.ibadah;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;
public class MainActivity extends BridgeActivity {
    @Override public void onCreate(Bundle state){registerPlugin(TeduhAlarmPlugin.class);registerPlugin(TeduhCompassPlugin.class);registerPlugin(TeduhSupportPlugin.class);super.onCreate(state);PrayerScheduler.channels(this);PrayerScheduler.schedule(this);}
}
