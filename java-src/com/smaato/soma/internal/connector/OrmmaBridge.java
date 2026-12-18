package com.smaato.soma.internal.connector;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Patterns;
import android.webkit.JavascriptInterface;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKCameraBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.ActivityIntentHandler;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.bannerutilities.AbstractBannerPackage;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.settings.DeviceDataCollector;
import com.smaato.soma.internal.utilities.CalendarEventCreator;
import com.smaato.soma.internal.utilities.ImageDownloadProperties;
import com.smaato.soma.internal.utilities.ImageDownloader;
import com.smaato.soma.internal.utilities.SomaCalendar;
import com.smaato.soma.internal.views.CustomWebView;
import com.smaato.soma.measurements.FraudesType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OrmmaBridge {
    private static final String EXTERNAL_BROWSER_TAG = " in external browser.";
    public static final int MRAID_VERSION = 2;
    private Context context;
    private Handler handler;
    private boolean isExpandInvoked;
    private AbstractBannerPackage mPackage;
    private WebView mWebView;
    public final String TAG = "SOMA_Bridge";
    JSONObject resizeProperties = null;

    public Context getContext() {
        return this.context;
    }

    public OrmmaBridge(Handler handler, Context context, AbstractBannerPackage bannerPackage) {
        this.mPackage = null;
        this.handler = null;
        this.context = null;
        this.isExpandInvoked = false;
        this.handler = handler;
        this.context = context;
        this.mPackage = bannerPackage;
        this.isExpandInvoked = false;
    }

    @JavascriptInterface
    public void showAlert(final String message) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Debugger.showLog(new LogMessage("SOMA_Bridge", "alert " + message, 1, DebugCategory.INFO));
                return null;
            }
        }.execute();
    }

    @JavascriptInterface
    public void activate(String event) {
    }

    @JavascriptInterface
    public void deactivate(String event) {
    }

    @JavascriptInterface
    public void close() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.2
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Debugger.showLog(new LogMessage("SOMA_Bridge", "closing ...", 1, DebugCategory.INFO));
                Message msg = OrmmaBridge.this.handler.obtainMessage(102);
                OrmmaBridge.this.handler.sendMessage(msg);
                return null;
            }
        }.execute();
    }

    @JavascriptInterface
    public void legacyExpand(int x, int y, int width, int height, String URL, String expandProperties) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.3
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                OrmmaBridge.this.isExpandInvoked = true;
                if (!OrmmaBridge.this.mPackage.isOrmma()) {
                    Debugger.showLog(new LogMessage("SOMA_Bridge", "legacyExpand", 1, DebugCategory.INFO));
                    return null;
                }
                Debugger.showLog(new LogMessage("SOMA_Bridge", "NOT legacyExpand !mPackage.isOrmma()", 1, DebugCategory.INFO));
                return null;
            }
        }.execute();
    }

    @JavascriptInterface
    public void legacyExpand() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.4
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                OrmmaBridge.this.isExpandInvoked = true;
                if (!OrmmaBridge.this.mPackage.isOrmma()) {
                    Debugger.showLog(new LogMessage("SOMA_Bridge", "legacyExpand ", 1, DebugCategory.INFO));
                    return null;
                }
                return null;
            }
        }.execute();
    }

    @JavascriptInterface
    public void expand(int x, int y, final int width, final int height, final String URL, final String expandProperties) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.5
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                OrmmaBridge.this.isExpandInvoked = true;
                Message msg = OrmmaBridge.this.handler.obtainMessage(101);
                OrmmaBridge.this.handler.sendMessage(msg);
                if (!OrmmaBridge.this.isUserClicked(URL) && height == DeviceDataCollector.getInstance().getScreenHeight()) {
                    OrmmaBridge.this.reportViolation(FraudesType.AUTO_EXPAND, URL);
                }
                Debugger.showLog(new LogMessage("SOMA_Bridge", "expanding to : " + width + "x" + height + expandProperties, 1, DebugCategory.INFO));
                return null;
            }
        }.execute();
    }

    @JavascriptInterface
    public void hide() {
    }

    @JavascriptInterface
    public void open(final String URL) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.6
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                OrmmaBridge.this.redirectPage(URL);
                return null;
            }
        }.execute();
    }

    @JavascriptInterface
    public void open(final String URL, boolean a, boolean b, boolean c) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.7
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                OrmmaBridge.this.redirectPage(URL);
                return null;
            }
        }.execute();
    }

    @JavascriptInterface
    protected void redirectPage(final String URL) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.8
            public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                if (p1 == null) {
                    return;
                }
                BrandSafetyUtils.detectAdClick(p1, "com.smaato");
                SmaatoSOMASDKCameraBridge.activityStartActivity(p0, p1);
            }

            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
            }

            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (URL != null && OrmmaBridge.this.isUserClicked("redirection")) {
                    Debugger.showLog(new LogMessage("SOMA_Bridge", "Opening URL " + URL + OrmmaBridge.EXTERNAL_BROWSER_TAG, 1, DebugCategory.INFO));
                    if (OrmmaBridge.this.shouldRedirectURLToAnotherApp(URL)) {
                        try {
                            Intent intent = Intent.parseUri(URL, 1);
                            if (!URL.equalsIgnoreCase("about:blank")) {
                                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(OrmmaBridge.this.context.getApplicationContext(), intent);
                            }
                        } catch (Exception e) {
                        }
                    } else {
                        ActivityIntentHandler.openBrowserApp(URL, OrmmaBridge.this.getContext());
                    }
                    if (OrmmaBridge.this.mPackage != null && OrmmaBridge.this.mPackage.getBannerView() != null && !OrmmaBridge.this.isExpandInvoked) {
                        Message msg = OrmmaBridge.this.mPackage.getBannerView().getBannerAnimatorHandler().obtainMessage(102);
                        OrmmaBridge.this.mPackage.getBannerView().getBannerAnimatorHandler().sendMessage(msg);
                        return null;
                    }
                    return null;
                }
                OrmmaBridge.this.reportViolation(FraudesType.AUTO_REDIRECT, URL);
                Debugger.showLog(new LogMessage("SOMA_Bridge", "Opening URL " + URL + OrmmaBridge.EXTERNAL_BROWSER_TAG + " failed. User click not detected ...", 1, DebugCategory.WARNING));
                return null;
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldRedirectURLToAnotherApp(String url) {
        try {
            if (Patterns.WEB_URL.matcher(url).matches()) {
                return false;
            }
            Intent test = new Intent("android.intent.action.VIEW", Uri.parse(url));
            return getContext().getPackageManager().resolveActivity(test, 0) != null;
        } catch (Exception e) {
            return false;
        }
    }

    @JavascriptInterface
    public void openMap(String POI, boolean fullscreen) {
    }

    @JavascriptInterface
    public void playAudio(String URL, boolean autoPlay, boolean controls, boolean loop, int position, String startStyle, String stopStyle) {
    }

    @JavascriptInterface
    public void playVideo(String URL, boolean audioMuted, boolean autoPlay, boolean controls, boolean loop, int position, String startStyle, String stopStyle) {
    }

    @JavascriptInterface
    public void resize(int width, int height) {
        Debugger.showLog(new LogMessage("SOMA_Bridge", "resize ORMMA", 1, DebugCategory.DEBUG));
    }

    @JavascriptInterface
    public void show() {
    }

    @JavascriptInterface
    public void foundORMMAAd() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.9
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                Debugger.showLog(new LogMessage("SOMA_Bridge", "Found ORMMA/MRAID banner", 1, DebugCategory.DEBUG));
                OrmmaBridge.this.mPackage.setOrmma(true);
                OrmmaBridge.this.isExpandInvoked = false;
                return null;
            }
        }.execute();
    }

    public WebView getWebView() {
        return this.mWebView;
    }

    public void setWebView(WebView mWebView) {
        this.mWebView = mWebView;
    }

    @JavascriptInterface
    public void setResizeProperties(String properties) {
        try {
            Debugger.showLog(new LogMessage("SOMA_Bridge", "setResizeProperties=" + properties, 1, DebugCategory.INFO));
            this.resizeProperties = new JSONObject(properties);
        } catch (Throwable e) {
            Debugger.showLog(new LogMessage("SOMA_Bridge", "setResizeProperties " + e.getMessage(), 1, DebugCategory.INFO));
        }
    }

    @JavascriptInterface
    public void resize() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.10
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                String widthString = OrmmaBridge.this.resizeProperties.optString("width");
                String heightString = OrmmaBridge.this.resizeProperties.optString("height");
                if (widthString != null && heightString != null && widthString.length() > 0 && heightString.length() > 0) {
                    int width = Integer.parseInt(widthString);
                    int height = Integer.parseInt(heightString);
                    Debugger.showLog(new LogMessage("SOMA_Bridge", "resize : width=" + width + " height=" + height, 1, DebugCategory.INFO));
                    Message msg = OrmmaBridge.this.handler.obtainMessage(103, width, height);
                    OrmmaBridge.this.handler.sendMessage(msg);
                    return null;
                }
                return null;
            }
        }.execute();
    }

    @JavascriptInterface
    public void storePicture(String URL) {
        if (!isUserClicked("store picture")) {
            reportViolation(FraudesType.AUTO_DOWNLOAD, URL);
        } else {
            new AnonymousClass11(URL).execute();
        }
    }

    /* JADX INFO: renamed from: com.smaato.soma.internal.connector.OrmmaBridge$11, reason: invalid class name */
    /* JADX INFO: loaded from: classes5.dex */
    class AnonymousClass11 extends CrashReportTemplate<Void> {
        final /* synthetic */ String val$URL;

        AnonymousClass11(String str) {
            this.val$URL = str;
        }

        /* JADX INFO: renamed from: com.smaato.soma.internal.connector.OrmmaBridge$11$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (AnonymousClass11.this.val$URL != null && !AnonymousClass11.this.val$URL.equalsIgnoreCase("undefined")) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(OrmmaBridge.this.context);
                        builder.setMessage("Do you want to save this picture into your photo album ?").setCancelable(false).setPositiveButton("Yes", new DialogInterface.OnClickListener() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.11.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialog, int id) {
                                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.11.1.2.1
                                    @Override // com.smaato.soma.CrashReportTemplate
                                    public Void process() throws Exception {
                                        SmaatoSOMASDKThreadBridge.asyncTaskExecute(new ImageDownloader(), new ImageDownloadProperties(AnonymousClass11.this.val$URL, OrmmaBridge.this.context));
                                        return null;
                                    }
                                }.execute();
                            }
                        }).setNegativeButton("No", new DialogInterface.OnClickListener() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.11.1.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(final DialogInterface dialog, int id) {
                                new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.11.1.1.1
                                    @Override // com.smaato.soma.CrashReportTemplate
                                    public Void process() throws Exception {
                                        dialog.cancel();
                                        return null;
                                    }
                                }.execute();
                            }
                        });
                        AlertDialog alert = builder.create();
                        alert.show();
                    } else {
                        Debugger.showLog(new LogMessage("SOMA_Bridge", "Bad URL: " + AnonymousClass11.this.val$URL, 1, DebugCategory.WARNING));
                    }
                } catch (Throwable th) {
                    Debugger.showLog(new LogMessage("SOMA_Bridge", "Unable to Store Picture !!", 2, DebugCategory.WARNING));
                }
            }
        }

        @Override // com.smaato.soma.CrashReportTemplate
        public Void process() throws Exception {
            ((Activity) OrmmaBridge.this.context).runOnUiThread(new AnonymousClass1());
            return null;
        }
    }

    @JavascriptInterface
    public void createCalendarEvent(final String properties) {
        if (!isUserClicked("create calendar event")) {
            reportViolation(FraudesType.AUTO_OPEN, properties);
        } else {
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.12
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    JSONObject jsonProperties = new JSONObject(properties);
                    SomaCalendar calendar = new SomaCalendar(jsonProperties);
                    new CalendarEventCreator(calendar, OrmmaBridge.this.context);
                    return null;
                }
            }.execute();
        }
    }

    @JavascriptInterface
    public void playVideo(final String URL) {
        if (!isUserClicked("play video")) {
            reportViolation(FraudesType.AUTO_PLAY, URL);
        } else {
            new CrashReportTemplate<Void>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.13
                @Override // com.smaato.soma.CrashReportTemplate
                public Void process() throws Exception {
                    if (URL != null && !URL.equalsIgnoreCase("undefined") && URL.length() > 0) {
                        ActivityIntentHandler.openBrowserApp(URL, OrmmaBridge.this.getContext());
                        return null;
                    }
                    Debugger.showLog(new LogMessage("SOMA_Bridge", "Bad URL: " + URL, 1, DebugCategory.WARNING));
                    return null;
                }
            }.execute();
        }
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public boolean isUserClicked(final String message) {
        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.14
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Boolean process() throws Exception {
                CustomWebView wView = (CustomWebView) OrmmaBridge.this.mPackage.getView();
                boolean result = wView.isUserClicked();
                if (!result) {
                    Debugger.showLog(new LogMessage("SOMA_Bridge", "User Click not detected, escaping " + message + " ...", 1, DebugCategory.WARNING));
                }
                return Boolean.valueOf(result);
            }
        }.execute().booleanValue();
    }

    public boolean reportViolation(final FraudesType fraudesType, final String urlString) {
        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.internal.connector.OrmmaBridge.15
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Boolean process() throws Exception {
                ((CustomWebView) OrmmaBridge.this.mPackage.getView()).reportViolation(fraudesType, urlString, OrmmaBridge.this.getURLTraces(OrmmaBridge.this.mPackage.getView()));
                return true;
            }
        }.execute().booleanValue();
    }

    public List<String> getURLTraces(WebView view) {
        if (view != null) {
            try {
                WebBackForwardList mWebBackForwardList = view.copyBackForwardList();
                if (mWebBackForwardList == null || mWebBackForwardList.getSize() <= 0) {
                    return null;
                }
                List<String> urltraces = new ArrayList<>();
                for (int i = 0; i < mWebBackForwardList.getSize(); i++) {
                    String url = mWebBackForwardList.getItemAtIndex(i).getOriginalUrl();
                    String getUrlStr = mWebBackForwardList.getItemAtIndex(i).getUrl();
                    if (url != null) {
                        urltraces.add(url);
                    }
                    if (getUrlStr != null) {
                        if (url == null) {
                            urltraces.add(getUrlStr);
                        } else if (url != null && !url.equals(getUrlStr)) {
                            urltraces.add(getUrlStr);
                        }
                    }
                }
                return urltraces;
            } catch (Exception e) {
            }
        }
        return null;
    }
}
