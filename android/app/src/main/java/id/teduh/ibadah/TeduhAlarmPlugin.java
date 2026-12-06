package id.teduh.ibadah;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import com.getcapacitor.*;
import com.getcapacitor.annotation.CapacitorPlugin;
import java.util.*;
import java.util.concurrent.*;
import android.location.Address;
import android.location.Geocoder;

@CapacitorPlugin(name="TeduhAlarm")
public class TeduhAlarmPlugin extends Plugin {
    private final ExecutorService executor=Executors.newFixedThreadPool(2);
    private JSObject currentStatus(){JSObject s=new JSObject();s.put("exact",PrayerScheduler.exact(getContext()));s.put("notifications",PrayerScheduler.canNotify(getContext()));s.put("nextAt",PrayerScheduler.prefs(getContext()).getLong("nextAt",0));s.put("nextName",PrayerScheduler.prefs(getContext()).getString("nextName",""));return s;}
    @PluginMethod public void status(PluginCall call){call.resolve(currentStatus());}
    @PluginMethod public void configure(PluginCall call){try{double lat=call.getDouble("lat",0.0),lon=call.getDouble("lon",0.0);if(!Double.isFinite(lat)||!Double.isFinite(lon)||Math.abs(lat)>90||Math.abs(lon)>180){call.reject("Invalid coordinates");return;}PrayerScheduler.prefs(getContext()).edit().putString("config",call.getData().toString()).apply();PrayerScheduler.schedule(getContext());ScheduleRefreshJob.install(getContext(),call.getString("regionId",""));if(!call.getBoolean("enabled",false)||!call.getBoolean("sound",true))getContext().stopService(new Intent(getContext(),AdhanService.class));call.resolve(currentStatus());}catch(Exception e){call.reject("Cannot save schedule",e);}}
    @PluginMethod public void requestExact(PluginCall call){if(Build.VERSION.SDK_INT>=31&&!PrayerScheduler.exact(getContext())){getActivity().startActivity(new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM,Uri.parse("package:"+getContext().getPackageName())));}call.resolve(currentStatus());}
    @PluginMethod public void test(PluginCall call){if(!PrayerScheduler.exact(getContext())){call.reject("Izinkan alarm tepat waktu terlebih dahulu");return;}boolean sound=call.getBoolean("sound",false);long at=System.currentTimeMillis()+(sound?15000:10000);PrayerScheduler.setAlarm(getContext(),sound?303:302,"Percobaan",!sound,at,true);call.resolve();}
    @PluginMethod public void stop(PluginCall call){getContext().stopService(new Intent(getContext(),AdhanService.class));call.resolve();}
    @PluginMethod public void calculate(PluginCall call){try{String[] d=call.getString("date").split("-");Date[] times;String region=call.getString("regionId","");if(!region.isEmpty()){Calendar date=Calendar.getInstance(TimeZone.getTimeZone(call.getString("zone","Asia/Jakarta")));date.clear();date.set(Integer.parseInt(d[0]),Integer.parseInt(d[1])-1,Integer.parseInt(d[2]),12,0);times=OfficialSchedules.day(getContext(),region,call.getString("zone","Asia/Jakarta"),date);}else times=PrayerCalculator.day(call.getDouble("lat",0.0),call.getDouble("lon",0.0),Integer.parseInt(d[0]),Integer.parseInt(d[1]),Integer.parseInt(d[2]),call.getString("method","Singapore"),call.getInt("offset",0));JSArray a=new JSArray();for(Date t:times)a.put(t==null?0:t.getTime());JSObject r=new JSObject();r.put("times",a);call.resolve(r);}catch(Exception e){call.reject("Calculation unavailable",e);}}
    @PluginMethod public void refreshOfficial(PluginCall call){executor.execute(()->{boolean ok=OfficialSchedules.refresh(getContext(),call.getString("regionId",""),call.getString("zone","Asia/Jakarta"));PrayerScheduler.schedule(getContext());JSObject r=new JSObject();r.put("updated",ok);call.resolve(r);});}
    @PluginMethod public void reverseLocation(PluginCall call){executor.execute(()->{try{Geocoder geo=new Geocoder(getContext(),new Locale("id","ID"));List<Address> list=geo.getFromLocation(call.getDouble("lat",0.0),call.getDouble("lon",0.0),1);if(list==null||list.isEmpty()){call.reject("Daerah belum ditemukan");return;}Address a=list.get(0);JSObject r=new JSObject();r.put("district",a.getSubLocality()==null?"":a.getSubLocality());r.put("locality",a.getLocality()==null?"":a.getLocality());r.put("city",a.getSubAdminArea()==null?"":a.getSubAdminArea());r.put("province",a.getAdminArea()==null?"":a.getAdminArea());r.put("country",a.getCountryCode()==null?"":a.getCountryCode());call.resolve(r);}catch(Exception e){call.reject("Nama daerah belum tersedia",e);}});}
}
