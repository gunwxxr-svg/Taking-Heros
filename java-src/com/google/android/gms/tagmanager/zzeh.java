package com.google.android.gms.tagmanager;

import android.net.Uri;
import com.google.android.gms.common.util.VisibleForTesting;
import com.ironsource.sdk.constants.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
class zzeh {
    private static zzeh zzbdq;
    private volatile zza zzbdr = zza.NONE;
    private volatile String zzbds = null;
    private volatile String zzazf = null;
    private volatile String zzbdt = null;

    /* JADX INFO: loaded from: classes2.dex */
    enum zza {
        NONE,
        CONTAINER,
        CONTAINER_DEBUG
    }

    zzeh() {
    }

    static zzeh zzpc() {
        zzeh zzehVar;
        synchronized (zzeh.class) {
            if (zzbdq == null) {
                zzbdq = new zzeh();
            }
            zzehVar = zzbdq;
        }
        return zzehVar;
    }

    final synchronized boolean zzb(Uri uri) {
        boolean z = true;
        synchronized (this) {
            try {
                String strDecode = URLDecoder.decode(uri.toString(), "UTF-8");
                if (strDecode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_auth=\\S+&gtm_preview=\\d+(&gtm_debug=x)?$")) {
                    String strValueOf = String.valueOf(strDecode);
                    zzdi.v(strValueOf.length() != 0 ? "Container preview url: ".concat(strValueOf) : new String("Container preview url: "));
                    if (strDecode.matches(".*?&gtm_debug=x$")) {
                        this.zzbdr = zza.CONTAINER_DEBUG;
                    } else {
                        this.zzbdr = zza.CONTAINER;
                    }
                    this.zzbdt = uri.getQuery().replace("&gtm_debug=x", "");
                    if (this.zzbdr == zza.CONTAINER || this.zzbdr == zza.CONTAINER_DEBUG) {
                        String strValueOf2 = String.valueOf("/r?");
                        String strValueOf3 = String.valueOf(this.zzbdt);
                        this.zzbds = strValueOf3.length() != 0 ? strValueOf2.concat(strValueOf3) : new String(strValueOf2);
                    }
                    this.zzazf = zzdt(this.zzbdt);
                } else if (strDecode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\?id=\\S+&gtm_preview=$")) {
                    if (zzdt(uri.getQuery()).equals(this.zzazf)) {
                        String strValueOf4 = String.valueOf(this.zzazf);
                        zzdi.v(strValueOf4.length() != 0 ? "Exit preview mode for container: ".concat(strValueOf4) : new String("Exit preview mode for container: "));
                        this.zzbdr = zza.NONE;
                        this.zzbds = null;
                    } else {
                        z = false;
                    }
                } else {
                    String strValueOf5 = String.valueOf(strDecode);
                    zzdi.zzab(strValueOf5.length() != 0 ? "Invalid preview uri: ".concat(strValueOf5) : new String("Invalid preview uri: "));
                    z = false;
                }
            } catch (UnsupportedEncodingException e) {
                z = false;
            }
        }
        return z;
    }

    final zza zzpd() {
        return this.zzbdr;
    }

    final String zzpe() {
        return this.zzbds;
    }

    final String getContainerId() {
        return this.zzazf;
    }

    private static String zzdt(String str) {
        return str.split(Constants.RequestParameters.AMPERSAND)[0].split(Constants.RequestParameters.EQUAL)[1];
    }
}
