package com.hyprmx.android.sdk.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.support.v4.app.ActivityCompat;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.URLUtil;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.hyprmx.android.sdk.ApiHelper;
import com.hyprmx.android.sdk.MraidPreloadManager;
import com.hyprmx.android.sdk.api.data.CalendarEvent;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.utility.DetachableClickListener;
import com.hyprmx.android.sdk.utility.HttpRequest;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.MraidDeviceSupportHandler;
import com.hyprmx.android.sdk.utility.MraidJSInterface;
import com.hyprmx.android.sdk.utility.OfferJSInterface;
import com.hyprmx.android.sdk.utility.OnMraidEventListener;
import com.hyprmx.android.sdk.utility.Utils;
import com.hyprmx.android.sdk.videoplayer.HyprMXVideoPlayerActivity;
import com.mopub.mraid.MraidNativeCommandHandler;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXCameraBridge;
import com.safedk.android.internal.partials.HyprMXFilesBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.Callback;
import okhttp3.hyprmx.HttpUrl;
import okhttp3.hyprmx.Request;
import okhttp3.hyprmx.Response;
import okhttp3.hyprmx.ResponseBody;

/* JADX INFO: loaded from: classes4.dex */
public class HyprMXMraidViewController extends HyprMXOfferWebViewController implements MraidPreloadManager.MraidPreloadManagerListener, HyprMXBaseWebViewController.b {
    private static final String[] A = null;
    public static MraidDisplayType mraidDisplayType;
    private final MraidJSInterface B;
    private final boolean C;
    private String D;
    View y;
    AlertDialog z;

    /* JADX INFO: loaded from: classes2.dex */
    interface a {
        void a();

        void b();
    }

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXMraidViewController;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXMraidViewController;-><clinit>()V");
            safedk_HyprMXMraidViewController_clinit_918ac1d74d495ff2ebb31bfff7869e2b();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXMraidViewController;-><clinit>()V");
        }
    }

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class MraidDisplayType {
        public static final MraidDisplayType NON_PRELOADED_DISPLAYED = null;
        public static final MraidDisplayType NOT_DISPLAYED = null;
        public static final MraidDisplayType PRELOADED_DISPLAYED = null;
        private static final /* synthetic */ MraidDisplayType[] a = null;

        static {
            Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXMraidViewController$MraidDisplayType;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXMraidViewController$MraidDisplayType;-><clinit>()V");
            safedk_HyprMXMraidViewController$MraidDisplayType_clinit_0e7404c45592a9ad699a483fc4f33e28();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXMraidViewController$MraidDisplayType;-><clinit>()V");
        }

        private MraidDisplayType(String str, int i) {
            super(str, i);
        }

        public static MraidDisplayType valueOf(String name) {
            return (MraidDisplayType) Enum.valueOf(MraidDisplayType.class, name);
        }

        public static MraidDisplayType[] values() {
            return (MraidDisplayType[]) a.clone();
        }

        static void safedk_HyprMXMraidViewController$MraidDisplayType_clinit_0e7404c45592a9ad699a483fc4f33e28() {
            PRELOADED_DISPLAYED = new MraidDisplayType("PRELOADED_DISPLAYED", 0);
            NON_PRELOADED_DISPLAYED = new MraidDisplayType("NON_PRELOADED_DISPLAYED", 1);
            NOT_DISPLAYED = new MraidDisplayType("NOT_DISPLAYED", 2);
            a = new MraidDisplayType[]{PRELOADED_DISPLAYED, NON_PRELOADED_DISPLAYED, NOT_DISPLAYED};
        }
    }

    static void safedk_HyprMXMraidViewController_clinit_918ac1d74d495ff2ebb31bfff7869e2b() {
        A = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSX", "yyyy-MM-dd'T'HH:mm:ss.SSSZ", "yyyy-MM-dd'T'HH:mm:ssX", "yyyy-MM-dd'T'HH:mm:ssZ", "yyyy-MM-dd'T'HH:mmX", "yyyy-MM-dd'T'HH:mmZ", "yyyy-MM-dd'T'HH:mm:ss.SSS", "yyyy-MM-dd'T'HH:mm:ss", "yyyy-MM-dd'T'HH:mm", "yyyyMMdd'T'HH:mm:ss.SSSX", "yyyyMMdd'T'HH:mm:ss.SSSZ", "yyyyMMdd'T'HH:mm:ssX", "yyyyMMdd'T'HH:mm:ssZ", "yyyyMMdd'T'HH:mmX", "yyyyMMdd'T'HH:mmZ", "yyyyMMdd'T'HH:mm:ss.SSS", "yyyyMMdd'T'HH:mm:ss", "yyyyMMdd'T'HH:mm", "yyyy-MM-dd'T'HHmmss.SSSX", "yyyy-MM-dd'T'HHmmss.SSSZ", "yyyy-MM-dd'T'HHmmssX", "yyyy-MM-dd'T'HHmmssZ", "yyyy-MM-dd'T'HHmmX", "yyyy-MM-dd'T'HHmmZ", "yyyy-MM-dd'T'HHmmss.SSS", "yyyy-MM-dd'T'HHmmss", "yyyy-MM-dd'T'HHmm", "yyyyMMdd'T'HHmmss.SSSX", "yyyyMMdd'T'HHmmss.SSSZ", "yyyyMMdd'T'HHmmssX", "yyyyMMdd'T'HHmmssZ", "yyyyMMdd'T'HHmmX", "yyyyMMdd'T'HHmmZ", "yyyyMMdd'T'HHmmss.SSS", "yyyyMMdd'T'HHmmss", "yyyyMMdd'T'HHmm"};
        mraidDisplayType = MraidDisplayType.NOT_DISPLAYED;
    }

    HyprMXMraidViewController(Activity activity, Bundle savedInstanceState, Offer offer, HyprMXBaseViewController.a hyprMXBaseViewControllerListener, ApiHelper apiHelper, HyprMXWebView webView, OfferViewerHandler handler, OfferJSInterface offerJSInterface, MraidJSInterface mraidJSInterface, HyprMXWebViewClient webViewClient, MraidDisplayType mraidDisplayType2) {
        super(activity, savedInstanceState, offer, hyprMXBaseViewControllerListener, apiHelper, webView, handler, offerJSInterface, webViewClient);
        handler.finishPageReadyTimeout();
        this.B = mraidJSInterface;
        mraidDisplayType = mraidDisplayType2;
        this.x = this;
        if (mraidDisplayType2.equals(MraidDisplayType.PRELOADED_DISPLAYED)) {
            DependencyHolder.getInstance().getMraidPreloadManager().setMraidPreloadManagerListener(this);
        }
        this.C = DependencyHolder.getInstance().getMraidPreloadManager().pageReadyCalled;
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXOfferWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void a() {
        DependencyHolder.getInstance().getMraidPreloadManager().clearPreloadedMraidOffer(true);
        super.a();
        if (this.l != null) {
            c();
            return;
        }
        this.y = new View(this.a);
        this.y.setId(Utils.generateViewIdCompat());
        this.y.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View v) {
                if (HyprMXMraidViewController.this.f) {
                    HyprMXMraidViewController.this.c();
                } else {
                    HyprMXMraidViewController.this.k();
                }
            }
        });
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(HyprMXViewUtilities.convertDpToPixel(1, this.a), HyprMXViewUtilities.convertDpToPixel(1, this.a));
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, HyprMXViewUtilities.convertDpToPixel(15, this.a), HyprMXViewUtilities.convertDpToPixel(15, this.a), 0);
        Utils.assertRunningOnMainThread();
        RelativeLayout relativeLayout = this.b;
        View view = this.y;
        if (view != null) {
            relativeLayout.addView(view, layoutParams);
        }
        this.v.removeJavascriptInterface(MraidJSInterface.MRAID_JS_INTERFACE);
        this.v.addJavascriptInterface(this.B, MraidJSInterface.MRAID_JS_INTERFACE);
        this.B.setOnMraidEventListener(new OnMraidEventListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.2
            @Override // com.hyprmx.android.sdk.utility.OnMraidEventListener
            public final void onClose() {
                HyprMXMraidViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (HyprMXMraidViewController.this.f) {
                            HyprMXMraidViewController.this.c();
                        } else {
                            HyprMXMraidViewController.this.k();
                        }
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnMraidEventListener
            public final void onOpen(final String url) {
                HyprMXMraidViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.2.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        String scheme = Uri.parse(url).getScheme();
                        if (!Utils.openUrlInNewActivity(HyprMXMraidViewController.this.a, url, HyprMXMraidViewController.this) && Utils.isSupportedUriForBrowserActivity(scheme)) {
                            HyprMXMraidViewController.this.addNewClosableWebView();
                            HyprMXMraidViewController.this.e.loadUrl(url);
                        } else {
                            HyprMXLog.e("Error opening url - " + url);
                        }
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnMraidEventListener
            public final void onSetOrientationProperties(final boolean allowOrientationChange, final String forceOrientation) {
                HyprMXMraidViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.2.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (forceOrientation.equals("portrait")) {
                            HyprMXMraidViewController.this.d.onSetRequestedOrientation(1);
                            return;
                        }
                        if (forceOrientation.equals("landscape")) {
                            HyprMXMraidViewController.this.d.onSetRequestedOrientation(6);
                            return;
                        }
                        if (!allowOrientationChange) {
                            HyprMXMraidViewController.this.d.onSetRequestedOrientation(Utils.getCurrentScreenOrientation(HyprMXMraidViewController.this.a));
                        } else if (forceOrientation.equals("none")) {
                            HyprMXMraidViewController.this.d.onSetRequestedOrientation(4);
                        }
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnMraidEventListener
            public final void playVideo(final String url) {
                HyprMXMraidViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.2.4
                    public static void safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(Context p0, Intent p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V");
                        if (p1 == null) {
                            return;
                        }
                        BrandSafetyUtils.detectAdClick(p1, "com.hyprmx");
                        HyprMXCameraBridge.activityStartActivity(p0, p1);
                    }

                    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        Intent intent = new Intent(HyprMXMraidViewController.this.a, (Class<?>) HyprMXVideoPlayerActivity.class);
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, HyprMXVideoPlayerActivity.EXTRA_VIDEO_URL, url);
                        safedk_Activity_startActivity_9d898b58165fa4ba0e12c3900a2b8533(HyprMXMraidViewController.this.a, intent);
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnMraidEventListener
            public final void onUseCustomClose(final boolean customClose) {
                HyprMXMraidViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.2.5
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (customClose) {
                            HyprMXMraidViewController.this.y.setVisibility(8);
                        } else {
                            HyprMXMraidViewController.this.y.setVisibility(0);
                        }
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnMraidEventListener
            public final void onCreateCalendarEvent(final String calEventString) {
                HyprMXMraidViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.2.6
                    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                        if (p1 == null) {
                            return;
                        }
                        BrandSafetyUtils.detectAdClick(p1, "com.hyprmx");
                        HyprMXCameraBridge.activityStartActivity(p0, p1);
                    }

                    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                    }

                    public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                    }

                    public static Intent safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(Intent p0, String p1, long p2) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
                    }

                    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
                    }

                    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (Utils.isCalendarAvailable(HyprMXMraidViewController.this.a.getBaseContext())) {
                            HyprMXMraidViewController hyprMXMraidViewController = HyprMXMraidViewController.this;
                            try {
                                CalendarEvent calendarEventFromJson = CalendarEvent.fromJson(calEventString);
                                HashMap map = new HashMap();
                                if (calendarEventFromJson.description == null || calendarEventFromJson.start == null) {
                                    throw new IllegalArgumentException("missing description or start fields");
                                }
                                map.put("title", calendarEventFromJson.description);
                                if (calendarEventFromJson.start != null && !TextUtils.isEmpty(calendarEventFromJson.start)) {
                                    Date date = HyprMXMraidViewController.parseDate(calendarEventFromJson.start);
                                    if (date != null) {
                                        map.put("beginTime", Long.valueOf(date.getTime()));
                                        if (calendarEventFromJson.end != null && !TextUtils.isEmpty(calendarEventFromJson.end)) {
                                            Date date2 = HyprMXMraidViewController.parseDate(calendarEventFromJson.end);
                                            if (date2 != null) {
                                                map.put("endTime", Long.valueOf(date2.getTime()));
                                            } else {
                                                throw new IllegalArgumentException("calendar end time is malformed");
                                            }
                                        }
                                        if (calendarEventFromJson.location != null) {
                                            map.put("eventLocation", calendarEventFromJson.location);
                                        }
                                        if (calendarEventFromJson.summary != null) {
                                            map.put("description", calendarEventFromJson.summary);
                                        }
                                        if (calendarEventFromJson.transparency != null) {
                                            map.put("availability", Integer.valueOf(calendarEventFromJson.transparency.equals("transparent") ? 1 : 0));
                                        }
                                        if (calendarEventFromJson.recurrence != null) {
                                            CalendarEvent.CalendarRepeatRule calendarRepeatRule = calendarEventFromJson.recurrence;
                                            StringBuilder sb = new StringBuilder();
                                            if (calendarRepeatRule.frequency != null) {
                                                String str = calendarRepeatRule.frequency;
                                                short s = calendarRepeatRule.interval > 0 ? calendarRepeatRule.interval : (short) -1;
                                                if (str.equals("daily")) {
                                                    sb.append("FREQ=DAILY;");
                                                    if (s != -1) {
                                                        sb.append("INTERVAL=" + ((int) s) + ";");
                                                    }
                                                } else if (str.equals("weekly")) {
                                                    sb.append("FREQ=WEEKLY;");
                                                    if (s != -1) {
                                                        sb.append("INTERVAL=" + ((int) s) + ";");
                                                    }
                                                    if (calendarRepeatRule.daysInWeek.length > 0) {
                                                        String strA = HyprMXMraidViewController.a(calendarRepeatRule.daysInWeek);
                                                        if (strA == null) {
                                                            throw new IllegalArgumentException("invalid daysInWeek");
                                                        }
                                                        sb.append("BYDAY=" + strA + ";");
                                                    }
                                                } else if (str.equals("monthly")) {
                                                    sb.append("FREQ=MONTHLY;");
                                                    if (s != -1) {
                                                        sb.append("INTERVAL=" + ((int) s) + ";");
                                                    }
                                                    if (calendarRepeatRule.daysInMonth.length > 0) {
                                                        String strB = HyprMXMraidViewController.b(calendarRepeatRule.daysInMonth);
                                                        if (strB == null) {
                                                            throw new IllegalArgumentException("invalid daysInMonth");
                                                        }
                                                        sb.append("BYMONTHDAY=" + strB + ";");
                                                    }
                                                } else if (str.equals("yearly")) {
                                                    sb.append("FREQ=YEARLY;");
                                                    if (s != -1) {
                                                        sb.append("INTERVAL=" + ((int) s) + ";");
                                                    }
                                                    if (calendarRepeatRule.daysInYear != null && calendarRepeatRule.daysInYear.length > 0) {
                                                        String strC = HyprMXMraidViewController.c(calendarRepeatRule.daysInYear);
                                                        if (strC == null) {
                                                            throw new IllegalArgumentException("invalid daysInYear");
                                                        }
                                                        sb.append("BYYEARDAY=" + strC + ";");
                                                    }
                                                    if (calendarRepeatRule.monthsInYear != null && calendarRepeatRule.monthsInYear.length > 0) {
                                                        String strD = HyprMXMraidViewController.d(calendarRepeatRule.monthsInYear);
                                                        if (strD == null) {
                                                            throw new IllegalArgumentException("invalid monthsInYear");
                                                        }
                                                        sb.append("BYMONTH=" + strD + ";");
                                                    }
                                                } else {
                                                    throw new IllegalArgumentException("unsupported frequency: " + str);
                                                }
                                                if (calendarRepeatRule.expires != null) {
                                                    String strA2 = HyprMXMraidViewController.a(HyprMXMraidViewController.parseDate(calendarRepeatRule.expires));
                                                    if (strA2 != null) {
                                                        sb.append("UNTIL=" + strA2 + ";");
                                                    } else {
                                                        throw new IllegalArgumentException("calendar recurrence expiration time is malformed");
                                                    }
                                                }
                                            }
                                            map.put("rrule", sb.toString());
                                        }
                                        Intent intentSafedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02 = safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(new Intent("android.intent.action.INSERT"), MraidNativeCommandHandler.ANDROID_CALENDAR_CONTENT_TYPE);
                                        for (String str2 : map.keySet()) {
                                            Object obj = map.get(str2);
                                            if (obj instanceof Long) {
                                                safedk_Intent_putExtra_f1e169391f173626a11d183d78082e66(intentSafedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02, str2, ((Long) obj).longValue());
                                            } else if (obj instanceof Integer) {
                                                safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intentSafedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02, str2, ((Integer) obj).intValue());
                                            } else {
                                                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intentSafedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02, str2, (String) obj);
                                            }
                                        }
                                        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intentSafedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02, 268435456);
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(hyprMXMraidViewController.a.getBaseContext(), intentSafedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02);
                                        return;
                                    }
                                    throw new IllegalArgumentException("calendar start time is malformed");
                                }
                                throw new IllegalArgumentException("calendar start is null");
                            } catch (ActivityNotFoundException e) {
                                HyprMXLog.d("Calendar app not installed.");
                                return;
                            } catch (IllegalArgumentException e2) {
                                HyprMXLog.d("Invalid params for calendar event.");
                                return;
                            } catch (Exception e3) {
                                HyprMXLog.d("Error creating calendar event.");
                                return;
                            }
                        }
                        HyprMXLog.e("Calendar app is not available on this device");
                    }
                });
            }

            @Override // com.hyprmx.android.sdk.utility.OnMraidEventListener
            public final void storePicture(final String uri) {
                HyprMXMraidViewController.this.h.post(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.2.7
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (!Utils.getPermissionsListedInAndroidManifest(HyprMXMraidViewController.this.a.getBaseContext()).contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
                                HyprMXLog.e("Unable to save picture. WRITE_EXTERNAL_STORAGE permission is not declared in AndroidManifest.xml");
                            }
                        } catch (PackageManager.NameNotFoundException e) {
                            HyprMXLog.e(e);
                        }
                        if (!Utils.canAddPhotoToGallery(HyprMXMraidViewController.this.a)) {
                            HyprMXMraidViewController.this.D = uri;
                            ActivityCompat.requestPermissions(HyprMXMraidViewController.this.a, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
                            return;
                        }
                        final HyprMXMraidViewController hyprMXMraidViewController = HyprMXMraidViewController.this;
                        final Activity activity = HyprMXMraidViewController.this.a;
                        final String str = uri;
                        Utils.assertRunningOnMainThread();
                        DetachableClickListener detachableClickListenerWrap = DetachableClickListener.wrap(new DialogInterface.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.5
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                                if (!Utils.canAddPhotoToGallery(activity)) {
                                    HyprMXMraidViewController.this.D = str;
                                    ActivityCompat.requestPermissions(HyprMXMraidViewController.this.a, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
                                } else {
                                    HyprMXMraidViewController.this.b(str);
                                }
                            }
                        });
                        hyprMXMraidViewController.z = new AlertDialog.Builder(activity).setTitle("Save Image").setMessage("Download image to Picture gallery?").setNegativeButton("Cancel", (DialogInterface.OnClickListener) null).setPositiveButton("Okay", detachableClickListenerWrap).setCancelable(true).create();
                        if (!hyprMXMraidViewController.a.isFinishing()) {
                            hyprMXMraidViewController.z.show();
                        }
                        detachableClickListenerWrap.clearOnDetach(hyprMXMraidViewController.z);
                    }
                });
            }
        });
        this.v.a = new HyprMXWebView.OnVisibilityChangedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.3
            @Override // com.hyprmx.android.sdk.activity.HyprMXWebView.OnVisibilityChangedListener
            public final void onVisibilityChanged(boolean isVisible) {
                HyprMXMraidViewController.this.a("if (typeof hyprmx !== 'undefined') {hyprmx.fireViewableChangeEvent(" + isVisible + ");}");
            }
        };
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void g() {
        if (this.z != null && this.z.isShowing()) {
            this.z.dismiss();
        }
        super.g();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void a(int i) {
        if (i == 1) {
            b(this.D);
            this.D = null;
        }
        super.a(i);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void b(int i) {
        if (i == 1) {
            this.D = null;
        }
        super.b(i);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    protected final void c() {
        a("if (typeof hyprmx !== 'undefined') {hyprmx.fireStateChangeEvent('hidden');}");
        a("if (typeof hyprmx !== 'undefined') {hyprmx.fireViewableChangeEvent(false);}");
        mraidDisplayType = MraidDisplayType.NOT_DISPLAYED;
        super.c();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void h() {
        this.p.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                HyprMXMraidViewController.this.p.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                HyprMXMraidViewController.this.l();
            }
        });
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController
    protected final void j() {
        if (mraidDisplayType.equals(MraidDisplayType.PRELOADED_DISPLAYED)) {
            HyprMXLog.d("Displaying preloaded MRAID offer.");
            if (!this.C) {
                HyprMXLog.d("pageReady for preloaded mraid offer not called yet so starting new pageReady timer");
                this.h.startPageReadyTimer(this.j.offerInitiationTimeout * 1000);
            }
            if (this.n != null && this.n.getVisibility() == 0 && this.v.getProgress() == 100) {
                this.n.setVisibility(8);
            }
            handleOnPageFinished(null, true);
            return;
        }
        HyprMXLog.d("Loading MRAID offer from scratch.");
        super.j();
    }

    @Override // com.hyprmx.android.sdk.MraidPreloadManager.MraidPreloadManagerListener
    public void onHandleMraidPreloadErrorInActivity() {
        HyprMXLog.d("onHandleMraidPreloadErrorInActivity called in MraidViewController");
        a(this.a);
    }

    final void a(String str) {
        HyprMXNetworkBridge.webviewLoadUrl(this.v, "javascript:" + str);
    }

    final void b(String str) {
        final a aVar = new a() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.7
            @Override // com.hyprmx.android.sdk.activity.HyprMXMraidViewController.a
            public final void a() {
                if (!HyprMXMraidViewController.this.a.isFinishing()) {
                    HyprMXMraidViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.7.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            HyprMXMraidViewController.a(HyprMXMraidViewController.this, HyprMXMraidViewController.this.a, "Unable to save image.");
                        }
                    });
                }
            }

            @Override // com.hyprmx.android.sdk.activity.HyprMXMraidViewController.a
            public final void b() {
                if (!HyprMXMraidViewController.this.a.isFinishing()) {
                    HyprMXMraidViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.7.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            Toast.makeText(HyprMXMraidViewController.this.a.getBaseContext(), "Image saved to gallery", 0).show();
                        }
                    });
                }
            }
        };
        if (!Utils.isValidUrl(str) && !URLUtil.isFileUrl(str)) {
            HyprMXLog.e("Picture URI is invalid");
            aVar.a();
        } else {
            if (!URLUtil.isFileUrl(str)) {
                HttpRequest.createGet(str).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.activity.HyprMXMraidViewController.6
                    public static Request safedk_Call_request_2399392bfed5e490ad4e9c04e2942bbf(Call p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Call;->request()Lokhttp3/hyprmx/Request;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Call;->request()Lokhttp3/hyprmx/Request;");
                        Request request = p0.request();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Call;->request()Lokhttp3/hyprmx/Request;");
                        return request;
                    }

                    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
                        if (p1 == null) {
                            return;
                        }
                        p0.sendBroadcast(p1);
                    }

                    public static String safedk_HttpUrl_toString_4794b5865775aa0c8e5c4a1c65fa0421(HttpUrl p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/HttpUrl;->toString()Ljava/lang/String;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/HttpUrl;->toString()Ljava/lang/String;");
                        String string = p0.toString();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/HttpUrl;->toString()Ljava/lang/String;");
                        return string;
                    }

                    public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                    }

                    public static HttpUrl safedk_Request_url_b8b0a484aea30477f38e25fb5832defb(Request p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Request;->url()Lokhttp3/hyprmx/HttpUrl;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Request;->url()Lokhttp3/hyprmx/HttpUrl;");
                        HttpUrl httpUrlUrl = p0.url();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Request;->url()Lokhttp3/hyprmx/HttpUrl;");
                        return httpUrlUrl;
                    }

                    public static InputStream safedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f(ResponseBody p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/ResponseBody;->byteStream()Ljava/io/InputStream;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return (InputStream) DexBridge.generateEmptyObject("Ljava/io/InputStream;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/ResponseBody;->byteStream()Ljava/io/InputStream;");
                        InputStream inputStreamByteStream = p0.byteStream();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/ResponseBody;->byteStream()Ljava/io/InputStream;");
                        return inputStreamByteStream;
                    }

                    public static ResponseBody safedk_Response_body_708483bc5944fb9604194b2b86407e17(Response p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return null;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
                        ResponseBody responseBodyBody = p0.body();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->body()Lokhttp3/hyprmx/ResponseBody;");
                        return responseBodyBody;
                    }

                    public static String safedk_Response_header_166e8fac3445412803b48aa8b4d5a766(Response p0, String p1) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->header(Ljava/lang/String;)Ljava/lang/String;");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->header(Ljava/lang/String;)Ljava/lang/String;");
                        String strHeader = p0.header(p1);
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->header(Ljava/lang/String;)Ljava/lang/String;");
                        return strHeader;
                    }

                    public static boolean safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(Response p0) {
                        Logger.d("OkHttp|SafeDK: Call> Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                        if (!DexBridge.isSDKEnabled("okhttp3")) {
                            return false;
                        }
                        StartTimeStats startTimeStats = StartTimeStats.getInstance();
                        startTimeStats.startMeasure("okhttp3", "Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                        boolean zIsSuccessful = p0.isSuccessful();
                        startTimeStats.stopMeasure("Lokhttp3/hyprmx/Response;->isSuccessful()Z");
                        return zIsSuccessful;
                    }

                    @Override // okhttp3.hyprmx.Callback
                    public final void onFailure(Call call, IOException e) {
                        HyprMXLog.d("onFailure");
                        aVar.a();
                    }

                    @Override // okhttp3.hyprmx.Callback
                    public final void onResponse(Call call, Response response) {
                        if (!safedk_Response_isSuccessful_6fc8d56d1370403dabe22f6e910e73ae(response)) {
                            aVar.a();
                            return;
                        }
                        InputStream inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f = safedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f(safedk_Response_body_708483bc5944fb9604194b2b86407e17(response));
                        File file = new File(Environment.getExternalStorageDirectory(), "Pictures");
                        HyprMXFilesBridge.fileMkdirs(file);
                        File file2 = new File(file, URLUtil.guessFileName(safedk_HttpUrl_toString_4794b5865775aa0c8e5c4a1c65fa0421(safedk_Request_url_b8b0a484aea30477f38e25fb5832defb(safedk_Call_request_2399392bfed5e490ad4e9c04e2942bbf(call))), safedk_Response_header_166e8fac3445412803b48aa8b4d5a766(response, "Content-Disposition"), null));
                        try {
                            Utils.copyInputStreamToFile(inputStreamSafedk_ResponseBody_byteStream_d2f868670957d5861b4770b46d67ed4f, file2);
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            BitmapFactory.decodeFile(HyprMXFilesBridge.fileGetPath(file2), options);
                            if (options.outWidth <= 0 && options.outHeight <= 0) {
                                HyprMXLog.e("Picture passed to storePicture cannot be decoded as a Bitmap.");
                                HyprMXFilesBridge.fileDelete(file2);
                                aVar.a();
                            } else {
                                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                                safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.fromFile(file2));
                                safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(HyprMXMraidViewController.this.a.getBaseContext(), intent);
                                aVar.b();
                            }
                        } catch (IOException e) {
                            HyprMXLog.e("Error storing picture to external storage.", e);
                            aVar.a();
                        }
                    }
                });
                return;
            }
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(intent, Uri.parse(str));
            safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(this.a.getBaseContext(), intent);
            aVar.b();
        }
    }

    public static Date parseDate(String dateTime) {
        String str;
        String[] strArr = A;
        int length = strArr.length;
        int i = 0;
        Date date = null;
        while (true) {
            if (i >= length) {
                str = null;
                break;
            }
            str = strArr[i];
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                date = simpleDateFormat.parse(dateTime);
                if (date != null) {
                    break;
                }
                i++;
            } catch (IllegalArgumentException e) {
            } catch (ParseException e2) {
            }
        }
        if (date == null) {
            HyprMXLog.d("No parser for  " + dateTime);
        } else {
            HyprMXLog.d(dateTime + " parsed with " + str);
        }
        return date;
    }

    static String a(Date date) {
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return simpleDateFormat.format(date);
        } catch (Exception e) {
            HyprMXLog.e(e.getMessage());
            return null;
        }
    }

    static String a(short[] sArr) throws IllegalArgumentException {
        String str;
        if (sArr.length == 0) {
            throw new IllegalArgumentException("must have at least 1 day of the week");
        }
        StringBuilder sb = new StringBuilder();
        for (short s : sArr) {
            StringBuilder sb2 = new StringBuilder();
            switch (s) {
                case 0:
                    str = "SU";
                    break;
                case 1:
                    str = "MO";
                    break;
                case 2:
                    str = "TU";
                    break;
                case 3:
                    str = "WE";
                    break;
                case 4:
                    str = "TH";
                    break;
                case 5:
                    str = "FR";
                    break;
                case 6:
                    str = "SA";
                    break;
                default:
                    throw new IllegalArgumentException("invalid day of the week: " + ((int) s));
            }
            sb.append(sb2.append(str).append(",").toString());
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    static String b(short[] sArr) throws IllegalArgumentException {
        if (sArr.length == 0) {
            throw new IllegalArgumentException("must have at least 1 day of the month");
        }
        StringBuilder sb = new StringBuilder();
        for (short s : sArr) {
            StringBuilder sb2 = new StringBuilder();
            if (s != 0 && s > -31 && s <= 31) {
                sb.append(sb2.append(String.valueOf((int) s)).append(",").toString());
            } else {
                throw new IllegalArgumentException("invalid day of the month: " + ((int) s));
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    static String c(short[] sArr) throws IllegalArgumentException {
        if (sArr.length == 0) {
            throw new IllegalArgumentException("must have at least 1 day of the year");
        }
        StringBuilder sb = new StringBuilder();
        for (short s : sArr) {
            StringBuilder sb2 = new StringBuilder();
            if (s != 0 && s > -366 && s <= 366) {
                sb.append(sb2.append(String.valueOf((int) s)).append(",").toString());
            } else {
                throw new IllegalArgumentException("invalid day of the year: " + ((int) s));
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    static String d(short[] sArr) throws IllegalArgumentException {
        if (sArr.length == 0) {
            throw new IllegalArgumentException("must have at least 1 month of the year");
        }
        StringBuilder sb = new StringBuilder();
        for (short s : sArr) {
            StringBuilder sb2 = new StringBuilder();
            if (s != 0 && s <= 12) {
                sb.append(sb2.append(String.valueOf((int) s)).append(",").toString());
            } else {
                throw new IllegalArgumentException("invalid month of the year: " + ((int) s));
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.b
    public void handleOnPageFinished(String url, boolean preloaded) {
        a("if (typeof hyprmx !== 'undefined') { hyprmx.setSupports(" + MraidDeviceSupportHandler.isSmsAvailable(this.a) + "," + MraidDeviceSupportHandler.isTelAvailable(this.a) + "," + MraidDeviceSupportHandler.isCalendarAvailable(this.a) + "," + MraidDeviceSupportHandler.isStorePictureSupported(this.a) + "," + MraidDeviceSupportHandler.isInlineVideoAvailable(this.a) + ");}");
        l();
        if (!preloaded) {
            a("if (typeof hyprmx !== 'undefined') { hyprmx.fireStateChangeEvent('default');}");
            a("if (typeof hyprmx !== 'undefined') { hyprmx.fireReadyEvent();}");
        }
        a("if (typeof hyprmx !== 'undefined') { hyprmx.fireViewableChangeEvent(true);}");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        DisplayMetrics displayMetrics = this.a.getBaseContext().getResources().getDisplayMetrics();
        int iConvertPixelsToDp = (int) HyprMXViewUtilities.convertPixelsToDp(displayMetrics.widthPixels, this.a.getBaseContext());
        int iConvertPixelsToDp2 = (int) HyprMXViewUtilities.convertPixelsToDp(displayMetrics.heightPixels, this.a.getBaseContext());
        int iConvertPixelsToDp3 = (int) HyprMXViewUtilities.convertPixelsToDp(this.p.getWidth(), this.a.getBaseContext());
        int iConvertPixelsToDp4 = (int) HyprMXViewUtilities.convertPixelsToDp(this.p.getHeight(), this.a.getBaseContext());
        a("if (typeof hyprmx !== 'undefined') { hyprmx.setDefaultPosition(0, 0, " + iConvertPixelsToDp3 + ", " + iConvertPixelsToDp4 + ");}");
        a("if (typeof hyprmx !== 'undefined') { hyprmx.setCurrentPosition(0, 0, " + iConvertPixelsToDp3 + ", " + iConvertPixelsToDp4 + ");}");
        a("if (typeof hyprmx !== 'undefined') { hyprmx.setMaxSize(" + iConvertPixelsToDp3 + ", " + iConvertPixelsToDp4 + ");}");
        a("if (typeof hyprmx !== 'undefined') { hyprmx.setScreenSize(" + iConvertPixelsToDp + ", " + iConvertPixelsToDp2 + ");}");
        a("if (typeof hyprmx !== 'undefined') { hyprmx.fireSizeChangeEvent(" + iConvertPixelsToDp3 + "," + iConvertPixelsToDp4 + ");}");
    }

    static /* synthetic */ void a(HyprMXMraidViewController hyprMXMraidViewController, Context context, String str) {
        if (hyprMXMraidViewController.a.isFinishing()) {
            return;
        }
        new AlertDialog.Builder(context).setMessage(str).setNegativeButton("Okay", (DialogInterface.OnClickListener) null).setCancelable(true).show();
    }
}
