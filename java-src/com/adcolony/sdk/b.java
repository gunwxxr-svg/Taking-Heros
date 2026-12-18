package com.adcolony.sdk;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class b extends Activity {
    final int a;
    final int b;
    c c;
    int d;
    String e;
    int f;
    boolean g;
    boolean h;
    boolean i;
    boolean j;
    boolean k;
    boolean l;
    f m;

    /* JADX WARN: Illegal instructions before constructor call */
    b() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/b;-><init>()V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(com.safedk.android.utils.b.f);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/b;->onCreate(Landroid/os/Bundle;)V");
            safedk_b_onCreate_db57db6e23623f26941a80927eadd85f(bundle);
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/b;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/b;->onDestroy()V");
        safedk_b_onDestroy_4fa0bae9f43071f45b2338d0bbcfa30e();
        startTimeStats.stopMeasure("Lcom/adcolony/sdk/b;->onDestroy()V");
    }

    private b(StartTimeStats p1) {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/b;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.jirbo.adcolony|Lcom/adcolony/sdk/b;-><init>()V")) {
            this.a = 0;
            this.b = 1;
            this.d = -1;
        }
    }

    public void safedk_b_onCreate_db57db6e23623f26941a80927eadd85f(Bundle p0) {
        super.onCreate(p0);
        if (!a.b() || a.a().s() == null) {
            finish();
            return;
        }
        l lVarA = a.a();
        this.i = false;
        this.c = lVarA.s();
        this.c.b(false);
        if (aw.g()) {
            this.c.b(true);
        }
        this.e = this.c.b();
        this.f = this.c.c();
        this.m = a.a().m().g().get(this.e);
        this.j = lVarA.d().getMultiWindowEnabled();
        if (this.j) {
            getWindow().addFlags(2048);
            getWindow().clearFlags(1024);
        } else {
            getWindow().addFlags(1024);
            getWindow().clearFlags(2048);
        }
        requestWindowFeature(1);
        getWindow().getDecorView().setBackgroundColor(-16777216);
        if (lVarA.d().getKeepScreenOn()) {
            getWindow().addFlags(128);
        }
        ViewParent parent = this.c.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(this.c);
        }
        setContentView(this.c);
        this.c.n().add(a.a("AdSession.finish_fullscreen_ad", new ah() { // from class: com.adcolony.sdk.b.1
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                b.this.a(afVar);
            }
        }, true));
        this.c.n().add(a.a("AdSession.change_orientation", new ah() { // from class: com.adcolony.sdk.b.2
            @Override // com.adcolony.sdk.ah
            public void a(af afVar) {
                JSONObject jSONObjectC = afVar.c();
                if (y.b(jSONObjectC, "id").equals(b.this.e)) {
                    b.this.a(y.c(jSONObjectC, "orientation"));
                }
            }
        }, true));
        this.c.o().add("AdSession.finish_fullscreen_ad");
        this.c.o().add("AdSession.change_orientation");
        a(this.d);
        if (!this.c.t()) {
            JSONObject jSONObjectA = y.a();
            y.a(jSONObjectA, "id", this.c.b());
            y.b(jSONObjectA, "screen_width", this.c.q());
            y.b(jSONObjectA, "screen_height", this.c.p());
            new aa.a().a("AdSession.on_fullscreen_ad_started").a(aa.b);
            new af("AdSession.on_fullscreen_ad_started", this.c.c(), jSONObjectA).b();
            this.c.c(true);
            return;
        }
        a();
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        a(this.h);
        this.h = false;
    }

    void a(boolean z) {
        this.m = a.a().m().g().get(this.e);
        Iterator<Map.Entry<Integer, ax>> it = this.c.e().entrySet().iterator();
        while (it.hasNext() && !isFinishing()) {
            ax value = it.next().getValue();
            if (!value.j() && value.i().isPlaying()) {
                value.f();
            }
        }
        if (this.m != null) {
            this.m.a();
        }
        AdColonyInterstitial adColonyInterstitialU = a.a().u();
        if (adColonyInterstitialU != null && adColonyInterstitialU.g() && adColonyInterstitialU.h().e() != null && z && this.k) {
            adColonyInterstitialU.h().b("pause");
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        a();
        b(this.h);
        this.h = true;
        this.l = true;
    }

    void b(boolean z) {
        Iterator<Map.Entry<Integer, ax>> it = this.c.e().entrySet().iterator();
        while (it.hasNext()) {
            ax value = it.next().getValue();
            if (!value.j() && !value.i().isPlaying() && !a.a().r().c()) {
                value.e();
            }
        }
        if (this.m != null) {
            this.m.b();
        }
        AdColonyInterstitial adColonyInterstitialU = a.a().u();
        if (adColonyInterstitialU == null || !adColonyInterstitialU.g() || adColonyInterstitialU.h().e() == null) {
            return;
        }
        if ((!z || (z && !this.k)) && this.l) {
            adColonyInterstitialU.h().b("resume");
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        if (hasFocus && this.h) {
            a.a().l().c(true);
            b(this.h);
            this.k = true;
        } else if (!hasFocus && this.h) {
            new aa.a().a("Activity is active but window does not have focus, pausing.").a(aa.d);
            a.a().l().b(true);
            a(this.h);
            this.k = false;
        }
    }

    public void safedk_b_onDestroy_4fa0bae9f43071f45b2338d0bbcfa30e() {
        super.onDestroy();
        if (a.b() && this.c != null && !this.g) {
            if ((Build.VERSION.SDK_INT < 24 || !aw.g()) && !this.c.s()) {
                JSONObject jSONObjectA = y.a();
                y.a(jSONObjectA, "id", this.c.b());
                new af("AdSession.on_error", this.c.c(), jSONObjectA).b();
                this.i = true;
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration new_config) {
        super.onConfigurationChanged(new_config);
        a();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        JSONObject jSONObjectA = y.a();
        y.a(jSONObjectA, "id", this.c.b());
        new af("AdSession.on_back_button", this.c.c(), jSONObjectA).b();
    }

    void a() {
        l lVarA = a.a();
        if (this.c == null) {
            this.c = lVarA.s();
        }
        if (this.c != null) {
            this.c.b(false);
            if (aw.g()) {
                this.c.b(true);
            }
            int iQ = lVarA.c.q();
            int iR = this.j ? lVarA.c.r() - aw.b(a.c()) : lVarA.c.r();
            if (iQ > 0 && iR > 0) {
                JSONObject jSONObjectA = y.a();
                y.b(jSONObjectA, "screen_width", iQ);
                y.b(jSONObjectA, "screen_height", iR);
                y.a(jSONObjectA, "ad_session_id", this.c.b());
                y.b(jSONObjectA, "id", this.c.d());
                this.c.setLayoutParams(new FrameLayout.LayoutParams(iQ, iR));
                this.c.b(iQ);
                this.c.a(iR);
                new af("AdContainer.on_orientation_change", this.c.c(), jSONObjectA).b();
            }
        }
    }

    void a(af afVar) {
        int iC = y.c(afVar.c(), "status");
        if ((iC == 5 || iC == 0 || iC == 6 || iC == 1) && !this.g) {
            l lVarA = a.a();
            o oVarR = lVarA.r();
            lVarA.b(afVar);
            if (oVarR.b() != null) {
                oVarR.b().dismiss();
                oVarR.a((AlertDialog) null);
            }
            if (!this.i) {
                finish();
            }
            this.g = true;
            ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            lVarA.c(false);
            JSONObject jSONObjectA = y.a();
            y.a(jSONObjectA, "id", this.c.b());
            new af("AdSession.on_close", this.c.c(), jSONObjectA).b();
            lVarA.a((c) null);
            lVarA.a((AdColonyInterstitial) null);
            lVarA.a((az) null);
            a.a().m().c().remove(this.c.b());
        }
    }

    void a(int i) {
        switch (i) {
            case 0:
                setRequestedOrientation(7);
                break;
            case 1:
                setRequestedOrientation(6);
                break;
            default:
                setRequestedOrientation(4);
                break;
        }
        this.d = i;
    }
}
