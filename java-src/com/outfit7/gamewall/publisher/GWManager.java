package com.outfit7.gamewall.publisher;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.bee7.gamewall.GameWallImpl;
import com.bee7.gamewall.interfaces.ViewContainerClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class GWManager extends GameWallPublisherManagerV3 implements ViewContainerClient {
    private volatile int nGWBannerOK;
    private int reentered;
    private Handler uiHandler;

    public GWManager(Activity activity, ViewGroup placeholderViewGroup) {
        super(activity, placeholderViewGroup);
        this.uiHandler = new Handler(Looper.getMainLooper());
    }

    @Override // com.outfit7.gamewall.publisher.GameWallPublisherManager, com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void showInternal() {
        super.showInternal();
        enableGWBanner();
    }

    @Override // com.outfit7.gamewall.publisher.GameWallPublisherManager, com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void hideInternal() {
        if (this.reentered == 0) {
            this.reentered++;
            try {
                super.hideInternal();
                disableGWBanner();
            } finally {
                this.reentered--;
            }
        }
    }

    public void enableGWBanner() {
        this.nGWBannerOK++;
        toggleGWBannerMaybe();
    }

    public void disableGWBanner() {
        this.nGWBannerOK--;
        toggleGWBannerMaybe();
    }

    private void toggleGWBannerMaybe() {
        this.uiHandler.postDelayed(new Runnable() { // from class: com.outfit7.gamewall.publisher.GWManager.1
            public static void safedk_GameWallImpl_toggleNotificationShowing_2fa78950c5cadfbc5419ef49136025be(GameWallImpl p0, boolean p1) {
                Logger.d("Bee7|SafeDK: Call> Lcom/bee7/gamewall/GameWallImpl;->toggleNotificationShowing(Z)V");
                if (DexBridge.isSDKEnabled("com.bee7")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/GameWallImpl;->toggleNotificationShowing(Z)V");
                    p0.toggleNotificationShowing(p1);
                    startTimeStats.stopMeasure("Lcom/bee7/gamewall/GameWallImpl;->toggleNotificationShowing(Z)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this != null && GWManager.this.getGameWall() != null) {
                    if (GWManager.this.nGWBannerOK > 0) {
                        safedk_GameWallImpl_toggleNotificationShowing_2fa78950c5cadfbc5419ef49136025be(GWManager.this.getGameWall(), true);
                        com.outfit7.funnetworks.util.Logger.debug("==1420==", "showGWBanner");
                    } else {
                        safedk_GameWallImpl_toggleNotificationShowing_2fa78950c5cadfbc5419ef49136025be(GWManager.this.getGameWall(), false);
                        com.outfit7.funnetworks.util.Logger.debug("==1420==", "hideGWBanner");
                    }
                }
            }
        }, 500L);
    }

    @Override // com.bee7.gamewall.interfaces.Bee7GameWallManagerV3
    public void startLoadingNativeAd() {
    }

    @Override // com.bee7.gamewall.interfaces.Bee7GameWallManagerV3
    public boolean isNativeAdValid() {
        return false;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7GameWallManagerV3
    public boolean showNativeAdInViews(Map<String, View> adViews, Map<String, Object> params) {
        return false;
    }

    @Override // com.bee7.gamewall.interfaces.Bee7GameWallManagerV3
    public void closeNativeAd() {
    }
}
