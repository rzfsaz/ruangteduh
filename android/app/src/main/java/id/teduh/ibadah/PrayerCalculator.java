package id.teduh.ibadah;

import com.batoulapps.adhan.*;
import com.batoulapps.adhan.data.DateComponents;
import java.util.*;

public final class PrayerCalculator {
    public static final String[] KEYS={"fajr","dhuhr","asr","maghrib","isha"};
    public static final String[] NAMES={"Subuh","Zuhur","Asar","Maghrib","Isya"};
    public static Date[] day(double lat,double lon,int y,int m,int d,String method,int offset) {
        CalculationMethod cm = "MuslimWorldLeague".equals(method)?CalculationMethod.MUSLIM_WORLD_LEAGUE:"NorthAmerica".equals(method)?CalculationMethod.NORTH_AMERICA:CalculationMethod.SINGAPORE;
        CalculationParameters p=cm.getParameters();
        p.madhab=Madhab.SHAFI;
        p.highLatitudeRule=Math.abs(lat)>48?HighLatitudeRule.SEVENTH_OF_THE_NIGHT:HighLatitudeRule.MIDDLE_OF_THE_NIGHT;
        p.adjustments=new PrayerAdjustments(offset,0,offset,offset,offset,offset);
        PrayerTimes t=new PrayerTimes(new Coordinates(lat,lon),new DateComponents(y,m,d),p);
        Date[] values=new Date[]{t.fajr,t.dhuhr,t.asr,t.maghrib,t.isha};
        // adhan-java retains Calendar's construction milliseconds; normalize to the displayed minute.
        for(int i=0;i<values.length;i++)if(values[i]!=null)values[i]=new Date(Math.floorDiv(values[i].getTime(),60000L)*60000L);
        return values;
    }
    public static Date[] day(double lat,double lon,Calendar c,String method,int offset){return day(lat,lon,c.get(Calendar.YEAR),c.get(Calendar.MONTH)+1,c.get(Calendar.DAY_OF_MONTH),method,offset);}
}
