package com.facebook.ads.internal.view.b;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkCameraBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(19)
public class a extends LinearLayout {
    private static final int a = 0;
    private static final Uri b = null;
    private static final View.OnTouchListener c = null;
    private static final int d = 0;
    private ImageView e;
    private e f;
    private ImageView g;
    private InterfaceC0057a h;
    private String i;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes3.dex */
    public interface InterfaceC0057a {
        void a();
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/a;-><clinit>()V");
            safedk_a_clinit_b9be43398581e2da29bd27c8c3328e67();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/a;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/b/a;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        float f = getResources().getDisplayMetrics().density;
        int i = (int) (50.0f * f);
        int i2 = (int) (f * 4.0f);
        x.a((View) this, -1);
        setGravity(16);
        this.e = new ImageView(p1);
        this.e.setContentDescription("Close");
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i);
        this.e.setScaleType(ImageView.ScaleType.CENTER);
        this.e.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.a));
        this.e.setOnTouchListener(c);
        this.e.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.b.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (a.a(a.this) != null) {
                    a.a(a.this).a();
                }
            }
        });
        View view = this.e;
        if (view != null) {
            addView(view, layoutParams);
        }
        this.f = new e(p1);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = 1.0f;
        this.f.setPadding(0, i2, 0, i2);
        View view2 = this.f;
        if (view2 != null) {
            addView(view2, layoutParams2);
        }
        this.g = new ImageView(p1);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(i, i);
        this.g.setContentDescription("Open native browser");
        this.g.setScaleType(ImageView.ScaleType.CENTER);
        this.g.setOnTouchListener(c);
        this.g.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.b.a.3
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p3) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p3 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p3, "com.facebook.ads");
                FacebookAudienceNetworkCameraBridge.activityStartActivity(p0, p3);
            }

            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p3) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p3);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                if (TextUtils.isEmpty(a.b(a.this)) || "about:blank".equals(a.b(a.this))) {
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(a.b(a.this)));
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(a.this.getContext(), intent);
            }
        });
        View view3 = this.g;
        if (view3 != null) {
            addView(view3, layoutParams3);
        }
        setupDefaultNativeBrowser(p1);
    }

    static /* synthetic */ int a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;->a()I");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/a;->a()I");
        int iSafedk_a_a_1a653ee947acbda34ab41a2884d93c9d = safedk_a_a_1a653ee947acbda34ab41a2884d93c9d();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/a;->a()I");
        return iSafedk_a_a_1a653ee947acbda34ab41a2884d93c9d;
    }

    static /* synthetic */ InterfaceC0057a a(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;->a(Lcom/facebook/ads/internal/view/b/a;)Lcom/facebook/ads/internal/view/b/a$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/a;->a(Lcom/facebook/ads/internal/view/b/a;)Lcom/facebook/ads/internal/view/b/a$a;");
        InterfaceC0057a interfaceC0057aSafedk_a_a_def2a725c5ce23a6c9f1f921c78b93e1 = safedk_a_a_def2a725c5ce23a6c9f1f921c78b93e1(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/a;->a(Lcom/facebook/ads/internal/view/b/a;)Lcom/facebook/ads/internal/view/b/a$a;");
        return interfaceC0057aSafedk_a_a_def2a725c5ce23a6c9f1f921c78b93e1;
    }

    static /* synthetic */ String b(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;->b(Lcom/facebook/ads/internal/view/b/a;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/a;->b(Lcom/facebook/ads/internal/view/b/a;)Ljava/lang/String;");
        String strSafedk_a_b_b435cf35f3c779fd8ecfeb8979bc0fe3 = safedk_a_b_b435cf35f3c779fd8ecfeb8979bc0fe3(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/a;->b(Lcom/facebook/ads/internal/view/b/a;)Ljava/lang/String;");
        return strSafedk_a_b_b435cf35f3c779fd8ecfeb8979bc0fe3;
    }

    static int safedk_a_a_1a653ee947acbda34ab41a2884d93c9d() {
        return d;
    }

    static InterfaceC0057a safedk_a_a_def2a725c5ce23a6c9f1f921c78b93e1(a p0) {
        return p0.h;
    }

    static String safedk_a_b_b435cf35f3c779fd8ecfeb8979bc0fe3(a p0) {
        return p0.i;
    }

    static void safedk_a_clinit_b9be43398581e2da29bd27c8c3328e67() {
        a = Color.rgb(224, 224, 224);
        b = Uri.parse("http://www.facebook.com");
        c = new View.OnTouchListener() { // from class: com.facebook.ads.internal.view.b.a.1
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                        x.a(view, a.a());
                        return false;
                    case 1:
                        x.a(view, 0);
                        return false;
                    default:
                        return false;
                }
            }
        };
        d = Color.argb(34, 0, 0, 0);
    }

    private void safedk_a_setupDefaultNativeBrowser_d0d500bfdf0124bf00a8bcb70194105a(Context p0) {
        Bitmap bitmapA;
        List<ResolveInfo> listQueryIntentActivities = p0.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", b), 65536);
        if (listQueryIntentActivities.size() == 0) {
            this.g.setVisibility(8);
            bitmapA = null;
        } else {
            bitmapA = (listQueryIntentActivities.size() == 1 && "com.android.chrome".equals(listQueryIntentActivities.get(0).activityInfo.packageName)) ? com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.c) : com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.d);
        }
        this.g.setImageBitmap(bitmapA);
    }

    private void setupDefaultNativeBrowser(Context context) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;->setupDefaultNativeBrowser(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/a;->setupDefaultNativeBrowser(Landroid/content/Context;)V");
            safedk_a_setupDefaultNativeBrowser_d0d500bfdf0124bf00a8bcb70194105a(context);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/a;->setupDefaultNativeBrowser(Landroid/content/Context;)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_a_setListener_e36afde36db6f81c5ca004c472746053(InterfaceC0057a p0) {
        this.h = p0;
    }

    public void safedk_a_setTitle_7a48df7c6c7d4977965b99a6937e07db(String p0) {
        this.f.setTitle(p0);
    }

    public void safedk_a_setUrl_d349a079fba86d770370e0242f217a89(String p0) {
        this.i = p0;
        if (TextUtils.isEmpty(p0) || "about:blank".equals(p0)) {
            this.f.setSubtitle(null);
            this.g.setEnabled(false);
            this.g.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.SRC_IN));
        } else {
            this.f.setSubtitle(p0);
            this.g.setEnabled(true);
            this.g.setColorFilter((ColorFilter) null);
        }
    }

    public void setListener(InterfaceC0057a interfaceC0057a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;->setListener(Lcom/facebook/ads/internal/view/b/a$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/a;->setListener(Lcom/facebook/ads/internal/view/b/a$a;)V");
            safedk_a_setListener_e36afde36db6f81c5ca004c472746053(interfaceC0057a);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/a;->setListener(Lcom/facebook/ads/internal/view/b/a$a;)V");
        }
    }

    public void setTitle(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;->setTitle(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/a;->setTitle(Ljava/lang/String;)V");
            safedk_a_setTitle_7a48df7c6c7d4977965b99a6937e07db(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/a;->setTitle(Ljava/lang/String;)V");
        }
    }

    public void setUrl(String str) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/b/a;->setUrl(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/b/a;->setUrl(Ljava/lang/String;)V");
            safedk_a_setUrl_d349a079fba86d770370e0242f217a89(str);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/b/a;->setUrl(Ljava/lang/String;)V");
        }
    }
}
