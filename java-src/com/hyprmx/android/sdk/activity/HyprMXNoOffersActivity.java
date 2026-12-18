package com.hyprmx.android.sdk.activity;

import android.R;
import android.app.Activity;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.hyprmx.android.sdk.api.data.NoOffer;
import com.hyprmx.android.sdk.api.data.OffersAvailableResponse;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.ImageCacheManager;
import com.hyprmx.android.sdk.utility.SizeConstraint;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class HyprMXNoOffersActivity extends Activity {
    private RelativeLayout a;
    private TextView b;
    private ProgressBar c;
    private boolean d;
    private int e;

    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXNoOffersActivity() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXNoOffersActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXNoOffersActivity;-><init>()V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.hyprmx");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXNoOffersActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXNoOffersActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_HyprMXNoOffersActivity_onCreate_13e650860d3316485977c8151944858c(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXNoOffersActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private HyprMXNoOffersActivity(StartTimeStats p1) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXNoOffersActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/activity/HyprMXNoOffersActivity;-><init>()V")) {
        }
    }

    protected void safedk_HyprMXNoOffersActivity_onCreate_13e650860d3316485977c8151944858c(Bundle p0) {
        super.onCreate(p0);
        if (p0 != null) {
            HyprMXLog.d("Cancelling offer because activity was destroyed.");
            setResult(2);
            finish();
            return;
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        this.a = new RelativeLayout(this);
        this.a.setBackgroundColor(-16777216);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13);
        this.b = new TextView(this);
        this.b.setId(1);
        this.b.setVisibility(8);
        this.b.setLayoutParams(layoutParams2);
        RelativeLayout relativeLayout = this.a;
        TextView textView = this.b;
        if (textView != null) {
            relativeLayout.addView(textView);
        }
        this.c = new ProgressBar(this, null, R.attr.progressBarStyleLarge);
        this.c.setId(2);
        this.c.setIndeterminate(true);
        this.c.setLayoutParams(layoutParams2);
        RelativeLayout relativeLayout2 = this.a;
        ProgressBar progressBar = this.c;
        if (progressBar != null) {
            relativeLayout2.addView(progressBar);
        }
        setContentView(this.a, layoutParams);
        this.d = false;
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (!this.d) {
            this.d = true;
            OffersAvailableResponse currentOffers = DependencyHolder.getInstance().getHyprMXOfferHolder().getCurrentOffers();
            if (currentOffers != null && currentOffers.uiComponents != null && currentOffers.uiComponents.noOffer != null) {
                NoOffer noOffer = currentOffers.uiComponents.noOffer;
                this.b.setText(noOffer.title);
                this.b.setTextColor(HyprMXViewUtilities.getColor(1.0f, noOffer.titleColor));
                this.b.setTextSize(noOffer.titleSize);
                this.e = 1;
                if (noOffer.backgroundImage != null) {
                    HyprMXViewUtilities.fetchAppropriateImageForSize(noOffer.backgroundImage, SizeConstraint.forWidth(this.a.getWidth()), new ImageCacheManager.OnImageLoadedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity.1
                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onImageLoaded(final String imageUrl, Object opaqueData) {
                            HyprMXNoOffersActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXNoOffersActivity.this.a.setBackground(new BitmapDrawable(HyprMXNoOffersActivity.this.getResources(), ImageCacheManager.getInstance().getBitmapFromCache(imageUrl)));
                                    HyprMXNoOffersActivity.this.a();
                                }
                            });
                        }

                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onLoadFailure(String imageUrl, Object opaqueData) {
                            HyprMXNoOffersActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXNoOffersActivity.1.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXNoOffersActivity.this.a();
                                }
                            });
                        }
                    });
                } else {
                    this.e--;
                }
            }
        }
    }

    final void a() {
        Utils.assertRunningOnMainThread();
        HyprMXLog.v("Image loaded");
        this.e--;
        if (this.e <= 0) {
            this.b.setVisibility(0);
            this.c.setVisibility(8);
        } else {
            HyprMXLog.v(" - " + this.e + " left");
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        setResult(2);
        super.onBackPressed();
    }
}
