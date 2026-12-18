package com.appnext.base.b;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.content.LocalBroadcastManager;
import com.appnext.base.services.OperationService;
import com.google.android.bee7.repackaged.exoplayer.C;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.ActivityRecognition;
import com.google.android.gms.location.DetectedActivity;
import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    protected static final String TAG = null;
    private GoogleApiClient iW;
    private b iX;
    private C0013a iY = null;
    private long iZ;
    private c ja;

    public interface c {
        void h(List<DetectedActivity> list);

        void onError(String str);
    }

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/b/a;-><clinit>()V");
            safedk_a_clinit_0d5e139e0ad41b945782ca21abe7f76c();
            startTimeStats.stopMeasure("Lcom/appnext/base/b/a;-><clinit>()V");
        }
    }

    public static GoogleApiClient.Builder safedk_GoogleApiClient$Builder_addApi_4ede9734b4a6cacd2392357b8e37b462(GoogleApiClient.Builder p0, Api p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->addApi(Lcom/google/android/gms/common/api/Api;)Lcom/google/android/gms/common/api/GoogleApiClient$Builder;");
        if (p0 == null) {
            return null;
        }
        return p0.addApi(p1);
    }

    public static GoogleApiClient.Builder safedk_GoogleApiClient$Builder_addConnectionCallbacks_344275bf0e4407606367f7aaac32f57c(GoogleApiClient.Builder p0, GoogleApiClient.ConnectionCallbacks p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->addConnectionCallbacks(Lcom/google/android/gms/common/api/GoogleApiClient$ConnectionCallbacks;)Lcom/google/android/gms/common/api/GoogleApiClient$Builder;");
        if (p0 == null) {
            return null;
        }
        return p0.addConnectionCallbacks(p1);
    }

    public static GoogleApiClient.Builder safedk_GoogleApiClient$Builder_addOnConnectionFailedListener_9e29f5ad152b40d2b5a88e0ffc3436f9(GoogleApiClient.Builder p0, GoogleApiClient.OnConnectionFailedListener p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->addOnConnectionFailedListener(Lcom/google/android/gms/common/api/GoogleApiClient$OnConnectionFailedListener;)Lcom/google/android/gms/common/api/GoogleApiClient$Builder;");
        if (p0 == null) {
            return null;
        }
        return p0.addOnConnectionFailedListener(p1);
    }

    public static GoogleApiClient safedk_GoogleApiClient$Builder_build_2b289535861af168c5dbfc4efb0273c1(GoogleApiClient.Builder p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient$Builder;->build()Lcom/google/android/gms/common/api/GoogleApiClient;");
        if (p0 == null) {
            return null;
        }
        return p0.build();
    }

    public static void safedk_GoogleApiClient_connect_e94ed8f7f48bbfa4f36b34877974cb2f(GoogleApiClient p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->connect()V");
        if (p0 == null) {
            return;
        }
        p0.connect();
    }

    public static void safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(GoogleApiClient p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->disconnect()V");
        if (p0 == null) {
            return;
        }
        p0.disconnect();
    }

    public static boolean safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(GoogleApiClient p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->isConnected()Z");
        if (p0 == null) {
            return false;
        }
        return p0.isConnected();
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static void safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(PendingResult p0, ResultCallback p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/PendingResult;->setResultCallback(Lcom/google/android/gms/common/api/ResultCallback;)V");
        if (p0 == null) {
            return;
        }
        p0.setResultCallback(p1);
    }

    static void safedk_a_clinit_0d5e139e0ad41b945782ca21abe7f76c() {
        TAG = a.class.getSimpleName();
    }

    public void a(c cVar) {
        this.ja = cVar;
    }

    public void b(long j) {
        synchronized (this) {
            this.iZ = j;
            if (cr()) {
                safedk_GoogleApiClient_connect_e94ed8f7f48bbfa4f36b34877974cb2f(this.iW);
            } else {
                aq(TAG + " Google Api ActivityRecognition not available.");
            }
        }
    }

    public void stop() {
        synchronized (this) {
            if (this.iY != null) {
                LocalBroadcastManager.getInstance(d.getContext()).unregisterReceiver(this.iY);
                this.iY = null;
            }
            ct();
        }
    }

    private boolean cr() {
        try {
            this.iX = new b();
            this.iW = safedk_GoogleApiClient$Builder_build_2b289535861af168c5dbfc4efb0273c1(safedk_GoogleApiClient$Builder_addApi_4ede9734b4a6cacd2392357b8e37b462(safedk_GoogleApiClient$Builder_addOnConnectionFailedListener_9e29f5ad152b40d2b5a88e0ffc3436f9(safedk_GoogleApiClient$Builder_addConnectionCallbacks_344275bf0e4407606367f7aaac32f57c(new GoogleApiClient.Builder(d.getContext()), this.iX), this.iX), ActivityRecognition.API));
            return true;
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return false;
        }
    }

    private static boolean hasPermission() {
        return f.g(d.getContext(), "com.google.android.gms.permission.ACTIVITY_RECOGNITION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({bj.gw})
    public void cs() {
        try {
            if (!hasPermission()) {
                aq(TAG + " No permissions for activity recognition.");
            } else if (this.iW != null && safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.iW)) {
                this.iY = new C0013a(this, (AnonymousClass1) null);
                LocalBroadcastManager.getInstance(d.getContext()).registerReceiver(this.iY, new IntentFilter(com.appnext.base.b.c.jA));
                safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(ActivityRecognition.ActivityRecognitionApi.requestActivityUpdates(this.iW, this.iZ, cu()), new ResultCallback<Status>() { // from class: com.appnext.base.b.a.1
                    public static String safedk_Status_getStatusMessage_1a34e1954f41accc0a211a147b8f7bc1(Status p0) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/Status;->getStatusMessage()Ljava/lang/String;");
                        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStatusMessage();
                    }

                    public static boolean safedk_Status_isSuccess_baae84728e81334d1bc13b7b0aa7448c(Status p0) {
                        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/Status;->isSuccess()Z");
                        if (p0 == null) {
                            return false;
                        }
                        return p0.isSuccess();
                    }

                    @Override // com.google.android.gms.common.api.ResultCallback
                    public void onResult(@NonNull Status status) {
                        synchronized (a.this) {
                            if (!safedk_Status_isSuccess_baae84728e81334d1bc13b7b0aa7448c(status)) {
                                a.this.aq(a.TAG + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + safedk_Status_getStatusMessage_1a34e1954f41accc0a211a147b8f7bc1(status));
                            }
                        }
                    }
                });
            } else {
                aq(TAG + " Google Api Client not connected.");
            }
        } catch (Throwable th) {
            aq(TAG + " Google Api Client not connected.");
        }
    }

    @SuppressLint({bj.gw})
    private void ct() {
        try {
            if (this.iW != null) {
                if (safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.iW) && hasPermission()) {
                    safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(ActivityRecognition.ActivityRecognitionApi.removeActivityUpdates(this.iW, cu()), new ResultCallback<Status>() { // from class: com.appnext.base.b.a.2
                        public static void safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(GoogleApiClient p0) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->disconnect()V");
                            if (p0 == null) {
                                return;
                            }
                            p0.disconnect();
                        }

                        public static boolean safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(GoogleApiClient p0) {
                            Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->isConnected()Z");
                            if (p0 == null) {
                                return false;
                            }
                            return p0.isConnected();
                        }

                        @Override // com.google.android.gms.common.api.ResultCallback
                        public void onResult(@NonNull Status status) {
                            try {
                                if (a.this.iW != null && safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(a.this.iW)) {
                                    safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(a.this.iW);
                                }
                                a.this.iW = null;
                                a.this.iX = null;
                            } catch (Throwable th) {
                                com.appnext.base.b.a(th);
                            }
                        }
                    });
                } else {
                    safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(this.iW);
                    this.iW = null;
                    this.iX = null;
                }
            }
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
    }

    /* JADX INFO: renamed from: com.appnext.base.b.a$a, reason: collision with other inner class name */
    private class C0013a extends BroadcastReceiver {
        final /* synthetic */ a jb;

        /* JADX WARN: Illegal instructions before constructor call */
        private C0013a(a aVar) {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/a$a;-><init>(Lcom/appnext/base/b/a;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(aVar, startTimeStats);
            startTimeStats.stopMeasure("Lcom/appnext/base/b/a$a;-><init>(Lcom/appnext/base/b/a;)V");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /* synthetic */ C0013a(a aVar, AnonymousClass1 anonymousClass1) {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/a$a;-><init>(Lcom/appnext/base/b/a;Lcom/appnext/base/b/a$1;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(aVar, anonymousClass1, startTimeStats);
            startTimeStats.stopMeasure("Lcom/appnext/base/b/a$a;-><init>(Lcom/appnext/base/b/a;Lcom/appnext/base/b/a$1;)V");
        }

        public static ArrayList safedk_Intent_getParcelableArrayListExtra_c6ea0804984943fd63d7aa0bd670218a(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getParcelableArrayListExtra(Ljava/lang/String;)Ljava/util/ArrayList;");
            return p0 == null ? (ArrayList) DexBridge.generateEmptyObject("Ljava/util/ArrayList;") : p0.getParcelableArrayListExtra(p1);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/a$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.appnext")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/b/a$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_a$a_onReceive_afbd5b39a64b9c53ddff2f89d70d277c(context, intent);
                startTimeStats.stopMeasure("Lcom/appnext/base/b/a$a;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        private C0013a(a p1, AnonymousClass1 p2, StartTimeStats p3) {
            this(p1);
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/a$a;-><init>(Lcom/appnext/base/b/a;Lcom/appnext/base/b/a$1;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/b/a$a;-><init>(Lcom/appnext/base/b/a;Lcom/appnext/base/b/a$1;)V")) {
                this(p1);
            }
        }

        private C0013a(a p1, StartTimeStats p2) {
            Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/a$a;-><init>(Lcom/appnext/base/b/a;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.appnext|Lcom/appnext/base/b/a$a;-><init>(Lcom/appnext/base/b/a;)V")) {
                this.jb = p1;
            } else {
                this.jb = p1;
            }
        }

        public void safedk_a$a_onReceive_afbd5b39a64b9c53ddff2f89d70d277c(Context p0, Intent p1) {
            if (p0 != null) {
                d.init(p0);
                ArrayList arrayListSafedk_Intent_getParcelableArrayListExtra_c6ea0804984943fd63d7aa0bd670218a = safedk_Intent_getParcelableArrayListExtra_c6ea0804984943fd63d7aa0bd670218a(p1, com.appnext.base.b.c.jB);
                synchronized (this.jb) {
                    this.jb.g(arrayListSafedk_Intent_getParcelableArrayListExtra_c6ea0804984943fd63d7aa0bd670218a);
                }
            }
        }
    }

    private PendingIntent cu() {
        Intent intent = new Intent(d.getContext(), (Class<?>) OperationService.class);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, com.appnext.base.b.c.jz, com.appnext.base.b.c.jz);
        return PendingIntent.getService(d.getContext(), 0, intent, C.SAMPLE_FLAG_DECODE_ONLY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(ArrayList<DetectedActivity> arrayList) {
        if (this.ja != null) {
            this.ja.h(arrayList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aq(String str) {
        if (this.ja != null) {
            this.ja.onError(str);
        }
    }

    private class b implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
        public static void safedk_GoogleApiClient_connect_e94ed8f7f48bbfa4f36b34877974cb2f(GoogleApiClient p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/GoogleApiClient;->connect()V");
            if (p0 == null) {
                return;
            }
            p0.connect();
        }

        private b() {
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnected(Bundle bundle) {
            synchronized (a.this) {
                a.this.cs();
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int i) {
            synchronized (a.this) {
                if (a.this.iW != null) {
                    safedk_GoogleApiClient_connect_e94ed8f7f48bbfa4f36b34877974cb2f(a.this.iW);
                }
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(@Nullable ConnectionResult connectionResult) {
            synchronized (a.this) {
                try {
                    if (connectionResult != null) {
                        a.this.aq(connectionResult.getErrorMessage());
                    } else {
                        a.this.aq(a.TAG + " Error connecting GoogleApiClient");
                    }
                } catch (Throwable th) {
                    a.this.aq(a.TAG + " Error connecting GoogleApiClient");
                }
            }
        }
    }
}
