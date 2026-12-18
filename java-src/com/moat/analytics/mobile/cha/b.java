package com.moat.analytics.mobile.cha;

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

/* JADX INFO: loaded from: classes2.dex */
abstract class b extends d {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    static final MoatAdEventType[] f25 = null;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final Map<MoatAdEventType, Integer> f26;

    /* JADX INFO: renamed from: ʼॱ, reason: contains not printable characters */
    private final String f27;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    WeakReference<View> f28;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private boolean f29;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private Map<String, String> f30;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private Double f31;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private VideoTrackerListener f32;

    /* JADX INFO: renamed from: ॱˋ, reason: contains not printable characters */
    private final Set<MoatAdEventType> f33;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private final a f34;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    final Handler f35;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/b;-><clinit>()V");
            safedk_b_clinit_372d3352d8bb89350e70056ec0d00107();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/b;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    abstract Map<String, Object> mo50() throws o;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ VideoTrackerListener m41(b bVar) {
        bVar.f32 = null;
        return null;
    }

    static void safedk_b_clinit_372d3352d8bb89350e70056ec0d00107() {
        f25 = new MoatAdEventType[]{MoatAdEventType.AD_EVT_FIRST_QUARTILE, MoatAdEventType.AD_EVT_MID_POINT, MoatAdEventType.AD_EVT_THIRD_QUARTILE};
    }

    b(String str) {
        super(null, false, true);
        a.m33(3, "BaseVideoTracker", this, "Initializing.");
        this.f27 = str;
        this.f34 = new a(c.m54(), a.d.f23);
        this.f50 = this.f34.f19;
        try {
            super.m66(this.f34.f17);
        } catch (o e) {
            this.f53 = e;
        }
        this.f26 = new HashMap();
        this.f33 = new HashSet();
        this.f35 = new Handler();
        this.f29 = false;
        this.f31 = Double.valueOf(1.0d);
    }

    public void setVideoListener(VideoTrackerListener videoTrackerListener) {
        this.f32 = videoTrackerListener;
    }

    public void removeVideoListener() {
        this.f32 = null;
    }

    @CallSuper
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public boolean mo48(Map<String, String> map, View view) {
        try {
            m64();
            m65();
            if (view == null) {
                a.m33(3, "BaseVideoTracker", this, "trackVideoAd received null video view instance");
            }
            this.f30 = map;
            this.f28 = new WeakReference<>(view);
            mo46();
            String str = String.format("trackVideoAd tracking ids: %s | view: %s", new JSONObject(map).toString(), a.m32(view));
            a.m33(3, "BaseVideoTracker", this, str);
            a.m30("[SUCCESS] ", mo63() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
            if (this.f47 == null) {
                return true;
            }
            this.f47.onTrackingStarted(m59());
            return true;
        } catch (Exception e) {
            m67("trackVideoAd", e);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.cha.d
    public void changeTargetView(View view) {
        a.m33(3, "BaseVideoTracker", this, "changing view to " + a.m32(view));
        this.f28 = new WeakReference<>(view);
        try {
            super.changeTargetView(view);
        } catch (Exception e) {
            o.m153(e);
        }
    }

    @Override // com.moat.analytics.mobile.cha.d
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    void mo43(List<String> list) throws o {
        if (this.f30 == null) {
            list.add("Null adIds object");
        }
        if (!list.isEmpty()) {
            throw new o(TextUtils.join(" and ", list));
        }
        super.mo43(list);
    }

    @Override // com.moat.analytics.mobile.cha.d
    public void stopTracking() {
        try {
            super.stopTracking();
            m47();
            if (this.f32 != null) {
                this.f32 = null;
            }
        } catch (Exception e) {
            o.m153(e);
        }
    }

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    final Double m49() {
        return this.f31;
    }

    @Override // com.moat.analytics.mobile.cha.d
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    final void mo46() throws o {
        super.changeTargetView(this.f28.get());
        super.mo46();
        Map<String, Object> mapMo50 = mo50();
        Integer num = (Integer) mapMo50.get("width");
        Integer num2 = (Integer) mapMo50.get("height");
        Integer num3 = (Integer) mapMo50.get("duration");
        a.m33(3, "BaseVideoTracker", this, String.format(Locale.ROOT, "Player metadata: height = %d, width = %d, duration = %d", num2, num, num3));
        this.f34.m38(this.f27, this.f30, num, num2, num3);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    JSONObject mo45(MoatAdEvent moatAdEvent) {
        if (Double.isNaN(moatAdEvent.f6.doubleValue())) {
            moatAdEvent.f6 = this.f31;
        }
        return new JSONObject(moatAdEvent.m27());
    }

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    final void m47() {
        if (!this.f29) {
            this.f29 = true;
            this.f35.postDelayed(new Runnable() { // from class: com.moat.analytics.mobile.cha.b.5
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        a.m33(3, "BaseVideoTracker", this, "Shutting down.");
                        a aVar = b.this.f34;
                        a.m33(3, "GlobalWebView", aVar, "Cleaning up");
                        aVar.f19.m117();
                        aVar.f19 = null;
                        aVar.f17.destroy();
                        aVar.f17 = null;
                        b.m41(b.this);
                    } catch (Exception e) {
                        o.m153(e);
                    }
                }
            }, 500L);
        }
    }

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    final boolean m44() {
        return this.f26.containsKey(MoatAdEventType.AD_EVT_COMPLETE) || this.f26.containsKey(MoatAdEventType.AD_EVT_STOPPED) || this.f26.containsKey(MoatAdEventType.AD_EVT_SKIPPED);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static boolean m40(Integer num, Integer num2) {
        return ((double) Math.abs(num2.intValue() - num.intValue())) <= Math.min(750.0d, ((double) num2.intValue()) * 0.05d);
    }

    public void setPlayerVolume(Double d) {
        Double dValueOf = Double.valueOf(this.f31.doubleValue() * r.m174());
        if (!d.equals(this.f31)) {
            a.m33(3, "BaseVideoTracker", this, String.format(Locale.ROOT, "player volume changed to %f ", d));
            this.f31 = d;
            if (!dValueOf.equals(Double.valueOf(this.f31.doubleValue() * r.m174()))) {
                dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_VOLUME_CHANGE, MoatAdEvent.f3, this.f31));
            }
        }
    }

    public void dispatchEvent(MoatAdEvent moatAdEvent) {
        try {
            JSONObject jSONObjectMo45 = mo45(moatAdEvent);
            a.m33(3, "BaseVideoTracker", this, String.format("Received event: %s", jSONObjectMo45.toString()));
            a.m30("[SUCCESS] ", mo63() + String.format(" Received event: %s", jSONObjectMo45.toString()));
            if (m62() && this.f50 != null) {
                this.f50.m125(this.f34.f16, jSONObjectMo45);
                if (!this.f33.contains(moatAdEvent.f8)) {
                    this.f33.add(moatAdEvent.f8);
                    if (this.f32 != null) {
                        this.f32.onVideoEventReported(moatAdEvent.f8);
                    }
                }
            }
            MoatAdEventType moatAdEventType = moatAdEvent.f8;
            if (!(moatAdEventType == MoatAdEventType.AD_EVT_COMPLETE || moatAdEventType == MoatAdEventType.AD_EVT_STOPPED || moatAdEventType == MoatAdEventType.AD_EVT_SKIPPED)) {
                return;
            }
            this.f26.put(moatAdEventType, 1);
            if (this.f50 != null) {
                this.f50.m119(this);
            }
            m47();
        } catch (Exception e) {
            o.m153(e);
        }
    }

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    final Double m42() {
        return Double.valueOf(this.f31.doubleValue() * r.m174());
    }
}
