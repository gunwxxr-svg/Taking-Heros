package com.applovin.impl.adview;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.RelativeLayout;
import com.applovin.impl.sdk.ei;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
class ar extends Dialog implements aq {
    private final Activity a;
    private final AppLovinSdk b;
    private final AppLovinLogger c;
    private final n d;
    private final com.applovin.impl.sdk.l e;
    private final String f;
    private RelativeLayout g;
    private ak h;

    ar(com.applovin.impl.sdk.l lVar, String str, n nVar, Activity activity, AppLovinSdk appLovinSdk) {
        super(activity, R.style.Theme.Translucent.NoTitleBar);
        if (lVar == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (nVar == null) {
            throw new IllegalArgumentException("No main view specified");
        }
        if (appLovinSdk == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        if (activity == null) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.b = appLovinSdk;
        this.c = appLovinSdk.getLogger();
        this.a = activity;
        this.d = nVar;
        this.e = lVar;
        this.f = str;
        requestWindowFeature(1);
        setCancelable(false);
    }

    private int a(int i) {
        return AppLovinSdkUtils.dpToPx(this.a, i);
    }

    private void a(al alVar) {
        if (this.h != null) {
            this.c.w("ExpandedAdDialog", "Attempting to create duplicate close button");
            return;
        }
        this.h = ak.a(this.b, getContext(), alVar);
        this.h.setVisibility(8);
        this.h.setOnClickListener(new av(this));
        this.h.setClickable(false);
        ei eiVar = new ei(this.b);
        int iA = a(eiVar.R());
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iA, iA);
        layoutParams.addRule(10);
        layoutParams.addRule(eiVar.U() ? 9 : 11);
        this.h.a(iA);
        int iA2 = a(eiVar.T());
        int iA3 = a(eiVar.S());
        layoutParams.setMargins(iA3, iA2, iA3, 0);
        RelativeLayout relativeLayout = this.g;
        ak akVar = this.h;
        if (akVar != null) {
            relativeLayout.addView(akVar, layoutParams);
        }
        this.h.bringToFront();
        int iA4 = a(eiVar.V());
        View view = new View(this.a);
        view.setBackgroundColor(0);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iA + iA4, iA + iA4);
        layoutParams2.addRule(10);
        layoutParams2.addRule(eiVar.U() ? 9 : 11);
        layoutParams2.setMargins(iA3 - a(5), iA2 - a(5), iA3 - a(5), 0);
        view.setOnClickListener(new aw(this));
        RelativeLayout relativeLayout2 = this.g;
        if (view != null) {
            relativeLayout2.addView(view, layoutParams2);
        }
        view.bringToFront();
    }

    private void b() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        this.d.setLayoutParams(layoutParams);
        this.g = new RelativeLayout(this.a);
        this.g.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        this.g.setBackgroundColor(-1157627904);
        RelativeLayout relativeLayout = this.g;
        n nVar = this.d;
        if (nVar != null) {
            relativeLayout.addView(nVar);
        }
        if (!this.e.j()) {
            a(this.e.k());
            d();
        }
        setContentView(this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        this.d.a("javascript:al_onCloseTapped();", new as(this));
    }

    private void d() {
        this.a.runOnUiThread(new ax(this));
    }

    public com.applovin.impl.sdk.l a() {
        return this.e;
    }

    @Override // android.app.Dialog, android.content.DialogInterface, com.applovin.impl.adview.aq
    public void dismiss() {
        com.applovin.impl.sdk.f fVarC = this.d.c();
        if (fVarC != null) {
            fVarC.e();
        }
        this.a.runOnUiThread(new au(this));
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        this.d.a("javascript:al_onBackPressed();", new at(this));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b();
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        try {
            Window window = getWindow();
            if (window != null) {
                window.setFlags(this.a.getWindow().getAttributes().flags, this.a.getWindow().getAttributes().flags);
                if (this.e.G()) {
                    window.addFlags(16777216);
                }
            } else {
                this.c.e("ExpandedAdDialog", "Unable to turn on hardware acceleration - window is null");
            }
        } catch (Throwable th) {
            this.c.e("ExpandedAdDialog", "Setting window flags failed.", th);
        }
    }
}
