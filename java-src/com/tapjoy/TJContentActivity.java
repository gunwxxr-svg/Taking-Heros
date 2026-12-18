package com.tapjoy;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.TapJoyCameraBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.internal.fp;
import com.tapjoy.internal.gb;

/* JADX INFO: loaded from: classes3.dex */
public class TJContentActivity extends Activity {
    private static volatile ContentProducer a;
    private ContentProducer b;
    private boolean c;

    /* JADX INFO: loaded from: classes4.dex */
    public interface ContentProducer {
        void dismiss(Activity activity);

        void onActivityResult(Activity activity, int i, int i2, Intent intent);

        void show(Activity activity);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TJContentActivity() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJContentActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/TJContentActivity;-><init>()V");
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        BrandSafetyUtils.detectAdClick(p1, b.m);
        TapJoyCameraBridge.activityStartActivity(p0, p1);
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.m);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJContentActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(b.m)) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJContentActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_TJContentActivity_onCreate_c76c9d4b67751f4675b1de78e039a48e(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/tapjoy/TJContentActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJContentActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled(b.m)) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/TJContentActivity;->onDestroy()V");
        safedk_TJContentActivity_onDestroy_9bf3f8f8b495030514cdf3dee4d312b5();
        startTimeStats.stopMeasure("Lcom/tapjoy/TJContentActivity;->onDestroy()V");
    }

    private TJContentActivity(StartTimeStats p1) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/TJContentActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/TJContentActivity;-><init>()V")) {
            this.c = false;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static abstract class AbstractContentProducer implements ContentProducer {
        @Override // com.tapjoy.TJContentActivity.ContentProducer
        public void dismiss(Activity activity) {
        }

        @Override // com.tapjoy.TJContentActivity.ContentProducer
        public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data) {
        }
    }

    public static void start(Context context, ContentProducer producer, boolean fullscreen) {
        Intent intent = new Intent(context, (Class<?>) TJContentActivity.class);
        safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent, 276889600);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "com.tapjoy.internal.content.producer.id", toIdentityString(producer));
        safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, "com.tapjoy.internal.content.fullscreen", fullscreen);
        synchronized (TJContentActivity.class) {
            a = producer;
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }
    }

    protected void safedk_TJContentActivity_onCreate_c76c9d4b67751f4675b1de78e039a48e(Bundle p0) {
        super.onCreate(p0);
        requestWindowFeature(1);
        if (!a(getIntent())) {
            finish();
        }
    }

    protected void safedk_TJContentActivity_onDestroy_9bf3f8f8b495030514cdf3dee4d312b5() {
        if (this.b != null) {
            this.b.dismiss(this);
        }
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        if (gb.a().n) {
            this.c = true;
            fp.a(this);
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        if (this.c) {
            this.c = false;
            fp.b(this);
        }
        super.onStop();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        this.b.onActivityResult(this, requestCode, resultCode, data);
    }

    private boolean a(Intent intent) {
        boolean z = false;
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "com.tapjoy.internal.content.producer.id");
        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null) {
            synchronized (TJContentActivity.class) {
                if (a != null && strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412.equals(toIdentityString(a))) {
                    this.b = a;
                    a = null;
                    if (safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(intent, "com.tapjoy.internal.content.fullscreen", false)) {
                        getWindow().setFlags(1024, 1024);
                    }
                    this.b.show(this);
                    z = true;
                }
            }
        }
        return z;
    }

    public static String toIdentityString(Object object) {
        return object == null ? "null" : object.getClass().getName() + System.identityHashCode(object);
    }
}
