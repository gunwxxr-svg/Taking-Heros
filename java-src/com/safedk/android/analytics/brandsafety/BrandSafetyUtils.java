package com.safedk.android.analytics.brandsafety;

import android.app.Activity;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.gms.ads.AdActivity;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.outfit7.funnetworks.grid.GridManager;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StatsCollector;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.SdksMapping;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes.dex */
public class BrandSafetyUtils {
    static final String a = "/api/v1/reports/brandsafety";
    static final String b = "brand.safedk.com";
    static final String c = ".jpg";
    static final String d = ".txt";
    static final String e = "unknown";
    static final String f = "com.appsaholic";
    static final int g = 1000;
    static final int h = 500;
    public static final int i = 3;
    public static final int j = 86400000;
    private static final String k = "BrandSafetyUtils";
    private static final int l = 100;
    private static Set<Integer> m = new HashSet();
    private static final String[] n = {"com.sponsorpay.unity.SPBrandEngageUnityActivity", "com.sponsorpay.publisher.interstitial.SPInterstitialActivity", "com.fyber.ads.videos.RewardedVideoActivity", "com.fyber.ads.interstitials.InterstitialActivity", "com.fyber.ads.ofw.OfferWallActivity", "com.fyber.ane.wrapper.FYBAirRewardedVideoActivity", "com.fyber.unity.ads.RewardedVideoUnityActivity", "com.fyber.unity.ads.InterstitialUnityActivity", "com.fyber.unity.ads.OfferWallUnityActivity", "com.jirbo.adcolony.AdColonyFullscreen", "com.jirbo.adcolony.AdColonyOverlay", "com.adcolony.sdk.AdColonyInterstitialActivity", "com.adcolony.sdk.AdColonyAdViewActivity", "com.unity3d.ads.android.view.UnityAdsFullscreenActivity", "com.unity3d.ads.adunit.AdUnitActivity", "com.unity3d.ads.adunit.AdUnitSoftwareActivity", "com.sponsorpay.mediation.hyprmx.mbe.HyprMXVideoActivity", "com.hyprmx.android.sdk.videoplayer.HyprMXVideoPlayerActivity", "com.hyprmx.android.sdk.activity.HyprMXOfferViewerActivity", "com.fyber.mediation.hyprmx.rv.HyprMXVideoMediationActivity", "com.millennialmedia.internal.MMActivity", "com.millennialmedia.android.MMActivity", "com.millennialmedia.android.VideoPlayer", "com.mopub.mobileads.MoPubActivity", "com.mopub.mobileads.MraidActivity", "com.mopub.mobileads.MraidVideoPlayerActivity", "com.mopub.mobileads.RewardedMraidActivity", AdActivity.CLASS_NAME, "com.chartboost.sdk.CBImpressionActivity", "com.facebook.ads.InterstitialAdActivity", "com.facebook.ads.RewardedVideoAdActivity", "com.facebook.ads.AudienceNetworkActivity", "com.apptracker.android.module.AppModuleActivity", "com.vungle.publisher.FullScreenAdActivity", "com.vungle.publisher.MraidFullScreenAdActivity", "com.vungle.publisher.VideoFullScreenAdActivity", "com.vungle.publisher.FlexViewAdActivity", "com.vungle.warren.ui.VungleActivity", "com.vungle.warren.ui.VungleFlexViewActivity", "com.applovin.adview.AppLovinInterstitialActivity", "com.inmobi.rendering.InMobiAdActivity", "com.inmobi.ads.InMobiInterstitial", "com.heyzap.sdk.ads.HeyzapInterstitialActivity", "com.heyzap.sdk.ads.HeyzapVideoActivity", "com.heyzap.sdk.ads.HeyzapIncentivizedActivity", "com.supersonicads.sdk.controller.ControllerActivity", "com.supersonicads.sdk.controller.InterstitialActivity", "com.ironsource.sdk.controller.ControllerActivity", "com.ironsource.sdk.controller.InterstitialActivity", "com.startapp.android.publish.FullScreenActivity", "com.startapp.android.publish.adsCommon.activities.OverlayActivity", "com.startapp.android.publish.adsCommon.activities.FullScreenActivity", "com.admarvel.android.ads.AdMarvelActivity", "com.admarvel.android.ads.AdMarvelMediationActivity", "com.flurry.android.FlurryFullscreenTakeoverActivity", "com.flurry.android.FlurryTileAdActivity", "com.amazon.device.ads.AdActivity", "com.amazon.device.ads.DTBActivity", "com.appnext.ads.interstitial.InterstitialActivity", "com.appnext.ads.fullscreen.FullscreenActivity", "com.appnexus.opensdk.AdActivity", "com.tapjoy.TJAdUnitActivity", "com.tremorvideo.sdk.android.videoad.Playvideo", "com.purplebrain.adbuddiz.sdk.AdBuddizActivity", "com.appgrade.sdk.view.InterstitialActivity", "com.appgrade.sdk.view.VideoAdActivity", "com.flymob.sdk.common.ads.interstitial.activity.FlyMobActivity", "com.flymob.sdk.common.ads.interstitial.activity.FlyMobVideoActivity", "com.inlocomedia.android.ads.AdActivity", "in.ubee.api.ads.AdActivity", "in.ubee.api.InLocoMediaActivity", "com.inneractive.api.ads.sdk.InneractiveInterstitialAdActivity", "com.inneractive.api.ads.sdk.InneractiveRichMediaVideoPlayerActivity", "com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivity", "com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity", "com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity", "com.kidoz.sdk.api.ui_views.interstitial.KidozAdActivity", "com.kidoz.sdk.api.ui_views.video_unit.VideoUnitActivity", "com.mobfox.sdk.interstitialads.InterstitialActivity", "com.smaato.soma.interstitial.InterstitialActivity", "com.smaato.soma.video.VASTAdActivity", "tv.superawesome.sdk.views.SAVideoAd", "tv.superawesome.sdk.views.SAInterstitialAd", "tv.superawesome.sdk.publisher.SAVideoAd", "tv.superawesome.sdk.publisher.SAInterstitialAd", "com.fusepowered.al.adview.ALInterstitialActivity", "com.fusepowered.ac.ACFActivity", "com.iqzone.activities.InterstitialActivity", "com.mediabrix.android.service.AdViewActivity", "com.revmob.FullscreenActivity", "rm.com.android.sdk.RmInterstitial", "com.mobvista.msdk.reward.player.MVRewardVideoActivity", "com.mobvista.msdk.interstitial.view.MVInterstitialActivity", "com.aerserv.sdk.view.ASWebviewInterstitialActivity", "com.aerserv.sdk.view.ASVpaidInterstitalActivity", "com.aerserv.sdk.view.ASVastInterstitialActivity", "com.aerserv.sdk.view.AerServFullScreenAdActivity", "com.vervewireless.advert.AdActivity", "com.vervewireless.advert.FullscreenAdActivity", "com.youappi.ai.sdk.AdActivity", "com.cmcm.orion.picks.impl.FullScreenVideoActivity", "com.cmcm.orion.picks.impl.IncentiveVideoPlayActivity", "com.rhythmone.ad.sdk.RhythmOneAdActivity", "com.appsaholic.CommercialBreakSDKActivity", "com.my.target.ads.MyTargetActivity", "io.presage.activities.PresageActivity", "com.fractionalmedia.sdk.InterstitialActivity", "com.monet.bidder.AdActivity", "com.loopme.AdActivity", "com.loopme.MraidActivity", "com.loopme.mraid.MraidVideoActivity", "com.tappx.sdk.android.VideoAdActivity", "com.tappx.sdk.android.InterstitialAdActivity", "com.tappx.sdk.android.AdActivity", "com.fresh8.sdk.InterstitialActivity", "admost.sdk.housead.InterstitialAd", "com.avocarrot.androidsdk.VideoActivity", "com.nativex.monetization.activities.InterstitialActivity", "com.nativex.videoplayer.VideoActivity", "com.adtrial.sdk.AdTrialActivity", "io.maxads.ads.interstitial.activity.HtmlInterstitialActivity", "io.maxads.ads.interstitial.activity.MraidInterstitialActivity", "io.maxads.ads.interstitial.vast.activity.VASTActivity", "io.maxads.ads.interstitial.vast3.activity.VASTActivity", "ubermedia.com.ubermedia.UMInterstitialActivity", "com.mintegral.msdk.reward.player.MTGRewardVideoActivity", "com.mintegral.msdk.interstitial.view.MTGInterstitialActivity", "com.tapdaq.sdk.TMInterstitialActivity", "com.tapdaq.sdk.TMVideoInterstitialActivity"};
    private static Set<String> o = new HashSet(Arrays.asList(n));
    private static int p = 0;
    private static int q = 0;

    public enum AdType {
        INTERSTITIAL,
        MEDIUMRECTANGLE,
        BANNER,
        NATIVE
    }

    static class a implements FilenameFilter {
        a() {
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String name) {
            return name.endsWith(".jpg");
        }
    }

    public static void detectAdClick(Intent intent, String sdkPackageName) {
        String stringExtra;
        boolean z;
        InterstitialFinder interstitialFinderP;
        if (intent != null) {
            try {
                Intent intent2 = (Intent) intent.clone();
                if ("android.intent.action.VIEW".equals(intent2.getAction()) || intent2.hasExtra("URL")) {
                    if (!a(intent)) {
                        String dataString = intent2.getDataString();
                        if (dataString != null) {
                            stringExtra = dataString;
                            z = false;
                        } else {
                            stringExtra = intent2.getStringExtra("URL");
                            z = true;
                        }
                        Logger.d(k, "Redirecting through ad");
                        Logger.d(k, "Click URL = " + stringExtra);
                        Activity foregroundActivity = com.safedk.android.internal.b.getInstance().getForegroundActivity();
                        if (foregroundActivity != null) {
                            InterstitialFinder interstitialFinderP2 = SafeDK.getInstance().p();
                            if (interstitialFinderP2 != null && interstitialFinderP2.f()) {
                                long jA = DetectTouchUtils.a();
                                int iS = SafeDK.getInstance().s();
                                if (jA == 0 || SystemClock.elapsedRealtime() - jA > iS) {
                                    Logger.d(k, "redirect no associated with foreground interstitial");
                                    if (!z) {
                                        a(sdkPackageName, stringExtra, foregroundActivity.getClass().getName());
                                        return;
                                    }
                                    return;
                                }
                                if (!interstitialFinderP2.a(stringExtra, sdkPackageName, true)) {
                                    interstitialFinderP2.b(stringExtra);
                                    return;
                                }
                                return;
                            }
                            d dVarO = SafeDK.getInstance().o();
                            if (dVarO != null && !dVarO.a(stringExtra, sdkPackageName, true) && !z) {
                                a(sdkPackageName, stringExtra, foregroundActivity.getClass().getName());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                Logger.d(k, "detected internal browser launch");
                Activity foregroundActivity2 = com.safedk.android.internal.b.getInstance().getForegroundActivity();
                if (foregroundActivity2 != null) {
                    if (o.contains(foregroundActivity2.getClass().getName())) {
                        if (!a(intent) && (interstitialFinderP = SafeDK.getInstance().p()) != null && !interstitialFinderP.a(foregroundActivity2, sdkPackageName)) {
                            Logger.d(k, "Ad Clicked!! (url not yet captured)");
                            interstitialFinderP.b("safedk://click");
                            return;
                        }
                        return;
                    }
                    d dVarO2 = SafeDK.getInstance().o();
                    if (dVarO2 != null) {
                        dVarO2.a(sdkPackageName);
                    }
                }
            } catch (Throwable th) {
                Logger.d(k, "error in detectAdClick", th);
                new com.safedk.android.analytics.a.c().b(th);
            }
        }
    }

    private static void a(String str, String str2, String str3) {
        Uri uri = Uri.parse(str2);
        if (uri.getScheme() != null && uri.getHost() != null) {
            StatsCollector.b().b(new BrandSafetyEvent(str, null, null, false, str2, false, str3, UUID.randomUUID().toString(), ""));
        }
    }

    private static boolean a(Intent intent) {
        int iIdentityHashCode = System.identityHashCode(intent);
        if (m.contains(Integer.valueOf(iIdentityHashCode))) {
            return true;
        }
        if (m.size() >= 100) {
            m.clear();
        }
        m.add(Integer.valueOf(iIdentityHashCode));
        return false;
    }

    public static void a(String str) {
        InterstitialFinder interstitialFinderP;
        try {
            if (str.startsWith("http://") || str.startsWith("https://")) {
                d dVarO = SafeDK.getInstance().o();
                boolean zB = false;
                if (dVarO != null) {
                    Logger.d(k, "adding click from attachLoadedUrlToDetectedClick");
                    zB = dVarO.b(str);
                }
                if (!zB && (interstitialFinderP = SafeDK.getInstance().p()) != null) {
                    interstitialFinderP.d(str);
                }
            }
        } catch (Throwable th) {
            Logger.d(k, "failed to attach url to detected click (internal browser)");
            new com.safedk.android.analytics.a.c().b(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00cb  */
    static Bitmap a(View view, int i2) {
        float f2;
        if (view == null || view.getWidth() <= 0 || view.getHeight() <= 0) {
            Logger.d(k, "Cannot save view to bitmap!");
            return null;
        }
        float width = view.getWidth();
        float height = view.getHeight();
        if (i2 <= 0) {
            f2 = 1.0f;
        } else if (width > height) {
            Logger.d(k, "Taking screenshot of landscape view " + view);
            if (width > i2) {
                f2 = width / i2;
                height = (height * i2) / width;
                width = i2;
            } else {
                f2 = 1.0f;
            }
        } else {
            Logger.d(k, "Taking screenshot of portrait view " + view);
            if (height > i2) {
                f2 = height / i2;
                width = (width * i2) / height;
                height = i2;
            } else {
                f2 = 1.0f;
            }
        }
        Logger.d(k, "scale size = " + f2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) width, (int) height, Bitmap.Config.ARGB_8888);
        if (bitmapCreateBitmap != null) {
            Logger.d(k, "bitmap size = " + (bitmapCreateBitmap.getByteCount() / 1024) + "KB");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.scale(1.0f / f2, 1.0f / f2);
            view.draw(canvas);
        }
        return bitmapCreateBitmap;
    }

    static String a(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(CommonMD5.TAG);
            messageDigest.update(byteArray, 0, byteArray.length);
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (NoSuchAlgorithmException e2) {
            Logger.e(k, "Failed to get hash value for bitmap", e2);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    static String a(Bitmap bitmap, AdType adType, String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        String strA = a(adType, str, str2);
        Logger.d(k, "Saving image to file: " + strA);
        AssetFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = 0;
        try {
            try {
                Logger.d(k, "Saving screenshot to file " + strA);
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, bitmap.getWidth(), bitmap.getHeight(), false);
                fileOutputStream = new FileOutputStream(strA);
                if (fileOutputStream != null) {
                    try {
                        bitmapCreateScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
                    } catch (Throwable th) {
                        th = th;
                        Logger.e(k, "Failed to save screenshot to file", th);
                        strA = "";
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException e2) {
                            }
                        }
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e3) {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                autoCloseOutputStream = k;
                if (autoCloseOutputStream != 0) {
                    try {
                        autoCloseOutputStream.close();
                    } catch (IOException e4) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
        return strA;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static void a(String str, AdType adType, String str2, String str3) throws Throwable {
        FileOutputStream fileOutputStream;
        if (str == null) {
            return;
        }
        String strReplace = a(adType, str2, str3).replace(".jpg", d);
        Logger.d(k, "Saving ad text to file: " + strReplace);
        try {
            fileOutputStream = new FileOutputStream(strReplace);
            try {
                try {
                    fileOutputStream.write(str.getBytes());
                    fileOutputStream.close();
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    Logger.e(k, "Failed to save ad text to file", th);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e4) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
        }
    }

    public static String a(String str, boolean z) {
        try {
            String[] strArrSplit = str.split("@");
            return strArrSplit.length > 1 ? strArrSplit[z ? (char) 1 : (char) 0] : "";
        } catch (Throwable th) {
            Logger.e(k, "Failed to get activity address for " + str, th);
            return "";
        }
    }

    static int b(String str) {
        try {
            return Math.round(new File(str).length() / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID);
        } catch (Throwable th) {
            Logger.e(k, "Failed to create new file for screenshot", th);
            return 0;
        }
    }

    static synchronized void c(String str) {
        Logger.d(k, "Deleting file " + str);
        if (!new File(str).delete()) {
            Logger.d(k, "Failed to delete file " + str);
        }
        File file = new File(str.replace(".jpg", d));
        if (file.exists()) {
            Logger.d(k, "Deleting file " + file.getAbsolutePath());
            if (!file.delete()) {
                Logger.d(k, "Failed to delete file " + file.getAbsolutePath());
            }
        }
    }

    public static String a(Class cls) {
        return d(cls.getName());
    }

    public static String d(String str) {
        if (str != null) {
            return k(str) ? com.safedk.android.utils.b.j : SdksMapping.getSdkPackageByClass(str);
        }
        return null;
    }

    public static String b(Class cls) {
        String name = cls.getName();
        String strD = d(name);
        if (strD == null) {
            strD = name;
        }
        Logger.d(k, "SDK package for class " + name + " is " + strD);
        return strD == null ? "unknown" : strD;
    }

    public static boolean e(String str) {
        return k(str) || SdksMapping.getSdkPackageByClass(str) != null;
    }

    private static boolean k(String str) {
        return str.startsWith("maps.bi.f") || str.startsWith("avu") || str.startsWith("com.google.android.gms.internal");
    }

    public static void addNativeView(View view, String sdk) {
        if (view != null && SafeDK.getInstance() != null) {
            d dVarO = SafeDK.getInstance().o();
            String strA = a(view);
            if (dVarO != null) {
                dVarO.a(strA, sdk);
            } else {
                SafeDK.getInstance().a(strA, sdk);
            }
        }
    }

    static int a(Bitmap bitmap, int i2) {
        int i3 = 0;
        Random random = new Random();
        HashMap map = new HashMap();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        for (int i4 = 0; i4 < i2; i4++) {
            int pixel = 16777215 & bitmap.getPixel(random.nextInt(width), random.nextInt(height));
            Integer num = (Integer) map.get(Integer.valueOf(pixel));
            if (num == null) {
                map.put(Integer.valueOf(pixel), 1);
            } else {
                map.put(Integer.valueOf(pixel), Integer.valueOf(num.intValue() + 1));
            }
        }
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue <= i3) {
                iIntValue = i3;
            }
            i3 = iIntValue;
        }
        Logger.d(k, "maxPixelValue = " + i3);
        return i3;
    }

    static boolean a(int i2) {
        return ((double) i2) < 400.0d;
    }

    static boolean a(int i2, int i3) {
        return ((double) i2) < 0.9d * ((double) i3);
    }

    private static String a(AdType adType, String str, String str2) {
        return SafeDK.getInstance().g().getDir("SafeDK_" + adType, 0) + File.separator + str + "_" + str2 + ".jpg";
    }

    public static boolean c(Class cls) {
        return f(cls.getName());
    }

    public static boolean f(String str) {
        return o.contains(str);
    }

    public static String g(String str) {
        for (String str2 : o) {
            if (str.startsWith(str2)) {
                return str2;
            }
        }
        return "";
    }

    public static void h(String str) {
        o.add(str);
    }

    public static void i(String str) {
        o.remove(str);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x018c  */
    public static List<b> a(AdType adType) {
        BufferedReader bufferedReader;
        String string;
        int i2 = 0;
        ArrayList arrayList = new ArrayList();
        try {
            Logger.d(k, "Restoring " + adType + " images for upload");
            File[] fileArrListFiles = SafeDK.getInstance().g().getDir("SafeDK_" + adType, 0).listFiles(new a());
            if (fileArrListFiles != null) {
                Logger.d(k, "Found " + fileArrListFiles.length + " candidate images for upload");
                while (true) {
                    int i3 = i2;
                    if (i3 >= fileArrListFiles.length) {
                        break;
                    }
                    String name = fileArrListFiles[i3].getName();
                    Logger.d(k, "Checking file " + name);
                    String absolutePath = fileArrListFiles[i3].getAbsolutePath();
                    File file = new File(absolutePath.replace(".jpg", d));
                    if (System.currentTimeMillis() - fileArrListFiles[i3].lastModified() > GridManager.GRID_CHECK_INTERVAL_MILLIS) {
                        Logger.d(k, "Deleting file " + fileArrListFiles[i3].getAbsolutePath());
                        fileArrListFiles[i3].delete();
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                    String[] strArrSplit = name.replace(".jpg", "").split("_");
                    if (strArrSplit.length == 2) {
                        String str = strArrSplit[0];
                        String str2 = strArrSplit[1];
                        Logger.d(k, "Restore image for upload: " + absolutePath);
                        try {
                            if (file.exists()) {
                                Logger.d(k, "Restore ad text " + file.getName());
                                bufferedReader = new BufferedReader(new FileReader(file));
                                try {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    while (true) {
                                        String line = bufferedReader.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        stringBuffer.append(line);
                                    }
                                    string = stringBuffer.toString();
                                } catch (Throwable th) {
                                    if (bufferedReader != null) {
                                        try {
                                            bufferedReader.close();
                                            string = null;
                                        } catch (Throwable th2) {
                                            string = null;
                                        }
                                    } else {
                                        string = null;
                                    }
                                }
                            } else {
                                string = null;
                            }
                        } catch (Throwable th3) {
                            bufferedReader = null;
                        }
                        arrayList.add(new b(str, str2, absolutePath, string));
                    } else {
                        fileArrListFiles[i3].delete();
                        if (file.exists()) {
                            file.delete();
                        }
                    }
                    i2 = i3 + 1;
                }
            }
        } catch (Throwable th4) {
            Logger.d(k, "Error while restoring ads for upload", th4);
            new com.safedk.android.analytics.a.c().b(th4);
        }
        return arrayList;
    }

    private static void c() {
        DisplayMetrics displayMetrics = SafeDK.getInstance().g().getResources().getDisplayMetrics();
        q = displayMetrics.heightPixels;
        p = displayMetrics.widthPixels;
    }

    static int a() {
        if (p == 0) {
            c();
        }
        return p;
    }

    static int b() {
        if (q == 0) {
            c();
        }
        return q;
    }

    public static String j(String str) {
        String[] strArrSplit = str.split("\\{");
        if (strArrSplit.length > 1) {
            return strArrSplit[1].split(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR)[0];
        }
        Logger.d(k, "couldn't find webview address from class: " + str);
        return "";
    }

    public static String a(View view) {
        return j(view.toString());
    }

    public static class b {
        String a;
        String b;
        String c;
        String d;

        public b(String str, String str2, String str3, String str4) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
        }

        public String a() {
            return this.a;
        }

        public String b() {
            return this.b;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d;
        }
    }
}
