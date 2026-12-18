package com.my.target.core.presenters;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.webkit.ConsoleMessage;
import android.webkit.JsResult;
import android.widget.FrameLayout;
import com.my.target.aa;
import com.my.target.ab;
import com.my.target.ac;
import com.my.target.ad;
import com.my.target.bw;
import com.my.target.bz;
import com.my.target.cm;
import com.my.target.dv;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: InterstitialMraidPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements aa.a, h {

    @Nullable
    private h.a J;
    private boolean N;

    @NonNull
    private final bw P;

    @NonNull
    private final ad Q;

    @NonNull
    private final aa R;

    @NonNull
    private final WeakReference<Activity> S;

    @NonNull
    private String T;

    @Nullable
    private Integer U;
    private boolean V;
    private ac W;

    @Nullable
    private bz X;
    private boolean Y;

    @NonNull
    private final Context context;

    @NonNull
    public static e c(@NonNull Context context) {
        return new e(context);
    }

    private e(@NonNull aa aaVar, @NonNull Context context) {
        this.V = true;
        this.W = ac.s();
        this.R = aaVar;
        this.context = context.getApplicationContext();
        if (context instanceof Activity) {
            this.S = new WeakReference<>((Activity) context);
        } else {
            this.S = new WeakReference<>(null);
        }
        this.T = aa.e.bi;
        this.Q = ad.d(context);
        this.P = new bw(context);
        this.P.setOnCloseListener(new bw.a() { // from class: com.my.target.core.presenters.e.1
            @Override // com.my.target.bw.a
            public final void onClose() {
                e.this.v();
            }
        });
        aaVar.a(this);
    }

    private e(@NonNull Context context) {
        this(aa.e("interstitial"), context);
    }

    @Override // com.my.target.core.presenters.h
    public final void a(@NonNull dv dvVar, @NonNull com.my.target.core.models.banners.f fVar) {
        JSONObject rawData = dvVar.getRawData();
        String html = dvVar.getHtml();
        if (rawData == null) {
            s();
            return;
        }
        if (html == null) {
            s();
            return;
        }
        String mraidSource = fVar.getMraidSource();
        if (mraidSource == null) {
            return;
        }
        this.X = new bz(this.context);
        this.R.a(this.X);
        bw bwVar = this.P;
        bz bzVar = this.X;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (bzVar != null) {
            bwVar.addView(bzVar, layoutParams);
        }
        this.R.f(mraidSource);
    }

    @Override // com.my.target.core.presenters.h
    public final void a(@Nullable h.a aVar) {
        this.J = aVar;
    }

    @Override // com.my.target.core.presenters.h
    public final void pause() {
        this.N = true;
        if (this.X != null) {
            this.X.j(false);
        }
    }

    @Override // com.my.target.core.presenters.h
    public final void resume() {
        this.N = false;
        if (this.X != null) {
            this.X.onResume();
        }
    }

    @Override // com.my.target.core.presenters.h
    public final void destroy() {
        if (!this.N) {
            this.N = true;
            if (this.X != null) {
                this.X.j(true);
            }
        }
        ViewParent parent = this.P.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.P);
        }
        this.R.detach();
        if (this.X != null) {
            this.X.destroy();
            this.X = null;
        }
        this.P.removeAllViews();
    }

    @Override // com.my.target.core.presenters.h
    @NonNull
    public final View o() {
        return this.P;
    }

    @Override // com.my.target.aa.a
    public final boolean a(boolean allowOrientationChange, ac forceOrientation) {
        if (!a(forceOrientation)) {
            this.R.a(ab.bu, "Unable to force orientation to ".concat(String.valueOf(forceOrientation)));
            return false;
        }
        this.V = allowOrientationChange;
        this.W = forceOrientation;
        if ("none".equals(this.W.toString())) {
            if (this.V) {
                u();
                return true;
            }
            Activity activity = this.S.get();
            if (activity == null) {
                this.R.a(ab.bu, "Unable to set MRAID expand orientation to 'none'; expected passed in Activity Context.");
                return false;
            }
            return c(cm.a(activity));
        }
        return c(this.W.t());
    }

    @Override // com.my.target.aa.a
    public final void p() {
        this.T = "default";
        w();
        ArrayList<String> arrayList = new ArrayList<>();
        if (x()) {
            arrayList.add("'inlineVideo'");
        }
        arrayList.add("'vpaid'");
        this.R.a(arrayList);
        this.R.g("interstitial");
        this.R.a(this.R.isVisible());
        a("default");
        this.R.m();
        this.R.a(this.Q);
        if (this.J != null) {
            this.J.a(this.context);
        }
    }

    @Override // com.my.target.aa.a
    public final void onVisibilityChanged(boolean isVisible) {
        this.R.a(isVisible);
    }

    @Override // com.my.target.aa.a
    public final boolean a(@NonNull String message, @NonNull JsResult result) {
        com.my.target.g.a("JS Alert: ".concat(String.valueOf(message)));
        result.confirm();
        return true;
    }

    @Override // com.my.target.aa.a
    public final boolean onConsoleMessage(@NonNull ConsoleMessage consoleMessage) {
        com.my.target.g.a("Console message: " + consoleMessage.message());
        return true;
    }

    @Override // com.my.target.aa.a
    public final void onClose() {
        v();
    }

    @Override // com.my.target.aa.a
    public final void b(boolean shouldUseCustomClose) {
        if (shouldUseCustomClose != (!this.P.bb())) {
            this.P.setCloseVisible(shouldUseCustomClose ? false : true);
        }
    }

    @Override // com.my.target.aa.a
    public final void b(@NonNull Uri uri) {
        if (this.J != null) {
            this.J.a(uri.toString(), this.P.getContext());
        }
    }

    @Override // com.my.target.aa.a
    public final void q() {
        w();
    }

    @Override // com.my.target.aa.a
    public final void r() {
        this.Y = true;
    }

    @Override // com.my.target.aa.a
    public final boolean k(@NonNull String event) {
        if (!this.Y) {
            this.R.a(ab.bz, "Calling VPAID command before VPAID init");
            return false;
        }
        if (this.J != null) {
            this.J.b(event, this.context);
        }
        return true;
    }

    @Override // com.my.target.aa.a
    public final boolean a(float remain, float duration) {
        if (!this.Y) {
            this.R.a(ab.bA, "Calling VPAID command before VPAID init");
            return false;
        }
        if (remain >= 0.0f && duration >= 0.0f && this.J != null) {
            this.J.a(remain, duration, this.context);
        }
        return true;
    }

    @VisibleForTesting
    private boolean c(int i) {
        Activity activity = this.S.get();
        if (activity == null || !a(this.W)) {
            this.R.a(ab.bu, "Attempted to lock orientation to unsupported value: " + this.W.toString());
            return false;
        }
        if (this.U == null) {
            this.U = Integer.valueOf(activity.getRequestedOrientation());
        }
        activity.setRequestedOrientation(i);
        return true;
    }

    @VisibleForTesting
    private void u() {
        Activity activity = this.S.get();
        if (activity != null && this.U != null) {
            activity.setRequestedOrientation(this.U.intValue());
        }
        this.U = null;
    }

    @VisibleForTesting
    private boolean a(ac acVar) {
        if ("none".equals(acVar.toString())) {
            return true;
        }
        Activity activity = this.S.get();
        if (activity == null) {
            return false;
        }
        try {
            ActivityInfo activityInfo = activity.getPackageManager().getActivityInfo(new ComponentName(activity, activity.getClass()), 0);
            int i = activityInfo.screenOrientation;
            if (i != -1) {
                return i == acVar.t();
            }
            return a(activityInfo.configChanges, 128) && a(activityInfo.configChanges, 1024);
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    @VisibleForTesting
    final void v() {
        if (this.X != null && !aa.e.bi.equals(this.T) && !aa.e.bk.equals(this.T)) {
            u();
            if ("default".equals(this.T)) {
                this.P.setVisibility(4);
                a(aa.e.bk);
            }
        }
    }

    private static boolean a(int i, int i2) {
        return (i & i2) != 0;
    }

    private void w() {
        DisplayMetrics displayMetrics = this.context.getResources().getDisplayMetrics();
        this.Q.a(displayMetrics.widthPixels, displayMetrics.heightPixels);
    }

    private void s() {
        if (this.J != null) {
            this.J.g();
        }
    }

    private boolean x() {
        Activity activity = this.S.get();
        if (activity == null || this.X == null) {
            return false;
        }
        for (View view = this.X; view.isHardwareAccelerated() && (view.getLayerType() & 1) == 0; view = (View) view.getParent()) {
            if (!(view.getParent() instanceof View)) {
                Window window = activity.getWindow();
                return (window == null || (window.getAttributes().flags & 16777216) == 0) ? false : true;
            }
        }
        return false;
    }

    private void a(@NonNull String str) {
        com.my.target.g.a("MRAID state set to ".concat(String.valueOf(str)));
        this.T = str;
        this.R.h(str);
        if (aa.e.bk.equals(str)) {
            com.my.target.g.a("InterstitialMraidPresenter: Mraid on close");
            if (this.J != null) {
                this.J.bh();
            }
        }
    }
}
