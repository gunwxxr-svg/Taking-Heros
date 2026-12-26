package com.x.talkingheros;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

import androidx.core.content.ContextCompat;

import com.x.talkingheros.game.LauncherIconRotator;

/**
 * Keeps dynamic charging listeners active across app foreground/background states
 * so launcher icon rotation stays responsive on unplug/plug cycles.
 */
public final class TalkingHerosApp extends Application {

    private final BroadcastReceiver powerReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            if (intent == null) return;
            String action = intent.getAction();
            if (Intent.ACTION_POWER_CONNECTED.equals(action)) {
                LauncherIconRotator.onPowerConnected(context);
            } else if (Intent.ACTION_POWER_DISCONNECTED.equals(action)) {
                LauncherIconRotator.onPowerDisconnected(context);
            }
        }
    };

    @Override
    public void onCreate() {
        super.onCreate();
        IntentFilter filter = new IntentFilter();
        filter.addAction(Intent.ACTION_POWER_CONNECTED);
        filter.addAction(Intent.ACTION_POWER_DISCONNECTED);
        ContextCompat.registerReceiver(this, powerReceiver, filter, ContextCompat.RECEIVER_EXPORTED);
        LauncherIconRotator.syncAndSchedule(this);
    }
}
