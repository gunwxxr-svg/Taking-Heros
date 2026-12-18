package com.smaato.soma.toaster;

import android.content.Context;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.R;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.utilities.Converter;

/* JADX INFO: loaded from: classes2.dex */
public class CloseButtonView extends ImageView {
    /* JADX WARN: Illegal instructions before constructor call */
    public CloseButtonView(Context mContext) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/CloseButtonView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(mContext, startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/CloseButtonView;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ void access$000(CloseButtonView x0) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/CloseButtonView;->access$000(Lcom/smaato/soma/toaster/CloseButtonView;)V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/CloseButtonView;->access$000(Lcom/smaato/soma/toaster/CloseButtonView;)V");
            x0.init();
            startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/CloseButtonView;->access$000(Lcom/smaato/soma/toaster/CloseButtonView;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void init() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/CloseButtonView;->init()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/toaster/CloseButtonView;->init()V");
            safedk_CloseButtonView_init_afe98f539b0afcaa42d1b251acdd09ab();
            startTimeStats.stopMeasure("Lcom/smaato/soma/toaster/CloseButtonView;->init()V");
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.smaato")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CloseButtonView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/toaster/CloseButtonView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/toaster/CloseButtonView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.toaster.CloseButtonView.1
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    CloseButtonView.access$000(CloseButtonView.this);
                    return null;
                }
            }.execute();
        }
    }

    private void safedk_CloseButtonView_init_afe98f539b0afcaa42d1b251acdd09ab() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.toaster.CloseButtonView.2
        });
        setImageResource(R.drawable.ic_browser_close_40dp);
        int wh = Converter.getInstance().dpToPixels(30);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(wh, wh);
        layoutParams.addRule(11);
        setLayoutParams(layoutParams);
    }
}
