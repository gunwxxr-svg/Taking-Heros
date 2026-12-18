package tv.superawesome.lib.saevents;

import android.app.Application;
import android.util.Log;
import android.webkit.WebView;
import android.widget.VideoView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.creatives.b.c;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes4.dex */
public class SAMoatModule {
    private static String TAG = null;
    private static final String kMoatClass = "tv.superawesome.lib.samoatevents.SAMoatEvents";
    private SAAd ad;
    private Class<?> moatClass;
    private Object moatInstance;
    private boolean moatLimiting = true;

    static {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/saevents/SAMoatModule;-><clinit>()V");
        if (DexBridge.isSDKEnabled("tv.superawesome")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/saevents/SAMoatModule;-><clinit>()V");
            safedk_SAMoatModule_clinit_1e32927ca68874857ad9db9fc45f6eab();
            startTimeStats.stopMeasure("Ltv/superawesome/lib/saevents/SAMoatModule;-><clinit>()V");
        }
    }

    static void safedk_SAMoatModule_clinit_1e32927ca68874857ad9db9fc45f6eab() {
        TAG = "SuperAwesome-Moat-Module";
    }

    public SAMoatModule(SAAd ad, boolean doLog) {
        this.moatClass = null;
        this.moatInstance = null;
        MyLog.mDoLog = doLog;
        this.ad = ad;
        if (SAUtils.isClassAvailable(kMoatClass)) {
            try {
                this.moatClass = Class.forName(kMoatClass);
                Constructor<?> moatConstructor = this.moatClass.getConstructor(new Class[0]);
                this.moatInstance = moatConstructor.newInstance(new Object[0]);
                MyLog.d(TAG, "Created SA Moat class instance " + this.moatInstance);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not create SA Moat class instance because " + e.getMessage());
                return;
            }
        }
        MyLog.e(TAG, "Could not create SA Moat class instance because tv.superawesome.lib.samoatevents.SAMoatEvents is not available");
    }

    public static void initMoat(Application application, boolean loggingEnabled) {
        if (SAUtils.isClassAvailable(kMoatClass)) {
            try {
                Class<?> moatCls = Class.forName(kMoatClass);
                Method method = moatCls.getMethod("initMoat", Application.class, Boolean.TYPE);
                method.invoke(moatCls, application, Boolean.valueOf(loggingEnabled));
                MyLog.d(TAG, "Initialised Moat instance successfully");
                return;
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not init Moat instance because " + e.getMessage());
                return;
            }
        }
        MyLog.e(TAG, "Could not init Moat instance because tv.superawesome.lib.samoatevents.SAMoatEvents is not available");
    }

    public boolean isMoatAllowed() {
        boolean response = false;
        int moatIntRand = SAUtils.randomNumberBetween(0, 100);
        double moatRand = ((double) moatIntRand) / 100.0d;
        if (this.ad != null && ((moatRand < this.ad.moat && this.moatLimiting) || !this.moatLimiting)) {
            response = true;
        }
        try {
            MyLog.i(TAG, "Is Moat allowed: moatRand=" + moatRand + " | ad.moat=" + this.ad.moat + " | moatLimiting=" + this.moatLimiting + " | response=" + response);
        } catch (Exception e) {
            MyLog.i(TAG, "Is Moat allowed: moatRand=" + moatRand + " | ad.moat=null | moatLimiting=" + this.moatLimiting + " | response=" + response);
        }
        return response;
    }

    public String startMoatTrackingForDisplay(WebView view) {
        boolean nullInstance = this.moatInstance != null;
        boolean isAllowed = isMoatAllowed();
        if (nullInstance && isAllowed) {
            try {
                HashMap<String, String> adData = new HashMap<>();
                adData.put("advertiserId", "" + this.ad.advertiserId);
                adData.put("campaignId", "" + this.ad.campaignId);
                adData.put("lineItemId", "" + this.ad.lineItemId);
                adData.put(c.c, "" + this.ad.creative.id);
                adData.put("app", "" + this.ad.appId);
                adData.put("placementId", "" + this.ad.placementId);
                adData.put("publisherId", "" + this.ad.publisherId);
                Method method = this.moatClass.getMethod("startMoatTrackingForDisplay", WebView.class, HashMap.class);
                Object returnValue = method.invoke(this.moatInstance, view, adData);
                MyLog.d(TAG, "Called 'startMoatTrackingForDisplay' with response " + returnValue);
                return (String) returnValue;
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'startMoatTrackingForDisplay' because " + e.getMessage());
                return "";
            }
        }
        MyLog.e(TAG, "Could not call 'startMoatTrackingForDisplay' because: Moat instance > " + nullInstance + " | isMoatAllowed > " + isAllowed);
        return "";
    }

    public boolean stopMoatTrackingForDisplay() {
        if (this.moatInstance != null) {
            try {
                Method method = this.moatClass.getMethod("stopMoatTrackingForDisplay", new Class[0]);
                Object returnValue = method.invoke(this.moatInstance, new Object[0]);
                MyLog.d(TAG, "Called 'stopMoatTrackingForDisplay' with response " + returnValue);
                return ((Boolean) returnValue).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'stopMoatTrackingForDisplay' because " + e.getMessage());
                return false;
            }
        }
        MyLog.e(TAG, "Could not call 'stopMoatTrackingForDisplay' because Moat instance is null");
        return false;
    }

    public boolean startMoatTrackingForVideoPlayer(VideoView videoView, int duration) {
        boolean nullInstance = this.moatInstance != null;
        boolean isAllowed = isMoatAllowed();
        if (nullInstance && isAllowed) {
            try {
                HashMap<String, String> adData = new HashMap<>();
                adData.put("advertiserId", "" + this.ad.advertiserId);
                adData.put("campaignId", "" + this.ad.campaignId);
                adData.put("lineItemId", "" + this.ad.lineItemId);
                adData.put(c.c, "" + this.ad.creative.id);
                adData.put("app", "" + this.ad.appId);
                adData.put("placementId", "" + this.ad.placementId);
                adData.put("publisherId", "" + this.ad.publisherId);
                Method method = this.moatClass.getMethod("startMoatTrackingForVideoPlayer", VideoView.class, HashMap.class, Integer.TYPE);
                Object returnValue = method.invoke(this.moatInstance, videoView, adData, Integer.valueOf(duration));
                MyLog.d(TAG, "Called 'startMoatTrackingForVideoPlayer' with response " + returnValue);
                return ((Boolean) returnValue).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'startMoatTrackingForVideoPlayer' because " + e.getMessage());
                return false;
            }
        }
        MyLog.e(TAG, "Could not call 'startMoatTrackingForVideoPlayer' because: Moat instance > " + nullInstance + " | isMoatAllowed > " + isAllowed);
        return false;
    }

    public boolean sendPlayingEvent(int position) {
        if (this.moatInstance != null) {
            try {
                Method method = this.moatClass.getMethod("sendPlayingEvent", Integer.TYPE);
                Object returnValue = method.invoke(this.moatInstance, Integer.valueOf(position));
                MyLog.d(TAG, "Called 'sendPlayingEvent' with response " + returnValue);
                return ((Boolean) returnValue).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'sendPlayingEvent' because " + e.getMessage());
                return false;
            }
        }
        MyLog.e(TAG, "Could not call 'sendPlayingEvent' because Moat instance is null");
        return false;
    }

    public boolean sendStartEvent(int position) {
        if (this.moatInstance != null) {
            try {
                Method method = this.moatClass.getMethod("sendStartEvent", Integer.TYPE);
                Object returnValue = method.invoke(this.moatInstance, Integer.valueOf(position));
                MyLog.d(TAG, "Called 'sendStartEvent' with response " + returnValue);
                return ((Boolean) returnValue).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'sendStartEvent' because " + e.getMessage());
                return false;
            }
        }
        MyLog.e(TAG, "Could not call 'sendStartEvent' because Moat instance is null");
        return false;
    }

    public boolean sendFirstQuartileEvent(int position) {
        if (this.moatInstance != null) {
            try {
                Method method = this.moatClass.getMethod("sendFirstQuartileEvent", Integer.TYPE);
                Object returnValue = method.invoke(this.moatInstance, Integer.valueOf(position));
                MyLog.d(TAG, "Called 'sendFirstQuartileEvent' with response " + returnValue);
                return ((Boolean) returnValue).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'sendFirstQuartileEvent' because " + e.getMessage());
                return false;
            }
        }
        MyLog.e(TAG, "Could not call 'sendFirstQuartileEvent' because Moat instance is null");
        return false;
    }

    public boolean sendMidpointEvent(int position) {
        if (this.moatInstance != null) {
            try {
                Method method = this.moatClass.getMethod("sendMidpointEvent", Integer.TYPE);
                Object returnValue = method.invoke(this.moatInstance, Integer.valueOf(position));
                MyLog.d(TAG, "Called 'sendMidpointEvent' with response " + returnValue);
                return ((Boolean) returnValue).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'sendMidpointEvent' because " + e.getMessage());
                return false;
            }
        }
        MyLog.e(TAG, "Could not call 'sendMidpointEvent' because Moat instance is null");
        return false;
    }

    public boolean sendThirdQuartileEvent(int position) {
        if (this.moatInstance != null) {
            try {
                Method method = this.moatClass.getMethod("sendThirdQuartileEvent", Integer.TYPE);
                Object returnValue = method.invoke(this.moatInstance, Integer.valueOf(position));
                MyLog.d(TAG, "Called 'sendThirdQuartileEvent' with response " + returnValue);
                return ((Boolean) returnValue).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'sendThirdQuartileEvent' because " + e.getMessage());
                return false;
            }
        }
        MyLog.e(TAG, "Could not call 'sendThirdQuartileEvent' because Moat instance is null");
        return false;
    }

    public boolean sendCompleteEvent(int position) {
        if (this.moatInstance != null) {
            try {
                Method method = this.moatClass.getMethod("sendCompleteEvent", Integer.TYPE);
                Object returnValue = method.invoke(this.moatInstance, Integer.valueOf(position));
                MyLog.d(TAG, "Called 'sendCompleteEvent' with response " + returnValue);
                return ((Boolean) returnValue).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'sendCompleteEvent' because " + e.getMessage());
                return false;
            }
        }
        MyLog.e(TAG, "Could not call 'sendCompleteEvent' because Moat instance is null");
        return false;
    }

    public boolean stopMoatTrackingForVideoPlayer() {
        if (this.moatInstance != null) {
            try {
                Method method = this.moatClass.getMethod("stopMoatTrackingForVideoPlayer", new Class[0]);
                Object returnValue = method.invoke(this.moatInstance, new Object[0]);
                MyLog.d(TAG, "Called 'stopMoatTrackingForVideoPlayer' with response " + returnValue);
                return ((Boolean) returnValue).booleanValue();
            } catch (Exception e) {
                e.printStackTrace();
                MyLog.e(TAG, "Could not call 'stopMoatTrackingForVideoPlayer' because " + e.getMessage());
                return false;
            }
        }
        MyLog.e(TAG, "Could not call 'stopMoatTrackingForVideoPlayer' because Moat instance is null");
        return false;
    }

    public void disableMoatLimiting() {
        this.moatLimiting = false;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static class MyLog {
        static boolean mDoLog;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/saevents/SAMoatModule$MyLog;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/saevents/SAMoatModule$MyLog;-><clinit>()V");
                mDoLog = true;
                startTimeStats.stopMeasure("Ltv/superawesome/lib/saevents/SAMoatModule$MyLog;-><clinit>()V");
            }
        }

        private MyLog() {
        }

        static void d(String tag, String message) {
            if (mDoLog) {
                Log.d(tag, message);
            }
        }

        static void w(String tag, String message) {
            if (mDoLog) {
                Log.w(tag, message);
            }
        }

        static void i(String tag, String message) {
            if (mDoLog) {
                Log.i(tag, message);
            }
        }

        static void e(String tag, String message) {
            if (mDoLog) {
                Log.e(tag, message);
            }
        }
    }
}
