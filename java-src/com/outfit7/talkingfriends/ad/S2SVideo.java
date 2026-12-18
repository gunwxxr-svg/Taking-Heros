package com.outfit7.talkingfriends.ad;

import android.webkit.JavascriptInterface;
import com.outfit7.funnetworks.util.Logger;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import o7.org.nexage.sourcekit.vast.VASTPlayer;

/* JADX INFO: loaded from: classes2.dex */
class S2SVideo implements S2SProtocol.JSCallback {
    private static final String TAG = Logger.createTag(S2SVideo.class);
    private String adProvider;
    private int done;
    private int fingerPrint;
    private AdProviderBase.FingerprintPayload fpPayload;
    private boolean haveAd;
    private S2SVideoManager manager;
    private String params;
    private VASTPlayer player;
    private S2STemplate template;
    private String version;
    private Lock lock = new ReentrantLock();
    private Condition cond = this.lock.newCondition();

    S2SVideo(S2SVideoManager manager, String adProvider, String version, String params) {
        this.manager = manager;
        this.adProvider = adProvider;
        this.params = params;
        this.version = version;
        try {
            this.template = S2STemplate.makeS2STemplate("video", adProvider, version);
        } catch (IOException e) {
            Logger.error(TAG, "", (Throwable) e);
        }
    }

    S2SVideo newInstance() {
        return new S2SVideo(this.manager, this.adProvider, this.version, this.params);
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getAdWidth() {
        return this.manager.getAdWidth();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getAdHeight() {
        return this.manager.getAdHeight();
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getScreenWidth() {
        throw new RuntimeException("Not applicable to videos.");
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public int getScreenHeight() {
        throw new RuntimeException("Not applicable to videos.");
    }

    @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSCallback
    public float getDPI() {
        throw new RuntimeException("Not applicable to videos.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adFailed(int reason) {
        this.lock.lock();
        try {
            this.done++;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adReady() {
        this.lock.lock();
        try {
            if (this.done == 0) {
                this.haveAd = true;
            }
            this.done++;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    void cancel() {
        this.lock.lock();
        try {
            this.done++;
            this.cond.signal();
        } finally {
            this.lock.unlock();
        }
    }

    public boolean fetchAd(int waitTimeSeconds) {
        boolean z = false;
        long tmStartLoadingTemplate = System.currentTimeMillis();
        setTimestampAndPayload();
        String setup = S2SVideoManager.getTemplateContent(waitTimeSeconds * 1000, this.template);
        if (setup != null) {
            long tmLeft = ((long) (waitTimeSeconds * 1000)) - (System.currentTimeMillis() - tmStartLoadingTemplate);
            if (tmLeft > 0) {
                this.lock.lock();
                try {
                    S2SProtocol.execJS(this.manager.getContext(), setup, new S2SProtocol.JSInterface(this) { // from class: com.outfit7.talkingfriends.ad.S2SVideo.1
                        private boolean closeUponCompletion;

                        {
                            S2SProtocol.pinJSInterface(this);
                            this.closeUponCompletion = true;
                        }

                        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
                        @JavascriptInterface
                        public void fail() {
                            S2SVideo.this.adFailed(3);
                        }

                        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
                        @JavascriptInterface
                        public String getParams() {
                            return S2SVideo.this.params;
                        }

                        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
                        protected void destroy() {
                            super.destroy();
                            S2SProtocol.unpinJSInterface(this);
                        }

                        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
                        @JavascriptInterface
                        public void setFingerPrint(int fingerPrint) {
                            Logger.debug("==800==", "setFingerPrint = %s", (Object) Integer.valueOf(fingerPrint));
                            S2SVideo.this.fingerPrint = fingerPrint;
                        }

                        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
                        public String getTimestampAndPayload() {
                            return S2SVideo.this.getTimestamp() + "_" + S2SVideo.this.getPayload();
                        }

                        @JavascriptInterface
                        public int getMaxDuration() {
                            return S2SVideo.this.manager.getMaxDuration();
                        }

                        @JavascriptInterface
                        public void setupVast(String content) {
                            Logger.debug("==800==", "setupVast, content = %s", (Object) content);
                            S2SVideo.this.player = new VASTPlayer(S2SVideo.this.manager.getContext(), new VASTPlayer.VASTPlayerListener() { // from class: com.outfit7.talkingfriends.ad.S2SVideo.1.1
                                @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                                public void vastReady() {
                                    Logger.debug("==992==", "vastReady");
                                    S2SVideo.this.adReady();
                                }

                                @Override // o7.org.nexage.sourcekit.vast.VASTPlayer.VASTPlayerListener
                                public void vastError(int error) {
                                    Logger.debug("==992==", "vastError = %s", (Object) Integer.valueOf(error));
                                    S2SVideo.this.adFailed(3);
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
                            });
                            S2SVideo.this.player.setCloseUponCompletion(this.closeUponCompletion);
                            S2SVideo.this.player.loadVideoWithData(content);
                        }

                        @JavascriptInterface
                        public void setCloseUponCompletion(boolean close) {
                            this.closeUponCompletion = close;
                        }

                        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
                        public void setBaseUrl(String url) {
                        }

                        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
                        @JavascriptInterface
                        public void logEvent(String event) {
                            throw new UnsupportedOperationException();
                        }

                        @Override // com.outfit7.talkingfriends.ad.S2SProtocol.JSInterface
                        @JavascriptInterface
                        public void logEventData(String event, String data) {
                            throw new UnsupportedOperationException();
                        }
                    });
                    this.cond.await(tmLeft, TimeUnit.MILLISECONDS);
                    z = this.haveAd;
                } catch (InterruptedException e) {
                } finally {
                    this.lock.unlock();
                }
            }
        }
        return z;
    }

    VASTPlayer getVastPlayer() {
        return this.player;
    }

    private int getFingerPrint() {
        return this.fingerPrint != 0 ? this.fingerPrint : this.manager.getFingerPrint("s2s:" + this.adProvider);
    }

    public int getPayload() {
        return this.fpPayload.payload;
    }

    public long getTimestamp() {
        return this.fpPayload.timestamp;
    }

    public void setTimestampAndPayload() {
        this.fpPayload = new AdProviderBase.FingerprintPayload();
    }
}
