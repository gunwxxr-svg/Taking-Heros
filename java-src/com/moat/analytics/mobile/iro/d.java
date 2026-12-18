package com.moat.analytics.mobile.iro;

import android.os.Handler;
import android.support.annotation.CallSuper;
import android.text.TextUtils;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
abstract class d extends c {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    static final MoatAdEventType[] f268 = null;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Map<MoatAdEventType, Integer> f269;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    WeakReference<View> f270;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    final Handler f271;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private Double f272;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private Map<String, String> f273;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private boolean f274;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private VideoTrackerListener f275;

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private final Set<MoatAdEventType> f276;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private final String f277;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private final b f278;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/d;-><clinit>()V");
            safedk_d_clinit_5cb691882e1513dbbe8e87f5a6a37de5();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/d;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    abstract Map<String, Object> mo244() throws o;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ VideoTrackerListener m241(d dVar) {
        dVar.f275 = null;
        return null;
    }

    static void safedk_d_clinit_5cb691882e1513dbbe8e87f5a6a37de5() {
        f268 = new MoatAdEventType[]{MoatAdEventType.AD_EVT_FIRST_QUARTILE, MoatAdEventType.AD_EVT_MID_POINT, MoatAdEventType.AD_EVT_THIRD_QUARTILE};
    }

    d(String str) {
        super(null, false, true);
        b.m225(3, "BaseVideoTracker", this, "Initializing.");
        this.f277 = str;
        this.f278 = new b(a.m216(), b.a.f253);
        this.f264 = this.f278.f247;
        try {
            super.m235(this.f278.f249);
        } catch (o e) {
            this.f262 = e;
        }
        this.f269 = new HashMap();
        this.f276 = new HashSet();
        this.f271 = new Handler();
        this.f274 = false;
        this.f272 = Double.valueOf(1.0d);
    }

    public void setVideoListener(VideoTrackerListener videoTrackerListener) {
        this.f275 = videoTrackerListener;
    }

    public void removeVideoListener() {
        this.f275 = null;
    }

    @CallSuper
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public boolean mo246(Map<String, String> map, View view) {
        try {
            m234();
            m237();
            if (view == null) {
                b.m225(3, "BaseVideoTracker", this, "trackVideoAd received null video view instance");
            }
            this.f273 = map;
            this.f270 = new WeakReference<>(view);
            mo236();
            String str = String.format("trackVideoAd tracking ids: %s | view: %s", new JSONObject(map).toString(), b.m227(view));
            b.m225(3, "BaseVideoTracker", this, str);
            b.m223("[SUCCESS] ", mo233() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
            if (this.f260 == null) {
                return true;
            }
            this.f260.onTrackingStarted(m232());
            return true;
        } catch (Exception e) {
            m239("trackVideoAd", e);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.iro.c
    public void changeTargetView(View view) {
        b.m225(3, "BaseVideoTracker", this, "changing view to " + b.m227(view));
        this.f270 = new WeakReference<>(view);
        try {
            super.changeTargetView(view);
        } catch (Exception e) {
            o.m337(e);
        }
    }

    @Override // com.moat.analytics.mobile.iro.c
    /* JADX INFO: renamed from: ˏ */
    void mo238(List<String> list) throws o {
        if (this.f273 == null) {
            list.add("Null adIds object");
        }
        if (!list.isEmpty()) {
            throw new o(TextUtils.join(" and ", list));
        }
        super.mo238(list);
    }

    @Override // com.moat.analytics.mobile.iro.c
    public void stopTracking() {
        try {
            super.stopTracking();
            m249();
            if (this.f275 != null) {
                this.f275 = null;
            }
        } catch (Exception e) {
            o.m337(e);
        }
    }

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    final Double m247() {
        return this.f272;
    }

    @Override // com.moat.analytics.mobile.iro.c
    /* JADX INFO: renamed from: ˎ */
    final void mo236() throws o {
        super.changeTargetView(this.f270.get());
        super.mo236();
        Map<String, Object> mapMo244 = mo244();
        Integer num = (Integer) mapMo244.get("width");
        Integer num2 = (Integer) mapMo244.get("height");
        Integer num3 = (Integer) mapMo244.get("duration");
        b.m225(3, "BaseVideoTracker", this, String.format(Locale.ROOT, "Player metadata: height = %d, width = %d, duration = %d", num2, num, num3));
        this.f278.m229(this.f277, this.f273, num, num2, num3);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    JSONObject mo245(MoatAdEvent moatAdEvent) {
        if (Double.isNaN(moatAdEvent.f233.doubleValue())) {
            moatAdEvent.f233 = this.f272;
        }
        return new JSONObject(moatAdEvent.m210());
    }

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    final void m249() {
        if (!this.f274) {
            this.f274 = true;
            this.f271.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.iro.d.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        b.m225(3, "BaseVideoTracker", this, "Shutting down.");
                        b bVar = d.this.f278;
                        b.m225(3, "GlobalWebView", bVar, "Cleaning up");
                        bVar.f247.m272();
                        bVar.f247 = null;
                        bVar.f249.destroy();
                        bVar.f249 = null;
                        d.m241(d.this);
                    } catch (Exception e) {
                        o.m337(e);
                    }
                }
            }, 500L);
        }
    }

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    final boolean m248() {
        return this.f269.containsKey(MoatAdEventType.AD_EVT_COMPLETE) || this.f269.containsKey(MoatAdEventType.AD_EVT_STOPPED) || this.f269.containsKey(MoatAdEventType.AD_EVT_SKIPPED);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static boolean m242(Integer num, Integer num2) {
        return ((double) Math.abs(num2.intValue() - num.intValue())) <= Math.min(750.0d, ((double) num2.intValue()) * 0.05d);
    }

    public void setPlayerVolume(Double d) {
        Double dValueOf = Double.valueOf(this.f272.doubleValue() * p.m348());
        if (!d.equals(this.f272)) {
            b.m225(3, "BaseVideoTracker", this, String.format(Locale.ROOT, "player volume changed to %f ", d));
            this.f272 = d;
            if (!dValueOf.equals(Double.valueOf(this.f272.doubleValue() * p.m348()))) {
                dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_VOLUME_CHANGE, MoatAdEvent.f229, this.f272));
            }
        }
    }

    public void dispatchEvent(MoatAdEvent moatAdEvent) {
        try {
            JSONObject jSONObjectMo245 = mo245(moatAdEvent);
            b.m225(3, "BaseVideoTracker", this, String.format("Received event: %s", jSONObjectMo245.toString()));
            b.m223("[SUCCESS] ", mo233() + String.format(" Received event: %s", jSONObjectMo245.toString()));
            if (m240() && this.f264 != null) {
                this.f264.m274(this.f278.f246, jSONObjectMo245);
                if (!this.f276.contains(moatAdEvent.f234)) {
                    this.f276.add(moatAdEvent.f234);
                    if (this.f275 != null) {
                        this.f275.onVideoEventReported(moatAdEvent.f234);
                    }
                }
            }
            MoatAdEventType moatAdEventType = moatAdEvent.f234;
            if (!(moatAdEventType == MoatAdEventType.AD_EVT_COMPLETE || moatAdEventType == MoatAdEventType.AD_EVT_STOPPED || moatAdEventType == MoatAdEventType.AD_EVT_SKIPPED)) {
                return;
            }
            this.f269.put(moatAdEventType, 1);
            if (this.f264 != null) {
                this.f264.m277(this);
            }
            m249();
        } catch (Exception e) {
            o.m337(e);
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    final Double m250() {
        return Double.valueOf(this.f272.doubleValue() * p.m348());
    }
}
