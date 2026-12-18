package com.inmobi.commons.core.network;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.inMobiNetworkBridge;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: NetworkConnection.java */
/* JADX INFO: loaded from: classes5.dex */
class b {
    protected static final String a = null;
    protected c b;
    protected HttpURLConnection c;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/commons/core/network/b;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/commons/core/network/b;-><clinit>()V");
            safedk_b_clinit_ef82cdf41f3f9465112088693483daa6();
            startTimeStats.stopMeasure("Lcom/inmobi/commons/core/network/b;-><clinit>()V");
        }
    }

    static void safedk_b_clinit_ef82cdf41f3f9465112088693483daa6() {
        a = b.class.getName();
    }

    public b(c cVar) {
        this.b = cVar;
    }

    public d a() throws Throwable {
        BufferedWriter bufferedWriter;
        this.b.a();
        if (this.b.w != 1) {
            d dVar = new d(this.b);
            dVar.b = new NetworkError(NetworkError.ErrorCode.GDPR_COMPLIANCE_ENFORCED, "Network Request dropped as current request is not GDPR compliant.");
            return dVar;
        }
        if (!com.inmobi.commons.core.utilities.d.a()) {
            d dVar2 = new d(this.b);
            dVar2.b = new NetworkError(NetworkError.ErrorCode.NETWORK_UNAVAILABLE_ERROR, "Network not reachable currently. Please try again.");
            return dVar2;
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) inMobiNetworkBridge.urlOpenConnection(new URL(this.b.c()));
            a(httpURLConnection);
            this.c = httpURLConnection;
            if (!this.b.r) {
                this.c.setInstanceFollowRedirects(false);
            }
            if (Values.POST.equals(this.b.n)) {
                String strD = this.b.d();
                this.c.setRequestProperty("Content-Length", Integer.toString(strD.length()));
                this.c.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                try {
                    bufferedWriter = new BufferedWriter(new OutputStreamWriter(inMobiNetworkBridge.urlConnectionGetOutputStream(this.c)));
                    try {
                        bufferedWriter.write(strD);
                        com.inmobi.commons.core.utilities.d.a(bufferedWriter);
                    } catch (Throwable th) {
                        th = th;
                        com.inmobi.commons.core.utilities.d.a(bufferedWriter);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = null;
                }
            }
            return b();
        } catch (IOException e) {
            d dVar3 = new d(this.b);
            dVar3.b = new NetworkError(NetworkError.ErrorCode.NETWORK_IO_ERROR, e.getLocalizedMessage());
            return dVar3;
        } catch (Exception e2) {
            d dVar4 = new d(this.b);
            dVar4.b = new NetworkError(NetworkError.ErrorCode.UNKNOWN_ERROR, e2.getLocalizedMessage());
            try {
                HashMap map = new HashMap();
                map.put("type", "GenericException");
                map.put("message", e2.getMessage());
                com.inmobi.commons.core.e.b.a();
                com.inmobi.commons.core.e.b.a("root", "ExceptionCaught", map);
                return dVar4;
            } catch (Exception e3) {
                new StringBuilder("Error in submitting telemetry event : (").append(e2.getMessage()).append(")");
                return dVar4;
            }
        }
    }

    private void a(HttpURLConnection httpURLConnection) throws ProtocolException {
        httpURLConnection.setConnectTimeout(this.b.p);
        httpURLConnection.setReadTimeout(this.b.q);
        httpURLConnection.setUseCaches(false);
        if (this.b.b() != null) {
            for (String str : this.b.b().keySet()) {
                httpURLConnection.setRequestProperty(str, this.b.b().get(str));
            }
        }
        String str2 = this.b.n;
        httpURLConnection.setRequestMethod(str2);
        if (!Values.GET.equals(str2)) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
    }

    protected d b() {
        d dVar = new d(this.b);
        try {
            int iHttpUrlConnectionGetResponseCode = inMobiNetworkBridge.httpUrlConnectionGetResponseCode(this.c);
            new StringBuilder().append(this.b.o).append("Response code: ").append(iHttpUrlConnectionGetResponseCode);
            try {
                if (iHttpUrlConnectionGetResponseCode == 200) {
                    a(dVar, false);
                } else {
                    NetworkError.ErrorCode errorCodeFromValue = NetworkError.ErrorCode.fromValue(iHttpUrlConnectionGetResponseCode);
                    if (errorCodeFromValue == NetworkError.ErrorCode.BAD_REQUEST) {
                        a(dVar, true);
                        dVar.b = new NetworkError(errorCodeFromValue, a(dVar.b()));
                    } else {
                        if (errorCodeFromValue == null) {
                            errorCodeFromValue = NetworkError.ErrorCode.UNKNOWN_ERROR;
                        }
                        dVar.b = new NetworkError(errorCodeFromValue, "HTTP:" + iHttpUrlConnectionGetResponseCode);
                        dVar.d = this.c.getHeaderFields();
                    }
                }
                inMobiNetworkBridge.httpUrlConnectionDisconnect(this.c);
            } catch (Throwable th) {
                inMobiNetworkBridge.httpUrlConnectionDisconnect(this.c);
                throw th;
            }
        } catch (SocketTimeoutException e) {
            dVar.b = new NetworkError(NetworkError.ErrorCode.HTTP_GATEWAY_TIMEOUT, NetworkError.ErrorCode.HTTP_GATEWAY_TIMEOUT.toString());
        } catch (IOException e2) {
            dVar.b = new NetworkError(NetworkError.ErrorCode.NETWORK_IO_ERROR, NetworkError.ErrorCode.NETWORK_IO_ERROR.toString());
        } catch (Exception e3) {
            dVar.b = new NetworkError(NetworkError.ErrorCode.UNKNOWN_ERROR, NetworkError.ErrorCode.UNKNOWN_ERROR.toString());
            try {
                HashMap map = new HashMap();
                map.put("type", "GenericException");
                map.put("message", e3.getMessage());
                com.inmobi.commons.core.e.b.a();
                com.inmobi.commons.core.e.b.a("root", "ExceptionCaught", map);
            } catch (Exception e4) {
                new StringBuilder("Error in submitting telemetry event : (").append(e3.getMessage()).append(")");
            }
        } catch (OutOfMemoryError e5) {
            dVar.b = new NetworkError(NetworkError.ErrorCode.OUT_OF_MEMORY_ERROR, NetworkError.ErrorCode.OUT_OF_MEMORY_ERROR.toString());
        }
        return dVar;
    }

    private void a(d dVar, boolean z) throws IOException {
        if (!(this.b.u != -1) || this.c.getContentLength() <= this.b.u) {
            byte[] bArrA = com.inmobi.commons.core.utilities.d.a(z ? this.c.getErrorStream() : inMobiNetworkBridge.urlConnectionGetInputStream(this.c));
            if (bArrA.length != 0) {
                if (this.b.s && (bArrA = this.b.a(bArrA)) == null) {
                    dVar.b = new NetworkError(NetworkError.ErrorCode.INVALID_ENCRYPTED_RESPONSE_RECEIVED, "Unable to decrypt the server response.");
                }
                if (bArrA != null && this.b.v && (bArrA = com.inmobi.commons.core.utilities.d.a(bArrA)) == null) {
                    dVar.b = new NetworkError(NetworkError.ErrorCode.GZIP_DECOMPRESSION_FAILED, "Failed to uncompress gzip response");
                }
                if (bArrA != null) {
                    if (bArrA == null || bArrA.length == 0) {
                        dVar.a = new byte[0];
                    } else {
                        dVar.a = new byte[bArrA.length];
                        System.arraycopy(bArrA, 0, dVar.a, 0, bArrA.length);
                    }
                }
            }
            dVar.d = this.c.getHeaderFields();
            return;
        }
        dVar.b = new NetworkError(NetworkError.ErrorCode.RESPONSE_EXCEEDS_SPECIFIED_SIZE_LIMIT, "Response size greater than specified max response size");
    }

    private static String a(String str) {
        if (str == null) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("errorMessage")) {
                return null;
            }
            return jSONObject.getString("errorMessage");
        } catch (JSONException e) {
            return null;
        }
    }
}
