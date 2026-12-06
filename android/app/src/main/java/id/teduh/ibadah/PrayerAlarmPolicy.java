package id.teduh.ibadah;

final class PrayerAlarmPolicy {
    private PrayerAlarmPolicy() {}

    static boolean shouldPlayAdhan(boolean test, boolean enabled, boolean advance, boolean delayed, boolean sound) {
        if (!test && !enabled) return false;
        return !advance && !delayed && (test || sound);
    }
}
