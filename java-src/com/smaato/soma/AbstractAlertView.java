package com.smaato.soma;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKThreadBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.StandardPublisherMethods;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import com.smaato.soma.internal.requests.RequestsBuilder;
import com.smaato.soma.internal.requests.settings.UserSettings;
import com.smaato.soma.internal.utilities.Controller;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class AbstractAlertView<T extends StandardPublisherMethods> {
    public static String TAG;
    protected AlertBannerStateListener mAlertBannerStateListener;
    T mAlertContent;
    private AlertDialog mAlertDialog;
    private Context mContext;
    private String mTitle = "Advertisement";

    static {
        Logger.d("SmaatoSOMASDK|SafeDK: Execution> Lcom/smaato/soma/AbstractAlertView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.smaato")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.smaato", "Lcom/smaato/soma/AbstractAlertView;-><clinit>()V");
            safedk_AbstractAlertView_clinit_084d463b4db13fe28e8ad9bf4366e40a();
            startTimeStats.stopMeasure("Lcom/smaato/soma/AbstractAlertView;-><clinit>()V");
        }
    }

    protected abstract AdListenerInterface createAdListener();

    static void safedk_AbstractAlertView_clinit_084d463b4db13fe28e8ad9bf4366e40a() {
        TAG = "AbstractAlertView";
    }

    public AbstractAlertView(final Context context) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.AbstractAlertView.1
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                AbstractAlertView.this.setContext(context);
                AbstractAlertView.this.init();
                return null;
            }
        }.execute();
    }

    protected void init() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.AbstractAlertView.2
        });
        String userAgent = new WebView(getContext()).getSettings().getUserAgentString();
        RequestsBuilder.getInstance().setUserAgent(userAgent);
    }

    public void setPublisherId(final int publisherId) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.AbstractAlertView.3
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                AbstractAlertView.this.mAlertContent.getAdSettings().setPublisherId(publisherId);
                return null;
            }
        }.execute();
    }

    public void setAdSpaceId(final int adSpaceId) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.AbstractAlertView.4
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                AbstractAlertView.this.mAlertContent.getAdSettings().setAdspaceId(adSpaceId);
                return null;
            }
        }.execute();
    }

    protected Context getContext() {
        return this.mContext;
    }

    protected void setContext(Context mContext) {
        this.mContext = mContext;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public void setTitle(String title) {
        this.mTitle = title;
    }

    public void addAdListener(final AdListenerInterface adListener) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.AbstractAlertView.5
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                AbstractAlertView.this.mAlertContent.addAdListener(adListener);
                return null;
            }
        }.execute();
    }

    public boolean removeAdListener(final AdListenerInterface adListener) {
        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.AbstractAlertView.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Boolean process() throws Exception {
                AbstractAlertView.this.mAlertContent.removeAdListener(adListener);
                return false;
            }
        }.execute().booleanValue();
    }

    public void asyncLoadNewBanner() {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.AbstractAlertView.7
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                if (!(AbstractAlertView.this.mContext instanceof Activity)) {
                    Debugger.showLog(new LogMessage(AbstractAlertView.TAG, "AlertBanner supports only Activity context and not ApplicationContext", 1, DebugCategory.ERROR));
                } else {
                    if (Controller.getInstance().isShouldInit()) {
                        AbstractAlertView.this.init();
                        Controller.getInstance().sdkInitSuccess();
                    }
                    SmaatoSOMASDKThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.smaato.soma.AbstractAlertView.7.1
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractAlertView.this.mAlertContent.asyncLoadNewBanner();
                        }
                    }));
                }
                return null;
            }
        }.execute();
    }

    public void setLocationUpdateEnabled(final boolean updateEnabled) {
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.AbstractAlertView.8
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                AbstractAlertView.this.mAlertContent.setLocationUpdateEnabled(updateEnabled);
                return null;
            }
        }.execute();
    }

    public boolean isLocationUpdateEnabled() {
        return new CrashReportTemplate<Boolean>() { // from class: com.smaato.soma.AbstractAlertView.9
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Boolean process() throws Exception {
                return Boolean.valueOf(AbstractAlertView.this.mAlertContent.isLocationUpdateEnabled());
            }
        }.execute().booleanValue();
    }

    public UserSettings getUserSettings() {
        return new CrashReportTemplate<UserSettings>() { // from class: com.smaato.soma.AbstractAlertView.10
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public UserSettings process() throws Exception {
                return AbstractAlertView.this.mAlertContent.getUserSettings();
            }
        }.execute();
    }

    protected AlertDialog getAlertDialog() {
        return this.mAlertDialog;
    }

    protected void setAlertDialog(AlertDialog mAlertDialog) {
        this.mAlertDialog = mAlertDialog;
    }

    public void dismiss() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.AbstractAlertView.11
        });
        new CrashReportTemplate<Void>() { // from class: com.smaato.soma.AbstractAlertView.12
            @Override // com.smaato.soma.CrashReportTemplate
            public Void process() throws Exception {
                AlertDialog dialogToDismiss = AbstractAlertView.this.getAlertDialog();
                if (dialogToDismiss != null) {
                    dialogToDismiss.dismiss();
                    AbstractAlertView.this.setAlertDialog(null);
                }
                return null;
            }
        }.execute();
    }

    public AlertBannerStateListener getAlertBannerStateListener() {
        return this.mAlertBannerStateListener;
    }

    public void setAlertBannerStateListener(AlertBannerStateListener alertBannerStateListener) {
        this.mAlertBannerStateListener = alertBannerStateListener;
    }
}
