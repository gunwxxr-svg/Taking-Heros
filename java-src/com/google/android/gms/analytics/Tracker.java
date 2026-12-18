package com.google.android.gms.analytics;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.zzau;
import com.google.android.gms.internal.measurement.zzaw;
import com.google.android.gms.internal.measurement.zzcn;
import com.google.android.gms.internal.measurement.zzdf;
import com.google.android.gms.internal.measurement.zzdg;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TapjoyConstants;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public class Tracker extends zzau {
    private boolean zzsx;
    private final Map<String, String> zzsy;
    private final Map<String, String> zzsz;
    private final zzcn zzta;
    private final zza zztb;
    private ExceptionReporter zztc;
    private zzdf zztd;

    Tracker(zzaw zzawVar, String str, zzcn zzcnVar) {
        super(zzawVar);
        this.zzsy = new HashMap();
        this.zzsz = new HashMap();
        if (str != null) {
            this.zzsy.put("&tid", str);
        }
        this.zzsy.put("useSecure", "1");
        this.zzsy.put("&a", Integer.toString(new Random().nextInt(Integer.MAX_VALUE) + 1));
        this.zzta = new zzcn("tracking", zzbx());
        this.zztb = new zza(zzawVar);
    }

    /* JADX INFO: loaded from: classes2.dex */
    class zza extends zzau implements GoogleAnalytics.zza {
        private boolean zztm;
        private int zztn;
        private long zzto;
        private boolean zztp;
        private long zztq;

        protected zza(zzaw zzawVar) {
            super(zzawVar);
            this.zzto = -1L;
        }

        @Override // com.google.android.gms.internal.measurement.zzau
        protected final void zzag() {
        }

        public final void setSessionTimeout(long j) {
            this.zzto = j;
            zzai();
        }

        public final void enableAutoActivityTracking(boolean z) {
            this.zztm = z;
            zzai();
        }

        public final synchronized boolean zzah() {
            boolean z;
            z = this.zztp;
            this.zztp = false;
            return z;
        }

        private final void zzai() {
            if (this.zzto >= 0 || this.zztm) {
                zzcb().zza(Tracker.this.zztb);
            } else {
                zzcb().zzb(Tracker.this.zztb);
            }
        }

        @Override // com.google.android.gms.analytics.GoogleAnalytics.zza
        public final void zzc(Activity activity) {
            String canonicalName;
            String stringExtra;
            if (this.zztn == 0) {
                if (zzbx().elapsedRealtime() >= this.zztq + Math.max(1000L, this.zzto)) {
                    this.zztp = true;
                }
            }
            this.zztn++;
            if (this.zztm) {
                Intent intent = activity.getIntent();
                if (intent != null) {
                    Tracker.this.setCampaignParamsOnNextHit(intent.getData());
                }
                HashMap map = new HashMap();
                map.put("&t", "screenview");
                Tracker tracker = Tracker.this;
                if (Tracker.this.zztd == null) {
                    canonicalName = activity.getClass().getCanonicalName();
                } else {
                    zzdf zzdfVar = Tracker.this.zztd;
                    String canonicalName2 = activity.getClass().getCanonicalName();
                    canonicalName = zzdfVar.zzaco.get(canonicalName2);
                    if (canonicalName == null) {
                        canonicalName = canonicalName2;
                    }
                }
                tracker.set("&cd", canonicalName);
                if (TextUtils.isEmpty((CharSequence) map.get("&dr"))) {
                    Preconditions.checkNotNull(activity);
                    Intent intent2 = activity.getIntent();
                    if (intent2 == null) {
                        stringExtra = null;
                    } else {
                        stringExtra = intent2.getStringExtra("android.intent.extra.REFERRER_NAME");
                        if (TextUtils.isEmpty(stringExtra)) {
                            stringExtra = null;
                        }
                    }
                    if (!TextUtils.isEmpty(stringExtra)) {
                        map.put("&dr", stringExtra);
                    }
                }
                Tracker.this.send(map);
            }
        }

        @Override // com.google.android.gms.analytics.GoogleAnalytics.zza
        public final void zzd(Activity activity) {
            this.zztn--;
            this.zztn = Math.max(0, this.zztn);
            if (this.zztn == 0) {
                this.zztq = zzbx().elapsedRealtime();
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzau
    protected final void zzag() {
        this.zztb.zzq();
        String strZzaj = zzce().zzaj();
        if (strZzaj != null) {
            set("&an", strZzaj);
        }
        String strZzak = zzce().zzak();
        if (strZzak != null) {
            set("&av", strZzak);
        }
    }

    final void zza(zzdf zzdfVar) {
        zzq("Loading Tracker config values");
        this.zztd = zzdfVar;
        if (this.zztd.zzaci != null) {
            String str = this.zztd.zzaci;
            set("&tid", str);
            zza("trackingId loaded", str);
        }
        if (this.zztd.zzacj >= 0.0d) {
            String string = Double.toString(this.zztd.zzacj);
            set("&sf", string);
            zza("Sample frequency loaded", string);
        }
        if (this.zztd.zzack >= 0) {
            int i = this.zztd.zzack;
            setSessionTimeout(i);
            zza("Session timeout loaded", Integer.valueOf(i));
        }
        if (this.zztd.zzacl != -1) {
            boolean z = this.zztd.zzacl == 1;
            enableAutoActivityTracking(z);
            zza("Auto activity tracking loaded", Boolean.valueOf(z));
        }
        if (this.zztd.zzacm != -1) {
            boolean z2 = this.zztd.zzacm == 1;
            if (z2) {
                set("&aip", "1");
            }
            zza("Anonymize ip loaded", Boolean.valueOf(z2));
        }
        enableExceptionReporting(this.zztd.zzacn == 1);
    }

    public void enableExceptionReporting(boolean z) {
        synchronized (this) {
            if ((this.zztc != null) != z) {
                if (z) {
                    this.zztc = new ExceptionReporter(this, Thread.getDefaultUncaughtExceptionHandler(), getContext());
                    Thread.setDefaultUncaughtExceptionHandler(this.zztc);
                    zzq("Uncaught exceptions will be reported to Google Analytics");
                } else {
                    Thread.setDefaultUncaughtExceptionHandler(this.zztc.zzp());
                    zzq("Uncaught exceptions will not be reported to Google Analytics");
                }
            }
        }
    }

    public void setSessionTimeout(long j) {
        this.zztb.setSessionTimeout(1000 * j);
    }

    public void enableAutoActivityTracking(boolean z) {
        this.zztb.enableAutoActivityTracking(z);
    }

    private static String zza(Map.Entry<String, String> entry) {
        String key = entry.getKey();
        if (!(key.startsWith(Constants.RequestParameters.AMPERSAND) && key.length() >= 2)) {
            return null;
        }
        return entry.getKey().substring(1);
    }

    private static void zza(Map<String, String> map, Map<String, String> map2) {
        Preconditions.checkNotNull(map2);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String strZza = zza(entry);
                if (strZza != null) {
                    map2.put(strZza, entry.getValue());
                }
            }
        }
    }

    public void send(Map<String, String> map) {
        long jCurrentTimeMillis = zzbx().currentTimeMillis();
        if (zzcb().getAppOptOut()) {
            zzr("AppOptOut is set to true. Not sending Google Analytics hit");
            return;
        }
        boolean zIsDryRunEnabled = zzcb().isDryRunEnabled();
        HashMap map2 = new HashMap();
        zza(this.zzsy, map2);
        zza(map, map2);
        boolean zZzb = zzdg.zzb(this.zzsy.get("useSecure"), true);
        Map<String, String> map3 = this.zzsz;
        Preconditions.checkNotNull(map2);
        if (map3 != null) {
            for (Map.Entry<String, String> entry : map3.entrySet()) {
                String strZza = zza(entry);
                if (strZza != null && !map2.containsKey(strZza)) {
                    map2.put(strZza, entry.getValue());
                }
            }
        }
        this.zzsz.clear();
        String str = map2.get("t");
        if (TextUtils.isEmpty(str)) {
            zzby().zza(map2, "Missing hit type parameter");
            return;
        }
        String str2 = map2.get("tid");
        if (TextUtils.isEmpty(str2)) {
            zzby().zza(map2, "Missing tracking id parameter");
            return;
        }
        boolean z = this.zzsx;
        synchronized (this) {
            if ("screenview".equalsIgnoreCase(str) || "pageview".equalsIgnoreCase(str) || "appview".equalsIgnoreCase(str) || TextUtils.isEmpty(str)) {
                int i = Integer.parseInt(this.zzsy.get("&a")) + 1;
                if (i >= Integer.MAX_VALUE) {
                    i = 1;
                }
                this.zzsy.put("&a", Integer.toString(i));
            }
        }
        zzca().zza(new zzp(this, map2, z, str, jCurrentTimeMillis, zIsDryRunEnabled, zZzb, str2));
    }

    public String get(String str) {
        zzcl();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.zzsy.containsKey(str)) {
            return this.zzsy.get(str);
        }
        if (str.equals("&ul")) {
            return zzdg.zza(Locale.getDefault());
        }
        if (str.equals("&cid")) {
            return zzcg().zzdr();
        }
        if (str.equals("&sr")) {
            return zzcj().zzel();
        }
        if (str.equals("&aid")) {
            return zzci().zzdf().zzal();
        }
        if (str.equals("&an")) {
            return zzci().zzdf().zzaj();
        }
        if (str.equals("&av")) {
            return zzci().zzdf().zzak();
        }
        if (str.equals("&aiid")) {
            return zzci().zzdf().zzam();
        }
        return null;
    }

    public void set(String str, String str2) {
        Preconditions.checkNotNull(str, "Key should be non-null");
        if (!TextUtils.isEmpty(str)) {
            this.zzsy.put(str, str2);
        }
    }

    public void setSampleRate(double d) {
        set("&sf", Double.toString(d));
    }

    public void setUseSecure(boolean z) {
        set("useSecure", zzdg.zzc(z));
    }

    public void setScreenName(String str) {
        set("&cd", str);
    }

    public void setLocation(String str) {
        set("&dl", str);
    }

    public void setReferrer(String str) {
        set("&dr", str);
    }

    public void setPage(String str) {
        set("&dp", str);
    }

    public void setHostname(String str) {
        set("&dh", str);
    }

    public void setTitle(String str) {
        set("&dt", str);
    }

    public void setLanguage(String str) {
        set("&ul", str);
    }

    public void setEncoding(String str) {
        set("&de", str);
    }

    public void setScreenColors(String str) {
        set("&sd", str);
    }

    public void setScreenResolution(int i, int i2) {
        if (i < 0 && i2 < 0) {
            zzt("Invalid width or height. The values should be non-negative.");
        } else {
            set("&sr", new StringBuilder(23).append(i).append("x").append(i2).toString());
        }
    }

    public void setViewportSize(String str) {
        set("&vp", str);
    }

    public void setClientId(String str) {
        set("&cid", str);
    }

    public void setAppName(String str) {
        set("&an", str);
    }

    public void setAppId(String str) {
        set("&aid", str);
    }

    public void setAppInstallerId(String str) {
        set("&aiid", str);
    }

    public void setAppVersion(String str) {
        set("&av", str);
    }

    public void setAnonymizeIp(boolean z) {
        set("&aip", zzdg.zzc(z));
    }

    public void setCampaignParamsOnNextHit(Uri uri) {
        if (uri != null && !uri.isOpaque()) {
            String queryParameter = uri.getQueryParameter(TapjoyConstants.TJC_REFERRER);
            if (!TextUtils.isEmpty(queryParameter)) {
                String strValueOf = String.valueOf(queryParameter);
                Uri uri2 = Uri.parse(strValueOf.length() != 0 ? "http://hostname/?".concat(strValueOf) : new String("http://hostname/?"));
                String queryParameter2 = uri2.getQueryParameter("utm_id");
                if (queryParameter2 != null) {
                    this.zzsz.put("&ci", queryParameter2);
                }
                String queryParameter3 = uri2.getQueryParameter("anid");
                if (queryParameter3 != null) {
                    this.zzsz.put("&anid", queryParameter3);
                }
                String queryParameter4 = uri2.getQueryParameter("utm_campaign");
                if (queryParameter4 != null) {
                    this.zzsz.put("&cn", queryParameter4);
                }
                String queryParameter5 = uri2.getQueryParameter("utm_content");
                if (queryParameter5 != null) {
                    this.zzsz.put("&cc", queryParameter5);
                }
                String queryParameter6 = uri2.getQueryParameter("utm_medium");
                if (queryParameter6 != null) {
                    this.zzsz.put("&cm", queryParameter6);
                }
                String queryParameter7 = uri2.getQueryParameter("utm_source");
                if (queryParameter7 != null) {
                    this.zzsz.put("&cs", queryParameter7);
                }
                String queryParameter8 = uri2.getQueryParameter("utm_term");
                if (queryParameter8 != null) {
                    this.zzsz.put("&ck", queryParameter8);
                }
                String queryParameter9 = uri2.getQueryParameter("dclid");
                if (queryParameter9 != null) {
                    this.zzsz.put("&dclid", queryParameter9);
                }
                String queryParameter10 = uri2.getQueryParameter("gclid");
                if (queryParameter10 != null) {
                    this.zzsz.put("&gclid", queryParameter10);
                }
                String queryParameter11 = uri2.getQueryParameter("aclid");
                if (queryParameter11 != null) {
                    this.zzsz.put("&aclid", queryParameter11);
                }
            }
        }
    }

    public void enableAdvertisingIdCollection(boolean z) {
        this.zzsx = z;
    }
}
