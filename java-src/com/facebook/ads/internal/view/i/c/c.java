package com.facebook.ads.internal.view.i.c;

import android.content.Context;
import android.widget.TextView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class c extends com.facebook.ads.internal.view.i.a.c {
    private final TextView a;
    private final String b;
    private final com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.o> c;

    /* JADX WARN: Illegal instructions before constructor call */
    public c(Context context, String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, str, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private c(Context p1, String p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/i/c/c;-><init>(Landroid/content/Context;Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.c = new com.facebook.ads.internal.o.f<com.facebook.ads.internal.view.i.b.o>() { // from class: com.facebook.ads.internal.view.i.c.c.1
            @Override // com.facebook.ads.internal.o.f
            public Class<com.facebook.ads.internal.view.i.b.o> a() {
                return com.facebook.ads.internal.view.i.b.o.class;
            }

            @Override // com.facebook.ads.internal.o.f
            public void a(com.facebook.ads.internal.view.i.b.o oVar) {
                if (c.a(c.this) == null) {
                    return;
                }
                c.d(c.this).setText(c.a(c.this, c.b(c.this).getDuration() - c.c(c.this).getCurrentPositionInMillis()));
            }
        };
        this.a = new TextView(p1);
        this.b = p2;
        TextView textView = this.a;
        if (textView != null) {
            addView(textView);
        }
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a a(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;->a(Lcom/facebook/ads/internal/view/i/c/c;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/c;->a(Lcom/facebook/ads/internal/view/i/c/c;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_c_a_27b522e8e6c1c33cfa98215980bdf204 = safedk_c_a_27b522e8e6c1c33cfa98215980bdf204(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/c;->a(Lcom/facebook/ads/internal/view/i/c/c;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_c_a_27b522e8e6c1c33cfa98215980bdf204;
    }

    static /* synthetic */ String a(c cVar, long j) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;->a(Lcom/facebook/ads/internal/view/i/c/c;J)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/c;->a(Lcom/facebook/ads/internal/view/i/c/c;J)Ljava/lang/String;");
        String strSafedk_c_a_cb1965e1522b9289f0aacbb70e273200 = safedk_c_a_cb1965e1522b9289f0aacbb70e273200(cVar, j);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/c;->a(Lcom/facebook/ads/internal/view/i/c/c;J)Ljava/lang/String;");
        return strSafedk_c_a_cb1965e1522b9289f0aacbb70e273200;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a b(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;->b(Lcom/facebook/ads/internal/view/i/c/c;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/c;->b(Lcom/facebook/ads/internal/view/i/c/c;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_c_b_6a7d580bd1ab8ce547a1e8879e9b9f88 = safedk_c_b_6a7d580bd1ab8ce547a1e8879e9b9f88(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/c;->b(Lcom/facebook/ads/internal/view/i/c/c;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_c_b_6a7d580bd1ab8ce547a1e8879e9b9f88;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a c(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;->c(Lcom/facebook/ads/internal/view/i/c/c;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/c;->c(Lcom/facebook/ads/internal/view/i/c/c;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_c_c_03b64d69c5ababb2221ad4cda1da552d = safedk_c_c_03b64d69c5ababb2221ad4cda1da552d(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/c;->c(Lcom/facebook/ads/internal/view/i/c/c;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_c_c_03b64d69c5ababb2221ad4cda1da552d;
    }

    static /* synthetic */ TextView d(c cVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;->d(Lcom/facebook/ads/internal/view/i/c/c;)Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/c;->d(Lcom/facebook/ads/internal/view/i/c/c;)Landroid/widget/TextView;");
        TextView textViewSafedk_c_d_2a754b0c2bed9725132e4bf91fbbd613 = safedk_c_d_2a754b0c2bed9725132e4bf91fbbd613(cVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/c;->d(Lcom/facebook/ads/internal/view/i/c/c;)Landroid/widget/TextView;");
        return textViewSafedk_c_d_2a754b0c2bed9725132e4bf91fbbd613;
    }

    static com.facebook.ads.internal.view.i.a safedk_c_a_27b522e8e6c1c33cfa98215980bdf204(c p0) {
        return p0.getVideoView();
    }

    static String safedk_c_a_cb1965e1522b9289f0aacbb70e273200(c p0, long p1) {
        if (p1 <= 0) {
            return "00:00";
        }
        long minutes = TimeUnit.MILLISECONDS.toMinutes(p1);
        long seconds = TimeUnit.MILLISECONDS.toSeconds(p1 % 60000);
        return p0.b.isEmpty() ? String.format(Locale.US, "%02d:%02d", Long.valueOf(minutes), Long.valueOf(seconds)) : p0.b.replace("{{REMAINING_TIME}}", String.format(Locale.US, "%02d:%02d", Long.valueOf(minutes), Long.valueOf(seconds)));
    }

    static com.facebook.ads.internal.view.i.a safedk_c_b_6a7d580bd1ab8ce547a1e8879e9b9f88(c p0) {
        return p0.getVideoView();
    }

    static com.facebook.ads.internal.view.i.a safedk_c_c_03b64d69c5ababb2221ad4cda1da552d(c p0) {
        return p0.getVideoView();
    }

    static TextView safedk_c_d_2a754b0c2bed9725132e4bf91fbbd613(c p0) {
        return p0.a;
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;->a()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.a();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/c;->a()V");
        safedk_c_a_1e50194149439db15884ce13fe50de00();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/c;->a()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c
    protected void b() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;->b()V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.b();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/c;->b()V");
        safedk_c_b_b47e3c3486cb37a12b4b41a16439305c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/c;->b()V");
    }

    @Override // com.facebook.ads.internal.view.i.a.c, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_c_a_1e50194149439db15884ce13fe50de00() {
        super.a();
        if (getVideoView() != null) {
            getVideoView().getEventBus().a(this.c);
        }
    }

    protected void safedk_c_b_b47e3c3486cb37a12b4b41a16439305c() {
        if (getVideoView() != null) {
            getVideoView().getEventBus().b(this.c);
        }
        super.b();
    }

    public void safedk_c_setCountdownTextColor_2c8b2e2338114a64823dc70ff893c934(int p0) {
        this.a.setTextColor(p0);
    }

    public void setCountdownTextColor(int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/i/c/c;->setCountdownTextColor(I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/i/c/c;->setCountdownTextColor(I)V");
            safedk_c_setCountdownTextColor_2c8b2e2338114a64823dc70ff893c934(i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/i/c/c;->setCountdownTextColor(I)V");
        }
    }
}
