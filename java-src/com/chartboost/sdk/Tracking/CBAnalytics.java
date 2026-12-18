package com.chartboost.sdk.Tracking;

import android.text.TextUtils;
import android.util.Base64;
import com.chartboost.sdk.Libraries.CBLogging;
import com.chartboost.sdk.Libraries.e;
import com.chartboost.sdk.h;
import com.chartboost.sdk.i;
import com.chartboost.sdk.impl.ah;
import com.chartboost.sdk.impl.aj;
import com.chartboost.sdk.impl.ap;
import com.outfit7.funnetworks.analytics.bigquery.BigQueryCommonEventParams;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.EnumMap;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class CBAnalytics {
    private CBAnalytics() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class CBIAPType {
        public static final CBIAPType AMAZON = null;
        public static final CBIAPType GOOGLE_PLAY = null;
        private static final /* synthetic */ CBIAPType[] a = null;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Tracking/CBAnalytics$CBIAPType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Tracking/CBAnalytics$CBIAPType;-><clinit>()V");
            safedk_CBAnalytics$CBIAPType_clinit_8c59b17e4ede3ec67e9ddbfb3676f0fb();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Tracking/CBAnalytics$CBIAPType;-><clinit>()V");
        }

        private CBIAPType(String str, int i) {
            super(str, i);
        }

        public static CBIAPType valueOf(String name) {
            return (CBIAPType) Enum.valueOf(CBIAPType.class, name);
        }

        public static CBIAPType[] values() {
            return (CBIAPType[]) a.clone();
        }

        static void safedk_CBAnalytics$CBIAPType_clinit_8c59b17e4ede3ec67e9ddbfb3676f0fb() {
            GOOGLE_PLAY = new CBIAPType("GOOGLE_PLAY", 0);
            AMAZON = new CBIAPType("AMAZON", 1);
            a = new CBIAPType[]{GOOGLE_PLAY, AMAZON};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class CBLevelType {
        public static final CBLevelType CHARACTER_LEVEL = null;
        public static final CBLevelType CURRENT_AREA = null;
        public static final CBLevelType HIGHEST_LEVEL_REACHED = null;
        public static final CBLevelType OTHER_NONSEQUENTIAL = null;
        public static final CBLevelType OTHER_SEQUENTIAL = null;
        private static final /* synthetic */ CBLevelType[] b = null;
        private final int a;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Tracking/CBAnalytics$CBLevelType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Tracking/CBAnalytics$CBLevelType;-><clinit>()V");
            safedk_CBAnalytics$CBLevelType_clinit_3b7dd78ae5ade1f0024f29b104513f6d();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Tracking/CBAnalytics$CBLevelType;-><clinit>()V");
        }

        public static CBLevelType valueOf(String name) {
            return (CBLevelType) Enum.valueOf(CBLevelType.class, name);
        }

        public static CBLevelType[] values() {
            return (CBLevelType[]) b.clone();
        }

        static void safedk_CBAnalytics$CBLevelType_clinit_3b7dd78ae5ade1f0024f29b104513f6d() {
            HIGHEST_LEVEL_REACHED = new CBLevelType("HIGHEST_LEVEL_REACHED", 0, 1);
            CURRENT_AREA = new CBLevelType("CURRENT_AREA", 1, 2);
            CHARACTER_LEVEL = new CBLevelType("CHARACTER_LEVEL", 2, 3);
            OTHER_SEQUENTIAL = new CBLevelType("OTHER_SEQUENTIAL", 3, 4);
            OTHER_NONSEQUENTIAL = new CBLevelType("OTHER_NONSEQUENTIAL", 4, 5);
            b = new CBLevelType[]{HIGHEST_LEVEL_REACHED, CURRENT_AREA, CHARACTER_LEVEL, OTHER_SEQUENTIAL, OTHER_NONSEQUENTIAL};
        }

        private CBLevelType(String str, int i, int value) {
            super(str, i);
            this.a = value;
        }

        public int getLevelType() {
            return this.a;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class CBIAPPurchaseInfo {
        public static final CBIAPPurchaseInfo AMAZON_PURCHASE_TOKEN = null;
        public static final CBIAPPurchaseInfo AMAZON_USER_ID = null;
        public static final CBIAPPurchaseInfo GOOGLE_PURCHASE_DATA = null;
        public static final CBIAPPurchaseInfo GOOGLE_PURCHASE_SIGNATURE = null;
        public static final CBIAPPurchaseInfo PRODUCT_CURRENCY_CODE = null;
        public static final CBIAPPurchaseInfo PRODUCT_DESCRIPTION = null;
        public static final CBIAPPurchaseInfo PRODUCT_ID = null;
        public static final CBIAPPurchaseInfo PRODUCT_PRICE = null;
        public static final CBIAPPurchaseInfo PRODUCT_TITLE = null;
        private static final /* synthetic */ CBIAPPurchaseInfo[] a = null;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Tracking/CBAnalytics$CBIAPPurchaseInfo;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.a, "Lcom/chartboost/sdk/Tracking/CBAnalytics$CBIAPPurchaseInfo;-><clinit>()V");
            safedk_CBAnalytics$CBIAPPurchaseInfo_clinit_f98e645b4e060624530702215e1ff1b6();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Tracking/CBAnalytics$CBIAPPurchaseInfo;-><clinit>()V");
        }

        private CBIAPPurchaseInfo(String str, int i) {
            super(str, i);
        }

        public static CBIAPPurchaseInfo valueOf(String name) {
            return (CBIAPPurchaseInfo) Enum.valueOf(CBIAPPurchaseInfo.class, name);
        }

        public static CBIAPPurchaseInfo[] values() {
            return (CBIAPPurchaseInfo[]) a.clone();
        }

        static void safedk_CBAnalytics$CBIAPPurchaseInfo_clinit_f98e645b4e060624530702215e1ff1b6() {
            PRODUCT_ID = new CBIAPPurchaseInfo("PRODUCT_ID", 0);
            PRODUCT_TITLE = new CBIAPPurchaseInfo("PRODUCT_TITLE", 1);
            PRODUCT_DESCRIPTION = new CBIAPPurchaseInfo("PRODUCT_DESCRIPTION", 2);
            PRODUCT_PRICE = new CBIAPPurchaseInfo("PRODUCT_PRICE", 3);
            PRODUCT_CURRENCY_CODE = new CBIAPPurchaseInfo("PRODUCT_CURRENCY_CODE", 4);
            GOOGLE_PURCHASE_DATA = new CBIAPPurchaseInfo("GOOGLE_PURCHASE_DATA", 5);
            GOOGLE_PURCHASE_SIGNATURE = new CBIAPPurchaseInfo("GOOGLE_PURCHASE_SIGNATURE", 6);
            AMAZON_PURCHASE_TOKEN = new CBIAPPurchaseInfo("AMAZON_PURCHASE_TOKEN", 7);
            AMAZON_USER_ID = new CBIAPPurchaseInfo("AMAZON_USER_ID", 8);
            a = new CBIAPPurchaseInfo[]{PRODUCT_ID, PRODUCT_TITLE, PRODUCT_DESCRIPTION, PRODUCT_PRICE, PRODUCT_CURRENCY_CODE, GOOGLE_PURCHASE_DATA, GOOGLE_PURCHASE_SIGNATURE, AMAZON_PURCHASE_TOKEN, AMAZON_USER_ID};
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b A[Catch: all -> 0x00a1, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x0013, B:9:0x0021, B:11:0x002f, B:13:0x003d, B:18:0x0054, B:15:0x004b), top: B:23:0x0005 }] */
    public synchronized void trackInAppPurchaseEvent(EnumMap<CBIAPPurchaseInfo, String> map, CBIAPType iapType) {
        if (map != null && iapType != null) {
            if (TextUtils.isEmpty(map.get(CBIAPPurchaseInfo.PRODUCT_ID)) || TextUtils.isEmpty(map.get(CBIAPPurchaseInfo.PRODUCT_TITLE)) || TextUtils.isEmpty(map.get(CBIAPPurchaseInfo.PRODUCT_DESCRIPTION)) || TextUtils.isEmpty(map.get(CBIAPPurchaseInfo.PRODUCT_PRICE)) || TextUtils.isEmpty(map.get(CBIAPPurchaseInfo.PRODUCT_CURRENCY_CODE))) {
                CBLogging.b("CBPostInstallTracker", "Null object is passed. Please pass a valid value object");
            } else {
                a(map.get(CBIAPPurchaseInfo.PRODUCT_ID), map.get(CBIAPPurchaseInfo.PRODUCT_TITLE), map.get(CBIAPPurchaseInfo.PRODUCT_DESCRIPTION), map.get(CBIAPPurchaseInfo.PRODUCT_PRICE), map.get(CBIAPPurchaseInfo.PRODUCT_CURRENCY_CODE), map.get(CBIAPPurchaseInfo.GOOGLE_PURCHASE_DATA), map.get(CBIAPPurchaseInfo.GOOGLE_PURCHASE_SIGNATURE), map.get(CBIAPPurchaseInfo.AMAZON_USER_ID), map.get(CBIAPPurchaseInfo.AMAZON_PURCHASE_TOKEN), iapType);
            }
        } else {
            CBLogging.b("CBPostInstallTracker", "Null object is passed. Please pass a valid value object");
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00bf A[Catch: all -> 0x001e, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x0010, B:11:0x0016, B:16:0x0021, B:18:0x0027, B:20:0x002d, B:22:0x0033, B:24:0x0039, B:28:0x0047, B:30:0x005e, B:35:0x006f, B:37:0x0074, B:39:0x007a, B:41:0x0080, B:44:0x008e, B:46:0x00bf, B:55:0x0115, B:43:0x0086, B:47:0x00c8, B:49:0x00ce, B:51:0x00d4, B:54:0x00e3, B:53:0x00da, B:33:0x0067, B:26:0x003f), top: B:60:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0115 A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:9:0x0010, B:11:0x0016, B:16:0x0021, B:18:0x0027, B:20:0x002d, B:22:0x0033, B:24:0x0039, B:28:0x0047, B:30:0x005e, B:35:0x006f, B:37:0x0074, B:39:0x007a, B:41:0x0080, B:44:0x008e, B:46:0x00bf, B:55:0x0115, B:43:0x0086, B:47:0x00c8, B:49:0x00ce, B:51:0x00d4, B:54:0x00e3, B:53:0x00da, B:33:0x0067, B:26:0x003f), top: B:60:0x0003, inners: #0 }] */
    private static synchronized void a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, CBIAPType cBIAPType) {
        if (i.m == null) {
            CBLogging.b("CBPostInstallTracker", "You need call Chartboost.init() before calling any public API's");
        } else {
            h hVarA = h.a();
            if (hVarA == null) {
                CBLogging.b("CBPostInstallTracker", "You need call Chartboost.startWithAppId() before tracking in-app purchases");
            } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
                CBLogging.b("CBPostInstallTracker", "Null object is passed. Please pass a valid value object");
            } else {
                try {
                    Matcher matcher = Pattern.compile("(\\d+\\.\\d+)|(\\d+)").matcher(str4);
                    matcher.find();
                    String strGroup = matcher.group();
                    if (TextUtils.isEmpty(strGroup)) {
                        CBLogging.b("CBPostInstallTracker", "Invalid price object");
                    } else {
                        float f = Float.parseFloat(strGroup);
                        JSONObject jSONObjectA = null;
                        if (cBIAPType == CBIAPType.GOOGLE_PLAY) {
                            if (TextUtils.isEmpty(str6) || TextUtils.isEmpty(str7)) {
                                CBLogging.b("CBPostInstallTracker", "Null object is passed for for purchase data or purchase signature");
                            } else {
                                jSONObjectA = e.a(e.a("purchaseData", str6), e.a("purchaseSignature", str7), e.a("type", Integer.valueOf(CBIAPType.GOOGLE_PLAY.ordinal())));
                                if (jSONObjectA == null) {
                                    CBLogging.b("CBPostInstallTracker", "Error while parsing the receipt to a JSON Object, ");
                                } else {
                                    a(hVarA.h, hVarA.j, hVarA.o, e.a(e.a("localized-title", str2), e.a("localized-description", str3), e.a("price", Float.valueOf(f)), e.a("currency", str5), e.a("productID", str), e.a(BigQueryCommonEventParams.EventId.Receipt, Base64.encodeToString(jSONObjectA.toString().getBytes(), 2))), "iap", cBIAPType);
                                }
                            }
                        } else if (cBIAPType == CBIAPType.AMAZON) {
                            if (TextUtils.isEmpty(str8) || TextUtils.isEmpty(str9)) {
                                CBLogging.b("CBPostInstallTracker", "Null object is passed for for amazon user id or amazon purchase token");
                            } else {
                                jSONObjectA = e.a(e.a("userID", str8), e.a("purchaseToken", str9), e.a("type", Integer.valueOf(CBIAPType.AMAZON.ordinal())));
                                if (jSONObjectA == null) {
                                    CBLogging.b("CBPostInstallTracker", "Error while parsing the receipt to a JSON Object, ");
                                } else {
                                    a(hVarA.h, hVarA.j, hVarA.o, e.a(e.a("localized-title", str2), e.a("localized-description", str3), e.a("price", Float.valueOf(f)), e.a("currency", str5), e.a("productID", str), e.a(BigQueryCommonEventParams.EventId.Receipt, Base64.encodeToString(jSONObjectA.toString().getBytes(), 2))), "iap", cBIAPType);
                                }
                            }
                        } else if (jSONObjectA == null) {
                            CBLogging.b("CBPostInstallTracker", "Error while parsing the receipt to a JSON Object, ");
                        } else {
                            a(hVarA.h, hVarA.j, hVarA.o, e.a(e.a("localized-title", str2), e.a("localized-description", str3), e.a("price", Float.valueOf(f)), e.a("currency", str5), e.a("productID", str), e.a(BigQueryCommonEventParams.EventId.Receipt, Base64.encodeToString(jSONObjectA.toString().getBytes(), 2))), "iap", cBIAPType);
                        }
                    }
                } catch (IllegalStateException e) {
                    CBLogging.b("CBPostInstallTracker", "Invalid price object");
                }
            }
        }
    }

    public static synchronized void trackInAppGooglePlayPurchaseEvent(String title, String description, String price, String currency, String productID, String purchaseData, String purchaseSignature) {
        a(productID, title, description, price, currency, purchaseData, purchaseSignature, null, null, CBIAPType.GOOGLE_PLAY);
    }

    public static synchronized void trackInAppAmazonStorePurchaseEvent(String title, String description, String price, String currency, String productID, String userID, String purchaseToken) {
        a(productID, title, description, price, currency, null, null, userID, purchaseToken, CBIAPType.AMAZON);
    }

    public static synchronized void trackLevelInfo(String eventLabel, CBLevelType type, int mainLevel, String description) {
        trackLevelInfo(eventLabel, type, mainLevel, 0, description);
    }

    public static synchronized void trackLevelInfo(String eventLabel, CBLevelType type, int mainLevel, int subLevel, String description) {
        h hVarA = h.a();
        if (hVarA == null) {
            CBLogging.b("CBPostInstallTracker", "trackLevelInfo: SDK is not initialized");
        } else if (TextUtils.isEmpty(eventLabel)) {
            CBLogging.b("CBPostInstallTracker", "Invalid value: event label cannot be empty or null");
        } else if (type == null) {
            CBLogging.b("CBPostInstallTracker", "Invalid value: level type cannot be empty or null, please choose from one of the CBLevelType enum values");
        } else if (mainLevel < 0 || subLevel < 0) {
            CBLogging.b("CBPostInstallTracker", "Invalid value: Level number should be > 0");
        } else if (description.isEmpty()) {
            CBLogging.b("CBPostInstallTracker", "Invalid value: description cannot be empty or null");
        } else {
            JSONObject jSONObjectA = e.a(e.a("event_label", eventLabel), e.a("event_field", Integer.valueOf(type.getLevelType())), e.a("main_level", Integer.valueOf(mainLevel)), e.a("sub_level", Integer.valueOf(subLevel)), e.a("description", description), e.a("timestamp", Long.valueOf(System.currentTimeMillis())), e.a("data_type", "level_info"));
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObjectA);
            a(hVarA.h, hVarA.j, hVarA.o, jSONArray, "tracking");
        }
    }

    private static synchronized void a(ah ahVar, ap apVar, a aVar, JSONObject jSONObject, String str, CBIAPType cBIAPType) {
        aj ajVar = new aj(String.format(Locale.US, "%s%s", "/post-install-event/", str), apVar, aVar, 2, null);
        ajVar.a(str, jSONObject);
        ajVar.l = true;
        ajVar.b(str);
        ahVar.a(ajVar);
    }

    private static synchronized void a(ah ahVar, ap apVar, a aVar, JSONArray jSONArray, String str) {
        aj ajVar = new aj("/post-install-event/".concat("tracking"), apVar, aVar, 2, null);
        ajVar.a("track_info", jSONArray);
        ajVar.l = true;
        ajVar.b(str);
        ahVar.a(ajVar);
    }
}
