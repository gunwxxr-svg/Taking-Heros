package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.facebook.ads.internal.view.i.a.c {
    private final String a;
    private final TextView b;
    private final com.facebook.ads.internal.s.c c;
    private final String d;
    private final Paint e;
    private final RectF f;

    /* JADX WARN: Illegal instructions before constructor call */
    public e(Context context, String str, com.facebook.ads.internal.s.c cVar, String str2, String str3) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, cVar, str2, str3, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/e;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private e(Context p1, String p2, com.facebook.ads.internal.s.c p3, String p4, String p5, StartTimeStats p6) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/e;-><init>(Landroid/content/Context;Ljava/lang/String;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.a = p2;
        this.c = p3;
        this.d = p4;
        DisplayMetrics displayMetrics = p1.getResources().getDisplayMetrics();
        this.b = new TextView(getContext());
        this.b.setTextColor(-3355444);
        this.b.setTextSize(16.0f);
        this.b.setPadding((int) (displayMetrics.density * 6.0f), (int) (displayMetrics.density * 4.0f), (int) (displayMetrics.density * 6.0f), (int) (displayMetrics.density * 4.0f));
        this.e = new Paint();
        this.e.setStyle(Paint.Style.FILL);
        this.e.setColor(-16777216);
        this.e.setAlpha(178);
        this.f = new RectF();
        x.a((View) this, 0);
        this.b.setText(p5);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        TextView textView = this.b;
        if (textView != null) {
            addView(textView, layoutParams);
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a a(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;->a(Lcom/facebook/ads/internal/view/i/c/e;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/e;->a(Lcom/facebook/ads/internal/view/i/c/e;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_e_a_67a597afbd8ba58d1aca97709dce0331 = safedk_e_a_67a597afbd8ba58d1aca97709dce0331(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/e;->a(Lcom/facebook/ads/internal/view/i/c/e;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_e_a_67a597afbd8ba58d1aca97709dce0331;
    }

    static /* synthetic */ String b(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;->b(Lcom/facebook/ads/internal/view/i/c/e;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/e;->b(Lcom/facebook/ads/internal/view/i/c/e;)Ljava/lang/String;");
        String strSafedk_e_b_3f24e448b4e1345ad939d551af935503 = safedk_e_b_3f24e448b4e1345ad939d551af935503(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/e;->b(Lcom/facebook/ads/internal/view/i/c/e;)Ljava/lang/String;");
        return strSafedk_e_b_3f24e448b4e1345ad939d551af935503;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a c(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;->c(Lcom/facebook/ads/internal/view/i/c/e;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/e;->c(Lcom/facebook/ads/internal/view/i/c/e;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_e_c_d817a58924f2b6ca6ac2d36ca4681338 = safedk_e_c_d817a58924f2b6ca6ac2d36ca4681338(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/e;->c(Lcom/facebook/ads/internal/view/i/c/e;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_e_c_d817a58924f2b6ca6ac2d36ca4681338;
    }

    static /* synthetic */ com.facebook.ads.internal.s.c d(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;->d(Lcom/facebook/ads/internal/view/i/c/e;)Lcom/facebook/ads/internal/s/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/e;->d(Lcom/facebook/ads/internal/view/i/c/e;)Lcom/facebook/ads/internal/s/c;");
        com.facebook.ads.internal.s.c cVarSafedk_e_d_8a8f1e790c81d15fc75c3c8d026368d3 = safedk_e_d_8a8f1e790c81d15fc75c3c8d026368d3(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/e;->d(Lcom/facebook/ads/internal/view/i/c/e;)Lcom/facebook/ads/internal/s/c;");
        return cVarSafedk_e_d_8a8f1e790c81d15fc75c3c8d026368d3;
    }

    static /* synthetic */ String e(e eVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;->e(Lcom/facebook/ads/internal/view/i/c/e;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/e;->e(Lcom/facebook/ads/internal/view/i/c/e;)Ljava/lang/String;");
        String strSafedk_e_e_82b342ee6db6af99f2823bf0dbbdb91e = safedk_e_e_82b342ee6db6af99f2823bf0dbbdb91e(eVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/e;->e(Lcom/facebook/ads/internal/view/i/c/e;)Ljava/lang/String;");
        return strSafedk_e_e_82b342ee6db6af99f2823bf0dbbdb91e;
    }

    static com.facebook.ads.internal.view.i.a safedk_e_a_67a597afbd8ba58d1aca97709dce0331(e p0) {
        return p0.getVideoView();
    }

    static String safedk_e_b_3f24e448b4e1345ad939d551af935503(e p0) {
        return p0.a;
    }

    static com.facebook.ads.internal.view.i.a safedk_e_c_d817a58924f2b6ca6ac2d36ca4681338(e p0) {
        return p0.getVideoView();
    }

    static com.facebook.ads.internal.s.c safedk_e_d_8a8f1e790c81d15fc75c3c8d026368d3(e p0) {
        return p0.c;
    }

    static String safedk_e_e_82b342ee6db6af99f2823bf0dbbdb91e(e p0) {
        return p0.d;
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;->a()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/e;->a()V");
        safedk_e_a_bc9f2a54571b28dbe32bc6eb2962f263();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/e;->a()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;->b()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.b();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/e;->b()V");
        safedk_e_b_cec8a9de2a260a6241285d3bbfd3841d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/e;->b()V");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/e;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/e;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_e_onDraw_e87fa93866653465ac53f6db500a9ef7(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/e;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_e_a_bc9f2a54571b28dbe32bc6eb2962f263() {
        super.a();
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.i.c.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (e.a(e.this) == null) {
                    return;
                }
                Uri uri = Uri.parse(e.b(e.this));
                e.c(e.this).getEventBus().a(new com.facebook.ads.internal.view.i.b.b(uri));
                com.facebook.ads.internal.a.b bVarA = com.facebook.ads.internal.a.c.a(e.this.getContext(), e.d(e.this), e.e(e.this), uri, new HashMap());
                if (bVarA != null) {
                    bVarA.a();
                }
            }
        });
    }

    protected void safedk_e_b_cec8a9de2a260a6241285d3bbfd3841d() {
        this.b.setOnClickListener(null);
        super.b();
    }

    protected void safedk_e_onDraw_e87fa93866653465ac53f6db500a9ef7(Canvas p0) {
        this.f.set(0.0f, 0.0f, getWidth(), getHeight());
        p0.drawRoundRect(this.f, 0.0f, 0.0f, this.e);
        super.onDraw(p0);
    }
}
