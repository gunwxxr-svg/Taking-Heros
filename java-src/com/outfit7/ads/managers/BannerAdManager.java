package com.outfit7.ads.managers;

import android.app.Activity;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.ads.R;
import com.outfit7.ads.adapters.AdOpenCloseCallback;
import com.outfit7.ads.adapters.BannerAdapter;
import com.outfit7.ads.adproviders.AdProvidersRegistry;
import com.outfit7.ads.adrollers.BannerAdRoller;
import com.outfit7.ads.barcode.AdBarcodePainter;
import com.outfit7.ads.configuration.BannerConfig;
import com.outfit7.ads.configuration.ConfigurationParser;
import com.outfit7.ads.events.BannerEventHandler;
import com.outfit7.ads.events.BaseEventHandler;
import com.outfit7.ads.interfaces.O7AdInfo;
import com.outfit7.ads.interfaces.O7AdType;
import com.outfit7.ads.interfaces.O7AdapterInfo;
import com.outfit7.ads.interfaces.O7BannerAd;
import com.outfit7.ads.selectors.AdSelector;
import com.outfit7.ads.summary.AdSummaryEventHandler;
import com.outfit7.ads.utils.HandlerFactory;
import com.outfit7.ads.utils.Stopwatch;
import com.outfit7.ads.utils.Workaround;
import com.outfit7.ads.utils.s2s.DeviceSizeProvider;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.util.ArrayList;
import java.util.List;
import junit.framework.Assert;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
public class BannerAdManager extends CommonAdManager<BannerConfig> implements O7BannerAd, AdOpenCloseCallback {
    private static final String TAG = Logger.createTag(BannerAdManager.class);
    private List<Pair<String, Long>> bannerDurationsList;
    private int bannerPosition;
    private Stopwatch bannerShownTimeStopwatch;
    private boolean bannersShowing;
    private boolean isBannerForceHidden;
    private boolean isBannerPaused;
    private BannerAdRoller mAdRoller;
    private ViewGroup mConsumerViewContainer;
    private ViewGroup mO7AdViewContainer;
    private BannerAdapter previousProvider;
    private boolean previousProviderUsedOverdueBanner;

    public BannerAdManager(Activity activity, ConfigurationParser configurationParser, AdSelector adSelector, AdProvidersRegistry adProvidersRegistry, Handler uiHandler, Handler mHandler, DeviceSizeProvider deviceSizeProvider, BaseEventHandler eventHandler, AdSummaryEventHandler adSummaryEventHandler) {
        super(activity, configurationParser, adSelector, adProvidersRegistry, uiHandler, mHandler, O7AdType.BANNER, deviceSizeProvider, eventHandler, adSummaryEventHandler);
        this.bannerPosition = -1;
        this.isBannerPaused = false;
        this.isBannerForceHidden = false;
        this.bannerShownTimeStopwatch = new Stopwatch(getClass().getSimpleName());
        this.bannersShowing = false;
        this.bannerDurationsList = new ArrayList();
        this.previousProviderUsedOverdueBanner = false;
        this.mAdRoller = new BannerAdRoller(HandlerFactory.createHandler(BannerAdRoller.class), uiHandler, this, getManagerConfig(), getAdSelector());
        this.mO7AdViewContainer = (ViewGroup) LayoutInflater.from(activity.getApplicationContext()).inflate(R.layout.o7adcontainer, (ViewGroup) null);
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public Class<BannerConfig> getManagerConfigClass() {
        return BannerConfig.class;
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public List<String> getGridProviderList() {
        return getManagerConfig().adProviderPriority;
    }

    @Override // com.outfit7.ads.managers.CommonAdManager
    public void setupAdProviders() {
        super.setupAdProviders();
        this.mAdRoller.setConfig(getManagerConfig());
    }

    @Override // com.outfit7.ads.interfaces.O7BannerAd
    public void show(Activity activity, FrameLayout container) {
        Util.ensureUiThread();
        Assert.assertNotNull(container);
        Logger.debug(TAG, "showBanner");
        this.mConsumerViewContainer = container;
        this.mAdRoller.start(activity);
        this.isBannerForceHidden = false;
    }

    public void onBannerLoaded(BannerAdapter adapter, Activity activity, boolean usingOverdueBannerDuringLoading) {
        Util.ensureUiThread();
        if (this.mAdRoller.isAdRollerStopped()) {
            Logger.debug(TAG, "Banner ad roller is stopped, not showing the ad");
            return;
        }
        this.mO7AdViewContainer.setVisibility(0);
        boolean adLabel = getManagerConfig().adLabel;
        int adLabelVisible = adLabel ? 0 : 4;
        this.mO7AdViewContainer.findViewById(R.id.adLabelContainer).setVisibility(adLabelVisible);
        Logger.debug(TAG, "Showing adLabel: %s", (Object) Boolean.valueOf(adLabel));
        ViewGroup bannerContainer = (ViewGroup) this.mO7AdViewContainer.findViewById(R.id.activead);
        bannerContainer.removeAllViews();
        bannerContainer.setVisibility(0);
        View adapterView = getAdapterView(adapter);
        if (adapterView != null && removeParent(adapterView, "adapterView")) {
            if (adapterView != null) {
                bannerContainer.addView(adapterView);
            }
            ViewGroup.LayoutParams lp = bannerContainer.getLayoutParams();
            Logger.debug(TAG, "width x height: %s x %s", Integer.valueOf(lp.width), Integer.valueOf(lp.height));
            this.mConsumerViewContainer.setVisibility(0);
            this.mConsumerViewContainer.removeAllViews();
            if (removeParent(this.mO7AdViewContainer, "o7AdViewContainer")) {
                ViewGroup viewGroup = this.mConsumerViewContainer;
                ViewGroup viewGroup2 = this.mO7AdViewContainer;
                if (viewGroup2 != null) {
                    viewGroup.addView(viewGroup2);
                }
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bannerContainer.getLayoutParams();
                int adapterWidth = adapter.getWidth();
                if (adapterWidth == BannerAdapter.SMART_BANNER_WIDTH) {
                    layoutParams.width = -2;
                } else {
                    Display display = ((WindowManager) activity.getSystemService("window")).getDefaultDisplay();
                    DisplayMetrics metrics = new DisplayMetrics();
                    display.getMetrics(metrics);
                    layoutParams.width = (int) (adapterWidth * metrics.density);
                }
                setBannersShown(adapter, usingOverdueBannerDuringLoading);
                adapter.show(activity, this);
                setupFingerprint(adapter);
                positionBanner(activity);
            }
        }
    }

    @Workaround
    private View getAdapterView(BannerAdapter adapter) {
        try {
            return adapter.getView();
        } catch (Exception e) {
            Logger.error(TAG, "getAdapterView()", (Throwable) e);
            return null;
        }
    }

    private void setupFingerprint(BannerAdapter adapter) {
        LinearLayout barCode;
        adapter.setTimestampAndPayload();
        RelativeLayout barCodeContainer = (RelativeLayout) this.mO7AdViewContainer.findViewById(R.id.adBarCodeContainer);
        if (!getManagerConfig().ad.useBannerFingerPrinting) {
            barCodeContainer.setVisibility(8);
            return;
        }
        barCodeContainer.setBackgroundColor(-16777216);
        barCodeContainer.setVisibility(0);
        boolean useExtendedBarcode = true;
        if (getManagerConfig() != null) {
            useExtendedBarcode = getManagerConfig().ad.bannerFingerPrintingUseExtendedBarcode;
        }
        Logger.debug(TAG, "BannerAdManager useExtendedBarcode = %s", (Object) Boolean.valueOf(useExtendedBarcode));
        if (useExtendedBarcode) {
            barCode = AdBarcodePainter.setupExtendedBarCode(getActivity(), adapter.getFingerPrint(), O7AdType.BANNER.getFingerprintType(), adapter.getPayload().payload, adapter.getPayload().timestamp);
        } else {
            barCode = AdBarcodePainter.setupShortBarCode(getActivity(), adapter.getFingerPrint());
        }
        barCodeContainer.removeAllViews();
        if (barCode != null) {
            barCodeContainer.addView(barCode);
        }
    }

    private boolean removeParent(View view, String name) {
        if (name == null) {
            name = "";
        }
        ViewParent adapterParent = view.getParent();
        if (adapterParent != null) {
            Logger.debug(TAG, "Child still has a parent, removing it. %s", (Object) name);
            if (adapterParent instanceof ViewManager) {
                ((ViewManager) adapterParent).removeView(view);
            } else {
                Logger.error(TAG, "Child has a parent but its not an instanceof ViewManager hieararchy which should never happen.This view will therefore not be shown. %s", name, new Exception());
                return false;
            }
        }
        return true;
    }

    @Override // com.outfit7.ads.interfaces.O7BannerAd
    public void hide() {
        Util.ensureUiThread();
        if (this.mConsumerViewContainer != null) {
            Logger.debug(TAG, "hideBanner");
            this.mConsumerViewContainer.setVisibility(8);
        }
        this.isBannerForceHidden = true;
        this.mAdRoller.stop();
        setBannersHidden();
    }

    @Override // com.outfit7.ads.interfaces.O7BannerAd
    public void setBannerPosition(int position, Activity activity) {
        this.bannerPosition = position;
        if (activity != null && this.mConsumerViewContainer != null) {
            positionBanner(activity);
        } else {
            Logger.debug(TAG, "Activity or mConsumerViewContainer is null. Setting position on next show");
        }
    }

    private void positionBanner(Activity activity) {
        if (this.bannerPosition == -1) {
            this.bannerPosition = activity.getResources().getBoolean(R.bool.barcodeContainerAboveBanner) ? 0 : 1;
        }
        boolean isBarcodeEnabled = getManagerConfig().ad.useBannerFingerPrinting;
        ViewGroup bannerContainer = (ViewGroup) this.mO7AdViewContainer.findViewById(R.id.activead);
        ViewGroup adBarCodeContainer = (ViewGroup) this.mO7AdViewContainer.findViewById(R.id.adBarCodeContainer);
        ViewGroup adLabelContainer = (ViewGroup) this.mO7AdViewContainer.findViewById(R.id.adLabelContainer);
        ImageView adLabelImageView = (ImageView) this.mO7AdViewContainer.findViewById(R.id.adLabel);
        RelativeLayout.LayoutParams bannerContainerParams = (RelativeLayout.LayoutParams) bannerContainer.getLayoutParams();
        RelativeLayout.LayoutParams barcodeParams = (RelativeLayout.LayoutParams) adBarCodeContainer.getLayoutParams();
        RelativeLayout.LayoutParams adLabelParams = (RelativeLayout.LayoutParams) adLabelContainer.getLayoutParams();
        FrameLayout.LayoutParams adLabelImageViewParams = (FrameLayout.LayoutParams) adLabelImageView.getLayoutParams();
        switch (this.bannerPosition) {
            case 1:
                if (isBarcodeEnabled) {
                    bannerContainerParams.addRule(2, R.id.adBarCodeContainer);
                    bannerContainerParams.addRule(3, 0);
                    barcodeParams.addRule(10, 0);
                    barcodeParams.addRule(12);
                } else {
                    bannerContainerParams.addRule(3, 0);
                    bannerContainerParams.addRule(2, 0);
                    bannerContainerParams.addRule(10, 0);
                    bannerContainerParams.addRule(12);
                }
                adLabelImageView.setImageDrawable(activity.getResources().getDrawable(R.drawable.ad_label_top));
                adLabelParams.addRule(2, R.id.activead);
                adLabelParams.addRule(3, 0);
                adLabelImageViewParams.gravity = 80;
                Logger.debug(TAG, "Banner on bottom");
                break;
            default:
                barcodeParams.addRule(12, 0);
                barcodeParams.addRule(10);
                if (isBarcodeEnabled) {
                    bannerContainerParams.addRule(2, 0);
                    bannerContainerParams.addRule(3, R.id.adBarCodeContainer);
                } else {
                    bannerContainerParams.addRule(2, 0);
                    bannerContainerParams.addRule(3, 0);
                    bannerContainerParams.addRule(10);
                    bannerContainerParams.addRule(12, 0);
                }
                adLabelImageView.setImageDrawable(activity.getResources().getDrawable(R.drawable.ad_label));
                adLabelParams.addRule(2, 0);
                adLabelParams.addRule(3, R.id.activead);
                adLabelImageViewParams.gravity = 48;
                Logger.debug(TAG, "Banner on top");
                break;
        }
        adBarCodeContainer.setLayoutParams(barcodeParams);
    }

    @Override // com.outfit7.ads.managers.CommonAdManager, com.outfit7.ads.interfaces.O7Ad
    public void onResume(Activity activity) {
        if (this.mAdRoller != null) {
            if (this.isBannerPaused && !this.isBannerForceHidden) {
                if (this.mConsumerViewContainer != null) {
                    Logger.debug(TAG, "Banners were showing before app pause, BannerAdRoller resumed");
                    this.mAdRoller.start(activity);
                } else {
                    Logger.debug(TAG, "Banners were showing before app pause, but UI not yet initialized. Not resuming BannerAdRoller. showBanners() needs to be called");
                }
                this.isBannerPaused = false;
                return;
            }
            if (this.isBannerForceHidden) {
                Logger.debug(TAG, "Banners were hidden by app - hide() was called before onResume.");
            } else {
                Logger.debug(TAG, "Banners weren't showing before pause or onResume was already called, not resuming BannerAdRoller.");
            }
        }
    }

    @Override // com.outfit7.ads.managers.CommonAdManager, com.outfit7.ads.interfaces.O7Ad
    public void onPause(Activity activity) {
        if (this.mAdRoller != null) {
            if (!this.mAdRoller.isAdRollerStopped()) {
                Logger.debug(TAG, "BannerAdRoller wasn't paused yet, pausing now");
                this.mAdRoller.stop();
                this.isBannerPaused = true;
                return;
            }
            Logger.debug(TAG, "Banners were already paused" + (this.isBannerPaused ? " in onPause" : "."));
        }
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdShown(O7AdapterInfo adapter) {
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdShownFail(O7AdType adType) {
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdClosed(O7AdapterInfo adapter, boolean isReward) {
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void onAdClicked(O7AdapterInfo adapter) {
        Logger.debug(TAG, "adapter: %s", (Object) adapter.getName());
        if (getCallback() != null) {
            getCallback().onAdClicked(new O7AdInfo(getAdType(), adapter));
        }
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void softPause(O7AdInfo o7AdInfo) {
    }

    @Override // com.outfit7.ads.adapters.AdOpenCloseCallback
    public void softResume(O7AdInfo o7AdInfo) {
    }

    public void clearBannerShownTimeStopwatch(boolean shouldRestart) {
        if (shouldRestart) {
            Logger.debug(TAG, "Banner adShown stopwatch restarted.");
            this.bannerShownTimeStopwatch.restart();
        } else {
            Logger.debug(TAG, "Banner adShown stopwatch cleared.");
            this.bannerShownTimeStopwatch.clear();
        }
    }

    private void setBannersShown(BannerAdapter bannerAdapter, boolean usingOverdueBannerDuringLoading) {
        Logger.debug(TAG, "");
        if (!this.bannersShowing) {
            Logger.debug(TAG, "banner-displayed event fired.");
            ((BannerEventHandler) getEventHandler()).onBannerDisplayed(bannerAdapter);
            this.bannerDurationsList = new ArrayList();
        }
        this.bannersShowing = true;
        if (this.previousProviderUsedOverdueBanner && this.bannerDurationsList.size() > 0) {
            Pair<String, Long> removedAdapter = this.bannerDurationsList.remove(this.bannerDurationsList.size() - 1);
            Logger.debug(TAG, "Removing previous one - " + ((String) removedAdapter.first) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + removedAdapter.second);
        }
        if (this.previousProvider != null) {
            Logger.debug(TAG, "bannerShownTimeStopwatch=" + this.bannerShownTimeStopwatch.getElapsedTimeMillis() + "  " + this.previousProvider.getAdProviderBEIdentifier());
            this.bannerDurationsList.add(new Pair<>(this.previousProvider.getAdProviderBEIdentifier(), Long.valueOf(this.bannerShownTimeStopwatch.getElapsedTimeMillis())));
        }
        this.bannerShownTimeStopwatch.resume();
        this.previousProvider = bannerAdapter;
        this.previousProviderUsedOverdueBanner = usingOverdueBannerDuringLoading;
    }

    private void setBannersHidden() {
        Logger.debug(TAG, "");
        BannerAdapter bannerAdapter = (BannerAdapter) this.mAdRoller.getAdapter();
        if (bannerAdapter == null) {
            Logger.debug(TAG, "Current banner adapter is null (previous = " + this.mAdRoller.getPreviousAdapter() + ")");
            bannerAdapter = this.mAdRoller.getPreviousAdapter();
            if (bannerAdapter == null) {
                Logger.debug(TAG, "Previous banner adapter is null. Returning...");
                return;
            }
        }
        this.bannerShownTimeStopwatch.pause();
        if (this.bannersShowing) {
            this.bannersShowing = false;
            Logger.debug(TAG, "bannerShownTimeStopwatch=" + this.bannerShownTimeStopwatch.getElapsedTimeMillis() + "  " + bannerAdapter.getAdProviderBEIdentifier());
            if (this.previousProviderUsedOverdueBanner && this.bannerDurationsList.size() > 0) {
                Pair<String, Long> removedAdapter = this.bannerDurationsList.remove(this.bannerDurationsList.size() - 1);
                Logger.debug(TAG, "Removing previous one - " + ((String) removedAdapter.first) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + removedAdapter.second + " - as overdue banner was used...");
            }
            this.bannerDurationsList.add(new Pair<>(bannerAdapter.getAdProviderBEIdentifier(), Long.valueOf(this.bannerShownTimeStopwatch.getElapsedTimeMillis())));
            ((BannerEventHandler) getEventHandler()).onBannerHidden(bannerAdapter, bannerDurationListToJson());
            this.previousProvider = null;
            this.bannerShownTimeStopwatch.clear();
        }
    }

    private String bannerDurationListToJson() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("{\"bannerDurations\":[");
        for (int i = 0; i < this.bannerDurationsList.size(); i++) {
            Pair<String, Long> pair = this.bannerDurationsList.get(i);
            if (i > 0) {
                stringBuilder.append(",");
            }
            stringBuilder.append("{\"adProvider\":\"" + ((String) pair.first) + "\", \"displayTime\":" + pair.second + "}");
        }
        stringBuilder.append(Constants.RequestParameters.RIGHT_BRACKETS);
        return stringBuilder.toString();
    }
}
