package com.inmobi.sdk;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.SystemClock;
import com.google.android.bee7.repackaged.exoplayer.hls.HlsMediaPlaylist;
import com.inmobi.ads.as;
import com.inmobi.ads.cache.AssetStore;
import com.inmobi.ads.y;
import com.inmobi.commons.core.d.c;
import com.inmobi.commons.core.utilities.b.e;
import com.inmobi.commons.core.utilities.b.g;
import com.inmobi.signals.p;
import com.mintegral.msdk.base.entity.CampaignUnit;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiFilesBridge;
import com.safedk.android.internal.partials.inMobiThreadBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.safedk.android.utils.d;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class InMobiSdk {
    private static final ExecutorService COMPONENT_SERVICE = null;
    public static final String IM_GDPR_CONSENT_AVAILABLE = "gdpr_consent_available";
    private static final String TAG = null;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/sdk/InMobiSdk;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.l, "Lcom/inmobi/sdk/InMobiSdk;-><clinit>()V");
            safedk_InMobiSdk_clinit_f81c3b5bebf05f3f1df4310ecd1c8b5b();
            startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk;-><clinit>()V");
        }
    }

    public static Intent safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setClassName(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setClassName(p1, p2);
    }

    static void safedk_InMobiSdk_clinit_f81c3b5bebf05f3f1df4310ecd1c8b5b() {
        TAG = InMobiSdk.class.getSimpleName();
        COMPONENT_SERVICE = Executors.newSingleThreadExecutor();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class LogLevel {
        private static final /* synthetic */ LogLevel[] $VALUES = null;
        public static final LogLevel DEBUG = null;
        public static final LogLevel ERROR = null;
        public static final LogLevel NONE = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/sdk/InMobiSdk$LogLevel;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.l, "Lcom/inmobi/sdk/InMobiSdk$LogLevel;-><clinit>()V");
            safedk_InMobiSdk$LogLevel_clinit_b8e5acca09141fb90b85cb68a9615c76();
            startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk$LogLevel;-><clinit>()V");
        }

        private LogLevel(String str, int i) {
            super(str, i);
        }

        public static LogLevel valueOf(String str) {
            return (LogLevel) Enum.valueOf(LogLevel.class, str);
        }

        public static LogLevel[] values() {
            return (LogLevel[]) $VALUES.clone();
        }

        static void safedk_InMobiSdk$LogLevel_clinit_b8e5acca09141fb90b85cb68a9615c76() {
            NONE = new LogLevel(HlsMediaPlaylist.ENCRYPTION_METHOD_NONE, 0);
            ERROR = new LogLevel("ERROR", 1);
            DEBUG = new LogLevel("DEBUG", 2);
            $VALUES = new LogLevel[]{NONE, ERROR, DEBUG};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class Education {
        private static final /* synthetic */ Education[] $VALUES = null;
        public static final Education COLLEGE_OR_GRADUATE = null;
        public static final Education HIGH_SCHOOL_OR_LESS = null;
        public static final Education POST_GRADUATE_OR_ABOVE = null;
        private String a;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/sdk/InMobiSdk$Education;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.l, "Lcom/inmobi/sdk/InMobiSdk$Education;-><clinit>()V");
            safedk_InMobiSdk$Education_clinit_92aa68693681150b5bd1b06a56b253ff();
            startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk$Education;-><clinit>()V");
        }

        public static Education valueOf(String str) {
            return (Education) Enum.valueOf(Education.class, str);
        }

        public static Education[] values() {
            return (Education[]) $VALUES.clone();
        }

        static void safedk_InMobiSdk$Education_clinit_92aa68693681150b5bd1b06a56b253ff() {
            HIGH_SCHOOL_OR_LESS = new Education("HIGH_SCHOOL_OR_LESS", 0, "highschoolorless");
            COLLEGE_OR_GRADUATE = new Education("COLLEGE_OR_GRADUATE", 1, "collegeorgraduate");
            POST_GRADUATE_OR_ABOVE = new Education("POST_GRADUATE_OR_ABOVE", 2, "postgraduateorabove");
            $VALUES = new Education[]{HIGH_SCHOOL_OR_LESS, COLLEGE_OR_GRADUATE, POST_GRADUATE_OR_ABOVE};
        }

        private Education(String str, int i, String str2) {
            super(str, i);
            this.a = str2;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes.dex */
    public static final class Gender {
        private static final /* synthetic */ Gender[] $VALUES = null;
        public static final Gender FEMALE = null;
        public static final Gender MALE = null;
        private String a;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/sdk/InMobiSdk$Gender;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.l, "Lcom/inmobi/sdk/InMobiSdk$Gender;-><clinit>()V");
            safedk_InMobiSdk$Gender_clinit_6a3da9599339384dc5bce9c5b0384453();
            startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk$Gender;-><clinit>()V");
        }

        public static Gender valueOf(String str) {
            return (Gender) Enum.valueOf(Gender.class, str);
        }

        public static Gender[] values() {
            return (Gender[]) $VALUES.clone();
        }

        static void safedk_InMobiSdk$Gender_clinit_6a3da9599339384dc5bce9c5b0384453() {
            FEMALE = new Gender("FEMALE", 0, "f");
            MALE = new Gender("MALE", 1, "m");
            $VALUES = new Gender[]{FEMALE, MALE};
        }

        private Gender(String str, int i, String str2) {
            super(str, i);
            this.a = str2;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class AgeGroup {
        private static final /* synthetic */ AgeGroup[] $VALUES = null;
        public static final AgeGroup ABOVE_65 = null;
        public static final AgeGroup BELOW_18 = null;
        public static final AgeGroup BETWEEN_18_AND_24 = null;
        public static final AgeGroup BETWEEN_25_AND_29 = null;
        public static final AgeGroup BETWEEN_30_AND_34 = null;
        public static final AgeGroup BETWEEN_35_AND_44 = null;
        public static final AgeGroup BETWEEN_45_AND_54 = null;
        public static final AgeGroup BETWEEN_55_AND_65 = null;
        private String a;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/sdk/InMobiSdk$AgeGroup;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.l, "Lcom/inmobi/sdk/InMobiSdk$AgeGroup;-><clinit>()V");
            safedk_InMobiSdk$AgeGroup_clinit_8b738ca25c966438ea98a5505143d305();
            startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk$AgeGroup;-><clinit>()V");
        }

        public static AgeGroup valueOf(String str) {
            return (AgeGroup) Enum.valueOf(AgeGroup.class, str);
        }

        public static AgeGroup[] values() {
            return (AgeGroup[]) $VALUES.clone();
        }

        static void safedk_InMobiSdk$AgeGroup_clinit_8b738ca25c966438ea98a5505143d305() {
            BELOW_18 = new AgeGroup("BELOW_18", 0, "below18");
            BETWEEN_18_AND_24 = new AgeGroup("BETWEEN_18_AND_24", 1, "between18and24");
            BETWEEN_25_AND_29 = new AgeGroup("BETWEEN_25_AND_29", 2, "between25and29");
            BETWEEN_30_AND_34 = new AgeGroup("BETWEEN_30_AND_34", 3, "between30and34");
            BETWEEN_35_AND_44 = new AgeGroup("BETWEEN_35_AND_44", 4, "between35and44");
            BETWEEN_45_AND_54 = new AgeGroup("BETWEEN_45_AND_54", 5, "between45and54");
            BETWEEN_55_AND_65 = new AgeGroup("BETWEEN_55_AND_65", 6, "between55and65");
            ABOVE_65 = new AgeGroup("ABOVE_65", 7, "above65");
            $VALUES = new AgeGroup[]{BELOW_18, BETWEEN_18_AND_24, BETWEEN_25_AND_29, BETWEEN_30_AND_34, BETWEEN_35_AND_44, BETWEEN_45_AND_54, BETWEEN_55_AND_65, ABOVE_65};
        }

        private AgeGroup(String str, int i, String str2) {
            super(str, i);
            this.a = str2;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return this.a;
        }
    }

    public static void init(Context context, String str) {
        init(context, str, null);
    }

    public static void init(Context context, String str, JSONObject jSONObject) {
        Exception e;
        String str2;
        com.inmobi.commons.core.utilities.a aVarA;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            e.a(jSONObject);
            if (Build.VERSION.SDK_INT < 14) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "The minimum supported Android API level is 14, SDK could not be initialized.");
                return;
            }
            if (context == null) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Context supplied as null, SDK could not be initialized.");
                return;
            }
            if (str == null || str.trim().length() == 0) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Account id cannot be null or empty. Please provide a valid account id.");
                return;
            }
            Intent intent = new Intent();
            safedk_Intent_setClassName_6a64978201389e5c74191fab227b146b(intent, context.getPackageName(), "com.inmobi.rendering.InMobiAdActivity");
            if (context.getPackageManager().resolveActivity(intent, 65536) == null) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "The activity com.inmobi.rendering.InMobiAdActivity not present in AndroidManifest. SDK could not be initialized.");
                return;
            }
            if (!com.inmobi.commons.core.utilities.e.a(context, CampaignUnit.JSON_KEY_ADS, "android.permission.INTERNET") || !com.inmobi.commons.core.utilities.e.a(context, CampaignUnit.JSON_KEY_ADS, "android.permission.ACCESS_NETWORK_STATE")) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please grant the mandatory permissions : INTERNET and ACCESS_NETWORK_STATE, SDK could not be initialized.");
                return;
            }
            if (!com.inmobi.commons.core.utilities.e.a(context, CampaignUnit.JSON_KEY_ADS, "android.permission.ACCESS_COARSE_LOCATION") && !com.inmobi.commons.core.utilities.e.a(context, CampaignUnit.JSON_KEY_ADS, "android.permission.ACCESS_FINE_LOCATION")) {
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "Please grant the location permissions (ACCESS_COARSE_LOCATION or ACCESS_FINE_LOCATION, or both) for better ad targeting.");
            }
            String strTrim = str.trim();
            try {
                try {
                    if (strTrim.length() != 32 && strTrim.length() != 36) {
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, TAG, "Invalid account id passed to init. Please provide a valid account id.");
                    }
                    if (com.inmobi.commons.a.a.a()) {
                        try {
                            com.inmobi.commons.core.e.b.a();
                            com.inmobi.commons.core.e.b.a("root", "InitRequested", null);
                            return;
                        } catch (Exception e2) {
                            new StringBuilder("Error in submitting telemetry event : (").append(e2.getMessage()).append(")");
                            return;
                        }
                    }
                    if (hasSdkVersionChanged(context)) {
                        com.inmobi.commons.a.b.a(context, a.a(context));
                        c.a(context, "sdk_version_store").a(d.g, "7.1.0");
                        resetMediaCache(context.getApplicationContext());
                    }
                    com.inmobi.commons.a.a.a(context, strTrim);
                    com.inmobi.commons.core.configs.b.a().b();
                    com.inmobi.commons.core.e.b.a().b();
                    if (c.a(context, "sdk_version_store").b("db_deletion_failed", false)) {
                        List<String> listB = a.b(context);
                        Iterator<String> it = listB.iterator();
                        while (it.hasNext()) {
                            sendDbDeletionTelemetryEvent(it.next());
                        }
                        if (listB.isEmpty()) {
                            com.inmobi.commons.a.b.a(context, false);
                        }
                    }
                    g.b();
                    initComponents();
                    com.inmobi.commons.core.configs.b.a();
                    com.inmobi.commons.core.configs.b.d();
                    inMobiThreadBridge.executorExecute(COMPONENT_SERVICE, new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            File[] fileArrFileListFiles;
                            boolean z;
                            try {
                                AssetStore.a().b();
                                AssetStore assetStoreA = AssetStore.a();
                                synchronized (AssetStore.e) {
                                    com.inmobi.ads.cache.d dVar = assetStoreA.a;
                                    List<com.inmobi.ads.cache.a> listB2 = com.inmobi.ads.cache.d.b();
                                    if (!listB2.isEmpty()) {
                                        for (com.inmobi.ads.cache.a aVar : listB2) {
                                            if (System.currentTimeMillis() > aVar.h) {
                                                AssetStore.a(aVar);
                                            }
                                        }
                                        while (true) {
                                            Iterator<com.inmobi.ads.cache.a> it2 = com.inmobi.ads.cache.d.b().iterator();
                                            long jFileLength = 0;
                                            while (it2.hasNext()) {
                                                jFileLength = inMobiFilesBridge.fileLength(new File(it2.next().e)) + jFileLength;
                                            }
                                            new StringBuilder("MAX CACHESIZE ").append(assetStoreA.b.d);
                                            if (jFileLength <= assetStoreA.b.d) {
                                                break;
                                            }
                                            List<ContentValues> listA = com.inmobi.commons.core.d.b.a().a("asset", com.inmobi.ads.cache.d.a, null, null, null, null, "ts ASC ", null);
                                            com.inmobi.ads.cache.a aVarA2 = listA.size() == 0 ? null : com.inmobi.ads.cache.d.a(listA.get(0));
                                            if (aVarA2 == null) {
                                                break;
                                            } else {
                                                AssetStore.a(aVarA2);
                                            }
                                        }
                                        File fileA = com.inmobi.commons.a.a.a(com.inmobi.commons.a.a.b());
                                        if (inMobiFilesBridge.fileExists(fileA) && (fileArrFileListFiles = inMobiFilesBridge.fileListFiles(fileA)) != null) {
                                            for (File file : fileArrFileListFiles) {
                                                Iterator<com.inmobi.ads.cache.a> it3 = listB2.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        if (file.getAbsolutePath().equals(it3.next().e)) {
                                                            z = true;
                                                            break;
                                                        }
                                                    } else {
                                                        z = false;
                                                        break;
                                                    }
                                                }
                                                if (!z) {
                                                    new StringBuilder("found Orphan file ").append(file.getAbsolutePath());
                                                    inMobiFilesBridge.fileDelete(file);
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e3) {
                                String unused = InMobiSdk.TAG;
                                new StringBuilder("Error in starting Asset Cache : (").append(e3.getMessage()).append(")");
                            }
                        }
                    });
                    if ((context instanceof Activity) && (aVarA = com.inmobi.commons.core.utilities.a.a()) != null) {
                        aVarA.a(new com.inmobi.commons.core.utilities.a.b() { // from class: com.inmobi.sdk.InMobiSdk.2
                            @Override // com.inmobi.commons.core.utilities.a.b
                            public final void a(boolean z) {
                                com.inmobi.commons.a.a.b(z);
                                try {
                                    if (z) {
                                        InMobiSdk.initComponents();
                                    } else {
                                        InMobiSdk.deInitComponents();
                                    }
                                } catch (Exception e3) {
                                    String unused = InMobiSdk.TAG;
                                    new StringBuilder("Encountered unexpected error in the onFocusChanged handler: ").append(e3.getMessage());
                                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, InMobiSdk.TAG, "SDK encountered an unexpected error; some components may not work as advertised");
                                }
                            }
                        });
                    }
                    try {
                        com.inmobi.commons.core.e.b.a();
                        com.inmobi.commons.core.e.b.a("root", "InitRequested", null);
                        str2 = strTrim;
                    } catch (Exception e3) {
                        new StringBuilder("Error in submitting telemetry event : (").append(e3.getMessage()).append(")");
                        str2 = strTrim;
                    }
                    com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, TAG, "InMobi SDK initialized with account id: " + str2);
                    HashMap map = new HashMap();
                    map.put("initTime", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    com.inmobi.commons.core.e.b.a();
                    com.inmobi.commons.core.e.b.a("root", "SdkInitialized", map);
                    printGrantedPermissions();
                } catch (Exception e4) {
                    e = e4;
                    str2 = strTrim;
                }
                HashMap map2 = new HashMap();
                map2.put("initTime", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                com.inmobi.commons.core.e.b.a();
                com.inmobi.commons.core.e.b.a("root", "SdkInitialized", map2);
            } catch (Exception e5) {
                new StringBuilder("Error in submitting telemetry event : (").append(e5.getMessage()).append(")");
            }
            e = e4;
            str2 = strTrim;
            com.inmobi.commons.a.a.c();
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "SDK could not be initialized; an unexpected error was encountered");
            new StringBuilder("Encountered unexpected error while initializing the SDK: ").append(e.getMessage());
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, TAG, "InMobi SDK initialized with account id: " + str2);
            printGrantedPermissions();
        } catch (Exception e6) {
            e = e6;
            str2 = str;
        }
    }

    public static void updateGDPRConsent(JSONObject jSONObject) {
        e.a(jSONObject);
    }

    public static void setApplicationMuted(boolean z) {
        com.inmobi.commons.a.a.a(z);
    }

    private static void sendDbDeletionTelemetryEvent(String str) {
        if (com.inmobi.commons.a.a.a()) {
            try {
                HashMap map = new HashMap();
                map.put("filename", str);
                map.put("description", "DB Deleted : " + str);
                com.inmobi.commons.core.e.b.a();
                com.inmobi.commons.core.e.b.a(CampaignUnit.JSON_KEY_ADS, "PersistentDataCleanFail", map);
            } catch (Exception e) {
                new StringBuilder("Error in submitting telemetry event : (").append(e.getMessage()).append(")");
            }
        }
    }

    private static boolean hasSdkVersionChanged(Context context) {
        return com.inmobi.commons.a.b.a(context) == null || !com.inmobi.commons.a.b.a(context).equals("7.1.0");
    }

    private static void printGrantedPermissions() {
        inMobiThreadBridge.executorExecute(COMPONENT_SERVICE, new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.3
            @Override // java.lang.Runnable
            public final void run() {
                String[] strArr = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_WIFI_STATE", "android.permission.CHANGE_WIFI_STATE", "android.permission.VIBRATE", "android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR", "com.google.android.gms.permission.ACTIVITY_RECOGNITION"};
                StringBuilder sb = new StringBuilder("Permissions granted to SDK are :\nandroid.permission.INTERNET\nandroid.permission.ACCESS_NETWORK_STATE");
                for (int i = 0; i < 8; i++) {
                    String str = strArr[i];
                    if (com.inmobi.commons.core.utilities.e.a(com.inmobi.commons.a.a.b(), CampaignUnit.JSON_KEY_ADS, str)) {
                        sb.append("\n").append(str);
                    }
                }
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, InMobiSdk.TAG, sb.toString());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initComponents() {
        try {
            inMobiThreadBridge.executorExecute(COMPONENT_SERVICE, new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.4
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.inmobi.commons.core.utilities.uid.c cVarA = com.inmobi.commons.core.utilities.uid.c.a();
                        try {
                            com.inmobi.commons.core.utilities.uid.c.c();
                            cVarA.b();
                        } catch (Exception e) {
                            new StringBuilder("SDK encountered an unexpected error while initializing the UID helper component; ").append(e.getMessage());
                        }
                        com.inmobi.commons.core.utilities.uid.c.a().b();
                        com.inmobi.commons.core.configs.b.a().b();
                        com.inmobi.rendering.a.c.a().b();
                        final com.inmobi.commons.core.a.a aVarA = com.inmobi.commons.core.a.a.a();
                        com.inmobi.commons.core.a.a.b.set(false);
                        com.inmobi.commons.core.configs.b.a().a(aVarA.c, aVarA);
                        aVarA.d = aVarA.c.a;
                        inMobiThreadBridge.executorExecute(aVarA.a, new Runnable() { // from class: com.inmobi.commons.core.a.a.2
                            public AnonymousClass2() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                a.b(a.this);
                            }
                        });
                        com.inmobi.commons.core.e.b.a().b();
                        final com.inmobi.a.a aVarA2 = com.inmobi.a.a.a();
                        com.inmobi.a.a.b.set(false);
                        e.c();
                        com.inmobi.commons.core.configs.b.a().a(aVarA2.c, aVarA2);
                        aVarA2.d = aVarA2.c.f;
                        inMobiThreadBridge.executorExecute(aVarA2.a, new Runnable() { // from class: com.inmobi.a.a.2
                            public AnonymousClass2() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                a.a(a.this);
                            }
                        });
                        p.a().b();
                        y.d().a();
                        as.d().a();
                        AssetStore.a().b();
                    } catch (Exception e2) {
                        String unused = InMobiSdk.TAG;
                        new StringBuilder("Encountered unexpected error in starting SDK components: ").append(e2.getMessage());
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, InMobiSdk.TAG, "SDK encountered unexpected error while starting internal components");
                    }
                }
            });
        } catch (Exception e) {
            new StringBuilder("Encountered unexpected error in starting SDK components: ").append(e.getMessage());
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG, TAG, "SDK encountered unexpected error while starting internal components");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void deInitComponents() {
        try {
            inMobiThreadBridge.executorExecute(COMPONENT_SERVICE, new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.5
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        com.inmobi.commons.core.configs.b.a().c();
                        final com.inmobi.commons.core.e.b bVarA = com.inmobi.commons.core.e.b.a();
                        com.inmobi.commons.core.e.b.b.set(true);
                        inMobiThreadBridge.executorExecute(bVarA.a, new Runnable() { // from class: com.inmobi.commons.core.e.b.2
                            public AnonymousClass2() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (b.this.j != null) {
                                    b.this.j.a();
                                    b.c(b.this);
                                }
                            }
                        });
                        final com.inmobi.a.a aVarA = com.inmobi.a.a.a();
                        com.inmobi.a.a.b.set(true);
                        inMobiThreadBridge.executorExecute(aVarA.a, new Runnable() { // from class: com.inmobi.a.a.3
                            public AnonymousClass3() {
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (a.this.i != null) {
                                    a.this.i.a();
                                    a.c(a.this);
                                }
                            }
                        });
                        p.a().c();
                        y.d().b();
                        as.d().b();
                        AssetStore assetStoreA = AssetStore.a();
                        assetStoreA.d.set(true);
                        assetStoreA.c();
                    } catch (Exception e) {
                        String unused = InMobiSdk.TAG;
                        new StringBuilder("Encountered unexpected error in stopping SDK components; ").append(e.getMessage());
                        com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, InMobiSdk.TAG, "SDK encountered unexpected error while stopping internal components");
                    }
                }
            });
        } catch (Exception e) {
            new StringBuilder("Encountered unexpected error in stopping SDK components; ").append(e.getMessage());
            com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR, TAG, "SDK encountered unexpected error while stopping internal components");
        }
    }

    private static void resetMediaCache(final Context context) {
        final File fileA = com.inmobi.commons.a.a.a(context);
        inMobiThreadBridge.executorExecute(COMPONENT_SERVICE, new Runnable() { // from class: com.inmobi.sdk.InMobiSdk.6
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.commons.a.a.a(fileA);
                com.inmobi.commons.a.a.b(context);
            }
        });
        if (!inMobiFilesBridge.fileMkdir(fileA)) {
            fileA.isDirectory();
        }
    }

    /* JADX INFO: renamed from: com.inmobi.sdk.InMobiSdk$7, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass7 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/sdk/InMobiSdk$7;-><clinit>()V");
            if (DexBridge.isSDKEnabled(b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.l, "Lcom/inmobi/sdk/InMobiSdk$7;-><clinit>()V");
                safedk_InMobiSdk$7_clinit_6c3f4fe7e8d7a9a197365fec2c52e81a();
                startTimeStats.stopMeasure("Lcom/inmobi/sdk/InMobiSdk$7;-><clinit>()V");
            }
        }

        static void safedk_InMobiSdk$7_clinit_6c3f4fe7e8d7a9a197365fec2c52e81a() {
            a = new int[LogLevel.values().length];
            try {
                a[LogLevel.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[LogLevel.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[LogLevel.DEBUG.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public static void setLogLevel(LogLevel logLevel) {
        switch (AnonymousClass7.a[logLevel.ordinal()]) {
            case 1:
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.NONE);
                break;
            case 2:
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.ERROR);
                break;
            case 3:
                com.inmobi.commons.core.utilities.Logger.a(com.inmobi.commons.core.utilities.Logger.InternalLogLevel.DEBUG);
                break;
        }
    }

    public static void setAge(int i) {
        g.a(i);
    }

    public static void setAgeGroup(AgeGroup ageGroup) {
        g.a(ageGroup.toString().toLowerCase(Locale.ENGLISH));
    }

    public static void setAreaCode(String str) {
        g.b(str);
    }

    public static void setPostalCode(String str) {
        g.c(str);
    }

    public static void setLocationWithCityStateCountry(String str, String str2, String str3) {
        g.d(str);
        g.e(str2);
        g.f(str3);
    }

    public static void setYearOfBirth(int i) {
        g.b(i);
    }

    public static void setGender(Gender gender) {
        g.g(gender.toString().toLowerCase(Locale.ENGLISH));
    }

    public static void setEducation(Education education) {
        g.h(education.toString().toLowerCase(Locale.ENGLISH));
    }

    public static void setLanguage(String str) {
        g.i(str);
    }

    public static void setInterests(String str) {
        g.j(str);
    }

    public static void setLocation(Location location) {
        g.a(location);
    }

    public static String getVersion() {
        return "7.1.0";
    }
}
