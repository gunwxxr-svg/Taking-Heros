package com.smaato.soma.test;

import android.content.Context;
import android.os.AsyncTask;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.AdType;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.BannerStatus;
import com.smaato.soma.exception.BannerHttpRequestFailed;
import com.smaato.soma.exception.LoadingNewBannerFailedException;
import com.smaato.soma.internal.ReceivedBanner;
import com.smaato.soma.internal.requests.HttpConnectorInterface;
import com.smaato.soma.internal.utilities.ConnectionListenerInterface;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DummyConnector implements HttpConnectorInterface {
    public static String TAG;
    private static DummyConnector instance;
    private List<ReceivedBanner> mBannerList = new ArrayList();
    private int currentBanner = 0;
    private ConnectionListenerInterface mConnectionListener = null;
    private ReceivedBanner mNextBanner = null;

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/test/DummyConnector;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/test/DummyConnector;-><clinit>()V");
            safedk_DummyConnector_clinit_b56cb832d428e4f85afb71ca02606e38();
            startTimeStats.stopMeasure("Lcom/smaato/soma/test/DummyConnector;-><clinit>()V");
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private class DownloadTask extends AsyncTask<String, Void, ReceivedBannerInterface> {
        private DownloadTask() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public ReceivedBannerInterface doInBackground(String... params) {
            Log.d(DummyConnector.TAG, "Download task created");
            try {
                return DummyConnector.this.loadNewBanner(new URL(params[0]));
            } catch (Exception e) {
                Log.e(DummyConnector.TAG, "");
                return DummyConnector.this.mNextBanner;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(ReceivedBannerInterface result) {
            Log.d(DummyConnector.TAG, "Load async finished!");
            if (DummyConnector.this.mConnectionListener != null) {
                DummyConnector.this.mConnectionListener.bannerDownloadComplete(result);
            }
            super.onPostExecute(result);
        }
    }

    static void safedk_DummyConnector_clinit_b56cb832d428e4f85afb71ca02606e38() {
        TAG = "SOMA_DummyConnector";
    }

    private DummyConnector(String userAgent) {
    }

    public static DummyConnector getInstance() {
        if (instance == null) {
            instance = new DummyConnector("");
        }
        return instance;
    }

    public void setNextBanner(ReceivedBanner nextBanner) {
        Log.d(TAG, "Setting banner to " + nextBanner.getRichMediaData());
        this.mNextBanner = nextBanner;
    }

    public ReceivedBanner createImageBanner() {
        ReceivedBanner banner = new ReceivedBanner();
        banner.setStatus(BannerStatus.SUCCESS);
        banner.setAdType(AdType.IMAGE);
        banner.setImageUrl("http://i.xx.openx.com/ef3/ef31c13c898edcdfc73feb3c0193b64bcfa70082/754/7544eb4e2c8cb99b125559b8846ce948_2.jpeg");
        banner.setClickUrl("http://www.smaato.com");
        return banner;
    }

    public ReceivedBanner createRichMediaBanner() {
        ReceivedBanner banner = new ReceivedBanner();
        banner.setStatus(BannerStatus.SUCCESS);
        banner.setAdType(AdType.RICHMEDIA);
        banner.setAdText("<div class=\"tma-ad\" tma-zone-id=\"si-d6771f58-a5b2-45d7-4abf-3f35ecfaa50b\" tma-format=\"320x50\"></div>\n<script type=\"text/javascript\" src=\"http://relay.mobile.toboads.com/\"></script>");
        return banner;
    }

    public ReceivedBanner createRichMediaBanner2() {
        ReceivedBanner banner = new ReceivedBanner();
        banner.setStatus(BannerStatus.SUCCESS);
        banner.setAdType(AdType.RICHMEDIA);
        banner.setAdText("<script language='javascript' type='text/javascript'>__CrispApiUrl='http://api.crispwireless.com/';__CrispAdRequestUrl='http://cdn1.crispadvertising.com/afw/2.1/framework/client/adrequest.js';__CrispExternalViewURL='%VIEWURL%';__CrispExternalClickURL='%CLICKURL%';var _cacinit=function(){var src=__CrispAdRequestUrl;var props={zid:'1418',partnerkey:'afa1a1efc4977cc8bc83a8fe6a952a39',sitekey:'DEFAULT',publisherid:'374',divid:'',cb:Math.floor(Math.random()*99999999999)};var scripts=document.getElementsByTagName('script');var index=scripts.length-1;var me=scripts[index];var js=document.createElement('script');js.setAttribute('language','javascript');js.setAttribute('type','text/javascript');js.setAttribute('src',src);js.setAttribute('id','loader'+Math.random()*99999999999);js.setAttribute('defer','defer');js.onload=function(){js.onloadDone=true;crisploader.loader(props,this);};js.onreadystatechange=function(){if('loaded'===js.readyState){if(!js.onloadDone){js.onloadDone=true;crisploader.loader(props,this);}}};if(me.parentNode) me.parentNode.appendChild(js);};_cacinit();</script><noscript>Advertisement<img src='http://api.crispwireless.com/adRequest/control/noscript.gif?sitekey=DEFAULT&amp;partnerkey=afa1a1efc4977cc8bc83a8fe6a952a39&amp;zid=1418&amp;publisherid=374' style='display:none;' width='5' height='5'/></noscript><img src='http://api.crispwireless.com/adRequest/control/ad.gif?sitekey=DEFAULT&amp;partnerkey=afa1a1efc4977cc8bc83a8fe6a952a39&amp;zid=1418&amp;publisherid=374' style='display:none;' width='5' height='5'/><div id='beacon_8a7475eb48' style='position: absolute; left: 0px; top: 0px; visibility: hidden;'><img src='http://adelh.smaato.com/lg.php?bannerid=60196&amp;campaignid=3692&amp;zoneid=0&amp;loc=1&amp;referer=http%3A%2F%2Fadelh.smaato.com%2Faxmlrpc.php%3Fsize%3Dxlarge%26img%3Dtrue%26carrier%3DT-Mobile%2B%2528WiFi%252FWLAN%2529&amp;cb=8a7475eb48&amp;r_id=c161faf29bc4cd1b964223995850ece4&amp;r_ts=ln8y6l' width='0' height='0' alt='' style='width: 0px; height: 0px;' /></div>");
        return banner;
    }

    public ReceivedBanner createRichMediaBanner3() {
        ReceivedBanner banner = new ReceivedBanner();
        banner.setStatus(BannerStatus.SUCCESS);
        banner.setAdType(AdType.RICHMEDIA);
        banner.setAdText("<script language='javascript' type='text/javascript'>__CrispApiUrl='http://api.crispwireless.com/';__CrispAdRequestUrl='http://cdn1.crispadvertising.com/afw/2.1/framework/client/adrequest.js';__CrispExternalViewURL='%VIEWURL%';__CrispExternalClickURL='%CLICKURL%';var _cacinit=function(){var src=__CrispAdRequestUrl;var props={partnerkey:'afa1a1efc4977cc8bc83a8fe6a952a39',sitekey:'DEFAULT',bannerid:'4155',divid:'',cb:Math.floor(Math.random()*99999999999)};var scripts=document.getElementsByTagName('script');var index=scripts.length-1;var me=scripts[index];var js=document.createElement('script');js.setAttribute('language','javascript');js.setAttribute('type','text/javascript');js.setAttribute('src',src);js.setAttribute('id','loader'+Math.random()*99999999999);js.setAttribute('defer','defer');js.onload=function(){js.onloadDone=true;crisploader.loader(props,this);};js.onreadystatechange=function(){if('loaded'===js.readyState && !js.onloadDone){js.onloadDone=true;crisploader.loader(props,this);}};if(me.parentNode) me.parentNode.appendChild(js);};_cacinit();</script><noscript>Advertisement</noscript><div id='beacon_6af462c795' style='position: absolute; left: 0px; top: 0px; visibility: hidden;'><img src='http://adelh.smaato.com/lg.php?bannerid=57708&amp;campaignid=3692&amp;zoneid=0&amp;loc=1&amp;referer=http%3A%2F%2Fadelh.smaato.com%2Faxmlrpc.php%3Fsize%3Dxlarge%26img%3Dtrue%26carrier%3DT-Mobile%2B%2528WiFi%252FWLAN%2529&amp;cb=6af462c795&amp;r_id=20b1af536e51079d611b279e5e2e5a7e&amp;r_ts=ln8ydk' width='0' height='0' alt='' style='width: 0px; height: 0px;' /></div>");
        return banner;
    }

    public ReceivedBanner createNoAvailable() {
        ReceivedBanner banner = new ReceivedBanner();
        banner.setStatus(BannerStatus.ERROR);
        banner.setErrorCode(ErrorCode.NO_AD_AVAILABLE);
        banner.setErrorMessage("Currently no ad available.");
        return banner;
    }

    public void sendSomaTrackingPing(Context context) {
    }

    @Override // com.smaato.soma.internal.requests.HttpConnectorInterface
    public void setConnectionListener(ConnectionListenerInterface connectionListener) {
        this.mConnectionListener = connectionListener;
    }

    @Override // com.smaato.soma.internal.requests.HttpConnectorInterface
    public ReceivedBannerInterface loadNewBanner(URL url) throws LoadingNewBannerFailedException {
        if (this.mNextBanner != null) {
            Log.d(TAG, "Returning " + this.mNextBanner.getRichMediaData());
        } else {
            Log.d(TAG, "mNextBanner not set!");
        }
        ReceivedBanner banner = this.mNextBanner;
        return banner;
    }

    public ReceivedBanner getNextBanner() {
        return this.mNextBanner;
    }

    public void init() {
        this.mNextBanner = null;
    }

    @Override // com.smaato.soma.internal.requests.HttpConnectorInterface
    public boolean asyncLoadNewBanner(URL url) throws BannerHttpRequestFailed {
        Log.d(TAG, "Create new DownloadTask");
        SmaatoSOMASDKThreadBridge.asyncTaskExecute(new DownloadTask(), url.toString());
        return true;
    }

    @Override // com.smaato.soma.internal.requests.HttpConnectorInterface
    public void asyncLoadBeacons() {
    }
}
