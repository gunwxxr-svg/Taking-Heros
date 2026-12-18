package com.facebook.ads.internal.view.e;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.k;
import com.facebook.ads.internal.w.b.w;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class a extends RelativeLayout {
    private final w a;
    private final String b;
    private com.facebook.ads.internal.view.i.a c;
    private final Paint d;
    private final RectF e;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, w wVar, String str, String str2, int i, com.facebook.ads.internal.view.i.a aVar, com.facebook.ads.internal.s.c cVar, String str3) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/w/b/w;Ljava/lang/String;Ljava/lang/String;ILcom/facebook/ads/internal/view/i/a;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, wVar, str, str2, i, aVar, cVar, str3, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/w/b/w;Ljava/lang/String;Ljava/lang/String;ILcom/facebook/ads/internal/view/i/a;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, w p2, String p3, String p4, int p5, com.facebook.ads.internal.view.i.a p6, final com.facebook.ads.internal.s.c p7, final String p8, StartTimeStats p9) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/w/b/w;Ljava/lang/String;Ljava/lang/String;ILcom/facebook/ads/internal/view/i/a;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/e/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/w/b/w;Ljava/lang/String;Ljava/lang/String;ILcom/facebook/ads/internal/view/i/a;Lcom/facebook/ads/internal/s/c;Ljava/lang/String;)V")) {
            return;
        }
        super(p1);
        this.a = p2;
        this.b = p3;
        this.c = p6;
        TextView textView = new TextView(p1);
        textView.setTextColor(-1);
        textView.setTextSize(16.0f);
        textView.setText(p4);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        setGravity(17);
        if (textView != null) {
            addView(textView);
        }
        this.d = new Paint();
        this.d.setStyle(Paint.Style.FILL);
        this.d.setColor(p5);
        this.e = new RectF();
        x.a((View) this, 0);
        setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.e.a.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    Uri uri = Uri.parse(a.a(a.this));
                    a.b(a.this).getEventBus().a(new com.facebook.ads.internal.view.i.b.b(uri));
                    HashMap map = new HashMap();
                    map.put("touch", k.a(a.c(a.this).e()));
                    com.facebook.ads.internal.a.b bVarA = com.facebook.ads.internal.a.c.a(a.this.getContext(), p7, p8, uri, map);
                    if (bVarA != null) {
                        bVarA.a();
                    }
                } catch (ActivityNotFoundException e) {
                    Log.e(String.valueOf(a.class), "Error while opening " + a.a(a.this), e);
                } catch (Exception e2) {
                    Log.e(String.valueOf(a.class), "Error executing action", e2);
                }
            }
        });
    }

    static /* synthetic */ String a(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a;->a(Lcom/facebook/ads/internal/view/e/a;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a;->a(Lcom/facebook/ads/internal/view/e/a;)Ljava/lang/String;");
        String strSafedk_a_a_b50b8fb2ebab8a29a51d69c70ca222f8 = safedk_a_a_b50b8fb2ebab8a29a51d69c70ca222f8(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a;->a(Lcom/facebook/ads/internal/view/e/a;)Ljava/lang/String;");
        return strSafedk_a_a_b50b8fb2ebab8a29a51d69c70ca222f8;
    }

    static /* synthetic */ com.facebook.ads.internal.view.i.a b(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a;->b(Lcom/facebook/ads/internal/view/e/a;)Lcom/facebook/ads/internal/view/i/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (com.facebook.ads.internal.view.i.a) DexBridge.generateEmptyObject("Lcom/facebook/ads/internal/view/i/a;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a;->b(Lcom/facebook/ads/internal/view/e/a;)Lcom/facebook/ads/internal/view/i/a;");
        com.facebook.ads.internal.view.i.a aVarSafedk_a_b_2bf9d864b05ef0ae44c20bcab81c1dbe = safedk_a_b_2bf9d864b05ef0ae44c20bcab81c1dbe(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a;->b(Lcom/facebook/ads/internal/view/e/a;)Lcom/facebook/ads/internal/view/i/a;");
        return aVarSafedk_a_b_2bf9d864b05ef0ae44c20bcab81c1dbe;
    }

    static /* synthetic */ w c(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a;->c(Lcom/facebook/ads/internal/view/e/a;)Lcom/facebook/ads/internal/w/b/w;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a;->c(Lcom/facebook/ads/internal/view/e/a;)Lcom/facebook/ads/internal/w/b/w;");
        w wVarSafedk_a_c_4129aaca29c7493179198daab0443cf2 = safedk_a_c_4129aaca29c7493179198daab0443cf2(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a;->c(Lcom/facebook/ads/internal/view/e/a;)Lcom/facebook/ads/internal/w/b/w;");
        return wVarSafedk_a_c_4129aaca29c7493179198daab0443cf2;
    }

    static String safedk_a_a_b50b8fb2ebab8a29a51d69c70ca222f8(a p0) {
        return p0.b;
    }

    static com.facebook.ads.internal.view.i.a safedk_a_b_2bf9d864b05ef0ae44c20bcab81c1dbe(a p0) {
        return p0.c;
    }

    static w safedk_a_c_4129aaca29c7493179198daab0443cf2(a p0) {
        return p0.a;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a;->onDraw(Landroid/graphics/Canvas;)V");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onDraw(canvas);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a;->onDraw(Landroid/graphics/Canvas;)V");
        safedk_a_onDraw_62ea213ff014142d5bb8e9c97b3d709b(canvas);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a;->onDraw(Landroid/graphics/Canvas;)V");
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/e/a;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onInterceptTouchEvent(motionEvent);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/e/a;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_a_onInterceptTouchEvent_dc507058fb9b0c97698d08618e057d36 = safedk_a_onInterceptTouchEvent_dc507058fb9b0c97698d08618e057d36(motionEvent);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/e/a;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_a_onInterceptTouchEvent_dc507058fb9b0c97698d08618e057d36;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    protected void safedk_a_onDraw_62ea213ff014142d5bb8e9c97b3d709b(Canvas p0) {
        float f = getContext().getResources().getDisplayMetrics().density;
        this.e.set(0.0f, 0.0f, getWidth(), getHeight());
        p0.drawRoundRect(this.e, 10.0f * f, f * 10.0f, this.d);
        super.onDraw(p0);
    }

    public boolean safedk_a_onInterceptTouchEvent_dc507058fb9b0c97698d08618e057d36(MotionEvent p0) {
        this.a.a(p0, getRootView(), this);
        return super.onInterceptTouchEvent(p0);
    }
}
