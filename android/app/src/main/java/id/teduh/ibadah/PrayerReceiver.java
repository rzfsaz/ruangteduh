package id.teduh.ibadah;
import android.content.*;
import android.os.Build;
import android.util.Log;

public class PrayerReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c,Intent i){
        if(!PrayerScheduler.ACTION.equals(i.getAction())){PrayerScheduler.schedule(c);return;}
        boolean test=i.getBooleanExtra("test",false),advance=i.getBooleanExtra("advance",false);String name=i.getStringExtra("name");long at=i.getLongExtra("at",0);
        PrayerScheduler.schedule(c);
        if(!test&&!PrayerScheduler.config(c).optBoolean("enabled",false))return;
        boolean delayed=System.currentTimeMillis()-at>300000;
        if(!PrayerAlarmPolicy.shouldPlayAdhan(test,true,advance,delayed,PrayerScheduler.config(c).optBoolean("sound",true))){PrayerScheduler.notifyPrayer(c,name,advance,delayed);return;}
        Intent service=new Intent(c,AdhanService.class).putExtra("name",name);
        try{if(Build.VERSION.SDK_INT>=26)c.startForegroundService(service);else c.startService(service);}catch(Exception e){Log.e("Teduh","Audio service unavailable",e);PrayerScheduler.notifyPlaybackFailure(c,name);}
    }
}
