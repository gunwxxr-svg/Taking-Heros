package tv.superawesome.lib.sawebplayer;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebView;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SuperAwesomeNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class SAWebView extends WebView {
    /* JADX WARN: Illegal instructions before constructor call */
    public SAWebView(Context context) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAWebView(Context context, AttributeSet attrs) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAWebView(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("tv.superawesome");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public void loadHTML(String base, String html) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebView;->loadHTML(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebView;->loadHTML(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_SAWebView_loadHTML_df8ee671e18175168e7d38703d44820f(base, html);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebView;->loadHTML(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void resize(int toWidth, int toHeight) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebView;->resize(II)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebView;->resize(II)V");
            safedk_SAWebView_resize_09d803c00cd7b23c86eed809d013777d(toWidth, toHeight);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebView;->resize(II)V");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAWebView(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAWebView(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SAWebView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAWebView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        setBackgroundColor(0);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        setFocusableInTouchMode(false);
        if (Build.VERSION.SDK_INT >= 17) {
            getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            setWebContentsDebuggingEnabled(true);
        }
        getSettings().setJavaScriptEnabled(true);
    }

    public void safedk_SAWebView_resize_09d803c00cd7b23c86eed809d013777d(int p0, int p1) {
        setPivotX(0.0f);
        setPivotY(0.0f);
        try {
            setScaleX(p0 / getMeasuredWidth());
        } catch (ArithmeticException e) {
        }
        try {
            setScaleY(p1 / getMeasuredHeight());
        } catch (ArithmeticException e2) {
        }
    }

    public void safedk_SAWebView_loadHTML_df8ee671e18175168e7d38703d44820f(String p0, String p1) {
        String fullHtml = "<html><header><meta name='viewport' content='width=device-width'/><style>html, body, div { margin: 0px; padding: 0px; } html, body { width: 100%; height: 100%; }</style></header><body>_CONTENT_</body></html>".replace("_CONTENT_", p1);
        SuperAwesomeNetworkBridge.webviewLoadDataWithBaseURL(this, p0, fullHtml, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, "UTF-8", null);
    }
}
