package com.ironsource.sdk.controller;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.MutableContextWrapper;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.ironsource.environment.ApplicationContext;
import com.ironsource.environment.ConnectivityService;
import com.ironsource.environment.DeviceStatus;
import com.ironsource.environment.LocationService;
import com.ironsource.environment.UrlHandler;
import com.ironsource.sdk.constants.Constants;
import com.ironsource.sdk.constants.LocationConst;
import com.ironsource.sdk.data.AdUnitsReady;
import com.ironsource.sdk.data.AdUnitsState;
import com.ironsource.sdk.data.DemandSource;
import com.ironsource.sdk.data.ProductParameters;
import com.ironsource.sdk.data.SSABCParameters;
import com.ironsource.sdk.data.SSAEnums;
import com.ironsource.sdk.data.SSAFile;
import com.ironsource.sdk.data.SSAObj;
import com.ironsource.sdk.listeners.OnGenericFunctionListener;
import com.ironsource.sdk.listeners.OnOfferWallListener;
import com.ironsource.sdk.listeners.OnWebViewChangeListener;
import com.ironsource.sdk.listeners.internals.DSAdProductListener;
import com.ironsource.sdk.listeners.internals.DSInterstitialListener;
import com.ironsource.sdk.listeners.internals.DSRewardedVideoListener;
import com.ironsource.sdk.precache.DownloadManager;
import com.ironsource.sdk.utils.DeviceProperties;
import com.ironsource.sdk.utils.IronSourceAsyncHttpRequestTask;
import com.ironsource.sdk.utils.IronSourceSharedPrefHelper;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.analytics.brandsafety.creatives.b.c;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.ironSourceCameraBridge;
import com.safedk.android.internal.partials.ironSourceFilesBridge;
import com.safedk.android.internal.partials.ironSourceNetworkBridge;
import com.safedk.android.internal.partials.ironSourceThreadBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class IronSourceWebView extends WebView implements DownloadManager.OnPreCacheCompletion, DownloadListener {
    public static String APP_IDS;
    public static int DISPLAY_WEB_VIEW_INTENT;
    public static String EXTERNAL_URL;
    public static String IS_INSTALLED;
    public static String IS_STORE;
    public static String IS_STORE_CLOSE;
    private static String JSON_KEY_FAIL;
    private static String JSON_KEY_SUCCESS;
    public static int OPEN_URL_INTENT;
    public static String REQUEST_ID;
    public static String RESULT;
    public static String SECONDARY_WEB_VIEW;
    public static String WEBVIEW_TYPE;
    public static int mDebugMode;
    private final String GENERIC_MESSAGE;
    private String PUB_TAG;
    private String TAG;
    private DownloadManager downloadManager;
    private Boolean isKitkatAndAbove;
    private boolean isRemoveCloseEventHandler;
    private String mCacheDirectory;
    private OnWebViewChangeListener mChangeListener;
    private CountDownTimer mCloseEventTimer;
    private BroadcastReceiver mConnectionReceiver;
    private ArrayList<String> mControllerCommandsQueue;
    private String mControllerKeyPressed;
    private FrameLayout mControllerLayout;
    private SSAEnums.ControllerState mControllerState;
    Context mCurrentActivityContext;
    private View mCustomView;
    private WebChromeClient.CustomViewCallback mCustomViewCallback;
    private FrameLayout mCustomViewContainer;
    private DSInterstitialListener mDSInterstitialListener;
    private DSRewardedVideoListener mDSRewardedVideoListener;
    private DemandSourceManager mDemandSourceManager;
    private boolean mGlobalControllerTimeFinish;
    private CountDownTimer mGlobalControllerTimer;
    private int mHiddenForceCloseHeight;
    private String mHiddenForceCloseLocation;
    private int mHiddenForceCloseWidth;
    private String mISAppKey;
    private String mISUserId;
    private boolean mIsActivityThemeTranslucent;
    private boolean mIsImmersive;
    private CountDownTimer mLoadControllerTimer;
    private MOATJSAdapter mMoatJsAdapter;
    private String mOWAppKey;
    private String mOWCreditsAppKey;
    private boolean mOWCreditsMiss;
    private String mOWCreditsUserId;
    private Map<String, String> mOWExtraParameters;
    private String mOWUserId;
    private boolean mOWmiss;
    private OnGenericFunctionListener mOnGenericFunctionListener;
    private OnOfferWallListener mOnOfferWallListener;
    private String mOrientationState;
    private PermissionsJSAdapter mPermissionsJsAdapter;
    private ProductParametersCollection mProductParametersCollection;
    private String mRVAppKey;
    private String mRVUserId;
    private String mRequestParameters;
    private AdUnitsState mSavedState;
    private Object mSavedStateLocker;
    private State mState;
    Handler mUiHandler;
    private Uri mUri;
    private VideoEventsListener mVideoEventsListener;
    private ChromeClient mWebChromeClient;

    static {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;-><clinit>()V");
            safedk_IronSourceWebView_clinit_53aeca73d66ab02996b9a3ea77e006e3();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IronSourceWebView(Context context, DemandSourceManager demandSourceManager) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;-><init>(Landroid/content/Context;Lcom/ironsource/sdk/controller/DemandSourceManager;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, demandSourceManager, startTimeStats);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;-><init>(Landroid/content/Context;Lcom/ironsource/sdk/controller/DemandSourceManager;)V");
    }

    static /* synthetic */ String access$1000(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mCacheDirectory;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ View access$1200(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1200(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1200(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/view/View;");
        View view = x0.mCustomView;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1200(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ View access$1202(IronSourceWebView x0, View x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1202(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/view/View;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return new View(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1202(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/view/View;)Landroid/view/View;");
        View view = x0.mCustomView = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1202(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/view/View;)Landroid/view/View;");
        return view;
    }

    static /* synthetic */ FrameLayout access$1300(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/widget/FrameLayout;");
        FrameLayout frameLayout = x0.mCustomViewContainer;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/widget/FrameLayout;");
        return frameLayout;
    }

    static /* synthetic */ WebChromeClient.CustomViewCallback access$1400(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (WebChromeClient.CustomViewCallback) DexBridge.generateEmptyObject("Landroid/webkit/WebChromeClient$CustomViewCallback;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        WebChromeClient.CustomViewCallback customViewCallback = x0.mCustomViewCallback;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        return customViewCallback;
    }

    static /* synthetic */ WebChromeClient.CustomViewCallback access$1402(IronSourceWebView x0, WebChromeClient.CustomViewCallback x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1402(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/webkit/WebChromeClient$CustomViewCallback;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (WebChromeClient.CustomViewCallback) DexBridge.generateEmptyObject("Landroid/webkit/WebChromeClient$CustomViewCallback;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1402(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/webkit/WebChromeClient$CustomViewCallback;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        WebChromeClient.CustomViewCallback customViewCallback = x0.mCustomViewCallback = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1402(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/webkit/WebChromeClient$CustomViewCallback;)Landroid/webkit/WebChromeClient$CustomViewCallback;");
        return customViewCallback;
    }

    static /* synthetic */ SSAEnums.ControllerState access$1500(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1500(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/data/SSAEnums$ControllerState;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (SSAEnums.ControllerState) DexBridge.generateEmptyObject("Lcom/ironsource/sdk/data/SSAEnums$ControllerState;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1500(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/data/SSAEnums$ControllerState;");
        SSAEnums.ControllerState controllerState = x0.mControllerState;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1500(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/data/SSAEnums$ControllerState;");
        return controllerState;
    }

    static /* synthetic */ SSAEnums.ControllerState access$1502(IronSourceWebView x0, SSAEnums.ControllerState x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1502(Lcom/ironsource/sdk/controller/IronSourceWebView;Lcom/ironsource/sdk/data/SSAEnums$ControllerState;)Lcom/ironsource/sdk/data/SSAEnums$ControllerState;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (SSAEnums.ControllerState) DexBridge.generateEmptyObject("Lcom/ironsource/sdk/data/SSAEnums$ControllerState;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1502(Lcom/ironsource/sdk/controller/IronSourceWebView;Lcom/ironsource/sdk/data/SSAEnums$ControllerState;)Lcom/ironsource/sdk/data/SSAEnums$ControllerState;");
        SSAEnums.ControllerState controllerState = x0.mControllerState = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1502(Lcom/ironsource/sdk/controller/IronSourceWebView;Lcom/ironsource/sdk/data/SSAEnums$ControllerState;)Lcom/ironsource/sdk/data/SSAEnums$ControllerState;");
        return controllerState;
    }

    static /* synthetic */ CountDownTimer access$1600(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/os/CountDownTimer;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (CountDownTimer) DexBridge.generateEmptyObject("Landroid/os/CountDownTimer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/os/CountDownTimer;");
        CountDownTimer countDownTimer = x0.mGlobalControllerTimer;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/os/CountDownTimer;");
        return countDownTimer;
    }

    static /* synthetic */ CountDownTimer access$1700(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/os/CountDownTimer;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (CountDownTimer) DexBridge.generateEmptyObject("Landroid/os/CountDownTimer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/os/CountDownTimer;");
        CountDownTimer countDownTimer = x0.mLoadControllerTimer;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/os/CountDownTimer;");
        return countDownTimer;
    }

    static /* synthetic */ void access$1800(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1800(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1800(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
            x0.invokePendingCommands();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1800(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
        }
    }

    static /* synthetic */ DemandSourceManager access$1900(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1900(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/DemandSourceManager;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1900(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/DemandSourceManager;");
        DemandSourceManager demandSourceManager = x0.mDemandSourceManager;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$1900(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/DemandSourceManager;");
        return demandSourceManager;
    }

    static /* synthetic */ String access$2000(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mRVAppKey;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ String access$2100(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mRVUserId;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ DSRewardedVideoListener access$2200(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2200(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/internals/DSRewardedVideoListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2200(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/internals/DSRewardedVideoListener;");
        DSRewardedVideoListener dSRewardedVideoListener = x0.mDSRewardedVideoListener;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2200(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/internals/DSRewardedVideoListener;");
        return dSRewardedVideoListener;
    }

    static /* synthetic */ String access$2300(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mISAppKey;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ String access$2400(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mISUserId;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ DSInterstitialListener access$2500(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2500(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/internals/DSInterstitialListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2500(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/internals/DSInterstitialListener;");
        DSInterstitialListener dSInterstitialListener = x0.mDSInterstitialListener;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2500(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/internals/DSInterstitialListener;");
        return dSInterstitialListener;
    }

    static /* synthetic */ boolean access$2600(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        boolean z = x0.mOWmiss;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        return z;
    }

    static /* synthetic */ String access$2700(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mOWAppKey;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ String access$2800(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mOWUserId;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ Map access$2900(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2900(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2900(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/util/Map;");
        Map map = x0.mOWExtraParameters;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$2900(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/util/Map;");
        return map;
    }

    static /* synthetic */ String access$300(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.TAG;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ OnOfferWallListener access$3000(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/OnOfferWallListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/OnOfferWallListener;");
        OnOfferWallListener onOfferWallListener = x0.mOnOfferWallListener;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/OnOfferWallListener;");
        return onOfferWallListener;
    }

    static /* synthetic */ boolean access$3100(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        boolean z = x0.mOWCreditsMiss;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        return z;
    }

    static /* synthetic */ String access$3200(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3200(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3200(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mOWCreditsAppKey;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3200(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ String access$3300(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mOWCreditsUserId;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ AdUnitsState access$3400(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/data/AdUnitsState;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/data/AdUnitsState;");
        AdUnitsState adUnitsState = x0.mSavedState;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/data/AdUnitsState;");
        return adUnitsState;
    }

    static /* synthetic */ void access$3500(IronSourceWebView x0, SSAEnums.ProductType x1, String x2) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3500(Lcom/ironsource/sdk/controller/IronSourceWebView;Lcom/ironsource/sdk/data/SSAEnums$ProductType;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3500(Lcom/ironsource/sdk/controller/IronSourceWebView;Lcom/ironsource/sdk/data/SSAEnums$ProductType;Ljava/lang/String;)V");
            x0.sendProductErrorMessage(x1, x2);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3500(Lcom/ironsource/sdk/controller/IronSourceWebView;Lcom/ironsource/sdk/data/SSAEnums$ProductType;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ String access$3600(IronSourceWebView x0, String x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3600(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3600(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Ljava/lang/String;");
        String strExtractSuccessFunctionToCall = x0.extractSuccessFunctionToCall(x1);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3600(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Ljava/lang/String;");
        return strExtractSuccessFunctionToCall;
    }

    static /* synthetic */ String access$3700(IronSourceWebView x0, String x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3700(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3700(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Ljava/lang/String;");
        String strExtractFailFunctionToCall = x0.extractFailFunctionToCall(x1);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3700(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Ljava/lang/String;");
        return strExtractFailFunctionToCall;
    }

    static /* synthetic */ Object[] access$3800(IronSourceWebView x0, Context x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3800(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/content/Context;)[Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Object[]) DexBridge.generateEmptyObject("[Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3800(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/content/Context;)[Ljava/lang/Object;");
        Object[] deviceParams = x0.getDeviceParams(x1);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3800(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/content/Context;)[Ljava/lang/Object;");
        return deviceParams;
    }

    static /* synthetic */ String access$3900(IronSourceWebView x0, String x1, String x2, String x3, String x4) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3900(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3900(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        String strGenerateJSToInject = x0.generateJSToInject(x1, x2, x3, x4);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$3900(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        return strGenerateJSToInject;
    }

    static /* synthetic */ int access$400(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$400(Lcom/ironsource/sdk/controller/IronSourceWebView;)I");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$400(Lcom/ironsource/sdk/controller/IronSourceWebView;)I");
        int i = x0.mHiddenForceCloseWidth;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$400(Lcom/ironsource/sdk/controller/IronSourceWebView;)I");
        return i;
    }

    static /* synthetic */ void access$4000(IronSourceWebView x0, String x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4000(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4000(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)V");
            x0.injectJavascript(x1);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4000(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ int access$402(IronSourceWebView x0, int x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$402(Lcom/ironsource/sdk/controller/IronSourceWebView;I)I");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$402(Lcom/ironsource/sdk/controller/IronSourceWebView;I)I");
        int i = x0.mHiddenForceCloseWidth = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$402(Lcom/ironsource/sdk/controller/IronSourceWebView;I)I");
        return i;
    }

    static /* synthetic */ String access$4100() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4100()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4100()Ljava/lang/String;");
        String str = JSON_KEY_SUCCESS;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4100()Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ String access$4200(IronSourceWebView x0, String x1, String x2) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4200(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4200(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        String strGenerateJSToInject = x0.generateJSToInject(x1, x2);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4200(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        return strGenerateJSToInject;
    }

    static /* synthetic */ Object[] access$4300(IronSourceWebView x0, String x1, String x2) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4300(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Object[]) DexBridge.generateEmptyObject("[Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4300(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        Object[] applicationParams = x0.getApplicationParams(x1, x2);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4300(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        return applicationParams;
    }

    static /* synthetic */ Object[] access$4400(IronSourceWebView x0, String x1, String x2) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4400(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Object[]) DexBridge.generateEmptyObject("[Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4400(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        Object[] appsStatus = x0.getAppsStatus(x1, x2);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4400(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        return appsStatus;
    }

    static /* synthetic */ void access$4500(IronSourceWebView x0, String x1, boolean x2, String x3, String x4) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4500(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4500(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V");
            x0.responseBack(x1, x2, x3, x4);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4500(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ DownloadManager access$4600(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/precache/DownloadManager;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/precache/DownloadManager;");
        DownloadManager downloadManager = x0.downloadManager;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/precache/DownloadManager;");
        return downloadManager;
    }

    static /* synthetic */ boolean access$4700(IronSourceWebView x0, String x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4700(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4700(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Z");
        boolean zShouldNotifyDeveloper = x0.shouldNotifyDeveloper(x1);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4700(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Z");
        return zShouldNotifyDeveloper;
    }

    static /* synthetic */ boolean access$4800(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        boolean z = x0.mIsImmersive;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$4802(IronSourceWebView x0, boolean x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4802(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4802(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        boolean z = x0.mIsImmersive = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4802(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        return z;
    }

    static /* synthetic */ boolean access$4900(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4900(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4900(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        boolean z = x0.mIsActivityThemeTranslucent;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4900(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$4902(IronSourceWebView x0, boolean x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4902(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4902(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        boolean z = x0.mIsActivityThemeTranslucent = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$4902(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        return z;
    }

    static /* synthetic */ int access$500(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$500(Lcom/ironsource/sdk/controller/IronSourceWebView;)I");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$500(Lcom/ironsource/sdk/controller/IronSourceWebView;)I");
        int i = x0.mHiddenForceCloseHeight;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$500(Lcom/ironsource/sdk/controller/IronSourceWebView;)I");
        return i;
    }

    static /* synthetic */ State access$5000(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/IronSourceWebView$State;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (State) DexBridge.generateEmptyObject("Lcom/ironsource/sdk/controller/IronSourceWebView$State;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/IronSourceWebView$State;");
        State state = x0.mState;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5000(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/IronSourceWebView$State;");
        return state;
    }

    static /* synthetic */ int access$502(IronSourceWebView x0, int x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$502(Lcom/ironsource/sdk/controller/IronSourceWebView;I)I");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$502(Lcom/ironsource/sdk/controller/IronSourceWebView;I)I");
        int i = x0.mHiddenForceCloseHeight = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$502(Lcom/ironsource/sdk/controller/IronSourceWebView;I)I");
        return i;
    }

    static /* synthetic */ FrameLayout access$5100(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/widget/FrameLayout;");
        FrameLayout frameLayout = x0.mControllerLayout;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/widget/FrameLayout;");
        return frameLayout;
    }

    static /* synthetic */ void access$5200(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5200(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5200(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
            x0.closeWebView();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5200(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
        }
    }

    static /* synthetic */ OnWebViewChangeListener access$5300(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/OnWebViewChangeListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/OnWebViewChangeListener;");
        OnWebViewChangeListener onWebViewChangeListener = x0.mChangeListener;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/OnWebViewChangeListener;");
        return onWebViewChangeListener;
    }

    static /* synthetic */ String access$5400(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.PUB_TAG;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ void access$5500(IronSourceWebView x0, String x1, String x2) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5500(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5500(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)V");
            x0.toastingErrMsg(x1, x2);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5500(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ SSAEnums.ProductType access$5600(IronSourceWebView x0, String x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5600(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Lcom/ironsource/sdk/data/SSAEnums$ProductType;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (SSAEnums.ProductType) DexBridge.generateEmptyObject("Lcom/ironsource/sdk/data/SSAEnums$ProductType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5600(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Lcom/ironsource/sdk/data/SSAEnums$ProductType;");
        SSAEnums.ProductType stringProductTypeAsEnum = x0.getStringProductTypeAsEnum(x1);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5600(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Lcom/ironsource/sdk/data/SSAEnums$ProductType;");
        return stringProductTypeAsEnum;
    }

    static /* synthetic */ DSAdProductListener access$5700(IronSourceWebView x0, SSAEnums.ProductType x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5700(Lcom/ironsource/sdk/controller/IronSourceWebView;Lcom/ironsource/sdk/data/SSAEnums$ProductType;)Lcom/ironsource/sdk/listeners/internals/DSAdProductListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5700(Lcom/ironsource/sdk/controller/IronSourceWebView;Lcom/ironsource/sdk/data/SSAEnums$ProductType;)Lcom/ironsource/sdk/listeners/internals/DSAdProductListener;");
        DSAdProductListener adProductListenerByProductType = x0.getAdProductListenerByProductType(x1);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5700(Lcom/ironsource/sdk/controller/IronSourceWebView;Lcom/ironsource/sdk/data/SSAEnums$ProductType;)Lcom/ironsource/sdk/listeners/internals/DSAdProductListener;");
        return adProductListenerByProductType;
    }

    static /* synthetic */ OnGenericFunctionListener access$5800(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/OnGenericFunctionListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/OnGenericFunctionListener;");
        OnGenericFunctionListener onGenericFunctionListener = x0.mOnGenericFunctionListener;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/listeners/OnGenericFunctionListener;");
        return onGenericFunctionListener;
    }

    static /* synthetic */ void access$5900(IronSourceWebView x0, String x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5900(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5900(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)V");
            x0.setWebviewBackground(x1);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$5900(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ String access$600(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        String str = x0.mHiddenForceCloseLocation;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$600(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ String access$6000(IronSourceWebView x0, String x1, String x2, String x3, String x4, String x5, String x6, String x7, String x8, String x9, boolean x10) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6000(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6000(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;");
        String toJson = x0.parseToJson(x1, x2, x3, x4, x5, x6, x7, x8, x9, x10);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6000(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;");
        return toJson;
    }

    static /* synthetic */ String access$602(IronSourceWebView x0, String x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$602(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$602(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Ljava/lang/String;");
        String str = x0.mHiddenForceCloseLocation = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$602(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ VideoEventsListener access$6100(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/VideoEventsListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/VideoEventsListener;");
        VideoEventsListener videoEventsListener = x0.mVideoEventsListener;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6100(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/VideoEventsListener;");
        return videoEventsListener;
    }

    static /* synthetic */ String access$6200() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6200()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6200()Ljava/lang/String;");
        String str = JSON_KEY_FAIL;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6200()Ljava/lang/String;");
        return str;
    }

    static /* synthetic */ WebView access$6300(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/webkit/WebView;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return new WebView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/webkit/WebView;");
        WebView webview = x0.getWebview();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6300(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/webkit/WebView;");
        return webview;
    }

    static /* synthetic */ MOATJSAdapter access$6400(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/MOATJSAdapter;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/MOATJSAdapter;");
        MOATJSAdapter mOATJSAdapter = x0.mMoatJsAdapter;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6400(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/MOATJSAdapter;");
        return mOATJSAdapter;
    }

    static /* synthetic */ PermissionsJSAdapter access$6500(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6500(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/PermissionsJSAdapter;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6500(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/PermissionsJSAdapter;");
        PermissionsJSAdapter permissionsJSAdapter = x0.mPermissionsJsAdapter;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6500(Lcom/ironsource/sdk/controller/IronSourceWebView;)Lcom/ironsource/sdk/controller/PermissionsJSAdapter;");
        return permissionsJSAdapter;
    }

    static /* synthetic */ SSAObj access$6600(IronSourceWebView x0, String x1, Location x2) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6600(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Landroid/location/Location;)Lcom/ironsource/sdk/data/SSAObj;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6600(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Landroid/location/Location;)Lcom/ironsource/sdk/data/SSAObj;");
        SSAObj sSAObjCreateLocationObject = x0.createLocationObject(x1, x2);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6600(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;Landroid/location/Location;)Lcom/ironsource/sdk/data/SSAObj;");
        return sSAObjCreateLocationObject;
    }

    static /* synthetic */ Boolean access$6700(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/Boolean;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Boolean) DexBridge.generateEmptyObject("Ljava/lang/Boolean;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/Boolean;");
        Boolean bool = x0.isKitkatAndAbove;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Ljava/lang/Boolean;");
        return bool;
    }

    static /* synthetic */ Boolean access$6702(IronSourceWebView x0, Boolean x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6702(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/Boolean;)Ljava/lang/Boolean;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Boolean) DexBridge.generateEmptyObject("Ljava/lang/Boolean;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6702(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/Boolean;)Ljava/lang/Boolean;");
        Boolean bool = x0.isKitkatAndAbove = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6702(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/Boolean;)Ljava/lang/Boolean;");
        return bool;
    }

    static /* synthetic */ void access$6800(IronSourceWebView x0, String x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6800(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6800(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)V");
            x0.evaluateJavascriptKitKat(x1);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$6800(Lcom/ironsource/sdk/controller/IronSourceWebView;Ljava/lang/String;)V");
        }
    }

    static /* synthetic */ boolean access$700(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        boolean z = x0.isRemoveCloseEventHandler;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$700(Lcom/ironsource/sdk/controller/IronSourceWebView;)Z");
        return z;
    }

    static /* synthetic */ boolean access$702(IronSourceWebView x0, boolean x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$702(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$702(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        boolean z = x0.isRemoveCloseEventHandler = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$702(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        return z;
    }

    static /* synthetic */ CountDownTimer access$800(IronSourceWebView x0) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/os/CountDownTimer;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (CountDownTimer) DexBridge.generateEmptyObject("Landroid/os/CountDownTimer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/os/CountDownTimer;");
        CountDownTimer countDownTimer = x0.mCloseEventTimer;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$800(Lcom/ironsource/sdk/controller/IronSourceWebView;)Landroid/os/CountDownTimer;");
        return countDownTimer;
    }

    static /* synthetic */ CountDownTimer access$802(IronSourceWebView x0, CountDownTimer x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$802(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/os/CountDownTimer;)Landroid/os/CountDownTimer;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (CountDownTimer) DexBridge.generateEmptyObject("Landroid/os/CountDownTimer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$802(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/os/CountDownTimer;)Landroid/os/CountDownTimer;");
        CountDownTimer countDownTimer = x0.mCloseEventTimer = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$802(Lcom/ironsource/sdk/controller/IronSourceWebView;Landroid/os/CountDownTimer;)Landroid/os/CountDownTimer;");
        return countDownTimer;
    }

    static /* synthetic */ boolean access$902(IronSourceWebView x0, boolean x1) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->access$902(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->access$902(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        boolean z = x0.mGlobalControllerTimeFinish = x1;
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->access$902(Lcom/ironsource/sdk/controller/IronSourceWebView;Z)Z");
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeWebView() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->closeWebView()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->closeWebView()V");
            safedk_IronSourceWebView_closeWebView_35fe61c30ef002cf722d6d303bb715b9();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->closeWebView()V");
        }
    }

    private boolean controllerCommandSupportsQueue(String command) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->controllerCommandSupportsQueue(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->controllerCommandSupportsQueue(Ljava/lang/String;)Z");
        boolean zSafedk_IronSourceWebView_controllerCommandSupportsQueue_b63d6909bf3da2e38dd8f4dd3bc0140f = safedk_IronSourceWebView_controllerCommandSupportsQueue_b63d6909bf3da2e38dd8f4dd3bc0140f(command);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->controllerCommandSupportsQueue(Ljava/lang/String;)Z");
        return zSafedk_IronSourceWebView_controllerCommandSupportsQueue_b63d6909bf3da2e38dd8f4dd3bc0140f;
    }

    private String createInitProductJSMethod(SSAEnums.ProductType type, DemandSource demandSource) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->createInitProductJSMethod(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lcom/ironsource/sdk/data/DemandSource;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->createInitProductJSMethod(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lcom/ironsource/sdk/data/DemandSource;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_createInitProductJSMethod_6a1f5feac09cea69c5c7ed3093feeeef = safedk_IronSourceWebView_createInitProductJSMethod_6a1f5feac09cea69c5c7ed3093feeeef(type, demandSource);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->createInitProductJSMethod(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lcom/ironsource/sdk/data/DemandSource;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_createInitProductJSMethod_6a1f5feac09cea69c5c7ed3093feeeef;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SSAObj createLocationObject(String value, Location location) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->createLocationObject(Ljava/lang/String;Landroid/location/Location;)Lcom/ironsource/sdk/data/SSAObj;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->createLocationObject(Ljava/lang/String;Landroid/location/Location;)Lcom/ironsource/sdk/data/SSAObj;");
        SSAObj sSAObjSafedk_IronSourceWebView_createLocationObject_8e4f0f3ec9de288688138c90bc631fd4 = safedk_IronSourceWebView_createLocationObject_8e4f0f3ec9de288688138c90bc631fd4(value, location);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->createLocationObject(Ljava/lang/String;Landroid/location/Location;)Lcom/ironsource/sdk/data/SSAObj;");
        return sSAObjSafedk_IronSourceWebView_createLocationObject_8e4f0f3ec9de288688138c90bc631fd4;
    }

    private String createShowProductJSMethod(SSAEnums.ProductType type, JSONObject showParams) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->createShowProductJSMethod(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lorg/json/JSONObject;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->createShowProductJSMethod(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lorg/json/JSONObject;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_createShowProductJSMethod_394814c59fa63f9d113aa1ca4e3732c9 = safedk_IronSourceWebView_createShowProductJSMethod_394814c59fa63f9d113aa1ca4e3732c9(type, showParams);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->createShowProductJSMethod(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lorg/json/JSONObject;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_createShowProductJSMethod_394814c59fa63f9d113aa1ca4e3732c9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void evaluateJavascriptKitKat(String script) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->evaluateJavascriptKitKat(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->evaluateJavascriptKitKat(Ljava/lang/String;)V");
            safedk_IronSourceWebView_evaluateJavascriptKitKat_ca64fc5c8a49cd02eb1a1b5c201cfd1e(script);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->evaluateJavascriptKitKat(Ljava/lang/String;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String extractFailFunctionToCall(String jsonStr) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->extractFailFunctionToCall(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->extractFailFunctionToCall(Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_extractFailFunctionToCall_9c91a377b4ff62087086f92994a44026 = safedk_IronSourceWebView_extractFailFunctionToCall_9c91a377b4ff62087086f92994a44026(jsonStr);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->extractFailFunctionToCall(Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_extractFailFunctionToCall_9c91a377b4ff62087086f92994a44026;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String extractSuccessFunctionToCall(String jsonStr) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->extractSuccessFunctionToCall(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->extractSuccessFunctionToCall(Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_extractSuccessFunctionToCall_07291859ea27682345cb2f83b67e50e9 = safedk_IronSourceWebView_extractSuccessFunctionToCall_07291859ea27682345cb2f83b67e50e9(jsonStr);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->extractSuccessFunctionToCall(Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_extractSuccessFunctionToCall_07291859ea27682345cb2f83b67e50e9;
    }

    private String flatMapToJsonAsString(Map<String, String> map) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->flatMapToJsonAsString(Ljava/util/Map;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->flatMapToJsonAsString(Ljava/util/Map;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_flatMapToJsonAsString_3b8456bad91853a9a9a170638a2e1ab5 = safedk_IronSourceWebView_flatMapToJsonAsString_3b8456bad91853a9a9a170638a2e1ab5(map);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->flatMapToJsonAsString(Ljava/util/Map;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_flatMapToJsonAsString_3b8456bad91853a9a9a170638a2e1ab5;
    }

    private String generateJSToInject(String funToCall) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_generateJSToInject_3cbfc2399af9235210895d1e27d7a18b = safedk_IronSourceWebView_generateJSToInject_3cbfc2399af9235210895d1e27d7a18b(funToCall);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_generateJSToInject_3cbfc2399af9235210895d1e27d7a18b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String generateJSToInject(String funToCall, String parameters) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_generateJSToInject_afb47ab26257787986e528eb700fc3da = safedk_IronSourceWebView_generateJSToInject_afb47ab26257787986e528eb700fc3da(funToCall, parameters);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_generateJSToInject_afb47ab26257787986e528eb700fc3da;
    }

    private String generateJSToInject(String funToCall, String successFunc, String failFunc) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_generateJSToInject_504207277e10f3e1bee788b845c29eac = safedk_IronSourceWebView_generateJSToInject_504207277e10f3e1bee788b845c29eac(funToCall, successFunc, failFunc);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_generateJSToInject_504207277e10f3e1bee788b845c29eac;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String generateJSToInject(String funToCall, String parameters, String successFunc, String failFunc) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_generateJSToInject_33700888a42dce5fbdbddb6651c34d73 = safedk_IronSourceWebView_generateJSToInject_33700888a42dce5fbdbddb6651c34d73(funToCall, parameters, successFunc, failFunc);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->generateJSToInject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_generateJSToInject_33700888a42dce5fbdbddb6651c34d73;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DSAdProductListener getAdProductListenerByProductType(SSAEnums.ProductType type) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getAdProductListenerByProductType(Lcom/ironsource/sdk/data/SSAEnums$ProductType;)Lcom/ironsource/sdk/listeners/internals/DSAdProductListener;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getAdProductListenerByProductType(Lcom/ironsource/sdk/data/SSAEnums$ProductType;)Lcom/ironsource/sdk/listeners/internals/DSAdProductListener;");
        DSAdProductListener dSAdProductListenerSafedk_IronSourceWebView_getAdProductListenerByProductType_b27ccda17102435ffde469a9797fad8e = safedk_IronSourceWebView_getAdProductListenerByProductType_b27ccda17102435ffde469a9797fad8e(type);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getAdProductListenerByProductType(Lcom/ironsource/sdk/data/SSAEnums$ProductType;)Lcom/ironsource/sdk/listeners/internals/DSAdProductListener;");
        return dSAdProductListenerSafedk_IronSourceWebView_getAdProductListenerByProductType_b27ccda17102435ffde469a9797fad8e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] getApplicationParams(String productType, String demandSourceName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getApplicationParams(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Object[]) DexBridge.generateEmptyObject("[Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getApplicationParams(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        Object[] objArrSafedk_IronSourceWebView_getApplicationParams_01033f0de139c63bd4b1ae8f5452accd = safedk_IronSourceWebView_getApplicationParams_01033f0de139c63bd4b1ae8f5452accd(productType, demandSourceName);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getApplicationParams(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        return objArrSafedk_IronSourceWebView_getApplicationParams_01033f0de139c63bd4b1ae8f5452accd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] getAppsStatus(String appIds, String requestId) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getAppsStatus(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Object[]) DexBridge.generateEmptyObject("[Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getAppsStatus(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        Object[] objArrSafedk_IronSourceWebView_getAppsStatus_597ae877621069793222ef02b8fd9c80 = safedk_IronSourceWebView_getAppsStatus_597ae877621069793222ef02b8fd9c80(appIds, requestId);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getAppsStatus(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/Object;");
        return objArrSafedk_IronSourceWebView_getAppsStatus_597ae877621069793222ef02b8fd9c80;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object[] getDeviceParams(Context context) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getDeviceParams(Landroid/content/Context;)[Ljava/lang/Object;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Object[]) DexBridge.generateEmptyObject("[Ljava/lang/Object;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getDeviceParams(Landroid/content/Context;)[Ljava/lang/Object;");
        Object[] objArrSafedk_IronSourceWebView_getDeviceParams_2f6cab02972904cc8b925c10e208c45f = safedk_IronSourceWebView_getDeviceParams_2f6cab02972904cc8b925c10e208c45f(context);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getDeviceParams(Landroid/content/Context;)[Ljava/lang/Object;");
        return objArrSafedk_IronSourceWebView_getDeviceParams_2f6cab02972904cc8b925c10e208c45f;
    }

    private Map<String, String> getExtraParamsByProduct(SSAEnums.ProductType type) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getExtraParamsByProduct(Lcom/ironsource/sdk/data/SSAEnums$ProductType;)Ljava/util/Map;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Map) DexBridge.generateEmptyObject("Ljava/util/Map;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getExtraParamsByProduct(Lcom/ironsource/sdk/data/SSAEnums$ProductType;)Ljava/util/Map;");
        Map<String, String> mapSafedk_IronSourceWebView_getExtraParamsByProduct_a1f167ab0cb183dad68eb2a0d8eb8d8d = safedk_IronSourceWebView_getExtraParamsByProduct_a1f167ab0cb183dad68eb2a0d8eb8d8d(type);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getExtraParamsByProduct(Lcom/ironsource/sdk/data/SSAEnums$ProductType;)Ljava/util/Map;");
        return mapSafedk_IronSourceWebView_getExtraParamsByProduct_a1f167ab0cb183dad68eb2a0d8eb8d8d;
    }

    private String getRequestParameters(JSONObject configObject) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getRequestParameters(Lorg/json/JSONObject;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getRequestParameters(Lorg/json/JSONObject;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_getRequestParameters_50d8402468862b1680abcf445e4c4f09 = safedk_IronSourceWebView_getRequestParameters_50d8402468862b1680abcf445e4c4f09(configObject);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getRequestParameters(Lorg/json/JSONObject;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_getRequestParameters_50d8402468862b1680abcf445e4c4f09;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SSAEnums.ProductType getStringProductTypeAsEnum(String productType) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getStringProductTypeAsEnum(Ljava/lang/String;)Lcom/ironsource/sdk/data/SSAEnums$ProductType;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (SSAEnums.ProductType) DexBridge.generateEmptyObject("Lcom/ironsource/sdk/data/SSAEnums$ProductType;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getStringProductTypeAsEnum(Ljava/lang/String;)Lcom/ironsource/sdk/data/SSAEnums$ProductType;");
        SSAEnums.ProductType productTypeSafedk_IronSourceWebView_getStringProductTypeAsEnum_f9b239bf1d62544d04f67adda8f32c58 = safedk_IronSourceWebView_getStringProductTypeAsEnum_f9b239bf1d62544d04f67adda8f32c58(productType);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getStringProductTypeAsEnum(Ljava/lang/String;)Lcom/ironsource/sdk/data/SSAEnums$ProductType;");
        return productTypeSafedk_IronSourceWebView_getStringProductTypeAsEnum_f9b239bf1d62544d04f67adda8f32c58;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WebView getWebview() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getWebview()Landroid/webkit/WebView;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return new WebView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getWebview()Landroid/webkit/WebView;");
        WebView webViewSafedk_IronSourceWebView_getWebview_44ced29aeadbe1385c83a2beed8b3f7c = safedk_IronSourceWebView_getWebview_44ced29aeadbe1385c83a2beed8b3f7c();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getWebview()Landroid/webkit/WebView;");
        return webViewSafedk_IronSourceWebView_getWebview_44ced29aeadbe1385c83a2beed8b3f7c;
    }

    private void initLayout(Context context) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->initLayout(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->initLayout(Landroid/content/Context;)V");
            safedk_IronSourceWebView_initLayout_e8e4d27d664599d2742fbdf1ea28bb1d(context);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->initLayout(Landroid/content/Context;)V");
        }
    }

    private void initProduct(String applicationKey, String userId, SSAEnums.ProductType type, DemandSource demandSource, String action) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->initProduct(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lcom/ironsource/sdk/data/DemandSource;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->initProduct(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lcom/ironsource/sdk/data/DemandSource;Ljava/lang/String;)V");
            safedk_IronSourceWebView_initProduct_b8025ec12232865bc178f935293149f5(applicationKey, userId, type, demandSource, action);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->initProduct(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lcom/ironsource/sdk/data/DemandSource;Ljava/lang/String;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void injectJavascript(String script) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->injectJavascript(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->injectJavascript(Ljava/lang/String;)V");
            safedk_IronSourceWebView_injectJavascript_13905475c8b09033e786518e3e3bcbc1(script);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->injectJavascript(Ljava/lang/String;)V");
        }
    }

    private void injectJavascript(String command, String script) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->injectJavascript(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->injectJavascript(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_IronSourceWebView_injectJavascript_f09e4351cdfd093d5ff7f5dbe786b783(command, script);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->injectJavascript(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void invokePendingCommands() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->invokePendingCommands()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->invokePendingCommands()V");
            safedk_IronSourceWebView_invokePendingCommands_8c9e6fb2f37c33d6a9e4952205d981b0();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->invokePendingCommands()V");
        }
    }

    private boolean isControllerStateReady() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->isControllerStateReady()Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->isControllerStateReady()Z");
        boolean zSafedk_IronSourceWebView_isControllerStateReady_07a0baeb36f518017a7c19d1f654c4c5 = safedk_IronSourceWebView_isControllerStateReady_07a0baeb36f518017a7c19d1f654c4c5();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->isControllerStateReady()Z");
        return zSafedk_IronSourceWebView_isControllerStateReady_07a0baeb36f518017a7c19d1f654c4c5;
    }

    private String mapToJson(Map<String, String> map) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->mapToJson(Ljava/util/Map;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->mapToJson(Ljava/util/Map;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_mapToJson_b321a95578ec122bc6af79cefce5066e = safedk_IronSourceWebView_mapToJson_b321a95578ec122bc6af79cefce5066e(map);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->mapToJson(Ljava/util/Map;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_mapToJson_b321a95578ec122bc6af79cefce5066e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String parseToJson(String key1, String value1, String key2, String value2, String key3, String value3, String key4, String value4, String key5, boolean value5) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->parseToJson(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->parseToJson(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_parseToJson_77bb2b82956a6f9290cade3908717637 = safedk_IronSourceWebView_parseToJson_77bb2b82956a6f9290cade3908717637(key1, value1, key2, value2, key3, value3, key4, value4, key5, value5);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->parseToJson(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_parseToJson_77bb2b82956a6f9290cade3908717637;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void responseBack(String value, boolean result, String errorMessage, String errorCode) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->responseBack(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->responseBack(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V");
            safedk_IronSourceWebView_responseBack_05ada3be43a8c3fca82f5a04b68245e3(value, result, errorMessage, errorCode);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->responseBack(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendProductErrorMessage(SSAEnums.ProductType type, String demnadSourceName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->sendProductErrorMessage(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->sendProductErrorMessage(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Ljava/lang/String;)V");
            safedk_IronSourceWebView_sendProductErrorMessage_b5f36bb6ffb65957ac85e0e6d50fd824(type, demnadSourceName);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->sendProductErrorMessage(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Ljava/lang/String;)V");
        }
    }

    private void setDisplayZoomControls(WebSettings s) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setDisplayZoomControls(Landroid/webkit/WebSettings;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setDisplayZoomControls(Landroid/webkit/WebSettings;)V");
            safedk_IronSourceWebView_setDisplayZoomControls_4d54923980b0bbf026e57184c016be33(s);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setDisplayZoomControls(Landroid/webkit/WebSettings;)V");
        }
    }

    public static void setEXTERNAL_URL(String EXTERNAL_URL2) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setEXTERNAL_URL(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setEXTERNAL_URL(Ljava/lang/String;)V");
            safedk_IronSourceWebView_setEXTERNAL_URL_29c95046c3a771e651dedc059a077d21(EXTERNAL_URL2);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setEXTERNAL_URL(Ljava/lang/String;)V");
        }
    }

    @SuppressLint({"NewApi"})
    private void setMediaPlaybackJellyBean(WebSettings s) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setMediaPlaybackJellyBean(Landroid/webkit/WebSettings;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setMediaPlaybackJellyBean(Landroid/webkit/WebSettings;)V");
            safedk_IronSourceWebView_setMediaPlaybackJellyBean_334e08cc768f33c2f544a38c5902f0d7(s);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setMediaPlaybackJellyBean(Landroid/webkit/WebSettings;)V");
        }
    }

    @SuppressLint({"NewApi"})
    private void setWebDebuggingEnabled() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebDebuggingEnabled()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebDebuggingEnabled()V");
            safedk_IronSourceWebView_setWebDebuggingEnabled_60c8f5865ae432d77397bc6be061d28c();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebDebuggingEnabled()V");
        }
    }

    private void setWebDebuggingEnabled(JSONObject configObject) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebDebuggingEnabled(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebDebuggingEnabled(Lorg/json/JSONObject;)V");
            safedk_IronSourceWebView_setWebDebuggingEnabled_99dc01bc3ba38661feb2bae89ac9ffd6(configObject);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebDebuggingEnabled(Lorg/json/JSONObject;)V");
        }
    }

    private void setWebViewSettings() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebViewSettings()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebViewSettings()V");
            safedk_IronSourceWebView_setWebViewSettings_c00cb1231f7337b71cb85a2c9a16edce();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebViewSettings()V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWebviewBackground(String value) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebviewBackground(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebviewBackground(Ljava/lang/String;)V");
            safedk_IronSourceWebView_setWebviewBackground_0398ded102b039de3d6d374a53d7e607(value);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebviewBackground(Ljava/lang/String;)V");
        }
    }

    private void setWebviewCache(String value) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebviewCache(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebviewCache(Ljava/lang/String;)V");
            safedk_IronSourceWebView_setWebviewCache_fa1b620bbb5f6b9dab82bfc9dfb20c5d(value);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setWebviewCache(Ljava/lang/String;)V");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldNotifyDeveloper(String product) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->shouldNotifyDeveloper(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->shouldNotifyDeveloper(Ljava/lang/String;)Z");
        boolean zSafedk_IronSourceWebView_shouldNotifyDeveloper_7d747a14f004d462c66282362c080cb1 = safedk_IronSourceWebView_shouldNotifyDeveloper_7d747a14f004d462c66282362c080cb1(product);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->shouldNotifyDeveloper(Ljava/lang/String;)Z");
        return zSafedk_IronSourceWebView_shouldNotifyDeveloper_7d747a14f004d462c66282362c080cb1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toastingErrMsg(String methodName, String value) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->toastingErrMsg(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->toastingErrMsg(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_IronSourceWebView_toastingErrMsg_9fc6f86211a4e747f96855cd7c828883(methodName, value);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->toastingErrMsg(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    private void triggerOnControllerInitProductFail(String message, SSAEnums.ProductType type, String demandSourceName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->triggerOnControllerInitProductFail(Ljava/lang/String;Lcom/ironsource/sdk/data/SSAEnums$ProductType;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->triggerOnControllerInitProductFail(Ljava/lang/String;Lcom/ironsource/sdk/data/SSAEnums$ProductType;Ljava/lang/String;)V");
            safedk_IronSourceWebView_triggerOnControllerInitProductFail_7d6700f5c2f45ae8e2f7255493204b3c(message, type, demandSourceName);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->triggerOnControllerInitProductFail(Ljava/lang/String;Lcom/ironsource/sdk/data/SSAEnums$ProductType;Ljava/lang/String;)V");
        }
    }

    public void addMoatJSInterface(MOATJSAdapter moatjsAdapter) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->addMoatJSInterface(Lcom/ironsource/sdk/controller/MOATJSAdapter;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->addMoatJSInterface(Lcom/ironsource/sdk/controller/MOATJSAdapter;)V");
            safedk_IronSourceWebView_addMoatJSInterface_617655bb8867ca670d60627374ff5556(moatjsAdapter);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->addMoatJSInterface(Lcom/ironsource/sdk/controller/MOATJSAdapter;)V");
        }
    }

    public void addPermissionsJSInterface(PermissionsJSAdapter permissionsJSAdapter) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->addPermissionsJSInterface(Lcom/ironsource/sdk/controller/PermissionsJSAdapter;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->addPermissionsJSInterface(Lcom/ironsource/sdk/controller/PermissionsJSAdapter;)V");
            safedk_IronSourceWebView_addPermissionsJSInterface_993ff819e5efd499c6a0159d73836ad3(permissionsJSAdapter);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->addPermissionsJSInterface(Lcom/ironsource/sdk/controller/PermissionsJSAdapter;)V");
        }
    }

    public void assetCached(String file, String path) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->assetCached(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->assetCached(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_IronSourceWebView_assetCached_e62b48763d658fb2dcf4981130a8bc36(file, path);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->assetCached(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    public void assetCachedFailed(String file, String path, String errorMsg) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->assetCachedFailed(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->assetCachedFailed(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
            safedk_IronSourceWebView_assetCachedFailed_6bcd69e716dcf724d5037394da6eb13d(file, path, errorMsg);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->assetCachedFailed(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    JSInterface createJSInterface(Context context) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->createJSInterface(Landroid/content/Context;)Lcom/ironsource/sdk/controller/IronSourceWebView$JSInterface;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->createJSInterface(Landroid/content/Context;)Lcom/ironsource/sdk/controller/IronSourceWebView$JSInterface;");
        JSInterface jSInterfaceSafedk_IronSourceWebView_createJSInterface_b3b750d7157a6a5458fe726954057bd6 = safedk_IronSourceWebView_createJSInterface_b3b750d7157a6a5458fe726954057bd6(context);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->createJSInterface(Landroid/content/Context;)Lcom/ironsource/sdk/controller/IronSourceWebView$JSInterface;");
        return jSInterfaceSafedk_IronSourceWebView_createJSInterface_b3b750d7157a6a5458fe726954057bd6;
    }

    Handler createMainThreadHandler() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->createMainThreadHandler()Landroid/os/Handler;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Handler) DexBridge.generateEmptyObject("Landroid/os/Handler;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->createMainThreadHandler()Landroid/os/Handler;");
        Handler handlerSafedk_IronSourceWebView_createMainThreadHandler_29fe673bb109d8f71eddc003ab587742 = safedk_IronSourceWebView_createMainThreadHandler_29fe673bb109d8f71eddc003ab587742();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->createMainThreadHandler()Landroid/os/Handler;");
        return handlerSafedk_IronSourceWebView_createMainThreadHandler_29fe673bb109d8f71eddc003ab587742;
    }

    @Override // android.webkit.WebView
    public void destroy() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->destroy()V");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.destroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->destroy()V");
        safedk_IronSourceWebView_destroy_76f1615501b770d2fc9df47a3e202436();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->destroy()V");
    }

    public void deviceStatusChanged(String networkType) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->deviceStatusChanged(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->deviceStatusChanged(Ljava/lang/String;)V");
            safedk_IronSourceWebView_deviceStatusChanged_a91f84d212251ec105da2c4f4298c0f6(networkType);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->deviceStatusChanged(Ljava/lang/String;)V");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.e);
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public void downloadController() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->downloadController()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->downloadController()V");
            safedk_IronSourceWebView_downloadController_550cb93021ed88c6c8f1099905a99f31();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->downloadController()V");
        }
    }

    public void engageEnd(String action) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->engageEnd(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->engageEnd(Ljava/lang/String;)V");
            safedk_IronSourceWebView_engageEnd_adc7fc3800e8316d5ab0507d14545d30(action);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->engageEnd(Ljava/lang/String;)V");
        }
    }

    public void enterBackground() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->enterBackground()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->enterBackground()V");
            safedk_IronSourceWebView_enterBackground_bc59a9133723451daf1e5bbd1cec67f3();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->enterBackground()V");
        }
    }

    public void enterForeground() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->enterForeground()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->enterForeground()V");
            safedk_IronSourceWebView_enterForeground_be02d3866270ce73055ccda0629cc3aa();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->enterForeground()V");
        }
    }

    public String getControllerKeyPressed() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getControllerKeyPressed()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getControllerKeyPressed()Ljava/lang/String;");
        String strSafedk_IronSourceWebView_getControllerKeyPressed_a1f8c3135265ac568b0d6d3319dcacb7 = safedk_IronSourceWebView_getControllerKeyPressed_a1f8c3135265ac568b0d6d3319dcacb7();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getControllerKeyPressed()Ljava/lang/String;");
        return strSafedk_IronSourceWebView_getControllerKeyPressed_a1f8c3135265ac568b0d6d3319dcacb7;
    }

    public Context getCurrentActivityContext() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getCurrentActivityContext()Landroid/content/Context;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (Context) DexBridge.generateEmptyObject("Landroid/content/Context;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getCurrentActivityContext()Landroid/content/Context;");
        Context contextSafedk_IronSourceWebView_getCurrentActivityContext_4199eb10d2768854897ce671b1b14bbc = safedk_IronSourceWebView_getCurrentActivityContext_4199eb10d2768854897ce671b1b14bbc();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getCurrentActivityContext()Landroid/content/Context;");
        return contextSafedk_IronSourceWebView_getCurrentActivityContext_4199eb10d2768854897ce671b1b14bbc;
    }

    public int getDebugMode() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getDebugMode()I");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getDebugMode()I");
        int iSafedk_IronSourceWebView_getDebugMode_98d04b486622070f66cdc7024e433e7f = safedk_IronSourceWebView_getDebugMode_98d04b486622070f66cdc7024e433e7f();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getDebugMode()I");
        return iSafedk_IronSourceWebView_getDebugMode_98d04b486622070f66cdc7024e433e7f;
    }

    DownloadManager getDownloadManager() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getDownloadManager()Lcom/ironsource/sdk/precache/DownloadManager;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getDownloadManager()Lcom/ironsource/sdk/precache/DownloadManager;");
        DownloadManager downloadManagerSafedk_IronSourceWebView_getDownloadManager_6938ad9a8ae658e1b2c5ae0e883c5eda = safedk_IronSourceWebView_getDownloadManager_6938ad9a8ae658e1b2c5ae0e883c5eda();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getDownloadManager()Lcom/ironsource/sdk/precache/DownloadManager;");
        return downloadManagerSafedk_IronSourceWebView_getDownloadManager_6938ad9a8ae658e1b2c5ae0e883c5eda;
    }

    public FrameLayout getLayout() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getLayout()Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getLayout()Landroid/widget/FrameLayout;");
        FrameLayout frameLayoutSafedk_IronSourceWebView_getLayout_7a5dd54e0cb75726f1adc58a6763daeb = safedk_IronSourceWebView_getLayout_7a5dd54e0cb75726f1adc58a6763daeb();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getLayout()Landroid/widget/FrameLayout;");
        return frameLayoutSafedk_IronSourceWebView_getLayout_7a5dd54e0cb75726f1adc58a6763daeb;
    }

    public void getOfferWallCredits(String applicationKey, String userId, OnOfferWallListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getOfferWallCredits(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/listeners/OnOfferWallListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getOfferWallCredits(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/listeners/OnOfferWallListener;)V");
            safedk_IronSourceWebView_getOfferWallCredits_af705d4eee2c40bb879755ab0ff78daf(applicationKey, userId, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getOfferWallCredits(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/listeners/OnOfferWallListener;)V");
        }
    }

    public String getOrientationState() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getOrientationState()Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getOrientationState()Ljava/lang/String;");
        String strSafedk_IronSourceWebView_getOrientationState_7f45383c21472b7a5d2f9aa4deb598d8 = safedk_IronSourceWebView_getOrientationState_7f45383c21472b7a5d2f9aa4deb598d8();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getOrientationState()Ljava/lang/String;");
        return strSafedk_IronSourceWebView_getOrientationState_7f45383c21472b7a5d2f9aa4deb598d8;
    }

    public AdUnitsState getSavedState() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getSavedState()Lcom/ironsource/sdk/data/AdUnitsState;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getSavedState()Lcom/ironsource/sdk/data/AdUnitsState;");
        AdUnitsState adUnitsStateSafedk_IronSourceWebView_getSavedState_d3a7f65e894f55d1710195602da85ac1 = safedk_IronSourceWebView_getSavedState_d3a7f65e894f55d1710195602da85ac1();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getSavedState()Lcom/ironsource/sdk/data/AdUnitsState;");
        return adUnitsStateSafedk_IronSourceWebView_getSavedState_d3a7f65e894f55d1710195602da85ac1;
    }

    public State getState() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->getState()Lcom/ironsource/sdk/controller/IronSourceWebView$State;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (State) DexBridge.generateEmptyObject("Lcom/ironsource/sdk/controller/IronSourceWebView$State;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->getState()Lcom/ironsource/sdk/controller/IronSourceWebView$State;");
        State stateSafedk_IronSourceWebView_getState_91c35203c713782d1dafbc1d5b28e1b6 = safedk_IronSourceWebView_getState_91c35203c713782d1dafbc1d5b28e1b6();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->getState()Lcom/ironsource/sdk/controller/IronSourceWebView$State;");
        return stateSafedk_IronSourceWebView_getState_91c35203c713782d1dafbc1d5b28e1b6;
    }

    public boolean handleSearchKeysURLs(String url) throws Exception {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->handleSearchKeysURLs(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->handleSearchKeysURLs(Ljava/lang/String;)Z");
        boolean zSafedk_IronSourceWebView_handleSearchKeysURLs_0473130131bb8168d4f8ead7bba2df1d = safedk_IronSourceWebView_handleSearchKeysURLs_0473130131bb8168d4f8ead7bba2df1d(url);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->handleSearchKeysURLs(Ljava/lang/String;)Z");
        return zSafedk_IronSourceWebView_handleSearchKeysURLs_0473130131bb8168d4f8ead7bba2df1d;
    }

    public void hideCustomView() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->hideCustomView()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->hideCustomView()V");
            safedk_IronSourceWebView_hideCustomView_3770aa4f2925b1668b229eeb6cadd5be();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->hideCustomView()V");
        }
    }

    public boolean inCustomView() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->inCustomView()Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->inCustomView()Z");
        boolean zSafedk_IronSourceWebView_inCustomView_e023dafce02bd957915c2bf23099b374 = safedk_IronSourceWebView_inCustomView_e023dafce02bd957915c2bf23099b374();
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->inCustomView()Z");
        return zSafedk_IronSourceWebView_inCustomView_e023dafce02bd957915c2bf23099b374;
    }

    public void initInterstitial(String applicationKey, String userId, DemandSource demandSource, DSInterstitialListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->initInterstitial(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/data/DemandSource;Lcom/ironsource/sdk/listeners/internals/DSInterstitialListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->initInterstitial(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/data/DemandSource;Lcom/ironsource/sdk/listeners/internals/DSInterstitialListener;)V");
            safedk_IronSourceWebView_initInterstitial_b6cb95c098006efc7e909e25ba3d7d43(applicationKey, userId, demandSource, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->initInterstitial(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/data/DemandSource;Lcom/ironsource/sdk/listeners/internals/DSInterstitialListener;)V");
        }
    }

    public void initOfferWall(String applicationKey, String userId, Map<String, String> map, OnOfferWallListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->initOfferWall(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/ironsource/sdk/listeners/OnOfferWallListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->initOfferWall(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/ironsource/sdk/listeners/OnOfferWallListener;)V");
            safedk_IronSourceWebView_initOfferWall_60684ba7f297746a7c813026c0a217d5(applicationKey, userId, map, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->initOfferWall(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/ironsource/sdk/listeners/OnOfferWallListener;)V");
        }
    }

    public void initRewardedVideo(String applicationKey, String userId, DemandSource demandSource, DSRewardedVideoListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->initRewardedVideo(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/data/DemandSource;Lcom/ironsource/sdk/listeners/internals/DSRewardedVideoListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->initRewardedVideo(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/data/DemandSource;Lcom/ironsource/sdk/listeners/internals/DSRewardedVideoListener;)V");
            safedk_IronSourceWebView_initRewardedVideo_5bdd21db97da5b74009a1ea04924bbe1(applicationKey, userId, demandSource, listener);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->initRewardedVideo(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/sdk/data/DemandSource;Lcom/ironsource/sdk/listeners/internals/DSRewardedVideoListener;)V");
        }
    }

    String initializeCacheDirectory(Context context) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->initializeCacheDirectory(Landroid/content/Context;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->initializeCacheDirectory(Landroid/content/Context;)Ljava/lang/String;");
        String strSafedk_IronSourceWebView_initializeCacheDirectory_a4d5982fb6d027fffa643ac9368311b5 = safedk_IronSourceWebView_initializeCacheDirectory_a4d5982fb6d027fffa643ac9368311b5(context);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->initializeCacheDirectory(Landroid/content/Context;)Ljava/lang/String;");
        return strSafedk_IronSourceWebView_initializeCacheDirectory_a4d5982fb6d027fffa643ac9368311b5;
    }

    public void interceptedUrlToStore() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->interceptedUrlToStore()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->interceptedUrlToStore()V");
            safedk_IronSourceWebView_interceptedUrlToStore_a93b2166ae300fdb0390d772d239bf26();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->interceptedUrlToStore()V");
        }
    }

    public boolean isInterstitialAdAvailable(String demandSourceName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->isInterstitialAdAvailable(Ljava/lang/String;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->isInterstitialAdAvailable(Ljava/lang/String;)Z");
        boolean zSafedk_IronSourceWebView_isInterstitialAdAvailable_3b468bdbf14960485a7d130be2c8cc2e = safedk_IronSourceWebView_isInterstitialAdAvailable_3b468bdbf14960485a7d130be2c8cc2e(demandSourceName);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->isInterstitialAdAvailable(Ljava/lang/String;)Z");
        return zSafedk_IronSourceWebView_isInterstitialAdAvailable_3b468bdbf14960485a7d130be2c8cc2e;
    }

    public void load(int loadAttemp) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->load(I)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->load(I)V");
            safedk_IronSourceWebView_load_abb47e1f3b4fd281c05248b196e605df(loadAttemp);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->load(I)V");
        }
    }

    public void loadInterstitial(String demandSourceName) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->loadInterstitial(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->loadInterstitial(Ljava/lang/String;)V");
            safedk_IronSourceWebView_loadInterstitial_4293a04871ef84344aacc4b5bfd7bb03(demandSourceName);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->loadInterstitial(Ljava/lang/String;)V");
        }
    }

    public void nativeNavigationPressed(String action) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->nativeNavigationPressed(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->nativeNavigationPressed(Ljava/lang/String;)V");
            safedk_IronSourceWebView_nativeNavigationPressed_e7592f61434f8d5e904386ab761ff602(action);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->nativeNavigationPressed(Ljava/lang/String;)V");
        }
    }

    public void notifyLifeCycle(String productType, String event) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->notifyLifeCycle(Ljava/lang/String;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->notifyLifeCycle(Ljava/lang/String;Ljava/lang/String;)V");
            safedk_IronSourceWebView_notifyLifeCycle_1c21658ec5ee1055563369cd474ba8f0(productType, event);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->notifyLifeCycle(Ljava/lang/String;Ljava/lang/String;)V");
        }
    }

    @Override // android.webkit.DownloadListener
    public void onDownloadStart(String url, String userAgent, String contentDisposition, String mimetype, long contentLength) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->onDownloadStart(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->onDownloadStart(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V");
            safedk_IronSourceWebView_onDownloadStart_dd73f9119315312bdd73ce19e1407473(url, userAgent, contentDisposition, mimetype, contentLength);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->onDownloadStart(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V");
        }
    }

    @Override // com.ironsource.sdk.precache.DownloadManager.OnPreCacheCompletion
    public void onFileDownloadFail(SSAFile file) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->onFileDownloadFail(Lcom/ironsource/sdk/data/SSAFile;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->onFileDownloadFail(Lcom/ironsource/sdk/data/SSAFile;)V");
            safedk_IronSourceWebView_onFileDownloadFail_19a09fd2f1a2f468ca299d7ab2e0d2c9(file);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->onFileDownloadFail(Lcom/ironsource/sdk/data/SSAFile;)V");
        }
    }

    @Override // com.ironsource.sdk.precache.DownloadManager.OnPreCacheCompletion
    public void onFileDownloadSuccess(SSAFile file) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->onFileDownloadSuccess(Lcom/ironsource/sdk/data/SSAFile;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->onFileDownloadSuccess(Lcom/ironsource/sdk/data/SSAFile;)V");
            safedk_IronSourceWebView_onFileDownloadSuccess_601a8d5f31e9152cfa331ab69dc8f903(file);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->onFileDownloadSuccess(Lcom/ironsource/sdk/data/SSAFile;)V");
        }
    }

    @Override // android.webkit.WebView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.onKeyDown(keyCode, event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        boolean zSafedk_IronSourceWebView_onKeyDown_86f4ea2d0f2f98a867127cf8582a627f = safedk_IronSourceWebView_onKeyDown_86f4ea2d0f2f98a867127cf8582a627f(keyCode, event);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        return zSafedk_IronSourceWebView_onKeyDown_86f4ea2d0f2f98a867127cf8582a627f;
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.e)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void pageFinished() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->pageFinished()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->pageFinished()V");
            safedk_IronSourceWebView_pageFinished_07ae93e780d4e1feb2f043e5eb3b46a1();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->pageFinished()V");
        }
    }

    public void pause() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->pause()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->pause()V");
            safedk_IronSourceWebView_pause_6134242c0b42c2593b6e2d65cd1fe2e7();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->pause()V");
        }
    }

    public void registerConnectionReceiver(Context context) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->registerConnectionReceiver(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->registerConnectionReceiver(Landroid/content/Context;)V");
            safedk_IronSourceWebView_registerConnectionReceiver_8957f6524ed1de69de4bfab6a333797d(context);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->registerConnectionReceiver(Landroid/content/Context;)V");
        }
    }

    public void removeVideoEventsListener() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->removeVideoEventsListener()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->removeVideoEventsListener()V");
            safedk_IronSourceWebView_removeVideoEventsListener_d7551d7de7792cff25898dad95a6f060();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->removeVideoEventsListener()V");
        }
    }

    public void restoreState(AdUnitsState state) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->restoreState(Lcom/ironsource/sdk/data/AdUnitsState;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->restoreState(Lcom/ironsource/sdk/data/AdUnitsState;)V");
            safedk_IronSourceWebView_restoreState_797fd80f926cee308e88b68ff8f31ff3(state);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->restoreState(Lcom/ironsource/sdk/data/AdUnitsState;)V");
        }
    }

    public void resume() {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->resume()V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->resume()V");
            safedk_IronSourceWebView_resume_80c2aad6284e214d2edc3d768a2be87f();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->resume()V");
        }
    }

    void runOnUiThread(Runnable task) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->runOnUiThread(Ljava/lang/Runnable;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->runOnUiThread(Ljava/lang/Runnable;)V");
            safedk_IronSourceWebView_runOnUiThread_b7742db33e82b6564af65c0d48d74305(task);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->runOnUiThread(Ljava/lang/Runnable;)V");
        }
    }

    @Override // android.webkit.WebView
    public WebBackForwardList saveState(Bundle outState) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->saveState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;");
        if (!DexBridge.isSDKEnabled(b.e)) {
            super.saveState(outState);
            return (WebBackForwardList) DexBridge.generateEmptyObject("Landroid/webkit/WebBackForwardList;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->saveState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;");
        WebBackForwardList webBackForwardListSafedk_IronSourceWebView_saveState_7973ed9618ec6c0bd7326b0c0acd467c = safedk_IronSourceWebView_saveState_7973ed9618ec6c0bd7326b0c0acd467c(outState);
        startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->saveState(Landroid/os/Bundle;)Landroid/webkit/WebBackForwardList;");
        return webBackForwardListSafedk_IronSourceWebView_saveState_7973ed9618ec6c0bd7326b0c0acd467c;
    }

    public void setControllerKeyPressed(String value) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setControllerKeyPressed(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setControllerKeyPressed(Ljava/lang/String;)V");
            safedk_IronSourceWebView_setControllerKeyPressed_3bd39b50d3825779bc5835d22ca25952(value);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setControllerKeyPressed(Ljava/lang/String;)V");
        }
    }

    public void setDebugMode(int debugMode) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setDebugMode(I)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setDebugMode(I)V");
            safedk_IronSourceWebView_setDebugMode_d13109a9dd3e10bfa1d1b30e633525d1(debugMode);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setDebugMode(I)V");
        }
    }

    void setMissProduct(SSAEnums.ProductType type, DemandSource demandSource) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setMissProduct(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lcom/ironsource/sdk/data/DemandSource;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setMissProduct(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lcom/ironsource/sdk/data/DemandSource;)V");
            safedk_IronSourceWebView_setMissProduct_203a07addc77daefcbc44470c8a060f4(type, demandSource);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setMissProduct(Lcom/ironsource/sdk/data/SSAEnums$ProductType;Lcom/ironsource/sdk/data/DemandSource;)V");
        }
    }

    public void setOnWebViewControllerChangeListener(OnWebViewChangeListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setOnWebViewControllerChangeListener(Lcom/ironsource/sdk/listeners/OnWebViewChangeListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setOnWebViewControllerChangeListener(Lcom/ironsource/sdk/listeners/OnWebViewChangeListener;)V");
            safedk_IronSourceWebView_setOnWebViewControllerChangeListener_62249b7b6396f1fa6cce6840313ffbca(listener);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setOnWebViewControllerChangeListener(Lcom/ironsource/sdk/listeners/OnWebViewChangeListener;)V");
        }
    }

    public void setOrientationState(String orientation) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setOrientationState(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setOrientationState(Ljava/lang/String;)V");
            safedk_IronSourceWebView_setOrientationState_1b5f5b0e913543e65544c06a590c10b4(orientation);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setOrientationState(Ljava/lang/String;)V");
        }
    }

    public void setState(State state) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setState(Lcom/ironsource/sdk/controller/IronSourceWebView$State;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setState(Lcom/ironsource/sdk/controller/IronSourceWebView$State;)V");
            safedk_IronSourceWebView_setState_a7dae91f5b6be54b9f6b70c55be75284(state);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setState(Lcom/ironsource/sdk/controller/IronSourceWebView$State;)V");
        }
    }

    public void setVideoEventsListener(VideoEventsListener listener) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->setVideoEventsListener(Lcom/ironsource/sdk/controller/VideoEventsListener;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->setVideoEventsListener(Lcom/ironsource/sdk/controller/VideoEventsListener;)V");
            safedk_IronSourceWebView_setVideoEventsListener_f5b388db62509ece7c429cd1131777a1(listener);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->setVideoEventsListener(Lcom/ironsource/sdk/controller/VideoEventsListener;)V");
        }
    }

    public void showInterstitial(JSONObject showParams) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->showInterstitial(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->showInterstitial(Lorg/json/JSONObject;)V");
            safedk_IronSourceWebView_showInterstitial_ca5ab728ad4774fa707e5701f0a58535(showParams);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->showInterstitial(Lorg/json/JSONObject;)V");
        }
    }

    public void showOfferWall(Map<String, String> map) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->showOfferWall(Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->showOfferWall(Ljava/util/Map;)V");
            safedk_IronSourceWebView_showOfferWall_277db41320244f738b1dfa08918375a7(map);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->showOfferWall(Ljava/util/Map;)V");
        }
    }

    public void showRewardedVideo(JSONObject showParams) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->showRewardedVideo(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->showRewardedVideo(Lorg/json/JSONObject;)V");
            safedk_IronSourceWebView_showRewardedVideo_e8eafe7c4022e2b6b6e8fee82ce153ea(showParams);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->showRewardedVideo(Lorg/json/JSONObject;)V");
        }
    }

    public void unregisterConnectionReceiver(Context context) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->unregisterConnectionReceiver(Landroid/content/Context;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->unregisterConnectionReceiver(Landroid/content/Context;)V");
            safedk_IronSourceWebView_unregisterConnectionReceiver_2ab3682f4e9b718186f5313b5848a8a6(context);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->unregisterConnectionReceiver(Landroid/content/Context;)V");
        }
    }

    public void updateConsentInfo(JSONObject consentParams) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->updateConsentInfo(Lorg/json/JSONObject;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->updateConsentInfo(Lorg/json/JSONObject;)V");
            safedk_IronSourceWebView_updateConsentInfo_c873a586721685269bc53474d5e9f71f(consentParams);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->updateConsentInfo(Lorg/json/JSONObject;)V");
        }
    }

    public void viewableChange(boolean visibility, String webview) {
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;->viewableChange(ZLjava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.e)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView;->viewableChange(ZLjava/lang/String;)V");
            safedk_IronSourceWebView_viewableChange_a3f41eab9b596594508e4f95b8185d7b(visibility, webview);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView;->viewableChange(ZLjava/lang/String;)V");
        }
    }

    static void safedk_IronSourceWebView_clinit_53aeca73d66ab02996b9a3ea77e006e3() {
        mDebugMode = 0;
        IS_STORE = "is_store";
        IS_STORE_CLOSE = "is_store_close";
        WEBVIEW_TYPE = "webview_type";
        EXTERNAL_URL = "external_url";
        SECONDARY_WEB_VIEW = "secondary_web_view";
        DISPLAY_WEB_VIEW_INTENT = 0;
        OPEN_URL_INTENT = 1;
        APP_IDS = "appIds";
        REQUEST_ID = c.b;
        IS_INSTALLED = "isInstalled";
        RESULT = "result";
        JSON_KEY_SUCCESS = "success";
        JSON_KEY_FAIL = "fail";
    }

    private Map<String, String> safedk_IronSourceWebView_getExtraParamsByProduct_a1f167ab0cb183dad68eb2a0d8eb8d8d(SSAEnums.ProductType p0) {
        if (p0 == SSAEnums.ProductType.OfferWall) {
            return this.mOWExtraParameters;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private IronSourceWebView(Context p1, DemandSourceManager p2, StartTimeStats p3) {
        super(p1.getApplicationContext());
        Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView;-><init>(Landroid/content/Context;Lcom/ironsource/sdk/controller/DemandSourceManager;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/sdk/controller/IronSourceWebView;-><init>(Landroid/content/Context;Lcom/ironsource/sdk/controller/DemandSourceManager;)V")) {
            return;
        }
        super(p1.getApplicationContext());
        this.TAG = IronSourceWebView.class.getSimpleName();
        this.PUB_TAG = "IronSource";
        this.GENERIC_MESSAGE = "We're sorry, some error occurred. we will investigate it";
        this.mControllerKeyPressed = "interrupt";
        this.mHiddenForceCloseWidth = 50;
        this.mHiddenForceCloseHeight = 50;
        this.mHiddenForceCloseLocation = Constants.ForceClosePosition.TOP_RIGHT;
        this.mControllerState = SSAEnums.ControllerState.None;
        this.isKitkatAndAbove = null;
        this.mSavedStateLocker = new Object();
        this.mIsImmersive = false;
        this.mIsActivityThemeTranslucent = false;
        this.mProductParametersCollection = new ProductParametersCollection();
        this.mConnectionReceiver = new AnonymousClass7(this);
        com.ironsource.sdk.utils.Logger.i(this.TAG, "C'tor");
        this.mControllerCommandsQueue = new ArrayList<>();
        this.mCacheDirectory = initializeCacheDirectory(p1.getApplicationContext());
        this.mCurrentActivityContext = p1;
        this.mDemandSourceManager = p2;
        initLayout(this.mCurrentActivityContext);
        this.mSavedState = new AdUnitsState();
        this.downloadManager = getDownloadManager();
        this.downloadManager.setOnPreCacheCompletion(this);
        this.mWebChromeClient = new ChromeClient();
        setWebViewClient(new ViewClient());
        setWebChromeClient(this.mWebChromeClient);
        setWebViewSettings();
        addJavascriptInterface(createJSInterface(p1), Constants.JAVASCRIPT_INTERFACE_NAME);
        setDownloadListener(this);
        setOnTouchListener(new SupersonicWebViewTouchListener());
        this.mUiHandler = createMainThreadHandler();
    }

    JSInterface safedk_IronSourceWebView_createJSInterface_b3b750d7157a6a5458fe726954057bd6(Context p0) {
        return new JSInterface(p0);
    }

    Handler safedk_IronSourceWebView_createMainThreadHandler_29fe673bb109d8f71eddc003ab587742() {
        return new Handler(Looper.getMainLooper());
    }

    DownloadManager safedk_IronSourceWebView_getDownloadManager_6938ad9a8ae658e1b2c5ae0e883c5eda() {
        return DownloadManager.getInstance(this.mCacheDirectory);
    }

    String safedk_IronSourceWebView_initializeCacheDirectory_a4d5982fb6d027fffa643ac9368311b5(Context p0) {
        return IronSourceStorageUtils.initializeCacheDirectory(p0.getApplicationContext());
    }

    public void safedk_IronSourceWebView_addMoatJSInterface_617655bb8867ca670d60627374ff5556(MOATJSAdapter p0) {
        this.mMoatJsAdapter = p0;
    }

    public void safedk_IronSourceWebView_addPermissionsJSInterface_993ff819e5efd499c6a0159d73836ad3(PermissionsJSAdapter p0) {
        this.mPermissionsJsAdapter = p0;
    }

    public void safedk_IronSourceWebView_notifyLifeCycle_1c21658ec5ee1055563369cd474ba8f0(String p0, String p1) {
        String params = parseToJson(Constants.ParametersKeys.LIFE_CYCLE_EVENT, p1, Constants.ParametersKeys.PRODUCT_TYPE, p0, null, null, null, null, null, false);
        String script = generateJSToInject(Constants.JSMethods.ON_NATIVE_LIFE_CYCLE_EVENT, params);
        injectJavascript(script);
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class SupersonicWebViewTouchListener implements View.OnTouchListener {
        private SupersonicWebViewTouchListener() {
        }

        /* JADX WARN: Type inference failed for: r0v28, types: [com.ironsource.sdk.controller.IronSourceWebView$SupersonicWebViewTouchListener$1] */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            if (event.getAction() == 1) {
                float xTouch = event.getX();
                float yTouch = event.getY();
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "X:" + ((int) xTouch) + " Y:" + ((int) yTouch));
                int width = DeviceStatus.getDeviceWidth();
                int height = DeviceStatus.getDeviceHeight();
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "Width:" + width + " Height:" + height);
                int boundsTouchAreaX = SDKUtils.dpToPx(IronSourceWebView.access$400(IronSourceWebView.this));
                int boundsTouchAreaY = SDKUtils.dpToPx(IronSourceWebView.access$500(IronSourceWebView.this));
                int actualTouchX = 0;
                int actualTouchY = 0;
                if (Constants.ForceClosePosition.TOP_RIGHT.equalsIgnoreCase(IronSourceWebView.access$600(IronSourceWebView.this))) {
                    actualTouchX = width - ((int) xTouch);
                    actualTouchY = (int) yTouch;
                } else if (Constants.ForceClosePosition.TOP_LEFT.equalsIgnoreCase(IronSourceWebView.access$600(IronSourceWebView.this))) {
                    actualTouchX = (int) xTouch;
                    actualTouchY = (int) yTouch;
                } else if (Constants.ForceClosePosition.BOTTOM_RIGHT.equalsIgnoreCase(IronSourceWebView.access$600(IronSourceWebView.this))) {
                    actualTouchX = width - ((int) xTouch);
                    actualTouchY = height - ((int) yTouch);
                } else if (Constants.ForceClosePosition.BOTTOM_LEFT.equalsIgnoreCase(IronSourceWebView.access$600(IronSourceWebView.this))) {
                    actualTouchX = (int) xTouch;
                    actualTouchY = height - ((int) yTouch);
                }
                if (actualTouchX <= boundsTouchAreaX && actualTouchY <= boundsTouchAreaY) {
                    IronSourceWebView.access$702(IronSourceWebView.this, false);
                    if (IronSourceWebView.access$800(IronSourceWebView.this) != null) {
                        IronSourceWebView.access$800(IronSourceWebView.this).cancel();
                    }
                    IronSourceWebView.access$802(IronSourceWebView.this, new CountDownTimer(2000L, 500L) { // from class: com.ironsource.sdk.controller.IronSourceWebView.SupersonicWebViewTouchListener.1
                        @Override // android.os.CountDownTimer
                        public void onTick(long millisUntilFinished) {
                            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "Close Event Timer Tick " + millisUntilFinished);
                        }

                        @Override // android.os.CountDownTimer
                        public void onFinish() {
                            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "Close Event Timer Finish");
                            if (IronSourceWebView.access$700(IronSourceWebView.this)) {
                                IronSourceWebView.access$702(IronSourceWebView.this, false);
                            } else {
                                IronSourceWebView.this.engageEnd("forceClose");
                            }
                        }
                    }.start());
                    return false;
                }
                return false;
            }
            return false;
        }
    }

    private void safedk_IronSourceWebView_initLayout_e8e4d27d664599d2742fbdf1ea28bb1d(Context p0) {
        FrameLayout.LayoutParams coverScreenParams = new FrameLayout.LayoutParams(-1, -1);
        this.mControllerLayout = new FrameLayout(p0);
        this.mCustomViewContainer = new FrameLayout(p0);
        FrameLayout.LayoutParams fp = new FrameLayout.LayoutParams(-1, -1);
        this.mCustomViewContainer.setLayoutParams(fp);
        this.mCustomViewContainer.setVisibility(8);
        FrameLayout mContentView = new FrameLayout(p0);
        FrameLayout.LayoutParams lpChild2 = new FrameLayout.LayoutParams(-1, -1);
        mContentView.setLayoutParams(lpChild2);
        if (this != null) {
            mContentView.addView(this);
        }
        FrameLayout frameLayout = this.mControllerLayout;
        FrameLayout frameLayout2 = this.mCustomViewContainer;
        if (frameLayout2 != null) {
            frameLayout.addView(frameLayout2, coverScreenParams);
        }
        FrameLayout frameLayout3 = this.mControllerLayout;
        if (mContentView != null) {
            frameLayout3.addView(mContentView);
        }
    }

    private void safedk_IronSourceWebView_setWebViewSettings_c00cb1231f7337b71cb85a2c9a16edce() {
        WebSettings s = getSettings();
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                getSettings().setAllowFileAccessFromFileURLs(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        s.setBuiltInZoomControls(false);
        s.setJavaScriptEnabled(true);
        s.setSupportMultipleWindows(true);
        s.setJavaScriptCanOpenWindowsAutomatically(true);
        s.setGeolocationEnabled(true);
        s.setGeolocationDatabasePath("/data/data/org.itri.html5webview/databases/");
        s.setDomStorageEnabled(true);
        try {
            setDisplayZoomControls(s);
            setMediaPlaybackJellyBean(s);
        } catch (Throwable e2) {
            com.ironsource.sdk.utils.Logger.e(this.TAG, "setWebSettings - " + e2.toString());
        }
    }

    private void safedk_IronSourceWebView_setDisplayZoomControls_4d54923980b0bbf026e57184c016be33(WebSettings p0) {
        if (Build.VERSION.SDK_INT > 11) {
            p0.setDisplayZoomControls(false);
        }
    }

    public WebBackForwardList safedk_IronSourceWebView_saveState_7973ed9618ec6c0bd7326b0c0acd467c(Bundle p0) {
        return super.saveState(p0);
    }

    @SuppressLint({"NewApi"})
    private void safedk_IronSourceWebView_setMediaPlaybackJellyBean_334e08cc768f33c2f544a38c5902f0d7(WebSettings p0) {
        if (Build.VERSION.SDK_INT >= 17) {
            p0.setMediaPlaybackRequiresUserGesture(false);
        }
    }

    @SuppressLint({"NewApi"})
    private void safedk_IronSourceWebView_setWebDebuggingEnabled_60c8f5865ae432d77397bc6be061d28c() {
        if (Build.VERSION.SDK_INT >= 19) {
            setWebContentsDebuggingEnabled(true);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ironsource.sdk.controller.IronSourceWebView$1] */
    public void safedk_IronSourceWebView_downloadController_550cb93021ed88c6c8f1099905a99f31() {
        IronSourceStorageUtils.deleteFile(this.mCacheDirectory, "", Constants.MOBILE_CONTROLLER_HTML);
        String controllerUrl = SDKUtils.getControllerUrl();
        SSAFile indexHtml = new SSAFile(controllerUrl, "");
        this.mGlobalControllerTimer = new CountDownTimer(200000L, 1000L) { // from class: com.ironsource.sdk.controller.IronSourceWebView.1
            @Override // android.os.CountDownTimer
            public void onTick(long millisUntilFinished) {
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "Global Controller Timer Tick " + millisUntilFinished);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "Global Controller Timer Finish");
                IronSourceWebView.access$902(IronSourceWebView.this, true);
            }
        }.start();
        if (!this.downloadManager.isMobileControllerThreadLive()) {
            com.ironsource.sdk.utils.Logger.i(this.TAG, "Download Mobile Controller: " + controllerUrl);
            this.downloadManager.downloadMobileControllerFile(indexHtml);
        } else {
            com.ironsource.sdk.utils.Logger.i(this.TAG, "Download Mobile Controller: already alive");
        }
    }

    public void safedk_IronSourceWebView_setDebugMode_d13109a9dd3e10bfa1d1b30e633525d1(int p0) {
        mDebugMode = p0;
    }

    public int safedk_IronSourceWebView_getDebugMode_98d04b486622070f66cdc7024e433e7f() {
        return mDebugMode;
    }

    private boolean safedk_IronSourceWebView_shouldNotifyDeveloper_7d747a14f004d462c66282362c080cb1(String p0) {
        boolean z;
        if (TextUtils.isEmpty(p0)) {
            com.ironsource.sdk.utils.Logger.d(this.TAG, "Trying to trigger a listener - no product was found");
            return false;
        }
        if (p0.equalsIgnoreCase(SSAEnums.ProductType.Interstitial.toString())) {
            boolean shouldNotify = this.mDSInterstitialListener != null;
            z = shouldNotify;
        } else if (p0.equalsIgnoreCase(SSAEnums.ProductType.RewardedVideo.toString())) {
            boolean shouldNotify2 = this.mDSRewardedVideoListener != null;
            z = shouldNotify2;
        } else if (!p0.equalsIgnoreCase(SSAEnums.ProductType.OfferWall.toString()) && !p0.equalsIgnoreCase(SSAEnums.ProductType.OfferWallCredits.toString())) {
            z = false;
        } else {
            boolean shouldNotify3 = this.mOnOfferWallListener != null;
            z = shouldNotify3;
        }
        if (!z) {
            com.ironsource.sdk.utils.Logger.d(this.TAG, "Trying to trigger a listener - no listener was found for product " + p0);
        }
        return z;
    }

    public void safedk_IronSourceWebView_setOrientationState_1b5f5b0e913543e65544c06a590c10b4(String p0) {
        this.mOrientationState = p0;
    }

    public String safedk_IronSourceWebView_getOrientationState_7f45383c21472b7a5d2f9aa4deb598d8() {
        return this.mOrientationState;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class ViewClient extends WebViewClient {
        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(b.e, view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView$ViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            ironSourceNetworkBridge.webViewOnPageFinished(view, url);
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView$ViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            safedk_IronSourceWebView$ViewClient_onPageFinished_9eec267fc64e72a482997868deeb1e83(view, url);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView$ViewClient;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView$ViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            if (!DexBridge.isSDKEnabled(b.e)) {
                return (WebResourceResponse) DexBridge.generateEmptyObject("Landroid/webkit/WebResourceResponse;");
            }
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView$ViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            WebResourceResponse webResourceResponseSafedk_IronSourceWebView$ViewClient_shouldInterceptRequest_ae88c35ce429c4d162148c81ba112a7b = safedk_IronSourceWebView$ViewClient_shouldInterceptRequest_ae88c35ce429c4d162148c81ba112a7b(view, url);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView$ViewClient;->shouldInterceptRequest(Landroid/webkit/WebView;Ljava/lang/String;)Landroid/webkit/WebResourceResponse;");
            return CreativeInfoManager.onWebViewResponse(b.e, url, webResourceResponseSafedk_IronSourceWebView$ViewClient_shouldInterceptRequest_ae88c35ce429c4d162148c81ba112a7b);
        }

        private ViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            com.ironsource.sdk.utils.Logger.i("onPageStarted", url);
            super.onPageStarted(view, url, favicon);
        }

        public void safedk_IronSourceWebView$ViewClient_onPageFinished_9eec267fc64e72a482997868deeb1e83(WebView p0, String p1) {
            com.ironsource.sdk.utils.Logger.i("onPageFinished", p1);
            if (p1.contains("adUnit") || p1.contains("index.html")) {
                IronSourceWebView.this.pageFinished();
            }
            super.onPageFinished(p0, p1);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            com.ironsource.sdk.utils.Logger.i("onReceivedError", failingUrl + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + description);
            super.onReceivedError(view, errorCode, description, failingUrl);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            com.ironsource.sdk.utils.Logger.i("shouldOverrideUrlLoading", url);
            try {
                if (IronSourceWebView.this.handleSearchKeysURLs(url)) {
                    IronSourceWebView.this.interceptedUrlToStore();
                    return true;
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            return super.shouldOverrideUrlLoading(view, url);
        }

        public WebResourceResponse safedk_IronSourceWebView$ViewClient_shouldInterceptRequest_ae88c35ce429c4d162148c81ba112a7b(WebView p0, String p1) {
            com.ironsource.sdk.utils.Logger.i("shouldInterceptRequest", p1);
            boolean mraidCall = false;
            try {
                URL mUrl = new URL(p1);
                String file = mUrl.getFile();
                if (file.contains("mraid.js")) {
                    mraidCall = true;
                }
            } catch (MalformedURLException e) {
            }
            if (mraidCall) {
                String filePath = "file://" + IronSourceWebView.access$1000(IronSourceWebView.this) + File.separator + "mraid.js";
                File mraidFile = new File(filePath);
                try {
                    ironSourceFilesBridge.fileInputStreamCtor(mraidFile);
                    return new WebResourceResponse("text/javascript", "UTF-8", getClass().getResourceAsStream(filePath));
                } catch (FileNotFoundException e2) {
                }
            }
            return super.shouldInterceptRequest(p0, p1);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class ChromeClient extends WebChromeClient {
        private ChromeClient() {
        }

        @Override // android.webkit.WebChromeClient
        public boolean onCreateWindow(WebView view, boolean isDialog, boolean isUserGesture, Message resultMsg) {
            WebView childView = new WebView(view.getContext());
            childView.setWebChromeClient(this);
            childView.setWebViewClient(new FrameBustWebViewClient());
            WebView.WebViewTransport transport = (WebView.WebViewTransport) resultMsg.obj;
            transport.setWebView(childView);
            resultMsg.sendToTarget();
            com.ironsource.sdk.utils.Logger.i("onCreateWindow", "onCreateWindow");
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            com.ironsource.sdk.utils.Logger.i("MyApplication", consoleMessage.message() + " -- From line " + consoleMessage.lineNumber() + " of " + consoleMessage.sourceId());
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
            com.ironsource.sdk.utils.Logger.i("Test", "onShowCustomView");
            IronSourceWebView.this.setVisibility(8);
            if (IronSourceWebView.access$1200(IronSourceWebView.this) != null) {
                com.ironsource.sdk.utils.Logger.i("Test", "mCustomView != null");
                callback.onCustomViewHidden();
                return;
            }
            com.ironsource.sdk.utils.Logger.i("Test", "mCustomView == null");
            FrameLayout frameLayoutAccess$1300 = IronSourceWebView.access$1300(IronSourceWebView.this);
            if (view != null) {
                frameLayoutAccess$1300.addView(view);
            }
            IronSourceWebView.access$1202(IronSourceWebView.this, view);
            IronSourceWebView.access$1402(IronSourceWebView.this, callback);
            IronSourceWebView.access$1300(IronSourceWebView.this).setVisibility(0);
        }

        @Override // android.webkit.WebChromeClient
        public View getVideoLoadingProgressView() {
            FrameLayout frameLayout = new FrameLayout(IronSourceWebView.this.getCurrentActivityContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            com.ironsource.sdk.utils.Logger.i("Test", "onHideCustomView");
            if (IronSourceWebView.access$1200(IronSourceWebView.this) != null) {
                IronSourceWebView.access$1200(IronSourceWebView.this).setVisibility(8);
                IronSourceWebView.access$1300(IronSourceWebView.this).removeView(IronSourceWebView.access$1200(IronSourceWebView.this));
                IronSourceWebView.access$1202(IronSourceWebView.this, null);
                IronSourceWebView.access$1300(IronSourceWebView.this).setVisibility(8);
                IronSourceWebView.access$1400(IronSourceWebView.this).onCustomViewHidden();
                IronSourceWebView.this.setVisibility(0);
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class FrameBustWebViewClient extends WebViewClient {
        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, b.e);
            ironSourceCameraBridge.activityStartActivity(p0, p1);
        }

        public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
        }

        public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView view, String url) {
            super.onLoadResource(view, url);
            CreativeInfoManager.onResourceLoaded(b.e, view, url);
        }

        @Override // android.webkit.WebViewClient
        public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
            return CreativeInfoManager.onWebViewResponse(b.e, url, super.shouldInterceptRequest(view, url));
        }

        private FrameBustWebViewClient() {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Context ctx = IronSourceWebView.this.getCurrentActivityContext();
            Intent intent = new Intent(ctx, (Class<?>) OpenUrlActivity.class);
            safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, IronSourceWebView.EXTERNAL_URL, url);
            safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, IronSourceWebView.SECONDARY_WEB_VIEW, false);
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(ctx, intent);
            return true;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public class JSInterface {
        volatile int udiaResults = 0;

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, b.e);
            ironSourceCameraBridge.activityStartActivity(p0, p1);
        }

        public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
        }

        public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
        }

        public static Intent safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(Intent p0, String p1, int p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
        }

        public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
        }

        public JSInterface(Context context) {
        }

        @JavascriptInterface
        public void initController(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "initController(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            if (ssaObj.containsKey(Constants.ParametersKeys.STAGE)) {
                String stage = ssaObj.getString(Constants.ParametersKeys.STAGE);
                if (Constants.ParametersKeys.READY.equalsIgnoreCase(stage)) {
                    handleControllerStageReady();
                } else if (Constants.ParametersKeys.LOADED.equalsIgnoreCase(stage)) {
                    handleControllerStageLoaded();
                } else if (Constants.ParametersKeys.FAILED.equalsIgnoreCase(stage)) {
                    handleControllerStageFailed();
                } else {
                    com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "No STAGE mentioned! Should not get here!");
                }
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Build.VERSION.SDK_INT >= 16) {
                            try {
                                IronSourceWebView.this.getSettings().setAllowFileAccessFromFileURLs(false);
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                });
            }
        }

        void handleControllerStageLoaded() {
            IronSourceWebView.access$1502(IronSourceWebView.this, SSAEnums.ControllerState.Loaded);
        }

        void handleControllerStageReady() {
            IronSourceWebView.access$1502(IronSourceWebView.this, SSAEnums.ControllerState.Ready);
            IronSourceWebView.access$1600(IronSourceWebView.this).cancel();
            IronSourceWebView.access$1700(IronSourceWebView.this).cancel();
            IronSourceWebView.access$1800(IronSourceWebView.this);
            Collection<DemandSource> demandSourcesRV = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSources(SSAEnums.ProductType.RewardedVideo);
            for (DemandSource demandSource : demandSourcesRV) {
                if (demandSource.getDemandSourceInitState() == 1) {
                    IronSourceWebView.this.initRewardedVideo(IronSourceWebView.access$2000(IronSourceWebView.this), IronSourceWebView.access$2100(IronSourceWebView.this), demandSource, IronSourceWebView.access$2200(IronSourceWebView.this));
                }
            }
            Collection<DemandSource> demandSourcesIS = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSources(SSAEnums.ProductType.Interstitial);
            for (DemandSource demandSource2 : demandSourcesIS) {
                if (demandSource2.getDemandSourceInitState() == 1) {
                    IronSourceWebView.this.initInterstitial(IronSourceWebView.access$2300(IronSourceWebView.this), IronSourceWebView.access$2400(IronSourceWebView.this), demandSource2, IronSourceWebView.access$2500(IronSourceWebView.this));
                }
            }
            if (IronSourceWebView.access$2600(IronSourceWebView.this)) {
                IronSourceWebView.this.initOfferWall(IronSourceWebView.access$2700(IronSourceWebView.this), IronSourceWebView.access$2800(IronSourceWebView.this), IronSourceWebView.access$2900(IronSourceWebView.this), IronSourceWebView.access$3000(IronSourceWebView.this));
            }
            if (IronSourceWebView.access$3100(IronSourceWebView.this)) {
                IronSourceWebView.this.getOfferWallCredits(IronSourceWebView.access$3200(IronSourceWebView.this), IronSourceWebView.access$3300(IronSourceWebView.this), IronSourceWebView.access$3000(IronSourceWebView.this));
            }
            IronSourceWebView.this.restoreState(IronSourceWebView.access$3400(IronSourceWebView.this));
        }

        void handleControllerStageFailed() {
            IronSourceWebView.access$1502(IronSourceWebView.this, SSAEnums.ControllerState.Failed);
            Collection<DemandSource> demandSources = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSources(SSAEnums.ProductType.RewardedVideo);
            for (DemandSource demandSource : demandSources) {
                if (demandSource.getDemandSourceInitState() == 1) {
                    IronSourceWebView.access$3500(IronSourceWebView.this, SSAEnums.ProductType.RewardedVideo, demandSource.getDemandSourceName());
                }
            }
            Collection<DemandSource> demandSources2 = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSources(SSAEnums.ProductType.Interstitial);
            for (DemandSource demandSource2 : demandSources2) {
                if (demandSource2.getDemandSourceInitState() == 1) {
                    IronSourceWebView.access$3500(IronSourceWebView.this, SSAEnums.ProductType.Interstitial, demandSource2.getDemandSourceName());
                }
            }
            if (IronSourceWebView.access$2600(IronSourceWebView.this)) {
                IronSourceWebView.access$3500(IronSourceWebView.this, SSAEnums.ProductType.OfferWall, null);
            }
            if (IronSourceWebView.access$3100(IronSourceWebView.this)) {
                IronSourceWebView.access$3500(IronSourceWebView.this, SSAEnums.ProductType.OfferWallCredits, null);
            }
        }

        @JavascriptInterface
        public void alert(String message) {
        }

        @JavascriptInterface
        public void getDeviceStatus(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getDeviceStatus(" + value + ")");
            String successFunToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
            String failFunToCall = IronSourceWebView.access$3700(IronSourceWebView.this, value);
            Object[] objArr = new Object[2];
            Object[] resultArr = IronSourceWebView.access$3800(IronSourceWebView.this, IronSourceWebView.this.getContext());
            String params = (String) resultArr[0];
            boolean failed = ((Boolean) resultArr[1]).booleanValue();
            String funToCall = null;
            if (failed) {
                if (!TextUtils.isEmpty(failFunToCall)) {
                    funToCall = failFunToCall;
                }
            } else if (!TextUtils.isEmpty(successFunToCall)) {
                funToCall = successFunToCall;
            }
            if (!TextUtils.isEmpty(funToCall)) {
                String script = IronSourceWebView.access$3900(IronSourceWebView.this, funToCall, params, Constants.JSMethods.ON_GET_DEVICE_STATUS_SUCCESS, Constants.JSMethods.ON_GET_DEVICE_STATUS_FAIL);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        @JavascriptInterface
        public void setMixedContentAlwaysAllow(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "setMixedContentAlwaysAllow(" + value + ")");
            IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.2
                @Override // java.lang.Runnable
                public void run() {
                    if (Build.VERSION.SDK_INT >= 21) {
                        IronSourceWebView.this.getSettings().setMixedContentMode(0);
                    }
                }
            });
        }

        @JavascriptInterface
        public void setAllowFileAccessFromFileURLs(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "setAllowFileAccessFromFileURLs(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final boolean allow = ssaObj.getBoolean(Constants.ParametersKeys.ALLOW_FILE_ACCESS);
            IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.3
                @Override // java.lang.Runnable
                public void run() {
                    if (Build.VERSION.SDK_INT >= 16) {
                        try {
                            IronSourceWebView.this.getSettings().setAllowFileAccessFromFileURLs(allow);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            });
        }

        @JavascriptInterface
        public void getControllerConfig(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getControllerConfig(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            String successFunToCall = ssaObj.getString(IronSourceWebView.access$4100());
            if (!TextUtils.isEmpty(successFunToCall)) {
                String params = SDKUtils.getControllerConfig();
                String testerParameters = SDKUtils.getTesterParameters();
                if (areTesterParametersValid(testerParameters)) {
                    try {
                        params = addTesterParametersToConfig(params, testerParameters);
                    } catch (JSONException e) {
                        com.ironsource.sdk.utils.Logger.d(IronSourceWebView.access$300(IronSourceWebView.this), "getControllerConfig Error while parsing Tester AB Group parameters");
                    }
                }
                String script = IronSourceWebView.access$4200(IronSourceWebView.this, successFunToCall, params);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        @JavascriptInterface
        public String addTesterParametersToConfig(String originalConfiguration, String testerParameters) throws JSONException {
            JSONObject config = new JSONObject(originalConfiguration);
            JSONObject testerParams = new JSONObject(testerParameters);
            config.putOpt("testerABGroup", testerParams.get("testerABGroup"));
            config.putOpt("testFriendlyName", testerParams.get("testFriendlyName"));
            return config.toString();
        }

        @JavascriptInterface
        public boolean areTesterParametersValid(String testerParameters) {
            if (!TextUtils.isEmpty(testerParameters) && !testerParameters.contains("-1")) {
                try {
                    JSONObject testerParams = new JSONObject(testerParameters);
                    if (!testerParams.getString("testerABGroup").isEmpty() && !testerParams.getString("testFriendlyName").isEmpty()) {
                        return true;
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return false;
        }

        @JavascriptInterface
        public void getApplicationInfo(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getApplicationInfo(" + value + ")");
            String successFunToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
            String failFunToCall = IronSourceWebView.access$3700(IronSourceWebView.this, value);
            SSAObj ssaObj = new SSAObj(value);
            String product = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
            String demandSourceName = ssaObj.getString("demandSourceName");
            String funToCall = null;
            Object[] objArr = new Object[2];
            Object[] resultArr = IronSourceWebView.access$4300(IronSourceWebView.this, product, demandSourceName);
            String params = (String) resultArr[0];
            boolean failed = ((Boolean) resultArr[1]).booleanValue();
            if (failed) {
                if (!TextUtils.isEmpty(failFunToCall)) {
                    funToCall = failFunToCall;
                }
            } else if (!TextUtils.isEmpty(successFunToCall)) {
                funToCall = successFunToCall;
            }
            if (!TextUtils.isEmpty(funToCall)) {
                String script = IronSourceWebView.access$3900(IronSourceWebView.this, funToCall, params, Constants.JSMethods.ON_GET_APPLICATION_INFO_SUCCESS, Constants.JSMethods.ON_GET_APPLICATION_INFO_FAIL);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        @JavascriptInterface
        public void checkInstalledApps(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "checkInstalledApps(" + value + ")");
            String successFunToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
            String failFunToCall = IronSourceWebView.access$3700(IronSourceWebView.this, value);
            String funToCall = null;
            SSAObj ssaObj = new SSAObj(value);
            String appIdsString = ssaObj.getString(IronSourceWebView.APP_IDS);
            String requestIdString = ssaObj.getString(IronSourceWebView.REQUEST_ID);
            Object[] resultArr = IronSourceWebView.access$4400(IronSourceWebView.this, appIdsString, requestIdString);
            String params = (String) resultArr[0];
            boolean failed = ((Boolean) resultArr[1]).booleanValue();
            if (failed) {
                if (!TextUtils.isEmpty(failFunToCall)) {
                    funToCall = failFunToCall;
                }
            } else if (!TextUtils.isEmpty(successFunToCall)) {
                funToCall = successFunToCall;
            }
            if (!TextUtils.isEmpty(funToCall)) {
                String script = IronSourceWebView.access$3900(IronSourceWebView.this, funToCall, params, Constants.JSMethods.ON_CHECK_INSTALLED_APPS_SUCCESS, Constants.JSMethods.ON_CHECK_INSTALLED_APPS_FAIL);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        @JavascriptInterface
        public void saveFile(String value) {
            String folder;
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "saveFile(" + value + ")");
            SSAFile ssaFile = new SSAFile(value);
            if (DeviceStatus.getAvailableMemorySizeInMegaBytes(IronSourceWebView.access$1000(IronSourceWebView.this)) <= 0) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, DownloadManager.NO_DISK_SPACE, null);
                return;
            }
            if (!SDKUtils.isExternalStorageAvailable()) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, DownloadManager.STORAGE_UNAVAILABLE, null);
                return;
            }
            if (IronSourceStorageUtils.isFileCached(IronSourceWebView.access$1000(IronSourceWebView.this), ssaFile)) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, DownloadManager.FILE_ALREADY_EXIST, null);
                return;
            }
            if (!ConnectivityService.isConnected(IronSourceWebView.this.getContext())) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, DownloadManager.NO_NETWORK_CONNECTION, null);
                return;
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            String lastUpdateTimeObj = ssaFile.getLastUpdateTime();
            if (lastUpdateTimeObj != null) {
                String lastUpdateTimeStr = String.valueOf(lastUpdateTimeObj);
                if (!TextUtils.isEmpty(lastUpdateTimeStr)) {
                    String path = ssaFile.getPath();
                    if (path.contains("/")) {
                        String[] splitArr = ssaFile.getPath().split("/");
                        folder = splitArr[splitArr.length - 1];
                    } else {
                        folder = path;
                    }
                    IronSourceSharedPrefHelper.getSupersonicPrefHelper().setCampaignLastUpdate(folder, lastUpdateTimeStr);
                }
            }
            IronSourceWebView.access$4600(IronSourceWebView.this).downloadFile(ssaFile);
        }

        @JavascriptInterface
        public void adUnitsReady(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "adUnitsReady(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            final AdUnitsReady adUnitsReady = new AdUnitsReady(value);
            if (!adUnitsReady.isNumOfAdUnitsExist()) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.NUM_OF_AD_UNITS_DO_NOT_EXIST, null);
                return;
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            final String product = adUnitsReady.getProductType();
            if (IronSourceWebView.access$4700(IronSourceWebView.this, product)) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.4
                    @Override // java.lang.Runnable
                    public void run() {
                        int adUnits = Integer.parseInt(adUnitsReady.getNumOfAdUnits());
                        if (product.equalsIgnoreCase(SSAEnums.ProductType.RewardedVideo.toString())) {
                            if (adUnits > 0) {
                                Log.d(IronSourceWebView.access$300(IronSourceWebView.this), "onRVInitSuccess()");
                                IronSourceWebView.access$2200(IronSourceWebView.this).onAdProductInitSuccess(SSAEnums.ProductType.RewardedVideo, demandSourceName, adUnitsReady);
                            } else {
                                IronSourceWebView.access$2200(IronSourceWebView.this).onRVNoMoreOffers(demandSourceName);
                            }
                        }
                    }
                });
            }
        }

        @JavascriptInterface
        public void deleteFolder(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "deleteFolder(" + value + ")");
            SSAFile file = new SSAFile(value);
            if (!IronSourceStorageUtils.isPathExist(IronSourceWebView.access$1000(IronSourceWebView.this), file.getPath())) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.FOLDER_NOT_EXIST_MSG, "1");
            } else {
                boolean result = IronSourceStorageUtils.deleteFolder(IronSourceWebView.access$1000(IronSourceWebView.this), file.getPath());
                IronSourceWebView.access$4500(IronSourceWebView.this, value, result, null, null);
            }
        }

        @JavascriptInterface
        public void deleteFile(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "deleteFile(" + value + ")");
            SSAFile file = new SSAFile(value);
            if (!IronSourceStorageUtils.isPathExist(IronSourceWebView.access$1000(IronSourceWebView.this), file.getPath())) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.FILE_NOT_EXIST_MSG, "1");
            } else {
                boolean result = IronSourceStorageUtils.deleteFile(IronSourceWebView.access$1000(IronSourceWebView.this), file.getPath(), file.getFile());
                IronSourceWebView.access$4500(IronSourceWebView.this, value, result, null, null);
            }
        }

        @JavascriptInterface
        public void displayWebView(String value) {
            Intent intent;
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "displayWebView(" + value + ")");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            SSAObj ssaObj = new SSAObj(value);
            boolean display = ((Boolean) ssaObj.get("display")).booleanValue();
            String productType = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
            boolean isStandaloneView = ssaObj.getBoolean(Constants.ParametersKeys.IS_STANDALONE_VIEW);
            String demandSourceName = ssaObj.getString("demandSourceName");
            boolean isRewardedVideo = false;
            if (display) {
                IronSourceWebView.access$4802(IronSourceWebView.this, ssaObj.getBoolean(Constants.ParametersKeys.IMMERSIVE));
                IronSourceWebView.access$4902(IronSourceWebView.this, ssaObj.getBoolean(Constants.ParametersKeys.ACTIVITY_THEME_TRANSLUCENT));
                if (IronSourceWebView.this.getState() != State.Display) {
                    IronSourceWebView.this.setState(State.Display);
                    com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "State: " + IronSourceWebView.access$5000(IronSourceWebView.this));
                    Context context = IronSourceWebView.this.getCurrentActivityContext();
                    String orientation = IronSourceWebView.this.getOrientationState();
                    int rotation = DeviceStatus.getApplicationRotation(context);
                    if (isStandaloneView) {
                        ControllerView controllerView = new ControllerView(context);
                        FrameLayout frameLayoutAccess$5100 = IronSourceWebView.access$5100(IronSourceWebView.this);
                        if (frameLayoutAccess$5100 != null) {
                            controllerView.addView(frameLayoutAccess$5100);
                        }
                        controllerView.showInterstitial(IronSourceWebView.this);
                        return;
                    }
                    if (IronSourceWebView.access$4900(IronSourceWebView.this)) {
                        intent = new Intent(context, (Class<?>) InterstitialActivity.class);
                    } else {
                        intent = new Intent(context, (Class<?>) ControllerActivity.class);
                    }
                    if (SSAEnums.ProductType.RewardedVideo.toString().equalsIgnoreCase(productType)) {
                        if ("application".equals(orientation)) {
                            orientation = SDKUtils.translateRequestedOrientation(DeviceStatus.getActivityRequestedOrientation(IronSourceWebView.this.getCurrentActivityContext()));
                        }
                        isRewardedVideo = true;
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, Constants.ParametersKeys.PRODUCT_TYPE, SSAEnums.ProductType.RewardedVideo.toString());
                        IronSourceWebView.access$3400(IronSourceWebView.this).adOpened(SSAEnums.ProductType.RewardedVideo.ordinal());
                        IronSourceWebView.access$3400(IronSourceWebView.this).setDisplayedDemandSourceName(demandSourceName);
                    } else if (SSAEnums.ProductType.OfferWall.toString().equalsIgnoreCase(productType)) {
                        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, Constants.ParametersKeys.PRODUCT_TYPE, SSAEnums.ProductType.OfferWall.toString());
                        IronSourceWebView.access$3400(IronSourceWebView.this).adOpened(SSAEnums.ProductType.OfferWall.ordinal());
                    } else if (SSAEnums.ProductType.Interstitial.toString().equalsIgnoreCase(productType) && "application".equals(orientation)) {
                        orientation = SDKUtils.translateRequestedOrientation(DeviceStatus.getActivityRequestedOrientation(IronSourceWebView.this.getCurrentActivityContext()));
                    }
                    if (isRewardedVideo && IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.RewardedVideo.toString())) {
                        IronSourceWebView.access$2200(IronSourceWebView.this).onAdProductOpen(SSAEnums.ProductType.RewardedVideo, demandSourceName);
                    }
                    safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 536870912);
                    safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, Constants.ParametersKeys.IMMERSIVE, IronSourceWebView.access$4800(IronSourceWebView.this));
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, Constants.ParametersKeys.ORIENTATION_SET_FLAG, orientation);
                    safedk_Intent_putExtra_b31e690a1e346846dff74fe73f780049(intent, Constants.ParametersKeys.ROTATION_SET_FLAG, rotation);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    return;
                }
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "State: " + IronSourceWebView.access$5000(IronSourceWebView.this));
                return;
            }
            IronSourceWebView.this.setState(State.Gone);
            IronSourceWebView.access$5200(IronSourceWebView.this);
        }

        @JavascriptInterface
        public void getOrientation(String value) {
            String funToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
            String params = SDKUtils.getOrientation(IronSourceWebView.this.getCurrentActivityContext()).toString();
            if (!TextUtils.isEmpty(funToCall)) {
                String script = IronSourceWebView.access$3900(IronSourceWebView.this, funToCall, params, Constants.JSMethods.ON_GET_ORIENTATION_SUCCESS, Constants.JSMethods.ON_GET_ORIENTATION_FAIL);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        @JavascriptInterface
        public void setOrientation(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "setOrientation(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            String orientation = ssaObj.getString("orientation");
            IronSourceWebView.this.setOrientationState(orientation);
            int rotation = DeviceStatus.getApplicationRotation(IronSourceWebView.this.getCurrentActivityContext());
            if (IronSourceWebView.access$5300(IronSourceWebView.this) != null) {
                IronSourceWebView.access$5300(IronSourceWebView.this).onOrientationChanged(orientation, rotation);
            }
        }

        @JavascriptInterface
        public void getCachedFilesMap(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getCachedFilesMap(" + value + ")");
            String funToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
            if (!TextUtils.isEmpty(funToCall)) {
                SSAObj ssaObj = new SSAObj(value);
                if (!ssaObj.containsKey("path")) {
                    IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.PATH_KEY_DOES_NOT_EXIST, null);
                    return;
                }
                String mapPath = (String) ssaObj.get("path");
                if (!IronSourceStorageUtils.isPathExist(IronSourceWebView.access$1000(IronSourceWebView.this), mapPath)) {
                    IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.PATH_FILE_DOES_NOT_EXIST_ON_DISK, null);
                    return;
                }
                String fileSystmeMap = IronSourceStorageUtils.getCachedFilesMap(IronSourceWebView.access$1000(IronSourceWebView.this), mapPath);
                String script = IronSourceWebView.access$3900(IronSourceWebView.this, funToCall, fileSystmeMap, Constants.JSMethods.ON_GET_CACHED_FILES_MAP_SUCCESS, Constants.JSMethods.ON_GET_CACHED_FILES_MAP_FAIL);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        private void callJavaScriptFunction(String funToCall, String params) {
            if (!TextUtils.isEmpty(funToCall)) {
                String script = IronSourceWebView.access$4200(IronSourceWebView.this, funToCall, params);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        @JavascriptInterface
        public void getDemandSourceState(String value) {
            String funToCall;
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getMediationState(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            String demandSourceName = ssaObj.getString("demandSourceName");
            String product = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
            if (product != null && demandSourceName != null) {
                try {
                    SSAEnums.ProductType productType = SDKUtils.getProductType(product);
                    if (productType != null) {
                        DemandSource demandSource = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSourceByName(productType, demandSourceName);
                        JSONObject obj = new JSONObject();
                        obj.put(Constants.ParametersKeys.PRODUCT_TYPE, product);
                        obj.put("demandSourceName", demandSourceName);
                        if (demandSource != null && !demandSource.isMediationState(-1)) {
                            funToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
                            obj.put("state", demandSource.getMediationState());
                        } else {
                            funToCall = IronSourceWebView.access$3700(IronSourceWebView.this, value);
                        }
                        callJavaScriptFunction(funToCall, obj.toString());
                    }
                } catch (Exception ex) {
                    IronSourceWebView.access$4500(IronSourceWebView.this, value, false, ex.getMessage(), null);
                    ex.printStackTrace();
                }
            }
        }

        @JavascriptInterface
        public void adCredited(final String value) {
            final String appKey;
            final String userId;
            Log.d(IronSourceWebView.access$5400(IronSourceWebView.this), "adCredited(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            String creditsStr = ssaObj.getString(Constants.ParametersKeys.CREDITS);
            final int credits = creditsStr != null ? Integer.parseInt(creditsStr) : 0;
            String totalCreditsStr = ssaObj.getString(Constants.ParametersKeys.TOTAL);
            final int totalCredits = totalCreditsStr != null ? Integer.parseInt(totalCreditsStr) : 0;
            final String demandSourceName = ssaObj.getString("demandSourceName");
            final String product = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
            boolean isExternalPoll = ssaObj.getBoolean("externalPoll");
            boolean totalCreditsFlag = false;
            String latestCompeltionsTime = null;
            boolean md5Signature = false;
            if (isExternalPoll) {
                appKey = IronSourceWebView.access$3200(IronSourceWebView.this);
                userId = IronSourceWebView.access$3300(IronSourceWebView.this);
            } else {
                appKey = IronSourceWebView.access$2700(IronSourceWebView.this);
                userId = IronSourceWebView.access$2800(IronSourceWebView.this);
            }
            if (product.equalsIgnoreCase(SSAEnums.ProductType.OfferWall.toString())) {
                if (ssaObj.isNull("signature") || ssaObj.isNull("timestamp") || ssaObj.isNull("totalCreditsFlag")) {
                    IronSourceWebView.access$4500(IronSourceWebView.this, value, false, "One of the keys are missing: signature/timestamp/totalCreditsFlag", null);
                    return;
                }
                String controllerMD5 = ssaObj.getString("signature");
                StringBuilder sig = new StringBuilder().append(totalCreditsStr).append(appKey).append(userId);
                String localMD5 = SDKUtils.getMD5(sig.toString());
                if (controllerMD5.equalsIgnoreCase(localMD5)) {
                    md5Signature = true;
                } else {
                    IronSourceWebView.access$4500(IronSourceWebView.this, value, false, "Controller signature is not equal to SDK signature", null);
                }
                totalCreditsFlag = ssaObj.getBoolean("totalCreditsFlag");
                latestCompeltionsTime = ssaObj.getString("timestamp");
            }
            if (IronSourceWebView.access$4700(IronSourceWebView.this, product)) {
                final boolean mTotalCreditsFlag = totalCreditsFlag;
                final String mlatestCompeltionsTime = latestCompeltionsTime;
                final boolean mMd5Signature = md5Signature;
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.5
                    @Override // java.lang.Runnable
                    public void run() {
                        if (product.equalsIgnoreCase(SSAEnums.ProductType.RewardedVideo.toString())) {
                            IronSourceWebView.access$2200(IronSourceWebView.this).onRVAdCredited(demandSourceName, credits);
                            return;
                        }
                        if (product.equalsIgnoreCase(SSAEnums.ProductType.OfferWall.toString()) && mMd5Signature && IronSourceWebView.access$3000(IronSourceWebView.this).onOWAdCredited(credits, totalCredits, mTotalCreditsFlag) && !TextUtils.isEmpty(mlatestCompeltionsTime)) {
                            boolean result = IronSourceSharedPrefHelper.getSupersonicPrefHelper().setLatestCompeltionsTime(mlatestCompeltionsTime, appKey, userId);
                            if (result) {
                                IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
                            } else {
                                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, "Time Stamp could not be stored", null);
                            }
                        }
                    }
                });
            }
        }

        @JavascriptInterface
        public void removeCloseEventHandler(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "removeCloseEventHandler(" + value + ")");
            if (IronSourceWebView.access$800(IronSourceWebView.this) != null) {
                IronSourceWebView.access$800(IronSourceWebView.this).cancel();
            }
            IronSourceWebView.access$702(IronSourceWebView.this, true);
        }

        @JavascriptInterface
        public void onGetDeviceStatusSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetDeviceStatusSuccess(" + value + ")");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_GET_DEVICE_STATUS_SUCCESS, value);
        }

        @JavascriptInterface
        public void onGetDeviceStatusFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetDeviceStatusFail(" + value + ")");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_GET_DEVICE_STATUS_FAIL, value);
        }

        @JavascriptInterface
        public void onInitRewardedVideoSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onInitRewardedVideoSuccess(" + value + ")");
            SSABCParameters ssaBCParameters = new SSABCParameters(value);
            IronSourceSharedPrefHelper.getSupersonicPrefHelper().setSSABCParameters(ssaBCParameters);
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_INIT_REWARDED_VIDEO_SUCCESS, value);
        }

        @JavascriptInterface
        public void onInitRewardedVideoFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onInitRewardedVideoFail(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            DemandSource demandSource = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSourceByName(SSAEnums.ProductType.RewardedVideo, demandSourceName);
            if (demandSource != null) {
                demandSource.setDemandSourceInitState(3);
            }
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.RewardedVideo.toString())) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.6
                    @Override // java.lang.Runnable
                    public void run() {
                        String toSend = message;
                        if (toSend == null) {
                            toSend = "We're sorry, some error occurred. we will investigate it";
                        }
                        Log.d(IronSourceWebView.access$300(IronSourceWebView.this), "onRVInitFail(message:" + toSend + ")");
                        IronSourceWebView.access$2200(IronSourceWebView.this).onAdProductInitFailed(SSAEnums.ProductType.RewardedVideo, demandSourceName, toSend);
                    }
                });
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_INIT_REWARDED_VIDEO_FAIL, value);
        }

        @JavascriptInterface
        public void onGetApplicationInfoSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetApplicationInfoSuccess(" + value + ")");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_GET_APPLICATION_INFO_SUCCESS, value);
        }

        @JavascriptInterface
        public void onGetApplicationInfoFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetApplicationInfoFail(" + value + ")");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_GET_APPLICATION_INFO_FAIL, value);
        }

        @JavascriptInterface
        public void onShowRewardedVideoSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onShowRewardedVideoSuccess(" + value + ")");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_SHOW_REWARDED_VIDEO_SUCCESS, value);
        }

        @JavascriptInterface
        public void onShowRewardedVideoFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onShowRewardedVideoFail(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.RewardedVideo.toString())) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.7
                    @Override // java.lang.Runnable
                    public void run() {
                        String toSend = message;
                        if (toSend == null) {
                            toSend = "We're sorry, some error occurred. we will investigate it";
                        }
                        Log.d(IronSourceWebView.access$300(IronSourceWebView.this), "onRVShowFail(message:" + message + ")");
                        IronSourceWebView.access$2200(IronSourceWebView.this).onRVShowFail(demandSourceName, toSend);
                    }
                });
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_SHOW_REWARDED_VIDEO_FAIL, value);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetCachedFilesMapSuccess(" + value + ")");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_GET_CACHED_FILES_MAP_SUCCESS, value);
        }

        @JavascriptInterface
        public void onGetCachedFilesMapFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetCachedFilesMapFail(" + value + ")");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_GET_CACHED_FILES_MAP_FAIL, value);
        }

        @JavascriptInterface
        public void onShowOfferWallSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onShowOfferWallSuccess(" + value + ")");
            IronSourceWebView.access$3400(IronSourceWebView.this).adOpened(SSAEnums.ProductType.OfferWall.ordinal());
            final String placementId = SDKUtils.getValueFromJsonObject(value, "placementId");
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.OfferWall.toString())) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.8
                    @Override // java.lang.Runnable
                    public void run() {
                        IronSourceWebView.access$3000(IronSourceWebView.this).onOWShowSuccess(placementId);
                    }
                });
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_SHOW_OFFER_WALL_SUCCESS, value);
        }

        @JavascriptInterface
        public void onShowOfferWallFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onShowOfferWallFail(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.OfferWall.toString())) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.9
                    @Override // java.lang.Runnable
                    public void run() {
                        String toSend = message;
                        if (toSend == null) {
                            toSend = "We're sorry, some error occurred. we will investigate it";
                        }
                        IronSourceWebView.access$3000(IronSourceWebView.this).onOWShowFail(toSend);
                    }
                });
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_SHOW_OFFER_WALL_FAIL, value);
        }

        @JavascriptInterface
        public void onInitInterstitialSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onInitInterstitialSuccess()");
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_INIT_INTERSTITIAL_SUCCESS, "true");
            SSAObj ssaObj = new SSAObj(value);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            if (TextUtils.isEmpty(demandSourceName)) {
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onInitInterstitialSuccess failed with no demand source");
            } else if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.Interstitial.toString())) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.10
                    @Override // java.lang.Runnable
                    public void run() {
                        Log.d(IronSourceWebView.access$300(IronSourceWebView.this), "onInterstitialInitSuccess()");
                        IronSourceWebView.access$2500(IronSourceWebView.this).onAdProductInitSuccess(SSAEnums.ProductType.Interstitial, demandSourceName, null);
                    }
                });
            }
        }

        @JavascriptInterface
        public void onInitInterstitialFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onInitInterstitialFail(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            if (TextUtils.isEmpty(demandSourceName)) {
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onInitInterstitialSuccess failed with no demand source");
                return;
            }
            DemandSource demandSource = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSourceByName(SSAEnums.ProductType.Interstitial, demandSourceName);
            if (demandSource != null) {
                demandSource.setDemandSourceInitState(3);
            }
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.Interstitial.toString())) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.11
                    @Override // java.lang.Runnable
                    public void run() {
                        String toSend = message;
                        if (toSend == null) {
                            toSend = "We're sorry, some error occurred. we will investigate it";
                        }
                        Log.d(IronSourceWebView.access$300(IronSourceWebView.this), "onInterstitialInitFail(message:" + toSend + ")");
                        IronSourceWebView.access$2500(IronSourceWebView.this).onAdProductInitFailed(SSAEnums.ProductType.Interstitial, demandSourceName, toSend);
                    }
                });
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_INIT_INTERSTITIAL_FAIL, value);
        }

        private void setInterstitialAvailability(String demandSourceName, boolean isAvailable) {
            DemandSource demandSource = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSourceByName(SSAEnums.ProductType.Interstitial, demandSourceName);
            if (demandSource != null) {
                demandSource.setAvailabilityState(isAvailable);
            }
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.Interstitial.toString())) {
                IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_INTERSTITIAL_AVAILABILITY, String.valueOf(isAvailable + " with demand " + demandSourceName));
            }
        }

        @JavascriptInterface
        public void adClicked(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "adClicked(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            String productType = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            if (!TextUtils.isEmpty(demandSourceName)) {
                final SSAEnums.ProductType eProductType = IronSourceWebView.access$5600(IronSourceWebView.this, productType);
                final DSAdProductListener listener = IronSourceWebView.access$5700(IronSourceWebView.this, eProductType);
                if (eProductType != null && listener != null) {
                    IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.12
                        @Override // java.lang.Runnable
                        public void run() {
                            listener.onAdProductClick(eProductType, demandSourceName);
                        }
                    });
                }
            }
        }

        @JavascriptInterface
        public void onShowInterstitialSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onShowInterstitialSuccess(" + value + ")");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            SSAObj ssaObj = new SSAObj(value);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            if (TextUtils.isEmpty(demandSourceName)) {
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onShowInterstitialSuccess called with no demand");
                return;
            }
            IronSourceWebView.access$3400(IronSourceWebView.this).adOpened(SSAEnums.ProductType.Interstitial.ordinal());
            IronSourceWebView.access$3400(IronSourceWebView.this).setDisplayedDemandSourceName(demandSourceName);
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.Interstitial.toString())) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.13
                    @Override // java.lang.Runnable
                    public void run() {
                        IronSourceWebView.access$2500(IronSourceWebView.this).onAdProductOpen(SSAEnums.ProductType.Interstitial, demandSourceName);
                        IronSourceWebView.access$2500(IronSourceWebView.this).onInterstitialShowSuccess(demandSourceName);
                    }
                });
                IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_SHOW_INTERSTITIAL_SUCCESS, value);
            }
            setInterstitialAvailability(demandSourceName, false);
        }

        @JavascriptInterface
        public void onInitOfferWallSuccess(String value) {
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_INIT_OFFERWALL_SUCCESS, "true");
            IronSourceWebView.access$3400(IronSourceWebView.this).setOfferwallInitSuccess(true);
            if (IronSourceWebView.access$3400(IronSourceWebView.this).reportInitOfferwall()) {
                IronSourceWebView.access$3400(IronSourceWebView.this).setOfferwallReportInit(false);
                if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.OfferWall.toString())) {
                    IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.14
                        @Override // java.lang.Runnable
                        public void run() {
                            Log.d(IronSourceWebView.access$300(IronSourceWebView.this), "onOfferWallInitSuccess()");
                            IronSourceWebView.access$3000(IronSourceWebView.this).onOfferwallInitSuccess();
                        }
                    });
                }
            }
        }

        @JavascriptInterface
        public void onInitOfferWallFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onInitOfferWallFail(" + value + ")");
            IronSourceWebView.access$3400(IronSourceWebView.this).setOfferwallInitSuccess(false);
            SSAObj ssaObj = new SSAObj(value);
            final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
            if (IronSourceWebView.access$3400(IronSourceWebView.this).reportInitOfferwall()) {
                IronSourceWebView.access$3400(IronSourceWebView.this).setOfferwallReportInit(false);
                if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.OfferWall.toString())) {
                    IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.15
                        @Override // java.lang.Runnable
                        public void run() {
                            String toSend = message;
                            if (toSend == null) {
                                toSend = "We're sorry, some error occurred. we will investigate it";
                            }
                            Log.d(IronSourceWebView.access$300(IronSourceWebView.this), "onOfferWallInitFail(message:" + toSend + ")");
                            IronSourceWebView.access$3000(IronSourceWebView.this).onOfferwallInitFail(toSend);
                        }
                    });
                }
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_INIT_OFFERWALL_FAIL, value);
        }

        @JavascriptInterface
        public void onLoadInterstitialSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onLoadInterstitialSuccess(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            setInterstitialAvailability(demandSourceName, true);
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.Interstitial.toString())) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.16
                    @Override // java.lang.Runnable
                    public void run() {
                        IronSourceWebView.access$2500(IronSourceWebView.this).onInterstitialLoadSuccess(demandSourceName);
                    }
                });
            }
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_LOAD_INTERSTITIAL_SUCCESS, "true");
        }

        @JavascriptInterface
        public void onLoadInterstitialFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onLoadInterstitialFail(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            if (!TextUtils.isEmpty(demandSourceName)) {
                if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.Interstitial.toString())) {
                    IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.17
                        @Override // java.lang.Runnable
                        public void run() {
                            String toSend = message;
                            if (toSend == null) {
                                toSend = "We're sorry, some error occurred. we will investigate it";
                            }
                            IronSourceWebView.access$2500(IronSourceWebView.this).onInterstitialLoadFailed(demandSourceName, toSend);
                        }
                    });
                }
                IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_LOAD_INTERSTITIAL_FAIL, "true");
            }
        }

        @JavascriptInterface
        public void onShowInterstitialFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onShowInterstitialFail(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            if (!TextUtils.isEmpty(demandSourceName)) {
                setInterstitialAvailability(demandSourceName, false);
                if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.Interstitial.toString())) {
                    IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.18
                        @Override // java.lang.Runnable
                        public void run() {
                            String toSend = message;
                            if (toSend == null) {
                                toSend = "We're sorry, some error occurred. we will investigate it";
                            }
                            IronSourceWebView.access$2500(IronSourceWebView.this).onInterstitialShowFailed(demandSourceName, toSend);
                        }
                    });
                }
                IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_SHOW_INTERSTITIAL_FAIL, value);
            }
        }

        @JavascriptInterface
        public void onGenericFunctionSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGenericFunctionSuccess(" + value + ")");
            if (IronSourceWebView.access$5800(IronSourceWebView.this) == null) {
                com.ironsource.sdk.utils.Logger.d(IronSourceWebView.access$300(IronSourceWebView.this), "genericFunctionListener was not found");
            } else {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.19
                    @Override // java.lang.Runnable
                    public void run() {
                        IronSourceWebView.access$5800(IronSourceWebView.this).onGFSuccess();
                    }
                });
                IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            }
        }

        @JavascriptInterface
        public void onGenericFunctionFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGenericFunctionFail(" + value + ")");
            if (IronSourceWebView.access$5800(IronSourceWebView.this) == null) {
                com.ironsource.sdk.utils.Logger.d(IronSourceWebView.access$300(IronSourceWebView.this), "genericFunctionListener was not found");
                return;
            }
            SSAObj ssaObj = new SSAObj(value);
            final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
            IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.20
                @Override // java.lang.Runnable
                public void run() {
                    IronSourceWebView.access$5800(IronSourceWebView.this).onGFFail(message);
                }
            });
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_GENERIC_FUNCTION_FAIL, value);
        }

        @JavascriptInterface
        public void createCalendarEvent(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "createCalendarEvent(" + value + ")");
        }

        @JavascriptInterface
        public void openUrl(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "openUrl(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            String url = ssaObj.getString("url");
            String method = ssaObj.getString("method");
            Context context = IronSourceWebView.this.getCurrentActivityContext();
            try {
                if (method.equalsIgnoreCase(Constants.ParametersKeys.EXTERNAL_BROWSER)) {
                    UrlHandler.openUrl(context, url);
                } else if (method.equalsIgnoreCase(Constants.ParametersKeys.WEB_VIEW)) {
                    Intent intent = new Intent(context, (Class<?>) OpenUrlActivity.class);
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, IronSourceWebView.EXTERNAL_URL, url);
                    safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, IronSourceWebView.SECONDARY_WEB_VIEW, true);
                    safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, Constants.ParametersKeys.IMMERSIVE, IronSourceWebView.access$4800(IronSourceWebView.this));
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                } else if (method.equalsIgnoreCase("store")) {
                    Intent intent2 = new Intent(context, (Class<?>) OpenUrlActivity.class);
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent2, IronSourceWebView.EXTERNAL_URL, url);
                    safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent2, IronSourceWebView.IS_STORE, true);
                    safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent2, IronSourceWebView.SECONDARY_WEB_VIEW, true);
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent2);
                }
            } catch (Exception ex) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, ex.getMessage(), null);
                ex.printStackTrace();
            }
        }

        @JavascriptInterface
        public void setForceClose(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "setForceClose(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            String width = ssaObj.getString("width");
            String hight = ssaObj.getString("height");
            IronSourceWebView.access$402(IronSourceWebView.this, Integer.parseInt(width));
            IronSourceWebView.access$502(IronSourceWebView.this, Integer.parseInt(hight));
            IronSourceWebView.access$602(IronSourceWebView.this, ssaObj.getString(Constants.ParametersKeys.POSITION));
        }

        @JavascriptInterface
        public void setBackButtonState(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "setBackButtonState(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            String state = ssaObj.getString("state");
            IronSourceSharedPrefHelper.getSupersonicPrefHelper().setBackButtonState(state);
        }

        @JavascriptInterface
        public void setStoreSearchKeys(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "setStoreSearchKeys(" + value + ")");
            IronSourceSharedPrefHelper.getSupersonicPrefHelper().setSearchKeys(value);
        }

        @JavascriptInterface
        public void setWebviewBackgroundColor(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "setWebviewBackgroundColor(" + value + ")");
            IronSourceWebView.access$5900(IronSourceWebView.this, value);
        }

        @JavascriptInterface
        public void toggleUDIA(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "toggleUDIA(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            if (!ssaObj.containsKey(Constants.ParametersKeys.TOGGLE)) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.TOGGLE_KEY_DOES_NOT_EXIST, null);
                return;
            }
            String toggleStr = ssaObj.getString(Constants.ParametersKeys.TOGGLE);
            int toggle = Integer.parseInt(toggleStr);
            if (toggle != 0) {
                String binaryToggle = Integer.toBinaryString(toggle);
                if (TextUtils.isEmpty(binaryToggle)) {
                    IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.FIALED_TO_CONVERT_TOGGLE, null);
                    return;
                }
                char[] binaryToggleArr = binaryToggle.toCharArray();
                if (binaryToggleArr[3] == '0') {
                    IronSourceSharedPrefHelper.getSupersonicPrefHelper().setShouldRegisterSessions(true);
                } else {
                    IronSourceSharedPrefHelper.getSupersonicPrefHelper().setShouldRegisterSessions(false);
                }
            }
        }

        @JavascriptInterface
        public void getUDIA(String value) {
            this.udiaResults = 0;
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getUDIA(" + value + ")");
            String funToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
            SSAObj ssaObj = new SSAObj(value);
            if (!ssaObj.containsKey(Constants.ParametersKeys.GET_BY_FLAG)) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.GET_BY_FLAG_KEY_DOES_NOT_EXIST, null);
                return;
            }
            String getByFlagStr = ssaObj.getString(Constants.ParametersKeys.GET_BY_FLAG);
            int getByFlag = Integer.parseInt(getByFlagStr);
            if (getByFlag != 0) {
                String binaryToggle = Integer.toBinaryString(getByFlag);
                if (TextUtils.isEmpty(binaryToggle)) {
                    IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.FIALED_TO_CONVERT_GET_BY_FLAG, null);
                    return;
                }
                StringBuilder strBld = new StringBuilder(binaryToggle).reverse();
                char[] binaryToggleArr = strBld.toString().toCharArray();
                JSONArray jsArr = new JSONArray();
                if (binaryToggleArr[3] == '0') {
                    JSONObject jsObj = new JSONObject();
                    try {
                        jsObj.put("sessions", IronSourceSharedPrefHelper.getSupersonicPrefHelper().getSessions());
                        IronSourceSharedPrefHelper.getSupersonicPrefHelper().deleteSessions();
                        jsArr.put(jsObj);
                    } catch (JSONException e) {
                    }
                }
                if (binaryToggleArr[2] == '1') {
                    this.udiaResults++;
                    Location location = LocationService.getLastLocation(IronSourceWebView.this.getContext());
                    if (location != null) {
                        JSONObject jsObj2 = new JSONObject();
                        try {
                            jsObj2.put(LocationConst.LATITUDE, location.getLatitude());
                            jsObj2.put(LocationConst.LONGITUDE, location.getLongitude());
                            jsArr.put(jsObj2);
                            this.udiaResults--;
                            sendResults(funToCall, jsArr);
                            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "done location");
                            return;
                        } catch (JSONException e2) {
                            return;
                        }
                    }
                    this.udiaResults--;
                }
            }
        }

        private void sendResults(String funToCall, JSONArray jsArr) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "sendResults: " + this.udiaResults);
            if (this.udiaResults <= 0) {
                injectGetUDIA(funToCall, jsArr);
            }
        }

        @JavascriptInterface
        public void onUDIASuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onUDIASuccess(" + value + ")");
        }

        @JavascriptInterface
        public void onUDIAFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onUDIAFail(" + value + ")");
        }

        @JavascriptInterface
        public void onGetUDIASuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetUDIASuccess(" + value + ")");
        }

        @JavascriptInterface
        public void onGetUDIAFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetUDIAFail(" + value + ")");
        }

        @JavascriptInterface
        public void setUserUniqueId(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "setUserUniqueId(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            if (!ssaObj.containsKey(Constants.ParametersKeys.USER_UNIQUE_ID) || !ssaObj.containsKey(Constants.ParametersKeys.PRODUCT_TYPE)) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.UNIQUE_ID_OR_PRODUCT_TYPE_DOES_NOT_EXIST, null);
                return;
            }
            String uniqueId = ssaObj.getString(Constants.ParametersKeys.USER_UNIQUE_ID);
            String productType = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
            boolean result = IronSourceSharedPrefHelper.getSupersonicPrefHelper().setUniqueId(uniqueId, productType);
            if (result) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            } else {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.SET_USER_UNIQUE_ID_FAILED, null);
            }
        }

        @JavascriptInterface
        public void getUserUniqueId(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getUserUniqueId(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            if (!ssaObj.containsKey(Constants.ParametersKeys.PRODUCT_TYPE)) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.PRODUCT_TYPE_DOES_NOT_EXIST, null);
                return;
            }
            String funToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
            if (!TextUtils.isEmpty(funToCall)) {
                String productType = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
                String id = IronSourceSharedPrefHelper.getSupersonicPrefHelper().getUniqueId(productType);
                String params = IronSourceWebView.access$6000(IronSourceWebView.this, Constants.ParametersKeys.USER_UNIQUE_ID, id, Constants.ParametersKeys.PRODUCT_TYPE, productType, null, null, null, null, null, false);
                String script = IronSourceWebView.access$3900(IronSourceWebView.this, funToCall, params, Constants.JSMethods.ON_GET_USER_UNIQUE_ID_SUCCESS, Constants.JSMethods.ON_GET_USER_UNIQUE_ID_FAIL);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        @JavascriptInterface
        public void getAppsInstallTime(String value) {
            String dataToSend;
            SSAObj ssaObj = new SSAObj(value);
            boolean failed = true;
            String funToCall = null;
            try {
                String includeSystemApps = ssaObj.getString(Constants.ParametersKeys.INCLUDE_SYSTEM_APPS);
                JSONObject appsInstallTime = DeviceStatus.getAppsInstallTime(IronSourceWebView.this.getContext(), Boolean.parseBoolean(includeSystemApps));
                dataToSend = appsInstallTime.toString();
                failed = false;
            } catch (Exception e) {
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getAppsInstallTime failed(" + e.getLocalizedMessage() + ")");
                dataToSend = e.getLocalizedMessage();
            }
            if (failed) {
                String failFunToCall = IronSourceWebView.access$3700(IronSourceWebView.this, value);
                if (!TextUtils.isEmpty(failFunToCall)) {
                    funToCall = failFunToCall;
                }
            } else {
                String successFunToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
                if (!TextUtils.isEmpty(successFunToCall)) {
                    funToCall = successFunToCall;
                }
            }
            if (!TextUtils.isEmpty(funToCall)) {
                try {
                    dataToSend = URLDecoder.decode(dataToSend, Charset.defaultCharset().name());
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                }
                String script = IronSourceWebView.access$4200(IronSourceWebView.this, funToCall, dataToSend);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        @JavascriptInterface
        public void onGetUserUniqueIdSuccess(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetUserUniqueIdSuccess(" + value + ")");
        }

        @JavascriptInterface
        public void onGetUserUniqueIdFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetUserUniqueIdFail(" + value + ")");
        }

        private void injectGetUDIA(String funToCall, JSONArray jsonArr) {
            if (!TextUtils.isEmpty(funToCall)) {
                String script = IronSourceWebView.access$3900(IronSourceWebView.this, funToCall, jsonArr.toString(), Constants.JSMethods.ON_GET_UDIA_SUCCESS, Constants.JSMethods.ON_GET_UDIA_FAIL);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
            }
        }

        @JavascriptInterface
        public void onOfferWallGeneric(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onOfferWallGeneric(" + value + ")");
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.OfferWall.toString())) {
                IronSourceWebView.access$3000(IronSourceWebView.this).onOWGeneric("", "");
            }
        }

        @JavascriptInterface
        public void setUserData(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "setUserData(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            if (!ssaObj.containsKey("key")) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.KEY_DOES_NOT_EXIST, null);
                return;
            }
            if (!ssaObj.containsKey("value")) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.VALUE_DOES_NOT_EXIST, null);
                return;
            }
            String mKey = ssaObj.getString("key");
            String mValue = ssaObj.getString("value");
            boolean result = IronSourceSharedPrefHelper.getSupersonicPrefHelper().setUserData(mKey, mValue);
            if (result) {
                String successFunToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
                String params = IronSourceWebView.access$6000(IronSourceWebView.this, mKey, mValue, null, null, null, null, null, null, null, false);
                String script = IronSourceWebView.access$4200(IronSourceWebView.this, successFunToCall, params);
                IronSourceWebView.access$4000(IronSourceWebView.this, script);
                return;
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, false, "SetUserData failed writing to shared preferences", null);
        }

        @JavascriptInterface
        public void getUserData(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getUserData(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            if (!ssaObj.containsKey("key")) {
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.KEY_DOES_NOT_EXIST, null);
                return;
            }
            String failFunToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
            String mKey = ssaObj.getString("key");
            String mValue = IronSourceSharedPrefHelper.getSupersonicPrefHelper().getUserData(mKey);
            String params = IronSourceWebView.access$6000(IronSourceWebView.this, mKey, mValue, null, null, null, null, null, null, null, false);
            String script = IronSourceWebView.access$4200(IronSourceWebView.this, failFunToCall, params);
            IronSourceWebView.access$4000(IronSourceWebView.this, script);
        }

        @JavascriptInterface
        public void onGetUserCreditsFail(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onGetUserCreditsFail(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
            if (IronSourceWebView.access$4700(IronSourceWebView.this, SSAEnums.ProductType.OfferWall.toString())) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.21
                    @Override // java.lang.Runnable
                    public void run() {
                        String toSend = message;
                        if (toSend == null) {
                            toSend = "We're sorry, some error occurred. we will investigate it";
                        }
                        IronSourceWebView.access$3000(IronSourceWebView.this).onGetOWCreditsFailed(toSend);
                    }
                });
            }
            IronSourceWebView.access$4500(IronSourceWebView.this, value, true, null, null);
            IronSourceWebView.access$5500(IronSourceWebView.this, Constants.JSMethods.ON_GET_USER_CREDITS_FAILED, value);
        }

        @JavascriptInterface
        public void onAdWindowsClosed(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onAdWindowsClosed(" + value + ")");
            IronSourceWebView.access$3400(IronSourceWebView.this).adClosed();
            IronSourceWebView.access$3400(IronSourceWebView.this).setDisplayedDemandSourceName(null);
            SSAObj ssaObj = new SSAObj(value);
            String product = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
            final String demandSourceName = ssaObj.getString("demandSourceName");
            final SSAEnums.ProductType type = IronSourceWebView.access$5600(IronSourceWebView.this, product);
            Log.d(IronSourceWebView.access$5400(IronSourceWebView.this), "onAdClosed() with type " + type);
            if (IronSourceWebView.access$4700(IronSourceWebView.this, product) && product != null) {
                IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.22
                    @Override // java.lang.Runnable
                    public void run() {
                        if (type == SSAEnums.ProductType.RewardedVideo || type == SSAEnums.ProductType.Interstitial) {
                            DSAdProductListener listener = IronSourceWebView.access$5700(IronSourceWebView.this, type);
                            if (listener != null) {
                                listener.onAdProductClose(type, demandSourceName);
                                return;
                            }
                            return;
                        }
                        if (type == SSAEnums.ProductType.OfferWall) {
                            IronSourceWebView.access$3000(IronSourceWebView.this).onOWAdClosed();
                        }
                    }
                });
            }
        }

        @JavascriptInterface
        public void onVideoStatusChanged(String value) {
            Log.d(IronSourceWebView.access$300(IronSourceWebView.this), "onVideoStatusChanged(" + value + ")");
            SSAObj ssaObj = new SSAObj(value);
            String product = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
            if (IronSourceWebView.access$6100(IronSourceWebView.this) != null && !TextUtils.isEmpty(product) && SSAEnums.ProductType.RewardedVideo.toString().equalsIgnoreCase(product)) {
                String status = ssaObj.getString("status");
                if (Constants.ParametersKeys.VIDEO_STATUS_STARTED.equalsIgnoreCase(status)) {
                    IronSourceWebView.access$6100(IronSourceWebView.this).onVideoStarted();
                    return;
                }
                if ("paused".equalsIgnoreCase(status)) {
                    IronSourceWebView.access$6100(IronSourceWebView.this).onVideoPaused();
                    return;
                }
                if ("playing".equalsIgnoreCase(status)) {
                    IronSourceWebView.access$6100(IronSourceWebView.this).onVideoResumed();
                    return;
                }
                if (Constants.ParametersKeys.VIDEO_STATUS_ENDED.equalsIgnoreCase(status)) {
                    IronSourceWebView.access$6100(IronSourceWebView.this).onVideoEnded();
                } else if ("stopped".equalsIgnoreCase(status)) {
                    IronSourceWebView.access$6100(IronSourceWebView.this).onVideoStopped();
                } else {
                    com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "onVideoStatusChanged: unknown status: " + status);
                }
            }
        }

        @JavascriptInterface
        public void postAdEventNotification(String value) {
            try {
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "postAdEventNotification(" + value + ")");
                SSAObj ssaObj = new SSAObj(value);
                final String eventName = ssaObj.getString("eventName");
                if (TextUtils.isEmpty(eventName)) {
                    IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.EVENT_NAME_DOES_NOT_EXIST, null);
                    return;
                }
                final String demandSourceName = ssaObj.getString(Constants.ParametersKeys.NOTIFICATION_DEMAND_SOURCE_NAME);
                final JSONObject extData = (JSONObject) ssaObj.get(Constants.ParametersKeys.EXTRA_DATA);
                String productType = ssaObj.getString(Constants.ParametersKeys.PRODUCT_TYPE);
                final SSAEnums.ProductType type = IronSourceWebView.access$5600(IronSourceWebView.this, productType);
                if (IronSourceWebView.access$4700(IronSourceWebView.this, productType)) {
                    String funToCall = IronSourceWebView.access$3600(IronSourceWebView.this, value);
                    if (!TextUtils.isEmpty(funToCall)) {
                        String params = IronSourceWebView.access$6000(IronSourceWebView.this, Constants.ParametersKeys.PRODUCT_TYPE, productType, "eventName", eventName, "demandSourceName", demandSourceName, null, null, null, false);
                        String script = IronSourceWebView.access$3900(IronSourceWebView.this, funToCall, params, Constants.JSMethods.POST_AD_EVENT_NOTIFICATION_SUCCESS, Constants.JSMethods.POST_AD_EVENT_NOTIFICATION_FAIL);
                        IronSourceWebView.access$4000(IronSourceWebView.this, script);
                    }
                    IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.23
                        @Override // java.lang.Runnable
                        public void run() {
                            if (type == SSAEnums.ProductType.Interstitial || type == SSAEnums.ProductType.RewardedVideo) {
                                DSAdProductListener listener = IronSourceWebView.access$5700(IronSourceWebView.this, type);
                                if (listener != null) {
                                    listener.onAdProductEventNotificationReceived(type, demandSourceName, eventName, extData);
                                    return;
                                }
                                return;
                            }
                            if (type == SSAEnums.ProductType.OfferWall) {
                                IronSourceWebView.access$3000(IronSourceWebView.this).onOfferwallEventNotificationReceived(eventName, extData);
                            }
                        }
                    });
                    return;
                }
                IronSourceWebView.access$4500(IronSourceWebView.this, value, false, Constants.ErrorCodes.PRODUCT_TYPE_DOES_NOT_EXIST, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: loaded from: classes3.dex */
        class JSCallbackTask {
            JSCallbackTask() {
            }

            void sendMessage(boolean isSuccess, String callbackFunction, String messageData) {
                SSAObj res = new SSAObj();
                res.put(isSuccess ? IronSourceWebView.access$4100() : IronSourceWebView.access$6200(), callbackFunction);
                res.put("data", messageData);
                IronSourceWebView.access$4500(IronSourceWebView.this, res.toString(), isSuccess, null, null);
            }

            void sendMessage(boolean isSuccess, String callbackFunction, SSAObj messageData) {
                messageData.put(isSuccess ? IronSourceWebView.access$4100() : IronSourceWebView.access$6200(), callbackFunction);
                IronSourceWebView.access$4500(IronSourceWebView.this, messageData.toString(), isSuccess, null, null);
            }
        }

        @JavascriptInterface
        public void moatAPI(final String value) {
            IronSourceWebView.this.runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.24
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "moatAPI(" + value + ")");
                        SSAObj ssaObj = new SSAObj(value);
                        IronSourceWebView.access$6400(IronSourceWebView.this).call(ssaObj.toString(), JSInterface.this.new JSCallbackTask(), IronSourceWebView.access$6300(IronSourceWebView.this));
                    } catch (Exception e) {
                        e.printStackTrace();
                        com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "moatAPI failed with exception " + e.getMessage());
                    }
                }
            });
        }

        @JavascriptInterface
        public void permissionsAPI(String value) {
            try {
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "permissionsAPI(" + value + ")");
                SSAObj ssaObj = new SSAObj(value);
                IronSourceWebView.access$6500(IronSourceWebView.this).call(ssaObj.toString(), new JSCallbackTask());
            } catch (Exception e) {
                e.printStackTrace();
                com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "permissionsAPI failed with exception " + e.getMessage());
            }
        }

        @JavascriptInterface
        public void getDeviceVolume(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getDeviceVolume(" + value + ")");
            try {
                float currVolume = DeviceProperties.getInstance(IronSourceWebView.this.getCurrentActivityContext()).getDeviceVolume(IronSourceWebView.this.getCurrentActivityContext());
                SSAObj ssaObj = new SSAObj(value);
                ssaObj.put(Constants.RequestParameters.DEVICE_VOLUME, String.valueOf(currVolume));
                IronSourceWebView.access$4500(IronSourceWebView.this, ssaObj.toString(), true, null, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @JavascriptInterface
        public void locationServicesEnabled(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "locationServicesEnabled(" + value + ")");
            try {
                boolean locationServicesEnabled = LocationService.locationServicesEnabled(IronSourceWebView.this.getContext());
                SSAObj ssaObj = new SSAObj(value);
                ssaObj.put("status", String.valueOf(locationServicesEnabled));
                IronSourceWebView.access$4500(IronSourceWebView.this, ssaObj.toString(), true, null, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @JavascriptInterface
        public void getDeviceLocation(String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getDeviceLocation(" + value + ")");
            try {
                SSAObj ret = IronSourceWebView.access$6600(IronSourceWebView.this, value, LocationService.getLastLocation(IronSourceWebView.this.getContext()));
                IronSourceWebView.access$4500(IronSourceWebView.this, ret.toString(), true, null, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @JavascriptInterface
        public void getDevicePreciseLocation(final String value) {
            com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "getDevicePreciseLocation(" + value + ")");
            try {
                LocationService.getPreciseLocation(IronSourceWebView.this.getContext(), new LocationService.ISLocationListener() { // from class: com.ironsource.sdk.controller.IronSourceWebView.JSInterface.25
                    @Override // com.ironsource.environment.LocationService.ISLocationListener
                    public void onLocationChanged(Location location) {
                        SSAObj ret = IronSourceWebView.access$6600(IronSourceWebView.this, value, location);
                        IronSourceWebView.access$4500(IronSourceWebView.this, ret.toString(), true, null, null);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void safedk_IronSourceWebView_invokePendingCommands_8c9e6fb2f37c33d6a9e4952205d981b0() {
        while (this.mControllerCommandsQueue.size() > 0) {
            String command = this.mControllerCommandsQueue.get(0);
            injectJavascript(command);
            this.mControllerCommandsQueue.remove(0);
        }
    }

    private SSAObj safedk_IronSourceWebView_createLocationObject_8e4f0f3ec9de288688138c90bc631fd4(String p0, Location p1) {
        SSAObj ssaObj = new SSAObj(p0);
        if (p1 != null) {
            ssaObj.put("provider", p1.getProvider());
            ssaObj.put(LocationConst.LATITUDE, Double.toString(p1.getLatitude()));
            ssaObj.put(LocationConst.LONGITUDE, Double.toString(p1.getLongitude()));
            ssaObj.put(LocationConst.ALTITUDE, Double.toString(p1.getAltitude()));
            ssaObj.put("time", Long.toString(p1.getTime()));
            ssaObj.put(LocationConst.ACCURACY, Float.toString(p1.getAccuracy()));
            ssaObj.put(LocationConst.BEARING, Float.toString(p1.getBearing()));
            ssaObj.put("speed", Float.toString(p1.getSpeed()));
        } else {
            ssaObj.put("error", "location data is not available");
        }
        return ssaObj;
    }

    private DSAdProductListener safedk_IronSourceWebView_getAdProductListenerByProductType_b27ccda17102435ffde469a9797fad8e(SSAEnums.ProductType p0) {
        if (p0 == SSAEnums.ProductType.Interstitial) {
            return this.mDSInterstitialListener;
        }
        if (p0 == SSAEnums.ProductType.RewardedVideo) {
            return this.mDSRewardedVideoListener;
        }
        return null;
    }

    private SSAEnums.ProductType safedk_IronSourceWebView_getStringProductTypeAsEnum_f9b239bf1d62544d04f67adda8f32c58(String p0) {
        if (TextUtils.isEmpty(p0)) {
            return null;
        }
        if (p0.equalsIgnoreCase(SSAEnums.ProductType.Interstitial.toString())) {
            return SSAEnums.ProductType.Interstitial;
        }
        if (p0.equalsIgnoreCase(SSAEnums.ProductType.RewardedVideo.toString())) {
            return SSAEnums.ProductType.RewardedVideo;
        }
        if (p0.equalsIgnoreCase(SSAEnums.ProductType.OfferWall.toString())) {
            return SSAEnums.ProductType.OfferWall;
        }
        return null;
    }

    public static void safedk_IronSourceWebView_setEXTERNAL_URL_29c95046c3a771e651dedc059a077d21(String p0) {
        EXTERNAL_URL = p0;
    }

    public void safedk_IronSourceWebView_setVideoEventsListener_f5b388db62509ece7c429cd1131777a1(VideoEventsListener p0) {
        this.mVideoEventsListener = p0;
    }

    public void safedk_IronSourceWebView_removeVideoEventsListener_d7551d7de7792cff25898dad95a6f060() {
        this.mVideoEventsListener = null;
    }

    private void safedk_IronSourceWebView_setWebviewBackground_0398ded102b039de3d6d374a53d7e607(String p0) {
        SSAObj ssaObj = new SSAObj(p0);
        String keyColor = ssaObj.getString("color");
        int bgColor = 0;
        if (!"transparent".equalsIgnoreCase(keyColor)) {
            bgColor = Color.parseColor(keyColor);
        }
        setBackgroundColor(bgColor);
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [com.ironsource.sdk.controller.IronSourceWebView$2] */
    public void safedk_IronSourceWebView_load_abb47e1f3b4fd281c05248b196e605df(final int p0) {
        try {
            ironSourceNetworkBridge.webviewLoadUrl(this, "about:blank");
        } catch (Throwable e) {
            com.ironsource.sdk.utils.Logger.e(this.TAG, "WebViewController:: load: " + e.toString());
            ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=webviewLoadBlank");
        }
        String controllerPath = "file://" + this.mCacheDirectory + File.separator + Constants.MOBILE_CONTROLLER_HTML;
        File file = new File(this.mCacheDirectory + File.separator + Constants.MOBILE_CONTROLLER_HTML);
        if (ironSourceFilesBridge.fileExists(file)) {
            JSONObject configObject = SDKUtils.getControllerConfigAsJSONObject();
            setWebDebuggingEnabled(configObject);
            this.mRequestParameters = getRequestParameters(configObject);
            String controllerPathWithParams = controllerPath + "?" + this.mRequestParameters;
            this.mLoadControllerTimer = new CountDownTimer(50000L, 1000L) { // from class: com.ironsource.sdk.controller.IronSourceWebView.2
                @Override // android.os.CountDownTimer
                public void onTick(long millisUntilFinished) {
                    com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "Loading Controller Timer Tick " + millisUntilFinished);
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), "Loading Controller Timer Finish");
                    if (p0 == 3) {
                        IronSourceWebView.access$1600(IronSourceWebView.this).cancel();
                        Collection<DemandSource> demandSourcesRV = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSources(SSAEnums.ProductType.RewardedVideo);
                        for (DemandSource demandSource : demandSourcesRV) {
                            if (demandSource.getDemandSourceInitState() == 1) {
                                IronSourceWebView.access$3500(IronSourceWebView.this, SSAEnums.ProductType.RewardedVideo, demandSource.getDemandSourceName());
                            }
                        }
                        Collection<DemandSource> demandSourcesIS = IronSourceWebView.access$1900(IronSourceWebView.this).getDemandSources(SSAEnums.ProductType.Interstitial);
                        for (DemandSource demandSource2 : demandSourcesIS) {
                            if (demandSource2.getDemandSourceInitState() == 1) {
                                IronSourceWebView.access$3500(IronSourceWebView.this, SSAEnums.ProductType.Interstitial, demandSource2.getDemandSourceName());
                            }
                        }
                        if (IronSourceWebView.access$2600(IronSourceWebView.this)) {
                            IronSourceWebView.access$3500(IronSourceWebView.this, SSAEnums.ProductType.OfferWall, null);
                        }
                        if (IronSourceWebView.access$3100(IronSourceWebView.this)) {
                            IronSourceWebView.access$3500(IronSourceWebView.this, SSAEnums.ProductType.OfferWallCredits, null);
                            return;
                        }
                        return;
                    }
                    IronSourceWebView.this.load(2);
                }
            }.start();
            try {
                ironSourceNetworkBridge.webviewLoadUrl(this, controllerPathWithParams);
            } catch (Throwable e2) {
                com.ironsource.sdk.utils.Logger.e(this.TAG, "WebViewController:: load: " + e2.toString());
                ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=webviewLoadWithPath");
            }
            com.ironsource.sdk.utils.Logger.i(this.TAG, "load(): " + controllerPathWithParams);
            return;
        }
        com.ironsource.sdk.utils.Logger.i(this.TAG, "load(): Mobile Controller HTML Does not exist");
        ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=htmlControllerDoesNotExistOnFileSystem");
    }

    private void safedk_IronSourceWebView_setWebDebuggingEnabled_99dc01bc3ba38661feb2bae89ac9ffd6(JSONObject p0) {
        if (p0.optBoolean("inspectWebview")) {
            setWebDebuggingEnabled();
        }
    }

    private void safedk_IronSourceWebView_initProduct_b8025ec12232865bc178f935293149f5(String p0, String p1, SSAEnums.ProductType p2, DemandSource p3, String p4) {
        if (TextUtils.isEmpty(p1) || TextUtils.isEmpty(p0)) {
            triggerOnControllerInitProductFail("User id or Application key are missing", p2, p3.getDemandSourceName());
            return;
        }
        if (this.mControllerState == SSAEnums.ControllerState.Ready) {
            IronSourceSharedPrefHelper.getSupersonicPrefHelper().setApplicationKey(p0, p2);
            IronSourceSharedPrefHelper.getSupersonicPrefHelper().setUserID(p1, p2);
            injectJavascript(createInitProductJSMethod(p2, p3));
            return;
        }
        setMissProduct(p2, p3);
        if (this.mControllerState == SSAEnums.ControllerState.Failed) {
            triggerOnControllerInitProductFail(SDKUtils.createErrorMessage(p4, Constants.ErrorCodes.InitiatingController), p2, p3.getDemandSourceName());
        } else if (this.mGlobalControllerTimeFinish) {
            downloadController();
        }
    }

    public void safedk_IronSourceWebView_initRewardedVideo_5bdd21db97da5b74009a1ea04924bbe1(String p0, String p1, DemandSource p2, DSRewardedVideoListener p3) {
        this.mRVAppKey = p0;
        this.mRVUserId = p1;
        this.mProductParametersCollection.setProductParameters(SSAEnums.ProductType.RewardedVideo, p0, p1);
        this.mDSRewardedVideoListener = p3;
        this.mSavedState.setRVAppKey(p0);
        this.mSavedState.setRVUserId(p1);
        initProduct(p0, p1, SSAEnums.ProductType.RewardedVideo, p2, Constants.ErrorCodes.InitRV);
    }

    public void safedk_IronSourceWebView_initInterstitial_b6cb95c098006efc7e909e25ba3d7d43(String p0, String p1, DemandSource p2, DSInterstitialListener p3) {
        this.mISAppKey = p0;
        this.mISUserId = p1;
        this.mProductParametersCollection.setProductParameters(SSAEnums.ProductType.Interstitial, p0, p1);
        this.mDSInterstitialListener = p3;
        this.mSavedState.setInterstitialAppKey(this.mISAppKey);
        this.mSavedState.setInterstitialUserId(this.mISUserId);
        initProduct(this.mISAppKey, this.mISUserId, SSAEnums.ProductType.Interstitial, p2, Constants.ErrorCodes.InitIS);
    }

    public void safedk_IronSourceWebView_loadInterstitial_4293a04871ef84344aacc4b5bfd7bb03(final String p0) {
        Map<String, String> productParamsMap = new HashMap<>();
        if (!TextUtils.isEmpty(p0)) {
            productParamsMap.put("demandSourceName", p0);
        }
        String params = flatMapToJsonAsString(productParamsMap);
        if (!isInterstitialAdAvailable(p0)) {
            this.mSavedState.setReportLoadInterstitial(p0, true);
            String script = generateJSToInject(Constants.JSMethods.LOAD_INTERSTITIAL, params, Constants.JSMethods.ON_LOAD_INTERSTITIAL_SUCCESS, Constants.JSMethods.ON_LOAD_INTERSTITIAL_FAIL);
            injectJavascript(script);
        } else if (shouldNotifyDeveloper(SSAEnums.ProductType.Interstitial.toString())) {
            runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.3
                @Override // java.lang.Runnable
                public void run() {
                    IronSourceWebView.access$2500(IronSourceWebView.this).onInterstitialLoadSuccess(p0);
                }
            });
        }
    }

    public boolean safedk_IronSourceWebView_isInterstitialAdAvailable_3b468bdbf14960485a7d130be2c8cc2e(String p0) {
        DemandSource demandSource = this.mDemandSourceManager.getDemandSourceByName(SSAEnums.ProductType.Interstitial, p0);
        return demandSource != null && demandSource.getAvailabilityState();
    }

    public void safedk_IronSourceWebView_showInterstitial_ca5ab728ad4774fa707e5701f0a58535(JSONObject p0) {
        String script = createShowProductJSMethod(SSAEnums.ProductType.Interstitial, p0);
        injectJavascript(script);
    }

    public void safedk_IronSourceWebView_initOfferWall_60684ba7f297746a7c813026c0a217d5(String p0, String p1, Map<String, String> extraParameters, OnOfferWallListener p3) {
        this.mOWAppKey = p0;
        this.mOWUserId = p1;
        this.mProductParametersCollection.setProductParameters(SSAEnums.ProductType.OfferWall, p0, p1);
        this.mOWExtraParameters = extraParameters;
        this.mOnOfferWallListener = p3;
        this.mSavedState.setOfferWallExtraParams(this.mOWExtraParameters);
        this.mSavedState.setOfferwallReportInit(true);
        initProduct(this.mOWAppKey, this.mOWUserId, SSAEnums.ProductType.OfferWall, null, Constants.ErrorCodes.InitOW);
    }

    public void safedk_IronSourceWebView_showOfferWall_277db41320244f738b1dfa08918375a7(Map<String, String> extraParameters) {
        this.mOWExtraParameters = extraParameters;
        String script = generateJSToInject(Constants.JSMethods.SHOW_OFFER_WALL, Constants.JSMethods.ON_SHOW_OFFER_WALL_SUCCESS, Constants.JSMethods.ON_SHOW_OFFER_WALL_FAIL);
        injectJavascript(script);
    }

    public void safedk_IronSourceWebView_getOfferWallCredits_af705d4eee2c40bb879755ab0ff78daf(String p0, String p1, OnOfferWallListener p2) {
        this.mOWCreditsAppKey = p0;
        this.mOWCreditsUserId = p1;
        this.mProductParametersCollection.setProductParameters(SSAEnums.ProductType.OfferWallCredits, p0, p1);
        this.mOnOfferWallListener = p2;
        initProduct(this.mOWCreditsAppKey, this.mOWCreditsUserId, SSAEnums.ProductType.OfferWallCredits, null, Constants.ErrorCodes.ShowOWCredits);
    }

    public void safedk_IronSourceWebView_updateConsentInfo_c873a586721685269bc53474d5e9f71f(JSONObject p0) {
        String script = generateJSToInject(Constants.JSMethods.UPDATE_CONSENT_INFO, p0 != null ? p0.toString() : null);
        injectJavascript(Constants.JSMethods.UPDATE_CONSENT_INFO, script);
    }

    private String safedk_IronSourceWebView_createInitProductJSMethod_6a1f5feac09cea69c5c7ed3093feeeef(SSAEnums.ProductType p0, DemandSource p1) {
        if (p0 == SSAEnums.ProductType.RewardedVideo || p0 == SSAEnums.ProductType.Interstitial || p0 == SSAEnums.ProductType.OfferWall) {
            Map<String, String> productParamsMap = new HashMap<>();
            ProductParameters productParameters = this.mProductParametersCollection.getProductParameters(p0);
            if (productParameters != null) {
                productParamsMap.put(Constants.RequestParameters.APPLICATION_KEY, productParameters.appKey);
                productParamsMap.put(Constants.RequestParameters.APPLICATION_USER_ID, productParameters.userId);
            }
            if (p1 != null) {
                if (p1.getExtraParams() != null) {
                    productParamsMap.putAll(p1.getExtraParams());
                }
                productParamsMap.put("demandSourceName", p1.getDemandSourceName());
            } else if (getExtraParamsByProduct(p0) != null) {
                productParamsMap.putAll(getExtraParamsByProduct(p0));
            }
            String params = flatMapToJsonAsString(productParamsMap);
            Constants.JSMethods method = Constants.JSMethods.getInitMethodByProduct(p0);
            String script = generateJSToInject(method.methodName, params, method.successCallbackName, method.failureCallbackName);
            return script;
        }
        if (p0 != SSAEnums.ProductType.OfferWallCredits) {
            return "";
        }
        String params2 = parseToJson(Constants.ParametersKeys.PRODUCT_TYPE, Constants.ParametersKeys.OFFER_WALL, Constants.RequestParameters.APPLICATION_KEY, this.mOWCreditsAppKey, Constants.RequestParameters.APPLICATION_USER_ID, this.mOWCreditsUserId, null, null, null, false);
        String script2 = generateJSToInject(Constants.JSMethods.GET_USER_CREDITS, params2, "null", Constants.JSMethods.ON_GET_USER_CREDITS_FAILED);
        return script2;
    }

    private String safedk_IronSourceWebView_createShowProductJSMethod_394814c59fa63f9d113aa1ca4e3732c9(SSAEnums.ProductType p0, JSONObject p1) {
        Map<String, String> paramsMap = new HashMap<>();
        String sessionDepth = Integer.toString(p1.optInt(Constants.RequestParameters.SESSION_DEPTH));
        paramsMap.put(Constants.RequestParameters.SESSION_DEPTH, sessionDepth);
        String demandSourceName = p1.optString("demandSourceName");
        DemandSource demandSource = this.mDemandSourceManager.getDemandSourceByName(p0, demandSourceName);
        if (demandSource != null) {
            if (demandSource.getExtraParams() != null) {
                paramsMap.putAll(demandSource.getExtraParams());
            }
            if (!TextUtils.isEmpty(demandSourceName)) {
                paramsMap.put("demandSourceName", demandSourceName);
            }
        } else if (getExtraParamsByProduct(p0) != null) {
            paramsMap.putAll(getExtraParamsByProduct(p0));
        }
        String params = flatMapToJsonAsString(paramsMap);
        Constants.JSMethods method = Constants.JSMethods.getShowMethodByProduct(p0);
        String script = generateJSToInject(method.methodName, params, method.successCallbackName, method.failureCallbackName);
        return script;
    }

    private String safedk_IronSourceWebView_flatMapToJsonAsString_3b8456bad91853a9a9a170638a2e1ab5(Map<String, String> params) {
        JSONObject jsObj = new JSONObject();
        if (params != null) {
            Iterator<Map.Entry<String, String>> it = params.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> pairs = it.next();
                try {
                    jsObj.putOpt(pairs.getKey(), SDKUtils.encodeString(pairs.getValue()));
                } catch (JSONException e) {
                    com.ironsource.sdk.utils.Logger.i(this.TAG, "flatMapToJsonAsStringfailed " + e.toString());
                }
                it.remove();
            }
        }
        return jsObj.toString();
    }

    void safedk_IronSourceWebView_setMissProduct_203a07addc77daefcbc44470c8a060f4(SSAEnums.ProductType p0, DemandSource p1) {
        if (p0 == SSAEnums.ProductType.RewardedVideo || p0 == SSAEnums.ProductType.Interstitial) {
            if (p1 != null) {
                p1.setDemandSourceInitState(1);
            }
        } else if (p0 == SSAEnums.ProductType.OfferWall) {
            this.mOWmiss = true;
        } else if (p0 == SSAEnums.ProductType.OfferWallCredits) {
            this.mOWCreditsMiss = true;
        }
        com.ironsource.sdk.utils.Logger.i(this.TAG, "setMissProduct(" + p0 + ")");
    }

    private void safedk_IronSourceWebView_triggerOnControllerInitProductFail_7d6700f5c2f45ae8e2f7255493204b3c(final String p0, final SSAEnums.ProductType p1, final String p2) {
        if (shouldNotifyDeveloper(p1.toString())) {
            runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.4
                @Override // java.lang.Runnable
                public void run() {
                    if (SSAEnums.ProductType.RewardedVideo == p1 || SSAEnums.ProductType.Interstitial == p1) {
                        if (!TextUtils.isEmpty(p2)) {
                            DSAdProductListener listener = IronSourceWebView.access$5700(IronSourceWebView.this, p1);
                            Log.d(IronSourceWebView.access$300(IronSourceWebView.this), "onAdProductInitFailed (message:" + p0 + ")(" + p1 + ")");
                            if (listener != null) {
                                listener.onAdProductInitFailed(p1, p2, p0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (SSAEnums.ProductType.OfferWall == p1) {
                        IronSourceWebView.access$3000(IronSourceWebView.this).onOfferwallInitFail(p0);
                    } else if (SSAEnums.ProductType.OfferWallCredits == p1) {
                        IronSourceWebView.access$3000(IronSourceWebView.this).onGetOWCreditsFailed(p0);
                    }
                }
            });
        }
    }

    public void safedk_IronSourceWebView_showRewardedVideo_e8eafe7c4022e2b6b6e8fee82ce153ea(JSONObject p0) {
        String script = createShowProductJSMethod(SSAEnums.ProductType.RewardedVideo, p0);
        injectJavascript(script);
    }

    public void safedk_IronSourceWebView_assetCached_e62b48763d658fb2dcf4981130a8bc36(String p0, String p1) {
        String params = parseToJson("file", p0, "path", p1, null, null, null, null, null, false);
        String script = generateJSToInject(Constants.JSMethods.ASSET_CACHED, params);
        injectJavascript(script);
    }

    public void safedk_IronSourceWebView_assetCachedFailed_6bcd69e716dcf724d5037394da6eb13d(String p0, String p1, String p2) {
        String params = parseToJson("file", p0, "path", p1, Constants.ParametersKeys.ERR_MSG, p2, null, null, null, false);
        String script = generateJSToInject(Constants.JSMethods.ASSET_CACHED_FAILED, params);
        injectJavascript(script);
    }

    public void safedk_IronSourceWebView_enterBackground_bc59a9133723451daf1e5bbd1cec67f3() {
        if (this.mControllerState == SSAEnums.ControllerState.Ready) {
            String script = generateJSToInject(Constants.JSMethods.ENTER_BACKGROUND);
            injectJavascript(script);
        }
    }

    public void safedk_IronSourceWebView_enterForeground_be02d3866270ce73055ccda0629cc3aa() {
        if (this.mControllerState == SSAEnums.ControllerState.Ready) {
            String script = generateJSToInject(Constants.JSMethods.ENTER_FOREGROUND);
            injectJavascript(script);
        }
    }

    public void safedk_IronSourceWebView_viewableChange_a3f41eab9b596594508e4f95b8185d7b(boolean p0, String p1) {
        String params = parseToJson(Constants.ParametersKeys.WEB_VIEW, p1, null, null, null, null, null, null, Constants.ParametersKeys.IS_VIEWABLE, p0);
        String script = generateJSToInject(Constants.JSMethods.VIEWABLE_CHANGE, params);
        injectJavascript(script);
    }

    public void safedk_IronSourceWebView_nativeNavigationPressed_e7592f61434f8d5e904386ab761ff602(String p0) {
        String params = parseToJson("action", p0, null, null, null, null, null, null, null, false);
        String script = generateJSToInject(Constants.JSMethods.NATIVE_NAVIGATION_PRESSED, params);
        injectJavascript(script);
    }

    public void safedk_IronSourceWebView_pageFinished_07ae93e780d4e1feb2f043e5eb3b46a1() {
        String script = generateJSToInject(Constants.JSMethods.PAGE_FINISHED);
        injectJavascript(script);
    }

    public void safedk_IronSourceWebView_interceptedUrlToStore_a93b2166ae300fdb0390d772d239bf26() {
        String script = generateJSToInject(Constants.JSMethods.INTERCEPTED_URL_TO_STORE);
        injectJavascript(script);
    }

    private void safedk_IronSourceWebView_injectJavascript_f09e4351cdfd093d5ff7f5dbe786b783(String p0, String p1) {
        if (!isControllerStateReady() && controllerCommandSupportsQueue(p0)) {
            this.mControllerCommandsQueue.add(p1);
        } else {
            injectJavascript(p1);
        }
    }

    private boolean safedk_IronSourceWebView_isControllerStateReady_07a0baeb36f518017a7c19d1f654c4c5() {
        return SSAEnums.ControllerState.Ready.equals(this.mControllerState);
    }

    private void safedk_IronSourceWebView_injectJavascript_13905475c8b09033e786518e3e3bcbc1(String p0) {
        if (!TextUtils.isEmpty(p0)) {
            String catchClosure = "empty";
            if (getDebugMode() == SSAEnums.DebugMode.MODE_0.getValue()) {
                catchClosure = "console.log(\"JS exeption: \" + JSON.stringify(e));";
            } else if (getDebugMode() >= SSAEnums.DebugMode.MODE_1.getValue() && getDebugMode() <= SSAEnums.DebugMode.MODE_3.getValue()) {
                catchClosure = "console.log(\"JS exeption: \" + JSON.stringify(e));";
            }
            final StringBuilder scriptBuilder = new StringBuilder();
            scriptBuilder.append("try{").append(p0).append("}catch(e){").append(catchClosure).append("}");
            final String url = "javascript:" + scriptBuilder.toString();
            runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.5
                @Override // java.lang.Runnable
                public void run() {
                    com.ironsource.sdk.utils.Logger.i(IronSourceWebView.access$300(IronSourceWebView.this), url);
                    try {
                        if (IronSourceWebView.access$6700(IronSourceWebView.this) != null) {
                            if (IronSourceWebView.access$6700(IronSourceWebView.this).booleanValue()) {
                                IronSourceWebView.access$6800(IronSourceWebView.this, scriptBuilder.toString());
                            } else {
                                ironSourceNetworkBridge.webviewLoadUrl(IronSourceWebView.this, url);
                            }
                        } else if (Build.VERSION.SDK_INT >= 19) {
                            try {
                                IronSourceWebView.access$6800(IronSourceWebView.this, scriptBuilder.toString());
                                IronSourceWebView.access$6702(IronSourceWebView.this, true);
                            } catch (NoSuchMethodError e) {
                                com.ironsource.sdk.utils.Logger.e(IronSourceWebView.access$300(IronSourceWebView.this), "evaluateJavascrip NoSuchMethodError: SDK version=" + Build.VERSION.SDK_INT + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e);
                                ironSourceNetworkBridge.webviewLoadUrl(IronSourceWebView.this, url);
                                IronSourceWebView.access$6702(IronSourceWebView.this, false);
                            } catch (Throwable e2) {
                                com.ironsource.sdk.utils.Logger.e(IronSourceWebView.access$300(IronSourceWebView.this), "evaluateJavascrip Exception: SDK version=" + Build.VERSION.SDK_INT + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + e2);
                                ironSourceNetworkBridge.webviewLoadUrl(IronSourceWebView.this, url);
                                IronSourceWebView.access$6702(IronSourceWebView.this, false);
                            }
                        } else {
                            ironSourceNetworkBridge.webviewLoadUrl(IronSourceWebView.this, url);
                            IronSourceWebView.access$6702(IronSourceWebView.this, false);
                        }
                    } catch (Throwable t) {
                        com.ironsource.sdk.utils.Logger.e(IronSourceWebView.access$300(IronSourceWebView.this), "injectJavascript: " + t.toString());
                        ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=injectJavaScript");
                    }
                }
            });
        }
    }

    @SuppressLint({"NewApi"})
    private void safedk_IronSourceWebView_evaluateJavascriptKitKat_ca64fc5c8a49cd02eb1a1b5c201cfd1e(String p0) {
        evaluateJavascript(p0, null);
    }

    private boolean safedk_IronSourceWebView_controllerCommandSupportsQueue_b63d6909bf3da2e38dd8f4dd3bc0140f(String p0) {
        ArrayList<String> supportedCommand = new ArrayList<>();
        supportedCommand.add(Constants.JSMethods.UPDATE_CONSENT_INFO);
        return supportedCommand.contains(p0);
    }

    public Context safedk_IronSourceWebView_getCurrentActivityContext_4199eb10d2768854897ce671b1b14bbc() {
        MutableContextWrapper mctx = (MutableContextWrapper) this.mCurrentActivityContext;
        return mctx.getBaseContext();
    }

    private String safedk_IronSourceWebView_getRequestParameters_50d8402468862b1680abcf445e4c4f09(JSONObject p0) {
        DeviceProperties properties = DeviceProperties.getInstance(getContext());
        StringBuilder builder = new StringBuilder();
        String sdkVer = DeviceProperties.getSupersonicSdkVersion();
        if (!TextUtils.isEmpty(sdkVer)) {
            builder.append(Constants.RequestParameters.SDK_VERSION).append(Constants.RequestParameters.EQUAL).append(sdkVer).append(Constants.RequestParameters.AMPERSAND);
        }
        String osType = properties.getDeviceOsType();
        if (!TextUtils.isEmpty(osType)) {
            builder.append(Constants.RequestParameters.DEVICE_OS).append(Constants.RequestParameters.EQUAL).append(osType);
        }
        String serverControllerUrl = SDKUtils.getControllerUrl();
        Uri downloadUri = Uri.parse(serverControllerUrl);
        if (downloadUri != null) {
            String scheme = downloadUri.getScheme() + ":";
            String host = downloadUri.getHost();
            int port = downloadUri.getPort();
            if (port != -1) {
                host = host + ":" + port;
            }
            builder.append(Constants.RequestParameters.AMPERSAND).append(Constants.RequestParameters.PROTOCOL).append(Constants.RequestParameters.EQUAL).append(scheme);
            builder.append(Constants.RequestParameters.AMPERSAND).append("domain").append(Constants.RequestParameters.EQUAL).append(host);
            if (p0.keys().hasNext()) {
                try {
                    JSONObject conf = new JSONObject(p0, new String[]{Constants.RequestParameters.IS_SECURED, Constants.RequestParameters.APPLICATION_KEY});
                    String config = conf.toString();
                    if (!TextUtils.isEmpty(config)) {
                        builder.append(Constants.RequestParameters.AMPERSAND).append(Constants.RequestParameters.CONTROLLER_CONFIG).append(Constants.RequestParameters.EQUAL).append(config);
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            builder.append(Constants.RequestParameters.AMPERSAND).append("debug").append(Constants.RequestParameters.EQUAL).append(getDebugMode());
        }
        return builder.toString();
    }

    private void safedk_IronSourceWebView_closeWebView_35fe61c30ef002cf722d6d303bb715b9() {
        if (this.mChangeListener != null) {
            this.mChangeListener.onCloseRequested();
        }
    }

    private WebView safedk_IronSourceWebView_getWebview_44ced29aeadbe1385c83a2beed8b3f7c() {
        return this;
    }

    private void safedk_IronSourceWebView_responseBack_05ada3be43a8c3fca82f5a04b68245e3(String p0, boolean p1, String p2, String p3) {
        SSAObj ssaObj = new SSAObj(p0);
        String success = ssaObj.getString(JSON_KEY_SUCCESS);
        String fail = ssaObj.getString(JSON_KEY_FAIL);
        String funToCall = null;
        if (p1) {
            if (!TextUtils.isEmpty(success)) {
                funToCall = success;
            }
        } else if (!TextUtils.isEmpty(fail)) {
            funToCall = fail;
        }
        if (!TextUtils.isEmpty(funToCall)) {
            if (!TextUtils.isEmpty(p2)) {
                try {
                    JSONObject jsObj = new JSONObject(p0);
                    p0 = jsObj.put(Constants.ParametersKeys.ERR_MSG, p2).toString();
                } catch (JSONException e) {
                }
            }
            if (!TextUtils.isEmpty(p3)) {
                try {
                    JSONObject jsObj2 = new JSONObject(p0);
                    p0 = jsObj2.put(Constants.ParametersKeys.ERR_CODE, p3).toString();
                } catch (JSONException e2) {
                }
            }
            String script = generateJSToInject(funToCall, p0);
            injectJavascript(script);
        }
    }

    private String safedk_IronSourceWebView_extractSuccessFunctionToCall_07291859ea27682345cb2f83b67e50e9(String p0) {
        SSAObj ssaObj = new SSAObj(p0);
        String funToCall = ssaObj.getString(JSON_KEY_SUCCESS);
        return funToCall;
    }

    private String safedk_IronSourceWebView_extractFailFunctionToCall_9c91a377b4ff62087086f92994a44026(String p0) {
        SSAObj ssaObj = new SSAObj(p0);
        String funToCall = ssaObj.getString(JSON_KEY_FAIL);
        return funToCall;
    }

    private String safedk_IronSourceWebView_parseToJson_77bb2b82956a6f9290cade3908717637(String p0, String p1, String p2, String p3, String p4, String p5, String p6, String p7, String p8, boolean p9) {
        JSONObject jsObj = new JSONObject();
        try {
            if (!TextUtils.isEmpty(p0) && !TextUtils.isEmpty(p1)) {
                jsObj.put(p0, SDKUtils.encodeString(p1));
            }
            if (!TextUtils.isEmpty(p2) && !TextUtils.isEmpty(p3)) {
                jsObj.put(p2, SDKUtils.encodeString(p3));
            }
            if (!TextUtils.isEmpty(p4) && !TextUtils.isEmpty(p5)) {
                jsObj.put(p4, SDKUtils.encodeString(p5));
            }
            if (!TextUtils.isEmpty(p6) && !TextUtils.isEmpty(p7)) {
                jsObj.put(p6, SDKUtils.encodeString(p7));
            }
            if (!TextUtils.isEmpty(p8)) {
                jsObj.put(p8, p9);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), Constants.NATIVE_EXCEPTION_BASE_URL + e.getStackTrace()[0].getMethodName());
        }
        return jsObj.toString();
    }

    private String safedk_IronSourceWebView_mapToJson_b321a95578ec122bc6af79cefce5066e(Map<String, String> map) {
        JSONObject jsObj = new JSONObject();
        if (map != null && !map.isEmpty()) {
            for (String key : map.keySet()) {
                String value = map.get(key);
                try {
                    jsObj.put(key, SDKUtils.encodeString(value));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        return jsObj.toString();
    }

    private Object[] safedk_IronSourceWebView_getDeviceParams_2f6cab02972904cc8b925c10e208c45f(Context p0) {
        boolean fail = false;
        DeviceProperties deviceProperties = DeviceProperties.getInstance(p0);
        JSONObject jsObj = new JSONObject();
        try {
            jsObj.put(Constants.RequestParameters.APP_ORIENTATION, SDKUtils.translateRequestedOrientation(DeviceStatus.getActivityRequestedOrientation(getCurrentActivityContext())));
            String deviceOem = deviceProperties.getDeviceOem();
            if (deviceOem != null) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_OEM), SDKUtils.encodeString(deviceOem));
            }
            String deviceModel = deviceProperties.getDeviceModel();
            if (deviceModel != null) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_MODEL), SDKUtils.encodeString(deviceModel));
            } else {
                fail = true;
            }
            SDKUtils.loadGoogleAdvertiserInfo(p0);
            String advertiserId = SDKUtils.getAdvertiserId();
            Boolean isLAT = Boolean.valueOf(SDKUtils.isLimitAdTrackingEnabled());
            if (!TextUtils.isEmpty(advertiserId)) {
                com.ironsource.sdk.utils.Logger.i(this.TAG, "add AID and LAT");
                jsObj.put("isLimitAdTrackingEnabled", isLAT);
                StringBuilder aid = new StringBuilder().append(Constants.RequestParameters.DEVICE_IDS).append(Constants.RequestParameters.LEFT_BRACKETS).append(Constants.RequestParameters.AID).append(Constants.RequestParameters.RIGHT_BRACKETS);
                jsObj.put(aid.toString(), SDKUtils.encodeString(advertiserId));
            }
            String deviceOSType = deviceProperties.getDeviceOsType();
            if (deviceOSType != null) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_OS), SDKUtils.encodeString(deviceOSType));
            } else {
                fail = true;
            }
            String deviceOSVersion = deviceProperties.getDeviceOsVersion();
            if (deviceOSVersion != null) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_OS_VERSION), deviceOSVersion.replaceAll("[^0-9/.]", ""));
            } else {
                fail = true;
            }
            String deviceApiLevel = String.valueOf(deviceProperties.getDeviceApiLevel());
            if (deviceApiLevel != null) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_API_LEVEL), deviceApiLevel);
            } else {
                fail = true;
            }
            String ssaSDKVersion = DeviceProperties.getSupersonicSdkVersion();
            if (ssaSDKVersion != null) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.SDK_VERSION), SDKUtils.encodeString(ssaSDKVersion));
            }
            if (deviceProperties.getDeviceCarrier() != null && deviceProperties.getDeviceCarrier().length() > 0) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.MOBILE_CARRIER), SDKUtils.encodeString(deviceProperties.getDeviceCarrier()));
            }
            String connectionType = ConnectivityService.getConnectionType(p0);
            if (!TextUtils.isEmpty(connectionType)) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.CONNECTION_TYPE), SDKUtils.encodeString(connectionType));
            } else {
                fail = true;
            }
            String deviceLanguage = p0.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(deviceLanguage)) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_LANGUAGE), SDKUtils.encodeString(deviceLanguage.toUpperCase()));
            }
            if (SDKUtils.isExternalStorageAvailable()) {
                long freeDiskSize = DeviceStatus.getAvailableMemorySizeInMegaBytes(this.mCacheDirectory);
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.DISK_FREE_SIZE), SDKUtils.encodeString(String.valueOf(freeDiskSize)));
            } else {
                fail = true;
            }
            int deviceWidth = DeviceStatus.getDeviceWidth();
            String width = String.valueOf(deviceWidth);
            if (!TextUtils.isEmpty(width)) {
                StringBuilder key = new StringBuilder();
                key.append(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_SCREEN_SIZE)).append(Constants.RequestParameters.LEFT_BRACKETS).append(SDKUtils.encodeString("width")).append(Constants.RequestParameters.RIGHT_BRACKETS);
                jsObj.put(key.toString(), SDKUtils.encodeString(width));
            } else {
                fail = true;
            }
            int deviceHeigh = DeviceStatus.getDeviceHeight();
            String height = String.valueOf(deviceHeigh);
            StringBuilder key2 = new StringBuilder();
            key2.append(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_SCREEN_SIZE)).append(Constants.RequestParameters.LEFT_BRACKETS).append(SDKUtils.encodeString("height")).append(Constants.RequestParameters.RIGHT_BRACKETS);
            jsObj.put(key2.toString(), SDKUtils.encodeString(height));
            String packageName = ApplicationContext.getPackageName(getContext());
            if (!TextUtils.isEmpty(packageName)) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.PACKAGE_NAME), SDKUtils.encodeString(packageName));
            }
            float deviceScale = DeviceStatus.getDeviceDensity();
            String scaleStr = String.valueOf(deviceScale);
            if (!TextUtils.isEmpty(scaleStr)) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_SCREEN_SCALE), SDKUtils.encodeString(scaleStr));
            }
            boolean isRoot = DeviceStatus.isRootedDevice();
            String rootStr = String.valueOf(isRoot);
            if (!TextUtils.isEmpty(rootStr)) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.IS_ROOT_DEVICE), SDKUtils.encodeString(rootStr));
            }
            float deviceVolume = DeviceProperties.getInstance(p0).getDeviceVolume(p0);
            if (!TextUtils.isEmpty(rootStr)) {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.DEVICE_VOLUME), deviceVolume);
            }
            Context ctx = getCurrentActivityContext();
            if (Build.VERSION.SDK_INT >= 19 && (ctx instanceof Activity)) {
                jsObj.put(SDKUtils.encodeString("immersiveMode"), DeviceStatus.isImmersiveSupported((Activity) ctx));
            }
            jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.BATTERY_LEVEL), DeviceStatus.getBatteryLevel(ctx));
            jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.NETWORK_MCC), ConnectivityService.getNetworkMCC(ctx));
            jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.NETWORK_MNC), ConnectivityService.getNetworkMNC(ctx));
            jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.PHONE_TYPE), ConnectivityService.getPhoneType(ctx));
            jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.SIM_OPERATOR), SDKUtils.encodeString(ConnectivityService.getSimOperator(ctx)));
            jsObj.put(SDKUtils.encodeString("lastUpdateTime"), ApplicationContext.getLastUpdateTime(ctx));
            jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.FIRST_INSTALL_TIME), ApplicationContext.getFirstInstallTime(ctx));
            jsObj.put(SDKUtils.encodeString("appVersion"), SDKUtils.encodeString(ApplicationContext.getApplicationVersionName(ctx)));
        } catch (JSONException e) {
            e.printStackTrace();
            ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), Constants.NATIVE_EXCEPTION_BASE_URL + e.getStackTrace()[0].getMethodName());
        }
        Object[] result = {jsObj.toString(), Boolean.valueOf(fail)};
        return result;
    }

    private Object[] safedk_IronSourceWebView_getApplicationParams_01033f0de139c63bd4b1ae8f5452accd(String p0, String p1) {
        boolean fail = false;
        JSONObject jsObj = new JSONObject();
        String appKey = "";
        String userId = "";
        Map<String, String> productExtraParams = null;
        if (!TextUtils.isEmpty(p0)) {
            SSAEnums.ProductType type = getStringProductTypeAsEnum(p0);
            if (type == SSAEnums.ProductType.RewardedVideo || type == SSAEnums.ProductType.Interstitial) {
                ProductParameters productParameters = this.mProductParametersCollection.getProductParameters(type);
                appKey = productParameters.appKey;
                userId = productParameters.userId;
                DemandSource demandSource = this.mDemandSourceManager.getDemandSourceByName(type, p1);
                if (demandSource != null) {
                    productExtraParams = demandSource.getExtraParams();
                    productExtraParams.put("demandSourceName", p1);
                }
            } else if (type == SSAEnums.ProductType.OfferWall) {
                appKey = this.mOWAppKey;
                userId = this.mOWUserId;
                productExtraParams = this.mOWExtraParameters;
            }
            try {
                jsObj.put(Constants.ParametersKeys.PRODUCT_TYPE, p0);
            } catch (JSONException e) {
                e.printStackTrace();
                ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=noProductType");
            }
        } else {
            fail = true;
        }
        if (!TextUtils.isEmpty(userId)) {
            try {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.APPLICATION_USER_ID), SDKUtils.encodeString(userId));
            } catch (JSONException e2) {
                e2.printStackTrace();
                ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=encodeAppUserId");
            }
        } else {
            fail = true;
        }
        if (!TextUtils.isEmpty(appKey)) {
            try {
                jsObj.put(SDKUtils.encodeString(Constants.RequestParameters.APPLICATION_KEY), SDKUtils.encodeString(appKey));
            } catch (JSONException e3) {
                e3.printStackTrace();
                ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=encodeAppKey");
            }
        } else {
            fail = true;
        }
        if (productExtraParams != null && !productExtraParams.isEmpty()) {
            for (Map.Entry<String, String> entry : productExtraParams.entrySet()) {
                if (entry.getKey().equalsIgnoreCase("sdkWebViewCache")) {
                    setWebviewCache(entry.getValue());
                }
                try {
                    jsObj.put(SDKUtils.encodeString(entry.getKey()), SDKUtils.encodeString(entry.getValue()));
                } catch (JSONException e4) {
                    e4.printStackTrace();
                    ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=extraParametersToJson");
                }
            }
        }
        Object[] result = {jsObj.toString(), Boolean.valueOf(fail)};
        return result;
    }

    private Object[] safedk_IronSourceWebView_getAppsStatus_597ae877621069793222ef02b8fd9c80(String p0, String p1) {
        boolean fail = false;
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(p0) && !p0.equalsIgnoreCase("null")) {
                if (!TextUtils.isEmpty(p1) && !p1.equalsIgnoreCase("null")) {
                    Context ctx = getContext();
                    List<ApplicationInfo> packages = DeviceStatus.getInstalledApplications(ctx);
                    JSONArray appIdsArray = new JSONArray(p0);
                    JSONObject bundleIds = new JSONObject();
                    for (int i = 0; i < appIdsArray.length(); i++) {
                        String appId = appIdsArray.getString(i).trim();
                        if (!TextUtils.isEmpty(appId)) {
                            JSONObject isInstalled = new JSONObject();
                            boolean found = false;
                            for (ApplicationInfo packageInfo : packages) {
                                if (appId.equalsIgnoreCase(packageInfo.packageName)) {
                                    isInstalled.put(IS_INSTALLED, true);
                                    bundleIds.put(appId, isInstalled);
                                    found = true;
                                    break;
                                }
                            }
                            if (!found) {
                                isInstalled.put(IS_INSTALLED, false);
                                bundleIds.put(appId, isInstalled);
                            }
                        }
                    }
                    jSONObject.put(RESULT, bundleIds);
                    jSONObject.put(REQUEST_ID, p1);
                } else {
                    fail = true;
                    jSONObject.put("error", "requestId is null or empty");
                }
            } else {
                fail = true;
                jSONObject.put("error", "appIds is null or empty");
            }
        } catch (Exception e) {
            fail = true;
        }
        Object[] finalResult = {jSONObject.toString(), Boolean.valueOf(fail)};
        return finalResult;
    }

    public void safedk_IronSourceWebView_onFileDownloadSuccess_601a8d5f31e9152cfa331ab69dc8f903(SSAFile p0) {
        if (p0.getFile().contains(Constants.MOBILE_CONTROLLER_HTML)) {
            load(1);
        } else {
            assetCached(p0.getFile(), p0.getPath());
        }
    }

    public void safedk_IronSourceWebView_onFileDownloadFail_19a09fd2f1a2f468ca299d7ab2e0d2c9(SSAFile p0) {
        if (p0.getFile().contains(Constants.MOBILE_CONTROLLER_HTML)) {
            this.mGlobalControllerTimer.cancel();
            Collection<DemandSource> demandSources = this.mDemandSourceManager.getDemandSources(SSAEnums.ProductType.RewardedVideo);
            for (DemandSource demandSource : demandSources) {
                if (demandSource.getDemandSourceInitState() == 1) {
                    sendProductErrorMessage(SSAEnums.ProductType.RewardedVideo, demandSource.getDemandSourceName());
                }
            }
            Collection<DemandSource> demandSources2 = this.mDemandSourceManager.getDemandSources(SSAEnums.ProductType.Interstitial);
            for (DemandSource demandSource2 : demandSources2) {
                if (demandSource2.getDemandSourceInitState() == 1) {
                    sendProductErrorMessage(SSAEnums.ProductType.Interstitial, demandSource2.getDemandSourceName());
                }
            }
            if (this.mOWmiss) {
                sendProductErrorMessage(SSAEnums.ProductType.OfferWall, null);
            }
            if (this.mOWCreditsMiss) {
                sendProductErrorMessage(SSAEnums.ProductType.OfferWallCredits, null);
                return;
            }
            return;
        }
        assetCachedFailed(p0.getFile(), p0.getPath(), p0.getErrMsg());
    }

    public void safedk_IronSourceWebView_onDownloadStart_dd73f9119315312bdd73ce19e1407473(String p0, String p1, String p2, String p3, long p4) {
        com.ironsource.sdk.utils.Logger.i(this.TAG, p0 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + p3);
    }

    private void safedk_IronSourceWebView_toastingErrMsg_9fc6f86211a4e747f96855cd7c828883(final String p0, String p1) {
        SSAObj ssaObj = new SSAObj(p1);
        final String message = ssaObj.getString(Constants.ParametersKeys.ERR_MSG);
        if (!TextUtils.isEmpty(message)) {
            runOnUiThread(new Runnable() { // from class: com.ironsource.sdk.controller.IronSourceWebView.6
                @Override // java.lang.Runnable
                public void run() {
                    if (IronSourceWebView.this.getDebugMode() == SSAEnums.DebugMode.MODE_3.getValue()) {
                        Toast.makeText(IronSourceWebView.this.getCurrentActivityContext(), p0 + " : " + message, 1).show();
                    }
                }
            });
        }
    }

    public void safedk_IronSourceWebView_setControllerKeyPressed_3bd39b50d3825779bc5835d22ca25952(String p0) {
        this.mControllerKeyPressed = p0;
    }

    public String safedk_IronSourceWebView_getControllerKeyPressed_a1f8c3135265ac568b0d6d3319dcacb7() {
        String keyPressed = this.mControllerKeyPressed;
        setControllerKeyPressed("interrupt");
        return keyPressed;
    }

    public void safedk_IronSourceWebView_deviceStatusChanged_a91f84d212251ec105da2c4f4298c0f6(String p0) {
        String params = parseToJson(Constants.RequestParameters.CONNECTION_TYPE, p0, null, null, null, null, null, null, null, false);
        String script = generateJSToInject(Constants.JSMethods.DEVICE_STATUS_CHANGED, params);
        injectJavascript(script);
    }

    public void safedk_IronSourceWebView_engageEnd_adc7fc3800e8316d5ab0507d14545d30(String p0) {
        if (p0.equals("forceClose")) {
            closeWebView();
        }
        String params = parseToJson("action", p0, null, null, null, null, null, null, null, false);
        String script = generateJSToInject(Constants.JSMethods.ENGAGE_END, params);
        injectJavascript(script);
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.IronSourceWebView$7, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    class AnonymousClass7 extends BroadcastReceiver {
        final /* synthetic */ IronSourceWebView this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass7(IronSourceWebView this$0) {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView$7;-><init>(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, startTimeStats);
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView$7;-><init>(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView$7;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(b.e)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView$7;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_IronSourceWebView$7_onReceive_c232a062a35cd2c28426765138fd3439(context, intent);
                startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView$7;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass7(IronSourceWebView p1, StartTimeStats p2) {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView$7;-><init>(Lcom/ironsource/sdk/controller/IronSourceWebView;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.supersonicads|Lcom/ironsource/sdk/controller/IronSourceWebView$7;-><init>(Lcom/ironsource/sdk/controller/IronSourceWebView;)V")) {
                this.this$0 = p1;
            } else {
                this.this$0 = p1;
            }
        }

        public void safedk_IronSourceWebView$7_onReceive_c232a062a35cd2c28426765138fd3439(Context p0, Intent p1) {
            if (IronSourceWebView.access$1500(this.this$0) == SSAEnums.ControllerState.Ready) {
                String networkType = "none";
                if (ConnectivityService.isConnectedWifi(p0)) {
                    networkType = "wifi";
                } else if (ConnectivityService.isConnectedMobile(p0)) {
                    networkType = ConnectivityService.NETWORK_TYPE_3G;
                }
                this.this$0.deviceStatusChanged(networkType);
            }
        }
    }

    public void safedk_IronSourceWebView_registerConnectionReceiver_8957f6524ed1de69de4bfab6a333797d(Context p0) {
        p0.registerReceiver(this.mConnectionReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    public void safedk_IronSourceWebView_unregisterConnectionReceiver_2ab3682f4e9b718186f5313b5848a8a6(Context p0) {
        try {
            p0.unregisterReceiver(this.mConnectionReceiver);
        } catch (IllegalArgumentException e) {
        } catch (Exception e1) {
            Log.e(this.TAG, "unregisterConnectionReceiver - " + e1);
            ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), Constants.NATIVE_EXCEPTION_BASE_URL + e1.getStackTrace()[0].getMethodName());
        }
    }

    public void safedk_IronSourceWebView_pause_6134242c0b42c2593b6e2d65cd1fe2e7() {
        if (Build.VERSION.SDK_INT > 10) {
            try {
                onPause();
            } catch (Throwable e) {
                com.ironsource.sdk.utils.Logger.i(this.TAG, "WebViewController: pause() - " + e);
                ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=webviewPause");
            }
        }
    }

    public void safedk_IronSourceWebView_resume_80c2aad6284e214d2edc3d768a2be87f() {
        if (Build.VERSION.SDK_INT > 10) {
            try {
                onResume();
            } catch (Throwable e) {
                com.ironsource.sdk.utils.Logger.i(this.TAG, "WebViewController: onResume() - " + e);
                ironSourceThreadBridge.asyncTaskExecute(new IronSourceAsyncHttpRequestTask(), "https://www.supersonicads.com/mobile/sdk5/log?method=webviewResume");
            }
        }
    }

    public void safedk_IronSourceWebView_setOnWebViewControllerChangeListener_62249b7b6396f1fa6cce6840313ffbca(OnWebViewChangeListener p0) {
        this.mChangeListener = p0;
    }

    public FrameLayout safedk_IronSourceWebView_getLayout_7a5dd54e0cb75726f1adc58a6763daeb() {
        return this.mControllerLayout;
    }

    public boolean safedk_IronSourceWebView_inCustomView_e023dafce02bd957915c2bf23099b374() {
        return this.mCustomView != null;
    }

    public void safedk_IronSourceWebView_hideCustomView_3770aa4f2925b1668b229eeb6cadd5be() {
        this.mWebChromeClient.onHideCustomView();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class State {
        private static final /* synthetic */ State[] $VALUES = null;
        public static final State Display = null;
        public static final State Gone = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView$State;-><clinit>()V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView$State;-><clinit>()V");
            safedk_IronSourceWebView$State_clinit_19df4b664141c68cc1e3d437b4d854e3();
            startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView$State;-><clinit>()V");
        }

        private State(String str, int i) {
            super(str, i);
        }

        public static State valueOf(String name) {
            return (State) Enum.valueOf(State.class, name);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static void safedk_IronSourceWebView$State_clinit_19df4b664141c68cc1e3d437b4d854e3() {
            Display = new State("Display", 0);
            Gone = new State("Gone", 1);
            $VALUES = new State[]{Display, Gone};
        }
    }

    private void safedk_IronSourceWebView_setWebviewCache_fa1b620bbb5f6b9dab82bfc9dfb20c5d(String p0) {
        if (p0.equalsIgnoreCase("0")) {
            getSettings().setCacheMode(2);
        } else {
            getSettings().setCacheMode(-1);
        }
    }

    public boolean safedk_IronSourceWebView_handleSearchKeysURLs_0473130131bb8168d4f8ead7bba2df1d(String p0) throws Exception {
        List<String> searchKeys = IronSourceSharedPrefHelper.getSupersonicPrefHelper().getSearchKeys();
        if (searchKeys != null) {
            try {
                if (!searchKeys.isEmpty()) {
                    for (String key : searchKeys) {
                        if (p0.contains(key)) {
                            UrlHandler.openUrl(getCurrentActivityContext(), p0);
                            return true;
                        }
                    }
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
        return false;
    }

    public void safedk_IronSourceWebView_setState_a7dae91f5b6be54b9f6b70c55be75284(State p0) {
        this.mState = p0;
    }

    public State safedk_IronSourceWebView_getState_91c35203c713782d1dafbc1d5b28e1b6() {
        return this.mState;
    }

    private void safedk_IronSourceWebView_sendProductErrorMessage_b5f36bb6ffb65957ac85e0e6d50fd824(SSAEnums.ProductType p0, String p1) {
        String action = "";
        switch (AnonymousClass8.$SwitchMap$com$ironsource$sdk$data$SSAEnums$ProductType[p0.ordinal()]) {
            case 1:
                action = Constants.ErrorCodes.InitRV;
                break;
            case 2:
                action = Constants.ErrorCodes.InitIS;
                break;
            case 3:
                action = Constants.ErrorCodes.InitOW;
                break;
            case 4:
                action = Constants.ErrorCodes.ShowOWCredits;
                break;
        }
        triggerOnControllerInitProductFail(SDKUtils.createErrorMessage(action, Constants.ErrorCodes.InitiatingController), p0, p1);
    }

    /* JADX INFO: renamed from: com.ironsource.sdk.controller.IronSourceWebView$8, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$ironsource$sdk$data$SSAEnums$ProductType = null;

        static {
            Logger.d("ironSource|SafeDK: Execution> Lcom/ironsource/sdk/controller/IronSourceWebView$8;-><clinit>()V");
            if (DexBridge.isSDKEnabled(b.e)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.e, "Lcom/ironsource/sdk/controller/IronSourceWebView$8;-><clinit>()V");
                safedk_IronSourceWebView$8_clinit_886cdb1a906acba10e3a8cefd22053d3();
                startTimeStats.stopMeasure("Lcom/ironsource/sdk/controller/IronSourceWebView$8;-><clinit>()V");
            }
        }

        static void safedk_IronSourceWebView$8_clinit_886cdb1a906acba10e3a8cefd22053d3() {
            $SwitchMap$com$ironsource$sdk$data$SSAEnums$ProductType = new int[SSAEnums.ProductType.values().length];
            try {
                $SwitchMap$com$ironsource$sdk$data$SSAEnums$ProductType[SSAEnums.ProductType.RewardedVideo.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$ironsource$sdk$data$SSAEnums$ProductType[SSAEnums.ProductType.Interstitial.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$ironsource$sdk$data$SSAEnums$ProductType[SSAEnums.ProductType.OfferWall.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$com$ironsource$sdk$data$SSAEnums$ProductType[SSAEnums.ProductType.OfferWallCredits.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
        }
    }

    public void safedk_IronSourceWebView_destroy_76f1615501b770d2fc9df47a3e202436() {
        super.destroy();
        if (this.downloadManager != null) {
            this.downloadManager.release();
        }
        if (this.mConnectionReceiver != null) {
            this.mConnectionReceiver = null;
        }
        this.mUiHandler = null;
        this.mCurrentActivityContext = null;
    }

    private String safedk_IronSourceWebView_generateJSToInject_3cbfc2399af9235210895d1e27d7a18b(String p0) {
        StringBuilder script = new StringBuilder();
        script.append("SSA_CORE.SDKController.runFunction('").append(p0).append("');");
        return script.toString();
    }

    private String safedk_IronSourceWebView_generateJSToInject_afb47ab26257787986e528eb700fc3da(String p0, String p1) {
        StringBuilder script = new StringBuilder();
        script.append("SSA_CORE.SDKController.runFunction('").append(p0).append("?parameters=").append(p1).append("');");
        return script.toString();
    }

    private String safedk_IronSourceWebView_generateJSToInject_504207277e10f3e1bee788b845c29eac(String p0, String p1, String p2) {
        StringBuilder script = new StringBuilder();
        script.append("SSA_CORE.SDKController.runFunction('").append(p0).append("','").append(p1).append("','").append(p2).append("');");
        return script.toString();
    }

    private String safedk_IronSourceWebView_generateJSToInject_33700888a42dce5fbdbddb6651c34d73(String p0, String p1, String p2, String p3) {
        StringBuilder script = new StringBuilder();
        script.append("SSA_CORE.SDKController.runFunction('").append(p0).append("?parameters=").append(p1).append("','").append(p2).append("','").append(p3).append("');");
        return script.toString();
    }

    public AdUnitsState safedk_IronSourceWebView_getSavedState_d3a7f65e894f55d1710195602da85ac1() {
        return this.mSavedState;
    }

    public void safedk_IronSourceWebView_restoreState_797fd80f926cee308e88b68ff8f31ff3(AdUnitsState p0) {
        synchronized (this.mSavedStateLocker) {
            if (p0.shouldRestore() && this.mControllerState.equals(SSAEnums.ControllerState.Ready)) {
                Log.d(this.TAG, "restoreState(state:" + p0 + ")");
                int lastAd = p0.getDisplayedProduct();
                if (lastAd != -1) {
                    if (lastAd == SSAEnums.ProductType.RewardedVideo.ordinal()) {
                        Log.d(this.TAG, "onRVAdClosed()");
                        SSAEnums.ProductType type = SSAEnums.ProductType.RewardedVideo;
                        String demandSourceName = p0.getDisplayedDemandSourceName();
                        DSAdProductListener listener = getAdProductListenerByProductType(type);
                        if (listener != null && !TextUtils.isEmpty(demandSourceName)) {
                            listener.onAdProductClose(type, demandSourceName);
                        }
                    } else if (lastAd == SSAEnums.ProductType.Interstitial.ordinal()) {
                        Log.d(this.TAG, "onInterstitialAdClosed()");
                        SSAEnums.ProductType type2 = SSAEnums.ProductType.Interstitial;
                        String demandSourceName2 = p0.getDisplayedDemandSourceName();
                        DSAdProductListener listener2 = getAdProductListenerByProductType(type2);
                        if (listener2 != null && !TextUtils.isEmpty(demandSourceName2)) {
                            listener2.onAdProductClose(type2, demandSourceName2);
                        }
                    } else if (lastAd == SSAEnums.ProductType.OfferWall.ordinal()) {
                        Log.d(this.TAG, "onOWAdClosed()");
                        if (this.mOnOfferWallListener != null) {
                            this.mOnOfferWallListener.onOWAdClosed();
                        }
                    }
                    p0.adOpened(-1);
                    p0.setDisplayedDemandSourceName(null);
                } else {
                    Log.d(this.TAG, "No ad was opened");
                }
                String appKey = p0.getInterstitialAppKey();
                String userId = p0.getInterstitialUserId();
                Collection<DemandSource> demandSources = this.mDemandSourceManager.getDemandSources(SSAEnums.ProductType.Interstitial);
                for (DemandSource demandSource : demandSources) {
                    if (demandSource.getDemandSourceInitState() == 2) {
                        Log.d(this.TAG, "initInterstitial(appKey:" + appKey + ", userId:" + userId + ", demandSource:" + demandSource.getDemandSourceName() + ")");
                        initInterstitial(appKey, userId, demandSource, this.mDSInterstitialListener);
                    }
                }
                String appKey2 = p0.getRVAppKey();
                String userId2 = p0.getRVUserId();
                Collection<DemandSource> demandSources2 = this.mDemandSourceManager.getDemandSources(SSAEnums.ProductType.RewardedVideo);
                for (DemandSource demandSource2 : demandSources2) {
                    if (demandSource2.getDemandSourceInitState() == 2) {
                        String demandSourceName3 = demandSource2.getDemandSourceName();
                        Log.d(this.TAG, "onRVNoMoreOffers()");
                        this.mDSRewardedVideoListener.onRVNoMoreOffers(demandSourceName3);
                        Log.d(this.TAG, "initRewardedVideo(appKey:" + appKey2 + ", userId:" + userId2 + ", demandSource:" + demandSourceName3 + ")");
                        initRewardedVideo(appKey2, userId2, demandSource2, this.mDSRewardedVideoListener);
                    }
                }
                p0.setShouldRestore(false);
            }
            this.mSavedState = p0;
        }
    }

    public boolean safedk_IronSourceWebView_onKeyDown_86f4ea2d0f2f98a867127cf8582a627f(int p0, KeyEvent p1) {
        if (p0 == 4) {
            if (!this.mChangeListener.onBackButtonPressed()) {
                return super.onKeyDown(p0, p1);
            }
            return true;
        }
        return super.onKeyDown(p0, p1);
    }

    void safedk_IronSourceWebView_runOnUiThread_b7742db33e82b6564af65c0d48d74305(Runnable p0) {
        this.mUiHandler.post(p0);
    }
}
