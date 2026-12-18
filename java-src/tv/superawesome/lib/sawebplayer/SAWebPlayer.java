package tv.superawesome.lib.sawebplayer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SuperAwesomeCameraBridge;
import com.safedk.android.internal.partials.SuperAwesomeNetworkBridge;
import com.safedk.android.utils.Logger;
import tv.superawesome.lib.sautils.SAUtils;
import tv.superawesome.lib.sawebplayer.mraid.SAMRAID;
import tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand;
import tv.superawesome.lib.sawebplayer.mraid.SAMRAIDVideoActivity;
import tv.superawesome.lib.sawebplayer.utilities.SAWebUtils;

/* JADX INFO: loaded from: classes.dex */
public class SAWebPlayer extends RelativeLayout implements SAWebClient.Listener, SAWebChromeClient.Listener, ViewTreeObserver.OnGlobalLayoutListener, SAMRAIDCommand.Listener {
    protected int contentHeight;
    protected int contentWidth;
    protected Listener eventListener;
    private SAExpandedWebPlayer expandedWebPlayer;
    private boolean finishedLoading;
    protected FrameLayout holder;
    protected int holderBgColor;
    protected int holderHeight;
    protected int holderWidth;
    private String html;
    protected SAMRAID mraid;
    protected int origContentHeight;
    protected int origContentWidth;
    private SAResizedWebPlayer resizedWebPlayer;
    protected SAWebView webView;

    /* JADX INFO: loaded from: classes4.dex */
    public interface Listener {
        void saWebPlayerDidReceiveEvent(Event event, String str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAWebPlayer(Context context) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAWebPlayer(Context context, AttributeSet attrs) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAWebPlayer(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    static /* synthetic */ SAExpandedWebPlayer access$000(SAWebPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->access$000(Ltv/superawesome/lib/sawebplayer/SAWebPlayer;)Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (SAExpandedWebPlayer) DexBridge.generateEmptyObject("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->access$000(Ltv/superawesome/lib/sawebplayer/SAWebPlayer;)Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;");
        SAExpandedWebPlayer sAExpandedWebPlayer = x0.expandedWebPlayer;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->access$000(Ltv/superawesome/lib/sawebplayer/SAWebPlayer;)Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;");
        return sAExpandedWebPlayer;
    }

    static /* synthetic */ String access$100(SAWebPlayer x0) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->access$100(Ltv/superawesome/lib/sawebplayer/SAWebPlayer;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->access$100(Ltv/superawesome/lib/sawebplayer/SAWebPlayer;)Ljava/lang/String;");
        String str = x0.html;
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->access$100(Ltv/superawesome/lib/sawebplayer/SAWebPlayer;)Ljava/lang/String;");
        return str;
    }

    private Rect mapSourceSizeIntoBoundingSize(float sourceW, float sourceH, float boundingW, float boundingH) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->mapSourceSizeIntoBoundingSize(FFFF)Landroid/graphics/Rect;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return (Rect) DexBridge.generateEmptyObject("Landroid/graphics/Rect;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->mapSourceSizeIntoBoundingSize(FFFF)Landroid/graphics/Rect;");
        Rect rectSafedk_SAWebPlayer_mapSourceSizeIntoBoundingSize_5885d874894710e70f2c6e31fa0a922d = safedk_SAWebPlayer_mapSourceSizeIntoBoundingSize_5885d874894710e70f2c6e31fa0a922d(sourceW, sourceH, boundingW, boundingH);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->mapSourceSizeIntoBoundingSize(FFFF)Landroid/graphics/Rect;");
        return rectSafedk_SAWebPlayer_mapSourceSizeIntoBoundingSize_5885d874894710e70f2c6e31fa0a922d;
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, "tv.superawesome");
        SuperAwesomeCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public void closeCommand() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->closeCommand()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->closeCommand()V");
            safedk_SAWebPlayer_closeCommand_84bd82adba506f61d1aed03ebbfd685b();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->closeCommand()V");
        }
    }

    @Override // tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void createCalendarEventCommand(String eventJSON) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->createCalendarEventCommand(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->createCalendarEventCommand(Ljava/lang/String;)V");
            safedk_SAWebPlayer_createCalendarEventCommand_cf663870e6f74f011b8ee57a170cd40d(eventJSON);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->createCalendarEventCommand(Ljava/lang/String;)V");
        }
    }

    public void expandCommand(String url) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->expandCommand(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->expandCommand(Ljava/lang/String;)V");
            safedk_SAWebPlayer_expandCommand_4dbaab86e091857696b6b27c1df3a442(url);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->expandCommand(Ljava/lang/String;)V");
        }
    }

    public FrameLayout getHolder() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->getHolder()Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->getHolder()Landroid/widget/FrameLayout;");
        FrameLayout frameLayoutSafedk_SAWebPlayer_getHolder_79168a7f187d20f8ccefc55d1f99d5e7 = safedk_SAWebPlayer_getHolder_79168a7f187d20f8ccefc55d1f99d5e7();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->getHolder()Landroid/widget/FrameLayout;");
        return frameLayoutSafedk_SAWebPlayer_getHolder_79168a7f187d20f8ccefc55d1f99d5e7;
    }

    public WebView getWebView() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->getWebView()Landroid/webkit/WebView;");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return new WebView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->getWebView()Landroid/webkit/WebView;");
        WebView webViewSafedk_SAWebPlayer_getWebView_120aa510e6fbb179d7059824e2311dfd = safedk_SAWebPlayer_getWebView_120aa510e6fbb179d7059824e2311dfd();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->getWebView()Landroid/webkit/WebView;");
        return webViewSafedk_SAWebPlayer_getWebView_120aa510e6fbb179d7059824e2311dfd;
    }

    public void loadHTML(String base, String html) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->loadHTML(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->loadHTML(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_SAWebPlayer_loadHTML_43aa951009fa6de75748c2c8b916aee5(base, html);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->loadHTML(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public boolean onConsoleMessage(String message) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onConsoleMessage(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onConsoleMessage(Ljava/lang/String;)Z");
        boolean zSafedk_SAWebPlayer_onConsoleMessage_cb50b0441dead496c75b79e4c96a769f = safedk_SAWebPlayer_onConsoleMessage_cb50b0441dead496c75b79e4c96a769f(message);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onConsoleMessage(Ljava/lang/String;)Z");
        return zSafedk_SAWebPlayer_onConsoleMessage_cb50b0441dead496c75b79e4c96a769f;
    }

    public void onGlobalLayout() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onGlobalLayout()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onGlobalLayout()V");
            safedk_SAWebPlayer_onGlobalLayout_c1d7321d6f2f823370746cee4f059bfe();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onGlobalLayout()V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebClient.Listener
    public void onPageFinished(WebView view) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onPageFinished(Landroid/webkit/WebView;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onPageFinished(Landroid/webkit/WebView;)V");
            safedk_SAWebPlayer_onPageFinished_37635561d40f2c5189810691ca83105a(view);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onPageFinished(Landroid/webkit/WebView;)V");
        }
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebClient.Listener
    public void onPageStarted(WebView view, String url) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_SAWebPlayer_onPageStarted_50cecd8927a4c9ad6fe5796ed0295149(view, url);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->onPageStarted(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }
    }

    @Override // tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void openCommand(String url) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->openCommand(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->openCommand(Ljava/lang/String;)V");
            safedk_SAWebPlayer_openCommand_b77933cbded77515e77bd9ae610dc1ad(url);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->openCommand(Ljava/lang/String;)V");
        }
    }

    @Override // tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void playVideoCommand(String url) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->playVideoCommand(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->playVideoCommand(Ljava/lang/String;)V");
            safedk_SAWebPlayer_playVideoCommand_4652d67caaca9e42f5cf90bf797e4095(url);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->playVideoCommand(Ljava/lang/String;)V");
        }
    }

    public void resizeCommand() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->resizeCommand()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->resizeCommand()V");
            safedk_SAWebPlayer_resizeCommand_ea91d83bf21dac807009baea2510e5ac();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->resizeCommand()V");
        }
    }

    public void setContentSize(int width, int height) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setContentSize(II)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setContentSize(II)V");
            safedk_SAWebPlayer_setContentSize_1fa15cd795a6a8c2f651b16f8dfc7b01(width, height);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setContentSize(II)V");
        }
    }

    public void setEventListener(Listener l) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setEventListener(Ltv/superawesome/lib/sawebplayer/SAWebPlayer$Listener;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setEventListener(Ltv/superawesome/lib/sawebplayer/SAWebPlayer$Listener;)V");
            safedk_SAWebPlayer_setEventListener_d80ffdea96bb0e72ab0840fb1f4fb869(l);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setEventListener(Ltv/superawesome/lib/sawebplayer/SAWebPlayer$Listener;)V");
        }
    }

    @Override // tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void setOrientationPropertiesCommand(boolean allowOrientationChange, boolean forceOrientation) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setOrientationPropertiesCommand(ZZ)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setOrientationPropertiesCommand(ZZ)V");
            safedk_SAWebPlayer_setOrientationPropertiesCommand_e84a07bb9d1b6d5db4f42460b7ce0d21(allowOrientationChange, forceOrientation);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setOrientationPropertiesCommand(ZZ)V");
        }
    }

    public void setResizePropertiesCommand(int width, int height, int offsetX, int offestY, SAMRAIDCommand.CustomClosePosition customClosePosition, boolean allowOffscreen) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setResizePropertiesCommand(IIIILtv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$CustomClosePosition;Z)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setResizePropertiesCommand(IIIILtv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$CustomClosePosition;Z)V");
            safedk_SAWebPlayer_setResizePropertiesCommand_0bf18ddfcc9385febae94519112333f9(width, height, offsetX, offestY, customClosePosition, allowOffscreen);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setResizePropertiesCommand(IIIILtv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$CustomClosePosition;Z)V");
        }
    }

    public void setup() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setup()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setup()V");
            safedk_SAWebPlayer_setup_809db2618ab71271cbd93737242cdc67();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->setup()V");
        }
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebClient.Listener
    public boolean shouldOverrideUrlLoading(WebView webView, String url) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        boolean zSafedk_SAWebPlayer_shouldOverrideUrlLoading_583e93e3b7cbcb664d8a60b23b54271a = safedk_SAWebPlayer_shouldOverrideUrlLoading_583e93e3b7cbcb664d8a60b23b54271a(webView, url);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->shouldOverrideUrlLoading(Landroid/webkit/WebView;Ljava/lang/String;)Z");
        return zSafedk_SAWebPlayer_shouldOverrideUrlLoading_583e93e3b7cbcb664d8a60b23b54271a;
    }

    @Override // tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void storePictureCommand(String url) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->storePictureCommand(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->storePictureCommand(Ljava/lang/String;)V");
            safedk_SAWebPlayer_storePictureCommand_69b10c1b8255c74c240f035f896a0509(url);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->storePictureCommand(Ljava/lang/String;)V");
        }
    }

    @Override // tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void useCustomCloseCommand(boolean useCustomClose) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->useCustomCloseCommand(Z)V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->useCustomCloseCommand(Z)V");
            safedk_SAWebPlayer_useCustomCloseCommand_a6505c8698c8696a17819767f9a91d46(useCustomClose);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer;->useCustomCloseCommand(Z)V");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Event {
        private static final /* synthetic */ Event[] $VALUES = null;
        public static final Event Web_Click = null;
        public static final Event Web_Empty = null;
        public static final Event Web_Error = null;
        public static final Event Web_Layout = null;
        public static final Event Web_Loaded = null;
        public static final Event Web_Prepared = null;
        public static final Event Web_Started = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer$Event;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAWebPlayer$Event;-><clinit>()V");
            safedk_SAWebPlayer$Event_clinit_fcfb07f5070f22e34b6d5db610d40cc2();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAWebPlayer$Event;-><clinit>()V");
        }

        private Event(String str, int i) {
            super(str, i);
        }

        public static Event valueOf(String name) {
            return (Event) Enum.valueOf(Event.class, name);
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        static void safedk_SAWebPlayer$Event_clinit_fcfb07f5070f22e34b6d5db610d40cc2() {
            Web_Prepared = new Event("Web_Prepared", 0);
            Web_Loaded = new Event("Web_Loaded", 1);
            Web_Error = new Event("Web_Error", 2);
            Web_Click = new Event("Web_Click", 3);
            Web_Started = new Event("Web_Started", 4);
            Web_Layout = new Event("Web_Layout", 5);
            Web_Empty = new Event("Web_Empty", 6);
            $VALUES = new Event[]{Web_Prepared, Web_Loaded, Web_Error, Web_Click, Web_Started, Web_Layout, Web_Empty};
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAWebPlayer(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAWebPlayer(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SAWebPlayer(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.finishedLoading = false;
        this.holder = null;
        this.webView = null;
        this.expandedWebPlayer = null;
        this.resizedWebPlayer = null;
        this.origContentWidth = 0;
        this.origContentHeight = 0;
        this.contentWidth = 0;
        this.contentHeight = 0;
        this.holderWidth = -1;
        this.holderHeight = -1;
        this.holderBgColor = 0;
        this.eventListener = new Listener() { // from class: tv.superawesome.lib.sawebplayer.SAWebPlayer.1
            @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer.Listener
            public void saWebPlayerDidReceiveEvent(Event event, String destination) {
            }
        };
        this.mraid = new SAMRAID();
        this.holder = new FrameLayout(p1);
        this.holder.setClipChildren(false);
        this.holder.setBackgroundColor(this.holderBgColor);
        this.holder.setClipToPadding(false);
        this.webView = new SAWebView(p1);
        this.webView.setWebViewClient(new SAWebClient(this));
        this.webView.setWebChromeClient(new SAWebChromeClient(this));
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    public void safedk_SAWebPlayer_setContentSize_1fa15cd795a6a8c2f651b16f8dfc7b01(int p0, int p1) {
        this.origContentWidth = p0;
        this.origContentHeight = p1;
        this.contentWidth = p0;
        this.contentHeight = p1;
    }

    public void safedk_SAWebPlayer_setup_809db2618ab71271cbd93737242cdc67() {
        this.webView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.holder.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        FrameLayout frameLayout = this.holder;
        SAWebView sAWebView = this.webView;
        if (sAWebView != null) {
            frameLayout.addView(sAWebView);
        }
        FrameLayout frameLayout2 = this.holder;
        if (frameLayout2 != null) {
            addView(frameLayout2);
        }
        this.eventListener.saWebPlayerDidReceiveEvent(Event.Web_Prepared, null);
    }

    public void safedk_SAWebPlayer_onPageStarted_50cecd8927a4c9ad6fe5796ed0295149(WebView p0, String p1) {
        if (shouldOverrideUrlLoading(p0, p1)) {
            p0.stopLoading();
        }
    }

    public void safedk_SAWebPlayer_onPageFinished_37635561d40f2c5189810691ca83105a(WebView p0) {
        SuperAwesomeNetworkBridge.webviewLoadUrl(p0, "javascript:console.log('SAMRAID_EXT'+document.getElementsByTagName('html')[0].innerHTML);");
        this.finishedLoading = true;
        this.eventListener.saWebPlayerDidReceiveEvent(Event.Web_Started, null);
    }

    public boolean safedk_SAWebPlayer_shouldOverrideUrlLoading_583e93e3b7cbcb664d8a60b23b54271a(WebView p0, String p1) {
        SAMRAIDCommand command = new SAMRAIDCommand();
        boolean isMraid = command.isMRAIDCommand(p1);
        if (isMraid) {
            command.setListener(this);
            command.getQuery(p1);
            return false;
        }
        if (!this.finishedLoading) {
            return false;
        }
        if (p1.contains("sa-beta-ads-uploads-superawesome.netdna-ssl.com") && p1.contains("/iframes")) {
            return false;
        }
        this.eventListener.saWebPlayerDidReceiveEvent(Event.Web_Click, p1);
        return true;
    }

    public void safedk_SAWebPlayer_closeCommand_84bd82adba506f61d1aed03ebbfd685b() {
    }

    public void safedk_SAWebPlayer_expandCommand_4dbaab86e091857696b6b27c1df3a442(String p0) {
        SAUtils.SASize size = SAUtils.getRealScreenSize((Activity) getContext(), false);
        float scale = SAUtils.getScaleFactor((Activity) getContext());
        boolean oldV = Build.VERSION.SDK_INT < 19;
        int width = oldV ? size.width : (int) (size.width / scale);
        int height = oldV ? size.height : (int) (size.height / scale);
        this.expandedWebPlayer = new SAExpandedWebPlayer(getContext());
        this.expandedWebPlayer.setContentSize(width, height);
        this.expandedWebPlayer.setEventListener(this.eventListener);
        this.expandedWebPlayer.holderBgColor = -16777216;
        this.expandedWebPlayer.mraid.setExpandedCustomClosePosition(this.mraid.getExpandedCustomClosePosition());
        FrameLayout frameLayout = (FrameLayout) ((Activity) getContext()).findViewById(android.R.id.content);
        SAExpandedWebPlayer sAExpandedWebPlayer = this.expandedWebPlayer;
        if (sAExpandedWebPlayer != null) {
            frameLayout.addView(sAExpandedWebPlayer);
        }
        this.expandedWebPlayer.setup();
        if (p0 != null) {
            SAWebUtils.loadContentsOfURL(getContext(), p0, new SAWebUtils.Listener() { // from class: tv.superawesome.lib.sawebplayer.SAWebPlayer.2
                @Override // tv.superawesome.lib.sawebplayer.utilities.SAWebUtils.Listener
                public void didLoadContent(String content) {
                    if (content != null) {
                        SAWebPlayer.access$000(SAWebPlayer.this).loadHTML(null, content);
                    } else {
                        SAWebPlayer.access$000(SAWebPlayer.this).loadHTML(null, SAWebPlayer.access$100(SAWebPlayer.this));
                    }
                }
            });
        } else {
            this.expandedWebPlayer.loadHTML(null, this.html);
        }
    }

    public void safedk_SAWebPlayer_resizeCommand_ea91d83bf21dac807009baea2510e5ac() {
        float postScaleX = (this.webView.getMeasuredWidth() * this.webView.getScaleX()) / this.origContentWidth;
        float postScaleY = (this.webView.getMeasuredHeight() * this.webView.getScaleY()) / this.origContentHeight;
        int resizedWidth = (int) (this.mraid.getExpandedWidth() * postScaleX);
        int resizedHeight = (int) (this.mraid.getExpandedHeight() * postScaleY);
        this.resizedWebPlayer = new SAResizedWebPlayer(getContext());
        this.resizedWebPlayer.setContentSize(this.mraid.getExpandedWidth(), this.mraid.getExpandedHeight());
        this.resizedWebPlayer.setEventListener(this.eventListener);
        this.resizedWebPlayer.holderWidth = resizedWidth;
        this.resizedWebPlayer.holderHeight = resizedHeight;
        this.resizedWebPlayer.mraid.setExpandedCustomClosePosition(this.mraid.getExpandedCustomClosePosition());
        this.resizedWebPlayer.parentWebView = this.webView;
        FrameLayout frameLayout = (FrameLayout) ((Activity) getContext()).findViewById(android.R.id.content);
        SAResizedWebPlayer sAResizedWebPlayer = this.resizedWebPlayer;
        if (sAResizedWebPlayer != null) {
            frameLayout.addView(sAResizedWebPlayer);
        }
        this.resizedWebPlayer.setup();
        this.resizedWebPlayer.loadHTML(null, this.html);
    }

    public void safedk_SAWebPlayer_useCustomCloseCommand_a6505c8698c8696a17819767f9a91d46(boolean p0) {
        this.mraid.setExpandedCustomClosePosition(SAMRAIDCommand.CustomClosePosition.Unavailable);
    }

    public void safedk_SAWebPlayer_createCalendarEventCommand_cf663870e6f74f011b8ee57a170cd40d(String p0) {
    }

    public void safedk_SAWebPlayer_openCommand_b77933cbded77515e77bd9ae610dc1ad(String p0) {
        this.eventListener.saWebPlayerDidReceiveEvent(Event.Web_Click, p0);
    }

    public void safedk_SAWebPlayer_playVideoCommand_4652d67caaca9e42f5cf90bf797e4095(String p0) {
        if (p0 != null) {
            Intent intent = new Intent(getContext(), (Class<?>) SAMRAIDVideoActivity.class);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "link_url", p0);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(getContext(), intent);
        }
    }

    public void safedk_SAWebPlayer_storePictureCommand_69b10c1b8255c74c240f035f896a0509(String p0) {
    }

    public void safedk_SAWebPlayer_setOrientationPropertiesCommand_e84a07bb9d1b6d5db4f42460b7ce0d21(boolean p0, boolean p1) {
    }

    public void safedk_SAWebPlayer_setResizePropertiesCommand_0bf18ddfcc9385febae94519112333f9(int p0, int p1, int p2, int p3, SAMRAIDCommand.CustomClosePosition p4, boolean p5) {
        this.mraid.setResizeProperties(p0, p1, p2, p3, p4, p5);
    }

    public boolean safedk_SAWebPlayer_onConsoleMessage_cb50b0441dead496c75b79e4c96a769f(String p0) {
        Log.d("SuperAwesome-Console", p0);
        if (!p0.startsWith("SAMRAID_EXT")) {
            return false;
        }
        String msg = p0.substring(5);
        this.mraid.setHasMRAID(msg.contains("mraid.js"));
        if (this.mraid.hasMRAID()) {
            Log.d("SuperAwesome", "MRAID SHOULD BE PRESENT");
            SAUtils.SASize screen = SAUtils.getRealScreenSize((Activity) getContext(), false);
            this.mraid.setPlacementInline();
            this.mraid.setScreenSize(screen.width, screen.height);
            this.mraid.setMaxSize(screen.width, screen.height);
            this.mraid.setCurrentPosition(this.contentWidth, this.contentHeight);
            this.mraid.setDefaultPosition(this.contentWidth, this.contentHeight);
            this.mraid.setStateToDefault();
            this.mraid.setReady();
            this.mraid.setViewableTrue();
            if (Build.VERSION.SDK_INT < 19) {
                float scale = SAUtils.getScaleFactor((Activity) getContext());
                this.contentWidth = (int) (this.contentWidth * scale);
                this.contentHeight = (int) (this.contentHeight * scale);
                ViewGroup.LayoutParams params = this.webView.getLayoutParams();
                params.width = this.contentWidth;
                params.height = this.contentHeight;
                this.webView.setLayoutParams(params);
            }
        } else {
            Log.d("SuperAwesome", "MRAID SHOULD NOT BE PRESENT");
        }
        return true;
    }

    public void safedk_SAWebPlayer_onGlobalLayout_c1d7321d6f2f823370746cee4f059bfe() {
        Rect newValue = mapSourceSizeIntoBoundingSize(this.contentWidth, this.contentHeight, this.holder.getMeasuredWidth(), this.holder.getMeasuredHeight());
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(newValue.right, newValue.bottom);
        params.setMargins(newValue.left, newValue.top, 0, 0);
        this.webView.setLayoutParams(params);
        this.eventListener.saWebPlayerDidReceiveEvent(Event.Web_Layout, null);
    }

    public void safedk_SAWebPlayer_loadHTML_43aa951009fa6de75748c2c8b916aee5(String p0, String p1) {
        if (this.webView != null && p1 != null) {
            this.html = p1;
            this.mraid.setWebView(this.webView);
            this.mraid.injectMRAID();
            this.webView.loadHTML(p0, p1);
            this.eventListener.saWebPlayerDidReceiveEvent(Event.Web_Loaded, null);
        }
    }

    public FrameLayout safedk_SAWebPlayer_getHolder_79168a7f187d20f8ccefc55d1f99d5e7() {
        return this.holder;
    }

    public WebView safedk_SAWebPlayer_getWebView_120aa510e6fbb179d7059824e2311dfd() {
        return this.webView;
    }

    public void safedk_SAWebPlayer_setEventListener_d80ffdea96bb0e72ab0840fb1f4fb869(Listener p0) {
        if (p0 == null) {
            p0 = this.eventListener;
        }
        this.eventListener = p0;
    }

    private Rect safedk_SAWebPlayer_mapSourceSizeIntoBoundingSize_5885d874894710e70f2c6e31fa0a922d(float p0, float p1, float p2, float p3) {
        float H;
        float W;
        float Y;
        float X;
        float sourceRatio = p0 / p1;
        float boundingRatio = p2 / p3;
        if (sourceRatio > boundingRatio) {
            W = p2;
            H = W / sourceRatio;
            X = 0.0f;
            Y = (p3 - H) / 2.0f;
        } else {
            H = p3;
            W = sourceRatio * H;
            Y = 0.0f;
            X = (p2 - W) / 2.0f;
        }
        return new Rect((int) X, (int) Y, (int) W, (int) H);
    }
}
