package com.google.android.gms.internal.measurement;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.outfit7.funnetworks.util.RESTClient;
import com.smaato.soma.bannerutilities.constant.Values;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes4.dex */
final class zzcr extends zzau {
    private static final byte[] zzabn = "\n".getBytes();
    private final String zzabl;
    private final zzdc zzabm;

    zzcr(zzaw zzawVar) {
        super(zzawVar);
        this.zzabl = String.format("%s/%s (Linux; U; Android %s; %s; %s Build/%s)", "GoogleAnalytics", zzav.VERSION, Build.VERSION.RELEASE, zzdg.zza(Locale.getDefault()), Build.MODEL, Build.ID);
        this.zzabm = new zzdc(zzawVar.zzbx());
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
        zza("Network initialized. User agent", this.zzabl);
    }

    public final boolean zzfb() {
        NetworkInfo activeNetworkInfo;
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        try {
            activeNetworkInfo = ((ConnectivityManager) getContext().getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException e) {
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        zzq("No network connectivity");
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0065  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071 A[LOOP:0: B:12:0x005f->B:16:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:27:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00be  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:41:0x0106  */
    /* JADX WARN: Code duplicated, block: B:44:0x0119  */
    /* JADX WARN: Code duplicated, block: B:46:0x0128  */
    /* JADX WARN: Code duplicated, block: B:49:0x012f  */
    /* JADX WARN: Code duplicated, block: B:51:0x013b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0153  */
    /* JADX WARN: Code duplicated, block: B:55:0x0155  */
    /* JADX WARN: Code duplicated, block: B:57:0x0167  */
    /* JADX WARN: Code duplicated, block: B:59:0x016d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0174  */
    /* JADX WARN: Code duplicated, block: B:63:0x017a  */
    /* JADX WARN: Code duplicated, block: B:64:0x017c  */
    /* JADX WARN: Code duplicated, block: B:65:0x017e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0184  */
    /* JADX WARN: Code duplicated, block: B:68:0x018f  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:73:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:76:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00a4 A[EDGE_INSN: B:78:0x00a4->B:25:0x00a4 BREAK  A[LOOP:0: B:12:0x005f->B:16:0x0071], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0150 A[EDGE_INSN: B:80:0x0150->B:53:0x0150 BREAK  A[LOOP:1: B:42:0x0113->B:82:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0150 A[EDGE_INSN: B:81:0x0150->B:53:0x0150 BREAK  A[LOOP:1: B:42:0x0113->B:82:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:1: B:42:0x0113->B:82:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0037  */
    public final List<Long> zzb(List<zzck> list) throws Throwable {
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        String strZza;
        String strZza2;
        byte[] bytes;
        URL urlZzd;
        boolean z4;
        URL urlZzb;
        zzcs zzcsVar;
        ArrayList arrayList2;
        URL urlZzfc;
        int iZza;
        com.google.android.gms.analytics.zzk.zzaf();
        zzcl();
        Preconditions.checkNotNull(list);
        if (!zzbz().zzeg().isEmpty() && this.zzabm.zzj(((long) zzcf.zzzx.get().intValue()) * 1000)) {
            z = zzbn.zzz(zzcf.zzzq.get()) != zzbn.NONE;
            z2 = zzbt.zzaa(zzcf.zzzr.get()) == zzbt.GZIP;
            if (z) {
                Preconditions.checkArgument(list.isEmpty() ? false : true);
                zza("Uploading batched hits. compression, count", Boolean.valueOf(z2), Integer.valueOf(list.size()));
                zzcsVar = new zzcs(this);
                arrayList2 = new ArrayList();
                for (zzck zzckVar : list) {
                    if (zzcsVar.zze(zzckVar)) {
                        break;
                    }
                    arrayList2.add(Long.valueOf(zzckVar.zzeq()));
                }
                if (zzcsVar.zzfe() == 0) {
                    return arrayList2;
                }
                urlZzfc = zzfc();
                if (urlZzfc == null) {
                    zzu("Failed to build batching endpoint url");
                } else {
                    if (z2) {
                        iZza = zzb(urlZzfc, zzcsVar.getPayload());
                    } else {
                        iZza = zza(urlZzfc, zzcsVar.getPayload());
                    }
                    if (200 == iZza) {
                        zza("Batched upload completed. Hits batched", Integer.valueOf(zzcsVar.zzfe()));
                        return arrayList2;
                    }
                    zza("Network error uploading hits. status code", Integer.valueOf(iZza));
                    if (zzbz().zzeg().contains(Integer.valueOf(iZza))) {
                        zzt("Server instructed the client to stop batching");
                        this.zzabm.start();
                    }
                }
                return Collections.emptyList();
            }
            arrayList = new ArrayList(list.size());
            for (zzck zzckVar2 : list) {
                Preconditions.checkNotNull(zzckVar2);
                if (zzckVar2.zzet()) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                strZza = zza(zzckVar2, z3);
                if (strZza == null) {
                    zzby().zza(zzckVar2, "Error formatting hit for upload");
                    z4 = true;
                } else if (strZza.length() <= zzcf.zzzp.get().intValue()) {
                    urlZzb = zzb(zzckVar2, strZza);
                    if (urlZzb == null) {
                        zzu("Failed to build collect GET endpoint url");
                        z4 = false;
                    } else if (zza(urlZzb) == 200) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                } else {
                    strZza2 = zza(zzckVar2, false);
                    if (strZza2 == null) {
                        zzby().zza(zzckVar2, "Error formatting hit for POST upload");
                        z4 = true;
                    } else {
                        bytes = strZza2.getBytes();
                        if (bytes.length > zzcf.zzzu.get().intValue()) {
                            zzby().zza(zzckVar2, "Hit payload exceeds size limit");
                            z4 = true;
                        } else {
                            urlZzd = zzd(zzckVar2);
                            if (urlZzd == null) {
                                zzu("Failed to build collect POST endpoint url");
                            } else if (zza(urlZzd, bytes) == 200) {
                                z4 = true;
                            }
                            z4 = false;
                        }
                    }
                }
                if (z4) {
                    break;
                }
                arrayList.add(Long.valueOf(zzckVar2.zzeq()));
                if (arrayList.size() >= zzbx.zzeb()) {
                    break;
                }
            }
            return arrayList;
        }
        z = false;
        if (z) {
            Preconditions.checkArgument(list.isEmpty() ? false : true);
            zza("Uploading batched hits. compression, count", Boolean.valueOf(z2), Integer.valueOf(list.size()));
            zzcsVar = new zzcs(this);
            arrayList2 = new ArrayList();
            while (r3.hasNext()) {
                if (zzcsVar.zze(zzckVar)) {
                    break;
                    break;
                }
                arrayList2.add(Long.valueOf(zzckVar.zzeq()));
            }
            if (zzcsVar.zzfe() == 0) {
                return arrayList2;
            }
            urlZzfc = zzfc();
            if (urlZzfc == null) {
                zzu("Failed to build batching endpoint url");
            } else {
                if (z2) {
                    iZza = zzb(urlZzfc, zzcsVar.getPayload());
                } else {
                    iZza = zza(urlZzfc, zzcsVar.getPayload());
                }
                if (200 == iZza) {
                    zza("Batched upload completed. Hits batched", Integer.valueOf(zzcsVar.zzfe()));
                    return arrayList2;
                }
                zza("Network error uploading hits. status code", Integer.valueOf(iZza));
                if (zzbz().zzeg().contains(Integer.valueOf(iZza))) {
                    zzt("Server instructed the client to stop batching");
                    this.zzabm.start();
                }
            }
            return Collections.emptyList();
        }
        arrayList = new ArrayList(list.size());
        while (r5.hasNext()) {
            Preconditions.checkNotNull(zzckVar2);
            if (zzckVar2.zzet()) {
                z3 = true;
            } else {
                z3 = false;
            }
            strZza = zza(zzckVar2, z3);
            if (strZza == null) {
                zzby().zza(zzckVar2, "Error formatting hit for upload");
                z4 = true;
            } else if (strZza.length() <= zzcf.zzzp.get().intValue()) {
                urlZzb = zzb(zzckVar2, strZza);
                if (urlZzb == null) {
                    zzu("Failed to build collect GET endpoint url");
                    z4 = false;
                } else if (zza(urlZzb) == 200) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            } else {
                strZza2 = zza(zzckVar2, false);
                if (strZza2 == null) {
                    zzby().zza(zzckVar2, "Error formatting hit for POST upload");
                    z4 = true;
                } else {
                    bytes = strZza2.getBytes();
                    if (bytes.length > zzcf.zzzu.get().intValue()) {
                        zzby().zza(zzckVar2, "Hit payload exceeds size limit");
                        z4 = true;
                    } else {
                        urlZzd = zzd(zzckVar2);
                        if (urlZzd == null) {
                            zzu("Failed to build collect POST endpoint url");
                        } else if (zza(urlZzd, bytes) == 200) {
                            z4 = true;
                        }
                        z4 = false;
                    }
                }
            }
            if (z4) {
                break;
                break;
            }
            arrayList.add(Long.valueOf(zzckVar2.zzeq()));
            if (arrayList.size() >= zzbx.zzeb()) {
                break;
                break;
            }
        }
        return arrayList;
    }

    private final int zza(URL url) {
        Preconditions.checkNotNull(url);
        zzb("GET request", url);
        HttpURLConnection httpURLConnectionZzb = null;
        try {
            httpURLConnectionZzb = zzb(url);
            httpURLConnectionZzb.connect();
            zza(httpURLConnectionZzb);
            int responseCode = httpURLConnectionZzb.getResponseCode();
            if (responseCode == 200) {
                zzcc().zzbv();
            }
            zzb("GET status", Integer.valueOf(responseCode));
        } catch (IOException e) {
            zzd("Network GET connection error", e);
            return 0;
        } finally {
            if (httpURLConnectionZzb != null) {
                httpURLConnectionZzb.disconnect();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:48:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    private final int zza(URL url, byte[] bArr) throws Throwable {
        OutputStream outputStream;
        HttpURLConnection httpURLConnectionZzb;
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(bArr);
        zzb("POST bytes, url", Integer.valueOf(bArr.length), url);
        if (zzck()) {
            zza("Post payload\n", new String(bArr));
        }
        try {
            getContext().getPackageName();
            httpURLConnectionZzb = zzb(url);
            try {
                httpURLConnectionZzb.setDoOutput(true);
                httpURLConnectionZzb.setFixedLengthStreamingMode(bArr.length);
                httpURLConnectionZzb.connect();
                outputStream = httpURLConnectionZzb.getOutputStream();
                try {
                    try {
                        outputStream.write(bArr);
                        zza(httpURLConnectionZzb);
                        int responseCode = httpURLConnectionZzb.getResponseCode();
                        if (responseCode == 200) {
                            zzcc().zzbv();
                        }
                        zzb("POST status", Integer.valueOf(responseCode));
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e) {
                                zze("Error closing http post connection output stream", e);
                            }
                        }
                        if (httpURLConnectionZzb != null) {
                            httpURLConnectionZzb.disconnect();
                            return responseCode;
                        }
                        return responseCode;
                    } catch (IOException e2) {
                        e = e2;
                        zzd("Network POST connection error", e);
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e3) {
                                zze("Error closing http post connection output stream", e3);
                            }
                        }
                        if (httpURLConnectionZzb != null) {
                            httpURLConnectionZzb.disconnect();
                        }
                        return 0;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e4) {
                            zze("Error closing http post connection output stream", e4);
                        }
                    }
                    if (httpURLConnectionZzb != null) {
                        httpURLConnectionZzb.disconnect();
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
                outputStream = null;
            } catch (Throwable th2) {
                th = th2;
                outputStream = null;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnectionZzb != null) {
                    httpURLConnectionZzb.disconnect();
                }
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
            outputStream = null;
            httpURLConnectionZzb = null;
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            httpURLConnectionZzb = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r1v8 */
    private final int zzb(URL url, byte[] bArr) throws Throwable {
        ?? r1;
        HttpURLConnection httpURLConnectionZzb;
        OutputStream outputStream;
        int responseCode;
        Preconditions.checkNotNull(url);
        Preconditions.checkNotNull(bArr);
        try {
            try {
                getContext().getPackageName();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                zza("POST compressed size, ratio %, url", Integer.valueOf(byteArray.length), Long.valueOf((100 * ((long) byteArray.length)) / ((long) bArr.length)), url);
                if (byteArray.length > bArr.length) {
                    zzc("Compressed payload is larger then uncompressed. compressed, uncompressed", Integer.valueOf(byteArray.length), Integer.valueOf(bArr.length));
                }
                if (zzck()) {
                    String strValueOf = String.valueOf(new String(bArr));
                    zza("Post payload", strValueOf.length() != 0 ? "\n".concat(strValueOf) : new String("\n"));
                }
                httpURLConnectionZzb = zzb(url);
                try {
                    httpURLConnectionZzb.setDoOutput(true);
                    httpURLConnectionZzb.addRequestProperty("Content-Encoding", RESTClient.GZIP);
                    httpURLConnectionZzb.setFixedLengthStreamingMode(byteArray.length);
                    httpURLConnectionZzb.connect();
                    outputStream = httpURLConnectionZzb.getOutputStream();
                    try {
                        outputStream.write(byteArray);
                        outputStream.close();
                        zza(httpURLConnectionZzb);
                        responseCode = httpURLConnectionZzb.getResponseCode();
                        if (responseCode == 200) {
                            zzcc().zzbv();
                        }
                        String str = "POST status";
                        zzb("POST status", Integer.valueOf(responseCode));
                        r1 = str;
                        if (httpURLConnectionZzb != null) {
                            httpURLConnectionZzb.disconnect();
                            r1 = str;
                        }
                    } catch (IOException e) {
                        e = e;
                        zzd("Network compressed POST connection error", e);
                        Object obj = outputStream;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                                obj = outputStream;
                            } catch (IOException e2) {
                                zze("Error closing http compressed post connection output stream", e2);
                                obj = "Error closing http compressed post connection output stream";
                            }
                        }
                        if (httpURLConnectionZzb != null) {
                            httpURLConnectionZzb.disconnect();
                        }
                        responseCode = 0;
                        r1 = obj;
                    }
                } catch (IOException e3) {
                    e = e3;
                    outputStream = null;
                } catch (Throwable th) {
                    th = th;
                    r1 = 0;
                    if (r1 != 0) {
                        try {
                            r1.close();
                        } catch (IOException e4) {
                            zze("Error closing http compressed post connection output stream", e4);
                        }
                    }
                    if (httpURLConnectionZzb != null) {
                        httpURLConnectionZzb.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
            outputStream = null;
            httpURLConnectionZzb = null;
        } catch (Throwable th3) {
            th = th3;
            r1 = 0;
            httpURLConnectionZzb = null;
        }
        return responseCode;
    }

    private final void zza(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = null;
        try {
            inputStream = httpURLConnection.getInputStream();
            do {
            } while (inputStream.read(new byte[1024]) > 0);
        } finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    zze("Error closing http connection input stream", e);
                }
            }
        }
    }

    @VisibleForTesting
    private final HttpURLConnection zzb(URL url) throws IOException {
        URLConnection uRLConnectionOpenConnection = url.openConnection();
        if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain http connection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setDefaultUseCaches(false);
        httpURLConnection.setConnectTimeout(zzcf.zzzz.get().intValue());
        httpURLConnection.setReadTimeout(zzcf.zzaaa.get().intValue());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty(Values.USER_AGENT, this.zzabl);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    private final URL zzd(zzck zzckVar) {
        String strConcat;
        if (zzckVar.zzet()) {
            String strValueOf = String.valueOf(zzbx.zzed());
            String strValueOf2 = String.valueOf(zzbx.zzef());
            strConcat = strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf);
        } else {
            String strValueOf3 = String.valueOf(zzbx.zzee());
            String strValueOf4 = String.valueOf(zzbx.zzef());
            strConcat = strValueOf4.length() != 0 ? strValueOf3.concat(strValueOf4) : new String(strValueOf3);
        }
        try {
            return new URL(strConcat);
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    private final URL zzb(zzck zzckVar, String str) {
        String string;
        if (zzckVar.zzet()) {
            String strZzed = zzbx.zzed();
            String strZzef = zzbx.zzef();
            string = new StringBuilder(String.valueOf(strZzed).length() + 1 + String.valueOf(strZzef).length() + String.valueOf(str).length()).append(strZzed).append(strZzef).append("?").append(str).toString();
        } else {
            String strZzee = zzbx.zzee();
            String strZzef2 = zzbx.zzef();
            string = new StringBuilder(String.valueOf(strZzee).length() + 1 + String.valueOf(strZzef2).length() + String.valueOf(str).length()).append(strZzee).append(strZzef2).append("?").append(str).toString();
        }
        try {
            return new URL(string);
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    private final URL zzfc() {
        String strValueOf = String.valueOf(zzbx.zzed());
        String strValueOf2 = String.valueOf(zzcf.zzzo.get());
        try {
            return new URL(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf));
        } catch (MalformedURLException e) {
            zze("Error trying to parse the hardcoded host url", e);
            return null;
        }
    }

    @VisibleForTesting
    final String zza(zzck zzckVar, boolean z) {
        String strValueOf;
        Preconditions.checkNotNull(zzckVar);
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : zzckVar.zzcw().entrySet()) {
                String key = entry.getKey();
                if (!"ht".equals(key) && !"qt".equals(key) && !"AppUID".equals(key) && !"z".equals(key) && !"_gmsv".equals(key)) {
                    zza(sb, key, entry.getValue());
                }
            }
            zza(sb, "ht", String.valueOf(zzckVar.zzer()));
            zza(sb, "qt", String.valueOf(zzbx().currentTimeMillis() - zzckVar.zzer()));
            if (z) {
                long jZzeu = zzckVar.zzeu();
                if (jZzeu != 0) {
                    strValueOf = String.valueOf(jZzeu);
                } else {
                    strValueOf = String.valueOf(zzckVar.zzeq());
                }
                zza(sb, "z", strValueOf);
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            zze("Failed to encode name or value", e);
            return null;
        }
    }

    private static void zza(StringBuilder sb, String str, String str2) throws UnsupportedEncodingException {
        if (sb.length() != 0) {
            sb.append('&');
        }
        sb.append(URLEncoder.encode(str, "UTF-8"));
        sb.append('=');
        sb.append(URLEncoder.encode(str2, "UTF-8"));
    }
}
