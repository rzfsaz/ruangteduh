package id.teduh.ibadah;
import java.util.*;

/** Pure event selection shared by the Android scheduler and unit tests. */
public final class AlarmPlan {
 public static final class Event {public final long at;public final String name;public final boolean advance;Event(long at,String name,boolean advance){this.at=at;this.name=name;this.advance=advance;}}
 public interface DayProvider { Date[] times(Calendar day); }
 public static Event next(long now,double lat,double lon,String zone,String method,int offset,boolean advance,Set<String> muted){
  return next(now,zone,advance,muted,day->PrayerCalculator.day(lat,lon,day,method,offset));
 }
 public static Event next(long now,String zone,boolean advance,Set<String> muted,DayProvider provider){
  Event best=null;Calendar day=Calendar.getInstance(TimeZone.getTimeZone(zone));day.setTimeInMillis(now);
  for(int d=0;d<3;d++){Date[] times=provider.times(day);for(int k=0;k<5;k++){if(muted.contains(PrayerCalculator.KEYS[k])||times[k]==null)continue;long at=times[k].getTime();if(at>now&&(best==null||at<best.at))best=new Event(at,PrayerCalculator.NAMES[k],false);long before=at-300000;if(advance&&before>now&&(best==null||before<best.at))best=new Event(before,PrayerCalculator.NAMES[k],true);}day.add(Calendar.DAY_OF_MONTH,1);}
  return best;
 }
}
