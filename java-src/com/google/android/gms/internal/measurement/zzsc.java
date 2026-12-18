package com.google.android.gms.internal.measurement;

import com.google.android.gms.tagmanager.zzdi;
import com.outfit7.talkingtom.food.buy.FoodBuyState;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes2.dex */
final class zzsc implements zzsd {
    private HttpURLConnection zzbof;
    private InputStream zzbog = null;

    zzsc() {
    }

    @Override // com.google.android.gms.internal.measurement.zzsd
    public final InputStream zzev(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setReadTimeout(FoodBuyState.LOADING_CLIP_TIMEOUT);
        httpURLConnection.setConnectTimeout(FoodBuyState.LOADING_CLIP_TIMEOUT);
        this.zzbof = httpURLConnection;
        HttpURLConnection httpURLConnection2 = this.zzbof;
        int responseCode = httpURLConnection2.getResponseCode();
        if (responseCode != 200) {
            String string = new StringBuilder(25).append("Bad response: ").append(responseCode).toString();
            if (responseCode == 404) {
                throw new FileNotFoundException(string);
            }
            if (responseCode == 503) {
                throw new zzsf(string);
            }
            throw new IOException(string);
        }
        this.zzbog = httpURLConnection2.getInputStream();
        return this.zzbog;
    }

    @Override // com.google.android.gms.internal.measurement.zzsd
    public final void close() {
        String str;
        HttpURLConnection httpURLConnection = this.zzbof;
        try {
            if (this.zzbog != null) {
                this.zzbog.close();
            }
        } catch (IOException e) {
            String strValueOf = String.valueOf(e.getMessage());
            if (strValueOf.length() != 0) {
                str = "HttpUrlConnectionNetworkClient: Error when closing http input stream: ".concat(strValueOf);
            } else {
                str = new String("HttpUrlConnectionNetworkClient: Error when closing http input stream: ");
            }
            zzdi.zza(str, e);
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }
}
