package com.mintegral.msdk.mtgjscommon.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ActionBar extends LinearLayout implements View.OnClickListener {
    private WebView a;

    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        View a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActionBar(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ActionBar(Context context, AttributeSet attributeSet) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    public void addAction(a aVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->addAction(Lcom/mintegral/msdk/mtgjscommon/base/ActionBar$a;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->addAction(Lcom/mintegral/msdk/mtgjscommon/base/ActionBar$a;)V");
            safedk_ActionBar_addAction_202650c74dca7a23e61340d82b27c7fb(aVar);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->addAction(Lcom/mintegral/msdk/mtgjscommon/base/ActionBar$a;)V");
        }
    }

    public void addAction(a aVar, int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->addAction(Lcom/mintegral/msdk/mtgjscommon/base/ActionBar$a;I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->addAction(Lcom/mintegral/msdk/mtgjscommon/base/ActionBar$a;I)V");
            safedk_ActionBar_addAction_9a2090d19ba8d1d7ebe2afd6ee659510(aVar, i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->addAction(Lcom/mintegral/msdk/mtgjscommon/base/ActionBar$a;I)V");
        }
    }

    public int getActionCount() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->getActionCount()I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->getActionCount()I");
        int iSafedk_ActionBar_getActionCount_469991b78c1de2d0d2e79714a6283d32 = safedk_ActionBar_getActionCount_469991b78c1de2d0d2e79714a6283d32();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->getActionCount()I");
        return iSafedk_ActionBar_getActionCount_469991b78c1de2d0d2e79714a6283d32;
    }

    public WebView getWebView() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->getWebView()Landroid/webkit/WebView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new WebView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->getWebView()Landroid/webkit/WebView;");
        WebView webViewSafedk_ActionBar_getWebView_9adb204b09630bb739b589f458af6591 = safedk_ActionBar_getWebView_9adb204b09630bb739b589f458af6591();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->getWebView()Landroid/webkit/WebView;");
        return webViewSafedk_ActionBar_getWebView_9adb204b09630bb739b589f458af6591;
    }

    public View newActionItem() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->newActionItem()Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->newActionItem()Landroid/view/View;");
        View viewSafedk_ActionBar_newActionItem_6f231349757ffc516c30bcd1106b1478 = safedk_ActionBar_newActionItem_6f231349757ffc516c30bcd1106b1478();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->newActionItem()Landroid/view/View;");
        return viewSafedk_ActionBar_newActionItem_6f231349757ffc516c30bcd1106b1478;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->onClick(Landroid/view/View;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->onClick(Landroid/view/View;)V");
            safedk_ActionBar_onClick_dabcde52e81ee1f7c89020c515f2c27b(view);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->onClick(Landroid/view/View;)V");
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public boolean removeAction(a aVar) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->removeAction(Lcom/mintegral/msdk/mtgjscommon/base/ActionBar$a;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->removeAction(Lcom/mintegral/msdk/mtgjscommon/base/ActionBar$a;)Z");
        boolean zSafedk_ActionBar_removeAction_a0da3631b76dd778d2c82c3b610bfe71 = safedk_ActionBar_removeAction_a0da3631b76dd778d2c82c3b610bfe71(aVar);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->removeAction(Lcom/mintegral/msdk/mtgjscommon/base/ActionBar$a;)Z");
        return zSafedk_ActionBar_removeAction_a0da3631b76dd778d2c82c3b610bfe71;
    }

    public void removeActionAt(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->removeActionAt(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->removeActionAt(I)V");
            safedk_ActionBar_removeActionAt_4299a297012543351f5e056470907781(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->removeActionAt(I)V");
        }
    }

    public void removeAllActions() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->removeAllActions()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->removeAllActions()V");
            safedk_ActionBar_removeAllActions_4ec479da15fbdbac9e3b3e872a78a4cc();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->removeAllActions()V");
        }
    }

    public void setWebView(WebView webView) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->setWebView(Landroid/webkit/WebView;)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->setWebView(Landroid/webkit/WebView;)V");
            safedk_ActionBar_setWebView_fbf02526838a809da6d40b2b3a9a7fa3(webView);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;->setWebView(Landroid/webkit/WebView;)V");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ActionBar(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;-><init>(Landroid/content/Context;)V")) {
            super(p1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ActionBar(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/base/ActionBar;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            super(p1, p2);
        }
    }

    public void safedk_ActionBar_onClick_dabcde52e81ee1f7c89020c515f2c27b(View p0) {
        p0.getTag();
    }

    public WebView safedk_ActionBar_getWebView_9adb204b09630bb739b589f458af6591() {
        return this.a;
    }

    public void safedk_ActionBar_setWebView_fbf02526838a809da6d40b2b3a9a7fa3(WebView p0) {
        this.a = p0;
    }

    public void safedk_ActionBar_addAction_202650c74dca7a23e61340d82b27c7fb(a p0) {
        addAction(p0, getChildCount());
    }

    public void safedk_ActionBar_removeAllActions_4ec479da15fbdbac9e3b3e872a78a4cc() {
        removeAllViews();
    }

    public void safedk_ActionBar_removeActionAt_4299a297012543351f5e056470907781(int p0) {
        if (p0 >= 0 && p0 < getChildCount()) {
            removeViewAt(p0);
        }
    }

    public boolean safedk_ActionBar_removeAction_a0da3631b76dd778d2c82c3b610bfe71(a p0) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt != null) {
                Object tag = childAt.getTag();
                if ((tag instanceof a) && tag.equals(p0)) {
                    removeView(childAt);
                    return true;
                }
            }
        }
        return false;
    }

    public int safedk_ActionBar_getActionCount_469991b78c1de2d0d2e79714a6283d32() {
        return getChildCount();
    }

    public View safedk_ActionBar_newActionItem_6f231349757ffc516c30bcd1106b1478() {
        Context context = getContext();
        LinearLayout linearLayout = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        layoutParams.weight = 1.0f;
        linearLayout.setLayoutParams(layoutParams);
        FrameLayout frameLayout = new FrameLayout(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        frameLayout.setLayoutParams(layoutParams2);
        if (frameLayout != null) {
            linearLayout.addView(frameLayout);
        }
        return linearLayout;
    }

    public void safedk_ActionBar_addAction_9a2090d19ba8d1d7ebe2afd6ee659510(a p0, int p1) {
        View viewNewActionItem = null;
        View viewA = p0.a();
        if (viewA != null) {
            viewNewActionItem = newActionItem();
            ViewGroup viewGroup = (ViewGroup) ((ViewGroup) viewNewActionItem).getChildAt(0);
            if (viewA != null) {
                viewGroup.addView(viewA);
            }
            viewA.setTag(p0);
            viewA.setOnClickListener(this);
            if (viewNewActionItem == null) {
                return;
            }
        }
        addView(viewNewActionItem, p1);
    }
}
