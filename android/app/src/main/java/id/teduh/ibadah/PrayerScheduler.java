package id.teduh.ibadah;

import android.app.*;
import android.content.*;
import android.os.Build;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import org.json.*;
import java.util.*;

public final class PrayerScheduler {
    static final String PREF="teduh_native", ACTION="id.teduh.ibadah.PRAYER_ALARM", REMINDER_CHANNEL="teduh_reminder_v2", ADHAN_CHANNEL="teduh_adhan_v2";
    static android.content.SharedPreferences prefs(Context c){return c.getSharedPreferences(PREF,Context.MODE_PRIVATE);}
    static JSONObject config(Context c){try{return new JSONObject(prefs(c).getString("config","{}"));}catch(Exception e){return new JSONObject();}}
    static boolean exact(Context c){return Build.VERSION.SDK_INT<31||((AlarmManager)c.getSystemService(Context.ALARM_SERVICE)).canScheduleExactAlarms();}
    static boolean canNotify(Context c){return NotificationManagerCompat.from(c).areNotificationsEnabled();}
    static void channels(Context c){if(Build.VERSION.SDK_INT>=26){NotificationManager nm=c.getSystemService(NotificationManager.class);NotificationChannel pre=new NotificationChannel(REMINDER_CHANNEL,"Bersiap salat · 5 menit",NotificationManager.IMPORTANCE_HIGH);pre.setDescription("Pengingat lembut sebelum waktu salat");pre.enableVibration(true);pre.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);nm.createNotificationChannel(pre);NotificationChannel azan=new NotificationChannel(ADHAN_CHANNEL,"Waktu salat & adzan",NotificationManager.IMPORTANCE_HIGH);azan.setSound(null,null);azan.setDescription("Adzan diputar melalui volume alarm; hentikan dari notifikasi");azan.setLockscreenVisibility(Notification.VISIBILITY_PUBLIC);nm.createNotificationChannel(azan);}}
    static PendingIntent alarmIntent(Context c,int id,String name,boolean advance,long at,boolean test){Intent i=new Intent(c,PrayerReceiver.class).setAction(ACTION).putExtra("name",name).putExtra("advance",advance).putExtra("at",at).putExtra("test",test);return PendingIntent.getBroadcast(c,id,i,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
    static void setAlarm(Context c,int id,String name,boolean advance,long at,boolean test){AlarmManager a=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);PendingIntent p=alarmIntent(c,id,name,advance,at,test);if(exact(c)){if(advance)a.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP,at,p);else a.setAlarmClock(new AlarmManager.AlarmClockInfo(at,open(c)),p);}}
    static synchronized void schedule(Context c){
        AlarmManager a=(AlarmManager)c.getSystemService(Context.ALARM_SERVICE);
        a.cancel(alarmIntent(c,301,"",false,0,false));
        prefs(c).edit().remove("nextAt").remove("nextName").apply();
        JSONObject p=config(c);if(!p.optBoolean("enabled",false)||!exact(c))return;
        Set<String> muted=new HashSet<>();JSONArray arr=p.optJSONArray("muted");if(arr!=null)for(int i=0;i<arr.length();i++)muted.add(arr.optString(i));
        try {
            AlarmPlan.Event e=p.optString("regionId", "").isEmpty()?AlarmPlan.next(System.currentTimeMillis()+1000,p.optDouble("lat"),p.optDouble("lon"),p.optString("zone","Asia/Jakarta"),p.optString("method","Singapore"),p.optInt("offset",0),p.optBoolean("advance",true),muted):AlarmPlan.next(System.currentTimeMillis()+1000,p.optString("zone"),p.optBoolean("advance",true),muted,day->OfficialSchedules.day(c,p.optString("regionId"),p.optString("zone"),day));
            if(e!=null){setAlarm(c,301,e.name,e.advance,e.at,false);prefs(c).edit().putLong("nextAt",e.at).putString("nextName",(e.advance?"5 menit sebelum ":"")+e.name).apply();}
        } catch(Exception e){Log.e("Teduh","Calculation unavailable",e);}
    }

    static PendingIntent open(Context c){return PendingIntent.getActivity(c,0,new Intent(c,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);}
    static void notifyPrayer(Context c,String name,boolean advance,boolean delayed){channels(c);if(!canNotify(c))return;String title=advance?"5 menit menuju "+name:"Waktunya salat "+name;String body=advance?"Ambil jeda, siapkan wudu. Teduh menemanimu.":delayed?"Pengingat tertunda oleh perangkat. Jadwal berikutnya sudah diperbarui.":"Mari ambil jeda untuk menghadap-Nya.";NotificationCompat.Builder b=new NotificationCompat.Builder(c,advance?REMINDER_CHANNEL:ADHAN_CHANNEL).setSmallIcon(R.drawable.ic_stat_teduh).setContentTitle(title).setContentText(body).setContentIntent(open(c)).setAutoCancel(true).setPriority(NotificationCompat.PRIORITY_HIGH);try{NotificationManagerCompat.from(c).notify(advance?401:402,b.build());}catch(SecurityException ignored){}}
    static void notifyPlaybackFailure(Context c,String name){channels(c);if(!canNotify(c))return;NotificationCompat.Builder b=new NotificationCompat.Builder(c,ADHAN_CHANNEL).setSmallIcon(R.drawable.ic_stat_teduh).setContentTitle("Waktunya salat "+name).setContentText("Adzan tidak dapat diputar. Periksa volume alarm dan mode Jangan Ganggu.").setContentIntent(open(c)).setAutoCancel(true).setPriority(NotificationCompat.PRIORITY_HIGH);try{NotificationManagerCompat.from(c).notify(402,b.build());}catch(SecurityException ignored){}}
}
