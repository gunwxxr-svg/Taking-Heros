package tv.superawesome.lib.sawebplayer;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SAResizedWebPlayer extends SAExpandedWebPlayer {
    public WebView parentWebView;

    /* JADX WARN: Illegal instructions before constructor call */
    public SAResizedWebPlayer(Context context) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAResizedWebPlayer(Context context, AttributeSet attrs) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAResizedWebPlayer(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // tv.superawesome.lib.sawebplayer.SAExpandedWebPlayer, tv.superawesome.lib.sawebplayer.SAWebPlayer, tv.superawesome.lib.sawebplayer.SAWebChromeClient.Listener
    public boolean onConsoleMessage(String message) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;->onConsoleMessage(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onConsoleMessage(message);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;->onConsoleMessage(Ljava/lang/String;)Z");
        boolean zSafedk_SAResizedWebPlayer_onConsoleMessage_85234193f1c94d90c4033f0d63b8c2ed = safedk_SAResizedWebPlayer_onConsoleMessage_85234193f1c94d90c4033f0d63b8c2ed(message);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;->onConsoleMessage(Ljava/lang/String;)Z");
        return zSafedk_SAResizedWebPlayer_onConsoleMessage_85234193f1c94d90c4033f0d63b8c2ed;
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer, android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;->onGlobalLayout()V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onGlobalLayout();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;->onGlobalLayout()V");
        safedk_SAResizedWebPlayer_onGlobalLayout_0d1cc61ce9eb06a4f2b799a3d1979b76();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;->onGlobalLayout()V");
    }

    @Override // tv.superawesome.lib.sawebplayer.SAExpandedWebPlayer, tv.superawesome.lib.sawebplayer.SAWebPlayer, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAResizedWebPlayer(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAResizedWebPlayer(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SAResizedWebPlayer(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAResizedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            super(p1, p2, p3);
        }
    }

    public boolean safedk_SAResizedWebPlayer_onConsoleMessage_85234193f1c94d90c4033f0d63b8c2ed(String p0) {
        if (p0.startsWith("SAMRAID_EXT")) {
            String msg = p0.substring(5);
            this.mraid.setHasMRAID(msg.contains("mraid.js"));
            if (this.mraid.hasMRAID()) {
                SAUtils.SASize screen = SAUtils.getRealScreenSize((Activity) getContext(), false);
                this.mraid.setPlacementInline();
                this.mraid.setReady();
                this.mraid.setViewableTrue();
                this.mraid.setScreenSize(screen.width, screen.height);
                this.mraid.setMaxSize(screen.width, screen.height);
                this.mraid.setCurrentPosition(this.contentWidth, this.contentHeight);
                this.mraid.setDefaultPosition(this.contentWidth, this.contentHeight);
                this.mraid.setReady();
                this.mraid.setStateToResized();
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
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public void safedk_SAResizedWebPlayer_onGlobalLayout_0d1cc61ce9eb06a4f2b799a3d1979b76() {
        if (getContext() != null) {
            SAUtils.SASize screen = SAUtils.getRealScreenSize((Activity) getContext(), false);
            Rect rectangle = new Rect();
            Window window = ((Activity) getContext()).getWindow();
            window.getDecorView().getWindowVisibleDisplayFrame(rectangle);
            int bottom = screen.height - rectangle.bottom;
            this.webView.resize(this.holder.getMeasuredWidth(), this.holder.getMeasuredHeight());
            float wwWidth = this.webView.getMeasuredWidth() * this.webView.getScaleX();
            float wwHeight = this.webView.getMeasuredHeight() * this.webView.getScaleY();
            int[] ploc = {0, 0};
            this.parentWebView.getLocationInWindow(ploc);
            int pX = ploc[0];
            int pY = ploc[1];
            float pWidth = this.parentWebView.getMeasuredWidth() * this.parentWebView.getScaleX();
            float pHeight = this.parentWebView.getMeasuredHeight() * this.parentWebView.getScaleY();
            float pCenterX = pX + (pWidth / 2.0f);
            float pCenterY = pY + (pHeight / 2.0f);
            float tX = pCenterX - (wwWidth / 2.0f);
            if (tX < 0.0f) {
                tX = 0.0f;
            } else if (tX > screen.width - wwHeight) {
                tX = screen.width - wwHeight;
            }
            float tY = pCenterY - (wwHeight / 2.0f);
            if (tY < 0.0f) {
                tY = 0.0f;
            } else if (tY > (screen.height - bottom) - wwHeight) {
                tY = (screen.height - bottom) - wwHeight;
            }
            this.holder.setTranslationX(tX);
            this.holder.setTranslationY(tY);
        }
        this.eventListener.saWebPlayerDidReceiveEvent(SAWebPlayer.Event.Web_Layout, null);
    }
}
