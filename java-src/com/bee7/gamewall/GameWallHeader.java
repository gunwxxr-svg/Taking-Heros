package com.bee7.gamewall;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Typeface;
import android.support.constraint.ConstraintLayout;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bee7.gamewall.interfaces.GamewallHeaderCallbackInterface;
import com.bee7.gamewall.views.AutoResizeSingleLineTextView;
import com.bee7.gamewall.views.Bee7ImageView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class GameWallHeader extends ConstraintLayout {
    private static final String TAG = null;
    public static float bottomPaddingRatio;
    private Bee7ImageView closeIcon;
    private GamewallHeaderCallbackInterface gamewallHeaderCallbackInterface;
    private AutoResizeSingleLineTextView mTitle;
    protected boolean resizeTextViewOnConfigurationChanged;
    private LinearLayout titleLayout;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallHeader;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallHeader;-><clinit>()V");
            safedk_GameWallHeader_clinit_f59cdc10bd963a8a01f8e3ddb77b8950();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallHeader;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallHeader(Context context, GamewallHeaderCallbackInterface gamewallHeaderCallbackInterface) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallHeader;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, gamewallHeaderCallbackInterface, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallHeader;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;)V");
    }

    static /* synthetic */ GamewallHeaderCallbackInterface access$000(GameWallHeader x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallHeader;->access$000(Lcom/bee7/gamewall/GameWallHeader;)Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallHeader;->access$000(Lcom/bee7/gamewall/GameWallHeader;)Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;");
        GamewallHeaderCallbackInterface gamewallHeaderCallbackInterface = x0.gamewallHeaderCallbackInterface;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallHeader;->access$000(Lcom/bee7/gamewall/GameWallHeader;)Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;");
        return gamewallHeaderCallbackInterface;
    }

    static /* synthetic */ LinearLayout access$100(GameWallHeader x0) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallHeader;->access$100(Lcom/bee7/gamewall/GameWallHeader;)Landroid/widget/LinearLayout;");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            return new LinearLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallHeader;->access$100(Lcom/bee7/gamewall/GameWallHeader;)Landroid/widget/LinearLayout;");
        LinearLayout linearLayout = x0.titleLayout;
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallHeader;->access$100(Lcom/bee7/gamewall/GameWallHeader;)Landroid/widget/LinearLayout;");
        return linearLayout;
    }

    private void calculateTextSize() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallHeader;->calculateTextSize()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallHeader;->calculateTextSize()V");
            safedk_GameWallHeader_calculateTextSize_f6294b7865908405b12d2d00fe0deda3();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallHeader;->calculateTextSize()V");
        }
    }

    private void init() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallHeader;->init()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallHeader;->init()V");
            safedk_GameWallHeader_init_a7de0ce31557878646a267008035e509();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallHeader;->init()V");
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallHeader;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onConfigurationChanged(newConfig);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallHeader;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
        safedk_GameWallHeader_onConfigurationChanged_c8539908438eb631dec970e3ecb905ca(newConfig);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallHeader;->onConfigurationChanged(Landroid/content/res/Configuration;)V");
    }

    @Override // android.support.constraint.ConstraintLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    static void safedk_GameWallHeader_clinit_f59cdc10bd963a8a01f8e3ddb77b8950() {
        TAG = GameWallHeader.class.getName();
        bottomPaddingRatio = -1.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private GameWallHeader(Context p1, GamewallHeaderCallbackInterface p2, StartTimeStats p3) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallHeader;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallHeader;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;)V")) {
            return;
        }
        super(p1);
        this.gamewallHeaderCallbackInterface = p2;
        this.resizeTextViewOnConfigurationChanged = true;
        init();
    }

    private void safedk_GameWallHeader_init_a7de0ce31557878646a267008035e509() {
        inflate(getContext(), R.layout.gamewall_header, this);
        if (bottomPaddingRatio > 0.0f && (((ViewGroup) getChildAt(0)).getChildAt(0) instanceof RelativeLayout)) {
            getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bee7.gamewall.GameWallHeader.1
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    GameWallHeader.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    com.bee7.sdk.common.util.Logger.debug("==1300==", "rl onGlobalLayout, w = " + GameWallHeader.this.getWidth(), new Object[0]);
                    com.bee7.sdk.common.util.Logger.debug("==1300==", "rl onGlobalLayout, h = " + GameWallHeader.this.getHeight(), new Object[0]);
                    int bp = (int) (GameWallHeader.this.getHeight() * GameWallHeader.bottomPaddingRatio);
                    GameWallHeader.this.getChildAt(0).setPadding(0, 0, 0, bp);
                }
            });
        }
        this.mTitle = (AutoResizeSingleLineTextView) findViewById(R.id.gamewallHeaderTitleView);
        this.mTitle.setText(this.mTitle.getText().toString().toUpperCase());
        this.titleLayout = (LinearLayout) findViewById(R.id.layout1);
        this.closeIcon = (Bee7ImageView) findViewById(R.id.gamewallHeaderButtonClose);
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_title_font_file);
            if (com.bee7.sdk.common.util.Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.mTitle.setTypeface(typeface);
                this.mTitle.setIncludeFontPadding(false);
                this.mTitle.invalidate();
                int shadowId = getResources().getIdentifier("gamewallHeaderTitleViewShadow", "id", getContext().getPackageName());
                if (shadowId != 0) {
                    AutoResizeSingleLineTextView shadow = (AutoResizeSingleLineTextView) findViewById(shadowId);
                    shadow.setText(this.mTitle.getText().toString().toUpperCase());
                    shadow.setTypeface(typeface);
                    shadow.setIncludeFontPadding(false);
                    shadow.invalidate();
                }
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        calculateTextSize();
        this.closeIcon.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.GameWallHeader.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (GameWallHeader.access$000(GameWallHeader.this) != null) {
                    GameWallHeader.access$000(GameWallHeader.this).onClose();
                }
            }
        });
    }

    protected void safedk_GameWallHeader_onConfigurationChanged_c8539908438eb631dec970e3ecb905ca(Configuration p0) {
        super.onConfigurationChanged(p0);
        calculateTextSize();
    }

    private void safedk_GameWallHeader_calculateTextSize_f6294b7865908405b12d2d00fe0deda3() {
        if (this.resizeTextViewOnConfigurationChanged) {
            int offset = getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_header_textandicon_offset);
            this.mTitle.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_header_text_size));
            this.mTitle.setIncludeFontPadding(false);
            DisplayMetrics displaymetrics = new DisplayMetrics();
            WindowManager windowManager = (WindowManager) getContext().getSystemService("window");
            windowManager.getDefaultDisplay().getMetrics(displaymetrics);
            int textViewWidth = displaymetrics.widthPixels - offset;
            ViewGroup.LayoutParams params3 = this.mTitle.getLayoutParams();
            params3.width = textViewWidth;
            this.mTitle.setLayoutParams(params3);
            int shadowId = getResources().getIdentifier("gamewallHeaderTitleViewShadow", "id", getContext().getPackageName());
            if (shadowId != 0) {
                AutoResizeSingleLineTextView shadow = (AutoResizeSingleLineTextView) findViewById(shadowId);
                shadow.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.bee7_gamewall_header_text_size));
                shadow.setIncludeFontPadding(false);
                ViewGroup.LayoutParams paramsSh = this.mTitle.getLayoutParams();
                paramsSh.width = textViewWidth;
                shadow.setLayoutParams(paramsSh);
            }
            this.mTitle.post(new Runnable() { // from class: com.bee7.gamewall.GameWallHeader.3
                @Override // java.lang.Runnable
                public void run() {
                    GameWallHeader.access$100(GameWallHeader.this).setVisibility(0);
                }
            });
        }
    }
}
