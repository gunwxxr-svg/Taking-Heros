package com.adcolony.sdk;

import android.app.Activity;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import com.integralads.avid.library.adcolony.session.AvidManagedVideoAdSession;
import com.integralads.avid.library.adcolony.video.AvidVideoPlaybackListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class k extends ContentObserver {
    private AudioManager a;
    private AdColonyInterstitial b;

    public static AvidVideoPlaybackListener safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682(AvidManagedVideoAdSession p0) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidVideoPlaybackListener()Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;");
        if (!DexBridge.isSDKEnabled("com.integralads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidVideoPlaybackListener()Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;");
        AvidVideoPlaybackListener avidVideoPlaybackListener = p0.getAvidVideoPlaybackListener();
        startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/session/AvidManagedVideoAdSession;->getAvidVideoPlaybackListener()Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;");
        return avidVideoPlaybackListener;
    }

    public static void safedk_AvidVideoPlaybackListener_recordAdVolumeChangeEvent_f393dd60dbeeb56ba33f11ed06219e3a(AvidVideoPlaybackListener p0, Integer p1) {
        Logger.d("IntegralAdScience|SafeDK: Call> Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVolumeChangeEvent(Ljava/lang/Integer;)V");
        if (DexBridge.isSDKEnabled("com.integralads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.integralads", "Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVolumeChangeEvent(Ljava/lang/Integer;)V");
            p0.recordAdVolumeChangeEvent(p1);
            startTimeStats.stopMeasure("Lcom/integralads/avid/library/adcolony/video/AvidVideoPlaybackListener;->recordAdVolumeChangeEvent(Ljava/lang/Integer;)V");
        }
    }

    public k(Handler handler, AdColonyInterstitial adColonyInterstitial) {
        super(handler);
        Activity activityC = a.c();
        if (activityC != null) {
            this.a = (AudioManager) activityC.getSystemService("audio");
            this.b = adColonyInterstitial;
            activityC.getApplicationContext().getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
        }
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean selfChange) {
        if (this.a != null && this.b != null && this.b.d() != null) {
            double streamVolume = (this.a.getStreamVolume(3) / 15.0f) * 100.0f;
            int i = (int) streamVolume;
            if (this.b.g() && this.b.h().e() != null && !this.b.i()) {
                safedk_AvidVideoPlaybackListener_recordAdVolumeChangeEvent_f393dd60dbeeb56ba33f11ed06219e3a(safedk_AvidManagedVideoAdSession_getAvidVideoPlaybackListener_5d29f8cc55cfb79646bad317f6bc5682(this.b.h().e()), Integer.valueOf(i));
                this.b.h().a("volume_change");
            }
            JSONObject jSONObjectA = y.a();
            y.a(jSONObjectA, "audio_percentage", streamVolume);
            y.a(jSONObjectA, "ad_session_id", this.b.d().b());
            y.b(jSONObjectA, "id", this.b.d().d());
            new af("AdContainer.on_audio_change", this.b.d().c(), jSONObjectA).b();
            new aa.a().a("Volume changed to ").a(streamVolume).a(aa.d);
        }
    }

    void a() {
        Activity activityC = a.c();
        if (activityC != null) {
            activityC.getApplicationContext().getContentResolver().unregisterContentObserver(this);
        }
        this.b = null;
        this.a = null;
    }
}
