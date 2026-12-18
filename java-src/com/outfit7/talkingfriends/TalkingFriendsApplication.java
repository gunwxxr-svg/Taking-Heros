package com.outfit7.talkingfriends;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.media.AudioRecord;
import android.os.Build;
import android.os.Environment;
import android.support.multidex.MultiDexApplication;
import android.view.SurfaceView;
import android.widget.ImageView;
import com.google.android.exoplayer2.source.hls.DefaultHlsExtractorFactory;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.engine.Engine;
import com.outfit7.engine.animation.BitmapProxy;
import com.outfit7.engine.animation.Effect;
import com.outfit7.engine.sound.Sound;
import com.outfit7.engine.soundProcessing.SoundProcessingSettings;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.exceptions.NonFatalReporting;
import com.outfit7.funnetworks.exceptions.OnTopExceptionCallback;
import com.outfit7.funnetworks.exceptions.TopExceptionHandler;
import com.outfit7.funnetworks.tracker.EventTracker;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.Util;
import com.outfit7.talkingfriends.ad.BaseAdManager;
import com.outfit7.talkingfriends.ad.postitial.O7Postitial;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.outfit7.talkingfriends.settings.BaseSettings;
import com.outfit7.video.avi.AviData;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tonyodev.fetch.FetchService;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TalkingFriendsApplication extends MultiDexApplication implements BaseAdManager.Parameters {
    public static final String FILE_DEBUG = "devel";
    public static final String FILE_TRACE = "trace";
    public static final String PREF_ABOUT_FB_URL = "aboutFBUrl";
    public static final String PREF_ABOUT_TWITTER_URL = "aboutTWUrl";
    public static final String PREF_DATA = "data";
    public static final String PREF_DEBUG_MODE = "debugMode";
    public static final String PREF_GAME_SETTINGS = "gameSettings";
    public static final String PREF_GOT_NOTIFICATION = "gotNotification";
    public static final String PREF_LISTEN_LONG = "listenLong";
    public static final String PREF_NEWSLETTER = "newsletter";
    public static final String PREF_PROMO_DIALOG = "promoDialog";
    public static final String PREF_PROMO_VIDEO = "promoVideo";
    public static final String PREF_PROMO_VIDEO_TEXT = "promoVideoText";
    public static final String PREF_PROMO_VIDEO_URL = "promoVideoUrl";
    public static final String PREF_SUBSCRIBED = "subscribed";
    public static final String PREF_SUBSCRIPTION_EMAIL = "subscriptionEmail";
    public static final String PREF_SUPERSTAR_MODE = "superstarMode";
    public static final String PREF_TRACE_MODE = "traceMode";
    public static final String PREF_VIDEO_GALLERY = "videoGallery";
    public static final String PREF_VIOLENCE = "violence";
    public static final String SHARED_PREFERENCES = "prefs";
    public static final String SHARED_PREFRENCES_NAME = "app_prefs";
    private static String appName;
    private static String appNameCompact;
    public static String appNameCompactShort;
    public static int arBufferSize;
    public static String assetsURLPrefixFallback;
    public static String aviFilename;
    public static Class<?> backgroundActivity;
    private static ImageView backgroundView;
    private static String currencyName;
    private static int effectiveSamplingRate;
    public static String facebookApiKey;
    public static String facebookApiSecret;
    private static String facebookAppId;
    public static String facebookPageId;
    public static String flurryApiKey;
    protected static boolean havePostitials;
    private static TalkingFriendsApplication instance;
    public static String likeURL;
    protected static TopExceptionHandler mTopExceptionHandler;
    private static MainProxy mainActivity;
    private static Activity mainActivityLegacy;
    public static int pcmDivisor;
    private static int rStringFBBecomeAFan;
    private static int rStringWardrobeImageEmailSubject;
    public static int sRate;
    private static String sampleImage;
    private static BaseSettings settings;
    private static SoundProcessingSettings soundProcessingSettings;
    public static Boolean superStarMode;
    private static SurfaceView surface;
    private static long usageTimeStart;
    private AviData aviData;
    private OnTopExceptionCallback onTopExceptionCallback = new OnTopExceptionCallback() { // from class: com.outfit7.talkingfriends.TalkingFriendsApplication.1
        @Override // com.outfit7.funnetworks.exceptions.OnTopExceptionCallback
        public void safelyCloseAndFinish() {
            EventTracker.endSessionDevel(TalkingFriendsApplication.this.getApplicationContext());
        }
    };
    public static final String TAG = TalkingFriendsApplication.class.toString();
    public static final String[] FACEBOOK_PERMISSIONS = {"publish_stream"};
    public static final long startupTime = System.currentTimeMillis();
    public static String udidPrefix = " nkt7";
    public static String udidHashPrefix = "f56468NBVte:;uzbdapkmklbn@{@{}56$%#?*$$";
    public static String gcmAccount = FunNetworks.gcmAccount;
    public static String gcmUnsbscribeURL = FunNetworks.gcmUnsbscribeURL;
    public static String VIDEO_UPLOAD_REGISTER_URL = "https://apps.outfit7.com/rest/talkingFriends/v1/video/register-upload/%s/%s/%s/";
    public static String VIDEO_UPLOAD_REGISTER_MAGIC = "070utf1t707";
    public static boolean showFacebookLike = false;
    public static boolean showGridOnStartup = true;
    protected static int notificationsBarID = 42;
    private static boolean usageTimerRunning = false;
    protected static String pathToSplashScreen = "animations/splash/Default.webp";
    protected static String pathToSplashScreenCN = "animations/splash/DefaultCN.webp";
    private static boolean inDebugMode = false;
    private static boolean violenceAllowed = true;
    public static String youtubeKeywords = "talking tom, talking tom cat, talking hippo, talking cat, cat, tom, tomcat, funny animation, funny cartoon, Outfit7, Outfit7TalkingTom";
    public static String aviGeom = "320:480";
    public static int aviGeomX = FetchService.ACTION_LOGGING;
    public static int aviGeomY = 480;
    public static boolean internalAssets = false;
    public static boolean dontUseWav = false;
    public static boolean RC = true;
    public static FacebookLogout fbLogout = new FacebookLogout();

    public static int safedk_Intent_getFlags_23dfb2233a61b05587d1b30fc400effd(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getFlags()I");
        if (p0 == null) {
            return 0;
        }
        return p0.getFlags();
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    public static void safedk_MultiDexApplication_startActivity_8cb5ef664f857c5f29d3a958b5fafec0(MultiDexApplication p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/multidex/MultiDexApplication;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        super.startActivity(p1);
    }

    public static void setEffectiveSamplingRate(int samplingRate) {
        effectiveSamplingRate = samplingRate;
    }

    public static int getEffectiveSamplingRate() {
        return effectiveSamplingRate;
    }

    public TalkingFriendsApplication() {
        instance = this;
    }

    public static void init(TalkingFriendsApplicationSettings vars) {
        mainActivity = vars.getMainActivity();
        settings = vars.getSettings();
        facebookAppId = vars.getFacebookAppId();
        facebookApiSecret = vars.getFacebookApiSecret();
        facebookAppId = vars.getFacebookAppId();
        facebookPageId = vars.getFacebookPageId();
        surface = vars.getSurface();
        backgroundView = vars.getBackgroundView();
        appName = vars.getAppName();
        appNameCompact = vars.getAppNameCompact();
        appNameCompactShort = vars.getAppNameCompactShort();
        flurryApiKey = vars.getFlurryApiKey();
        assetsURLPrefixFallback = vars.getAssetsURLPrefixFallback();
        sampleImage = vars.getSampleImage();
        currencyName = vars.getCurrencyName();
        aviFilename = appNameCompactShort + ".mp4";
        soundProcessingSettings = vars.getSoundProcessingSettings();
        if (arBufferSize == 0) {
            int[] sRates = {16000, 8000};
            int tempSize = -2;
            for (int i = 0; tempSize < 0 && i < sRates.length; i++) {
                sRate = sRates[i];
                tempSize = AudioRecord.getMinBufferSize(sRate, 2, 2);
            }
            int arMinBufferSize = tempSize;
            pcmDivisor = 16000 / sRate;
            if (arMinBufferSize > ((sRate * 10) * 2) / 10) {
                arBufferSize = arMinBufferSize;
            } else {
                arBufferSize = (((((sRate * 10) * 2) / 10) / arMinBufferSize) + 1) * arMinBufferSize;
            }
        }
        effectiveSamplingRate = vars.getEffectiveSamplingRate() == 0 ? sRate : vars.getEffectiveSamplingRate();
        inDebugMode = vars.isInDebugMode();
        violenceAllowed = vars.isViolenceAllowed();
        likeURL = "http://touch.facebook.com/" + appNameCompactShort;
    }

    public static void initLegacy(TalkingFriendsApplicationSettings vars) {
        mainActivityLegacy = vars.getMainActivityLegacy();
    }

    public AviData getAviData() {
        return this.aviData;
    }

    public void setAviData(AviData aviData) {
        if (aviData != null) {
            this.aviData = aviData;
        }
    }

    public static String getPathToApplicationDir() {
        return mainActivity != null ? Environment.getExternalStorageDirectory() + "/Android/data/" + mainActivity.getPackageName() + "/" : Environment.getExternalStorageDirectory() + "/Android/data/" + mainActivityLegacy.getPackageName() + "/";
    }

    public static File getSdCardApplicationDir() {
        return new File(Environment.getExternalStorageDirectory(), "/Android/data/" + mainActivity.getPackageName() + "/");
    }

    public static File getSdCardAssetsDir() {
        return new File(Environment.getExternalStorageDirectory(), "/Android/data/" + mainActivity.getPackageName() + "/files/assets/");
    }

    public static File getSdCardAssetsDir(Context context) {
        return new File(Environment.getExternalStorageDirectory(), "/Android/data/" + context.getPackageName() + "/files/assets/");
    }

    public static AssetManager getAppAssets() {
        return mainActivity.getAssets();
    }

    public static ImageView getBackgroundView() {
        return backgroundView;
    }

    public static BitmapProxy[] getFrames() {
        return Engine.getEngine().getRecorder().getFrames();
    }

    public static List<Sound>[] getSounds() {
        return Engine.getEngine().getRecorder().getSounds();
    }

    public static List<Sound>[] getFadeOuts() {
        return Engine.getEngine().getRecorder().getFadeOuts();
    }

    public static List<Sound>[] getStopSounds() {
        return Engine.getEngine().getRecorder().getStopSounds();
    }

    public static List<BitmapProxy>[] getAuxAnimations() {
        return Engine.getEngine().getRecorder().getAuxAnimations();
    }

    public static Effect[] getEffects() {
        return Engine.getEngine().getRecorder().getEffects();
    }

    public static void startUsageTimer() {
        if (!usageTimerRunning) {
            usageTimerRunning = true;
            usageTimeStart = System.currentTimeMillis() / 1000;
        }
    }

    public static void stopUsageTimer() {
        if (usageTimerRunning) {
            usageTimerRunning = false;
            SharedPreferences settings2 = mainActivity.getSharedPreferences("prefs", 0);
            if (!settings2.getBoolean("utHold", false)) {
                long newTime = (settings2.getLong("ut", 0L) + (System.currentTimeMillis() / 1000)) - usageTimeStart;
                settings2.edit().putLong("ut", newTime).apply();
            }
        }
    }

    public static String getUserAgent() {
        try {
            return Util.getUserAgent(instance, getAppNameCompact(), settings.getMarketSpecificUserAgentString());
        } catch (Exception e) {
            return "";
        }
    }

    public static void cleanUpTempMP4s() {
        File folder = getSdCardVideoFile().getParentFile();
        File[] files = folder.listFiles();
        for (File file : files) {
            if (file.getName().endsWith(".mp4")) {
                file.delete();
            }
        }
    }

    public static File getSdCardVideoFile(int stamp) {
        if (stamp > 1) {
            aviFilename = appNameCompactShort + "(" + stamp + ").mp4";
        } else {
            aviFilename = appNameCompactShort + ".mp4";
        }
        return getSdCardVideoFile(false);
    }

    public static File getSdCardVideoFile() {
        return getSdCardVideoFile(false);
    }

    public static File getSdCardVideoFile(boolean is3gp) {
        return new File(Environment.getExternalStorageDirectory(), "/Android/data/" + mainActivity.getPackageName() + "/files/" + (is3gp ? aviFilename.replace(".mp4", ".3gp") : aviFilename));
    }

    public static File getCacheVideoFile() {
        return getCacheVideoFile(false);
    }

    public static File getSdCardRingtoneFile() {
        return new File(Environment.getExternalStorageDirectory(), "/Android/data/" + mainActivity.getPackageName() + "/files/" + appNameCompactShort + DefaultHlsExtractorFactory.MP3_FILE_EXTENSION);
    }

    public static File getSdCardJpgFile() {
        return new File(Environment.getExternalStorageDirectory(), "/Android/data/" + mainActivity.getPackageName() + "/files/" + appNameCompactShort + DefaultSpeechAnimation.DOT_JPG);
    }

    public static File getCacheVideoFile(boolean is3gp) {
        return new File(mainActivity.getDir("movie", 0), is3gp ? aviFilename.replace(".mp4", ".3gp") : aviFilename);
    }

    public static boolean isAppInstalled(Activity activity, String uri) {
        PackageManager pm = activity.getPackageManager();
        try {
            pm.getPackageInfo(uri, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    public static void videoUploadRegister(Context c, String media, String addOns, String vidUrl, String videoXml) {
        String url = String.format(VIDEO_UPLOAD_REGISTER_URL, media, Constants.JAVASCRIPT_INTERFACE_NAME, c.getPackageName());
        String udid = com.outfit7.util.Util.getUDID(c);
        String languageCode = Locale.getDefault().getLanguage();
        String appVersion = FunNetworks.getVersion();
        String deviceModel = Build.MODEL;
        try {
            String strReplaceApps2Maybe = FunNetworks.replaceApps2Maybe(url + "?videoUrl=" + URLEncoder.encode(vidUrl) + "&uid=" + udid + "&lc=" + languageCode + "&v=" + URLEncoder.encode(appVersion) + "&yv=3&model=" + URLEncoder.encode(deviceModel) + "&addOns=" + addOns + "&sig=" + com.outfit7.util.Util.SHA1(media + Constants.JAVASCRIPT_INTERFACE_NAME + c.getPackageName() + vidUrl + udid + languageCode + appVersion + deviceModel + addOns + VIDEO_UPLOAD_REGISTER_MAGIC), FunNetworks.getBaseUrl(c), c);
            if (videoXml == null) {
                videoXml = "";
            }
            RESTClient.getString(strReplaceApps2Maybe, videoXml, RESTClient.RequestType.POST, FunNetworks.getUserAgent());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean checkForDebugMode() {
        return com.outfit7.util.Util.fileExists(FILE_DEBUG, true);
    }

    public static boolean checkForStackTraceMode() {
        return com.outfit7.util.Util.fileExists(FILE_TRACE, true);
    }

    public static SurfaceView getSurface() {
        return surface;
    }

    public static MainProxy getMainActivity() {
        return mainActivity;
    }

    public static void setMainActivity(MainProxy main) {
        mainActivity = main;
    }

    public static String getSampleImage() {
        return sampleImage;
    }

    public static void setSampleImage(String imagePath) {
        sampleImage = imagePath;
    }

    public static String getAppNameCompact() {
        return appNameCompact;
    }

    public static SoundProcessingSettings getSoundProcessingSettings() {
        return soundProcessingSettings;
    }

    public static void setSoundProcessingSettings(SoundProcessingSettings settings2) {
        soundProcessingSettings = settings2;
    }

    public static boolean isInDebugMode() {
        return inDebugMode;
    }

    public static void setInDebugMode(boolean inDebugMode2) {
        inDebugMode = inDebugMode2;
    }

    public static boolean isViolenceAllowed() {
        return violenceAllowed;
    }

    public static void setViolenceAllowed(boolean violenceAllowed2) {
        violenceAllowed = violenceAllowed2;
    }

    public static String getPathToSplashScreen() {
        return (Locale.getDefault().getCountry().equalsIgnoreCase("CN") && Locale.getDefault().getLanguage().equalsIgnoreCase("zh")) ? pathToSplashScreenCN : pathToSplashScreen;
    }

    public static String getAppName() {
        return appName;
    }

    public static int getNotificationsBarID() {
        return notificationsBarID;
    }

    public static int getsRate() {
        return sRate;
    }

    public static TalkingFriendsApplication getInstance() {
        return instance;
    }

    public static BaseSettings getSettings() {
        return settings;
    }

    public static int getrStringFBBecomeAFan() {
        return rStringFBBecomeAFan;
    }

    public static void setrStringFBBecomeAFan(int rStringFBBecomeAFan2) {
        rStringFBBecomeAFan = rStringFBBecomeAFan2;
    }

    public static void setrStringYTFieldTitleText(int rStringYTFieldTitleText) {
    }

    public static void setrStringEmailSubject(int rStringEmailSubject) {
    }

    public static boolean isSuperStarMode() {
        if (superStarMode != null) {
            return superStarMode.booleanValue();
        }
        SharedPreferences prefs = getMainActivity().getSharedPreferences(getMainActivity().getPreferencesName(), 0);
        superStarMode = Boolean.valueOf(prefs.getBoolean(PREF_SUPERSTAR_MODE, false));
        return superStarMode.booleanValue();
    }

    public static void setSuperStarMode(boolean superStarMode2) {
        superStarMode = Boolean.valueOf(superStarMode2);
        SharedPreferences prefs = getMainActivity().getSharedPreferences(getMainActivity().getPreferencesName(), 0);
        prefs.edit().putBoolean(PREF_SUPERSTAR_MODE, superStarMode2).apply();
    }

    public static boolean isSubscribedToPushNotifications(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        return prefs.contains("notifications") && prefs.getBoolean("notifications", false);
    }

    public static void setrStringWardrobeImageEmailSubject(int rStringWardrobeImageEmailSubject2) {
        rStringWardrobeImageEmailSubject = rStringWardrobeImageEmailSubject2;
    }

    public static int getrStringWardrobeImageEmailSubject() {
        return rStringWardrobeImageEmailSubject;
    }

    public static void setRenRenAPIKeys(String key, String secret) {
    }

    public static void setYouTubeAPIKeys(String id, String secret) {
    }

    public static void prefToData(Context ctx, String pref) {
        if (ctx != null) {
            SharedPreferences settings2 = ctx.getSharedPreferences("prefs", 0);
            if (settings2.contains(pref)) {
                try {
                    Util.storeData(ctx, pref, settings2.getString(pref, ""));
                    settings2.edit().remove(pref).apply();
                } catch (IOException e) {
                    com.outfit7.funnetworks.util.Logger.error(TAG, "" + e, (Throwable) e);
                }
            }
        }
    }

    public static String getCurrencyName() {
        return currencyName;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        mTopExceptionHandler = new TopExceptionHandler(this.onTopExceptionCallback, this);
        NonFatalReporting.setContext(getApplicationContext());
        NonFatalReporting.setTopExceptionHandler(mTopExceptionHandler);
        O7Postitial.init(this);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        if (intent != null) {
            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, safedk_Intent_getFlags_23dfb2233a61b05587d1b30fc400effd(intent) | 268435456);
        }
        O7Postitial.interceptStartActivity(this, intent);
        safedk_MultiDexApplication_startActivity_8cb5ef664f857c5f29d3a958b5fafec0(this, intent);
    }

    public static class FacebookLogout {
        public void logout(Context c) {
        }
    }

    public static FacebookLogout getFacebook() {
        return fbLogout;
    }

    public static TopExceptionHandler getTopExceptionHandler() {
        return mTopExceptionHandler;
    }
}
