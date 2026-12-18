package com.hyprmx.android.sdk.activity;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.ApiHelper;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.hyprmx.android.sdk.HyprMXOfferHolder;
import com.hyprmx.android.sdk.api.data.Offer;
import com.hyprmx.android.sdk.api.data.Trampoline;
import com.hyprmx.android.sdk.api.data.WebTrafficObject;
import com.hyprmx.android.sdk.graphics.BitmapDrawables;
import com.hyprmx.android.sdk.utility.BaseThreadPoolExecutor;
import com.hyprmx.android.sdk.utility.DurationTrackingRequest;
import com.hyprmx.android.sdk.utility.HttpRequest;
import com.hyprmx.android.sdk.utility.HyprMXErrorType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.OfferJSInterface;
import com.hyprmx.android.sdk.utility.OnOffersAvailableBaseImpl;
import com.hyprmx.android.sdk.utility.PlayerRequestTask;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.internal.partials.HyprMXThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import okhttp3.hyprmx.Call;
import okhttp3.hyprmx.Callback;
import okhttp3.hyprmx.Response;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class HyprMXWebTrafficViewController extends HyprMXBaseWebViewController implements HyprMXBaseWebViewController.a, HyprMXBaseWebViewController.b {
    private static final ExecutorService G = null;
    String A;
    WebTrafficObject B;
    int C;
    boolean D;
    boolean E;
    Button F;
    private ImageView H;
    private TextView I;
    private TextView J;
    private ProgressBar K;
    private Runnable L;
    private Runnable M;
    private PlayerRequestTask N;
    private int O;
    private int P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private List<Integer> U;
    final boolean y;
    LinearLayout z;

    static {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXWebTrafficViewController;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.hyprmx")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXWebTrafficViewController;-><clinit>()V");
            safedk_HyprMXWebTrafficViewController_clinit_dc1e18846eb37a1f1a7423f425d68f40();
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXWebTrafficViewController;-><clinit>()V");
        }
    }

    static /* synthetic */ int b(HyprMXWebTrafficViewController hyprMXWebTrafficViewController) {
        int i = hyprMXWebTrafficViewController.O;
        hyprMXWebTrafficViewController.O = i + 1;
        return i;
    }

    static /* synthetic */ Runnable e(HyprMXWebTrafficViewController hyprMXWebTrafficViewController) {
        hyprMXWebTrafficViewController.L = null;
        return null;
    }

    static /* synthetic */ Runnable g(HyprMXWebTrafficViewController hyprMXWebTrafficViewController) {
        hyprMXWebTrafficViewController.M = null;
        return null;
    }

    static void safedk_HyprMXWebTrafficViewController_clinit_dc1e18846eb37a1f1a7423f425d68f40() {
        G = BaseThreadPoolExecutor.newFixedThreadPool("player_request_thread", 1);
    }

    HyprMXWebTrafficViewController(Activity activity, Bundle savedInstanceState, Offer offer, HyprMXBaseViewController.a hyprMXBaseViewControllerListener, ApiHelper apiHelper, HyprMXWebView webView, OfferViewerHandler handler, OfferJSInterface offerJSInterface, HyprMXWebViewClient webViewClient) {
        super(activity, savedInstanceState, offer, hyprMXBaseViewControllerListener, apiHelper, webView, handler, offerJSInterface, webViewClient);
        this.y = offer.skipProscenium;
        this.w = this;
        this.x = this;
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void a() {
        super.a();
        if (this.l == null && !this.f) {
            this.F.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    if (HyprMXWebTrafficViewController.this.O == HyprMXWebTrafficViewController.this.B.urls.size() - 1) {
                        HyprMXWebTrafficViewController.this.F.setEnabled(false);
                        HyprMXWebTrafficViewController.this.loadThankYouPage();
                    } else {
                        HyprMXWebTrafficViewController.b(HyprMXWebTrafficViewController.this);
                        HyprMXWebTrafficViewController.this.D = false;
                        HyprMXWebTrafficViewController.this.c(HyprMXWebTrafficViewController.this.O);
                    }
                }
            });
            this.H.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HyprMXWebTrafficViewController.this.k();
                }
            });
            if (this.r) {
                this.H.setVisibility(0);
            } else {
                this.H.setVisibility(8);
            }
            this.U = new ArrayList();
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    protected final void b() {
        super.b();
        this.E = false;
        if (this.D) {
            m();
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    public void onBackPressed() {
        if (this.v.canGoBackOrForward(this.P) && !this.R && !this.f) {
            this.v.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    final void g() {
        if (this.N != null) {
            this.N.cancel(true);
        }
        super.g();
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.a
    public void loadWebTrafficOffer(WebTrafficObject webTrafficObject) {
        Utils.assertRunningOnMainThread();
        this.T = true;
        this.h.finishPageReadyTimeout();
        String str = webTrafficObject.token;
        String str2 = webTrafficObject.viewingId;
        Utils.assertRunningOnMainThread();
        new DurationTrackingRequest(str, str2).enqueue("0");
        this.B = webTrafficObject;
        if (this.y && this.n.getVisibility() == 0) {
            this.n.setVisibility(8);
        }
        this.p.removeView(this.v);
        LinearLayout linearLayout = this.z;
        HyprMXWebView hyprMXWebView = this.v;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        if (hyprMXWebView != null) {
            linearLayout.addView(hyprMXWebView, 2, layoutParams);
        }
        RelativeLayout relativeLayout = this.p;
        LinearLayout linearLayout2 = this.z;
        Utils.assertRunningOnMainThread();
        RelativeLayout.LayoutParams layoutParams2 = this.c;
        if (linearLayout2 != null) {
            relativeLayout.addView(linearLayout2, layoutParams2);
        }
        c(this.O);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.b
    public void handleOnPageFinished(String url, boolean preloaded) {
        Utils.assertRunningOnMainThread();
        if (url.equals("about:blank")) {
            return;
        }
        if (this.T || this.y) {
            if (this.y && this.n.getVisibility() == 0) {
                this.n.setVisibility(8);
            }
            if (this.v.getVisibility() == 8) {
                this.v.setVisibility(0);
            }
            Utils.assertRunningOnMainThread();
            if (!this.Q) {
                this.Q = true;
                m();
            }
            o();
            if (this.S) {
                this.S = false;
                this.K.setProgress(100);
                this.h.postDelayed(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        HyprMXWebTrafficViewController.this.K.setVisibility(4);
                    }
                }, 100L);
            } else if (this.R) {
                HyprMXLog.d("Adding WebView to Offer Container. \nWebView parents: " + this.v.getParent());
                if (this.v.getParent() != this.p) {
                    RelativeLayout relativeLayout = this.p;
                    HyprMXWebView hyprMXWebView = this.v;
                    Utils.assertRunningOnMainThread();
                    RelativeLayout.LayoutParams layoutParams = this.c;
                    if (hyprMXWebView != null) {
                        relativeLayout.addView(hyprMXWebView, layoutParams);
                    }
                }
            }
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController.a
    public void handleOnProgressChanged(WebView webView, int newProgress) {
        if (this.S && newProgress > 0 && newProgress < 100) {
            this.K.setProgress(newProgress);
        }
    }

    public void loadThankYouPage() {
        Utils.assertRunningOnMainThread();
        if (this.j.skipThankYouScreen) {
            String distributorId = HyprMXHelper.getInstance().getDistributorId();
            String str = this.B.viewingId;
            String str2 = this.B.token;
            String str3 = this.B.rewardToken;
            this.i.sendOfferCompletionRequest(HyprMXHelper.getInstance().getUserId(), str3, str2, str, distributorId, new ApiHelper.OnComplete<Boolean>() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.4
                @Override // com.hyprmx.android.sdk.ApiHelper.OnComplete, com.hyprmx.android.sdk.HyprMXOfferHolder
                public final void onFailure(final int resultCode, final Exception error, OnOffersAvailableBaseImpl onOffersAvailableListener, HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
                    HyprMXWebTrafficViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.4.2
                        @Override // java.lang.Runnable
                        public final void run() {
                            HyprMXLog.e("Error handling offer completion with RESULT CODE: " + resultCode + " and ERROR MSG: " + error.getMessage());
                            HyprMXWebTrafficViewController.this.c();
                        }
                    });
                }

                @Override // com.hyprmx.android.sdk.ApiHelper.OnComplete
                public final /* synthetic */ void onSuccess(Boolean bool, Response response, OnOffersAvailableBaseImpl onOffersAvailableBaseImpl, HyprMXOfferHolder.OnCanShowAdListener onCanShowAdListener) {
                    HyprMXWebTrafficViewController.this.a.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.4.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            HyprMXWebTrafficViewController.this.f = true;
                            HyprMXWebTrafficViewController.this.c();
                        }
                    });
                }
            });
            return;
        }
        this.p.setBackgroundColor(-1);
        this.z.removeView(this.v);
        this.p.removeView(this.z);
        this.v.stopLoading();
        this.R = true;
        HyprMXNetworkBridge.webviewLoadUrl(this.v, this.B.completionUrl);
    }

    protected final void a(boolean z, String str, Trampoline trampoline, String str2) {
        if (z && str != null && trampoline != null && trampoline.urls != null && trampoline.urls.size() > 0) {
            this.A = str + "&do_completion=1&phase=thank_you&recovery=1";
            String strValueOf = String.valueOf(trampoline.viewingId);
            String str3 = trampoline.trackingImpressingHtml;
            if (str3 != null) {
                if (!str3.startsWith("<img src=\"")) {
                    HyprMXLog.d("trackingImpressionHtml expected to start with <img src=\" but wasn't the case for viewing id " + strValueOf);
                    this.i.sendClientError(HyprMXErrorType.HYPRErrorTypeUnspecified, "Error with call to catalog frame for WebtrafficOffer with offer id: " + str2, 5);
                } else {
                    int length = "<img src=\"".length() + str3.indexOf("<img src=\"");
                    String strSubstring = str3.substring(length, str3.indexOf("\"", length + 1));
                    Utils.assertRunningOnMainThread();
                    HttpRequest.createGet(strSubstring).enqueue(new Callback() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.6
                        @Override // okhttp3.hyprmx.Callback
                        public final void onFailure(Call call, IOException error) {
                            HyprMXLog.e("Error sending tracking webview impression.", error);
                        }

                        @Override // okhttp3.hyprmx.Callback
                        public final void onResponse(Call call, Response response) throws IOException {
                        }
                    });
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<Integer, Integer> entry : trampoline.pageLoadJS.map.entrySet()) {
                arrayList.add(new WebTrafficObject.WebTrafficURL(trampoline.urls.get(entry.getKey().intValue()), Collections.singletonList(trampoline.pageLoadJS.js.get(entry.getValue().intValue()))));
            }
            loadWebTrafficOffer(new WebTrafficObject(this.A, strValueOf, trampoline.visitLength, trampoline.maxPageLoadTimeSec, arrayList, trampoline.rewardToken, trampoline.token));
            return;
        }
        a(this.a);
        HyprMXLog.e("Error with call to catalog frame for WebtrafficOffer with offer id: " + str2);
        this.i.sendClientError(HyprMXErrorType.HYPRErrorTypeWebTrafficEmptyResponse, "Error with call to catalog frame for WebtrafficOffer with offer id: " + str2, 3);
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController
    final void i() {
        super.i();
        Utils.assertRunningOnMainThread();
        this.z = new LinearLayout(this.a);
        this.z.setId(253);
        this.z.setOrientation(1);
        this.z.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout = new RelativeLayout(this.a);
        relativeLayout.setId(250);
        relativeLayout.setBackgroundColor(-16777216);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.setMargins(HyprMXViewUtilities.convertDpToPixel(10, this.a), 0, 0, 0);
        Utils.assertRunningOnMainThread();
        ImageView imageView = new ImageView(this.a);
        imageView.setId(255);
        imageView.setImageResource(R.drawable.close_button);
        imageView.setPadding(HyprMXViewUtilities.convertDpToPixel(4, this.a), HyprMXViewUtilities.convertDpToPixel(4, this.a), HyprMXViewUtilities.convertDpToPixel(4, this.a), HyprMXViewUtilities.convertDpToPixel(4, this.a));
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.setAdjustViewBounds(true);
        imageView.setTag("closeButton");
        this.H = imageView;
        View view = this.H;
        if (view != null) {
            relativeLayout.addView(view, layoutParams);
        }
        LinearLayout linearLayout = new LinearLayout(this.a);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        this.I = new TextView(this.a);
        this.I.setId(251);
        this.I.setText("1 of 20");
        this.I.setTextColor(-1);
        this.I.setGravity(17);
        this.I.setTextSize(17.0f);
        TextView textView = this.I;
        if (textView != null) {
            linearLayout.addView(textView, layoutParams2);
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -1);
        layoutParams3.gravity = 17;
        layoutParams3.setMargins(HyprMXViewUtilities.convertDpToPixel(20, this.a), 0, 0, 0);
        this.J = new TextView(this.a);
        this.J.setId(252);
        this.J.setText("10:00");
        this.J.setTextColor(-1);
        this.J.setGravity(17);
        this.J.setTextSize(17.0f);
        TextView textView2 = this.J;
        if (textView2 != null) {
            linearLayout.addView(textView2, layoutParams3);
        }
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(15);
        layoutParams4.addRule(14);
        if (linearLayout != null) {
            relativeLayout.addView(linearLayout, layoutParams4);
        }
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(HyprMXViewUtilities.convertDpToPixel(85, this.a), -1);
        layoutParams5.addRule(11);
        layoutParams5.setMargins(0, HyprMXViewUtilities.convertDpToPixel(10, this.a), HyprMXViewUtilities.convertDpToPixel(6, this.a), HyprMXViewUtilities.convertDpToPixel(10, this.a));
        this.F = new Button(this.a);
        this.F.setId(254);
        Button button = this.F;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, BitmapDrawables.GRAY_BUTTON.getBitmapDrawable(this.a));
        stateListDrawable.addState(new int[]{android.R.attr.state_pressed}, BitmapDrawables.GRAY_BUTTON.getBitmapDrawable(this.a));
        stateListDrawable.addState(new int[0], BitmapDrawables.GREEN_BUTTON.getBitmapDrawable(this.a));
        button.setBackground(stateListDrawable);
        this.F.setTextSize(12.0f);
        this.F.setText("NEXT");
        this.F.setSingleLine(true);
        this.F.setTextColor(-16777216);
        this.F.setPadding(0, 0, 0, 0);
        View view2 = this.F;
        if (view2 != null) {
            relativeLayout.addView(view2, layoutParams5);
        }
        ViewGroup.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, HyprMXViewUtilities.convertDpToPixel(45, this.a));
        LinearLayout linearLayout2 = this.z;
        if (relativeLayout != null) {
            linearLayout2.addView(relativeLayout, 0, layoutParams6);
        }
        this.K = new ProgressBar(this.a, null, android.R.attr.progressBarStyleHorizontal);
        this.K.setId(256);
        this.K.setVisibility(4);
        this.K.setMax(100);
        ProgressBar progressBar = this.K;
        Utils.assertRunningOnMainThread();
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.getPaint().setStyle(Paint.Style.STROKE);
        shapeDrawable.getPaint().setStrokeWidth(0.0f);
        shapeDrawable.getPaint().setColor(0);
        ShapeDrawable shapeDrawable2 = new ShapeDrawable();
        shapeDrawable2.getPaint().setStyle(Paint.Style.FILL);
        shapeDrawable2.getPaint().setColor(Color.parseColor("#45ac43"));
        progressBar.setProgressDrawable(new LayerDrawable(new Drawable[]{new ClipDrawable(shapeDrawable2, 3, 1), shapeDrawable}));
        LinearLayout linearLayout3 = this.z;
        ProgressBar progressBar2 = this.K;
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, HyprMXViewUtilities.convertDpToPixel(2, this.a));
        if (progressBar2 != null) {
            linearLayout3.addView(progressBar2, 1, layoutParams7);
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController
    protected final void j() {
        if (this.y) {
            final Offer offer = this.j;
            Utils.assertRunningOnMainThread();
            HyprMXLog.d("Request to Player natively.");
            JSONObject playerRequestBody = this.i.getPlayerRequestBody(offer.id, offer.getTransactionId(), offer.getRewardToken());
            if (playerRequestBody != null) {
                this.h.startPageReadyTimer(this.g);
                this.N = (PlayerRequestTask) HyprMXThreadBridge.asyncTaskExecuteOnExecutor(new PlayerRequestTask(new PlayerRequestTask.PlayerRequestTaskListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.5
                    @Override // com.hyprmx.android.sdk.utility.PlayerRequestTask.PlayerRequestTaskListener
                    public final void onComplete(boolean success, String completionUrl, Trampoline trampoline) {
                        Utils.assertRunningOnMainThread();
                        HyprMXWebTrafficViewController.this.a(success, completionUrl, trampoline, offer.id);
                    }
                }, offer.catalogFrameUrl), G, playerRequestBody);
                return;
            } else {
                HyprMXLog.e("Catalog Frame request body null.");
                c();
                return;
            }
        }
        super.j();
    }

    final void c(int i) {
        Utils.assertRunningOnMainThread();
        this.S = true;
        HyprMXLog.d("Open Web Page: " + String.valueOf(i));
        String str = this.B.urls.get(i).url;
        if (!this.y && i == 0) {
            this.P = l() - 2;
        } else {
            this.P = l() - 1;
        }
        HyprMXNetworkBridge.webviewLoadUrl(this.v, str);
        this.v.requestFocus();
        this.K.setProgress(0);
        this.K.setVisibility(0);
        this.Q = false;
        this.L = new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.7
            @Override // java.lang.Runnable
            public final void run() {
                HyprMXLog.d("webview maximum page load wait time hit");
                HyprMXWebTrafficViewController.this.o();
                HyprMXWebTrafficViewController.e(HyprMXWebTrafficViewController.this);
                HyprMXWebTrafficViewController.this.m();
            }
        };
        this.h.postDelayed(this.L, this.B.maximumPageLoadWaitTimeInSeconds * 1000);
        Utils.assertRunningOnMainThread();
        this.I.setText(String.valueOf(this.O + 1) + " of " + String.valueOf(this.B.urls.size()));
        this.F.setText("LOADING...");
        this.C = this.D ? this.C : this.B.minimumVisitTimeInSeconds;
        this.F.setEnabled(this.C <= 0);
        this.D = false;
        n();
        this.i.sendTrackWebViewImpression(str, this.B.viewingId);
    }

    private int l() {
        Utils.assertRunningOnMainThread();
        int i = 0;
        while (this.v.canGoBackOrForward(i)) {
            i--;
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        Utils.assertRunningOnMainThread();
        if (this.M == null && this.C > 0 && !this.E) {
            this.D = true;
            this.M = new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXWebTrafficViewController.8
                @Override // java.lang.Runnable
                public final void run() {
                    HyprMXWebTrafficViewController.this.C--;
                    if (HyprMXWebTrafficViewController.this.C > 0) {
                        HyprMXWebTrafficViewController.this.h.postDelayed(HyprMXWebTrafficViewController.this.M, 1000L);
                    } else {
                        HyprMXLog.d("CountDownTimer fired!");
                        HyprMXWebTrafficViewController.this.F.setEnabled(true);
                        HyprMXWebTrafficViewController.this.D = false;
                        HyprMXWebTrafficViewController.g(HyprMXWebTrafficViewController.this);
                    }
                    HyprMXWebTrafficViewController.i(HyprMXWebTrafficViewController.this);
                    HyprMXWebTrafficViewController.this.n();
                }
            };
            this.h.postDelayed(this.M, 1000L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        Utils.assertRunningOnMainThread();
        StringBuilder sb = new StringBuilder();
        int i = this.C;
        int i2 = i % 60;
        int i3 = (i - i2) / 60;
        int i4 = i3 % 60;
        int i5 = (i3 - i4) / 60;
        if (i5 > 0) {
            sb.append(String.format(Locale.US, "%d:%2d:%02d", Integer.valueOf(i5), Integer.valueOf(i4), Integer.valueOf(i2)));
        } else {
            sb.append(String.format(Locale.US, "%d:%02d", Integer.valueOf(i4), Integer.valueOf(i2)));
        }
        this.J.setText(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        Utils.assertRunningOnMainThread();
        if (this.B != null && this.B.urls != null && !this.U.contains(Integer.valueOf(this.O))) {
            this.U.add(Integer.valueOf(this.O));
            List<String> list = this.B.urls.get(this.O).onPageLoadJS;
            HyprMXLog.d("Executing JavaScript");
            for (String str : list) {
                if (this.v != null) {
                    HyprMXNetworkBridge.webviewLoadUrl(this.v, "javascript:" + str);
                }
            }
        }
    }

    @Override // com.hyprmx.android.sdk.activity.HyprMXBaseWebViewController, com.hyprmx.android.sdk.activity.HyprMXBaseViewController
    protected final void d() {
        Utils.assertRunningOnMainThread();
        if (this.M != null) {
            this.h.removeCallbacksAndMessages(null);
            this.M = null;
            this.E = true;
        }
        super.d();
    }

    static /* synthetic */ void i(HyprMXWebTrafficViewController hyprMXWebTrafficViewController) {
        Utils.assertRunningOnMainThread();
        if (hyprMXWebTrafficViewController.O == hyprMXWebTrafficViewController.B.urls.size() - 1) {
            hyprMXWebTrafficViewController.F.setText("FINISH");
        } else {
            hyprMXWebTrafficViewController.F.setText("NEXT");
        }
    }
}
