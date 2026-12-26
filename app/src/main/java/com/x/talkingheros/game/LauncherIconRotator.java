package com.x.talkingheros.game;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.BatteryManager;
import android.util.Log;

/**
 * Rotates the launcher app icon across the default dual-hero icon (index 0 on fresh install)
 * and the 5 crazy Arjan Dhillon icons (indices 1..5) each time the device is connected to power.
 */
public final class LauncherIconRotator {

    private static final String TAG = "LauncherIconRotator";
    private static final int JOB_ID_WAIT_CHARGE = 9001;

    private static final String[] ALIASES = {
            "com.x.talkingheros.MainAliasDefault",
            "com.x.talkingheros.MainAliasCrazy1",
            "com.x.talkingheros.MainAliasCrazy2",
            "com.x.talkingheros.MainAliasCrazy3",
            "com.x.talkingheros.MainAliasCrazy4",
            "com.x.talkingheros.MainAliasCrazy5"
    };

    private static volatile boolean foregroundActive = false;

    private LauncherIconRotator() {}

    public static void setForegroundActive(boolean active) {
        foregroundActive = active;
    }

    public static boolean isChargingNow(Context context) {
        try {
            IntentFilter ifilter = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
            Intent status = context.getApplicationContext().registerReceiver(null, ifilter);
            if (status == null) return false;
            int plugged = status.getIntExtra(BatteryManager.EXTRA_PLUGGED, 0);
            int batStatus = status.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
            return plugged != 0
                    || batStatus == BatteryManager.BATTERY_STATUS_CHARGING
                    || batStatus == BatteryManager.BATTERY_STATUS_FULL;
        } catch (Throwable t) {
            return false;
        }
    }

    public static synchronized void syncAndSchedule(Context context) {
        Context app = context.getApplicationContext();
        GamePreferences prefs = new GamePreferences(app);
        boolean charging = isChargingNow(app);
        if (charging) {
            if (!prefs.wasChargingConnected()) {
                prefs.setWasChargingConnected(true);
                int target = nextCrazyIndex(prefs.getLauncherIconIndex());
                if (foregroundActive) {
                    prefs.setPendingLauncherIconIndex(target);
                } else {
                    applyAlias(app, prefs, target);
                }
            }
        } else {
            prefs.setWasChargingConnected(false);
            scheduleChargeJob(app);
        }
    }

    public static synchronized void onPowerConnected(Context context) {
        Context app = context.getApplicationContext();
        GamePreferences prefs = new GamePreferences(app);
        if (!prefs.wasChargingConnected()) {
            prefs.setWasChargingConnected(true);
            int target = nextCrazyIndex(prefs.getLauncherIconIndex());
            if (foregroundActive) {
                prefs.setPendingLauncherIconIndex(target);
            } else {
                applyAlias(app, prefs, target);
            }
        }
    }

    public static synchronized void onPowerDisconnected(Context context) {
        Context app = context.getApplicationContext();
        GamePreferences prefs = new GamePreferences(app);
        prefs.setWasChargingConnected(false);
        scheduleChargeJob(app);
    }

    public static synchronized void applyPendingWhenBackgrounded(Context context) {
        Context app = context.getApplicationContext();
        GamePreferences prefs = new GamePreferences(app);
        int pending = prefs.getPendingLauncherIconIndex();
        if (pending >= 0 && pending < ALIASES.length) {
            prefs.setPendingLauncherIconIndex(-1);
            applyAlias(app, prefs, pending);
        }
        if (!isChargingNow(app)) {
            prefs.setWasChargingConnected(false);
            scheduleChargeJob(app);
        }
    }

    public static void onChargeJobTriggered(Context context) {
        Context app = context.getApplicationContext();
        if (!isChargingNow(app)) {
            new GamePreferences(app).setWasChargingConnected(false);
            scheduleChargeJob(app);
            return;
        }
        onPowerConnected(app);
    }

    private static int nextCrazyIndex(int current) {
        if (current <= 0 || current >= ALIASES.length - 1) {
            return 1;
        }
        return current + 1;
    }

    private static void applyAlias(Context app, GamePreferences prefs, int targetIndex) {
        if (targetIndex < 0 || targetIndex >= ALIASES.length) return;
        PackageManager pm = app.getPackageManager();
        String pkg = app.getPackageName();
        try {
            // Enable target FIRST so launcher always sees at least one active MAIN/LAUNCHER component
            pm.setComponentEnabledSetting(
                    new ComponentName(pkg, ALIASES[targetIndex]),
                    PackageManager.COMPONENT_ENABLED_STATE_ENABLED,
                    PackageManager.DONT_KILL_APP
            );
            for (int i = 0; i < ALIASES.length; i++) {
                if (i == targetIndex) continue;
                pm.setComponentEnabledSetting(
                        new ComponentName(pkg, ALIASES[i]),
                        PackageManager.COMPONENT_ENABLED_STATE_DISABLED,
                        PackageManager.DONT_KILL_APP
                );
            }
            prefs.setLauncherIconIndex(targetIndex);
            prefs.setPendingLauncherIconIndex(-1);
        } catch (Throwable t) {
            Log.w(TAG, "Launcher alias update skipped: " + t.getMessage());
        }
    }

    private static void scheduleChargeJob(Context app) {
        try {
            JobScheduler js = (JobScheduler) app.getSystemService(Context.JOB_SCHEDULER_SERVICE);
            if (js == null) return;
            if (js.getPendingJob(JOB_ID_WAIT_CHARGE) != null) return;
            JobInfo info = new JobInfo.Builder(
                    JOB_ID_WAIT_CHARGE,
                    new ComponentName(app, ChargingIconJobService.class))
                    .setRequiresCharging(true)
                    .setMinimumLatency(1_500L)
                    .build();
            js.schedule(info);
        } catch (Throwable ignored) {
        }
    }
}
