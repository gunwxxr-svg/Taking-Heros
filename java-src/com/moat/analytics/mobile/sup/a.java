package com.moat.analytics.mobile.sup;

import android.os.Handler;
import android.support.annotation.CallSuper;
import android.text.TextUtils;
import android.util.Log;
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

/* JADX INFO: loaded from: classes4.dex */
abstract class a extends e {

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    static final MoatAdEventType[] f460 = null;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    final Map<MoatAdEventType, Integer> f461;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    final Handler f462;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    WeakReference<View> f463;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private final Set<MoatAdEventType> f464;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private Map<String, String> f465;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private VideoTrackerListener f466;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private Double f467;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private boolean f468;

    /* JADX INFO: renamed from: ॱᐝ, reason: contains not printable characters */
    private final String f469;

    /* JADX INFO: renamed from: ᐝॱ, reason: contains not printable characters */
    private final d f470;

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/sup/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/sup/a;-><clinit>()V");
            safedk_a_clinit_51e14399ef5b4d3829bea00abf4dc5ec();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/sup/a;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    abstract Map<String, Object> mo405() throws l;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ VideoTrackerListener m394(a aVar) {
        aVar.f466 = null;
        return null;
    }

    static void safedk_a_clinit_51e14399ef5b4d3829bea00abf4dc5ec() {
        f460 = new MoatAdEventType[]{MoatAdEventType.AD_EVT_FIRST_QUARTILE, MoatAdEventType.AD_EVT_MID_POINT, MoatAdEventType.AD_EVT_THIRD_QUARTILE};
    }

    a(String str) {
        super(null, false, true);
        AnonymousClass5.m408(3, "BaseVideoTracker", this, "Initializing.");
        this.f469 = str;
        this.f470 = new d(c.m417(), d.c.f491);
        this.f499 = this.f470.f486;
        try {
            super.m428(this.f470.f484);
        } catch (l e) {
            this.f497 = e;
        }
        this.f461 = new HashMap();
        this.f464 = new HashSet();
        this.f462 = new Handler();
        this.f468 = false;
        this.f467 = Double.valueOf(1.0d);
    }

    public void setVideoListener(VideoTrackerListener videoTrackerListener) {
        this.f466 = videoTrackerListener;
    }

    public void removeVideoListener() {
        this.f466 = null;
    }

    @CallSuper
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public boolean mo403(Map<String, String> map, View view) {
        try {
            m427();
            m426();
            if (view == null) {
                AnonymousClass5.m408(3, "BaseVideoTracker", this, "trackVideoAd received null video view instance");
            }
            this.f465 = map;
            this.f463 = new WeakReference<>(view);
            mo402();
            String str = String.format("trackVideoAd tracking ids: %s | view: %s", new JSONObject(map).toString(), AnonymousClass5.m406(view));
            AnonymousClass5.m408(3, "BaseVideoTracker", this, str);
            AnonymousClass5.m407("[SUCCESS] ", new StringBuilder().append(mo430()).append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(str).toString());
            if (this.f498 == null) {
                return true;
            }
            this.f498.onTrackingStarted(m432());
            return true;
        } catch (Exception e) {
            m431("trackVideoAd", e);
            return false;
        }
    }

    @Override // com.moat.analytics.mobile.sup.e
    public void changeTargetView(View view) {
        AnonymousClass5.m408(3, "BaseVideoTracker", this, new StringBuilder("changing view to ").append(AnonymousClass5.m406(view)).toString());
        this.f463 = new WeakReference<>(view);
        try {
            super.changeTargetView(view);
        } catch (Exception e) {
            l.m495(e);
        }
    }

    @Override // com.moat.analytics.mobile.sup.e
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    void mo398(List<String> list) throws l {
        if (this.f465 == null) {
            list.add("Null adIds object");
        }
        if (!list.isEmpty()) {
            throw new l(TextUtils.join(" and ", list));
        }
        super.mo398(list);
    }

    @Override // com.moat.analytics.mobile.sup.e
    public void stopTracking() {
        try {
            super.stopTracking();
            m400();
            if (this.f466 != null) {
                this.f466 = null;
            }
        } catch (Exception e) {
            l.m495(e);
        }
    }

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    final Double m401() {
        return this.f467;
    }

    @Override // com.moat.analytics.mobile.sup.e
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    final void mo402() throws l {
        super.changeTargetView(this.f463.get());
        super.mo402();
        Map<String, Object> mapMo405 = mo405();
        Integer num = (Integer) mapMo405.get("width");
        Integer num2 = (Integer) mapMo405.get("height");
        Integer num3 = (Integer) mapMo405.get("duration");
        AnonymousClass5.m408(3, "BaseVideoTracker", this, String.format(Locale.ROOT, "Player metadata: height = %d, width = %d, duration = %d", num2, num, num3));
        this.f470.m422(this.f469, this.f465, num, num2, num3);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    JSONObject mo399(MoatAdEvent moatAdEvent) {
        if (Double.isNaN(moatAdEvent.f451.doubleValue())) {
            moatAdEvent.f451 = this.f467;
        }
        return new JSONObject(moatAdEvent.m391());
    }

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    final void m400() {
        if (!this.f468) {
            this.f468 = true;
            this.f462.postDelayed(new AnonymousClass5(), 500L);
        }
    }

    /* JADX INFO: renamed from: com.moat.analytics.mobile.sup.a$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass5 implements Runnable {
        AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                m408(3, "BaseVideoTracker", this, "Shutting down.");
                d dVar = a.this.f470;
                m408(3, "GlobalWebView", dVar, "Cleaning up");
                dVar.f486.m469();
                dVar.f486 = null;
                dVar.f484.destroy();
                dVar.f484 = null;
                a.m394(a.this);
            } catch (Exception e) {
                l.m495(e);
            }
        }

        AnonymousClass5() {
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        static void m408(int i, String str, Object obj, String str2) {
            if (p.m522().f597) {
                if (obj == null) {
                    Log.println(i, "Moat".concat(String.valueOf(str)), String.format("message = %s", str2));
                } else {
                    Log.println(i, "Moat".concat(String.valueOf(str)), String.format("id = %s, message = %s", Integer.valueOf(obj.hashCode()), str2));
                }
            }
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        static void m409(String str, Object obj, String str2) {
            if (p.m522().f596) {
                String strConcat = "Moat".concat(String.valueOf(str));
                Object[] objArr = new Object[2];
                objArr[0] = obj == null ? "null" : Integer.valueOf(obj.hashCode());
                objArr[1] = str2;
                Log.println(2, strConcat, String.format("id = %s, message = %s", objArr));
            }
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        static void m410(String str, Object obj, String str2, Throwable th) {
            if (p.m522().f597) {
                Log.e("Moat".concat(String.valueOf(str)), String.format("id = %s, message = %s", Integer.valueOf(obj.hashCode()), str2), th);
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        static void m407(String str, String str2) {
            if (!p.m522().f597 && ((i) MoatAnalytics.getInstance()).f554) {
                int i = 2;
                if (str.equals("[ERROR] ")) {
                    i = 6;
                }
                Log.println(i, "MoatAnalytics", new StringBuilder().append(str).append(str2).toString());
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        static String m406(View view) {
            return view != null ? new StringBuilder().append(view.getClass().getSimpleName()).append("@").append(view.hashCode()).toString() : "null";
        }
    }

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    final boolean m404() {
        return this.f461.containsKey(MoatAdEventType.AD_EVT_COMPLETE) || this.f461.containsKey(MoatAdEventType.AD_EVT_STOPPED) || this.f461.containsKey(MoatAdEventType.AD_EVT_SKIPPED);
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static boolean m395(Integer num, Integer num2) {
        return ((double) Math.abs(num2.intValue() - num.intValue())) <= Math.min(750.0d, ((double) num2.intValue()) * 0.05d);
    }

    public void setPlayerVolume(Double d) {
        Double dValueOf = Double.valueOf(this.f467.doubleValue() * s.m547());
        if (!d.equals(this.f467)) {
            AnonymousClass5.m408(3, "BaseVideoTracker", this, String.format(Locale.ROOT, "player volume changed to %f ", d));
            this.f467 = d;
            if (!dValueOf.equals(Double.valueOf(this.f467.doubleValue() * s.m547()))) {
                dispatchEvent(new MoatAdEvent(MoatAdEventType.AD_EVT_VOLUME_CHANGE, MoatAdEvent.f448, this.f467));
            }
        }
    }

    public void dispatchEvent(MoatAdEvent moatAdEvent) {
        try {
            JSONObject jSONObjectMo399 = mo399(moatAdEvent);
            AnonymousClass5.m408(3, "BaseVideoTracker", this, String.format("Received event: %s", jSONObjectMo399.toString()));
            AnonymousClass5.m407("[SUCCESS] ", new StringBuilder().append(mo430()).append(String.format(" Received event: %s", jSONObjectMo399.toString())).toString());
            if (m429() && this.f499 != null) {
                this.f499.m468(this.f470.f485, jSONObjectMo399);
                if (!this.f464.contains(moatAdEvent.f452)) {
                    this.f464.add(moatAdEvent.f452);
                    if (this.f466 != null) {
                        this.f466.onVideoEventReported(moatAdEvent.f452);
                    }
                }
            }
            MoatAdEventType moatAdEventType = moatAdEvent.f452;
            if (!(moatAdEventType == MoatAdEventType.AD_EVT_COMPLETE || moatAdEventType == MoatAdEventType.AD_EVT_STOPPED || moatAdEventType == MoatAdEventType.AD_EVT_SKIPPED)) {
                return;
            }
            this.f461.put(moatAdEventType, 1);
            if (this.f499 != null) {
                this.f499.m465(this);
            }
            m400();
        } catch (Exception e) {
            l.m495(e);
        }
    }

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    final Double m397() {
        return Double.valueOf(this.f467.doubleValue() * s.m547());
    }
}
