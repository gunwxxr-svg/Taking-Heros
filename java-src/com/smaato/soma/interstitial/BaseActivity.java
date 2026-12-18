package com.smaato.soma.interstitial;

import android.app.Activity;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.internal.utilities.Converter;
import com.smaato.soma.toaster.CloseButtonView;

/* JADX INFO: loaded from: classes3.dex */
public class BaseActivity extends Activity {
    private CloseButtonView mCloseButton;
    private RelativeLayout mLayout;

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseActivity() {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/BaseActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/BaseActivity;-><init>()V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.smaato");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/BaseActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.smaato")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/interstitial/BaseActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_BaseActivity_onCreate_97e2a000c17f575083154ce03e795dc4(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/smaato/soma/interstitial/BaseActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private BaseActivity(StartTimeStats p1) {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/interstitial/BaseActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.smaato|Lcom/smaato/soma/interstitial/BaseActivity;-><init>()V")) {
        }
    }

    protected void safedk_BaseActivity_onCreate_97e2a000c17f575083154ce03e795dc4(Bundle p0) {
        super.onCreate(p0);
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.BaseActivity.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                BaseActivity.this.initActivityFeatures();
                BaseActivity.this.mLayout = new RelativeLayout(BaseActivity.this);
                RelativeLayout.LayoutParams adViewLayout = new RelativeLayout.LayoutParams(-1, -2);
                adViewLayout.addRule(13);
                BaseActivity.this.setContentView(BaseActivity.this.mLayout, new RelativeLayout.LayoutParams(-1, -1));
                return null;
            }
        }.execute();
    }

    protected RelativeLayout getLayout() {
        return this.mLayout;
    }

    protected void addSkipButtonButton() {
        this.mCloseButton = new CloseButtonView(getBaseContext());
        int wh = Converter.getInstance().dpToPixels(50);
        this.mCloseButton.getLayoutParams().width = wh;
        this.mCloseButton.getLayoutParams().height = wh;
        this.mCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.smaato.soma.interstitial.BaseActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.interstitial.BaseActivity.2.1
                    @Override // com.smaato.soma.CrashReportTemplate
                    public Void process() throws Exception {
                        BaseActivity.this.finish();
                        return null;
                    }
                }.execute();
            }
        });
        RelativeLayout relativeLayout = this.mLayout;
        CloseButtonView closeButtonView = this.mCloseButton;
        if (closeButtonView != null) {
            relativeLayout.addView(closeButtonView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initActivityFeatures() {
        requestWindowFeature(1);
        getWindow().addFlags(1024);
    }
}
