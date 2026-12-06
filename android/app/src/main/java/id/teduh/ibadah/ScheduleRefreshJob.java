package id.teduh.ibadah;
import android.app.job.*;
import android.content.*;
import android.os.PersistableBundle;
import org.json.JSONObject;
import java.util.concurrent.*;

public class ScheduleRefreshJob extends JobService {
 private final ExecutorService executor=Executors.newSingleThreadExecutor();
 static void install(Context c,String region){JobScheduler js=(JobScheduler)c.getSystemService(JOB_SCHEDULER_SERVICE);if(region.isEmpty()){js.cancel(707);return;}JobInfo old=js.getPendingJob(707);if(old!=null&&region.equals(old.getExtras().getString("region")))return;PersistableBundle extras=new PersistableBundle();extras.putString("region",region);js.schedule(new JobInfo.Builder(707,new ComponentName(c,ScheduleRefreshJob.class)).setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY).setPeriodic(24*60*60*1000L).setPersisted(true).setExtras(extras).build());}
 @Override public boolean onStartJob(JobParameters params){executor.execute(()->{JSONObject p=PrayerScheduler.config(this);boolean ok=OfficialSchedules.refresh(this,p.optString("regionId"),p.optString("zone","Asia/Jakarta"));PrayerScheduler.schedule(this);jobFinished(params,!ok);});return true;}
 @Override public boolean onStopJob(JobParameters params){return true;}
 @Override public void onDestroy(){executor.shutdown();super.onDestroy();}
}
