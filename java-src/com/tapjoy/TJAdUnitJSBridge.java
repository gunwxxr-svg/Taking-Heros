package com.tapjoy;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.moat.analytics.mobile.tjy.MoatAdEvent;
import com.moat.analytics.mobile.tjy.MoatAdEventType;
import com.moat.analytics.mobile.tjy.MoatFactory;
import com.moat.analytics.mobile.tjy.ReactiveVideoTracker;
import com.moat.analytics.mobile.tjy.ReactiveVideoTrackerPlugin;
import com.moat.analytics.mobile.tjy.ac;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyCameraBridge;
import com.safedk.android.internal.partials.TapJoyNetworkBridge;
import com.safedk.android.internal.partials.TapJoyPackagemanagerBridge;
import com.safedk.android.internal.partials.TapJoyThreadBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.ct;
import com.tapjoy.mraid.view.MraidView;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"SetJavaScriptEnabled"})
public class TJAdUnitJSBridge implements TJWebViewJSInterfaceListener {
    final ConcurrentLinkedQueue a;
    public boolean allowRedirect;
    private TJWebViewJSInterface b;
    private TJAdUnitJSBridge c;
    public boolean closeRequested;
    public boolean customClose;
    private Context d;
    public boolean didLaunchOtherActivity;
    private TJAdUnitActivity e;
    private TJAdUnit f;
    private WebView g;
    private TJSplitWebView h;
    private ProgressDialog i;
    private View j;
    private boolean k;
    private ReactiveVideoTracker l;
    private HashMap m;
    private Handler n;
    public String otherActivityCallbackID;
    public String splitWebViewCallbackID;

    /* JADX INFO: loaded from: classes4.dex */
    public interface AdUnitAsyncTaskListner {
        void onComplete(boolean z);
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.m);
        TapJoyCameraBridge.activityStartActivity(p0, p1);
    }

    public static Intent safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(Intent p0, String p1, Serializable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static MoatAdEvent safedk_MoatAdEvent_init_eb245f36bc643f8321c8291ce3aa2b5b(MoatAdEventType p0, Integer p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/tjy/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/tjy/MoatAdEventType;Ljava/lang/Integer;)V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/tjy/MoatAdEventType;Ljava/lang/Integer;)V");
        MoatAdEvent moatAdEvent = new MoatAdEvent(p0, p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEvent;-><init>(Lcom/moat/analytics/mobile/tjy/MoatAdEventType;Ljava/lang/Integer;)V");
        return moatAdEvent;
    }

    public static Object safedk_MoatFactory_createCustomTracker_8b8a69afb7a41a1fc4f9f45ff2712ffd(MoatFactory p0, ac p1) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/tjy/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/tjy/ac;)Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (ReactiveVideoTracker) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/ReactiveVideoTracker;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/tjy/ac;)Ljava/lang/Object;");
        Object objCreateCustomTracker = p0.createCustomTracker(p1);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatFactory;->createCustomTracker(Lcom/moat/analytics/mobile/tjy/ac;)Ljava/lang/Object;");
        return objCreateCustomTracker;
    }

    public static MoatFactory safedk_MoatFactory_create_329895e45ba7cb33fb5525f9bfea24c1(Activity p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/tjy/MoatFactory;->create(Landroid/app/Activity;)Lcom/moat/analytics/mobile/tjy/MoatFactory;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatFactory;->create(Landroid/app/Activity;)Lcom/moat/analytics/mobile/tjy/MoatFactory;");
        MoatFactory moatFactoryCreate = MoatFactory.create(p0);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatFactory;->create(Landroid/app/Activity;)Lcom/moat/analytics/mobile/tjy/MoatFactory;");
        return moatFactoryCreate;
    }

    public static ReactiveVideoTrackerPlugin safedk_ReactiveVideoTrackerPlugin_init_c71245cb42275f45df0f1c0d48247068(String p0) {
        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/tjy/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        ReactiveVideoTrackerPlugin reactiveVideoTrackerPlugin = new ReactiveVideoTrackerPlugin(p0);
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/ReactiveVideoTrackerPlugin;-><init>(Ljava/lang/String;)V");
        return reactiveVideoTrackerPlugin;
    }

    public static void safedk_TJAdUnitActivity_startActivityForResult_b169838db4899f3f78994aa098d26cf1(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/tapjoy/TJAdUnitActivity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.m);
        TapJoyCameraBridge.activityStartActivityForResult(p0, p1, p2);
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_43c58faf9424e0d253137f244ba40919() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_COMPLETE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_COMPLETE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_ENTER_FULLSCREEN_a2b9a94c0efc11a61b20ad488e160f68() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_ENTER_FULLSCREEN:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_ENTER_FULLSCREEN:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_ENTER_FULLSCREEN;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_ENTER_FULLSCREEN:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_EXIT_FULLSCREEN_7acc632480baa7f68b87b7451da4a98a() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_EXIT_FULLSCREEN:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_EXIT_FULLSCREEN:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_EXIT_FULLSCREEN;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_EXIT_FULLSCREEN:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_FIRST_QUARTILE_7dceafba095943c5dfc8621c0a3c7e74() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_FIRST_QUARTILE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_FIRST_QUARTILE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_MID_POINT_9acaf9d0009ad47a2bece048d32affe9() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_MID_POINT;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_MID_POINT:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_PAUSED_2cd7a61634203ebfb0cee8946c040cd7() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_PAUSED:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_PAUSED:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_PAUSED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_PAUSED:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_PLAYING_02de1f9369ee8ac4e5d6567857f3c847() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_PLAYING:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_PLAYING:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_PLAYING;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_PLAYING:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_SKIPPED_3f7db210e495d430268f1bd0d6ecdcb9() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_SKIPPED:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_SKIPPED:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_SKIPPED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_SKIPPED:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_START_713691af060dc0dc5cefb4b636f86541() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_START;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_START:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_STOPPED_e1d94097ce8048fbe56b08ea45e11273() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_STOPPED:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_STOPPED:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_STOPPED;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_STOPPED:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_THIRD_QUARTILE_eb94dbdcba152dd73f51234d3e7b04c6() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_THIRD_QUARTILE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_THIRD_QUARTILE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public static MoatAdEventType safedk_getSField_MoatAdEventType_AD_EVT_VOLUME_CHANGE_11359f9c92dca64374f88c2d2b9997fd() {
        Logger.d("MoatAnalytics|SafeDK: SField> Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_VOLUME_CHANGE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
            return (MoatAdEventType) DexBridge.generateEmptyObject("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_VOLUME_CHANGE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        MoatAdEventType moatAdEventType = MoatAdEventType.AD_EVT_VOLUME_CHANGE;
        startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/MoatAdEventType;->AD_EVT_VOLUME_CHANGE:Lcom/moat/analytics/mobile/tjy/MoatAdEventType;");
        return moatAdEventType;
    }

    public TJAdUnitJSBridge(Context c, TJAdUnit tjAdUnit) {
        this(c, tjAdUnit.getWebView());
        this.f = tjAdUnit;
    }

    public TJAdUnitJSBridge(Context c, WebView w) {
        this.j = null;
        this.didLaunchOtherActivity = false;
        this.allowRedirect = true;
        this.otherActivityCallbackID = null;
        this.customClose = false;
        this.closeRequested = false;
        this.splitWebViewCallbackID = null;
        this.a = new ConcurrentLinkedQueue();
        TapjoyLog.i("TJAdUnitJSBridge", "creating AdUnit/JS Bridge");
        this.d = c;
        this.g = w;
        this.c = this;
        if (this.g == null) {
            TapjoyLog.e("TJAdUnitJSBridge", new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.SDK_ERROR, "Cannot create AdUnitJSBridge -- webview is NULL"));
            return;
        }
        this.b = new TJWebViewJSInterface(this.g, this);
        this.g.addJavascriptInterface(this.b, TJAdUnitConstants.JAVASCRIPT_INTERFACE_ID);
        setEnabled(true);
    }

    @Override // com.tapjoy.TJWebViewJSInterfaceListener
    public void onDispatchMethod(String methodName, JSONObject json) {
        String strOptString = null;
        if (this.k) {
            try {
                strOptString = json.optString(TJAdUnitConstants.String.CALLBACK_ID, null);
                JSONObject jSONObject = json.getJSONObject("data");
                Method method = TJAdUnitJSBridge.class.getMethod(methodName, JSONObject.class, String.class);
                TapjoyLog.d("TJAdUnitJSBridge", "Dispatching method: " + method + " with data=" + jSONObject + "; callbackID=" + strOptString);
                method.invoke(this.c, jSONObject, strOptString);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                invokeJSCallback(strOptString, Boolean.FALSE);
                return;
            }
        }
        TapjoyLog.d("TJAdUnitJSBridge", "Bridge currently disabled. Adding " + methodName + " to message queue");
        this.a.add(new Pair(methodName, json));
    }

    public void alert(JSONObject json, final String callbackID) throws JSONException {
        JSONArray jSONArray;
        int i;
        TapjoyLog.d("TJAdUnitJSBridge", "alert_method: " + json);
        String string = "";
        String string2 = "";
        try {
            string = json.getString("title");
            string2 = json.getString("message");
            jSONArray = json.getJSONArray(TJAdUnitConstants.String.BUTTONS);
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
            jSONArray = null;
        }
        TJAdUnitActivity tJAdUnitActivity = this.e;
        if (tJAdUnitActivity != null) {
            AlertDialog alertDialogCreate = new AlertDialog.Builder(tJAdUnitActivity).setTitle(string).setMessage(string2).create();
            if (jSONArray == null || jSONArray.length() == 0) {
                invokeJSCallback(callbackID, Boolean.FALSE);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                switch (i2) {
                    case 0:
                        i = -2;
                        break;
                    case 1:
                        i = -3;
                        break;
                    default:
                        i = -1;
                        break;
                }
                try {
                    arrayList.add(jSONArray.getString(i2));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                alertDialogCreate.setButton(i, (CharSequence) arrayList.get(i2), new DialogInterface.OnClickListener() { // from class: com.tapjoy.TJAdUnitJSBridge.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialog, int which) {
                        int i3 = 0;
                        switch (which) {
                            case -3:
                                i3 = 1;
                                break;
                            case -1:
                                i3 = 2;
                                break;
                        }
                        try {
                            TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Integer.valueOf(i3));
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                });
            }
            alertDialogCreate.setCancelable(false);
            alertDialogCreate.setCanceledOnTouchOutside(false);
            alertDialogCreate.show();
            return;
        }
        TapjoyLog.d("TJAdUnitJSBridge", "Cannot alert -- TJAdUnitActivity is null");
    }

    public void checkAppInstalled(JSONObject json, String callbackID) throws JSONException {
        String string = "";
        try {
            string = json.getString(TJAdUnitConstants.String.BUNDLE);
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (string != null && string.length() > 0) {
            Iterator<ApplicationInfo> it = TapJoyPackagemanagerBridge.packageManagerGetInstalledApplications(this.d.getPackageManager(), 0).iterator();
            while (it.hasNext()) {
                if (it.next().packageName.equals(string)) {
                    invokeJSCallback(callbackID, Boolean.TRUE);
                    return;
                }
            }
        }
        invokeJSCallback(callbackID, Boolean.FALSE);
    }

    public void getInstalledAppData(JSONObject json, String callbackID) {
        PackageManager packageManager = this.d.getPackageManager();
        List<ApplicationInfo> listPackageManagerGetInstalledApplications = TapJoyPackagemanagerBridge.packageManagerGetInstalledApplications(packageManager, 0);
        JSONArray jSONArray = new JSONArray();
        for (ApplicationInfo applicationInfo : listPackageManagerGetInstalledApplications) {
            if ((applicationInfo.flags & 1) != 1) {
                HashMap map = new HashMap();
                String str = applicationInfo.packageName;
                map.put("packageName", str);
                map.put("targetSdk", Integer.valueOf(applicationInfo.targetSdkVersion));
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(str, 4096);
                    map.put("installTime", new Date(packageInfo.firstInstallTime));
                    map.put("updateTime", new Date(packageInfo.lastUpdateTime));
                    map.put("versionName", packageInfo.versionName);
                    map.put("versionCode", Integer.valueOf(packageInfo.versionCode));
                    jSONArray.put(new JSONObject(map));
                } catch (Exception e) {
                }
            }
        }
        invokeJSCallback(callbackID, jSONArray);
    }

    public void closeRequested(Boolean shouldForceClose) {
        this.closeRequested = true;
        HashMap map = new HashMap();
        map.put("forceClose", shouldForceClose);
        invokeJSAdunitMethod(TJAdUnitConstants.String.CLOSE_REQUESTED, map);
    }

    public void getVolume(JSONObject json, String callbackID) {
        HashMap volumeArgs = getVolumeArgs();
        if (volumeArgs != null) {
            invokeJSCallback(callbackID, volumeArgs);
        } else {
            invokeJSCallback(callbackID, false);
        }
    }

    public void onVolumeChanged() {
        invokeJSAdunitMethod(TJAdUnitConstants.String.VOLUME_CHANGED, getVolumeArgs());
    }

    public HashMap getVolumeArgs() {
        if (this.f == null) {
            TapjoyLog.d("TJAdUnitJSBridge", "No ad unit provided");
            return null;
        }
        String volume = this.f.getVolume();
        boolean zIsMuted = this.f.isMuted();
        TapjoyLog.d("TJAdUnitJSBridge", "getVolumeArgs: volume=" + volume + "; isMuted=" + zIsMuted);
        HashMap map = new HashMap();
        map.put(TJAdUnitConstants.String.CURRENT_VOLUME, volume);
        map.put(TJAdUnitConstants.String.IS_MUTED, Boolean.valueOf(zIsMuted));
        return map;
    }

    public void destroy() {
    }

    public void dismiss(JSONObject json, String callbackID) {
        TJAdUnitActivity tJAdUnitActivity = this.e;
        if (tJAdUnitActivity != null) {
            invokeJSCallback(callbackID, true);
            tJAdUnitActivity.finish();
        } else {
            TapjoyLog.d("TJAdUnitJSBridge", "Cannot dismiss -- TJAdUnitActivity is null");
            invokeJSCallback(callbackID, false);
        }
    }

    public void display() {
        invokeJSAdunitMethod("display", new Object[0]);
    }

    public void displayRichMedia(final JSONObject json, String callbackID) throws JSONException {
        boolean z;
        String string;
        try {
            z = json.getBoolean("inline");
        } catch (Exception e) {
            z = false;
        }
        try {
            string = json.getString("html");
        } catch (Exception e2) {
            e2.printStackTrace();
            string = null;
        }
        if (string == null) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            return;
        }
        if (z) {
            ((Activity) this.d).runOnUiThread(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.8
                @Override // java.lang.Runnable
                public final void run() {
                    String string2;
                    try {
                        string2 = json.getString("html");
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        string2 = null;
                    }
                    if (TJAdUnitJSBridge.this.j != null && TJAdUnitJSBridge.this.j.getParent() != null) {
                        ((ViewGroup) TJAdUnitJSBridge.this.j.getParent()).removeView(TJAdUnitJSBridge.this.j);
                    }
                    MraidView mraidView = new MraidView(TJAdUnitJSBridge.this.d);
                    TJAdUnitJSBridge.this.g.getSettings().setJavaScriptEnabled(true);
                    mraidView.setPlacementType(MraidView.PLACEMENT_TYPE.INLINE);
                    mraidView.setLayoutParams(new ViewGroup.LayoutParams(640, 100));
                    mraidView.setInitialScale(100);
                    mraidView.setBackgroundColor(0);
                    mraidView.loadDataWithBaseURL(null, string2, AudienceNetworkActivity.WEBVIEW_MIME_TYPE, AudienceNetworkActivity.WEBVIEW_ENCODING, null);
                    int width = ((WindowManager) ((Activity) TJAdUnitJSBridge.this.d).getSystemService("window")).getDefaultDisplay().getWidth();
                    TJAdUnitJSBridge.this.j = TapjoyUtil.scaleDisplayAd(mraidView, width);
                    ((Activity) TJAdUnitJSBridge.this.d).addContentView(TJAdUnitJSBridge.this.j, new ViewGroup.LayoutParams(width, (int) (100.0d * (((double) width) / 640.0d))));
                }
            });
            return;
        }
        TJPlacementData tJPlacementData = new TJPlacementData(TapjoyConnectCore.getHostURL(), string, callbackID);
        TJAdUnitActivity tJAdUnitActivity = this.e;
        if (tJAdUnitActivity != null) {
            Intent intent = new Intent(tJAdUnitActivity, (Class<?>) TJAdUnitActivity.class);
            safedk_Intent_putExtra_ae84de6496a656442b0f2b4cc3877f31(intent, TJAdUnitConstants.EXTRA_TJ_PLACEMENT_DATA, tJPlacementData);
            safedk_TJAdUnitActivity_startActivityForResult_b169838db4899f3f78994aa098d26cf1(tJAdUnitActivity, intent, TJAdUnitConstants.MRAID_REQUEST_CODE);
        }
    }

    public void displayStoreURL(JSONObject json, String callbackID) {
        displayURL(json, callbackID);
    }

    public void displayURL(JSONObject json, final String callbackID) {
        try {
            String strOptString = json.optString("style");
            final String string = json.getString("url");
            final JSONObject jSONObjectOptJSONObject = json.optJSONObject(TJAdUnitConstants.String.SPLIT_VIEW_LAYOUT);
            final JSONArray jSONArrayOptJSONArray = json.optJSONArray(TJAdUnitConstants.String.SPLIT_VIEW_EXIT_HOSTS);
            if (TJAdUnitConstants.String.STYLE_SPLIT.equals(strOptString)) {
                TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.9
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TJAdUnitJSBridge.this.g != null) {
                            if (TJAdUnitJSBridge.this.h == null) {
                                ViewParent parent = TJAdUnitJSBridge.this.g.getParent();
                                if (parent instanceof ViewGroup) {
                                    ViewGroup viewGroup = (ViewGroup) parent;
                                    TJAdUnitJSBridge.this.h = new TJSplitWebView(TJAdUnitJSBridge.this.d, jSONObjectOptJSONObject, jSONArrayOptJSONArray, TJAdUnitJSBridge.this);
                                    TJSplitWebView tJSplitWebView = TJAdUnitJSBridge.this.h;
                                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
                                    if (tJSplitWebView != null) {
                                        viewGroup.addView(tJSplitWebView, layoutParams);
                                    }
                                }
                            } else {
                                TJAdUnitJSBridge.this.h.setExitHosts(jSONArrayOptJSONArray);
                                TJAdUnitJSBridge.this.h.applyLayoutOption(jSONObjectOptJSONObject);
                            }
                            if (TJAdUnitJSBridge.this.h != null) {
                                TJAdUnitJSBridge.this.splitWebViewCallbackID = callbackID;
                                TJAdUnitJSBridge.this.h.loadUrl(string);
                                return;
                            }
                        }
                        TJAdUnitJSBridge.this.h = null;
                        TJAdUnitJSBridge.this.splitWebViewCallbackID = null;
                        TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.FALSE);
                    }
                });
            } else {
                this.didLaunchOtherActivity = true;
                this.otherActivityCallbackID = callbackID;
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.d, new Intent("android.intent.action.VIEW", Uri.parse(string)));
            }
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.TRUE);
            e.printStackTrace();
        }
    }

    public void clearCache(JSONObject json, String callbackID) {
        if (TapjoyCache.getInstance() != null) {
            TapjoyCache.getInstance().clearTapjoyCache();
            invokeJSCallback(callbackID, Boolean.TRUE);
        } else {
            invokeJSCallback(callbackID, Boolean.FALSE);
        }
    }

    public void setPrerenderLimit(JSONObject json, String callbackID) {
        try {
            TJPlacementManager.setPreRenderedPlacementLimit(json.getInt(TJAdUnitConstants.String.TJC_PLACEMENT_PRE_RENDERED_LIMIT));
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to set Tapjoy placement pre-render limit. Invalid parameters.");
            invokeJSCallback(callbackID, Boolean.FALSE);
        }
    }

    public void setEventPreloadLimit(JSONObject json, String callbackID) {
        if (TapjoyCache.getInstance() != null) {
            try {
                TJPlacementManager.setCachedPlacementLimit(json.getInt(TJAdUnitConstants.String.TJC_PLACEMENT_CACHE_LIMIT));
                invokeJSCallback(callbackID, Boolean.TRUE);
                return;
            } catch (Exception e) {
                TapjoyLog.w("TJAdUnitJSBridge", "Unable to set Tapjoy cache's event preload limit. Invalid parameters.");
                invokeJSCallback(callbackID, Boolean.FALSE);
                return;
            }
        }
        invokeJSCallback(callbackID, Boolean.FALSE);
    }

    public void removeAssetFromCache(JSONObject json, String callbackID) {
        try {
            String assetURL = json.getString("url");
            if (TapjoyCache.getInstance() != null) {
                invokeJSCallback(callbackID, Boolean.valueOf(TapjoyCache.getInstance().removeAssetFromCache(assetURL)));
            } else {
                invokeJSCallback(callbackID, Boolean.FALSE);
            }
        } catch (Exception e) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to cache video. Invalid parameters.");
            invokeJSCallback(callbackID, Boolean.FALSE);
        }
    }

    public void cacheAsset(JSONObject json, String callbackID) {
        String string = "";
        Long lValueOf = 0L;
        try {
            String assetURL = json.getString("url");
            try {
                string = json.getString(TapjoyConstants.TJC_PLACEMENT_OFFER_ID);
            } catch (Exception e) {
            }
            try {
                lValueOf = Long.valueOf(json.getLong(TapjoyConstants.TJC_TIME_TO_LIVE));
            } catch (Exception e2) {
            }
            if (TapjoyCache.getInstance() != null) {
                invokeJSCallback(callbackID, TapjoyCache.getInstance().cacheAssetFromURL(assetURL, string, lValueOf.longValue()));
            } else {
                invokeJSCallback(callbackID, Boolean.FALSE);
            }
        } catch (Exception e3) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to cache video. Invalid parameters.");
            invokeJSCallback(callbackID, Boolean.FALSE);
        }
    }

    public void cachePathForURL(JSONObject json, String callbackID) {
        try {
            String url = json.getString("url");
            if (TapjoyCache.getInstance() != null) {
                invokeJSCallback(callbackID, TapjoyCache.getInstance().getPathOfCachedURL(url));
            } else {
                invokeJSCallback(callbackID, "");
            }
        } catch (Exception e) {
            invokeJSCallback(callbackID, "");
        }
    }

    public void getCachedAssets(JSONObject json, String callbackID) {
        if (TapjoyCache.getInstance() != null) {
            invokeJSCallback(callbackID, TapjoyCache.getInstance().cachedAssetsToJSON());
        } else {
            invokeJSCallback(callbackID, "");
        }
    }

    public void contentReady(JSONObject json, String callbackID) {
        if (this.f != null) {
            this.f.fireContentReady();
            invokeJSCallback(callbackID, true);
        } else {
            invokeJSCallback(callbackID, false);
        }
    }

    public void setOrientation(JSONObject json, String callbackID) {
        int i;
        if (this.f == null) {
            TapjoyLog.d("TJAdUnitJSBridge", "No ad unit provided");
            invokeJSCallback(callbackID, false);
            return;
        }
        try {
            String string = json.getString("orientation");
            if (string.equals("landscape") || string.equals(TJAdUnitConstants.String.LANDSCAPE_LEFT)) {
                i = 0;
            } else {
                i = string.equals(TJAdUnitConstants.String.LANDSCAPE_RIGHT) ? 8 : 1;
            }
            this.f.setOrientation(i);
            invokeJSCallback(callbackID, true);
        } catch (Exception e) {
            invokeJSCallback(callbackID, false);
        }
    }

    public void unsetOrientation(JSONObject json, String callbackID) {
        if (this.f == null) {
            TapjoyLog.d("TJAdUnitJSBridge", "No ad unit provided");
            invokeJSCallback(callbackID, false);
        } else {
            try {
                this.f.unsetOrientation();
                invokeJSCallback(callbackID, true);
            } catch (Exception e) {
                invokeJSCallback(callbackID, false);
            }
        }
    }

    public void setBackgroundColor(JSONObject json, final String callbackID) {
        try {
            String backgroundHexColor = json.getString("backgroundColor");
            if (this.f != null) {
                this.f.setBackgroundColor(backgroundHexColor, new AdUnitAsyncTaskListner() { // from class: com.tapjoy.TJAdUnitJSBridge.10
                    @Override // com.tapjoy.TJAdUnitJSBridge.AdUnitAsyncTaskListner
                    public final void onComplete(boolean result) {
                        TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.valueOf(result));
                    }
                });
            } else {
                invokeJSCallback(callbackID, false);
            }
        } catch (Exception e) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to set background color. Invalid parameters.");
            invokeJSCallback(callbackID, false);
        }
    }

    public void setBackgroundWebViewContent(JSONObject json, final String callbackID) {
        TapjoyLog.d("TJAdUnitJSBridge", "setBackgroundWebViewContent");
        try {
            String string = json.getString(TJAdUnitConstants.String.BACKGROUND_CONTENT);
            if (this.f != null) {
                this.f.setBackgroundContent(string, new AdUnitAsyncTaskListner() { // from class: com.tapjoy.TJAdUnitJSBridge.11
                    @Override // com.tapjoy.TJAdUnitJSBridge.AdUnitAsyncTaskListner
                    public final void onComplete(boolean result) {
                        TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.valueOf(result));
                    }
                });
            } else {
                invokeJSCallback(callbackID, false);
            }
        } catch (Exception e) {
            TapjoyLog.w("TJAdUnitJSBridge", "Unable to set background content. Invalid parameters.");
            invokeJSCallback(callbackID, false);
        }
    }

    public void displayVideo(JSONObject json, final String callbackID) {
        try {
            String url = json.getString("url");
            if (url.length() > 0 && url != "") {
                this.f.loadVideoUrl(url, new AdUnitAsyncTaskListner() { // from class: com.tapjoy.TJAdUnitJSBridge.12
                    @Override // com.tapjoy.TJAdUnitJSBridge.AdUnitAsyncTaskListner
                    public final void onComplete(boolean result) {
                        TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.valueOf(result));
                    }
                });
            } else {
                invokeJSCallback(callbackID, Boolean.FALSE);
            }
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    public void playVideo(JSONObject json, String callbackID) {
        if (this.f != null) {
            invokeJSCallback(callbackID, Boolean.valueOf(this.f.playVideo()));
        }
    }

    public void pauseVideo(JSONObject json, String callbackID) {
        if (this.f != null) {
            invokeJSCallback(callbackID, Boolean.valueOf(this.f.pauseVideo()));
        }
    }

    public void clearVideo(JSONObject json, final String callbackID) {
        if (this.f != null) {
            this.f.clearVideo(new AdUnitAsyncTaskListner() { // from class: com.tapjoy.TJAdUnitJSBridge.13
                @Override // com.tapjoy.TJAdUnitJSBridge.AdUnitAsyncTaskListner
                public final void onComplete(boolean result) {
                    TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.valueOf(result));
                }
            });
        }
    }

    public void setVideoMute(JSONObject json, String callbackID) {
        try {
            this.f.a(json.getBoolean("enabled"));
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (JSONException e) {
            TapjoyLog.d("TJAdUnitJSBridge", "Failed to parse 'enabled' from json params.");
            invokeJSCallback(callbackID, Boolean.FALSE);
        }
    }

    public void log(JSONObject json, String callbackID) {
        try {
            TapjoyLog.d("TJAdUnitJSBridge", "Logging message=" + json.getString("message"));
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    public void openApp(JSONObject json, String callbackID) {
        try {
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.d, this.d.getPackageManager().getLaunchIntentForPackage(json.getString(TJAdUnitConstants.String.BUNDLE)));
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    @TargetApi(19)
    public void nativeEval(final JSONObject json, final String callbackID) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.14
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (Build.VERSION.SDK_INT >= 19) {
                        TJAdUnitJSBridge.this.g.evaluateJavascript(json.getString(TJAdUnitConstants.String.COMMAND), null);
                    } else {
                        TapJoyNetworkBridge.webviewLoadUrl(TJAdUnitJSBridge.this.g, "javascript:" + json.getString(TJAdUnitConstants.String.COMMAND));
                    }
                    TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.TRUE);
                } catch (Exception e) {
                    TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.FALSE);
                }
            }
        });
    }

    public void present(JSONObject json, String callbackID) {
        try {
            Boolean.valueOf(false);
            boolean zValueOf = false;
            Boolean boolValueOf = Boolean.valueOf(json.getString(TJAdUnitConstants.String.VISIBLE));
            try {
                zValueOf = Boolean.valueOf(json.getString("transparent"));
            } catch (Exception e) {
            }
            try {
                this.customClose = Boolean.valueOf(json.getString(TJAdUnitConstants.String.CUSTOM_CLOSE)).booleanValue();
            } catch (Exception e2) {
            }
            TapJoyThreadBridge.asyncTaskExecute(new a(this.g), boolValueOf, zValueOf);
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e3) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e3.printStackTrace();
        }
    }

    public void triggerEvent(JSONObject json, String callbackID) {
        if (this.f != null) {
            try {
                String string = json.getString("eventName");
                if (string.equals("start")) {
                    this.f.fireOnVideoStart();
                } else if (string.equals("complete")) {
                    this.f.fireOnVideoComplete();
                } else if (string.equals("error")) {
                    this.f.fireOnVideoError("Error while trying to play video.");
                }
            } catch (Exception e) {
                TapjoyLog.w("TJAdUnitJSBridge", "Unable to triggerEvent. No event name.");
            }
        }
    }

    public void invokeJSAdunitMethod(String methodName, Object... args) {
        this.b.callback(new ArrayList(Arrays.asList(args)), methodName, (String) null);
    }

    public void invokeJSAdunitMethod(String methodName, Map map) {
        this.b.callback(map, methodName, (String) null);
    }

    public void invokeJSCallback(String callbackID, Object... argArray) {
        if (ct.c(callbackID)) {
            TapjoyLog.d("TJAdUnitJSBridge", "invokeJSCallback -- no callbackID provided");
        } else {
            this.b.callback(new ArrayList(Arrays.asList(argArray)), "", callbackID);
        }
    }

    public void invokeJSCallback(String callbackID, Map map) {
        this.b.callback(map, "", callbackID);
    }

    public void flushBacklogMessageQueue() {
        while (true) {
            Pair pair = (Pair) this.a.poll();
            if (pair != null) {
                onDispatchMethod((String) pair.first, (JSONObject) pair.second);
            } else {
                return;
            }
        }
    }

    public void flushMessageQueue() {
        this.b.flushMessageQueue();
    }

    public void setAllowRedirect(JSONObject json, String callbackID) {
        boolean z;
        try {
            z = json.getBoolean("enabled");
        } catch (Exception e) {
            z = true;
        }
        this.allowRedirect = z;
        invokeJSCallback(callbackID, Boolean.TRUE);
    }

    public void setAdUnitActivity(TJAdUnitActivity activity) {
        this.e = activity;
    }

    public void setSpinnerVisible(JSONObject json, String callbackID) {
        try {
            boolean visible = json.getBoolean(TJAdUnitConstants.String.VISIBLE);
            String title = json.optString("title");
            String message = json.optString("message");
            TJAdUnitActivity tJAdUnitActivity = this.e;
            if (tJAdUnitActivity != null) {
                if (visible) {
                    this.i = ProgressDialog.show(tJAdUnitActivity, title, message);
                } else if (this.i != null) {
                    this.i.dismiss();
                }
                invokeJSCallback(callbackID, Boolean.TRUE);
                return;
            }
            TapjoyLog.d("TJAdUnitJSBridge", "Cannot setSpinnerVisible -- TJAdUnitActivity is null");
            invokeJSCallback(callbackID, Boolean.FALSE);
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            e.printStackTrace();
        }
    }

    public void setCloseButtonVisible(JSONObject json, String callbackID) {
        try {
            final boolean z = json.getBoolean(TJAdUnitConstants.String.VISIBLE);
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.15
                @Override // java.lang.Runnable
                public final void run() {
                    TJAdUnitActivity tJAdUnitActivity = TJAdUnitJSBridge.this.e;
                    if (tJAdUnitActivity != null) {
                        tJAdUnitActivity.setCloseButtonVisibility(z);
                    } else {
                        TapjoyLog.d("TJAdUnitJSBridge", "Cannot setCloseButtonVisible -- TJAdUnitActivity is null");
                    }
                }
            });
            invokeJSCallback(callbackID, true);
        } catch (Exception e) {
            invokeJSCallback(callbackID, false);
            e.printStackTrace();
        }
    }

    public void setCloseButtonClickable(JSONObject json, String callbackID) {
        try {
            final boolean zOptBoolean = json.optBoolean(TJAdUnitConstants.String.CLICKABLE);
            TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.2
                @Override // java.lang.Runnable
                public final void run() {
                    TJAdUnitActivity tJAdUnitActivity = TJAdUnitJSBridge.this.e;
                    if (tJAdUnitActivity != null) {
                        tJAdUnitActivity.setCloseButtonClickable(zOptBoolean);
                    } else {
                        TapjoyLog.d("TJAdUnitJSBridge", "Cannot setCloseButtonClickable -- TJAdUnitActivity is null");
                    }
                }
            });
            invokeJSCallback(callbackID, true);
        } catch (Exception e) {
            invokeJSCallback(callbackID, false);
            e.printStackTrace();
        }
    }

    public void shouldClose(JSONObject json, String callbackID) {
        TJAdUnitActivity tJAdUnitActivity = this.e;
        try {
            Boolean.valueOf(false);
            if (Boolean.valueOf(json.getString("close")).booleanValue() && tJAdUnitActivity != null) {
                tJAdUnitActivity.finish();
            }
            invokeJSCallback(callbackID, Boolean.TRUE);
        } catch (Exception e) {
            invokeJSCallback(callbackID, Boolean.FALSE);
            if (tJAdUnitActivity != null) {
                tJAdUnitActivity.finish();
            }
            e.printStackTrace();
        }
        this.closeRequested = false;
    }

    public void setLoggingLevel(JSONObject json, String callbackID) {
        try {
            TapjoyAppSettings.getInstance().saveLoggingLevel(String.valueOf(json.getString(TJAdUnitConstants.String.LOGGING_LEVEL)));
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "setLoggingLevel exception " + e.getLocalizedMessage());
            invokeJSCallback(callbackID, false);
            e.printStackTrace();
        }
    }

    public void clearLoggingLevel(JSONObject json, String callbackID) {
        TapjoyAppSettings.getInstance().clearLoggingLevel();
    }

    public void attachVolumeListener(JSONObject json, String callbackID) {
        try {
            boolean z = json.getBoolean(TJAdUnitConstants.String.ATTACH);
            int iOptInt = json.optInt("interval", 500);
            if (iOptInt > 0) {
                this.f.attachVolumeListener(z, iOptInt);
                invokeJSCallback(callbackID, true);
            } else {
                TapjoyLog.d("TJAdUnitJSBridge", "Invalid `interval` value passed to attachVolumeListener(): interval=" + iOptInt);
                invokeJSCallback(callbackID, false);
            }
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "attachVolumeListener exception " + e.toString());
            invokeJSCallback(callbackID, false);
            e.printStackTrace();
        }
    }

    public void initMoatVideoTracker(JSONObject json, String callbackID) {
        TJAdUnitActivity tJAdUnitActivity = this.e;
        if (tJAdUnitActivity == null) {
            TapjoyLog.d("TJAdUnitJSBridge", "Error from initMoatVideoTracker -- TJAdUnitActivity is null");
            invokeJSCallback(callbackID, false);
            return;
        }
        try {
            this.l = (ReactiveVideoTracker) safedk_MoatFactory_createCustomTracker_8b8a69afb7a41a1fc4f9f45ff2712ffd(safedk_MoatFactory_create_329895e45ba7cb33fb5525f9bfea24c1(tJAdUnitActivity), safedk_ReactiveVideoTrackerPlugin_init_c71245cb42275f45df0f1c0d48247068(json.getString(TJAdUnitConstants.String.PARTNER_CODE)));
            if (this.m == null) {
                TapjoyLog.d("TJAdUnitJSBridge", "Initializing MOAT tracking events map");
                this.m = new HashMap();
                this.m.put("firstQuartile", safedk_getSField_MoatAdEventType_AD_EVT_FIRST_QUARTILE_7dceafba095943c5dfc8621c0a3c7e74());
                this.m.put("midpoint", safedk_getSField_MoatAdEventType_AD_EVT_MID_POINT_9acaf9d0009ad47a2bece048d32affe9());
                this.m.put("thirdQuartile", safedk_getSField_MoatAdEventType_AD_EVT_THIRD_QUARTILE_eb94dbdcba152dd73f51234d3e7b04c6());
                this.m.put("complete", safedk_getSField_MoatAdEventType_AD_EVT_COMPLETE_43c58faf9424e0d253137f244ba40919());
                this.m.put("paused", safedk_getSField_MoatAdEventType_AD_EVT_PAUSED_2cd7a61634203ebfb0cee8946c040cd7());
                this.m.put("playing", safedk_getSField_MoatAdEventType_AD_EVT_PLAYING_02de1f9369ee8ac4e5d6567857f3c847());
                this.m.put("start", safedk_getSField_MoatAdEventType_AD_EVT_START_713691af060dc0dc5cefb4b636f86541());
                this.m.put("stopped", safedk_getSField_MoatAdEventType_AD_EVT_STOPPED_e1d94097ce8048fbe56b08ea45e11273());
                this.m.put(TJAdUnitConstants.String.VIDEO_SKIPPED, safedk_getSField_MoatAdEventType_AD_EVT_SKIPPED_3f7db210e495d430268f1bd0d6ecdcb9());
                this.m.put(TJAdUnitConstants.String.VOLUME_CHANGED, safedk_getSField_MoatAdEventType_AD_EVT_VOLUME_CHANGE_11359f9c92dca64374f88c2d2b9997fd());
                this.m.put(TJAdUnitConstants.String.ENTER_FULL_SCREEN, safedk_getSField_MoatAdEventType_AD_EVT_ENTER_FULLSCREEN_a2b9a94c0efc11a61b20ad488e160f68());
                this.m.put(TJAdUnitConstants.String.EXIT_FULL_SCREEN, safedk_getSField_MoatAdEventType_AD_EVT_EXIT_FULLSCREEN_7acc632480baa7f68b87b7451da4a98a());
            }
            this.n = new Handler(Looper.getMainLooper());
            invokeJSCallback(callbackID, true);
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "initMoatVideoTracker exception " + e.toString());
            invokeJSCallback(callbackID, false);
        }
    }

    public void startMoatVideoTracker(JSONObject json, final String callbackID) {
        try {
            final Integer numValueOf = Integer.valueOf(json.getInt(TJAdUnitConstants.String.VIDEO_LENGTH));
            final HashMap map = new HashMap();
            JSONObject jSONObject = json.getJSONObject(TJAdUnitConstants.String.AD_IDS);
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
            }
            this.n.post(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.3
                public static boolean safedk_ReactiveVideoTracker_trackVideoAd_48d177ec67b0c2a6a9eddf0d9dddbe4b(ReactiveVideoTracker p0, Map p1, Integer p2, View p3) {
                    Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/tjy/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
                    if (!DexBridge.isSDKEnabled("com.moat.analytics")) {
                        return false;
                    }
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
                    boolean zTrackVideoAd = p0.trackVideoAd(p1, p2, p3);
                    startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/ReactiveVideoTracker;->trackVideoAd(Ljava/util/Map;Ljava/lang/Integer;Landroid/view/View;)Z");
                    return zTrackVideoAd;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.valueOf(TJAdUnitJSBridge.this.l != null ? safedk_ReactiveVideoTracker_trackVideoAd_48d177ec67b0c2a6a9eddf0d9dddbe4b(TJAdUnitJSBridge.this.l, map, numValueOf, TJAdUnitJSBridge.this.g) : false));
                }
            });
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "startMoatVideoTracker exception " + e.toString());
            invokeJSCallback(callbackID, false);
        }
    }

    public void triggerMoatVideoEvent(JSONObject json, String callbackID) {
        try {
            Integer numValueOf = Integer.valueOf(json.getInt(TJAdUnitConstants.String.CURRENT_VIDEO_TIME));
            String string = json.getString("eventName");
            MoatAdEventType moatAdEventType = null;
            if (this.m != null) {
                moatAdEventType = (MoatAdEventType) this.m.get(string);
            }
            if (moatAdEventType == null) {
                TapjoyLog.d("TJAdUnitJSBridge", "eventName:" + string + " has no matching MOAT event");
                invokeJSCallback(callbackID, false);
            } else {
                TapjoyLog.d("TJAdUnitJSBridge", "Sending MOAT event: " + moatAdEventType);
                final MoatAdEvent moatAdEventSafedk_MoatAdEvent_init_eb245f36bc643f8321c8291ce3aa2b5b = safedk_MoatAdEvent_init_eb245f36bc643f8321c8291ce3aa2b5b(moatAdEventType, numValueOf);
                this.n.post(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.4
                    public static void safedk_ReactiveVideoTracker_dispatchEvent_2cbc8fe374bcba804ed983800bb7b345(ReactiveVideoTracker p0, MoatAdEvent p1) {
                        Logger.d("MoatAnalytics|SafeDK: Call> Lcom/moat/analytics/mobile/tjy/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/tjy/MoatAdEvent;)V");
                        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/tjy/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/tjy/MoatAdEvent;)V");
                            p0.dispatchEvent(p1);
                            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/tjy/ReactiveVideoTracker;->dispatchEvent(Lcom/moat/analytics/mobile/tjy/MoatAdEvent;)V");
                        }
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (TJAdUnitJSBridge.this.l != null) {
                            safedk_ReactiveVideoTracker_dispatchEvent_2cbc8fe374bcba804ed983800bb7b345(TJAdUnitJSBridge.this.l, moatAdEventSafedk_MoatAdEvent_init_eb245f36bc643f8321c8291ce3aa2b5b);
                        }
                    }
                });
                invokeJSCallback(callbackID, true);
            }
        } catch (Exception e) {
            TapjoyLog.d("TJAdUnitJSBridge", "triggerMoatVideoEvent exception " + e.toString());
            invokeJSCallback(callbackID, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
    
        invokeJSCallback(r8, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startUsageTrackingEvent(org.json.JSONObject r7, java.lang.String r8) {
        /*
            r6 = this;
            r5 = 1
            r4 = 0
            java.lang.String r0 = "name"
            java.lang.String r0 = r7.getString(r0)     // Catch: org.json.JSONException -> L3c
            boolean r1 = r0.isEmpty()     // Catch: org.json.JSONException -> L3c
            if (r1 == 0) goto L24
            java.lang.String r0 = "TJAdUnitJSBridge"
            java.lang.String r1 = "Empty name for startUsageTrackingEvent"
            com.tapjoy.TapjoyLog.d(r0, r1)     // Catch: org.json.JSONException -> L3c
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: org.json.JSONException -> L3c
            r1 = 0
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: org.json.JSONException -> L3c
            r0[r1] = r2     // Catch: org.json.JSONException -> L3c
            r6.invokeJSCallback(r8, r0)     // Catch: org.json.JSONException -> L3c
        L23:
            return
        L24:
            com.tapjoy.TJAdUnit r1 = r6.f     // Catch: org.json.JSONException -> L3c
            if (r1 == 0) goto L51
            com.tapjoy.TJAdUnit r1 = r6.f     // Catch: org.json.JSONException -> L3c
            r1.startAdContentTracking(r0, r7)     // Catch: org.json.JSONException -> L3c
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: org.json.JSONException -> L3c
            r1 = 0
            r2 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: org.json.JSONException -> L3c
            r0[r1] = r2     // Catch: org.json.JSONException -> L3c
            r6.invokeJSCallback(r8, r0)     // Catch: org.json.JSONException -> L3c
            goto L23
        L3c:
            r0 = move-exception
            java.lang.String r1 = "TJAdUnitJSBridge"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to startUsageTrackingEvent. Invalid parameters: "
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            com.tapjoy.TapjoyLog.w(r1, r0)
        L51:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            r0[r4] = r1
            r6.invokeJSCallback(r8, r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJAdUnitJSBridge.startUsageTrackingEvent(org.json.JSONObject, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
    
        invokeJSCallback(r8, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void endUsageTrackingEvent(org.json.JSONObject r7, java.lang.String r8) {
        /*
            r6 = this;
            r5 = 1
            r4 = 0
            java.lang.String r0 = "name"
            java.lang.String r0 = r7.getString(r0)     // Catch: org.json.JSONException -> L3c
            boolean r1 = r0.isEmpty()     // Catch: org.json.JSONException -> L3c
            if (r1 == 0) goto L24
            java.lang.String r0 = "TJAdUnitJSBridge"
            java.lang.String r1 = "Empty name for endUsageTrackingEvent"
            com.tapjoy.TapjoyLog.d(r0, r1)     // Catch: org.json.JSONException -> L3c
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: org.json.JSONException -> L3c
            r1 = 0
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: org.json.JSONException -> L3c
            r0[r1] = r2     // Catch: org.json.JSONException -> L3c
            r6.invokeJSCallback(r8, r0)     // Catch: org.json.JSONException -> L3c
        L23:
            return
        L24:
            com.tapjoy.TJAdUnit r1 = r6.f     // Catch: org.json.JSONException -> L3c
            if (r1 == 0) goto L51
            com.tapjoy.TJAdUnit r1 = r6.f     // Catch: org.json.JSONException -> L3c
            r1.endAdContentTracking(r0, r7)     // Catch: org.json.JSONException -> L3c
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: org.json.JSONException -> L3c
            r1 = 0
            r2 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: org.json.JSONException -> L3c
            r0[r1] = r2     // Catch: org.json.JSONException -> L3c
            r6.invokeJSCallback(r8, r0)     // Catch: org.json.JSONException -> L3c
            goto L23
        L3c:
            r0 = move-exception
            java.lang.String r1 = "TJAdUnitJSBridge"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to endUsageTrackingEvent. Invalid parameters: "
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            com.tapjoy.TapjoyLog.w(r1, r0)
        L51:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            r0[r4] = r1
            r6.invokeJSCallback(r8, r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJAdUnitJSBridge.endUsageTrackingEvent(org.json.JSONObject, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0023, code lost:
    
        invokeJSCallback(r8, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendUsageTrackingEvent(org.json.JSONObject r7, java.lang.String r8) {
        /*
            r6 = this;
            r5 = 1
            r4 = 0
            java.lang.String r0 = "name"
            java.lang.String r0 = r7.getString(r0)     // Catch: org.json.JSONException -> L3c
            boolean r1 = r0.isEmpty()     // Catch: org.json.JSONException -> L3c
            if (r1 == 0) goto L24
            java.lang.String r0 = "TJAdUnitJSBridge"
            java.lang.String r1 = "Empty name for sendUsageTrackingEvent"
            com.tapjoy.TapjoyLog.d(r0, r1)     // Catch: org.json.JSONException -> L3c
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: org.json.JSONException -> L3c
            r1 = 0
            r2 = 0
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: org.json.JSONException -> L3c
            r0[r1] = r2     // Catch: org.json.JSONException -> L3c
            r6.invokeJSCallback(r8, r0)     // Catch: org.json.JSONException -> L3c
        L23:
            return
        L24:
            com.tapjoy.TJAdUnit r1 = r6.f     // Catch: org.json.JSONException -> L3c
            if (r1 == 0) goto L51
            com.tapjoy.TJAdUnit r1 = r6.f     // Catch: org.json.JSONException -> L3c
            r1.sendAdContentTracking(r0, r7)     // Catch: org.json.JSONException -> L3c
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: org.json.JSONException -> L3c
            r1 = 0
            r2 = 1
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: org.json.JSONException -> L3c
            r0[r1] = r2     // Catch: org.json.JSONException -> L3c
            r6.invokeJSCallback(r8, r0)     // Catch: org.json.JSONException -> L3c
            goto L23
        L3c:
            r0 = move-exception
            java.lang.String r1 = "TJAdUnitJSBridge"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Unable to sendUsageTrackingEvent. Invalid parameters: "
            r2.<init>(r3)
            java.lang.StringBuilder r0 = r2.append(r0)
            java.lang.String r0 = r0.toString()
            com.tapjoy.TapjoyLog.w(r1, r0)
        L51:
            java.lang.Object[] r0 = new java.lang.Object[r5]
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r4)
            r0[r4] = r1
            r6.invokeJSCallback(r8, r0)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.TJAdUnitJSBridge.sendUsageTrackingEvent(org.json.JSONObject, java.lang.String):void");
    }

    public void hasSplitView(JSONObject json, final String callbackID) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.5
            @Override // java.lang.Runnable
            public final void run() {
                if (TJAdUnitJSBridge.this.h != null) {
                    TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.TRUE);
                } else {
                    TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.FALSE);
                }
            }
        });
    }

    public void dismissSplitView(JSONObject json, final String callbackID) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.6
            @Override // java.lang.Runnable
            public final void run() {
                if (TJAdUnitJSBridge.this.h != null) {
                    if (callbackID != null) {
                        TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.TRUE);
                    }
                    if (TJAdUnitJSBridge.this.splitWebViewCallbackID != null) {
                        TJAdUnitJSBridge.this.invokeJSCallback(TJAdUnitJSBridge.this.splitWebViewCallbackID, Boolean.TRUE);
                        TJAdUnitJSBridge.this.splitWebViewCallbackID = null;
                    }
                    ((ViewGroup) TJAdUnitJSBridge.this.h.getParent()).removeView(TJAdUnitJSBridge.this.h);
                    TJAdUnitJSBridge.this.h = null;
                    return;
                }
                if (callbackID != null) {
                    TJAdUnitJSBridge.this.invokeJSCallback(callbackID, Boolean.FALSE);
                }
            }
        });
    }

    public void getSplitViewURL(JSONObject json, final String callbackID) {
        TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.7
            @Override // java.lang.Runnable
            public final void run() {
                if (TJAdUnitJSBridge.this.h != null) {
                    TJAdUnitJSBridge.this.invokeJSCallback(callbackID, TJAdUnitJSBridge.this.h.getLastUrl());
                } else {
                    TJAdUnitJSBridge.this.invokeJSCallback(callbackID, JSONObject.NULL);
                }
            }
        });
    }

    public void setEnabled(boolean toggle) {
        this.k = toggle;
        if (this.k) {
            flushBacklogMessageQueue();
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @TargetApi(11)
    class a extends AsyncTask {
        WebView a;

        @Override // android.os.AsyncTask
        protected final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
            return (Boolean[]) objArr;
        }

        @Override // android.os.AsyncTask
        protected final /* synthetic */ void onPostExecute(Object obj) {
            Boolean[] boolArr = (Boolean[]) obj;
            final boolean zBooleanValue = boolArr[0].booleanValue();
            final boolean zBooleanValue2 = boolArr[1].booleanValue();
            if (TJAdUnitJSBridge.this.d instanceof Activity) {
                TapjoyUtil.runOnMainThread(new Runnable() { // from class: com.tapjoy.TJAdUnitJSBridge.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (zBooleanValue) {
                            a.this.a.setVisibility(0);
                            if (zBooleanValue2) {
                                if (a.this.a.getParent() instanceof RelativeLayout) {
                                    ((RelativeLayout) a.this.a.getParent()).getBackground().setAlpha(0);
                                    ((RelativeLayout) a.this.a.getParent()).setBackgroundColor(0);
                                }
                                if (Build.VERSION.SDK_INT >= 11) {
                                    a.this.a.setLayerType(1, null);
                                    return;
                                }
                                return;
                            }
                            if (a.this.a.getParent() instanceof RelativeLayout) {
                                ((RelativeLayout) a.this.a.getParent()).getBackground().setAlpha(255);
                                ((RelativeLayout) a.this.a.getParent()).setBackgroundColor(-1);
                            }
                            if (Build.VERSION.SDK_INT >= 11) {
                                a.this.a.setLayerType(0, null);
                                return;
                            }
                            return;
                        }
                        a.this.a.setVisibility(4);
                        if (a.this.a.getParent() instanceof RelativeLayout) {
                            ((RelativeLayout) a.this.a.getParent()).getBackground().setAlpha(0);
                            ((RelativeLayout) a.this.a.getParent()).setBackgroundColor(0);
                        }
                    }
                });
            } else {
                TapjoyLog.e("TJAdUnitJSBridge", "Unable to present offerwall. No Activity context provided.");
            }
        }

        public a(WebView webView) {
            this.a = webView;
        }
    }

    public void onVideoReady(int videoDuration, int videoWidth, int videoHeight) {
        HashMap map = new HashMap();
        map.put(TJAdUnitConstants.String.VIDEO_EVENT_NAME, TJAdUnitConstants.String.VIDEO_READY_EVENT);
        map.put(TJAdUnitConstants.String.VIDEO_DURATION, Integer.valueOf(videoDuration));
        map.put(TJAdUnitConstants.String.VIDEO_WIDTH, Integer.valueOf(videoWidth));
        map.put(TJAdUnitConstants.String.VIDEO_HEIGHT, Integer.valueOf(videoHeight));
        invokeJSAdunitMethod(TJAdUnitConstants.String.VIDEO_EVENT, map);
    }

    public void onVideoStarted(int currentTime) {
        HashMap map = new HashMap();
        map.put(TJAdUnitConstants.String.VIDEO_EVENT_NAME, TJAdUnitConstants.String.VIDEO_START_EVENT);
        map.put(TJAdUnitConstants.String.VIDEO_CURRENT_TIME, Integer.valueOf(currentTime));
        invokeJSAdunitMethod(TJAdUnitConstants.String.VIDEO_EVENT, map);
    }

    public void onVideoProgress(int currentTime) {
        HashMap map = new HashMap();
        map.put(TJAdUnitConstants.String.VIDEO_EVENT_NAME, TJAdUnitConstants.String.VIDEO_PROGRESS_EVENT);
        map.put(TJAdUnitConstants.String.VIDEO_CURRENT_TIME, Integer.valueOf(currentTime));
        invokeJSAdunitMethod(TJAdUnitConstants.String.VIDEO_EVENT, map);
    }

    public void onVideoPaused(int currentTime) {
        HashMap map = new HashMap();
        map.put(TJAdUnitConstants.String.VIDEO_EVENT_NAME, TJAdUnitConstants.String.VIDEO_PAUSE_EVENT);
        map.put(TJAdUnitConstants.String.VIDEO_CURRENT_TIME, Integer.valueOf(currentTime));
        invokeJSAdunitMethod(TJAdUnitConstants.String.VIDEO_EVENT, map);
    }

    public void onVideoCompletion() {
        HashMap map = new HashMap();
        map.put(TJAdUnitConstants.String.VIDEO_EVENT_NAME, TJAdUnitConstants.String.VIDEO_COMPLETE_EVENT);
        invokeJSAdunitMethod(TJAdUnitConstants.String.VIDEO_EVENT, map);
    }

    public void onVideoInfo(String infoMessage) {
        HashMap map = new HashMap();
        map.put(TJAdUnitConstants.String.VIDEO_EVENT_NAME, TJAdUnitConstants.String.VIDEO_INFO_EVENT);
        map.put(TJAdUnitConstants.String.VIDEO_INFO, infoMessage);
        invokeJSAdunitMethod(TJAdUnitConstants.String.VIDEO_EVENT, map);
    }

    public void onVideoError(String errorMessage) {
        HashMap map = new HashMap();
        map.put(TJAdUnitConstants.String.VIDEO_EVENT_NAME, TJAdUnitConstants.String.VIDEO_ERROR_EVENT);
        map.put("error", errorMessage);
        invokeJSAdunitMethod(TJAdUnitConstants.String.VIDEO_EVENT, map);
    }
}
