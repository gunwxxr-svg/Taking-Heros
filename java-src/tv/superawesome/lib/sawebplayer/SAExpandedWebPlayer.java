package tv.superawesome.lib.sawebplayer;

import android.app.Activity;
import android.content.Context;
import android.support.v4.internal.view.SupportMenu;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import tv.superawesome.lib.sautils.SAUtils;
import tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand;
import tv.superawesome.lib.sawebplayer.utilities.SAWebUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SAExpandedWebPlayer extends SAWebPlayer {
    protected Button closeButton;

    /* JADX WARN: Illegal instructions before constructor call */
    public SAExpandedWebPlayer(Context context) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAExpandedWebPlayer(Context context, AttributeSet attrs) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SAExpandedWebPlayer(Context context, AttributeSet attrs, int defStyleAttr) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attrs, defStyleAttr, startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer, tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void closeCommand() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->closeCommand()V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.closeCommand();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->closeCommand()V");
        safedk_SAExpandedWebPlayer_closeCommand_c1ff46452f5f8b1d1442929caf66f9da();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->closeCommand()V");
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer, tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void expandCommand(String url) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->expandCommand(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.expandCommand(url);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->expandCommand(Ljava/lang/String;)V");
        safedk_SAExpandedWebPlayer_expandCommand_eb691b271d70957a9d8a965c5bf3fa03(url);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->expandCommand(Ljava/lang/String;)V");
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer, tv.superawesome.lib.sawebplayer.SAWebChromeClient.Listener
    public boolean onConsoleMessage(String message) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->onConsoleMessage(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onConsoleMessage(message);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->onConsoleMessage(Ljava/lang/String;)Z");
        boolean zSafedk_SAExpandedWebPlayer_onConsoleMessage_8b4609d02f3792acb1f4f06afd430f8c = safedk_SAExpandedWebPlayer_onConsoleMessage_8b4609d02f3792acb1f4f06afd430f8c(message);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->onConsoleMessage(Ljava/lang/String;)Z");
        return zSafedk_SAExpandedWebPlayer_onConsoleMessage_8b4609d02f3792acb1f4f06afd430f8c;
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer, tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void resizeCommand() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->resizeCommand()V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.resizeCommand();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->resizeCommand()V");
        safedk_SAExpandedWebPlayer_resizeCommand_ae2558ad0da619ecdb8c40a46c1573dd();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->resizeCommand()V");
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer, tv.superawesome.lib.sawebplayer.mraid.SAMRAIDCommand.Listener
    public void setResizePropertiesCommand(int width, int height, int offsetX, int offestY, SAMRAIDCommand.CustomClosePosition customClosePosition, boolean allowOffscreen) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->setResizePropertiesCommand(IIIILtv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$CustomClosePosition;Z)V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.setResizePropertiesCommand(width, height, offsetX, offestY, customClosePosition, allowOffscreen);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->setResizePropertiesCommand(IIIILtv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$CustomClosePosition;Z)V");
        safedk_SAExpandedWebPlayer_setResizePropertiesCommand_8e0917d577476355cd4ad72ed083a707(width, height, offsetX, offestY, customClosePosition, allowOffscreen);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->setResizePropertiesCommand(IIIILtv/superawesome/lib/sawebplayer/mraid/SAMRAIDCommand$CustomClosePosition;Z)V");
    }

    @Override // tv.superawesome.lib.sawebplayer.SAWebPlayer
    public void setup() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->setup()V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.setup();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->setup()V");
        safedk_SAExpandedWebPlayer_setup_186b6936239c806c5b946634eba079c1();
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;->setup()V");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAExpandedWebPlayer(Context p1, StartTimeStats p2) {
        this(p1, (AttributeSet) null, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;)V")) {
            this(p1, (AttributeSet) null, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private SAExpandedWebPlayer(Context p1, AttributeSet p2, StartTimeStats p3) {
        this(p1, p2, 0);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
            this(p1, p2, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SAExpandedWebPlayer(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
            return;
        }
        super(p1, p2, p3);
        this.closeButton = null;
        this.holder.setBackgroundColor(-16777216);
    }

    public void safedk_SAExpandedWebPlayer_expandCommand_eb691b271d70957a9d8a965c5bf3fa03(String p0) {
    }

    public void safedk_SAExpandedWebPlayer_resizeCommand_ae2558ad0da619ecdb8c40a46c1573dd() {
    }

    public void safedk_SAExpandedWebPlayer_setResizePropertiesCommand_8e0917d577476355cd4ad72ed083a707(int p0, int p1, int p2, int p3, SAMRAIDCommand.CustomClosePosition p4, boolean p5) {
    }

    public void safedk_SAExpandedWebPlayer_closeCommand_c1ff46452f5f8b1d1442929caf66f9da() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof FrameLayout)) {
            ((FrameLayout) parent).removeView(this);
        }
    }

    public void safedk_SAExpandedWebPlayer_setup_186b6936239c806c5b946634eba079c1() {
        super.setup();
        if (this.mraid.getExpandedCustomClosePosition() != SAMRAIDCommand.CustomClosePosition.Unavailable) {
            RelativeLayout closeButtonHolder = new RelativeLayout(getContext());
            closeButtonHolder.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            FrameLayout frameLayout = this.holder;
            if (closeButtonHolder != null) {
                frameLayout.addView(closeButtonHolder);
            }
            this.closeButton = new Button(getContext());
            int btnWidth = (int) SAWebUtils.dipToPixels(getContext(), 50.0f);
            int btnHeight = (int) SAWebUtils.dipToPixels(getContext(), 50.0f);
            RelativeLayout.LayoutParams btnParams = new RelativeLayout.LayoutParams(btnWidth, btnHeight);
            switch (AnonymousClass2.$SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition[this.mraid.getExpandedCustomClosePosition().ordinal()]) {
                case 2:
                    btnParams.addRule(9, -1);
                    break;
                case 3:
                    btnParams.addRule(11, -1);
                    break;
                case 4:
                    btnParams.addRule(13, -1);
                    break;
                case 5:
                    btnParams.addRule(12, -1);
                    btnParams.addRule(9, -1);
                    break;
                case 6:
                    btnParams.addRule(12, -1);
                    btnParams.addRule(11, -1);
                    break;
                case 7:
                    btnParams.addRule(14, -1);
                    btnParams.addRule(10, -1);
                    break;
                case 8:
                    btnParams.addRule(14, -1);
                    btnParams.addRule(12, -1);
                    break;
            }
            this.closeButton.setBackgroundColor(SupportMenu.CATEGORY_MASK);
            this.closeButton.setText("X");
            this.closeButton.setTextColor(-1);
            this.closeButton.setLayoutParams(btnParams);
            this.closeButton.setOnClickListener(new View.OnClickListener() { // from class: tv.superawesome.lib.sawebplayer.SAExpandedWebPlayer.1
                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    SAExpandedWebPlayer.this.closeCommand();
                }
            });
            Button button = this.closeButton;
            if (button != null) {
                closeButtonHolder.addView(button);
            }
        }
    }

    /* JADX INFO: renamed from: tv.superawesome.lib.sawebplayer.SAExpandedWebPlayer$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer$2;-><clinit>()V");
                safedk_SAExpandedWebPlayer$2_clinit_5866ff298cedd71c9c9ae237ece7be77();
                startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/SAExpandedWebPlayer$2;-><clinit>()V");
            }
        }

        static void safedk_SAExpandedWebPlayer$2_clinit_5866ff298cedd71c9c9ae237ece7be77() {
            $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition = new int[SAMRAIDCommand.CustomClosePosition.values().length];
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition[SAMRAIDCommand.CustomClosePosition.Unavailable.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition[SAMRAIDCommand.CustomClosePosition.Top_Left.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition[SAMRAIDCommand.CustomClosePosition.Top_Right.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition[SAMRAIDCommand.CustomClosePosition.Center.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition[SAMRAIDCommand.CustomClosePosition.Bottom_Left.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition[SAMRAIDCommand.CustomClosePosition.Bottom_Right.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition[SAMRAIDCommand.CustomClosePosition.Top_Center.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$sawebplayer$mraid$SAMRAIDCommand$CustomClosePosition[SAMRAIDCommand.CustomClosePosition.Bottom_Center.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
        }
    }

    public boolean safedk_SAExpandedWebPlayer_onConsoleMessage_8b4609d02f3792acb1f4f06afd430f8c(String p0) {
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
                float scale = SAUtils.getScaleFactor((Activity) getContext());
                int width = (int) (screen.width / scale);
                int height = (int) (screen.height / scale);
                this.mraid.setStateToExpanded();
                this.mraid.setCurrentPosition(width, height - 1);
                this.mraid.setReady();
                return true;
            }
            return true;
        }
        return true;
    }
}
