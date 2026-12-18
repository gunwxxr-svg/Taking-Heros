package com.outfit7.talkingfriends.ad;

import android.app.Activity;
import android.view.View;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.custom.O7AdListener;
import com.outfit7.talkingfriends.ad.custom.O7AdView;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class O7AdProvider extends AdProviderBase implements O7AdListener {
    private static final String TAG = Logger.createTag(O7AdProvider.class);
    private Condition adReceivedCond;
    private ReentrantLock adReceivedLock;
    private String adServerUrl;
    private O7AdView adView;
    private long lastAdDelivered;
    private long lastAdReceived;
    private boolean provideAdditionalParameters;

    public O7AdProvider(BaseAdManager adManager, int width) {
        super(adManager, width);
        this.name = BaseAdManager.AD_PROVIDER_OUTFIT7;
        this.adReceivedLock = new ReentrantLock();
        this.adReceivedCond = this.adReceivedLock.newCondition();
        this.alwaysHide = true;
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void setup() {
        if (this.adView != null) {
            super.setup();
            return;
        }
        Logger.debug("==090==", "setup");
        this.adReceivedLock.lock();
        try {
            final Activity activity = AdManager.getAdManagerCallback().getActivity();
            activity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.ad.O7AdProvider.1
                @Override // java.lang.Runnable
                public void run() {
                    O7AdProvider.this.adView = new O7AdView(activity, O7AdProvider.this, O7AdProvider.this.width);
                    O7AdProvider.this.adView.setURL(O7AdProvider.this.adServerUrl, O7AdProvider.this.provideAdditionalParameters);
                    RelativeLayout topLevel = O7AdProvider.this.createTopLevel(O7AdProvider.this.adView);
                    O7AdView o7AdView = O7AdProvider.this.adView;
                    if (o7AdView != null) {
                        topLevel.addView(o7AdView);
                    }
                    O7AdProvider.this.setupLayout(topLevel);
                    O7AdProvider.this.adReceivedLock.lock();
                    try {
                        O7AdProvider.this.adReceivedCond.signal();
                    } finally {
                        O7AdProvider.this.adReceivedLock.unlock();
                    }
                }
            });
            if (Thread.currentThread() != Util.mainThread) {
                this.adReceivedCond.await();
            }
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase, com.outfit7.talkingfriends.ad.AdProvider
    public void onShow() {
        BaseAdManager baseAdManager = this.adManager;
        BaseAdManager.bannerHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.ad.O7AdProvider.2
            @Override // java.lang.Runnable
            public void run() {
                Logger.debug("==090==", "switchViews");
                O7AdProvider.this.adView.switchViews();
            }
        });
        super.onShow();
    }

    public void setURL(String adServerUrl, boolean provideAdditionalParameters) {
        this.adServerUrl = adServerUrl;
        this.provideAdditionalParameters = provideAdditionalParameters;
        if (this.adView != null) {
            this.adView.setURL(adServerUrl, provideAdditionalParameters);
        }
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    public synchronized View getAdView() {
        return (View) this.adView.getParent();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProvider
    public boolean requestFreshAd() {
        if (this.lastAdDelivered != this.lastAdReceived) {
            this.lastAdDelivered = this.lastAdReceived;
            return true;
        }
        this.adReceivedLock.lock();
        try {
            this.adView.nextAd();
            if (!this.adReceivedCond.await(AdManager.AD_REFRESH_TIMEOUT, TimeUnit.MILLISECONDS)) {
                this.failReason = "fail-timeout";
            } else if (this.lastAdDelivered != this.lastAdReceived) {
                return requestFreshAd();
            }
        } catch (InterruptedException e) {
        } finally {
            this.adReceivedLock.unlock();
        }
        return false;
    }

    @Override // com.outfit7.talkingfriends.ad.custom.O7AdListener
    public void onOk(O7AdView view) {
        this.adReceivedLock.lock();
        try {
            this.lastAdReceived = System.currentTimeMillis();
            Logger.debug("==090==", "onOk");
            this.adReceivedCond.signal();
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.custom.O7AdListener
    public void onFailed(O7AdView view, String msg, Exception e) {
        this.failReason = "fail-other";
        this.adReceivedLock.lock();
        try {
            this.adReceivedCond.signal();
            Logger.debug("==090==", "onFailed");
        } finally {
            this.adReceivedLock.unlock();
        }
    }

    @Override // com.outfit7.talkingfriends.ad.custom.O7AdListener
    public void onClick() {
        adClicked();
    }

    @Override // com.outfit7.talkingfriends.ad.AdProviderBase
    protected BaseAdManager.GridParams newGridParams() {
        return new BaseAdManager.GridParams() { // from class: com.outfit7.talkingfriends.ad.O7AdProvider.3
        };
    }
}
