package id.teduh.ibadah;

import org.junit.Test;
import static org.junit.Assert.*;

public class PrayerAlarmPolicyTest {
    @Test public void adhanDoesNotDependOnNotificationPermission() {
        assertTrue(PrayerAlarmPolicy.shouldPlayAdhan(false, true, false, false, true));
    }

    @Test public void testAdhanCanPlayWhenRemindersAreDisabled() {
        assertTrue(PrayerAlarmPolicy.shouldPlayAdhan(true, false, false, false, false));
    }

    @Test public void advanceAndLateAlarmsDoNotStartAdhan() {
        assertFalse(PrayerAlarmPolicy.shouldPlayAdhan(false, true, true, false, true));
        assertFalse(PrayerAlarmPolicy.shouldPlayAdhan(false, true, false, true, true));
    }

    @Test public void disabledOrMutedAdhanDoesNotStart() {
        assertFalse(PrayerAlarmPolicy.shouldPlayAdhan(false, false, false, false, true));
        assertFalse(PrayerAlarmPolicy.shouldPlayAdhan(false, true, false, false, false));
    }
}
