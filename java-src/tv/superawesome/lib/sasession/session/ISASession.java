package tv.superawesome.lib.sasession.session;

import tv.superawesome.lib.sasession.defines.SAConfiguration;
import tv.superawesome.lib.sasession.defines.SARTBInstl;
import tv.superawesome.lib.sasession.defines.SARTBPlaybackMethod;
import tv.superawesome.lib.sasession.defines.SARTBPosition;
import tv.superawesome.lib.sasession.defines.SARTBSkip;
import tv.superawesome.lib.sasession.defines.SARTBStartDelay;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes2.dex */
public interface ISASession {
    String getAppName();

    String getBaseUrl();

    int getCachebuster();

    SAConfiguration getConfiguration();

    SAUtils.SAConnectionType getConnectionType();

    int getDauId();

    String getDevice();

    int getHeight();

    SARTBInstl getInstl();

    String getLang();

    String getPackageName();

    SARTBPlaybackMethod getPlaybackMethod();

    SARTBPosition getPos();

    SARTBSkip getSkip();

    SARTBStartDelay getStartDelay();

    boolean getTestMode();

    String getUserAgent();

    String getVersion();

    int getWidth();

    void prepareSession(SASessionInterface sASessionInterface);
}
