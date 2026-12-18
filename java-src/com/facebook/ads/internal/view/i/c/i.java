package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class i extends com.facebook.ads.internal.view.i.a.c {
    private final a a;
    private final int b;
    private final String c;
    private final String d;
    private final AtomicBoolean e;
    private final com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.o> f;

    /* JADX INFO: loaded from: classes2.dex */
    private static class a extends TextView {
        private final Paint a;
        private final Paint b;
        private final RectF c;

        /* JADX WARN: Illegal instructions before constructor call */
        public a(Context context) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i$a;-><init>(Landroid/content/Context;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(context, startTimeStats);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i$a;-><init>(Landroid/content/Context;)V");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private a(Context p1, StartTimeStats p2) {
            super(p1);
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i$a;-><init>(Landroid/content/Context;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/i$a;-><init>(Landroid/content/Context;)V")) {
                return;
            }
            super(p1);
            DisplayMetrics displayMetrics = p1.getResources().getDisplayMetrics();
            x.a(this, 0);
            setTextColor(-3355444);
            setPadding((int) (displayMetrics.density * 9.0f), (int) (displayMetrics.density * 5.0f), (int) (displayMetrics.density * 9.0f), (int) (displayMetrics.density * 5.0f));
            setTextSize(18.0f);
            this.a = new Paint();
            this.a.setStyle(Paint.Style.STROKE);
            this.a.setColor(-10066330);
            this.a.setStrokeWidth(1.0f);
            this.a.setAntiAlias(true);
            this.b = new Paint();
            this.b.setStyle(Paint.Style.FILL);
            this.b.setColor(-1895825408);
            this.c = new RectF();
        }

        @Override // android.widget.TextView, android.view.View
        protected void onDraw(Canvas canvas) {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i$a;->onDraw(Landroid/graphics/Canvas;)V");
            if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
                super.onDraw(canvas);
                return;
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i$a;->onDraw(Landroid/graphics/Canvas;)V");
            safedk_i$a_onDraw_a20508ae851cfd7cf22980ae5d55d09b(canvas);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i$a;->onDraw(Landroid/graphics/Canvas;)V");
        }

        @Override // android.widget.TextView, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (DexBridge.isSDKEnabled("com.facebook.ads")) {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            } else {
                setMeasuredDimension(0, 0);
            }
        }

        protected void safedk_i$a_onDraw_a20508ae851cfd7cf22980ae5d55d09b(Canvas p0) {
            if (getText().length() == 0) {
                return;
            }
            int width = getWidth();
            int height = getHeight();
            this.c.set(0, 0, width, height);
            p0.drawRoundRect(this.c, 6.0f, 6.0f, this.b);
            this.c.set(2, 2, width - 2, height - 2);
            p0.drawRoundRect(this.c, 6.0f, 6.0f, this.a);
            super.onDraw(p0);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public i(Context context, int i, String str, String str2) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;-><init>(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, i, str, str2, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;-><init>(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private i(Context p1, int p2, String p3, String p4, StartTimeStats p5) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;-><init>(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/i;-><init>(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.f = new com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.o>() { // from class: com.facebook.ads.internal.view.i.c.i.1
            @Override // com.facebook.ads.internal.o.f
            public Class<com.facebook.ads.internal.view.i.b.o> a() {
                return com.facebook.ads.internal.view.i.b.o.class;
            }

            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.o oVar) {
                if (i.a(i.this).get() || i.b(i.this) == null) {
                    return;
                }
                int iC = i.c(i.this) - (i.d(i.this).getCurrentPositionInMillis() / 1000);
                if (iC > 0) {
                    i.f(i.this).setText(i.e(i.this) + ' ' + iC);
                } else {
                    i.f(i.this).setText(i.g(i.this));
                    i.a(i.this).set(true);
                }
            }
        };
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = new AtomicBoolean(false);
        this.a = new a(p1);
        this.a.setText(this.c + ' ' + p2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        a aVar = this.a;
        if (aVar != null) {
            addView(aVar, layoutParams);
        }
    }

    static /* synthetic */ AtomicBoolean a(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->a(Lcom/facebook/ads/internal/view/i/c/i;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (AtomicBoolean) DexBridge.generateEmptyObject("Ljava/util/concurrent/atomic/AtomicBoolean;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->a(Lcom/facebook/ads/internal/view/i/c/i;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        AtomicBoolean atomicBooleanSafedk_i_a_a24ef54391035e45ad8f72e3d9d7bf5a = safedk_i_a_a24ef54391035e45ad8f72e3d9d7bf5a(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->a(Lcom/facebook/ads/internal/view/i/c/i;)Ljava/util/concurrent/atomic/AtomicBoolean;");
        return atomicBooleanSafedk_i_a_a24ef54391035e45ad8f72e3d9d7bf5a;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a b(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->b(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->b(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_i_b_6e14e83d423b1acbf4fc23eb801e7c4a = safedk_i_b_6e14e83d423b1acbf4fc23eb801e7c4a(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->b(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_i_b_6e14e83d423b1acbf4fc23eb801e7c4a;
    }

    static /* synthetic */ int c(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->c(Lcom/facebook/ads/internal/view/i/c/i;)I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->c(Lcom/facebook/ads/internal/view/i/c/i;)I");
        int iSafedk_i_c_2294bb760dae1c60a6259997d1248a89 = safedk_i_c_2294bb760dae1c60a6259997d1248a89(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->c(Lcom/facebook/ads/internal/view/i/c/i;)I");
        return iSafedk_i_c_2294bb760dae1c60a6259997d1248a89;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a d(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->d(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->d(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_i_d_eb2e7997abdd40bd60f304f8a51b8ad7 = safedk_i_d_eb2e7997abdd40bd60f304f8a51b8ad7(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->d(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_i_d_eb2e7997abdd40bd60f304f8a51b8ad7;
    }

    static /* synthetic */ String e(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->e(Lcom/facebook/ads/internal/view/i/c/i;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->e(Lcom/facebook/ads/internal/view/i/c/i;)Ljava/lang/String;");
        String strSafedk_i_e_db8bf695c36ee56d752f36dc059c8a63 = safedk_i_e_db8bf695c36ee56d752f36dc059c8a63(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->e(Lcom/facebook/ads/internal/view/i/c/i;)Ljava/lang/String;");
        return strSafedk_i_e_db8bf695c36ee56d752f36dc059c8a63;
    }

    static /* synthetic */ a f(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->f(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/c/i$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/c/i$a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->f(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/c/i$a;");
        a aVarSafedk_i_f_085c7eb79cb0c541d90bb94cc90e229f = safedk_i_f_085c7eb79cb0c541d90bb94cc90e229f(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->f(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/c/i$a;");
        return aVarSafedk_i_f_085c7eb79cb0c541d90bb94cc90e229f;
    }

    static /* synthetic */ String g(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->g(Lcom/facebook/ads/internal/view/i/c/i;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->g(Lcom/facebook/ads/internal/view/i/c/i;)Ljava/lang/String;");
        String strSafedk_i_g_96aa4985f79aaaee033ba9eee23feefd = safedk_i_g_96aa4985f79aaaee033ba9eee23feefd(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->g(Lcom/facebook/ads/internal/view/i/c/i;)Ljava/lang/String;");
        return strSafedk_i_g_96aa4985f79aaaee033ba9eee23feefd;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a h(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->h(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->h(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_i_h_c2f13774d90b9172d571b947244372bd = safedk_i_h_c2f13774d90b9172d571b947244372bd(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->h(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_i_h_c2f13774d90b9172d571b947244372bd;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a i(i iVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->i(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->i(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_i_i_be92b1f0aa06ae12f43c36a23fa78a19 = safedk_i_i_be92b1f0aa06ae12f43c36a23fa78a19(iVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->i(Lcom/facebook/ads/internal/view/i/c/i;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_i_i_be92b1f0aa06ae12f43c36a23fa78a19;
    }

    static AtomicBoolean safedk_i_a_a24ef54391035e45ad8f72e3d9d7bf5a(i p0) {
        return p0.e;
    }

    static com.facebook.ads.internal.view.i.a safedk_i_b_6e14e83d423b1acbf4fc23eb801e7c4a(i p0) {
        return p0.getVideoView();
    }

    static int safedk_i_c_2294bb760dae1c60a6259997d1248a89(i p0) {
        return p0.b;
    }

    static com.facebook.ads.internal.view.i.a safedk_i_d_eb2e7997abdd40bd60f304f8a51b8ad7(i p0) {
        return p0.getVideoView();
    }

    static String safedk_i_e_db8bf695c36ee56d752f36dc059c8a63(i p0) {
        return p0.c;
    }

    static a safedk_i_f_085c7eb79cb0c541d90bb94cc90e229f(i p0) {
        return p0.a;
    }

    static String safedk_i_g_96aa4985f79aaaee033ba9eee23feefd(i p0) {
        return p0.d;
    }

    static com.facebook.ads.internal.view.i.a safedk_i_h_c2f13774d90b9172d571b947244372bd(i p0) {
        return p0.getVideoView();
    }

    static com.facebook.ads.internal.view.i.a safedk_i_i_be92b1f0aa06ae12f43c36a23fa78a19(i p0) {
        return p0.getVideoView();
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->a()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->a()V");
        safedk_i_a_eb48039837e305754b8c720ea5335a10();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->a()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    public void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/i;->b()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.b();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/i;->b()V");
        safedk_i_b_99aeb6e93a25172284534d40c655baec();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/i;->b()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_i_a_eb48039837e305754b8c720ea5335a10() {
        super.a();
        if (getVideoView() != null) {
            getVideoView().getEventBus().a(this.f);
        }
        this.a.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.i.c.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!i.a(i.this).get()) {
                    Log.i("SkipPlugin", "User clicked skip before the ads is allowed to skip.");
                } else if (i.h(i.this) != null) {
                    i.i(i.this).f();
                }
            }
        });
    }

    public void safedk_i_b_99aeb6e93a25172284534d40c655baec() {
        if (getVideoView() != null) {
            this.a.setOnClickListener(null);
            getVideoView().getEventBus().b(this.f);
        }
        super.b();
    }
}
