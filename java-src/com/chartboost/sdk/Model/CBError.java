package com.chartboost.sdk.Model;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public final class CBError {
    private final a a;
    private final String b;
    private boolean c = true;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class CBImpressionError {
        public static final CBImpressionError ACTIVITY_MISSING_IN_MANIFEST = null;
        public static final CBImpressionError ASSETS_DOWNLOAD_FAILURE = null;
        public static final CBImpressionError ASSET_MISSING = null;
        public static final CBImpressionError ASSET_PREFETCH_IN_PROGRESS = null;
        public static final CBImpressionError EMPTY_LOCAL_VIDEO_LIST = null;
        public static final CBImpressionError END_POINT_DISABLED = null;
        public static final CBImpressionError ERROR_CREATING_VIEW = null;
        public static final CBImpressionError ERROR_DISPLAYING_VIEW = null;
        public static final CBImpressionError ERROR_LOADING_WEB_VIEW = null;
        public static final CBImpressionError ERROR_PLAYING_VIDEO = null;
        public static final CBImpressionError FIRST_SESSION_INTERSTITIALS_DISABLED = null;
        public static final CBImpressionError HARDWARE_ACCELERATION_DISABLED = null;
        public static final CBImpressionError IMPRESSION_ALREADY_VISIBLE = null;
        public static final CBImpressionError INCOMPATIBLE_API_VERSION = null;
        public static final CBImpressionError INTERNAL = null;
        public static final CBImpressionError INTERNET_UNAVAILABLE = null;
        public static final CBImpressionError INTERNET_UNAVAILABLE_AT_SHOW = null;
        public static final CBImpressionError INVALID_LOCATION = null;
        public static final CBImpressionError INVALID_RESPONSE = null;
        public static final CBImpressionError NETWORK_FAILURE = null;
        public static final CBImpressionError NO_AD_FOUND = null;
        public static final CBImpressionError NO_HOST_ACTIVITY = null;
        public static final CBImpressionError PENDING_IMPRESSION_ERROR = null;
        public static final CBImpressionError SESSION_NOT_STARTED = null;
        public static final CBImpressionError TOO_MANY_CONNECTIONS = null;
        public static final CBImpressionError USER_CANCELLATION = null;
        public static final CBImpressionError VIDEO_ID_MISSING = null;
        public static final CBImpressionError VIDEO_UNAVAILABLE = null;
        public static final CBImpressionError VIDEO_UNAVAILABLE_FOR_CURRENT_ORIENTATION = null;
        public static final CBImpressionError WEB_VIEW_CLIENT_RECEIVED_ERROR = null;
        public static final CBImpressionError WEB_VIEW_PAGE_LOAD_TIMEOUT = null;
        public static final CBImpressionError WRONG_ORIENTATION = null;
        private static final /* synthetic */ CBImpressionError[] a = null;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Model/CBError$CBImpressionError;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Model/CBError$CBImpressionError;-><clinit>()V");
            safedk_CBError$CBImpressionError_clinit_4227dfd45e5db8495bc4f2d236745136();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Model/CBError$CBImpressionError;-><clinit>()V");
        }

        private CBImpressionError(String str, int i) {
            super(str, i);
        }

        public static CBImpressionError valueOf(String name) {
            return (CBImpressionError) Enum.valueOf(CBImpressionError.class, name);
        }

        public static CBImpressionError[] values() {
            return (CBImpressionError[]) a.clone();
        }

        static void safedk_CBError$CBImpressionError_clinit_4227dfd45e5db8495bc4f2d236745136() {
            INTERNAL = new CBImpressionError("INTERNAL", 0);
            INTERNET_UNAVAILABLE = new CBImpressionError("INTERNET_UNAVAILABLE", 1);
            TOO_MANY_CONNECTIONS = new CBImpressionError("TOO_MANY_CONNECTIONS", 2);
            WRONG_ORIENTATION = new CBImpressionError("WRONG_ORIENTATION", 3);
            FIRST_SESSION_INTERSTITIALS_DISABLED = new CBImpressionError("FIRST_SESSION_INTERSTITIALS_DISABLED", 4);
            NETWORK_FAILURE = new CBImpressionError("NETWORK_FAILURE", 5);
            NO_AD_FOUND = new CBImpressionError("NO_AD_FOUND", 6);
            SESSION_NOT_STARTED = new CBImpressionError("SESSION_NOT_STARTED", 7);
            IMPRESSION_ALREADY_VISIBLE = new CBImpressionError("IMPRESSION_ALREADY_VISIBLE", 8);
            NO_HOST_ACTIVITY = new CBImpressionError("NO_HOST_ACTIVITY", 9);
            USER_CANCELLATION = new CBImpressionError("USER_CANCELLATION", 10);
            INVALID_LOCATION = new CBImpressionError("INVALID_LOCATION", 11);
            VIDEO_UNAVAILABLE = new CBImpressionError("VIDEO_UNAVAILABLE", 12);
            VIDEO_ID_MISSING = new CBImpressionError("VIDEO_ID_MISSING", 13);
            ERROR_PLAYING_VIDEO = new CBImpressionError("ERROR_PLAYING_VIDEO", 14);
            INVALID_RESPONSE = new CBImpressionError("INVALID_RESPONSE", 15);
            ASSETS_DOWNLOAD_FAILURE = new CBImpressionError("ASSETS_DOWNLOAD_FAILURE", 16);
            ERROR_CREATING_VIEW = new CBImpressionError("ERROR_CREATING_VIEW", 17);
            ERROR_DISPLAYING_VIEW = new CBImpressionError("ERROR_DISPLAYING_VIEW", 18);
            INCOMPATIBLE_API_VERSION = new CBImpressionError("INCOMPATIBLE_API_VERSION", 19);
            ERROR_LOADING_WEB_VIEW = new CBImpressionError("ERROR_LOADING_WEB_VIEW", 20);
            ASSET_PREFETCH_IN_PROGRESS = new CBImpressionError("ASSET_PREFETCH_IN_PROGRESS", 21);
            ACTIVITY_MISSING_IN_MANIFEST = new CBImpressionError("ACTIVITY_MISSING_IN_MANIFEST", 22);
            EMPTY_LOCAL_VIDEO_LIST = new CBImpressionError("EMPTY_LOCAL_VIDEO_LIST", 23);
            END_POINT_DISABLED = new CBImpressionError("END_POINT_DISABLED", 24);
            HARDWARE_ACCELERATION_DISABLED = new CBImpressionError("HARDWARE_ACCELERATION_DISABLED", 25);
            PENDING_IMPRESSION_ERROR = new CBImpressionError("PENDING_IMPRESSION_ERROR", 26);
            VIDEO_UNAVAILABLE_FOR_CURRENT_ORIENTATION = new CBImpressionError("VIDEO_UNAVAILABLE_FOR_CURRENT_ORIENTATION", 27);
            ASSET_MISSING = new CBImpressionError("ASSET_MISSING", 28);
            WEB_VIEW_PAGE_LOAD_TIMEOUT = new CBImpressionError("WEB_VIEW_PAGE_LOAD_TIMEOUT", 29);
            WEB_VIEW_CLIENT_RECEIVED_ERROR = new CBImpressionError("WEB_VIEW_CLIENT_RECEIVED_ERROR", 30);
            INTERNET_UNAVAILABLE_AT_SHOW = new CBImpressionError("INTERNET_UNAVAILABLE_AT_SHOW", 31);
            a = new CBImpressionError[]{INTERNAL, INTERNET_UNAVAILABLE, TOO_MANY_CONNECTIONS, WRONG_ORIENTATION, FIRST_SESSION_INTERSTITIALS_DISABLED, NETWORK_FAILURE, NO_AD_FOUND, SESSION_NOT_STARTED, IMPRESSION_ALREADY_VISIBLE, NO_HOST_ACTIVITY, USER_CANCELLATION, INVALID_LOCATION, VIDEO_UNAVAILABLE, VIDEO_ID_MISSING, ERROR_PLAYING_VIDEO, INVALID_RESPONSE, ASSETS_DOWNLOAD_FAILURE, ERROR_CREATING_VIEW, ERROR_DISPLAYING_VIEW, INCOMPATIBLE_API_VERSION, ERROR_LOADING_WEB_VIEW, ASSET_PREFETCH_IN_PROGRESS, ACTIVITY_MISSING_IN_MANIFEST, EMPTY_LOCAL_VIDEO_LIST, END_POINT_DISABLED, HARDWARE_ACCELERATION_DISABLED, PENDING_IMPRESSION_ERROR, VIDEO_UNAVAILABLE_FOR_CURRENT_ORIENTATION, ASSET_MISSING, WEB_VIEW_PAGE_LOAD_TIMEOUT, WEB_VIEW_CLIENT_RECEIVED_ERROR, INTERNET_UNAVAILABLE_AT_SHOW};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class CBClickError {
        public static final CBClickError AGE_GATE_FAILURE = null;
        public static final CBClickError INTERNAL = null;
        public static final CBClickError NO_HOST_ACTIVITY = null;
        public static final CBClickError URI_INVALID = null;
        public static final CBClickError URI_UNRECOGNIZED = null;
        private static final /* synthetic */ CBClickError[] a = null;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Model/CBError$CBClickError;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Model/CBError$CBClickError;-><clinit>()V");
            safedk_CBError$CBClickError_clinit_2960f8eae9e217154616ebcea9621965();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Model/CBError$CBClickError;-><clinit>()V");
        }

        private CBClickError(String str, int i) {
            super(str, i);
        }

        public static CBClickError valueOf(String name) {
            return (CBClickError) Enum.valueOf(CBClickError.class, name);
        }

        public static CBClickError[] values() {
            return (CBClickError[]) a.clone();
        }

        static void safedk_CBError$CBClickError_clinit_2960f8eae9e217154616ebcea9621965() {
            URI_INVALID = new CBClickError("URI_INVALID", 0);
            URI_UNRECOGNIZED = new CBClickError("URI_UNRECOGNIZED", 1);
            AGE_GATE_FAILURE = new CBClickError("AGE_GATE_FAILURE", 2);
            NO_HOST_ACTIVITY = new CBClickError("NO_HOST_ACTIVITY", 3);
            INTERNAL = new CBClickError("INTERNAL", 4);
            a = new CBClickError[]{URI_INVALID, URI_UNRECOGNIZED, AGE_GATE_FAILURE, NO_HOST_ACTIVITY, INTERNAL};
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class a {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        public static final a d = null;
        public static final a e = null;
        public static final a f = null;
        public static final a g = null;
        private static final /* synthetic */ a[] h = null;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Model/CBError$a;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Model/CBError$a;-><clinit>()V");
            safedk_CBError$a_clinit_0f008abb2c46ea729a737cde8b38ffbf();
            startTimeStats.stopMeasure("Lcom/chartboost/sdk/Model/CBError$a;-><clinit>()V");
        }

        private a(String str, int i) {
            super(str, i);
        }

        public static a valueOf(String name) {
            return (a) Enum.valueOf(a.class, name);
        }

        public static a[] values() {
            return (a[]) h.clone();
        }

        static void safedk_CBError$a_clinit_0f008abb2c46ea729a737cde8b38ffbf() {
            a = new a("MISCELLANEOUS", 0);
            b = new a("INTERNET_UNAVAILABLE", 1);
            c = new a("INVALID_RESPONSE", 2);
            d = new a("UNEXPECTED_RESPONSE", 3);
            e = new a("NETWORK_FAILURE", 4);
            f = new a("PUBLIC_KEY_MISSING", 5);
            g = new a("HTTP_NOT_FOUND", 6);
            h = new a[]{a, b, c, d, e, f, g};
        }
    }

    public CBError(a error, String errorDesc) {
        this.a = error;
        this.b = errorDesc;
    }

    public a a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    /* JADX INFO: renamed from: com.chartboost.sdk.Model.CBError$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("Chartboost|SafeDK: Execution> Lcom/chartboost/sdk/Model/CBError$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.a)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.a, "Lcom/chartboost/sdk/Model/CBError$1;-><clinit>()V");
                safedk_CBError$1_clinit_97973c4dae165639318c718b495a52da();
                startTimeStats.stopMeasure("Lcom/chartboost/sdk/Model/CBError$1;-><clinit>()V");
            }
        }

        static void safedk_CBError$1_clinit_97973c4dae165639318c718b495a52da() {
            a = new int[a.values().length];
            try {
                a[a.a.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[a.d.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[a.f.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[a.b.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[a.g.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[a.e.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[a.c.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
        }
    }

    public CBImpressionError c() {
        switch (AnonymousClass1.a[this.a.ordinal()]) {
            case 1:
            case 2:
            case 3:
                return CBImpressionError.INTERNAL;
            case 4:
                return CBImpressionError.INTERNET_UNAVAILABLE;
            case 5:
                return CBImpressionError.NO_AD_FOUND;
            default:
                return CBImpressionError.NETWORK_FAILURE;
        }
    }
}
