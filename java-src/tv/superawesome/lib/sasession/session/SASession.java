package tv.superawesome.lib.sasession.session;

import android.content.Context;
import android.os.Looper;
import com.google.ads.AdRequest;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import tv.superawesome.lib.sasession.capper.ISACapper;
import tv.superawesome.lib.sasession.capper.SACapper;
import tv.superawesome.lib.sasession.capper.SACapperInterface;
import tv.superawesome.lib.sasession.defines.SAConfiguration;
import tv.superawesome.lib.sasession.defines.SARTBInstl;
import tv.superawesome.lib.sasession.defines.SARTBPlaybackMethod;
import tv.superawesome.lib.sasession.defines.SARTBPosition;
import tv.superawesome.lib.sasession.defines.SARTBSkip;
import tv.superawesome.lib.sasession.defines.SARTBStartDelay;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes4.dex */
public class SASession implements ISASession {
    private static final String DEVICE_PHONE = "phone";
    private static final String DEVICE_TABLET = "tablet";
    private static final String PRODUCTION_URL = "https://ads.superawesome.tv/v2";
    private static final String STAGING_URL = "https://ads.staging.superawesome.tv/v2";
    private String appName;
    private String baseUrl;
    private ISACapper capper;
    private SAConfiguration configuration;
    private SAUtils.SAConnectionType connectionType;
    private int dauId;
    private String device;
    private int height;
    private SARTBInstl instl;
    private String lang;
    private String packageName;
    private SARTBPlaybackMethod playbackMethod;
    private SARTBPosition pos;
    private SARTBSkip skip;
    private SARTBStartDelay startDelay;
    private boolean testEnabled;
    private String userAgent;
    private String version;
    private int width;

    public SASession(Context context) {
        this(context, Executors.newSingleThreadExecutor());
    }

    public SASession(Context context, Executor executor) {
        this.capper = null;
        this.capper = new SACapper(context, executor);
        setConfigurationProduction();
        disableTestMode();
        setDauId(0);
        setVersion(AdRequest.VERSION);
        this.packageName = context != null ? context.getPackageName() : "unknown";
        this.appName = context != null ? SAUtils.getAppLabel(context) : "unknown";
        this.connectionType = context != null ? SAUtils.getNetworkConnectivity(context) : SAUtils.SAConnectionType.unknown;
        this.lang = Locale.getDefault().toString();
        this.device = SAUtils.getSystemSize() == SAUtils.SASystemSize.phone ? DEVICE_PHONE : DEVICE_TABLET;
        this.instl = SARTBInstl.FULLSCREEN;
        this.pos = SARTBPosition.FULLSCREEN;
        this.skip = SARTBSkip.NO_SKIP;
        this.startDelay = SARTBStartDelay.PRE_ROLL;
        this.playbackMethod = SARTBPlaybackMethod.WITH_SOUND_ON_SCREEN;
        this.width = 0;
        this.height = 0;
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            this.userAgent = SAUtils.getUserAgent(context);
        } else {
            this.userAgent = SAUtils.getUserAgent(null);
        }
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public void prepareSession(final SASessionInterface listener) {
        this.capper.getDauID(new SACapperInterface() { // from class: tv.superawesome.lib.sasession.session.SASession.1
            @Override // tv.superawesome.lib.sasession.capper.SACapperInterface
            public void didFindDAUID(int dauID) {
                SASession.this.setDauId(dauID);
                if (listener != null) {
                    listener.didFindSessionReady();
                }
            }
        });
    }

    public void setConfiguration(SAConfiguration configuration) {
        if (configuration == SAConfiguration.PRODUCTION) {
            this.configuration = SAConfiguration.PRODUCTION;
            this.baseUrl = PRODUCTION_URL;
        } else {
            this.configuration = SAConfiguration.STAGING;
            this.baseUrl = STAGING_URL;
        }
    }

    public void setConfigurationProduction() {
        setConfiguration(SAConfiguration.PRODUCTION);
    }

    public void setConfigurationStaging() {
        setConfiguration(SAConfiguration.STAGING);
    }

    public void setTestMode(boolean testEnabled) {
        this.testEnabled = testEnabled;
    }

    public void enableTestMode() {
        setTestMode(true);
    }

    public void disableTestMode() {
        setTestMode(false);
    }

    public void setDauId(int dauId) {
        this.dauId = dauId;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public void setInstl(SARTBInstl instl) {
        this.instl = instl;
    }

    public void setPos(SARTBPosition pos) {
        this.pos = pos;
    }

    public void setSkip(SARTBSkip skip) {
        this.skip = skip;
    }

    public void setStartDelay(SARTBStartDelay startDelay) {
        this.startDelay = startDelay;
    }

    public void setPlaybackMethod(SARTBPlaybackMethod playbackMethod) {
        this.playbackMethod = playbackMethod;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setLanguage(String lang) {
        this.lang = lang;
    }

    public void setLanguage(Locale locale) {
        if (locale != null) {
            this.lang = locale.toString();
        }
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public String getBaseUrl() {
        return this.baseUrl;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public boolean getTestMode() {
        return this.testEnabled;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public int getDauId() {
        return this.dauId;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public String getVersion() {
        return this.version;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public SAConfiguration getConfiguration() {
        return this.configuration;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public int getCachebuster() {
        return SAUtils.getCacheBuster();
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public String getPackageName() {
        return this.packageName;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public String getAppName() {
        return this.appName;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public SAUtils.SAConnectionType getConnectionType() {
        return this.connectionType;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public String getLang() {
        return this.lang;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public String getDevice() {
        return this.device;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public String getUserAgent() {
        return this.userAgent;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public SARTBInstl getInstl() {
        return this.instl;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public SARTBPosition getPos() {
        return this.pos;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public SARTBSkip getSkip() {
        return this.skip;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public SARTBStartDelay getStartDelay() {
        return this.startDelay;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public SARTBPlaybackMethod getPlaybackMethod() {
        return this.playbackMethod;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public int getWidth() {
        return this.width;
    }

    @Override // tv.superawesome.lib.sasession.session.ISASession
    public int getHeight() {
        return this.height;
    }
}
