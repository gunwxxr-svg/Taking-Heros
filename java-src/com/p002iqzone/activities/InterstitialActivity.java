package com.p002iqzone.activities;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.p002iqzone.p003postitial.AdEngine;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.b;
import iqzone.af;
import iqzone.al;
import iqzone.aq;
import iqzone.dm;
import iqzone.dp;
import iqzone.ey;
import iqzone.k;
import iqzone.l;
import iqzone.lc;
import iqzone.p;
import iqzone.q;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: classes4.dex */
public class InterstitialActivity extends Activity {
    public static final String LOADED_AD = "LOADED_AD";
    private static final Logger a = null;
    private q b;
    private boolean c;
    private l d;
    private boolean e;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/activities/InterstitialActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/activities/InterstitialActivity;-><clinit>()V");
            safedk_InterstitialActivity_clinit_3cdfe171479544d90af595aa13670986();
            startTimeStats.stopMeasure("Lcom/iqzone/activities/InterstitialActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InterstitialActivity() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/activities/InterstitialActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/iqzone/activities/InterstitialActivity;-><init>()V");
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.IQzone");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/activities/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/activities/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_InterstitialActivity_onCreate_24309806d57a30c9a22cbfeb4ad7a0c4(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/iqzone/activities/InterstitialActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/activities/InterstitialActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Lcom/iqzone/activities/InterstitialActivity;->onDestroy()V");
        safedk_InterstitialActivity_onDestroy_1bae2d0f5289bacc6bc3fe51b8016d19();
        startTimeStats.stopMeasure("Lcom/iqzone/activities/InterstitialActivity;->onDestroy()V");
    }

    private InterstitialActivity(StartTimeStats p1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Lcom/iqzone/activities/InterstitialActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Lcom/iqzone/activities/InterstitialActivity;-><init>()V")) {
        }
    }

    static void safedk_InterstitialActivity_clinit_3cdfe171479544d90af595aa13670986() {
        a = LoggerFactory.getLogger(InterstitialActivity.class);
    }

    protected void safedk_InterstitialActivity_onCreate_24309806d57a30c9a22cbfeb4ad7a0c4(Bundle p0) {
        try {
            try {
                dp sessionizer = dm.a;
                if (sessionizer != null) {
                    sessionizer.a(this);
                }
            } catch (Throwable t) {
                a.error("ERROR", t);
            }
            requestWindowFeature(1);
            super.onCreate(p0);
            int session = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), LOADED_AD, -1);
            a.debug("loaded ad session " + session);
            if (session == -1) {
                a.debug("session -1");
                finish();
                return;
            }
            ExecutorService bulk = new lc(Executors.newFixedThreadPool(10));
            ViewGroup empty = new k(getApplicationContext(), bulk).a();
            empty.findViewById(ey.c).setOnClickListener(new View.OnClickListener() { // from class: com.iqzone.activities.InterstitialActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (InterstitialActivity.this.b != null) {
                        try {
                            InterstitialActivity.this.b.h();
                        } catch (Throwable t2) {
                            InterstitialActivity.a.error(HttpFunctions.ERROR_PREFIX, t2);
                        }
                    }
                    InterstitialActivity.this.finish();
                }
            });
            this.b = p.a(session);
            if (this.b == null) {
                a.debug("space was null");
                finish();
            } else {
                setContentView(empty);
                this.b.a(empty, this);
                AdEngine.getInstance(new al(getApplicationContext(), bulk)).presentIfLoaded(this.b);
            }
        } catch (Throwable t2) {
            a.error(HttpFunctions.ERROR_PREFIX, t2);
            finish();
        }
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        Log.d("InterstitialActivity", "onPause");
        new af(Looper.getMainLooper()).post(new Runnable() { // from class: com.iqzone.activities.InterstitialActivity.2
            public static void safedk_IronSource_onPause_b04d24f6017652afad95fa061955cd67(Activity p0) {
                com.safedk.android.utils.Logger.d("ironSource|SafeDK: Call> Lcom/ironsource/mediationsdk/IronSource;->onPause(Landroid/app/Activity;)V");
                if (DexBridge.isSDKEnabled(b.e)) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure(b.e, "Lcom/ironsource/mediationsdk/IronSource;->onPause(Landroid/app/Activity;)V");
                    IronSource.onPause(p0);
                    startTimeStats.stopMeasure("Lcom/ironsource/mediationsdk/IronSource;->onPause(Landroid/app/Activity;)V");
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                InterstitialActivity.a.error("InterstitialActivity", "ironSource = " + InterstitialActivity.this.e);
                try {
                    safedk_IronSource_onPause_b04d24f6017652afad95fa061955cd67(InterstitialActivity.this);
                } catch (Throwable t) {
                    InterstitialActivity.a.error(HttpFunctions.ERROR_PREFIX, t);
                }
                if (InterstitialActivity.this.c || InterstitialActivity.this.d != null || InterstitialActivity.this.e) {
                    if (InterstitialActivity.this.c) {
                        try {
                            dp sessionizer = dm.a;
                            if (sessionizer != null) {
                                sessionizer.d();
                            }
                        } catch (Throwable t2) {
                            InterstitialActivity.a.error(HttpFunctions.ERROR_PREFIX, t2);
                        }
                    }
                } else {
                    try {
                        InterstitialActivity.this.b.h();
                    } catch (Throwable t3) {
                        InterstitialActivity.a.error(HttpFunctions.ERROR_PREFIX, t3);
                    }
                    InterstitialActivity.this.finish();
                }
                try {
                    aq.a((Activity) null);
                } catch (Throwable t4) {
                    InterstitialActivity.a.error(HttpFunctions.ERROR_PREFIX, t4);
                }
            }
        });
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        Log.d("InterstitialActivity", "onResume");
        try {
            dp sessionizer = dm.a;
            if (sessionizer != null) {
                sessionizer.a(this);
            }
        } catch (Throwable t) {
            a.error(HttpFunctions.ERROR_PREFIX, t);
        }
        try {
            aq.a(this);
        } catch (Throwable t2) {
            a.error(HttpFunctions.ERROR_PREFIX, t2);
        }
    }

    protected void safedk_InterstitialActivity_onDestroy_1bae2d0f5289bacc6bc3fe51b8016d19() {
        super.onDestroy();
        Log.d("InterstitialActivity", "onDestroy");
        if (this.d == null && !this.e) {
            Log.d("InterstitialActivity", "onDestroy2");
            try {
                this.b.h();
            } catch (Throwable t) {
                a.error(HttpFunctions.ERROR_PREFIX, t);
            }
            finish();
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.b != null && this.b.i()) {
            try {
                this.b.h();
            } catch (Throwable t) {
                a.error(HttpFunctions.ERROR_PREFIX, t);
            }
            super.onBackPressed();
        }
    }

    public void setYuMeClicked() {
        this.c = true;
    }

    public void setHyperMXListener(l hyperMXListener) {
        this.d = hyperMXListener;
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (this.d != null) {
            l.a(this, requestCode, resultCode, data, this.d);
            if (this.b != null) {
                try {
                    this.b.h();
                } catch (Throwable t) {
                    a.error(HttpFunctions.ERROR_PREFIX, t);
                }
                finish();
            }
        }
    }

    public void setIronSource(boolean ironSource) {
        this.e = ironSource;
    }
}
