package com.facebook.ads.internal.view.f;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.facebook.ads.internal.adapters.b.n;
import com.facebook.ads.internal.adapters.b.o;
import com.facebook.ads.internal.view.c.d;
import com.facebook.ads.internal.view.c.e;
import com.facebook.ads.internal.view.component.f;
import com.facebook.ads.internal.view.component.j;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class a extends RelativeLayout {
    public static final int a = 0;
    private static final int b = 0;
    private static final int c = 0;
    private static final RelativeLayout.LayoutParams d = null;
    private final o e;
    private f f;
    private j g;
    private LinearLayout h;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.f.a$a, reason: collision with other inner class name */
    private static class C0062a implements e {
        final WeakReference<ImageView> a;

        private C0062a(ImageView imageView) {
            this.a = new WeakReference<>(imageView);
        }

        @Override // com.facebook.ads.internal.view.c.e
        public void a(boolean z) {
            if (z || this.a.get() == null) {
                return;
            }
            this.a.get().setVisibility(8);
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/a;-><clinit>()V");
            safedk_a_clinit_59e3739f6388d549d55f9e66da4692eb();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/a;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, o oVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/o;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, oVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/o;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, o p2, StartTimeStats p3) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/o;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/f/a;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/adapters/b/o;)V")) {
            return;
        }
        super(p1);
        this.e = p2;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        this.f = new f(getContext());
        x.a(this.f, 0);
        this.f.setRadius(50);
        new d(this.f).a().a(this.e.b().b());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a, a);
        this.g = new j(getContext(), this.e.e().a(), true, false, true);
        this.g.a(this.e.c().a(), this.e.c().b(), null, false, true);
        this.g.getDescriptionTextView().setAlpha(0.8f);
        this.g.setAlignment(17);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, c, 0, c / 2);
        this.h = new LinearLayout(getContext());
        this.h.setGravity(17);
        this.h.setPadding(c, c / 2, c, c / 2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(0, c / 2, 0, 0);
        n nVarJ = this.e.f().j();
        TextView textView = new TextView(getContext());
        textView.setTextColor(-1);
        x.a(textView, false, 16);
        textView.setText(nVarJ.d());
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        ImageView imageView = new ImageView(getContext());
        new d(imageView).a().a(new C0062a(imageView)).a(nVarJ.b());
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(b, b);
        layoutParams5.setMargins(0, 0, c / 2, 0);
        LinearLayout linearLayout2 = this.h;
        if (imageView != null) {
            linearLayout2.addView(imageView, layoutParams5);
        }
        LinearLayout linearLayout3 = this.h;
        if (textView != null) {
            linearLayout3.addView(textView, layoutParams4);
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(100.0f);
        gradientDrawable.setColor(469762047);
        x.a(this.h, gradientDrawable);
        f fVar = this.f;
        if (fVar != null) {
            linearLayout.addView(fVar, layoutParams);
        }
        j jVar = this.g;
        if (jVar != null) {
            linearLayout.addView(jVar, layoutParams2);
        }
        LinearLayout linearLayout4 = this.h;
        if (linearLayout4 != null) {
            linearLayout.addView(linearLayout4, layoutParams3);
        }
        x.a((View) this, -14473425);
        ViewGroup.LayoutParams layoutParams6 = d;
        if (linearLayout != null) {
            addView(linearLayout, layoutParams6);
        }
        a(this.f, 150);
        a(this.g, 170);
        a(this.h, 190);
    }

    private void a(View view, int i) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/f/a;->a(Landroid/view/View;I)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/f/a;->a(Landroid/view/View;I)V");
            safedk_a_a_06deb03c0a902d3f769835c8815fff79(view, i);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/f/a;->a(Landroid/view/View;I)V");
        }
    }

    private void safedk_a_a_06deb03c0a902d3f769835c8815fff79(View p0, int p1) {
        p0.setTranslationY(p1);
        p0.setScaleY(0.75f);
        p0.setScaleX(0.75f);
        p0.animate().translationYBy(-p1).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    static void safedk_a_clinit_59e3739f6388d549d55f9e66da4692eb() {
        b = (int) (x.b * 16.0f);
        c = (int) (x.b * 16.0f);
        a = (int) (72.0f * x.b);
        d = new RelativeLayout.LayoutParams(-1, -1);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }
}
