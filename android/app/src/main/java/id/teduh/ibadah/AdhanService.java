package id.teduh.ibadah;

import android.app.*;
import android.content.*;
import android.media.*;
import android.os.*;
import androidx.core.app.NotificationCompat;

public class AdhanService extends Service {
    private MediaPlayer player;private AudioManager audio;private AudioFocusRequest focus;private AudioManager.OnAudioFocusChangeListener listener;
    private String prayerName;
    @Override public IBinder onBind(Intent i){return null;}
    @Override public int onStartCommand(Intent i,int flags,int id){
        if(i==null||"STOP".equals(i.getAction())){stopSelf();return START_NOT_STICKY;}
        PrayerScheduler.channels(this);String name=i.getStringExtra("name");prayerName=name;
        Intent stop=new Intent(this,AdhanService.class).setAction("STOP");PendingIntent sp=PendingIntent.getService(this,33,stop,PendingIntent.FLAG_UPDATE_CURRENT|PendingIntent.FLAG_IMMUTABLE);
        Notification notification=new NotificationCompat.Builder(this,PrayerScheduler.ADHAN_CHANNEL).setSmallIcon(R.drawable.ic_stat_teduh).setContentTitle("Waktunya salat "+name).setContentText("Ambil jeda. Adzan sedang diputar.").setContentIntent(PrayerScheduler.open(this)).addAction(R.drawable.ic_stat_teduh,"Hentikan adzan",sp).setOngoing(true).setCategory(NotificationCompat.CATEGORY_ALARM).setVisibility(NotificationCompat.VISIBILITY_PUBLIC).build();
        startForeground(403,notification);
        try{
            if(player!=null){player.release();player=null;}
            audio=(AudioManager)getSystemService(AUDIO_SERVICE);listener=change->{if(change==AudioManager.AUDIOFOCUS_LOSS||change==AudioManager.AUDIOFOCUS_LOSS_TRANSIENT)stopSelf();};
            AudioAttributes attrs=new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_ALARM).setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build();
            int granted;if(Build.VERSION.SDK_INT>=26){focus=new AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT).setAudioAttributes(attrs).setOnAudioFocusChangeListener(listener).build();granted=audio.requestAudioFocus(focus);}else granted=audio.requestAudioFocus(listener,AudioManager.STREAM_ALARM,AudioManager.AUDIOFOCUS_GAIN_TRANSIENT);
            if(granted!=AudioManager.AUDIOFOCUS_REQUEST_GRANTED){PrayerScheduler.notifyPlaybackFailure(this,name);stopSelf();return START_NOT_STICKY;}
            player=new MediaPlayer();player.setAudioAttributes(attrs);android.content.res.AssetFileDescriptor fd=getResources().openRawResourceFd(R.raw.adhan);player.setDataSource(fd.getFileDescriptor(),fd.getStartOffset(),fd.getLength());fd.close();player.setWakeMode(this,PowerManager.PARTIAL_WAKE_LOCK);player.setOnCompletionListener(p->stopSelf());player.setOnErrorListener((p,w,e)->{PrayerScheduler.notifyPlaybackFailure(this,name);stopSelf();return true;});player.prepare();player.start();
        }catch(Exception e){android.util.Log.e("Teduh","Cannot play adhan",e);PrayerScheduler.notifyPlaybackFailure(this,name);stopSelf();}
        return START_NOT_STICKY;
    }
    @Override public void onDestroy(){if(player!=null){player.release();player=null;}if(audio!=null){if(Build.VERSION.SDK_INT>=26&&focus!=null)audio.abandonAudioFocusRequest(focus);else if(listener!=null)audio.abandonAudioFocus(listener);}stopForeground(true);super.onDestroy();}
}
