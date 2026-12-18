package com.facebook.ads.internal.view.h;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.internal.t.e;
import com.facebook.ads.internal.t.j;
import com.facebook.ads.internal.t.k;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class b extends LinearLayout implements c {
    private static final int a = 0;
    private final e b;
    private final ArrayList<View> c;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/h/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/h/b;-><clinit>()V");
            safedk_b_clinit_d20a23ed5b41660566212072e5c426a4();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/h/b;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(Context context, e eVar, j jVar, k kVar, MediaView mediaView, AdOptionsView adOptionsView) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/h/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/internal/t/k;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/AdOptionsView;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, eVar, jVar, kVar, mediaView, adOptionsView, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/h/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/internal/t/k;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/AdOptionsView;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private b(Context p1, e p2, j p3, k p4, MediaView p5, AdOptionsView p6, StartTimeStats p7) {
        super(p1);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/h/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/internal/t/k;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/AdOptionsView;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/h/b;-><init>(Landroid/content/Context;Lcom/facebook/ads/internal/t/e;Lcom/facebook/ads/internal/t/j;Lcom/facebook/ads/internal/t/k;Lcom/facebook/ads/MediaView;Lcom/facebook/ads/AdOptionsView;)V")) {
            return;
        }
        super(p1);
        this.c = new ArrayList<>();
        this.b = p2;
        setOrientation(0);
        int iB = (int) (x.b * p4.b());
        View aVar = new a(getContext(), this.b, p3, p6);
        aVar.setPadding(a, a, a, a);
        Button button = new Button(getContext());
        p3.c(button);
        button.setText(p2.a("call_to_action"));
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(iB, iB);
        if (p5 != null) {
            addView(p5, layoutParams);
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 16;
        if (aVar != null) {
            addView(aVar, layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(iB * 2, iB);
        if (button != null) {
            addView(button, layoutParams3);
        }
        this.c.add(p5);
        this.c.add(button);
    }

    static void safedk_b_clinit_d20a23ed5b41660566212072e5c426a4() {
        a = (int) (x.b * 6.0f);
    }

    @Override // com.facebook.ads.internal.view.h.c
    public void a() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/h/b;->a()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/h/b;->a()V");
            safedk_b_a_e9602b6c294b7b3b0d92894e5c8ffb81();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/h/b;->a()V");
        }
    }

    @Override // com.facebook.ads.internal.view.h.c
    public View getView() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/h/b;->getView()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/h/b;->getView()Landroid/view/View;");
        View viewSafedk_b_getView_fe4290700deacf6180494a23af81a366 = safedk_b_getView_fe4290700deacf6180494a23af81a366();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/h/b;->getView()Landroid/view/View;");
        return viewSafedk_b_getView_fe4290700deacf6180494a23af81a366;
    }

    @Override // com.facebook.ads.internal.view.h.c
    public ArrayList<View> getViewsForInteraction() {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/h/b;->getViewsForInteraction()Ljava/util/ArrayList;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (ArrayList) DexBridge.generateEmptyObject("Ljava/util/ArrayList;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/h/b;->getViewsForInteraction()Ljava/util/ArrayList;");
        ArrayList<View> arrayListSafedk_b_getViewsForInteraction_c5311224217f6fbcb3a437ae35384cf9 = safedk_b_getViewsForInteraction_c5311224217f6fbcb3a437ae35384cf9();
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/h/b;->getViewsForInteraction()Ljava/util/ArrayList;");
        return arrayListSafedk_b_getViewsForInteraction_c5311224217f6fbcb3a437ae35384cf9;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_b_a_e9602b6c294b7b3b0d92894e5c8ffb81() {
        this.b.z();
    }

    public View safedk_b_getView_fe4290700deacf6180494a23af81a366() {
        return this;
    }

    public ArrayList<View> safedk_b_getViewsForInteraction_c5311224217f6fbcb3a437ae35384cf9() {
        return this.c;
    }
}
