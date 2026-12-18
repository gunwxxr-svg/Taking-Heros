package com.inmobi.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.moat.analytics.mobile.inm.NativeDisplayTracker;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: MoatTrackedNativeV2DisplayAd.java */
/* JADX INFO: loaded from: classes2.dex */
class aa extends bv {
    private final String d = aa.class.getSimpleName();

    @NonNull
    private final WeakReference<Activity> e;
    private NativeDisplayTracker f;

    @NonNull
    private Map<String, Object> g;

    @NonNull
    private bw h;

    public static void safedk_NativeDisplayTracker_reportUserInteractionEvent_5195455304ef73b6501ba7bfc16f1a24(NativeDisplayTracker p0, NativeDisplayTracker.MoatUserInteractionType p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->reportUserInteractionEvent(Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;)V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->reportUserInteractionEvent(Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;)V");
            p0.reportUserInteractionEvent(p1);
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->reportUserInteractionEvent(Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;)V");
        }
    }

    public static void safedk_NativeDisplayTracker_startTracking_2baf3f43f4c8f9145ad0709ee7e1d31b(NativeDisplayTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->startTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->startTracking()V");
            p0.startTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->startTracking()V");
        }
    }

    public static void safedk_NativeDisplayTracker_stopTracking_8cf51ac2d03bf96f67a6ed59939ba469(NativeDisplayTracker p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->stopTracking()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->stopTracking()V");
            p0.stopTracking();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->stopTracking()V");
        }
    }

    public static NativeDisplayTracker.MoatUserInteractionType safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_CLICK_f2a442053521d00e754d2d692a6a9c7e() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;->CLICK:Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (NativeDisplayTracker.MoatUserInteractionType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;->CLICK:Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;");
        NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType = NativeDisplayTracker.MoatUserInteractionType.CLICK;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;->CLICK:Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;");
        return moatUserInteractionType;
    }

    aa(@NonNull Activity activity, @NonNull bw bwVar, @NonNull Map<String, Object> map) {
        this.e = new WeakReference<>(activity);
        this.h = bwVar;
        this.g = map;
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a() {
        return this.h.a();
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View a(View view, ViewGroup viewGroup, boolean z) {
        return this.h.a(view, viewGroup, z);
    }

    @Override // com.inmobi.ads.bw
    @Nullable
    public final View b() {
        return this.h.b();
    }

    @Override // com.inmobi.ads.bw
    public final bw.a f() {
        return this.h.f();
    }

    @Override // com.inmobi.ads.bw
    @NonNull
    final b c() {
        return this.h.c();
    }

    @Override // com.inmobi.ads.bw
    public final void a(@Nullable View... viewArr) {
        try {
            View viewB = this.h.b();
            if (viewB != null) {
                Activity activity = this.e.get();
                if (this.h.c().o.i && activity != null && ((Boolean) this.g.get("enabled")).booleanValue()) {
                    if (this.f == null) {
                        Application application = activity.getApplication();
                        String str = (String) this.g.get(TJAdUnitConstants.String.PARTNER_CODE);
                        HashMap<String, String> mapA = j.c.a("moatClientLevel", "moatClientSlicer", (JSONArray) this.g.get("clientLevels"), (JSONArray) this.g.get("clientSlicers"), (JSONObject) this.g.get("zMoatExtras"));
                        mapA.put("zMoatIID", (String) this.g.get("zMoatIID"));
                        this.f = u.a(application, str, viewB, mapA);
                    }
                    viewB.setOnTouchListener(new View.OnTouchListener() { // from class: com.inmobi.ads.aa.1
                        public static void safedk_NativeDisplayTracker_reportUserInteractionEvent_5195455304ef73b6501ba7bfc16f1a24(NativeDisplayTracker p0, NativeDisplayTracker.MoatUserInteractionType p1) {
                            Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->reportUserInteractionEvent(Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;)V");
                            if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                                startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->reportUserInteractionEvent(Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;)V");
                                p0.reportUserInteractionEvent(p1);
                                startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/NativeDisplayTracker;->reportUserInteractionEvent(Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;)V");
                            }
                        }

                        public static NativeDisplayTracker.MoatUserInteractionType safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_TOUCH_84730135b011ccdbfc8e03e2cf75efa3() {
                            Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;->TOUCH:Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;");
                            if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                                return (NativeDisplayTracker.MoatUserInteractionType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;");
                            }
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;->TOUCH:Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;");
                            NativeDisplayTracker.MoatUserInteractionType moatUserInteractionType = NativeDisplayTracker.MoatUserInteractionType.TOUCH;
                            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;->TOUCH:Lcom/moat/analytics/mobile/inm/NativeDisplayTracker$MoatUserInteractionType;");
                            return moatUserInteractionType;
                        }

                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            safedk_NativeDisplayTracker_reportUserInteractionEvent_5195455304ef73b6501ba7bfc16f1a24(aa.this.f, safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_TOUCH_84730135b011ccdbfc8e03e2cf75efa3());
                            new StringBuilder("Received touch event for DisplayTracker(").append(aa.this.f.hashCode()).append(")");
                            return true;
                        }
                    });
                    safedk_NativeDisplayTracker_startTracking_2baf3f43f4c8f9145ad0709ee7e1d31b(this.f);
                    new StringBuilder("Moat initialized for Native Display for ID : ").append(this.g.get("zMoatIID"));
                }
                return;
            }
            return;
        } catch (Exception e) {
            new StringBuilder("Exception in startTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            return;
        } finally {
            this.h.a(viewArr);
        }
        this.h.a(viewArr);
    }

    @Override // com.inmobi.ads.bw
    public final void d() {
        try {
            if (this.f != null) {
                safedk_NativeDisplayTracker_stopTracking_8cf51ac2d03bf96f67a6ed59939ba469(this.f);
                new StringBuilder("Moat stopped tracking for Native Display for ID : ").append(this.g.get("zMoatIID"));
            }
        } catch (Exception e) {
            new StringBuilder("Exception in stopTrackingForImpression with message : ").append(e.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
        } finally {
            this.h.d();
        }
    }

    @Override // com.inmobi.ads.bw
    public final void a(int i) {
        if (4 == i) {
            try {
                safedk_NativeDisplayTracker_reportUserInteractionEvent_5195455304ef73b6501ba7bfc16f1a24(this.f, safedk_getSField_NativeDisplayTracker$MoatUserInteractionType_CLICK_f2a442053521d00e754d2d692a6a9c7e());
                new StringBuilder("Received click event for DisplayTracker(").append(this.f.hashCode()).append(")");
            } catch (Exception e) {
                new StringBuilder("Exception in onAdEvent with message : ").append(e.getMessage());
                com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
            } finally {
                this.h.a(i);
            }
        }
    }

    @Override // com.inmobi.ads.bw
    public final void a(Context context, int i) {
        this.h.a(context, i);
    }

    @Override // com.inmobi.ads.bw
    public final void e() {
        this.f = null;
        this.e.clear();
        super.e();
        this.h.e();
    }
}
