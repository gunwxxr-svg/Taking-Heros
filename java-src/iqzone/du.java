package iqzone;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneCameraBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: ImageViewRenderEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public class du extends gp {
    private static final Logger a = null;
    private final Context b;
    private final gr c;
    private final String d;
    private final fj e;
    private Bitmap f;
    private String g;
    private gz h;
    private Executor i;
    private ImageView j;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/du;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/du;-><clinit>()V");
            safedk_du_clinit_fff69bc2c1dc2dc222bada8e01fab7c7();
            startTimeStats.stopMeasure("Liqzone/du;-><clinit>()V");
        }
    }

    static void safedk_du_clinit_fff69bc2c1dc2dc222bada8e01fab7c7() {
        a = LoggerFactory.getLogger(du.class);
    }

    public du(Context context, fj iqzoneContext, Map<String, String> properties, gr listener, Executor bulkThreads) throws gv {
        super(properties);
        a.debug("NATIVE_CALL_TO_ACTION_TRACKER_PROPERTY property = " + d().get("NATIVE_CALL_TO_ACTION_TRACKER_PROPERTY"));
        a.debug("MAIN_IMAGE_PROPERTY property = " + d().get("MAIN_IMAGE_PROPERTY"));
        a.debug("NATIVE_ICON_PROPERTY property = " + d().get("NATIVE_ICON_PROPERTY"));
        a.debug("NATIVE_CALL_TO_ACTION_TEXT_PROPERTY property = " + d().get("NATIVE_CALL_TO_ACTION_TEXT_PROPERTY"));
        a.debug("NATIVE_CALL_TO_ACTION_PROPERTY property = " + d().get("NATIVE_CALL_TO_ACTION_PROPERTY"));
        a.debug("NATIVE_TITLE_PROPERTY property = " + d().get("NATIVE_TITLE_PROPERTY"));
        a.debug("NATIVE_TEXT_PROPERTY property = " + d().get("NATIVE_TEXT_PROPERTY"));
        a.debug("url property = " + d().get("URL_PROPERTY"));
        this.i = bulkThreads;
        this.e = iqzoneContext;
        this.h = new gz(properties);
        this.c = listener;
        this.b = context;
        this.d = d().get("URL_PROPERTY").replaceAll("\\\\", "");
        if (d().get("CLICK_PROPERTY") == null) {
            this.g = null;
        } else {
            this.g = d().get("CLICK_PROPERTY").replaceAll("\\\\", "");
        }
        if (this.d.trim().length() == 0) {
            throw new gv("Nothing to render");
        }
        if (!"true".equals(d().get("CONSTRUCT_ON_SHOW"))) {
            IQzoneThreadBridge.executorExecute(bulkThreads, new Runnable() { // from class: iqzone.du.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        du.this.c();
                    } catch (gv e) {
                        du.a.error("Error:", (Throwable) e);
                    }
                }
            });
        }
        if ("true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD")) && !"true".equalsIgnoreCase(d().get("DONT_FIRE_IMGVIEW_IMP_ON_LOAD_NATIVE"))) {
            a.debug("IMAGEVIEWRENDERENGINE FIRING IMPRESSIONS ONLOAD");
            ha.a(new dq(context), this.h.a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() throws gv {
        try {
            byte[] imageBytes = ni.b(new URL(this.d), new HashMap());
            this.f = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            if (this.j != null && this.f != null) {
                this.e.a().a(new Runnable() { // from class: iqzone.du.2
                    @Override // java.lang.Runnable
                    public void run() {
                        du.this.j.setImageBitmap(du.this.f);
                    }
                });
            }
        } catch (nc e) {
            throw new gv("FourOhOneException", e);
        } catch (MalformedURLException e2) {
            throw new gv("MalformedURLException", e2);
        } catch (IOException e3) {
            throw new gv("IOException", e3);
        }
    }

    @Override // iqzone.gj
    public void a(gd onComplete) {
        RelativeLayout relative = new RelativeLayout(this.b);
        this.j = new ImageView(this.b);
        this.j.setBackgroundResource(R.color.transparent);
        if (this.g != null) {
            this.j.setOnClickListener(new View.OnClickListener() { // from class: iqzone.du.3
                boolean a;

                public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
                    if (p1 == null) {
                        return;
                    }
                    BrandSafetyUtils.detectAdClick(p1, "com.IQzone");
                    IQzoneCameraBridge.activityStartActivity(p0, p1);
                }

                public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
                }

                public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
                    com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
                    return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View arg0) {
                    if (!this.a) {
                        this.a = true;
                        ha.a(new dq(du.this.b), du.this.h.b());
                        try {
                            Intent i = new Intent("android.intent.action.VIEW");
                            safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(i, 268435456);
                            safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(i, Uri.parse(du.this.g));
                            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(du.this.b, i);
                        } catch (Exception e) {
                            try {
                                Intent i2 = new Intent("android.intent.action.VIEW", Uri.parse(du.this.g));
                                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(i2, 268435456);
                                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(du.this.b, i2);
                            } catch (Exception e2) {
                                if (du.this.g.contains("market://")) {
                                    try {
                                        Intent i3 = new Intent("android.intent.action.VIEW", Uri.parse(du.this.g.replace("market://", "https://")));
                                        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(i3, 268435456);
                                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(du.this.b, i3);
                                    } catch (Exception e3) {
                                        du.a.error("ERROR", (Throwable) e3);
                                    }
                                }
                            }
                        }
                    }
                }
            });
        }
        if (this.f != null) {
            this.j.setImageBitmap(this.f);
        }
        RelativeLayout.LayoutParams wrapParams = new RelativeLayout.LayoutParams(-1, -1);
        wrapParams.addRule(13);
        View view = this.j;
        if (view != null) {
            relative.addView(view, wrapParams);
        }
        relative.setBackgroundResource(R.color.transparent);
        onComplete.a(new ai(this.e, relative), new go() { // from class: iqzone.du.4
            @Override // iqzone.go
            public void a() {
            }

            @Override // iqzone.go
            public void b() {
            }
        });
    }

    @Override // iqzone.gj
    public void a() {
        a.debug("IMAGEVIEWRENDERENGINE ADVIEWSHOWN HIT");
        if (!"true".equalsIgnoreCase(d().get("IMPRESSIONS_ON_LOAD")) && !"true".equalsIgnoreCase(d().get("DONT_FIRE_IMGVIEW_IMP_ON_SHOW_NATIVE"))) {
            a.debug("IMAGEVIEWRENDERENGINE FIRING IMPRESSIONS ONSHOW");
            ha.a(new dq(this.b), this.h.a());
        }
        if ("true".equals(d().get("CONSTRUCT_ON_SHOW"))) {
            IQzoneThreadBridge.executorExecute(this.i, new Runnable() { // from class: iqzone.du.5
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        du.this.c();
                    } catch (gv e) {
                        du.a.error("Error:", (Throwable) e);
                    }
                }
            });
        }
        hb.a(this.j, d());
    }
}
