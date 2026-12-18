package com.mintegral.msdk.mtgjscommon.authority.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.LinearLayout;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.b.a;
import com.mintegral.msdk.b.b;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.q;
import com.mintegral.msdk.mtgjscommon.windvane.WindVaneWebView;
import com.mintegral.msdk.mtgjscommon.windvane.c;
import com.mintegral.msdk.mtgjscommon.windvane.g;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class MTGAuthorityActivity extends Activity {
    public static final long TIMEOUT = 10000;
    private static String f;
    String a;
    LinearLayout b;
    MTGAuthorityCustomView c;
    LinearLayout.LayoutParams d;
    Handler e;
    private WindVaneWebView g;
    private AlertDialog h;
    private Runnable i;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;-><clinit>()V");
            safedk_MTGAuthorityActivity_clinit_4dddf3392506d9ec8ab65f760e6d673c();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGAuthorityActivity() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;-><init>()V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_MTGAuthorityActivity_onCreate_2c6ab6e6c07210f8b6ff2cae9766aaa4(bundle);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private MTGAuthorityActivity(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityActivity;-><init>()V")) {
            this.g = null;
            this.a = "";
            this.i = new Runnable() { // from class: com.mintegral.msdk.mtgjscommon.authority.activity.MTGAuthorityActivity.2
                @Override // java.lang.Runnable
                public final void run() {
                    MTGAuthorityActivity.this.dismissLoadingDialog();
                    MTGAuthorityActivity.this.b.removeView(MTGAuthorityActivity.this.g);
                    LinearLayout linearLayout = MTGAuthorityActivity.this.b;
                    MTGAuthorityCustomView mTGAuthorityCustomView = MTGAuthorityActivity.this.c;
                    LinearLayout.LayoutParams layoutParams = MTGAuthorityActivity.this.d;
                    if (mTGAuthorityCustomView != null) {
                        linearLayout.addView(mTGAuthorityCustomView, layoutParams);
                    }
                }
            };
        }
    }

    static void safedk_MTGAuthorityActivity_clinit_4dddf3392506d9ec8ab65f760e6d673c() {
        f = "MTGAuthorityActivity";
    }

    public void safedk_MTGAuthorityActivity_onCreate_2c6ab6e6c07210f8b6ff2cae9766aaa4(Bundle p0) {
        super.onCreate(p0);
        h.a(f, "MTGAuthorityActivity  onCreate");
        showLoadingDialog();
        try {
            b.a();
            a aVarB = b.b(com.mintegral.msdk.base.controller.a.d().k());
            if (aVarB == null) {
                b.a();
                aVarB = b.b();
            }
            this.a = aVarB.n();
            this.e = new Handler();
            if (!TextUtils.isEmpty(this.a) && isHttpUrl(this.a)) {
                String str = this.a;
                this.g = new WindVaneWebView(this);
                this.e.postDelayed(this.i, 10000L);
                this.g.setWebViewListener(new c() { // from class: com.mintegral.msdk.mtgjscommon.authority.activity.MTGAuthorityActivity.1
                    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                    public final void e() {
                    }

                    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                    public final boolean a() {
                        return false;
                    }

                    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                    public final void a(WebView webView, int i, String str2, String str3) {
                        MTGAuthorityActivity.this.dismissLoadingDialog();
                        MTGAuthorityActivity.this.b.removeView(MTGAuthorityActivity.this.g);
                        LinearLayout linearLayout = MTGAuthorityActivity.this.b;
                        MTGAuthorityCustomView mTGAuthorityCustomView = MTGAuthorityActivity.this.c;
                        LinearLayout.LayoutParams layoutParams = MTGAuthorityActivity.this.d;
                        if (mTGAuthorityCustomView != null) {
                            linearLayout.addView(mTGAuthorityCustomView, layoutParams);
                        }
                        com.mintegral.msdk.base.controller.authoritycontroller.a.a().b.onShowPopWindowStatusFaile(str2);
                    }

                    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                    public final void b() {
                        MTGAuthorityActivity.this.dismissLoadingDialog();
                        MTGAuthorityActivity.this.b.removeView(MTGAuthorityActivity.this.g);
                        LinearLayout linearLayout = MTGAuthorityActivity.this.b;
                        MTGAuthorityCustomView mTGAuthorityCustomView = MTGAuthorityActivity.this.c;
                        LinearLayout.LayoutParams layoutParams = MTGAuthorityActivity.this.d;
                        if (mTGAuthorityCustomView != null) {
                            linearLayout.addView(mTGAuthorityCustomView, layoutParams);
                        }
                        com.mintegral.msdk.base.controller.authoritycontroller.a.a().b.onShowPopWindowStatusFaile(MIntegralConstans.AUTHORITY_APP_LOAD_FAILED);
                    }

                    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                    public final void a(WebView webView, String str2) {
                        h.a(MTGAuthorityActivity.f, "onPageFinished");
                        MTGAuthorityActivity.this.dismissLoadingDialog();
                        MTGAuthorityActivity.this.webviewshow(MTGAuthorityActivity.this.g);
                        MTGAuthorityActivity.this.e.removeCallbacks(MTGAuthorityActivity.this.i);
                        com.mintegral.msdk.base.controller.authoritycontroller.a.a().b.onShowPopWindowStatusSucessful();
                    }

                    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                    public final void c() {
                    }

                    @Override // com.mintegral.msdk.mtgjscommon.windvane.c
                    public final void d() {
                    }
                });
                MintegralNetworkBridge.webviewLoadUrl(this.g, str);
                this.g = this.g;
            }
            this.b = new LinearLayout(this);
            this.d = new LinearLayout.LayoutParams(-1, -1);
            this.c = new MTGAuthorityCustomView(this);
            if (this.g == null) {
                LinearLayout linearLayout = this.b;
                MTGAuthorityCustomView mTGAuthorityCustomView = this.c;
                LinearLayout.LayoutParams layoutParams = this.d;
                if (mTGAuthorityCustomView != null) {
                    linearLayout.addView(mTGAuthorityCustomView, layoutParams);
                }
            } else {
                LinearLayout linearLayout2 = this.b;
                WindVaneWebView windVaneWebView = this.g;
                LinearLayout.LayoutParams layoutParams2 = this.d;
                if (windVaneWebView != null) {
                    linearLayout2.addView(windVaneWebView, layoutParams2);
                }
            }
            setContentView(this.b);
        } catch (Throwable th) {
            finish();
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return i == 4;
    }

    public void webviewshow(WindVaneWebView windVaneWebView) {
        try {
            h.a(f, "webviewshow");
            g.a();
            g.a(windVaneWebView, "webviewshow", "");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean isHttpUrl(String str) {
        boolean zMatches = Pattern.compile("(((https|http)?://)?([a-z0-9]+[.])|(www.))\\w+[.|\\/]([a-z0-9]{0,})?[[.]([a-z0-9]{0,})]+((/[\\S&&[^,;一-龥]]+)+)?([.][a-z0-9]{0,}+|/?)".trim()).matcher(str.trim()).matches();
        if (zMatches) {
            return true;
        }
        return zMatches;
    }

    public void showLoadingDialog() {
        try {
            if (this.h == null) {
                this.h = new AlertDialog.Builder(this).create();
            }
            this.h.getWindow().setBackgroundDrawable(new ColorDrawable());
            this.h.setCancelable(false);
            this.h.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.mintegral.msdk.mtgjscommon.authority.activity.MTGAuthorityActivity.3
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return i == 84 || i == 4;
                }
            });
            this.h.show();
            View viewInflate = LayoutInflater.from(this).inflate(q.a(this, "loading_alert", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
            if (viewInflate != null) {
                this.h.setContentView(viewInflate);
                this.h.setCanceledOnTouchOutside(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dismissLoadingDialog() {
        if (this.h != null && this.h.isShowing()) {
            this.h.dismiss();
        }
    }
}
