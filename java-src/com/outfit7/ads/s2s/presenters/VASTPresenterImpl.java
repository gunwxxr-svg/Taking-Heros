package com.outfit7.ads.s2s.presenters;

import android.app.Activity;
import android.content.Intent;
import com.outfit7.ads.barcode.FingerprintPayload;
import com.outfit7.ads.configuration.ClipConfig;
import com.outfit7.ads.s2s.javascript.S2SBaseJSBridgeImpl;
import com.outfit7.ads.s2s.javascript.interfaces.S2SFullpageJSBridge;
import com.outfit7.ads.s2s.presenters.interfaces.VASTPresenter;
import com.outfit7.ads.s2s.presenters.interfaces.VASTPresenterCallback;
import com.outfit7.ads.s2s.presenters.vast.Communication;
import com.outfit7.ads.s2s.presenters.vast.O7VASTAdActivity;
import com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication;
import com.outfit7.ads.s2s.presenters.vast.interfaces.VASTCommunication;
import com.outfit7.funnetworks.util.Logger;
import com.safedk.android.internal.DexBridge;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import o7.org.nexage.sourcekit.vast.VASTPlayer;

/* JADX INFO: loaded from: classes2.dex */
public class VASTPresenterImpl implements VASTPlayer.VASTPlayerListener, VASTPresenter, MainCommunication {
    private static final String TAG = Logger.createTag(VASTPresenterImpl.class);
    private String clickUrl;
    private boolean closeUponCompletion;
    private ClipConfig config;
    private String content;
    private int fingerprint;
    private FingerprintPayload fingerprintPayload;
    private boolean isRewarded;
    private S2SFullpageJSBridge javascriptBridge;
    private boolean loaded;
    private VASTPresenterCallback presenterCallback;
    private VASTCommunication vastCommunication;
    private VASTPlayer vastPlayer;
    private Lock vLock = new ReentrantLock();
    private Condition vCond = this.vLock.newCondition();

    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Activity p0, Intent p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public VASTPresenterImpl(String content, VASTPresenterCallback presenterCallback, S2SFullpageJSBridge javascriptBridge, boolean isRewarded, ClipConfig config, boolean closeUponCompletion, FingerprintPayload fingerprintPayload, int fingerprint, String clickUrl) {
        this.presenterCallback = presenterCallback;
        this.javascriptBridge = javascriptBridge;
        this.isRewarded = isRewarded;
        this.content = content;
        this.config = config;
        this.closeUponCompletion = closeUponCompletion;
        this.fingerprintPayload = fingerprintPayload;
        this.fingerprint = fingerprint;
        this.clickUrl = clickUrl;
        javascriptBridge.isVast(true);
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.BasePresenter
    public boolean showAd(Activity activity) {
        Intent i = new Intent(activity, (Class<?>) O7VASTAdActivity.class);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(i, "adInstance", "" + hashCode());
        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(activity, i);
        return true;
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.BasePresenter
    public boolean loadAd(Activity activity) {
        Logger.debug(TAG, "loadClip");
        this.vLock.lock();
        try {
            S2SBaseJSBridgeImpl.pinJSInterface(this.javascriptBridge);
            this.javascriptBridge.setCurrentVASTPresenter(this);
            Communication.addInstanceMapping(this);
            this.vastPlayer = new VASTPlayer(activity, this);
            this.vastPlayer.loadVideoWithData(this.content);
            if (this.vCond.await(this.config.ad.rewardedClipLoadTimeoutSeconds * 1000, TimeUnit.MILLISECONDS) && this.loaded) {
                this.vLock.unlock();
                return true;
            }
            return false;
        } catch (InterruptedException e) {
        } finally {
            this.vLock.unlock();
        }
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.BasePresenter
    public void fail() {
        this.vLock.lock();
        try {
            this.vCond.signal();
        } finally {
            this.vLock.unlock();
        }
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.VASTPresenter
    public void cleanUp() {
        Communication.removeInstanceMapping("" + hashCode());
        S2SBaseJSBridgeImpl.unpinJSInterface(this.javascriptBridge);
    }

    @Override // com.outfit7.ads.s2s.presenters.interfaces.VASTPresenter
    public VASTCommunication getVASTCommunicationInterface() {
        return this.vastCommunication;
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public void runEndCardDelayedClosingRoutine() {
        this.presenterCallback.runEndCardDelayedClosingRoutine();
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public VASTPlayer getVastPlayer() {
        return this.vastPlayer;
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public void execJS(String javascript) {
        Logger.debug(TAG, "execJS = %s", (Object) javascript);
        Logger.debug(TAG, "jsInterface = %s", (Object) this);
        this.javascriptBridge.exec(javascript);
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public void registerTarget(VASTCommunication target) {
        this.vastCommunication = target;
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public boolean closeUponCompletion() {
        return this.closeUponCompletion;
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public String getClickUrl() {
        return this.clickUrl;
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public boolean isRewarded() {
        return this.isRewarded;
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public boolean getUseExtendedBarcode() {
        return this.config.ad.bannerFingerPrintingUseExtendedBarcode;
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public int getFingerprint() {
        return this.fingerprint;
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public long getTimestamp() {
        return this.fingerprintPayload.timestamp;
    }

    @Override // com.outfit7.ads.s2s.presenters.vast.interfaces.MainCommunication
    public int getPayload() {
        return this.fingerprintPayload.payload;
    }

    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
    public void vastReady() {
        Logger.debug(TAG, "vastReady");
        this.loaded = true;
        this.presenterCallback.storePresenter(this);
        this.vLock.lock();
        try {
            this.vCond.signal();
        } finally {
            this.vLock.unlock();
        }
    }

    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
    public void vastError(int error) {
        Logger.debug(TAG, "vastError = %s", (Object) Integer.valueOf(error));
        cleanUp();
        this.vLock.lock();
        try {
            this.vCond.signal();
        } finally {
            this.vLock.unlock();
        }
    }

    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
    public void vastClick() {
    }

    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
    public void vastComplete() {
    }

    @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
    public void vastDismiss() {
    }
}
