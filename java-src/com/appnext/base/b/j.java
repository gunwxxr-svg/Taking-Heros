package com.appnext.base.b;

import android.annotation.SuppressLint;
import android.location.Location;
import android.location.LocationManager;
import android.os.Bundle;
import android.support.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationListener;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.my.target.bj;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class j {
    protected static final String TAG = null;
    private static final long km = 1000;
    private static final long kn = 500;
    private GoogleApiClient iW;
    private a ko;
    private LocationSettingsRequest kp;
    private b kq;
    private boolean kr;
    private c ks;

    /* JADX INFO: loaded from: classes3.dex */
    public interface c {
        void a(Location location);

        void onError(String str);
    }

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/b/j;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/b/j;-><clinit>()V");
            safedk_j_clinit_dbe0f6631708bc2f32b88f4271dae824();
            startTimeStats.stopMeasure("Lcom/appnext/base/b/j;-><clinit>()V");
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

    public static void safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(PendingResult p0, ResultCallback p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/PendingResult;->setResultCallback(Lcom/google/android/gms/common/api/ResultCallback;)V");
        if (p0 == null) {
            return;
        }
        p0.setResultCallback(p1);
    }

    public static int safedk_Status_getStatusCode_b57986864221f09332a58accc1e73845(Status p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/common/api/Status;->getStatusCode()I");
        if (p0 == null) {
            return 0;
        }
        return p0.getStatusCode();
    }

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

    static void safedk_j_clinit_dbe0f6631708bc2f32b88f4271dae824() {
        TAG = j.class.getSimpleName();
    }

    public void a(c cVar) {
        this.ks = cVar;
    }

    public void init() {
        synchronized (this) {
            if (!hasPermission()) {
                aE("no location permissions");
            } else {
                this.kr = false;
                cH();
            }
        }
    }

    public void cF() {
        synchronized (this) {
            this.kr = true;
            if (this.kq != null) {
                cM();
            }
        }
    }

    public static Location cG() {
        try {
            if (!hasPermission()) {
                return null;
            }
            LocationManager locationManager = (LocationManager) d.getContext().getSystemService(com.my.target.i.LOCATION);
            Iterator<String> it = locationManager.getProviders(true).iterator();
            Location location = null;
            while (it.hasNext()) {
                Location lastKnownLocation = locationManager.getLastKnownLocation(it.next());
                if (lastKnownLocation != null) {
                    if (location != null && lastKnownLocation.getAccuracy() >= location.getAccuracy()) {
                        lastKnownLocation = location;
                    }
                    location = lastKnownLocation;
                }
            }
            return location;
        } catch (Throwable th) {
            return null;
        }
    }

    private void cH() {
        if (cr()) {
            safedk_GoogleApiClient_connect_e94ed8f7f48bbfa4f36b34877974cb2f(this.iW);
        } else {
            aE(TAG + "  Google Api LocationServices not available");
        }
    }

    private boolean cr() {
        try {
            this.ko = new a();
            this.iW = safedk_GoogleApiClient$Builder_build_2b289535861af168c5dbfc4efb0273c1(safedk_GoogleApiClient$Builder_addApi_4ede9734b4a6cacd2392357b8e37b462(safedk_GoogleApiClient$Builder_addOnConnectionFailedListener_9e29f5ad152b40d2b5a88e0ffc3436f9(safedk_GoogleApiClient$Builder_addConnectionCallbacks_344275bf0e4407606367f7aaac32f57c(new GoogleApiClient.Builder(d.getContext()), this.ko), this.ko), LocationServices.API));
            return true;
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
            return false;
        }
    }

    private static LocationRequest cI() {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.setInterval(1000L);
        locationRequest.setFastestInterval(kn);
        locationRequest.setPriority(100);
        return locationRequest;
    }

    private void cJ() {
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder();
        builder.addLocationRequest(cI());
        this.kp = builder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cK() {
        if (this.kr) {
            cM();
            return;
        }
        try {
            cJ();
            safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(LocationServices.SettingsApi.checkLocationSettings(this.iW, this.kp), new ResultCallback<LocationSettingsResult>() { // from class: com.appnext.base.b.j.1
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(@NonNull LocationSettingsResult locationSettingsResult) {
                    synchronized (j.this) {
                        j.this.a(locationSettingsResult.getStatus());
                    }
                }
            });
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Status status) {
        if (this.kr) {
            cM();
        }
        switch (safedk_Status_getStatusCode_b57986864221f09332a58accc1e73845(status)) {
            case 0:
                cL();
                break;
            default:
                cM();
                aE(safedk_Status_getStatusMessage_1a34e1954f41accc0a211a147b8f7bc1(status));
                break;
        }
    }

    @SuppressLint({bj.gw})
    private void cL() {
        if (this.kr) {
            cM();
            return;
        }
        try {
            this.kq = new b();
            safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(LocationServices.FusedLocationApi.requestLocationUpdates(this.iW, cI(), this.kq), new ResultCallback<Status>() { // from class: com.appnext.base.b.j.2
                @Override // com.google.android.gms.common.api.ResultCallback
                public void onResult(@NonNull Status status) {
                    synchronized (j.this) {
                        j.this.b(status);
                    }
                }
            });
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(Status status) {
        if (this.kr) {
            cM();
        } else if (!safedk_Status_isSuccess_baae84728e81334d1bc13b7b0aa7448c(status)) {
            cM();
            aE(safedk_Status_getStatusMessage_1a34e1954f41accc0a211a147b8f7bc1(status));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cM() {
        try {
            if (this.kq != null) {
                safedk_PendingResult_setResultCallback_0a980a96f2fd77f4ec07da893c8b27b5(LocationServices.FusedLocationApi.removeLocationUpdates(this.iW, this.kq), new ResultCallback<Status>() { // from class: com.appnext.base.b.j.3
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
                        synchronized (j.this) {
                            try {
                                if (j.this.iW != null && safedk_GoogleApiClient_isConnected_f4b1048d65dd27a9aa266740a9101320(j.this.iW)) {
                                    safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(j.this.iW);
                                }
                                j.this.iW = null;
                                j.this.ko = null;
                                j.this.kq = null;
                            } catch (Throwable th) {
                                com.appnext.base.b.a(th);
                            }
                        }
                    }
                });
            } else if (this.iW != null) {
                safedk_GoogleApiClient_disconnect_3b70e12cc8a4812bfff70a9936b1fc91(this.iW);
                this.iW = null;
                this.ko = null;
            }
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
    }

    private static boolean hasPermission() {
        return f.g(d.getContext(), "android.permission.ACCESS_FINE_LOCATION") || f.g(d.getContext(), "android.permission.ACCESS_COARSE_LOCATION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Location location) {
        if (this.ks != null) {
            this.ks.a(location);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aE(String str) {
        if (this.ks != null) {
            this.ks.onError(str);
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class a implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
        private a() {
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        @SuppressLint({bj.gw})
        public void onConnected(Bundle bundle) {
            synchronized (j.this) {
                j.this.cK();
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks
        public void onConnectionSuspended(int i) {
            synchronized (j.this) {
                j.this.cM();
                j.this.aE("Connection suspended");
            }
        }

        @Override // com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener
        public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
            com.appnext.base.b.X("Connection failed: ConnectionResult.getErrorCode() = " + connectionResult.getErrorCode());
            synchronized (j.this) {
                j.this.cM();
                j.this.aE(connectionResult.getErrorMessage());
            }
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class b implements LocationListener {
        private b() {
        }

        public void onLocationChanged(Location location) {
            synchronized (j.this) {
                j.this.cM();
                j.this.e(location);
            }
        }
    }
}
