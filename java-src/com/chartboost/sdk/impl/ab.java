package com.chartboost.sdk.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chartboost.sdk.Libraries.CBUtility;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ViewConstructor"})
public class ab extends RelativeLayout implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {
    private static final CharSequence k = null;
    final RelativeLayout a;
    final aa b;
    final aa c;
    final az d;
    final TextView e;
    final x f;
    final av g;
    final v h;
    final Handler i;
    final Runnable j;
    private boolean l;
    private boolean m;
    private final Runnable n;
    private final Runnable o;

    static {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;-><clinit>()V");
            safedk_ab_clinit_49da3b655568f2af6f65cee9da3ea0a6();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ab(Context context, v vVar) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, vVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
    }

    public void a() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->a()V");
            safedk_ab_a_525fc4fe7fb9bdfc4f465c16664800af();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->a()V");
        }
    }

    public void a(int i) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->a(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->a(I)V");
            safedk_ab_a_f0a2cfa6a691de865335323701b9511e(i);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->a(I)V");
        }
    }

    public void a(String str) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->a(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->a(Ljava/lang/String;)V");
            safedk_ab_a_d68a01323cdfedbba29203b825f46cd9(str);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->a(Ljava/lang/String;)V");
        }
    }

    void a(boolean z) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->a(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->a(Z)V");
            safedk_ab_a_da0f9044ae8207e3b8cac63ff7199cd7(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->a(Z)V");
        }
    }

    protected void a(boolean z, boolean z2) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->a(ZZ)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->a(ZZ)V");
            safedk_ab_a_df0846e989881b8a9c0bad391c9d9e07(z, z2);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->a(ZZ)V");
        }
    }

    public av.a b() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->b()Lcom/chartboost/sdk/impl/av$a;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->b()Lcom/chartboost/sdk/impl/av$a;");
        av.a aVarSafedk_ab_b_cba5fd9243205dfa79153635dca9e9a6 = safedk_ab_b_cba5fd9243205dfa79153635dca9e9a6();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->b()Lcom/chartboost/sdk/impl/av$a;");
        return aVarSafedk_ab_b_cba5fd9243205dfa79153635dca9e9a6;
    }

    public void b(boolean z) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->b(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->b(Z)V");
            safedk_ab_b_fae58b473ab33dfdeab8f95248a8caa3(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->b(Z)V");
        }
    }

    public x c() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->c()Lcom/chartboost/sdk/impl/x;");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return (x) DexBridge.generateEmptyObject("Lcom/chartboost/sdk/impl/x;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->c()Lcom/chartboost/sdk/impl/x;");
        x xVarSafedk_ab_c_cf68ddffe4da854a52c0388cb0282e04 = safedk_ab_c_cf68ddffe4da854a52c0388cb0282e04();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->c()Lcom/chartboost/sdk/impl/x;");
        return xVarSafedk_ab_c_cf68ddffe4da854a52c0388cb0282e04;
    }

    public void c(boolean z) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->c(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->c(Z)V");
            safedk_ab_c_3a8b5bf889c67a149c81c7b4112a705f(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->c(Z)V");
        }
    }

    public void d() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->d()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->d()V");
            safedk_ab_d_4428f3c6f62e89f67d9f8e703a750cfa();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->d()V");
        }
    }

    public void d(boolean z) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->d(Z)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->d(Z)V");
            safedk_ab_d_15234cccdbb905c149e499d5145042e5(z);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->d(Z)V");
        }
    }

    public void e() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->e()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->e()V");
            safedk_ab_e_f44e377adc92e33735ce5f8afeb580d0();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->e()V");
        }
    }

    public void f() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->f()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->f()V");
            safedk_ab_f_eb1c10cad2fea61726fae4d3768437c6();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->f()V");
        }
    }

    public void g() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->g()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->g()V");
            safedk_ab_g_a33a42c2cb71101e542013abfdd79512();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->g()V");
        }
    }

    public void h() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->h()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->h()V");
            safedk_ab_h_a8b8a33bf66b69d296ba8f7f985bf41d();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->h()V");
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer arg0) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->onCompletion(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->onCompletion(Landroid/media/MediaPlayer;)V");
            safedk_ab_onCompletion_5051e8c89c95e51680e0c9044dbb7b42(arg0);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->onCompletion(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->onDetachedFromWindow()V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onDetachedFromWindow();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->onDetachedFromWindow()V");
        safedk_ab_onDetachedFromWindow_cbdd456e3206779191ffafd6c2fd4ce2();
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->onDetachedFromWindow()V");
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->onError(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->onError(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_ab_onError_9f4fc14f1861fff51afaa820769a4958 = safedk_ab_onError_9f4fc14f1861fff51afaa820769a4958(mp, what, extra);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->onError(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_ab_onError_9f4fc14f1861fff51afaa820769a4958;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->onPrepared(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->onPrepared(Landroid/media/MediaPlayer;)V");
            safedk_ab_onPrepared_9f21cb9365419923e72ff3f5065deb20(mp);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->onPrepared(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent e) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.onTouchEvent(e);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_ab_onTouchEvent_e4594bd2529dfd6381fa10a837876ff6 = safedk_ab_onTouchEvent_e4594bd2529dfd6381fa10a837876ff6(e);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_ab_onTouchEvent_e4594bd2529dfd6381fa10a837876ff6;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;->setEnabled(Z)V");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
            super.setEnabled(enabled);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab;->setEnabled(Z)V");
        safedk_ab_setEnabled_0b35b9067fa4e9c52afdbe7ece59c851(enabled);
        startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab;->setEnabled(Z)V");
    }

    static void safedk_ab_clinit_49da3b655568f2af6f65cee9da3ea0a6() {
        k = "00:00";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ab(Context p1, v p2, StartTimeStats p3) {
        super(p1);
        Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/ab;-><init>(Landroid/content/Context;Lcom/chartboost/sdk/impl/v;)V")) {
            return;
        }
        super(p1);
        this.l = false;
        this.m = false;
        this.n = new Runnable() { // from class: com.chartboost.sdk.impl.ab.2
            @Override // java.lang.Runnable
            public void run() {
                ab.this.a(false);
            }
        };
        this.o = new Runnable() { // from class: com.chartboost.sdk.impl.ab.3
            @Override // java.lang.Runnable
            public void run() {
                if (ab.this.b != null) {
                    ab.this.b.setVisibility(8);
                }
                if (ab.this.h.M) {
                    ab.this.f.setVisibility(8);
                }
                ab.this.c.setVisibility(8);
                if (ab.this.d != null) {
                    ab.this.d.setEnabled(false);
                }
            }
        };
        this.j = new Runnable() { // from class: com.chartboost.sdk.impl.ab.4
            private int b = 0;

            @Override // java.lang.Runnable
            public void run() {
                v.a aVarE = ab.this.h.e();
                if (aVarE != null) {
                    if (ab.this.g.a().e()) {
                        int iD = ab.this.g.a().d();
                        if (iD > 0) {
                            ab.this.h.v = iD;
                            if (ab.this.h.v / 1000.0f > 0.0f && !ab.this.h.t()) {
                                ab.this.h.r();
                                ab.this.h.a(true);
                            }
                        }
                        float fC = iD / ab.this.g.a().c();
                        if (ab.this.h.M) {
                            ab.this.f.a(fC);
                        }
                        int i = iD / 1000;
                        if (this.b != i) {
                            this.b = i;
                            ab.this.e.setText(String.format(Locale.US, "%02d:%02d", Integer.valueOf(i / 60), Integer.valueOf(i % 60)));
                        }
                    }
                    if (aVarE.f()) {
                        az azVarD = aVarE.d(true);
                        if (azVarD.getVisibility() == 8) {
                            ab.this.h.a(true, azVarD);
                            azVarD.setEnabled(true);
                        }
                    }
                    ab.this.i.removeCallbacks(ab.this.j);
                    ab.this.i.postDelayed(ab.this.j, 16L);
                }
            }
        };
        this.h = p2;
        this.i = p2.a;
        JSONObject jSONObjectG = p2.g();
        float f = p1.getResources().getDisplayMetrics().density;
        int iRound = Math.round(f * 10.0f);
        com.chartboost.sdk.g gVarA = com.chartboost.sdk.g.a();
        this.g = (av) gVarA.a(new av(p1));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        View view = this.g;
        if (view != null) {
            addView(view, layoutParams);
        }
        this.a = (RelativeLayout) gVarA.a(new RelativeLayout(p1));
        if (jSONObjectG != null && !jSONObjectG.isNull("video-click-button")) {
            this.b = (aa) gVarA.a(new aa(p1));
            this.b.setVisibility(8);
            this.d = new AnonymousClass1(this, p1);
            this.d.a(ImageView.ScaleType.FIT_CENTER);
            com.chartboost.sdk.Libraries.h hVar = p2.I;
            Point pointB = p2.b("video-click-button");
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = Math.round(pointB.x / hVar.f());
            layoutParams2.topMargin = Math.round(pointB.y / hVar.f());
            p2.a(layoutParams2, hVar, 1.0f);
            this.d.a(hVar);
            aa aaVar = this.b;
            az azVar = this.d;
            if (azVar != null) {
                aaVar.addView(azVar, layoutParams2);
            }
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, Math.round(layoutParams2.height + (10.0f * f)));
            layoutParams3.addRule(10);
            RelativeLayout relativeLayout = this.a;
            aa aaVar2 = this.b;
            if (aaVar2 != null) {
                relativeLayout.addView(aaVar2, layoutParams3);
            }
        } else {
            this.b = null;
            this.d = null;
        }
        this.c = (aa) gVarA.a(new aa(p1));
        this.c.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, Math.round(32.5f * f));
        layoutParams4.addRule(12);
        RelativeLayout relativeLayout2 = this.a;
        aa aaVar3 = this.c;
        if (aaVar3 != null) {
            relativeLayout2.addView(aaVar3, layoutParams4);
        }
        this.c.setGravity(16);
        this.c.setPadding(iRound, iRound, iRound, iRound);
        this.e = (TextView) gVarA.a(new TextView(p1));
        this.e.setTextColor(-1);
        this.e.setTextSize(2, 11.0f);
        this.e.setText(k);
        this.e.setPadding(0, 0, iRound, 0);
        this.e.setSingleLine();
        this.e.measure(0, 0);
        int measuredWidth = this.e.getMeasuredWidth();
        this.e.setGravity(17);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(measuredWidth, -1);
        aa aaVar4 = this.c;
        TextView textView = this.e;
        if (textView != null) {
            aaVar4.addView(textView, layoutParams5);
        }
        this.f = (x) gVarA.a(new x(p1));
        this.f.setVisibility(8);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, Math.round(10.0f * f));
        layoutParams6.setMargins(0, CBUtility.a(1, p1), 0, 0);
        aa aaVar5 = this.c;
        x xVar = this.f;
        if (xVar != null) {
            aaVar5.addView(xVar, layoutParams6);
        }
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams7.addRule(6, this.g.getId());
        layoutParams7.addRule(8, this.g.getId());
        layoutParams7.addRule(5, this.g.getId());
        layoutParams7.addRule(7, this.g.getId());
        View view2 = this.a;
        if (view2 != null) {
            addView(view2, layoutParams7);
        }
        a();
    }

    /* JADX INFO: renamed from: com.chartboost.sdk.impl.ab$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass1 extends az {
        final /* synthetic */ ab a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass1(ab abVar, Context context) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab$1;-><init>(Lcom/chartboost/sdk/impl/ab;Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(abVar, context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab$1;-><init>(Lcom/chartboost/sdk/impl/ab;Landroid/content/Context;)V");
        }

        @Override // com.chartboost.sdk.impl.az
        protected void a(MotionEvent motionEvent) {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab$1;->a(Landroid/view/MotionEvent;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/impl/ab$1;->a(Landroid/view/MotionEvent;)V");
                safedk_ab$1_a_3e0099f80e2cc7104bace9e25bf240a3(motionEvent);
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/impl/ab$1;->a(Landroid/view/MotionEvent;)V");
            }
        }

        @Override // com.chartboost.sdk.impl.az, android.widget.RelativeLayout, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private AnonymousClass1(ab p1, Context p2, StartTimeStats p3) {
            super(p2);
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/impl/ab$1;-><init>(Lcom/chartboost/sdk/impl/ab;Landroid/content/Context;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.chartboost|Lcom/chartboost/sdk/impl/ab$1;-><init>(Lcom/chartboost/sdk/impl/ab;Landroid/content/Context;)V")) {
                this.a = p1;
                super(p2);
            } else {
                this.a = p1;
            }
        }

        protected void safedk_ab$1_a_3e0099f80e2cc7104bace9e25bf240a3(MotionEvent p0) {
            this.a.h.b(com.chartboost.sdk.Libraries.e.a(com.chartboost.sdk.Libraries.e.a("x", Float.valueOf(p0.getX())), com.chartboost.sdk.Libraries.e.a("y", Float.valueOf(p0.getY())), com.chartboost.sdk.Libraries.e.a(com.my.target.i.WIDTH, Integer.valueOf(this.a.d.getWidth())), com.chartboost.sdk.Libraries.e.a(com.my.target.i.HEIGHT, Integer.valueOf(this.a.d.getHeight()))));
        }
    }

    public void safedk_ab_setEnabled_0b35b9067fa4e9c52afdbe7ece59c851(boolean p0) {
        super.setEnabled(p0);
        if (this.d != null) {
            this.d.setEnabled(p0);
        }
        if (p0) {
            b(false);
        }
    }

    public void safedk_ab_onDetachedFromWindow_cbdd456e3206779191ffafd6c2fd4ce2() {
        super.onDetachedFromWindow();
        this.i.removeCallbacks(this.j);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public boolean safedk_ab_onTouchEvent_e4594bd2529dfd6381fa10a837876ff6(MotionEvent p0) {
        if (!this.g.a().e() || p0.getActionMasked() != 0) {
            return false;
        }
        if (this.h == null) {
            return true;
        }
        a(true);
        return true;
    }

    public void safedk_ab_onCompletion_5051e8c89c95e51680e0c9044dbb7b42(MediaPlayer p0) {
        this.h.v = this.g.a().c();
        if (this.h.e() != null) {
            this.h.e().e();
        }
    }

    public void safedk_ab_onPrepared_9f21cb9365419923e72ff3f5065deb20(MediaPlayer p0) {
        this.h.w = this.g.a().c();
        this.h.e().a(true);
    }

    public boolean safedk_ab_onError_9f4fc14f1861fff51afaa820769a4958(MediaPlayer p0, int p1, int p2) {
        this.h.v();
        return false;
    }

    void safedk_ab_a_da0f9044ae8207e3b8cac63ff7199cd7(boolean p0) {
        a(!this.l, p0);
    }

    protected void safedk_ab_a_df0846e989881b8a9c0bad391c9d9e07(boolean p0, boolean p1) {
        this.i.removeCallbacks(this.n);
        this.i.removeCallbacks(this.o);
        if (this.h.y && this.h.p() && p0 != this.l) {
            this.l = p0;
            AlphaAnimation alphaAnimation = this.l ? new AlphaAnimation(0.0f, 1.0f) : new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation.setDuration(p1 ? 100L : 200L);
            alphaAnimation.setFillAfter(true);
            if (!this.m && this.b != null) {
                this.b.setVisibility(0);
                this.b.startAnimation(alphaAnimation);
                if (this.d != null) {
                    this.d.setEnabled(true);
                }
            }
            if (this.h.M) {
                this.f.setVisibility(0);
            }
            this.c.setVisibility(0);
            this.c.startAnimation(alphaAnimation);
            if (this.l) {
                this.i.postDelayed(this.n, RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS);
            } else {
                this.i.postDelayed(this.o, alphaAnimation.getDuration());
            }
        }
    }

    public void safedk_ab_b_fae58b473ab33dfdeab8f95248a8caa3(boolean p0) {
        this.i.removeCallbacks(this.n);
        this.i.removeCallbacks(this.o);
        if (p0) {
            if (!this.m && this.b != null) {
                this.b.setVisibility(0);
            }
            if (this.h.M) {
                this.f.setVisibility(0);
            }
            this.c.setVisibility(0);
            if (this.d != null) {
                this.d.setEnabled(true);
            }
        } else {
            if (this.b != null) {
                this.b.clearAnimation();
                this.b.setVisibility(8);
            }
            this.c.clearAnimation();
            if (this.h.M) {
                this.f.setVisibility(8);
            }
            this.c.setVisibility(8);
            if (this.d != null) {
                this.d.setEnabled(false);
            }
        }
        this.l = p0;
    }

    public void safedk_ab_c_3a8b5bf889c67a149c81c7b4112a705f(boolean p0) {
        setBackgroundColor(p0 ? -16777216 : 0);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        if (!p0) {
            layoutParams.addRule(6, this.g.getId());
            layoutParams.addRule(8, this.g.getId());
            layoutParams.addRule(5, this.g.getId());
            layoutParams.addRule(7, this.g.getId());
        }
        this.a.setLayoutParams(layoutParams);
        if (this.b != null) {
            this.b.setGravity(8388627);
            this.b.requestLayout();
        }
    }

    public void safedk_ab_a_525fc4fe7fb9bdfc4f465c16664800af() {
        c(CBUtility.a(CBUtility.a()));
    }

    public av.a safedk_ab_b_cba5fd9243205dfa79153635dca9e9a6() {
        return this.g.a();
    }

    public x safedk_ab_c_cf68ddffe4da854a52c0388cb0282e04() {
        return this.f;
    }

    public void safedk_ab_a_f0a2cfa6a691de865335323701b9511e(int p0) {
        if (this.b != null) {
            this.b.setBackgroundColor(p0);
        }
        this.c.setBackgroundColor(p0);
    }

    public void safedk_ab_d_4428f3c6f62e89f67d9f8e703a750cfa() {
        if (this.b != null) {
            this.b.setVisibility(8);
        }
        this.m = true;
        if (this.d != null) {
            this.d.setEnabled(false);
        }
    }

    public void safedk_ab_d_15234cccdbb905c149e499d5145042e5(boolean p0) {
        this.e.setVisibility(p0 ? 0 : 8);
    }

    public void safedk_ab_a_d68a01323cdfedbba29203b825f46cd9(String p0) {
        this.g.a().a((MediaPlayer.OnCompletionListener) this);
        this.g.a().a((MediaPlayer.OnErrorListener) this);
        this.g.a().a((MediaPlayer.OnPreparedListener) this);
        this.g.a().a(Uri.parse(p0));
    }

    public void safedk_ab_e_f44e377adc92e33735ce5f8afeb580d0() {
        this.i.postDelayed(new Runnable() { // from class: com.chartboost.sdk.impl.ab.5
            @Override // java.lang.Runnable
            public void run() {
                ab.this.g.setVisibility(0);
            }
        }, 500L);
        this.g.a().a();
        this.i.removeCallbacks(this.j);
        this.i.postDelayed(this.j, 16L);
    }

    public void safedk_ab_f_eb1c10cad2fea61726fae4d3768437c6() {
        if (this.g.a().e()) {
            this.h.v = this.g.a().d();
            this.g.a().b();
        }
        if (this.h.e().e.getVisibility() == 0) {
            this.h.e().e.postInvalidate();
        }
        this.i.removeCallbacks(this.j);
    }

    public void safedk_ab_g_a33a42c2cb71101e542013abfdd79512() {
        if (this.g.a().e()) {
            this.h.v = this.g.a().d();
        }
        this.g.a().b();
        this.i.removeCallbacks(this.j);
    }

    public void safedk_ab_h_a8b8a33bf66b69d296ba8f7f985bf41d() {
        this.g.setVisibility(8);
        invalidate();
    }
}
