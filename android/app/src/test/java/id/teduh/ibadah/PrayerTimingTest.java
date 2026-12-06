package id.teduh.ibadah;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;

public class PrayerTimingTest {
 private final double lat=-5.1477,lon=119.4327;
 private Date[] times(int day){return PrayerCalculator.day(lat,lon,2026,10,day,"Singapore",0);}
 private AlarmPlan.Event next(long now,boolean pre,Set<String> muted){return AlarmPlan.next(now,lat,lon,"Asia/Makassar","Singapore",0,pre,muted);}
 @Test public void fiveTimesAreChronological(){Date[] a=times(30);assertEquals(5,a.length);for(int i=1;i<5;i++)assertTrue(a[i].after(a[i-1]));}
 @Test public void reminderExactlyFiveMinutesBeforeAdhan(){long dhuhr=times(30)[1].getTime();AlarmPlan.Event pre=next(dhuhr-600000,true,Collections.emptySet());assertEquals("Zuhur",pre.name);assertTrue(pre.advance);assertEquals(300000,dhuhr-pre.at);AlarmPlan.Event adhan=next(pre.at+1000,true,Collections.emptySet());assertEquals(dhuhr,adhan.at);assertFalse(adhan.advance);}
 @Test public void afterIshaRollsToTomorrow(){long after=times(30)[4].getTime()+60000;AlarmPlan.Event e=next(after,true,Collections.emptySet());assertEquals("Subuh",e.name);assertEquals(times(31)[0].getTime()-300000,e.at);}
 @Test public void mutedPrayersAreSkipped(){long now=times(30)[1].getTime()-600000;AlarmPlan.Event e=next(now,false,new HashSet<>(Arrays.asList("dhuhr")));assertEquals("Asar",e.name);}
 @Test public void allMutedLeavesNoAlarm(){assertNull(next(times(30)[0].getTime(),true,new HashSet<>(Arrays.asList(PrayerCalculator.KEYS))));}
 @Test public void disablingAdvanceSelectsAdhanOnly(){long d=times(30)[1].getTime();AlarmPlan.Event e=next(d-600000,false,Collections.emptySet());assertFalse(e.advance);assertEquals(d,e.at);}
 @Test public void offsetMovesEveryPrayer(){Date[] a=times(30),b=PrayerCalculator.day(lat,lon,2026,10,30,"Singapore",3);for(int i=0;i<5;i++)assertEquals(180000,b[i].getTime()-a[i].getTime());}
 @Test public void deviceTimezoneDoesNotChangeRemoteSchedule(){TimeZone before=TimeZone.getDefault();try{long now=times(30)[1].getTime()-600000;TimeZone.setDefault(TimeZone.getTimeZone("America/New_York"));long a=next(now,true,Collections.emptySet()).at;TimeZone.setDefault(TimeZone.getTimeZone("Asia/Tokyo"));assertEquals(a,next(now,true,Collections.emptySet()).at);}finally{TimeZone.setDefault(before);}}
 @Test public void midnightUsesLocationDate(){Calendar c=Calendar.getInstance(TimeZone.getTimeZone("Asia/Makassar"));c.clear();c.set(2026,9,31,0,1,0);AlarmPlan.Event e=next(c.getTimeInMillis(),true,Collections.emptySet());assertEquals(times(31)[0].getTime()-300000,e.at);}
 @Test public void knownMakassarFixture(){Calendar c=Calendar.getInstance(TimeZone.getTimeZone("Asia/Makassar"));c.setTime(times(30)[1]);assertEquals(11,c.get(Calendar.HOUR_OF_DAY));assertEquals(47,c.get(Calendar.MINUTE));}
 @Test public void missingOfficialDataNeverSchedulesAnEstimatedAlarm(){assertNull(AlarmPlan.next(System.currentTimeMillis(),"Asia/Makassar",true,Collections.emptySet(),day->new Date[5]));}
 @Test public void officialProviderIsUsedWithoutOffset(){long now=1793331000000L;Date official=new Date(now+600000L);AlarmPlan.Event e=AlarmPlan.next(now,"Asia/Makassar",true,Collections.emptySet(),day->new Date[]{null,official,null,null,null});assertEquals(official.getTime()-300000L,e.at);assertEquals("Zuhur",e.name);}
}
