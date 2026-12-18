package com.hyprmx.android.sdk.activity;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.method.DigitsKeyListener;
import android.util.DisplayMetrics;
import android.util.StateSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import com.hyprmx.android.R;
import com.hyprmx.android.sdk.ApiHelperImpl;
import com.hyprmx.android.sdk.HyprMXHelper;
import com.hyprmx.android.sdk.api.data.Image;
import com.hyprmx.android.sdk.api.data.OffersAvailableResponse;
import com.hyprmx.android.sdk.api.data.Requirement;
import com.hyprmx.android.sdk.api.data.UserInfoForm;
import com.hyprmx.android.sdk.api.data.Value;
import com.hyprmx.android.sdk.api.data.prequal.Footer;
import com.hyprmx.android.sdk.utility.HyprMXErrorType;
import com.hyprmx.android.sdk.utility.HyprMXLog;
import com.hyprmx.android.sdk.utility.HyprMXViewUtilities;
import com.hyprmx.android.sdk.utility.ImageCacheManager;
import com.hyprmx.android.sdk.utility.OnOffersAvailableBaseImpl;
import com.hyprmx.android.sdk.utility.OnOffersAvailableResponseImpl;
import com.hyprmx.android.sdk.utility.OnOffersAvailableResponseListener;
import com.hyprmx.android.sdk.utility.SizeConstraint;
import com.hyprmx.android.sdk.utility.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.analytics.brandsafety.creatives.CreativeInfoManager;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.HyprMXNetworkBridge;
import com.safedk.android.utils.Logger;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class HyprMXRequiredInformationActivity extends Activity {
    private LinearLayout a;
    private LinearLayout b;
    private FrameLayout c;
    private ScrollView d;
    private TextView e;
    private Button f;
    private ImageView g;
    private ImageView h;
    private ProgressBar i;
    private LinearLayout j;
    private ImageView k;
    private TextView l;
    private WebView m;
    private LinearLayout n;
    private DatePickerDialog o;
    private a p;
    private Calendar q;
    private int r;
    private float s;
    private boolean t;
    private boolean u;
    private OffersAvailableResponse v;
    private OnOffersAvailableBaseImpl w;

    /* JADX WARN: Illegal instructions before constructor call */
    public HyprMXRequiredInformationActivity() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;-><init>()V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent event) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.dispatchTouchEvent(event);
            return false;
        }
        DetectTouchUtils.activityOnTouch(event);
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_HyprMXRequiredInformationActivity_dispatchTouchEvent_76fddac3780aa7a4cc3c3ca02a212093 = safedk_HyprMXRequiredInformationActivity_dispatchTouchEvent_76fddac3780aa7a4cc3c3ca02a212093(event);
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_HyprMXRequiredInformationActivity_dispatchTouchEvent_76fddac3780aa7a4cc3c3ca02a212093;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_HyprMXRequiredInformationActivity_onCreate_4251bf3aa90e30758e9036e233f9dd7d(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.hyprmx")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;->onDestroy()V");
        safedk_HyprMXRequiredInformationActivity_onDestroy_0d281fd50b28f5e2d24936df61acff62();
        startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;->onDestroy()V");
    }

    private HyprMXRequiredInformationActivity(StartTimeStats p1) {
        Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.hyprmx|Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity;-><init>()V")) {
            this.r = 5;
            this.t = false;
            this.u = false;
            this.v = null;
            this.w = new OnOffersAvailableResponseImpl(new OnOffersAvailableResponseListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.1
                @Override // com.hyprmx.android.sdk.utility.OnOffersAvailableResponseListener
                public final void onError(int statusCode, Exception error) {
                    Utils.assertRunningOnMainThread();
                    HyprMXRequiredInformationActivity.this.setResult(2);
                    HyprMXRequiredInformationActivity.this.finish();
                }

                @Override // com.hyprmx.android.sdk.utility.OnOffersAvailableBaseListener
                public final void onOffersAvailable(OffersAvailableResponse response) {
                    Utils.assertRunningOnMainThread();
                    HyprMXRequiredInformationActivity.this.setResult(3);
                    HyprMXRequiredInformationActivity.this.finish();
                }

                @Override // com.hyprmx.android.sdk.utility.OnOffersAvailableBaseListener
                public final void onNoOffersAvailable(OffersAvailableResponse response) {
                    Utils.assertRunningOnMainThread();
                    HyprMXRequiredInformationActivity.this.setResult(3);
                    HyprMXRequiredInformationActivity.this.finish();
                }
            });
        }
    }

    static /* synthetic */ boolean b(HyprMXRequiredInformationActivity hyprMXRequiredInformationActivity) {
        hyprMXRequiredInformationActivity.t = false;
        return false;
    }

    public static void preloadRequiredImages(OffersAvailableResponse response, Context context) {
        Utils.assertRunningOnMainThread();
        int iDisplayWidth = HyprMXViewUtilities.displayWidth(context);
        int iDisplayHeight = HyprMXViewUtilities.displayHeight(context);
        if (response.uiComponents != null && response.uiComponents.userInfoForm != null) {
            UserInfoForm userInfoForm = response.uiComponents.userInfoForm;
            if (userInfoForm.background_image != null) {
                HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.background_image, SizeConstraint.forWidth(iDisplayWidth), null);
                HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.background_image, SizeConstraint.forWidth(iDisplayHeight), null);
            }
            if (userInfoForm.footer_image != null) {
                HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.footer_image, SizeConstraint.forWidth(iDisplayWidth), null);
                HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.footer_image, SizeConstraint.forWidth(iDisplayHeight), null);
            }
            if (userInfoForm.submit_button_image != null) {
                HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.submit_button_image, SizeConstraint.forWidth(iDisplayWidth - 20), null);
                HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.submit_button_image, SizeConstraint.forWidth(iDisplayHeight - 20), null);
            }
            if (userInfoForm.title_background_image != null) {
                HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.title_background_image, SizeConstraint.forWidth(iDisplayWidth), null);
                HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.title_background_image, SizeConstraint.forWidth(iDisplayHeight), null);
            }
        }
    }

    protected void safedk_HyprMXRequiredInformationActivity_onCreate_4251bf3aa90e30758e9036e233f9dd7d(Bundle p0) {
        super.onCreate(p0);
        this.s = getResources().getDisplayMetrics().density;
        if (HyprMXHelper.getInstance() == null) {
            HyprMXLog.w("Cancelling offer because HyprMXHelper is null.");
            setResult(2);
            finish();
            return;
        }
        if (DependencyHolder.getInstance().getHyprMXOfferHolder() == null) {
            HyprMXLog.w("HyprMXOfferHolder instance is null when creating HyprMXOfferViewerActivity. Cancelling offer.");
            setResult(2);
            finish();
            return;
        }
        if (p0 != null) {
            HyprMXLog.d("Cancelling offer because activity was destroyed.");
            setResult(2);
            finish();
            return;
        }
        this.v = DependencyHolder.getInstance().getHyprMXOfferHolder().getCurrentOffers();
        if (this.v == null) {
            DependencyHolder.getInstance().a.sendClientError(HyprMXErrorType.HYPRErrorTypeSDKInternalError, "Offer is null inside the bundle", 5);
            finish();
            return;
        }
        setContentView(R.layout.prequal_layout);
        this.q = Calendar.getInstance();
        this.p = new a(this.q.get(1) - 20, this.q.get(2), this.q.get(5));
        this.m = (WebView) findViewById(R.id.hyprmx_webview);
        this.m.getSettings().setLoadWithOverviewMode(true);
        this.m.getSettings().setUseWideViewPort(true);
        this.m.setWebViewClient(new WebViewClient() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.6
            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView view, String url) {
                super.onLoadResource(view, url);
                CreativeInfoManager.onResourceLoaded("com.hyprmx", view, url);
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView view, String url) {
                Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity$6;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                HyprMXNetworkBridge.webViewOnPageFinished(view, url);
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity$6;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
                safedk_HyprMXRequiredInformationActivity$6_onPageFinished_c21fe6138abfb4c2fb0a79b6817e8cde(view, url);
                startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity$6;->onPageFinished(Landroid/webkit/WebView;Ljava/lang/String;)V");
            }

            @Override // android.webkit.WebViewClient
            public WebResourceResponse shouldInterceptRequest(WebView view, String url) {
                return CreativeInfoManager.onWebViewResponse("com.hyprmx", url, super.shouldInterceptRequest(view, url));
            }

            public void safedk_HyprMXRequiredInformationActivity$6_onPageFinished_c21fe6138abfb4c2fb0a79b6817e8cde(WebView p1, String p2) {
                if (HyprMXRequiredInformationActivity.this.t) {
                    HyprMXRequiredInformationActivity.b(HyprMXRequiredInformationActivity.this);
                    HyprMXRequiredInformationActivity.this.m.clearHistory();
                }
                super.onPageFinished(p1, p2);
            }
        });
        ((ImageView) findViewById(R.id.hyprmx_close_button)).setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HyprMXLog.d("Closing new window.");
                HyprMXRequiredInformationActivity.this.b();
            }
        });
        this.n = (LinearLayout) findViewById(R.id.hyprmx_webview_container);
        this.b = (LinearLayout) findViewById(R.id.hyprmx_info_background);
        this.d = (ScrollView) findViewById(R.id.hyprmx_scroller);
        this.a = (LinearLayout) findViewById(R.id.hyprmx_form_container);
        this.c = (FrameLayout) findViewById(R.id.hyprmx_title_background);
        this.e = (TextView) findViewById(R.id.hyprmx_title_textview);
        this.g = (ImageView) findViewById(R.id.hyprmx_title_transition);
        this.i = (ProgressBar) findViewById(R.id.hyprmx_progress);
        this.j = (LinearLayout) findViewById(R.id.hyprmx_info_footer);
        this.k = (ImageView) findViewById(R.id.hyprmx_info_footer_image);
        this.l = (TextView) findViewById(R.id.hyprmx_info_footer_textview);
        if (this.v != null) {
            final List<Requirement> list = this.v.requiredInformation;
            Utils.assertRunningOnMainThread();
            for (final Requirement requirement : list) {
                TextView textView = new TextView(this);
                textView.setText(requirement.title);
                textView.setTextSize(18.0f);
                textView.setTextColor(-1);
                textView.setShadowLayer(1.0f, 1.0f, 1.0f, -16777216);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMargins((int) (10.0f * this.s), (int) (5.0f * this.s), 0, (int) (5.0f * this.s));
                this.f = (Button) findViewById(R.id.hyprmx_submit_button);
                switch (AnonymousClass5.a[requirement.type.ordinal()]) {
                    case 1:
                        final EditText editText = new EditText(this);
                        editText.setContentDescription(requirement.name);
                        editText.setTag(requirement);
                        editText.setFocusable(false);
                        editText.setFocusableInTouchMode(false);
                        editText.setClickable(true);
                        if (requirement.hint != null) {
                            editText.setHint(requirement.hint);
                        }
                        editText.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.8
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View arg0) {
                                final DetachableSetListener detachableSetListenerWrap = DetachableSetListener.wrap(new DatePickerDialog.OnDateSetListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.8.1
                                    @Override // android.app.DatePickerDialog.OnDateSetListener
                                    public final void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                                        HyprMXRequiredInformationActivity.this.q.clear();
                                        HyprMXRequiredInformationActivity.this.q.set(year, monthOfYear, dayOfMonth);
                                        editText.setText(simpleDateFormat.format(HyprMXRequiredInformationActivity.this.q.getTime()));
                                        HyprMXRequiredInformationActivity.this.p.a = year;
                                        HyprMXRequiredInformationActivity.this.p.b = monthOfYear;
                                        HyprMXRequiredInformationActivity.this.p.c = dayOfMonth;
                                    }
                                });
                                HyprMXRequiredInformationActivity.this.o = new DatePickerDialog(HyprMXRequiredInformationActivity.this, detachableSetListenerWrap, HyprMXRequiredInformationActivity.this.p.a, HyprMXRequiredInformationActivity.this.p.b, HyprMXRequiredInformationActivity.this.p.c);
                                HyprMXRequiredInformationActivity.this.o.setTitle(requirement.title);
                                if (!HyprMXRequiredInformationActivity.this.isFinishing()) {
                                    HyprMXRequiredInformationActivity.this.o.show();
                                }
                                HyprMXRequiredInformationActivity.this.o.getWindow().getDecorView().getViewTreeObserver().addOnWindowAttachListener(new ViewTreeObserver.OnWindowAttachListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.DetachableSetListener.1
                                    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                                    public final void onWindowAttached() {
                                    }

                                    @Override // android.view.ViewTreeObserver.OnWindowAttachListener
                                    public final void onWindowDetached() {
                                        DetachableSetListener.a(DetachableSetListener.this);
                                    }
                                });
                            }
                        });
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams2.setMargins((int) (10.0f * this.s), (int) (5.0f * this.s), (int) (10.0f * this.s), (int) (5.0f * this.s));
                        LinearLayout linearLayout = this.a;
                        if (textView != null) {
                            linearLayout.addView(textView, layoutParams);
                        }
                        LinearLayout linearLayout2 = this.a;
                        if (editText != null) {
                            linearLayout2.addView(editText, layoutParams2);
                        }
                        break;
                    case 2:
                        RadioGroup radioGroup = new RadioGroup(this);
                        radioGroup.setTag(requirement);
                        for (Value value : requirement.values) {
                            RadioButton radioButton = new RadioButton(this);
                            radioButton.setTag(value.value);
                            radioButton.setText(value.label);
                            if (radioButton != null) {
                                radioGroup.addView(radioButton);
                            }
                        }
                        LinearLayout linearLayout3 = this.a;
                        if (textView != null) {
                            linearLayout3.addView(textView, layoutParams);
                        }
                        LinearLayout linearLayout4 = this.a;
                        if (radioGroup != null) {
                            linearLayout4.addView(radioGroup, layoutParams);
                        }
                        break;
                    case 3:
                        EditText editText2 = new EditText(this);
                        editText2.setContentDescription(requirement.name);
                        editText2.setTag(requirement);
                        editText2.setInputType(2);
                        if (requirement.hint != null) {
                            editText2.setHint(requirement.hint);
                        }
                        editText2.setFilters(new InputFilter[]{new b(requirement.min.intValue(), requirement.max.intValue()), new InputFilter.LengthFilter(String.valueOf(requirement.max).length())});
                        editText2.setKeyListener(DigitsKeyListener.getInstance("0123456789"));
                        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
                        layoutParams3.setMargins((int) (10.0f * this.s), (int) (5.0f * this.s), (int) (10.0f * this.s), (int) (5.0f * this.s));
                        LinearLayout linearLayout5 = this.a;
                        if (textView != null) {
                            linearLayout5.addView(textView, layoutParams);
                        }
                        LinearLayout linearLayout6 = this.a;
                        if (editText2 != null) {
                            linearLayout6.addView(editText2, layoutParams3);
                        }
                        break;
                }
            }
            this.f.setTextColor(new ColorStateList(new int[][]{new int[]{android.R.attr.state_pressed}, StateSet.WILD_CARD}, new int[]{-1, -16777216}));
            this.f.setShadowLayer(1.0f, 1.0f, 1.0f, -7829368);
            this.f.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.9
                @Override // android.view.View.OnClickListener
                public final void onClick(View arg0) {
                    HyprMXRequiredInformationActivity.a(HyprMXRequiredInformationActivity.this, list);
                }
            });
            this.h = (ImageView) findViewById(R.id.hyprmx_footer_image);
            if (this.v.uiComponents != null && this.v.uiComponents.userInfoForm != null) {
                final UserInfoForm userInfoForm = this.v.uiComponents.userInfoForm;
                Utils.assertRunningOnMainThread();
                this.e.setText(userInfoForm.title);
                this.e.setTextColor(HyprMXViewUtilities.getColor(1.0f, userInfoForm.title_color));
                this.e.setTextSize(userInfoForm.title_size);
                int iDisplayWidth = HyprMXViewUtilities.displayWidth(this);
                if (userInfoForm.background_image != null) {
                    HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.background_image, SizeConstraint.forWidth(iDisplayWidth), new ImageCacheManager.OnImageLoadedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.10
                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onImageLoaded(String imageUrl, Object opaqueData) {
                            final Image image = (Image) opaqueData;
                            HyprMXLog.v("onImageLoaded()");
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.10.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXLog.v("run()");
                                    HyprMXRequiredInformationActivity.this.b.setBackground(HyprMXViewUtilities.createSpriteSheetDrawable(image, -1, ImageCacheManager.getInstance().getBitmapFromCache(image.url)));
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }

                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onLoadFailure(String imageUrl, Object opaqueData) {
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.10.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXRequiredInformationActivity.this.b.setBackgroundColor(HyprMXViewUtilities.getColor(userInfoForm.background_alpha, userInfoForm.background_color));
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }
                    });
                } else {
                    this.b.setBackgroundColor(HyprMXViewUtilities.getColor(userInfoForm.background_alpha, userInfoForm.background_color));
                    a();
                }
                if (userInfoForm.title_background_image != null) {
                    HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.title_background_image, SizeConstraint.forWidth(iDisplayWidth), new ImageCacheManager.OnImageLoadedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.11
                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onImageLoaded(String imageUrl, Object opaqueData) {
                            final Image image = (Image) opaqueData;
                            HyprMXLog.v("onImageLoaded()");
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.11.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXLog.v("run()");
                                    HyprMXRequiredInformationActivity.this.c.setBackground(HyprMXViewUtilities.createSpriteSheetDrawable(image, -1, ImageCacheManager.getInstance().getBitmapFromCache(image.url)));
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }

                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onLoadFailure(String imageUrl, Object opaqueData) {
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.11.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }
                    });
                } else {
                    a();
                }
                if (userInfoForm.footer_image != null) {
                    HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.footer_image, SizeConstraint.forWidth(iDisplayWidth), new ImageCacheManager.OnImageLoadedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.12
                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onImageLoaded(String imageUrl, Object opaqueData) {
                            final Image image = (Image) opaqueData;
                            HyprMXLog.v("onImageLoaded()");
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.12.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXLog.v("run()");
                                    if (HyprMXRequiredInformationActivity.this.h != null) {
                                        HyprMXRequiredInformationActivity.this.h.setBackground(HyprMXViewUtilities.createSpriteSheetDrawable(image, -1, ImageCacheManager.getInstance().getBitmapFromCache(image.url)));
                                    }
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }

                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onLoadFailure(String imageUrl, Object opaqueData) {
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.12.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }
                    });
                } else {
                    a();
                }
                if (userInfoForm.submit_button_image != null) {
                    HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.submit_button_image, SizeConstraint.forWidth(iDisplayWidth), new ImageCacheManager.OnImageLoadedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.13
                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onImageLoaded(String imageUrl, final Object opaqueData) {
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.13.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXRequiredInformationActivity.this.f.setBackground(HyprMXViewUtilities.createColorOverlayStatelistDrawableForSize((Image) opaqueData));
                                    HyprMXRequiredInformationActivity.this.f.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                                    HyprMXRequiredInformationActivity.this.f.setPadding((int) ((HyprMXRequiredInformationActivity.this.s * 10.0f) + 0.5f), (int) ((HyprMXRequiredInformationActivity.this.s * 10.0f) + 0.5f), (int) ((HyprMXRequiredInformationActivity.this.s * 10.0f) + 0.5f), (int) ((HyprMXRequiredInformationActivity.this.s * 10.0f) + 0.5f));
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }

                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onLoadFailure(final String imageUrl, Object opaqueData) {
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.13.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXLog.v("Image [" + imageUrl + "] failed to load");
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }
                    });
                } else {
                    a();
                }
                if (userInfoForm.title_transition_image != null) {
                    HyprMXViewUtilities.fetchAppropriateImageForSize(userInfoForm.title_transition_image, SizeConstraint.forWidth(iDisplayWidth), new ImageCacheManager.OnImageLoadedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.2
                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onImageLoaded(String imageUrl, final Object opaqueData) {
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.2.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Image image = (Image) opaqueData;
                                    ImageView imageView = HyprMXRequiredInformationActivity.this.g;
                                    if (imageView != null) {
                                        imageView.setBackground(HyprMXViewUtilities.createSpriteSheetDrawable(image, -1, ImageCacheManager.getInstance().getBitmapFromCache(image.url)));
                                    }
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }

                        @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                        public final void onLoadFailure(final String imageUrl, Object opaqueData) {
                            HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.2.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    HyprMXLog.v("Image [" + imageUrl + "] failed to load");
                                    HyprMXRequiredInformationActivity.this.a();
                                }
                            });
                        }
                    });
                } else {
                    a();
                }
                final Footer footer = this.v.uiComponents.userInfoForm.footer;
                if (footer != null) {
                    int iConvertDpToPixel = HyprMXViewUtilities.convertDpToPixel(footer.style.margin.get(0).intValue(), this);
                    int iConvertDpToPixel2 = HyprMXViewUtilities.convertDpToPixel(footer.style.margin.get(1).intValue(), this);
                    LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
                    layoutParams4.setMargins(iConvertDpToPixel, iConvertDpToPixel2, iConvertDpToPixel, 0);
                    this.j.setLayoutParams(layoutParams4);
                    int iConvertDpToPixel3 = HyprMXViewUtilities.convertDpToPixel(footer.style.border.borderWidth.intValue(), this);
                    this.j.setPadding(iConvertDpToPixel3, iConvertDpToPixel3, iConvertDpToPixel3, iConvertDpToPixel3);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(HyprMXViewUtilities.parseColor(footer.style.backgroundColor));
                    gradientDrawable.setStroke(iConvertDpToPixel3, HyprMXViewUtilities.parseColor(footer.style.border.borderColor));
                    this.j.setBackground(gradientDrawable);
                    this.j.setOnClickListener(new View.OnClickListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.3
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View v) {
                            if (Utils.isValidUrl(footer.url)) {
                                HyprMXRequiredInformationActivity.a(HyprMXRequiredInformationActivity.this, footer.url);
                            } else {
                                HyprMXLog.e("Footer url is invalid.");
                            }
                        }
                    });
                    int iConvertDpToPixel4 = HyprMXViewUtilities.convertDpToPixel(footer.style.padding.get(0).intValue(), this);
                    int iConvertDpToPixel5 = HyprMXViewUtilities.convertDpToPixel(footer.style.padding.get(1).intValue(), this);
                    LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams5.setMargins(iConvertDpToPixel4, iConvertDpToPixel5, iConvertDpToPixel4, iConvertDpToPixel5);
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                    int i = (int) (displayMetrics.heightPixels * footer.style.font.fontSizePercentage);
                    this.l.setText(footer.text);
                    this.l.setTextColor(HyprMXViewUtilities.parseColor(footer.style.font.fontColor));
                    this.l.setTextAlignment(HyprMXViewUtilities.parseTextAlignment(footer.style.font.textAlignment));
                    this.l.setTextSize(0, i);
                    this.l.setLineSpacing(footer.style.font.textLineHeight, 1.0f);
                    this.l.setLayoutParams(layoutParams5);
                    if (footer.image != null && footer.image.portraitUrl != null) {
                        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(HyprMXViewUtilities.convertDpToPixel(footer.image.width, this), HyprMXViewUtilities.convertDpToPixel(footer.image.height, this));
                        layoutParams6.setMargins(iConvertDpToPixel4, iConvertDpToPixel5, 0, iConvertDpToPixel5);
                        this.k.setLayoutParams(layoutParams6);
                        ImageCacheManager.getInstance().fetchAndNotify(footer.image.portraitUrl, new ImageCacheManager.OnImageLoadedListener() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.4
                            @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                            public final void onImageLoaded(final String imageUrl, Object opaqueData) {
                                HyprMXLog.v("onImageLoaded()");
                                HyprMXRequiredInformationActivity.this.runOnUiThread(new Runnable() { // from class: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity.4.1
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        HyprMXLog.v("run()");
                                        if (HyprMXRequiredInformationActivity.this.k != null) {
                                            HyprMXRequiredInformationActivity.this.k.setImageBitmap(ImageCacheManager.getInstance().getBitmapFromCache(imageUrl));
                                        }
                                    }
                                });
                            }

                            @Override // com.hyprmx.android.sdk.utility.ImageCacheManager.OnImageLoadedListener
                            public final void onLoadFailure(String imageUrl, Object opaqueData) {
                                HyprMXLog.w("Footer image failed to load");
                            }
                        }, null);
                    }
                }
            }
        }
        DependencyHolder.getInstance().a.sendTrackImpression(ApiHelperImpl.IMPRESSION_TYPE_USER_INFO, null, null, 0, 0, 0, 0);
    }

    @Override // android.app.Activity
    protected void onStop() {
        this.u = false;
        if (this.o != null) {
            this.o.dismiss();
        }
        super.onStop();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.n.getVisibility() == 0) {
            if (this.m.canGoBack()) {
                this.m.goBack();
                return;
            } else {
                b();
                this.n.setVisibility(8);
                return;
            }
        }
        if (this.v.offers != null && this.v.offers.size() > 0) {
            setResult(4, getIntent());
        } else {
            setResult(2);
        }
        super.onBackPressed();
    }

    public boolean safedk_HyprMXRequiredInformationActivity_dispatchTouchEvent_76fddac3780aa7a4cc3c3ca02a212093(MotionEvent p0) {
        if (p0.getAction() == 0) {
            View currentFocus = getCurrentFocus();
            if (currentFocus instanceof EditText) {
                Rect rect = new Rect();
                currentFocus.getGlobalVisibleRect(rect);
                if (!rect.contains((int) p0.getRawX(), (int) p0.getRawY())) {
                    currentFocus.clearFocus();
                    ((InputMethodManager) getSystemService("input_method")).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
            }
        }
        return super.dispatchTouchEvent(p0);
    }

    /* JADX INFO: renamed from: com.hyprmx.android.sdk.activity.HyprMXRequiredInformationActivity$5, reason: invalid class name */
    /* JADX INFO: loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("HyprMX|SafeDK: Execution> Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity$5;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.hyprmx")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.hyprmx", "Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity$5;-><clinit>()V");
                safedk_HyprMXRequiredInformationActivity$5_clinit_f3fe5649c244478668d24dcf01a92eb9();
                startTimeStats.stopMeasure("Lcom/hyprmx/android/sdk/activity/HyprMXRequiredInformationActivity$5;-><clinit>()V");
            }
        }

        static void safedk_HyprMXRequiredInformationActivity$5_clinit_f3fe5649c244478668d24dcf01a92eb9() {
            a = new int[Requirement.Type.values().length];
            try {
                a[Requirement.Type.Date.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[Requirement.Type.SingleSelectSet.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                a[Requirement.Type.NaturalNumber.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    private String a(Requirement requirement) {
        Utils.assertRunningOnMainThread();
        switch (AnonymousClass5.a[requirement.type.ordinal()]) {
            case 1:
                EditText editText = (EditText) this.a.findViewWithTag(requirement);
                if (editText == null) {
                    return null;
                }
                return editText.getText().toString();
            case 2:
                RadioGroup radioGroup = (RadioGroup) this.a.findViewWithTag(requirement);
                int i = 0;
                while (true) {
                    int i2 = i;
                    if (i2 >= radioGroup.getChildCount()) {
                        return null;
                    }
                    RadioButton radioButton = (RadioButton) radioGroup.getChildAt(i2);
                    if (!radioButton.isChecked()) {
                        i = i2 + 1;
                    } else {
                        return (String) radioButton.getTag();
                    }
                }
                break;
            case 3:
                EditText editText2 = (EditText) this.a.findViewWithTag(requirement);
                if (editText2 == null) {
                    return null;
                }
                return editText2.getText().toString();
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        Utils.assertRunningOnMainThread();
        HyprMXLog.v("Image loaded");
        this.r--;
        if (this.r <= 0) {
            this.d.setVisibility(0);
            this.i.setVisibility(8);
            if (this.v.uiComponents.userInfoForm.footer != null) {
                this.j.setVisibility(0);
                return;
            }
            return;
        }
        HyprMXLog.v(" - " + this.r + " left");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        HyprMXLog.d("Closing new window.");
        this.n.setVisibility(8);
        this.t = true;
        HyprMXNetworkBridge.webviewLoadUrl(this.m, "about:blank");
    }

    public void safedk_HyprMXRequiredInformationActivity_onDestroy_0d281fd50b28f5e2d24936df61acff62() {
        if (this.m != null) {
            this.m.destroy();
        }
        super.onDestroy();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class DetachableSetListener implements DatePickerDialog.OnDateSetListener {
        private DatePickerDialog.OnDateSetListener a;

        static /* synthetic */ DatePickerDialog.OnDateSetListener a(DetachableSetListener detachableSetListener) {
            detachableSetListener.a = null;
            return null;
        }

        private DetachableSetListener(DatePickerDialog.OnDateSetListener delegate) {
            this.a = delegate;
        }

        public static DetachableSetListener wrap(DatePickerDialog.OnDateSetListener delegate) {
            return new DetachableSetListener(delegate);
        }

        @Override // android.app.DatePickerDialog.OnDateSetListener
        public final void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
            if (this.a != null) {
                this.a.onDateSet(view, year, monthOfYear, dayOfMonth);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class b implements InputFilter {
        private int a;
        private int b;

        b(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.text.InputFilter
        public final CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            boolean z = true;
            try {
                int i = Integer.parseInt(dest.toString() + source.toString());
                int i2 = this.a;
                int i3 = this.b;
                if (i3 > i2) {
                    if (i < i2 || i > i3) {
                        z = false;
                    }
                } else if (i < i3 || i > i2) {
                    z = false;
                }
                if (z) {
                    return null;
                }
                return "";
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    class a {
        int a;
        int b;
        int c;

        a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    static /* synthetic */ void a(HyprMXRequiredInformationActivity hyprMXRequiredInformationActivity, List list) {
        boolean z;
        String string;
        Utils.assertRunningOnMainThread();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                Requirement requirement = (Requirement) it.next();
                String strA = hyprMXRequiredInformationActivity.a(requirement);
                if (strA == null || strA.length() == 0) {
                    HyprMXLog.v("Requirement not entered: " + requirement.name);
                    z = false;
                } else {
                    switch (AnonymousClass5.a[requirement.type.ordinal()]) {
                        case 1:
                        case 2:
                            map.put(requirement.name, strA);
                            continue;
                        case 3:
                            try {
                                int i = Integer.parseInt(strA);
                                if (i >= requirement.min.intValue() && i <= requirement.max.intValue()) {
                                    map.put(requirement.name, strA);
                                } else {
                                    HyprMXLog.v("Requirement not entered: " + requirement.name);
                                    z = false;
                                }
                            } catch (NumberFormatException e) {
                                HyprMXLog.v("Requirement not parsable: " + requirement.name);
                                z = false;
                            }
                            break;
                        default:
                            continue;
                    }
                }
            } else {
                z = true;
            }
        }
        if (z && !hyprMXRequiredInformationActivity.u) {
            hyprMXRequiredInformationActivity.u = true;
            DependencyHolder.getInstance().getHyprMXOfferHolder().offerHasBeenShown();
            for (String str : map.keySet()) {
                DependencyHolder.getInstance().getHyprMXOfferHolder().addToRequiredInformation(str, (String) map.get(str));
            }
            DependencyHolder.getInstance().getHyprMXOfferHolder().requestOffersFromPrequal(hyprMXRequiredInformationActivity.w, ApiHelperImpl.USER_INFO_SUBMISSION, hyprMXRequiredInformationActivity.v);
            return;
        }
        if (hyprMXRequiredInformationActivity.u) {
            string = hyprMXRequiredInformationActivity.getResources().getString(R.string.MSG_PLEASE_WAIT);
        } else {
            string = hyprMXRequiredInformationActivity.getResources().getString(R.string.MSG_PLEASE_FILL_IN_ALL_FIELDS);
        }
        Toast.makeText(hyprMXRequiredInformationActivity, string, 1).show();
    }

    static /* synthetic */ void a(HyprMXRequiredInformationActivity hyprMXRequiredInformationActivity, String str) {
        hyprMXRequiredInformationActivity.t = true;
        HyprMXNetworkBridge.webviewLoadUrl(hyprMXRequiredInformationActivity.m, str);
        hyprMXRequiredInformationActivity.n.setVisibility(0);
    }
}
