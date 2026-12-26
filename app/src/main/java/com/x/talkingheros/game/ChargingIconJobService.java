package com.x.talkingheros.game;

import android.app.job.JobParameters;
import android.app.job.JobService;

/**
 * Fires via Android JobScheduler when the phone is connected to a charger while backgrounded.
 */
public final class ChargingIconJobService extends JobService {

    @Override
    public boolean onStartJob(JobParameters params) {
        LauncherIconRotator.onChargeJobTriggered(getApplicationContext());
        return false;
    }

    @Override
    public boolean onStopJob(JobParameters params) {
        return false;
    }
}
