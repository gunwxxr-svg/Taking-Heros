package com.outfit7.talkingfriends.tests;

import android.app.Activity;
import android.app.Instrumentation;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.support.annotation.NonNull;
import android.text.TextUtils;
import com.appnext.base.b.c;
import com.google.android.exoplayer2.DefaultRenderersFactory;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.ad.Interstitial;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class InterstitialAdsTesting {
    private static final int TIMEOUT_SEC = 10;
    private static final Handler mHandler;
    private String mCurrentInterstitial;
    private final Interstitial mInterstitial;
    private final Activity mRootActivity;
    public static final String TAG = Logger.createTag(InterstitialAdsTesting.class, "AdsTesting");
    private static final Lock mLock = new ReentrantLock();
    private static final Condition mFetchCondition = mLock.newCondition();
    private static final Condition mShownCondition = mLock.newCondition();
    private static final Handler mUiHandler = new Handler(Looper.getMainLooper());
    private final Instrumentation mInstrumentationTest = new Instrumentation();
    private final AtomicBoolean mFailedToShow = new AtomicBoolean(false);
    private final AtomicBoolean mRunning = new AtomicBoolean(false);
    private final List<String> mFailedAdProviderFetch = Collections.synchronizedList(new ArrayList());
    private final List<String> mFailedAdProviderShow = Collections.synchronizedList(new ArrayList());

    static {
        HandlerThread thread = new HandlerThread(TAG + "Thread");
        thread.start();
        mHandler = new Handler(thread.getLooper());
    }

    public InterstitialAdsTesting(Activity activity, Interstitial interstitial) {
        this.mInterstitial = interstitial;
        this.mRootActivity = activity;
    }

    public void start() {
        if (this.mRunning.get()) {
            Logger.warning(TAG, "Start: still working on ad provider, returning");
        } else {
            new Thread(new Runnable() { // from class: com.outfit7.talkingfriends.tests.InterstitialAdsTesting.1
                @Override // java.lang.Runnable
                public void run() {
                    InterstitialAdsTesting.this.mRunning.set(true);
                    InterstitialAdsTesting.this.mFailedAdProviderFetch.clear();
                    InterstitialAdsTesting.this.mFailedAdProviderShow.clear();
                    if (Logger.isDebugEnabled()) {
                        Logger.debug(InterstitialAdsTesting.TAG, "Start: started going through all available providers. Test mode is %s", (Object) (InterstitialAdsTesting.this.mInterstitial.isTestMode() ? c.jx : c.jy));
                    }
                    List<String> interstitialProviders = getInterstitialProviders();
                    if (Logger.isDebugEnabled()) {
                        Logger.debug(InterstitialAdsTesting.TAG, "Start: Providers that will be tested: %s", (Object) TextUtils.join(", ", interstitialProviders));
                    }
                    for (int i = 0; i < interstitialProviders.size(); i++) {
                        InterstitialAdsTesting.this.mCurrentInterstitial = interstitialProviders.get(i);
                        if (Logger.isDebugEnabled()) {
                            Logger.debug(InterstitialAdsTesting.TAG, "");
                            Logger.debug(InterstitialAdsTesting.TAG, "start: trying provider: %s, %s/%s <<<", InterstitialAdsTesting.this.mCurrentInterstitial, Integer.valueOf(i + 1), Integer.valueOf(interstitialProviders.size()));
                            Logger.debug(InterstitialAdsTesting.TAG, "start: setting interstitial provider to fetch to: %s", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                        }
                        InterstitialAdsTesting.mLock.lock();
                        try {
                            try {
                                InterstitialAdsTesting.this.mInterstitial.resetShownFlag();
                                InterstitialAdsTesting.this.mInterstitial.setManuallySelectedProvider(InterstitialAdsTesting.this.mCurrentInterstitial);
                                InterstitialAdsTesting.this.mInterstitial.fetchInterstitialAutomaticTest();
                                Logger.debug(InterstitialAdsTesting.TAG, "start: Waiting a maximum of %s seconds, for the ad to load", (Object) 10);
                                if (InterstitialAdsTesting.mFetchCondition.await(10L, TimeUnit.SECONDS)) {
                                    InterstitialAdsTesting.this.interstitialShow();
                                    Logger.debug(InterstitialAdsTesting.TAG, "start: Ad fetched, waiting on show - %s", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                                    InterstitialAdsTesting.mShownCondition.await();
                                    if (InterstitialAdsTesting.this.mFailedToShow.get()) {
                                        InterstitialAdsTesting.this.mFailedAdProviderShow.add(InterstitialAdsTesting.this.mCurrentInterstitial);
                                        Logger.error(InterstitialAdsTesting.TAG, "start: Interstitial was loaded, but failed to be shown - %s", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                                    }
                                    Logger.debug(InterstitialAdsTesting.TAG, "start: trying provider: %s >>>", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                                    InterstitialAdsTesting.mLock.unlock();
                                } else {
                                    Logger.error(InterstitialAdsTesting.TAG, "start: Failed to fetch interstitial: %s", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                                    InterstitialAdsTesting.this.mFailedAdProviderFetch.add(InterstitialAdsTesting.this.mCurrentInterstitial);
                                    InterstitialAdsTesting.this.mInterstitial.stopFetching();
                                    Logger.debug(InterstitialAdsTesting.TAG, "start: trying provider: %s >>>", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                                    InterstitialAdsTesting.mLock.unlock();
                                }
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                                InterstitialAdsTesting.mLock.unlock();
                            }
                        } catch (Throwable th) {
                            InterstitialAdsTesting.mLock.unlock();
                            throw th;
                        }
                    }
                    InterstitialAdsTesting.this.mRunning.set(false);
                    if (Logger.isDebugEnabled()) {
                        Logger.debug(InterstitialAdsTesting.TAG, "");
                        Logger.debug(InterstitialAdsTesting.TAG, "Start: finished going through all available providers. Test mode is %s", (Object) (InterstitialAdsTesting.this.mInterstitial.isTestMode() ? c.jx : c.jy));
                    }
                    if (Logger.isWarningEnabled()) {
                        Logger.warning(InterstitialAdsTesting.TAG, "Start: Providers that were tested: %s", (Object) TextUtils.join(", ", interstitialProviders));
                        Logger.warning(InterstitialAdsTesting.TAG, "Start: Providers that failed fetch: %s", (Object) TextUtils.join(", ", InterstitialAdsTesting.this.mFailedAdProviderFetch));
                        Logger.warning(InterstitialAdsTesting.TAG, "Start: Providers that failed show: %s", (Object) TextUtils.join(", ", InterstitialAdsTesting.this.mFailedAdProviderShow));
                    }
                    InterstitialAdsTesting.this.mInterstitial.setManuallySelectedProvider(null);
                }

                @NonNull
                private List<String> getInterstitialProviders() {
                    List<String> interstitialProviders = new ArrayList<>();
                    Interstitial unused = InterstitialAdsTesting.this.mInterstitial;
                    String[] adProviders = Interstitial.getAvailableProviders();
                    for (String interstitialName : adProviders) {
                        if (!interstitialName.matches("mopub-twitter-video|no-interstitial|All available|Grid defined")) {
                            interstitialProviders.add(interstitialName);
                        }
                    }
                    return interstitialProviders;
                }
            }, TAG + "Thread").start();
        }
    }

    public void onInterstitialLoaded() {
        if (this.mRunning.get()) {
            mHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.tests.InterstitialAdsTesting.2
                @Override // java.lang.Runnable
                public void run() {
                    Logger.debug(InterstitialAdsTesting.TAG, "onInterstitialLoaded: %s", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                    InterstitialAdsTesting.mLock.lock();
                    try {
                        InterstitialAdsTesting.mFetchCondition.signal();
                    } finally {
                        InterstitialAdsTesting.mLock.unlock();
                    }
                }
            });
        }
    }

    public void onInterstitialClosed() {
        if (this.mRunning.get()) {
            mHandler.post(new Runnable() { // from class: com.outfit7.talkingfriends.tests.InterstitialAdsTesting.3
                @Override // java.lang.Runnable
                public void run() {
                    Logger.debug(InterstitialAdsTesting.TAG, "onInterstitialClosed - %s", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                    InterstitialAdsTesting.mLock.lock();
                    try {
                        Thread.sleep(1000L);
                        InterstitialAdsTesting.mShownCondition.signal();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    } finally {
                        InterstitialAdsTesting.mLock.unlock();
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void interstitialShow() {
        this.mRootActivity.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingfriends.tests.InterstitialAdsTesting.4
            @Override // java.lang.Runnable
            public void run() {
                InterstitialAdsTesting.mLock.lock();
                try {
                    boolean shown = InterstitialAdsTesting.this.mInterstitial.showAd();
                    InterstitialAdsTesting.this.mFailedToShow.set(!shown);
                    if (shown) {
                        InterstitialAdsTesting.this.interstitialCloseProgrammatically();
                    } else {
                        InterstitialAdsTesting.mShownCondition.signal();
                    }
                    Logger.debug(InterstitialAdsTesting.TAG, "interstitial was shown: %s", (Object) Boolean.valueOf(shown));
                } finally {
                    InterstitialAdsTesting.mLock.unlock();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void interstitialCloseProgrammatically() {
        mHandler.postDelayed(new Runnable() { // from class: com.outfit7.talkingfriends.tests.InterstitialAdsTesting.5
            @Override // java.lang.Runnable
            public void run() {
                if (InterstitialAdsTesting.this.mRootActivity.hasWindowFocus()) {
                    Logger.debug(InterstitialAdsTesting.TAG, "It appears interstitial did not show - %s", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                    InterstitialAdsTesting.this.mFailedAdProviderShow.add(InterstitialAdsTesting.this.mCurrentInterstitial);
                    InterstitialAdsTesting.this.onInterstitialClosed();
                    return;
                }
                while (!InterstitialAdsTesting.this.mRootActivity.hasWindowFocus()) {
                    Logger.debug(InterstitialAdsTesting.TAG, "trying to close: %s", (Object) InterstitialAdsTesting.this.mCurrentInterstitial);
                    InterstitialAdsTesting.this.mInstrumentationTest.sendKeyDownUpSync(4);
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
                InterstitialAdsTesting.this.onInterstitialClosed();
            }
        }, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }
}
