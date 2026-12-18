package com.p002iqzone.android;

import android.app.Activity;
import android.content.Context;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import iqzone.lb;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public class IQzoneInterstitialAdManager {
    private final AdEventsListener a;
    private final String b;
    private final Context c;
    private Activity d;
    private IQzoneInterstitialAd e;
    private final Executor f = new lb(Executors.newSingleThreadExecutor());
    private IQzoneInterstitialAd g;

    public IQzoneInterstitialAdManager(Context context, String placementID, AdEventsListener loadedListener) {
        this.c = context.getApplicationContext();
        this.b = placementID;
        this.a = loadedListener;
    }

    public synchronized void onAttached(final Activity activity) {
        this.d = activity;
        final IQzoneInterstitialAd myInterstitial = this.e;
        if (myInterstitial != null) {
            IQzoneThreadBridge.executorExecute(this.f, new Runnable() { // from class: com.iqzone.android.IQzoneInterstitialAdManager.1
                @Override // java.lang.Runnable
                public void run() {
                    myInterstitial.onAttached(activity);
                }
            });
        }
    }

    public synchronized void onDetached() {
        this.d = null;
        final IQzoneInterstitialAd myInterstitial = this.e;
        this.e = null;
        if (myInterstitial != null) {
            IQzoneThreadBridge.executorExecute(this.f, new Runnable() { // from class: com.iqzone.android.IQzoneInterstitialAdManager.2
                @Override // java.lang.Runnable
                public void run() {
                    myInterstitial.onDetached();
                }
            });
        }
    }

    public synchronized void loadInterstitial() {
        loadInterstitial(null);
    }

    public synchronized void cancel() {
        if (this.e != null) {
            this.e.cancel();
            this.e = null;
        }
    }

    public synchronized void loadInterstitial(String placementIDParam) {
        String placementIDToUse;
        if (placementIDParam == null) {
            placementIDToUse = this.b;
        } else {
            placementIDToUse = placementIDParam;
        }
        if (this.e == null) {
            AdEventsListener listener = new AdEventsListener() { // from class: com.iqzone.android.IQzoneInterstitialAdManager.3
                @Override // com.p002iqzone.android.AdEventsListener
                public void adLoaded() {
                    IQzoneInterstitialAdManager.this.a.adLoaded();
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void adImpression() {
                    IQzoneInterstitialAdManager.this.a.adImpression();
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void adFailedToLoad() {
                    synchronized (IQzoneInterstitialAdManager.this) {
                        final IQzoneInterstitialAd myInterstitial = IQzoneInterstitialAdManager.this.e;
                        IQzoneInterstitialAdManager.this.e = null;
                        if (myInterstitial != null) {
                            IQzoneThreadBridge.executorExecute(IQzoneInterstitialAdManager.this.f, new Runnable() { // from class: com.iqzone.android.IQzoneInterstitialAdManager.3.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    myInterstitial.onDetached();
                                }
                            });
                        }
                    }
                    IQzoneInterstitialAdManager.this.a.adFailedToLoad();
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void videoStarted() {
                    IQzoneInterstitialAdManager.this.a.videoStarted();
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void videoCompleted(boolean skipped) {
                    IQzoneInterstitialAdManager.this.a.videoCompleted(skipped);
                }

                @Override // com.p002iqzone.android.AdEventsListener
                public void adDismissed() {
                    IQzoneInterstitialAdManager.this.a.adDismissed();
                }
            };
            this.g = null;
            this.e = new IQzoneInterstitialAd(this.c, placementIDToUse, listener, this.d);
        }
    }

    public synchronized void showInterstitial() {
        if (this.e != null && this.e.isAdLoaded()) {
            IQzoneInterstitialAd myInterstitial = this.e;
            this.g = myInterstitial;
            this.e = null;
            myInterstitial.presentIfLoaded();
        }
    }
}
