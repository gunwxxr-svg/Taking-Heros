package com.facebook.ads.internal.w.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.os.Build;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.FacebookAudienceNetworkThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.concurrent.Executors;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public class d {
    public static volatile a a;
    private static int b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] d = null;

        static {
            Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/d$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/d$a;-><clinit>()V");
            safedk_d$a_clinit_75f320426243ea6d6feda0e5e65e8fa6();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/d$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        static void safedk_d$a_clinit_75f320426243ea6d6feda0e5e65e8fa6() {
            a = new a("NOT_INITIALIZED", 0);
            b = new a("INITIALIZING", 1);
            c = new a("INITIALIZED", 2);
            d = new a[]{a, b, c};
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) d.clone();
        }
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/d;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/d;-><clinit>()V");
            safedk_d_clinit_36ba1ab7d617dd38a4b2bb79564d6993();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/d;-><clinit>()V");
        }
    }

    public static int a(final Context context) {
        if (a == a.a) {
            if (!(a == a.c) && a == a.a) {
                a = a.b;
                FacebookAudienceNetworkThreadBridge.executorExecute(Executors.newSingleThreadExecutor(), new Runnable() { // from class: com.facebook.ads.internal.w.b.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (d.a == a.c) {
                            return;
                        }
                        SharedPreferences sharedPreferences = context.getSharedPreferences(com.facebook.ads.internal.w.f.a.a("FBAdPrefs", context), 0);
                        int i = sharedPreferences.getInt("AppMinSdkVersion", -1);
                        if (i != -1) {
                            int unused = d.b = i;
                            d.a = a.c;
                        } else {
                            int iD = Build.VERSION.SDK_INT >= 24 ? d.d(context) : d.b(context);
                            int unused2 = d.b = iD;
                            sharedPreferences.edit().putInt("AppMinSdkVersion", iD).commit();
                            d.a = a.c;
                        }
                    }
                });
            }
        }
        return b;
    }

    public static int b(Context context) {
        try {
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser("AndroidManifest.xml");
            while (xmlResourceParserOpenXmlResourceParser.next() != 1) {
                if (xmlResourceParserOpenXmlResourceParser.getEventType() == 2 && xmlResourceParserOpenXmlResourceParser.getName().equals("uses-sdk")) {
                    for (int i = 0; i < xmlResourceParserOpenXmlResourceParser.getAttributeCount(); i++) {
                        if (xmlResourceParserOpenXmlResourceParser.getAttributeName(i).equals("minSdkVersion")) {
                            return Integer.parseInt(xmlResourceParserOpenXmlResourceParser.getAttributeValue(i));
                        }
                    }
                }
            }
            return 0;
        } catch (IOException e) {
            return 0;
        } catch (XmlPullParserException e2) {
            return 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int d(Context context) {
        try {
            return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).minSdkVersion;
        } catch (PackageManager.NameNotFoundException e) {
            return 0;
        }
    }

    static void safedk_d_clinit_36ba1ab7d617dd38a4b2bb79564d6993() {
        b = -1;
        a = a.a;
    }
}
