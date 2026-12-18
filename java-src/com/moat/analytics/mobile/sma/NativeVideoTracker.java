package com.moat.analytics.mobile.sma;

import android.app.Activity;
import android.media.MediaPlayer;
import android.support.annotation.UiThread;
import android.view.View;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@UiThread
public interface NativeVideoTracker {
    void changeTargetView(View view);

    void dispatchEvent(MoatAdEvent moatAdEvent);

    @Deprecated
    void setActivity(Activity activity);

    void setPlayerVolume(Double d);

    void stopTracking();

    boolean trackVideoAd(Map<String, String> map, MediaPlayer mediaPlayer, View view);
}
