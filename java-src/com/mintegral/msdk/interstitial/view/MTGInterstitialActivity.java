package com.mintegral.msdk.interstitial.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.b.b;
import com.mintegral.msdk.b.d;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.q;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.base.webview.BrowserView;
import com.mintegral.msdk.interstitial.c.a;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.mtgjscommon.windvane.c;
import com.mintegral.msdk.out.Campaign;
import com.mintegral.msdk.out.NativeListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class MTGInterstitialActivity extends Activity {
    public static final String INTENT_CAMAPIGN = "campaign";
    public static final String INTENT_UNIT_ID = "unitId";
    public static final long WATI_JS_INVOKE = 2000;
    public static final long WEB_LOAD_TIME = 15000;
    Runnable a;
    Runnable b;
    private boolean c;
    private boolean d;
    private CampaignEx e;
    private WindVaneWebView f;
    private RelativeLayout g;
    private a.c h;
    private boolean i;
    private Handler j;
    private com.mintegral.msdk.click.a k;
    public boolean mIsMtgPage;
    public ProgressBar mProgressBar;
    public String mUnitid;

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGInterstitialActivity() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;-><init>()V");
    }

    public static Serializable safedk_Intent_getSerializableExtra_960266fa42509261dadc809ebdff4a70(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_MTGInterstitialActivity_onCreate_9a6410d7b92db53e5bff0fb2fa458b08(bundle);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;->onDestroy()V");
        safedk_MTGInterstitialActivity_onDestroy_4d173269df230fbf520b0ef6dbe241dd();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;->onDestroy()V");
    }

    private MTGInterstitialActivity(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/interstitial/view/MTGInterstitialActivity;-><init>()V")) {
            this.c = false;
            this.d = false;
            this.mIsMtgPage = false;
            this.j = new Handler() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.1
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                }
            };
            this.a = new Runnable() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.5
                @Override // java.lang.Runnable
                public final void run() {
                    h.d("MTGInterstitialActivity", "load page timeOut");
                    if (MTGInterstitialActivity.this.d) {
                        h.d("MTGInterstitialActivity", "mLoadTimeTask 已经打开非mtg的页面了 return ");
                        return;
                    }
                    MTGInterstitialActivity.f(MTGInterstitialActivity.this);
                    if (MTGInterstitialActivity.this.h != null) {
                        MTGInterstitialActivity.this.h.a("load page timeout");
                        if (MTGInterstitialActivity.this.f != null) {
                            MTGInterstitialActivity.this.f.setVisibility(8);
                            MTGInterstitialActivity.this.f.setWebViewListener(null);
                            MTGInterstitialActivity.this.f.release();
                        }
                        MTGInterstitialActivity.this.hideLoading();
                    }
                }
            };
            this.b = new Runnable() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.6
                @Override // java.lang.Runnable
                public final void run() {
                    h.d("MTGInterstitialActivity", "mWaitJsInvokeTask 开始执行run方法");
                    if (!MTGInterstitialActivity.this.mIsMtgPage) {
                        com.mintegral.msdk.interstitial.b.a.a().a(MTGInterstitialActivity.this.e, MTGInterstitialActivity.this.mUnitid);
                        if (MTGInterstitialActivity.this.c) {
                            h.b("MTGInterstitialActivity", "mWaitJsInvokeTask webview 已加载超时 return");
                            return;
                        }
                        MTGInterstitialActivity.j(MTGInterstitialActivity.this);
                        MTGInterstitialActivity.this.hideLoading();
                        MTGInterstitialActivity.this.showWebView();
                        h.d("MTGInterstitialActivity", "mWaitJsInvokeTask 最终显示非mtg的页面 ");
                        return;
                    }
                    h.b("MTGInterstitialActivity", "mWaitJsInvokeTask getinfo 已调用 return");
                }
            };
        }
    }

    static /* synthetic */ boolean a(MTGInterstitialActivity mTGInterstitialActivity) {
        mTGInterstitialActivity.i = true;
        return true;
    }

    static /* synthetic */ boolean f(MTGInterstitialActivity mTGInterstitialActivity) {
        mTGInterstitialActivity.c = true;
        return true;
    }

    static /* synthetic */ boolean j(MTGInterstitialActivity mTGInterstitialActivity) {
        mTGInterstitialActivity.d = true;
        return true;
    }

    protected void safedk_MTGInterstitialActivity_onCreate_9a6410d7b92db53e5bff0fb2fa458b08(Bundle p0) {
        super.onCreate(p0);
        try {
            requestWindowFeature(1);
            int iA = q.a(getApplicationContext(), "mintegral_interstitial_activity", TtmlNode.TAG_LAYOUT);
            if (iA != -1) {
                setContentView(iA);
                initView();
                a();
                this.g.setOnClickListener(new View.OnClickListener() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MTGInterstitialActivity.this.finish();
                    }
                });
                if (this.f != null && this.e != null) {
                    BrowserView.MTGDownloadListener mTGDownloadListener = new BrowserView.MTGDownloadListener(this.e);
                    mTGDownloadListener.setTitle(this.e.getAppName());
                    this.f.setDownloadListener(mTGDownloadListener);
                }
                b();
                try {
                    if (this.e != null && !TextUtils.isEmpty(this.e.getHtmlUrl())) {
                        h.b("MTGInterstitialActivity", "url:" + this.e.getHtmlUrl());
                        goneWebView();
                        this.f.setWebViewListener(new c() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.4
                            @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                            public final boolean a() {
                                h.d("MTGInterstitialActivity", "shouldOverrideUrlLoading");
                                return true;
                            }

                            @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                            public final void b() {
                                h.d("MTGInterstitialActivity", "onReceivedSslError");
                                MTGInterstitialActivity.a(MTGInterstitialActivity.this);
                            }

                            @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                            public final void a(WebView webView, int i, String str, String str2) {
                                try {
                                    MTGInterstitialActivity.a(MTGInterstitialActivity.this);
                                    h.d("MTGInterstitialActivity", "onReceivedError");
                                    if (MTGInterstitialActivity.this.h != null) {
                                        MTGInterstitialActivity.this.h.a(str);
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }

                            @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                            public final void c() {
                            }

                            @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                            public final void d() {
                            }

                            @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                            public final void e() {
                                h.b("MTGInterstitialActivity", "onPageStarted");
                            }

                            @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                            public final void a(WebView webView, String str) {
                                try {
                                    if (!MTGInterstitialActivity.this.i) {
                                        h.d("MTGInterstitialActivity", "onPageFinished");
                                        if (MTGInterstitialActivity.this.a != null && MTGInterstitialActivity.this.j != null) {
                                            MTGInterstitialActivity.this.j.removeCallbacks(MTGInterstitialActivity.this.a);
                                        }
                                        if (MTGInterstitialActivity.this.h != null) {
                                            MTGInterstitialActivity.this.h.a();
                                        }
                                        if (!MTGInterstitialActivity.this.mIsMtgPage) {
                                            MTGInterstitialActivity.this.j.postDelayed(MTGInterstitialActivity.this.b, 2000L);
                                            h.d("MTGInterstitialActivity", "不是mtg页面 getinfo还没调用 2秒后执行task");
                                        } else {
                                            h.d("MTGInterstitialActivity", "是mtg页面 getinfo已调用 不做处理");
                                        }
                                    }
                                } catch (Exception e) {
                                    e.printStackTrace();
                                    if (MTGInterstitialActivity.this.h != null) {
                                        MTGInterstitialActivity.this.h.a("load page failed");
                                    }
                                }
                            }
                        });
                        MintegralNetworkBridge.webviewLoadUrl(this.f, this.e.getHtmlUrl());
                        this.j.postDelayed(this.a, WEB_LOAD_TIME);
                    } else if (this.h != null) {
                        this.h.a("offerwall htmlurl is null");
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            a();
            b();
            if (this.h != null) {
                this.h.a("not found resource");
            }
            finish();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void a() {
        Intent intent = getIntent();
        if (intent != null) {
            this.mUnitid = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "unitId");
            this.e = (CampaignEx) safedk_Intent_getSerializableExtra_960266fa42509261dadc809ebdff4a70(intent, INTENT_CAMAPIGN);
        }
    }

    public void initView() {
        this.f = (WindVaneWebView) findViewById(q.a(getApplicationContext(), "mintegral_interstitial_wv", "id"));
        this.mProgressBar = (ProgressBar) findViewById(q.a(getApplicationContext(), "mintegral_interstitial_pb", "id"));
        this.g = (RelativeLayout) findViewById(q.a(getApplicationContext(), "mintegral_interstitial_rl_close", "id"));
    }

    private void b() {
        try {
            if (a.e != null && !TextUtils.isEmpty(this.mUnitid) && a.e.containsKey(this.mUnitid)) {
                this.h = a.e.get(this.mUnitid);
                h.b("MTGInterstitialActivity", "mShowIntersInnerListener 初始化成功");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showWebView() {
        try {
            runOnUiThread(new Runnable() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.7
                @Override // java.lang.Runnable
                public final void run() {
                    if (MTGInterstitialActivity.this.f != null) {
                        MTGInterstitialActivity.this.f.setVisibility(0);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void goneWebView() {
        try {
            runOnUiThread(new Runnable() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.8
                @Override // java.lang.Runnable
                public final void run() {
                    if (MTGInterstitialActivity.this.f != null) {
                        MTGInterstitialActivity.this.f.setVisibility(8);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showLoading() {
        try {
            runOnUiThread(new Runnable() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.9
                @Override // java.lang.Runnable
                public final void run() {
                    if (MTGInterstitialActivity.this.mProgressBar != null) {
                        MTGInterstitialActivity.this.mProgressBar.setVisibility(0);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void hideLoading() {
        try {
            runOnUiThread(new Runnable() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.10
                @Override // java.lang.Runnable
                public final void run() {
                    if (MTGInterstitialActivity.this.mProgressBar != null) {
                        MTGInterstitialActivity.this.mProgressBar.setVisibility(8);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void safedk_MTGInterstitialActivity_onDestroy_4d173269df230fbf520b0ef6dbe241dd() {
        super.onDestroy();
        try {
            if (this.h != null) {
                this.h.b();
            }
            if (this.k != null) {
                this.k.a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void onIntersClick() {
        try {
            if (this.h != null) {
                this.h.c();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public d getIntersUnitSetting() {
        try {
            if (TextUtils.isEmpty(this.mUnitid)) {
                return null;
            }
            String strK = com.mintegral.msdk.base.controller.a.d().k();
            b.a();
            d dVarC = b.c(strK, this.mUnitid);
            if (dVarC == null) {
                h.b("MTGInterstitialActivity", "获取默认的unitsetting");
                return d.e(this.mUnitid);
            }
            return dVarC;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void clickTracking() {
        try {
            if (this.e != null && !t.a(this.mUnitid)) {
                onIntersClick();
                this.k = new com.mintegral.msdk.click.a(getApplicationContext(), this.mUnitid);
                this.k.a(new NativeListener.NativeTrackingListener() { // from class: com.mintegral.msdk.interstitial.view.MTGInterstitialActivity.2
                    @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                    public final void onStartRedirection(Campaign campaign, String str) {
                        try {
                            h.d("MTGInterstitialActivity", "=====showloading");
                            MTGInterstitialActivity.this.showLoading();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                    public final void onShowLoading(Campaign campaign) {
                    }

                    @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                    public final void onRedirectionFailed(Campaign campaign, String str) {
                        MTGInterstitialActivity.this.hideLoading();
                    }

                    @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                    public final boolean onInterceptDefaultLoadingDialog() {
                        return false;
                    }

                    @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                    public final void onFinishRedirection(Campaign campaign, String str) {
                        try {
                            MTGInterstitialActivity.this.hideLoading();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }

                    @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                    public final void onDownloadStart(Campaign campaign) {
                    }

                    @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                    public final void onDownloadProgress(int i) {
                    }

                    @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                    public final void onDownloadFinish(Campaign campaign) {
                    }

                    @Override // com.mintegral.msdk.out.NativeListener.NativeTrackingListener
                    public final void onDismissLoading(Campaign campaign) {
                    }
                });
                this.k.b(this.e);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
