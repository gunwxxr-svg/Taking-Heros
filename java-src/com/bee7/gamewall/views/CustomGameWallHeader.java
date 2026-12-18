package com.bee7.gamewall.views;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bee7.gamewall.R;
import com.bee7.gamewall.interfaces.GamewallHeaderCallbackInterface;
import com.bee7.sdk.common.util.Utils;
import com.outfit7.funnetworks.ui.obstructions.DisplayObstructionsHelper;
import com.outfit7.funnetworks.ui.obstructions.DisplayObstructionsInfo;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class CustomGameWallHeader extends RelativeLayout {
    private static final String TAG = null;
    protected GamewallHeaderCallbackInterface gamewallHeaderCallbackInterface;
    private AutoResizeSingleLineTextView mTitle;
    protected View rootView;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/CustomGameWallHeader;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/CustomGameWallHeader;-><clinit>()V");
            safedk_CustomGameWallHeader_clinit_60d1cf9bf8a62c2446e61adb0c3fb019();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/CustomGameWallHeader;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CustomGameWallHeader(Context baseContext, GamewallHeaderCallbackInterface gamewallHeaderCallbackInterface) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/CustomGameWallHeader;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(baseContext, gamewallHeaderCallbackInterface, startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/CustomGameWallHeader;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;)V");
    }

    private void init() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/CustomGameWallHeader;->init()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/views/CustomGameWallHeader;->init()V");
            safedk_CustomGameWallHeader_init_0ac6fcabe3f2870dc03c021df98b74db();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/views/CustomGameWallHeader;->init()V");
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.bee7")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    static void safedk_CustomGameWallHeader_clinit_60d1cf9bf8a62c2446e61adb0c3fb019() {
        TAG = CustomGameWallHeader.class.getName();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CustomGameWallHeader(Context p1, GamewallHeaderCallbackInterface p2, StartTimeStats p3) {
        super(p1);
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/views/CustomGameWallHeader;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/views/CustomGameWallHeader;-><init>(Landroid/content/Context;Lcom/bee7/gamewall/interfaces/GamewallHeaderCallbackInterface;)V")) {
            return;
        }
        super(p1);
        this.gamewallHeaderCallbackInterface = p2;
        init();
    }

    private void safedk_CustomGameWallHeader_init_0ac6fcabe3f2870dc03c021df98b74db() {
        this.rootView = inflate(getContext(), R.layout.gamewall_header, this);
        this.mTitle = (AutoResizeSingleLineTextView) findViewById(R.id.gamewallHeaderTitleView);
        this.mTitle.setText(this.mTitle.getText().toString().toUpperCase());
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_title_font_file);
            if (Utils.hasText(fontFile)) {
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
        LinearLayout notchFill = (LinearLayout) this.rootView.findViewById(R.id.notchfill);
        DisplayObstructionsInfo displayObstructionsInfo = DisplayObstructionsHelper.getDisplayObstructionsInfo();
        if (displayObstructionsInfo != null && displayObstructionsInfo.hasObstructions()) {
            int topOffset = DisplayObstructionsHelper.getSafeAreaTop();
            notchFill.setBackgroundColor(getResources().getColor(R.color.bee7_notch_color));
            notchFill.setPadding(0, topOffset, 0, 0);
        }
    }
}
