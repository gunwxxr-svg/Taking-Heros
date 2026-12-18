package com.facebook.ads.internal.view.a;

import android.content.Context;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class j extends LinearLayout {
    private static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private final com.facebook.ads.internal.f.c d;
    private final e e;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/j;-><clinit>()V");
            safedk_j_clinit_261b70611ab778eaa6e1b085154a4ad5();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/j;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    j(Context context, com.facebook.ads.internal.f.c cVar, e eVar, com.facebook.ads.internal.w.c.b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/view/a/e;Lcom/facebook/ads/internal/w/c/b;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, eVar, bVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/view/a/e;Lcom/facebook/ads/internal/w/c/b;)V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private j(Context p1, com.facebook.ads.internal.f.c p2, e p3, com.facebook.ads.internal.w.c.b p4, StartTimeStats p5) {
        this(p1, p2, p3, (String) null, p4);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/view/a/e;Lcom/facebook/ads/internal/w/c/b;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/view/a/e;Lcom/facebook/ads/internal/w/c/b;)V")) {
            this(p1, p2, p3, (String) null, p4);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    j(Context context, com.facebook.ads.internal.f.c cVar, e eVar, @Nullable String str, com.facebook.ads.internal.w.c.b bVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/view/a/e;Ljava/lang/String;Lcom/facebook/ads/internal/w/c/b;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, cVar, eVar, str, bVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/view/a/e;Ljava/lang/String;Lcom/facebook/ads/internal/w/c/b;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:12:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:17:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:24:0x014e  */
    private j(Context p1, com.facebook.ads.internal.f.c p2, e p3, String p4, com.facebook.ads.internal.w.c.b p5, StartTimeStats p6) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/view/a/e;Ljava/lang/String;Lcom/facebook/ads/internal/w/c/b;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/a/j;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/f/c;Lcom/facebook/ads/internal/view/a/e;Ljava/lang/String;Lcom/facebook/ads/internal/w/c/b;)V")) {
            return;
        }
        super(p1);
        this.d = p2;
        this.e = p3;
        setOrientation(1);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        if (!TextUtils.isEmpty(p4)) {
            ImageView imageView = new ImageView(getContext());
            imageView.setColorFilter(-10459280);
            imageView.setImageBitmap(com.facebook.ads.internal.w.c.c.a(com.facebook.ads.internal.w.c.b.m));
            imageView.setPadding(0, c, c * 2, c);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(a, a);
            imageView.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.j.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    j.a(j.this).a();
                }
            });
            TextView textView = new TextView(getContext());
            textView.setGravity(17);
            textView.setText(p4);
            x.a(textView, true, 16);
            textView.setTextColor(-14934495);
            LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
            layoutParams3.setMargins(0, 0, a, 0);
            layoutParams3.gravity = 17;
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(0);
            if (imageView != null) {
                linearLayout.addView(imageView, layoutParams2);
                if (textView != null) {
                    linearLayout.addView(textView, layoutParams3);
                }
            } else {
                linearLayout.addView(textView, layoutParams3);
            }
            linearLayout.setPadding(0, 0, 0, 0);
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, 1));
            x.a(view, -10459280);
            if (linearLayout != null) {
                addView(linearLayout, layoutParams);
                if (view != null) {
                    addView(view);
                }
            } else {
                addView(view);
            }
        }
        if (!TextUtils.isEmpty(this.d.c())) {
            String strC = this.d.c();
            ImageView imageView2 = new ImageView(getContext());
            imageView2.setColorFilter(-10459280);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(b, b);
            layoutParams4.gravity = 16;
            imageView2.setImageBitmap(com.facebook.ads.internal.w.c.c.a(p5));
            TextView textView2 = new TextView(getContext());
            x.a(textView2, true, 14);
            textView2.setTextColor(-10459280);
            LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
            textView2.setText(strC);
            textView2.setPadding(c, 0, 0, 0);
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setOrientation(0);
            if (imageView2 != null) {
                linearLayout2.addView(imageView2, layoutParams4);
                if (textView2 != null) {
                    linearLayout2.addView(textView2, layoutParams5);
                }
            } else {
                linearLayout2.addView(textView2, layoutParams5);
            }
            linearLayout2.setPadding(0, c, 0, c);
            if (linearLayout2 != null) {
                addView(linearLayout2, layoutParams);
            }
        }
        View viewA = a();
        viewA.setPadding(0, c, 0, 0);
        if (viewA != null) {
            addView(viewA, layoutParams);
        }
    }

    private View a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/j;->a()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/j;->a()Landroid/view/View;");
        View viewSafedk_j_a_28aefd9b4d15d62fcb29f0e4e3bb863c = safedk_j_a_28aefd9b4d15d62fcb29f0e4e3bb863c();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/j;->a()Landroid/view/View;");
        return viewSafedk_j_a_28aefd9b4d15d62fcb29f0e4e3bb863c;
    }

    static /* synthetic */ e a(j jVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/a/j;->a(Lcom/facebook/ads/internal/view/a/j;)Lcom/facebook/ads/internal/view/a/e;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/a/j;->a(Lcom/facebook/ads/internal/view/a/j;)Lcom/facebook/ads/internal/view/a/e;");
        e eVarSafedk_j_a_35e5698df972709b8cbfb8b66319380d = safedk_j_a_35e5698df972709b8cbfb8b66319380d(jVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/a/j;->a(Lcom/facebook/ads/internal/view/a/j;)Lcom/facebook/ads/internal/view/a/e;");
        return eVarSafedk_j_a_35e5698df972709b8cbfb8b66319380d;
    }

    private View safedk_j_a_28aefd9b4d15d62fcb29f0e4e3bb863c() {
        l lVar = new l(getContext());
        for (final com.facebook.ads.internal.f.c cVar : this.d.d()) {
            final f fVar = new f(getContext());
            fVar.a(cVar.b(), null);
            fVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.a.j.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    fVar.a();
                    j.a(j.this).a(cVar);
                }
            });
            if (fVar != null) {
                lVar.addView(fVar);
            }
        }
        return lVar;
    }

    static e safedk_j_a_35e5698df972709b8cbfb8b66319380d(j p0) {
        return p0.e;
    }

    static void safedk_j_clinit_261b70611ab778eaa6e1b085154a4ad5() {
        a = (int) (40.0f * x.b);
        b = (int) (20.0f * x.b);
        c = (int) (10.0f * x.b);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }
}
