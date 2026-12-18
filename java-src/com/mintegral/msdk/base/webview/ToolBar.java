package com.mintegral.msdk.base.webview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.mintegral.msdk.base.utils.l;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ToolBar extends LinearLayout {
    /* JADX WARN: Illegal instructions before constructor call */
    public ToolBar(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ToolBar;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ToolBar;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ToolBar(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ToolBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ToolBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    private void a() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ToolBar;->a()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ToolBar;->a()V");
            safedk_ToolBar_a_e00c0ac66b94ebeb89e44f26a89239b0();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ToolBar;->a()V");
        }
    }

    private View b() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ToolBar;->b()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ToolBar;->b()Landroid/view/View;");
        View viewSafedk_ToolBar_b_e68015b7d2423fcc9e407438125a1747 = safedk_ToolBar_b_e68015b7d2423fcc9e407438125a1747();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ToolBar;->b()Landroid/view/View;");
        return viewSafedk_ToolBar_b_e68015b7d2423fcc9e407438125a1747;
    }

    public View getItem(String str) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ToolBar;->getItem(Ljava/lang/String;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ToolBar;->getItem(Ljava/lang/String;)Landroid/view/View;");
        View viewSafedk_ToolBar_getItem_2075c22b81b53a36ce340645e3711a9d = safedk_ToolBar_getItem_2075c22b81b53a36ce340645e3711a9d(str);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ToolBar;->getItem(Ljava/lang/String;)Landroid/view/View;");
        return viewSafedk_ToolBar_getItem_2075c22b81b53a36ce340645e3711a9d;
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setOnItemClickListener(View.OnClickListener onClickListener) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ToolBar;->setOnItemClickListener(Landroid/view/View$OnClickListener;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/webview/ToolBar;->setOnItemClickListener(Landroid/view/View$OnClickListener;)V");
            safedk_ToolBar_setOnItemClickListener_0c0622601165fced2b8e5711543340d3(onClickListener);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/webview/ToolBar;->setOnItemClickListener(Landroid/view/View$OnClickListener;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ToolBar(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ToolBar;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/base/webview/ToolBar;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ToolBar(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/base/webview/ToolBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/base/webview/ToolBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            a();
        }
    }

    public void safedk_ToolBar_setOnItemClickListener_0c0622601165fced2b8e5711543340d3(View.OnClickListener p0) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setOnClickListener(p0);
        }
    }

    public View safedk_ToolBar_getItem_2075c22b81b53a36ce340645e3711a9d(String p0) {
        return findViewWithTag(p0);
    }

    private void safedk_ToolBar_a_e00c0ac66b94ebeb89e44f26a89239b0() {
        setOrientation(0);
        int iA = l.a(getContext(), 10.0f);
        setPadding(0, iA, 0, iA);
        ImageView imageView = (ImageView) b();
        imageView.setTag("backward");
        imageView.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mintegral_cm_backward", "drawable", com.mintegral.msdk.base.controller.a.d().a())));
        if (imageView != null) {
            addView(imageView);
        }
        ImageView imageView2 = (ImageView) b();
        imageView2.setTag("forward");
        imageView2.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mintegral_cm_forward", "drawable", com.mintegral.msdk.base.controller.a.d().a())));
        if (imageView2 != null) {
            addView(imageView2);
        }
        ImageView imageView3 = (ImageView) b();
        imageView3.setTag("refresh");
        imageView3.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mintegral_cm_refresh", "drawable", com.mintegral.msdk.base.controller.a.d().a())));
        if (imageView3 != null) {
            addView(imageView3);
        }
        ImageView imageView4 = (ImageView) b();
        imageView4.setTag("exits");
        imageView4.setImageDrawable(getResources().getDrawable(getResources().getIdentifier("mintegral_cm_exits", "drawable", com.mintegral.msdk.base.controller.a.d().a())));
        if (imageView4 != null) {
            addView(imageView4);
        }
    }

    private View safedk_ToolBar_b_e68015b7d2423fcc9e407438125a1747() {
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        imageView.setLayoutParams(layoutParams);
        imageView.setClickable(true);
        return imageView;
    }
}
