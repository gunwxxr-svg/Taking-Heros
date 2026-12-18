package com.inmobi.ads;

import android.support.annotation.Nullable;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class NativeTracker {
    private static final String e = null;
    String a;
    TrackerEventType b;
    Map<String, String> c;
    Map<String, Object> d;
    private String f;
    private int g;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTracker;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTracker;-><clinit>()V");
            safedk_NativeTracker_clinit_cfe26170448277b701fe9b7beacded31();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTracker;-><clinit>()V");
        }
    }

    static void safedk_NativeTracker_clinit_cfe26170448277b701fe9b7beacded31() {
        e = NativeTracker.class.getSimpleName();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class TrackerEventType {
        private static final /* synthetic */ TrackerEventType[] $VALUES = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_CLICK = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_CLIENT_FILL = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_CREATIVE_VIEW = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_CUSTOM_EVENT_VIDEO = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_DOWNLOADER_ERROR = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_DOWNLOADER_INIT = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_END_CARD_CLOSE = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_ERROR = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_EXIT_FULLSCREEN = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_FALLBACK_URL = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_FULLSCREEN = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_IAS = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_LOAD = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_MOAT = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_MUTE = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_PAGE_VIEW = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_PAUSE = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_PLAY = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_Q1 = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_Q2 = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_Q3 = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_Q4 = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_RENDER = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_RESUME = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_UNKNOWN = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_UNMUTE = null;
        public static final TrackerEventType TRACKER_EVENT_TYPE_VIDEO_RENDER = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTracker$TrackerEventType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTracker$TrackerEventType;-><clinit>()V");
            safedk_NativeTracker$TrackerEventType_clinit_2cb51d6eafd316be44467e13ebd14bce();
            startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTracker$TrackerEventType;-><clinit>()V");
        }

        private TrackerEventType(String str, int i) {
            super(str, i);
        }

        public static TrackerEventType valueOf(String str) {
            return (TrackerEventType) Enum.valueOf(TrackerEventType.class, str);
        }

        public static TrackerEventType[] values() {
            return (TrackerEventType[]) $VALUES.clone();
        }

        static void safedk_NativeTracker$TrackerEventType_clinit_2cb51d6eafd316be44467e13ebd14bce() {
            TRACKER_EVENT_TYPE_UNKNOWN = new TrackerEventType("TRACKER_EVENT_TYPE_UNKNOWN", 0);
            TRACKER_EVENT_TYPE_LOAD = new TrackerEventType("TRACKER_EVENT_TYPE_LOAD", 1);
            TRACKER_EVENT_TYPE_CLIENT_FILL = new TrackerEventType("TRACKER_EVENT_TYPE_CLIENT_FILL", 2);
            TRACKER_EVENT_TYPE_RENDER = new TrackerEventType("TRACKER_EVENT_TYPE_RENDER", 3);
            TRACKER_EVENT_TYPE_PAGE_VIEW = new TrackerEventType("TRACKER_EVENT_TYPE_PAGE_VIEW", 4);
            TRACKER_EVENT_TYPE_CLICK = new TrackerEventType("TRACKER_EVENT_TYPE_CLICK", 5);
            TRACKER_EVENT_TYPE_VIDEO_RENDER = new TrackerEventType("TRACKER_EVENT_TYPE_VIDEO_RENDER", 6);
            TRACKER_EVENT_TYPE_FALLBACK_URL = new TrackerEventType("TRACKER_EVENT_TYPE_FALLBACK_URL", 7);
            TRACKER_EVENT_TYPE_PLAY = new TrackerEventType("TRACKER_EVENT_TYPE_PLAY", 8);
            TRACKER_EVENT_TYPE_Q1 = new TrackerEventType("TRACKER_EVENT_TYPE_Q1", 9);
            TRACKER_EVENT_TYPE_Q2 = new TrackerEventType("TRACKER_EVENT_TYPE_Q2", 10);
            TRACKER_EVENT_TYPE_Q3 = new TrackerEventType("TRACKER_EVENT_TYPE_Q3", 11);
            TRACKER_EVENT_TYPE_Q4 = new TrackerEventType("TRACKER_EVENT_TYPE_Q4", 12);
            TRACKER_EVENT_TYPE_CREATIVE_VIEW = new TrackerEventType("TRACKER_EVENT_TYPE_CREATIVE_VIEW", 13);
            TRACKER_EVENT_TYPE_FULLSCREEN = new TrackerEventType("TRACKER_EVENT_TYPE_FULLSCREEN", 14);
            TRACKER_EVENT_TYPE_EXIT_FULLSCREEN = new TrackerEventType("TRACKER_EVENT_TYPE_EXIT_FULLSCREEN", 15);
            TRACKER_EVENT_TYPE_MUTE = new TrackerEventType("TRACKER_EVENT_TYPE_MUTE", 16);
            TRACKER_EVENT_TYPE_UNMUTE = new TrackerEventType("TRACKER_EVENT_TYPE_UNMUTE", 17);
            TRACKER_EVENT_TYPE_PAUSE = new TrackerEventType("TRACKER_EVENT_TYPE_PAUSE", 18);
            TRACKER_EVENT_TYPE_RESUME = new TrackerEventType("TRACKER_EVENT_TYPE_RESUME", 19);
            TRACKER_EVENT_TYPE_ERROR = new TrackerEventType("TRACKER_EVENT_TYPE_ERROR", 20);
            TRACKER_EVENT_TYPE_END_CARD_CLOSE = new TrackerEventType("TRACKER_EVENT_TYPE_END_CARD_CLOSE", 21);
            TRACKER_EVENT_TYPE_CUSTOM_EVENT_VIDEO = new TrackerEventType("TRACKER_EVENT_TYPE_CUSTOM_EVENT_VIDEO", 22);
            TRACKER_EVENT_TYPE_IAS = new TrackerEventType("TRACKER_EVENT_TYPE_IAS", 23);
            TRACKER_EVENT_TYPE_MOAT = new TrackerEventType("TRACKER_EVENT_TYPE_MOAT", 24);
            TRACKER_EVENT_TYPE_DOWNLOADER_INIT = new TrackerEventType("TRACKER_EVENT_TYPE_DOWNLOADER_INIT", 25);
            TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING = new TrackerEventType("TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING", 26);
            TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED = new TrackerEventType("TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED", 27);
            TRACKER_EVENT_TYPE_DOWNLOADER_ERROR = new TrackerEventType("TRACKER_EVENT_TYPE_DOWNLOADER_ERROR", 28);
            $VALUES = new TrackerEventType[]{TRACKER_EVENT_TYPE_UNKNOWN, TRACKER_EVENT_TYPE_LOAD, TRACKER_EVENT_TYPE_CLIENT_FILL, TRACKER_EVENT_TYPE_RENDER, TRACKER_EVENT_TYPE_PAGE_VIEW, TRACKER_EVENT_TYPE_CLICK, TRACKER_EVENT_TYPE_VIDEO_RENDER, TRACKER_EVENT_TYPE_FALLBACK_URL, TRACKER_EVENT_TYPE_PLAY, TRACKER_EVENT_TYPE_Q1, TRACKER_EVENT_TYPE_Q2, TRACKER_EVENT_TYPE_Q3, TRACKER_EVENT_TYPE_Q4, TRACKER_EVENT_TYPE_CREATIVE_VIEW, TRACKER_EVENT_TYPE_FULLSCREEN, TRACKER_EVENT_TYPE_EXIT_FULLSCREEN, TRACKER_EVENT_TYPE_MUTE, TRACKER_EVENT_TYPE_UNMUTE, TRACKER_EVENT_TYPE_PAUSE, TRACKER_EVENT_TYPE_RESUME, TRACKER_EVENT_TYPE_ERROR, TRACKER_EVENT_TYPE_END_CARD_CLOSE, TRACKER_EVENT_TYPE_CUSTOM_EVENT_VIDEO, TRACKER_EVENT_TYPE_IAS, TRACKER_EVENT_TYPE_MOAT, TRACKER_EVENT_TYPE_DOWNLOADER_INIT, TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADING, TRACKER_EVENT_TYPE_DOWNLOADER_DOWNLOADED, TRACKER_EVENT_TYPE_DOWNLOADER_ERROR};
        }
    }

    public NativeTracker(String str, int i, TrackerEventType trackerEventType, Map<String, String> map) {
        this("url_ping", str, i, trackerEventType, map);
    }

    private NativeTracker(String str, String str2, int i, TrackerEventType trackerEventType, Map<String, String> map) {
        this.f = str;
        this.a = str2.trim();
        this.g = i;
        this.b = trackerEventType;
        this.c = map;
    }

    @Nullable
    static NativeTracker a(JSONObject jSONObject) {
        try {
            String string = jSONObject.getString("type");
            if (string != null && string.length() != 0) {
                String lowerCase = string.toLowerCase(Locale.US);
                switch (lowerCase.hashCode()) {
                    case -1918378017:
                        if (lowerCase.equals("html_script")) {
                        }
                        break;
                    case -970292670:
                        if (lowerCase.equals("url_ping")) {
                        }
                        break;
                    case -284840886:
                        if (lowerCase.equals("unknown")) {
                        }
                        break;
                    case 2015859192:
                        lowerCase.equals("webview_ping");
                        break;
                }
            }
            return new NativeTracker(jSONObject.getString("url"), jSONObject.optInt("eventId", -1), a(jSONObject.getString("eventType")), new HashMap());
        } catch (JSONException e2) {
            new StringBuilder("Error building tracker from JSONObject; ").append(e2.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            return null;
        }
    }

    static TrackerEventType a(String str) {
        if (str == null || str.length() == 0) {
            return TrackerEventType.TRACKER_EVENT_TYPE_UNKNOWN;
        }
        switch (str) {
            case "load":
                return TrackerEventType.TRACKER_EVENT_TYPE_LOAD;
            case "client_fill":
                return TrackerEventType.TRACKER_EVENT_TYPE_CLIENT_FILL;
            case "Impression":
                return TrackerEventType.TRACKER_EVENT_TYPE_RENDER;
            case "VideoImpression":
                return TrackerEventType.TRACKER_EVENT_TYPE_VIDEO_RENDER;
            case "page_view":
                return TrackerEventType.TRACKER_EVENT_TYPE_PAGE_VIEW;
            case "click":
                return TrackerEventType.TRACKER_EVENT_TYPE_CLICK;
            case "start":
                return TrackerEventType.TRACKER_EVENT_TYPE_PLAY;
            case "firstQuartile":
                return TrackerEventType.TRACKER_EVENT_TYPE_Q1;
            case "midpoint":
                return TrackerEventType.TRACKER_EVENT_TYPE_Q2;
            case "thirdQuartile":
                return TrackerEventType.TRACKER_EVENT_TYPE_Q3;
            case "complete":
                return TrackerEventType.TRACKER_EVENT_TYPE_Q4;
            case "creativeView":
                return TrackerEventType.TRACKER_EVENT_TYPE_CREATIVE_VIEW;
            case "fullscreen":
                return TrackerEventType.TRACKER_EVENT_TYPE_FULLSCREEN;
            case "exitFullscreen":
                return TrackerEventType.TRACKER_EVENT_TYPE_EXIT_FULLSCREEN;
            case "mute":
                return TrackerEventType.TRACKER_EVENT_TYPE_MUTE;
            case "unmute":
                return TrackerEventType.TRACKER_EVENT_TYPE_UNMUTE;
            case "pause":
                return TrackerEventType.TRACKER_EVENT_TYPE_PAUSE;
            case "resume":
                return TrackerEventType.TRACKER_EVENT_TYPE_RESUME;
            case "error":
                return TrackerEventType.TRACKER_EVENT_TYPE_ERROR;
            case "IAS_VIEWABILITY":
                return TrackerEventType.TRACKER_EVENT_TYPE_IAS;
            case "zMoatVASTIDs":
                return TrackerEventType.TRACKER_EVENT_TYPE_MOAT;
            case "closeEndCard":
                return TrackerEventType.TRACKER_EVENT_TYPE_END_CARD_CLOSE;
            case "unknown":
            default:
                return TrackerEventType.TRACKER_EVENT_TYPE_UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: com.inmobi.ads.NativeTracker$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/ads/NativeTracker$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/ads/NativeTracker$1;-><clinit>()V");
                safedk_NativeTracker$1_clinit_58efed5a4143da552540dfebbd4acf3c();
                startTimeStats.stopMeasure("Lcom/inmobi/ads/NativeTracker$1;-><clinit>()V");
            }
        }

        static void safedk_NativeTracker$1_clinit_58efed5a4143da552540dfebbd4acf3c() {
            a = new int[TrackerEventType.values().length];
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_LOAD.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_CLIENT_FILL.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_RENDER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_VIDEO_RENDER.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_PAGE_VIEW.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_CLICK.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_PLAY.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_Q1.ordinal()] = 9;
            } catch (NoSuchFieldError e9) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_Q2.ordinal()] = 10;
            } catch (NoSuchFieldError e10) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_Q3.ordinal()] = 11;
            } catch (NoSuchFieldError e11) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_Q4.ordinal()] = 12;
            } catch (NoSuchFieldError e12) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_CREATIVE_VIEW.ordinal()] = 13;
            } catch (NoSuchFieldError e13) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_FULLSCREEN.ordinal()] = 14;
            } catch (NoSuchFieldError e14) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_EXIT_FULLSCREEN.ordinal()] = 15;
            } catch (NoSuchFieldError e15) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_MUTE.ordinal()] = 16;
            } catch (NoSuchFieldError e16) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_UNMUTE.ordinal()] = 17;
            } catch (NoSuchFieldError e17) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_PAUSE.ordinal()] = 18;
            } catch (NoSuchFieldError e18) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_RESUME.ordinal()] = 19;
            } catch (NoSuchFieldError e19) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_ERROR.ordinal()] = 20;
            } catch (NoSuchFieldError e20) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_IAS.ordinal()] = 21;
            } catch (NoSuchFieldError e21) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_MOAT.ordinal()] = 22;
            } catch (NoSuchFieldError e22) {
            }
            try {
                a[TrackerEventType.TRACKER_EVENT_TYPE_END_CARD_CLOSE.ordinal()] = 23;
            } catch (NoSuchFieldError e23) {
            }
        }
    }

    public final String toString() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", this.f);
            jSONObject.put("url", this.a);
            switch (AnonymousClass1.a[this.b.ordinal()]) {
                case 2:
                    str = "load";
                    break;
                case 3:
                    str = "client_fill";
                    break;
                case 4:
                    str = com.my.target.bj.fJ;
                    break;
                case 5:
                    str = "VideoImpression";
                    break;
                case 6:
                    str = "page_view";
                    break;
                case 7:
                    str = "click";
                    break;
                case 8:
                    str = "start";
                    break;
                case 9:
                    str = "firstQuartile";
                    break;
                case 10:
                    str = "midpoint";
                    break;
                case 11:
                    str = "thirdQuartile";
                    break;
                case 12:
                    str = "complete";
                    break;
                case 13:
                    str = "creativeView";
                    break;
                case 14:
                    str = "fullscreen";
                    break;
                case 15:
                    str = com.my.target.bj.gm;
                    break;
                case 16:
                    str = "mute";
                    break;
                case 17:
                    str = "unmute";
                    break;
                case 18:
                    str = "pause";
                    break;
                case 19:
                    str = "resume";
                    break;
                case 20:
                    str = "error";
                    break;
                case 21:
                    str = "IAS_VIEWABILITY";
                    break;
                case 22:
                    str = "zMoatVASTIDs";
                    break;
                case 23:
                    str = "closeEndCard";
                    break;
                default:
                    str = "unknown";
                    break;
            }
            jSONObject.put("eventType", str);
            jSONObject.put("eventId", this.g);
            jSONObject.put("extras", com.inmobi.commons.core.utilities.d.a((Map<String, String>) (this.c == null ? new HashMap() : this.c), ","));
            return jSONObject.toString();
        } catch (JSONException e2) {
            new StringBuilder("Error serializing an ").append(e).append(" instance (").append(e2.getMessage());
            com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e2));
            return "";
        }
    }
}
