package com.mintegral.msdk.mtgnative.d;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.mtgnative.c.b;
import com.mintegral.msdk.mtgnative.c.c;
import com.mintegral.msdk.out.AdMobClickListener;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.MtgNativeHandler;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: NativeProvider.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {
    private MtgNativeHandler a;
    private b b;
    private Handler c = new Handler(Looper.getMainLooper());

    public final void a(Context context, Map<String, Object> map) {
        this.a = (MtgNativeHandler) map.get(MIntegralConstans.PROPERTIES_HANDLER_CONTROLLER);
        this.b = new b(this.a, map, context);
    }

    public final void a() {
        a(0);
    }

    public final void b() {
        a(1);
    }

    public final void c() {
        try {
            this.b.a();
        } catch (Exception e) {
            h.d("NativeProvider", "release failed");
        }
    }

    public final void a(View view, List<View> list, Campaign campaign) throws ClassNotFoundException {
        h.b("NativeProvider", "native provider registerView");
        if (this.b != null) {
            this.b.a(campaign, view, list);
        }
    }

    public final void a(View view, Campaign campaign) {
        h.b("NativeProvider", "native provider registerView");
        if (this.b != null) {
            this.b.a(campaign, view);
        }
    }

    public final void b(View view, Campaign campaign) throws ClassNotFoundException {
        h.b("NativeProvider", "native provider unregisterView");
        if (this.b != null) {
            this.b.b(campaign, view);
        }
    }

    public final void b(View view, List<View> list, Campaign campaign) throws ClassNotFoundException {
        h.b("NativeProvider", "native provider unregisterView");
        if (this.b != null) {
            this.b.b(campaign, view, list);
        }
    }

    public static void preload(Map<String, Object> map, int i, AdMobClickListener adMobClickListener) {
        h.b("NativeProvider", "native provider preload");
        new c().a(map, i, adMobClickListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.a.getAdListener().onAdLoadError("current request is loading");
        this.a.getAdListener().startLoading();
    }

    private void a(int i) {
        if (this.b != null) {
            if (this.a != null && this.a.getAdListener().isLoaded()) {
                if (l.c()) {
                    d();
                    return;
                } else {
                    this.c.post(new Runnable() { // from class: com.mintegral.msdk.mtgnative.d.a.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.this.d();
                        }
                    });
                    return;
                }
            }
            if (this.a != null) {
                this.a.getAdListener().startLoading();
            }
            this.b.a(i);
        }
    }
}
