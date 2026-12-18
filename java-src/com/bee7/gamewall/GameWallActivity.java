package com.bee7.gamewall;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class GameWallActivity extends Activity {
    public static final String IMMERSIVE_MODE_KEY = "immersiveMode";
    private static final String TAG = null;
    private boolean immersiveMode;
    private boolean visible;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallActivity;-><clinit>()V");
            safedk_GameWallActivity_clinit_f8eaf864d632bb62515c88a4e193171c();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameWallActivity() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallActivity;-><init>()V");
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.bee7");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_GameWallActivity_onCreate_0056352c8c9379a4b15de9121bda8096(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.bee7")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallActivity;->onDestroy()V");
        safedk_GameWallActivity_onDestroy_e0edcefe9c4586c70a21d005e9ba9703();
        startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallActivity;->onDestroy()V");
    }

    private GameWallActivity(StartTimeStats p1) {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/GameWallActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.bee7|Lcom/bee7/gamewall/GameWallActivity;-><init>()V")) {
            this.immersiveMode = false;
        }
    }

    static void safedk_GameWallActivity_clinit_f8eaf864d632bb62515c88a4e193171c() {
        TAG = GameWallActivity.class.getName();
    }

    protected void safedk_GameWallActivity_onCreate_0056352c8c9379a4b15de9121bda8096(Bundle p0) {
        Intent intent = getIntent();
        if (intent != null) {
            this.immersiveMode = safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(intent, "immersiveMode", false);
            if (this.immersiveMode && Build.VERSION.SDK_INT >= 19) {
                com.bee7.sdk.common.util.Utils.setImmersiveModeFlags(getWindow().getDecorView());
            }
        }
        this.visible = false;
        super.onCreate(p0);
        setContentView(R.layout.gamewall_activity);
        GameWallActivityImpl.sharedInstance().addGameWallContent(this);
        com.bee7.sdk.common.util.Logger.debug(TAG, "GW activity created", new Object[0]);
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        this.visible = true;
        GameWallActivityImpl.sharedInstance().resumeGameWall();
        com.bee7.sdk.common.util.Logger.debug(TAG, "GW activity resumed", new Object[0]);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.visible = false;
        GameWallActivityImpl.sharedInstance().pauseGameWall();
        com.bee7.sdk.common.util.Logger.debug(TAG, "GW activity paused", new Object[0]);
    }

    protected void safedk_GameWallActivity_onDestroy_e0edcefe9c4586c70a21d005e9ba9703() {
        this.visible = false;
        GameWallActivityImpl.sharedInstance().destroyGameWall();
        com.bee7.sdk.common.util.Logger.debug(TAG, "GW activity destroyed", new Object[0]);
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (!GameWallActivityImpl.sharedInstance().onBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        GameWallActivityImpl.sharedInstance().updateView();
        com.bee7.sdk.common.util.Logger.debug(TAG, "GW activity updated", new Object[0]);
    }

    public boolean isVisible() {
        return this.visible;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (this.immersiveMode && Build.VERSION.SDK_INT >= 19) {
            com.bee7.sdk.common.util.Utils.setImmersiveModeFlags(getWindow().getDecorView());
        }
    }
}
