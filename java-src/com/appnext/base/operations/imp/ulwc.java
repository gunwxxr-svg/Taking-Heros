package com.appnext.base.operations.imp;

import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.appnext.base.a.b.b;
import com.appnext.base.a.b.c;
import com.appnext.base.b.f;
import com.appnext.base.b.i;
import com.appnext.base.operations.a;
import com.appnext.base.operations.d;
import com.google.android.gms.awareness.Awareness;
import com.google.android.gms.awareness.snapshot.WeatherResult;
import com.google.android.gms.awareness.state.Weather;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ulwc extends a {
    private static final int hg = 1;
    private static final int hh = 2;
    private GoogleApiClient hi;
    private int hj;
    private List<Integer> hk;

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

    public static void safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(PendingResult p0, ResultCallback p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/PendingResult;->setResultCallback(Lcom/google/android/gms/common/api/ResultCallback;)V");
        if (p0 == null) {
            return;
        }
        p0.setResultCallback(p1);
    }

    public ulwc(c cVar, Bundle bundle) {
        super(cVar, bundle);
        this.hj = 0;
        bK();
    }

    private void bK() {
        this.hk = new ArrayList();
        this.hk.add(5);
        this.hk.add(8);
        this.hk.add(6);
        this.hk.add(7);
        this.hk.add(2);
    }

    @Override // com.appnext.base.operations.a
    public void bB() {
        if (!hasPermission()) {
            d.bG().a(this);
        } else {
            this.hi = safedk_GoogleApiClient$Builder_build_2b289535861af168c5dbfc4efb0273c1(safedk_GoogleApiClient$Builder_addOnConnectionFailedListener_9e29f5ad152b40d2b5a88e0ffc3436f9(safedk_GoogleApiClient$Builder_addConnectionCallbacks_344275bf0e4407606367f7aaac32f57c(safedk_GoogleApiClient$Builder_addApi_4ede9734b4a6cacd2392357b8e37b462(new GoogleApiClient.Builder(com.appnext.base.b.d.getContext()), Awareness.API), new GoogleApiClient.ConnectionCallbacks() { // from class: com.appnext.base.operations.imp.ulwc.2
                @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
                public void onConnected(@Nullable Bundle bundle) {
                    ulwc.this.bL();
                }

                @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
                public void onConnectionSuspended(int i) {
                    ulwc.this.bC();
                }
            }), new GoogleApiClient.OnConnectionFailedListener() { // from class: com.appnext.base.operations.imp.ulwc.1
                @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
                public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
                    ulwc.this.bC();
                }
            }));
            safedk_GoogleApiClient_connect_e94ed8f7f48bbfa4f36b34877974cb2f(this.hi);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bL() {
        safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(Awareness.SnapshotApi.getWeather(this.hi), new ResultCallback<WeatherResult>() { // from class: com.appnext.base.operations.imp.ulwc.3
            public static boolean safedk_Status_isSuccess_baae84728e81334d1bc13b7b0aa7448c(Status p0) {
                Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/Status;->isSuccess()Z");
                if (p0 == null) {
                    return false;
                }
                return p0.isSuccess();
            }

            @Override // com.google.android.gms.common.api.ResultCallback
            public void onResult(@NonNull WeatherResult weatherResult) {
                if (!safedk_Status_isSuccess_baae84728e81334d1bc13b7b0aa7448c(weatherResult.getStatus())) {
                    ulwc.this.bC();
                    return;
                }
                Weather weather = weatherResult.getWeather();
                if (weather != null) {
                    Log.e("Weather", weather.toString());
                }
                int[] conditions = weather.getConditions();
                if (conditions != null) {
                    for (int i : conditions) {
                        if (ulwc.this.hk.contains(Integer.valueOf(i))) {
                            ulwc.this.d(1);
                            return;
                        }
                    }
                    ulwc.this.d(2);
                }
            }
        });
    }

    @Override // com.appnext.base.operations.a
    public void bC() {
        if (this.hi != null && safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(this.hi)) {
            safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(this.hi);
        }
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        if (this.hj != 1 && this.hj != 2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b(ulwc.class.getSimpleName(), String.valueOf(this.hj), com.appnext.base.b.c.a.Integer.getType()));
        return arrayList;
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return f.g(com.appnext.base.b.d.getContext().getApplicationContext(), "android.permission.ACCESS_FINE_LOCATION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(final int i) {
        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.operations.imp.ulwc.4
            @Override // java.lang.Runnable
            public void run() {
                if (i.cE().getInt(ulwc.class.getSimpleName(), 0) != i) {
                    i.cE().putInt(ulwc.class.getSimpleName(), i);
                    ulwc.this.hj = i;
                    ulwc.this.bs();
                    return;
                }
                ulwc.this.bC();
            }
        }));
    }
}
