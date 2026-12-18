package tv.superawesome.lib.saadloader;

import android.content.Context;
import android.util.Log;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TJAdUnitConstants;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;
import tv.superawesome.lib.saadloader.postprocessor.SAProcessHTML;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.samodelspace.saad.SACreativeFormat;
import tv.superawesome.lib.samodelspace.saad.SAResponse;
import tv.superawesome.lib.samodelspace.vastad.SAVASTAd;
import tv.superawesome.lib.sanetwork.file.SAFileDownloader;
import tv.superawesome.lib.sanetwork.file.SAFileDownloaderInterface;
import tv.superawesome.lib.sanetwork.request.SANetwork;
import tv.superawesome.lib.sanetwork.request.SANetworkInterface;
import tv.superawesome.lib.sasession.defines.SAConfiguration;
import tv.superawesome.lib.sasession.session.ISASession;
import tv.superawesome.lib.sautils.SAUtils;
import tv.superawesome.lib.savastparser.SAVASTParser;
import tv.superawesome.lib.savastparser.SAVASTParserInterface;

/* JADX INFO: loaded from: classes4.dex */
public class SALoader {
    private Context context;
    private Executor executor;
    private boolean isDebug;
    private int timeout;

    public SALoader(Context context) {
        this(context, Executors.newSingleThreadExecutor(), false, 15000);
    }

    public SALoader(Context context, Executor executor, boolean isDebug, int timeout) {
        this.executor = null;
        this.timeout = 15000;
        this.context = null;
        this.isDebug = false;
        this.context = context;
        this.executor = executor;
        this.timeout = timeout;
        this.isDebug = isDebug;
    }

    public String getAwesomeAdsEndpoint(ISASession session, int placementId) {
        String str;
        try {
            String base = session.getBaseUrl();
            try {
                char last = base.charAt(base.length() - 1);
                String separator = last == '/' ? "" : "/";
                str = base + separator + "ad/" + placementId;
            } catch (Exception e) {
                str = base + "/ad/" + placementId;
            }
            return str;
        } catch (Exception e2) {
            return null;
        }
    }

    public JSONObject getAwesomeAdsQuery(ISASession session) {
        try {
            return SAJsonParser.newObject("test", Boolean.valueOf(session.getTestMode()), GeneralPropertiesWorker.SDK_VERSION, session.getVersion(), "rnd", Integer.valueOf(session.getCachebuster()), TJAdUnitConstants.String.BUNDLE, session.getPackageName(), "name", session.getAppName(), "dauid", Integer.valueOf(session.getDauId()), "ct", Integer.valueOf(session.getConnectionType().ordinal()), i.L, session.getLang(), "device", session.getDevice(), "pos", Integer.valueOf(session.getPos().getValue()), "skip", Integer.valueOf(session.getSkip().getValue()), "playbackmethod", Integer.valueOf(session.getPlaybackMethod().getValue()), "startdelay", Integer.valueOf(session.getStartDelay().getValue()), "instl", Integer.valueOf(session.getInstl().getValue()), i.WIDTH, Integer.valueOf(session.getWidth()), i.HEIGHT, Integer.valueOf(session.getHeight()));
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    public JSONObject getAwesomeAdsHeader(ISASession session) {
        try {
            return SAJsonParser.newObject("Content-Type", "application/json", Values.USER_AGENT, session.getUserAgent());
        } catch (Exception e) {
            return new JSONObject();
        }
    }

    public void loadAd(int placementId, ISASession session, SALoaderInterface listener) {
        String endpoint = getAwesomeAdsEndpoint(session, placementId);
        JSONObject query = getAwesomeAdsQuery(session);
        JSONObject header = getAwesomeAdsHeader(session);
        loadAd(endpoint, query, header, placementId, session.getConfiguration(), listener);
    }

    public void loadAd(final String endpoint, final JSONObject query, JSONObject header, final int placementId, final SAConfiguration configuration, SALoaderInterface listener) {
        final SALoaderInterface localListener = listener != null ? listener : new SALoaderInterface() { // from class: tv.superawesome.lib.saadloader.SALoader.1
            @Override // tv.superawesome.lib.saadloader.SALoaderInterface
            public void saDidLoadAd(SAResponse response) {
            }
        };
        SANetwork network = new SANetwork(this.executor, this.timeout);
        network.sendGET(endpoint, query, header, new SANetworkInterface() { // from class: tv.superawesome.lib.saadloader.SALoader.2
            @Override // tv.superawesome.lib.sanetwork.request.SANetworkInterface
            public void saDidGetResponse(int status, String data, boolean success) {
                if (!SALoader.this.isDebug) {
                    Log.d("SuperAwesome", success + " | " + status + " | " + endpoint + "?" + SAUtils.formGetQueryFromDict(query));
                }
                SALoader.this.processAd(placementId, data, status, configuration, localListener);
            }
        });
    }

    public void processAd(int placementId, String data, int status, SAConfiguration configuration, SALoaderInterface listener) {
        JSONObject jsonObject;
        final SALoaderInterface localListener = listener != null ? listener : new SALoaderInterface() { // from class: tv.superawesome.lib.saadloader.SALoader.3
            @Override // tv.superawesome.lib.saadloader.SALoaderInterface
            public void saDidLoadAd(SAResponse response) {
            }
        };
        final SAResponse response = new SAResponse();
        response.status = status;
        response.placementId = placementId;
        if (data == null) {
            localListener.saDidLoadAd(response);
        }
        try {
            jsonObject = new JSONObject(data);
        } catch (JSONException e) {
            jsonObject = new JSONObject();
        }
        final SAAd ad = new SAAd(placementId, configuration.ordinal(), jsonObject);
        response.format = ad.creative.format;
        response.ads.add(ad);
        switch (AnonymousClass5.$SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[ad.creative.format.ordinal()]) {
            case 1:
                localListener.saDidLoadAd(response);
                break;
            case 2:
                ad.creative.details.media.html = SAProcessHTML.formatCreativeIntoImageHTML(ad);
                localListener.saDidLoadAd(response);
                break;
            case 3:
                ad.creative.details.media.html = SAProcessHTML.formatCreativeIntoRichMediaHTML(ad, SAUtils.getCacheBuster());
                localListener.saDidLoadAd(response);
                break;
            case 4:
                ad.creative.details.media.html = SAProcessHTML.formatCreativeIntoTagHTML(ad);
                localListener.saDidLoadAd(response);
                break;
            case 5:
                Context con = this.isDebug ? null : this.context;
                SAVASTParser parser = new SAVASTParser(con, this.executor, this.timeout);
                parser.parseVAST(ad.creative.details.vast, new SAVASTParserInterface() { // from class: tv.superawesome.lib.saadloader.SALoader.4
                    @Override // tv.superawesome.lib.savastparser.SAVASTParserInterface
                    public void saDidParseVAST(SAVASTAd savastAd) {
                        ad.creative.details.media.vastAd = savastAd;
                        ad.creative.details.media.url = savastAd.url;
                        SAFileDownloader downloader = new SAFileDownloader(SALoader.this.context, SALoader.this.executor, SALoader.this.isDebug, SALoader.this.timeout);
                        downloader.downloadFileFrom(ad.creative.details.media.url, new SAFileDownloaderInterface() { // from class: tv.superawesome.lib.saadloader.SALoader.4.1
                            @Override // tv.superawesome.lib.sanetwork.file.SAFileDownloaderInterface
                            public void saDidDownloadFile(boolean success, String key, String playableDiskUrl) {
                                ad.creative.details.media.path = playableDiskUrl;
                                ad.creative.details.media.isDownloaded = playableDiskUrl != null;
                                localListener.saDidLoadAd(response);
                            }
                        });
                    }
                });
                break;
        }
    }

    /* JADX INFO: renamed from: tv.superawesome.lib.saadloader.SALoader$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/saadloader/SALoader$5;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/saadloader/SALoader$5;-><clinit>()V");
                safedk_SALoader$5_clinit_54c85a3e67483744a63a1dbbcfef2d8a();
                startTimeStats.stopMeasure("Ltv/superawesome/lib/saadloader/SALoader$5;-><clinit>()V");
            }
        }

        static void safedk_SALoader$5_clinit_54c85a3e67483744a63a1dbbcfef2d8a() {
            $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat = new int[SACreativeFormat.values().length];
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.invalid.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.image.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.rich.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.tag.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$tv$superawesome$lib$samodelspace$saad$SACreativeFormat[SACreativeFormat.video.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }
}
