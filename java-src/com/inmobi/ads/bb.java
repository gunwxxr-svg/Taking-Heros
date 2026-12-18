package com.inmobi.ads;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeVideoAsset.java */
/* JADX INFO: loaded from: classes.dex */
public final class bb extends ag {
    boolean A;
    boolean B;
    boolean C;
    boolean D;
    int E;
    int F;
    public Map<String, Object> G;
    private boolean H;
    List<ag> z;

    /* JADX INFO: compiled from: NativeVideoAsset.java */
    /* JADX INFO: loaded from: classes4.dex */
    static class a extends ah {
        public a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @Nullable ax axVar) {
            super(i, i2, i3, i4, i5, i6, i7, i8, "none", "straight", "#ff000000", "#00000000", axVar);
        }
    }

    public bb(String str, String str2, ah ahVar, bu buVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, List<NativeTracker> list, JSONObject jSONObject, boolean z6) {
        Map<String, String> map;
        super(str, str2, "VIDEO", ahVar);
        this.e = buVar;
        this.i = 2;
        this.A = z;
        this.B = z2;
        this.C = z3;
        this.D = z4;
        this.z = new ArrayList();
        this.H = z6;
        if (buVar != null) {
            this.r = buVar.a();
            List<NativeTracker> listD = buVar.d();
            if (list == null) {
                map = null;
            } else {
                map = null;
                for (NativeTracker nativeTracker : list) {
                    if (NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_IAS != nativeTracker.b) {
                        listD.add(nativeTracker);
                    } else {
                        map = nativeTracker.c;
                        if (!TextUtils.isEmpty(nativeTracker.a)) {
                            listD.add(nativeTracker);
                        }
                    }
                    map = map;
                }
            }
            for (NativeTracker nativeTracker2 : listD) {
                if (NativeTracker.TrackerEventType.TRACKER_EVENT_TYPE_IAS == nativeTracker2.b) {
                    nativeTracker2.c = map;
                }
            }
            if (!listD.isEmpty()) {
                a(listD);
            }
        }
        if (jSONObject != null) {
            this.f = jSONObject;
        }
        this.v.put("placementType", AdContainer.RenderingProperties.PlacementType.PLACEMENT_TYPE_INLINE);
        this.v.put("lastVisibleTimestamp", Integer.MIN_VALUE);
        this.v.put(TJAdUnitConstants.String.VISIBLE, false);
        this.v.put("seekPosition", 0);
        this.v.put("didStartPlaying", false);
        this.v.put("didPause", false);
        this.v.put("didCompleteQ1", false);
        this.v.put("didCompleteQ2", false);
        this.v.put("didCompleteQ3", false);
        this.v.put("didCompleteQ4", false);
        this.v.put("didRequestFullScreen", false);
        this.v.put("isFullScreen", false);
        this.v.put("didImpressionFire", false);
        this.v.put("mapViewabilityParams", new HashMap());
        this.v.put("didSignalVideoCompleted", false);
        this.v.put("shouldAutoPlay", Boolean.valueOf(z5));
        this.v.put("lastMediaVolume", 0);
        this.v.put("currentMediaVolume", 0);
        this.v.put("didQ4Fire", false);
    }

    final boolean a() {
        if (this.H) {
            return this.A && !com.inmobi.commons.a.a.d();
        }
        return this.A;
    }

    public final void a(bb bbVar) {
        this.v.putAll(bbVar.v);
        this.G.putAll(bbVar.G);
        this.u = bbVar.u;
    }

    public final bu b() {
        if (this.e == null) {
            return null;
        }
        return (bu) this.e;
    }
}
