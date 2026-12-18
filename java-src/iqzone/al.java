package iqzone;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.p002iqzone.android.nativeads.BaseIQZoneNativeViewBinder;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import com.safedk.android.internal.partials.IQzonePackagemanagerBridge;
import com.safedk.android.internal.partials.IQzoneThreadBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import com.tapjoy.TapjoyConstants;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: IQzoneAndroidContext.java */
/* JADX INFO: loaded from: classes3.dex */
public class al implements fj {
    private static final Logger a = null;
    private static boolean f;
    private final af b;
    private final Context c;
    private final Set<fn> d;
    private final ExecutorService e;
    private BaseIQZoneNativeViewBinder g;
    private String h;
    private String i;
    private String j;
    private int[] k;
    private Boolean l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private final Map<String, String> s;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/al;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/al;-><clinit>()V");
            safedk_al_clinit_65dde71a8e317941dccecbefefc0bda6();
            startTimeStats.stopMeasure("Liqzone/al;-><clinit>()V");
        }
    }

    static void safedk_al_clinit_65dde71a8e317941dccecbefefc0bda6() {
        a = LoggerFactory.getLogger(al.class);
    }

    public al(Context context, ExecutorService threads, BaseIQZoneNativeViewBinder iqZoneNativeViewBinder) {
        this(context, threads);
        this.g = iqZoneNativeViewBinder;
    }

    public al(final Context context, ExecutorService threads) {
        this.b = new af(Looper.getMainLooper());
        this.d = Collections.synchronizedSet(new HashSet());
        this.k = null;
        this.s = new HashMap();
        this.s.put("AF", "AFG");
        this.s.put("AX", "ALA");
        this.s.put("AL", "ALB");
        this.s.put("DZ", "DZA");
        this.s.put("AS", "ASM");
        this.s.put("AD", "AND");
        this.s.put("AO", "AGO");
        this.s.put("AI", "AIA");
        this.s.put("AQ", "ATA");
        this.s.put("AG", "ATG");
        this.s.put("AR", "ARG");
        this.s.put("AM", "ARM");
        this.s.put("AW", "ABW");
        this.s.put("AU", "AUS");
        this.s.put("AT", "AUT");
        this.s.put("AZ", "AZE");
        this.s.put("BS", "BHS");
        this.s.put("BH", "BHR");
        this.s.put("BD", "BGD");
        this.s.put("BB", "BRB");
        this.s.put("BY", "BLR");
        this.s.put("BE", "BEL");
        this.s.put("BZ", "BLZ");
        this.s.put("BJ", "BEN");
        this.s.put("BM", "BMU");
        this.s.put("BT", "BTN");
        this.s.put("BO", "BOL");
        this.s.put("BQ", "BES");
        this.s.put("BA", "BIH");
        this.s.put("BW", "BWA");
        this.s.put("BV", "BVT");
        this.s.put("BR", "BRA");
        this.s.put("IO", "IOT");
        this.s.put("BN", "BRN");
        this.s.put("BG", "BGR");
        this.s.put("BF", "BFA");
        this.s.put("BI", "BDI");
        this.s.put("CV", "CPV");
        this.s.put("KH", "KHM");
        this.s.put("CM", "CMR");
        this.s.put("CA", "CAN");
        this.s.put("KY", "CYM");
        this.s.put("CF", "CAF");
        this.s.put("TD", "TCD");
        this.s.put("CL", "CHL");
        this.s.put("CN", "CHN");
        this.s.put("CX", "CXR");
        this.s.put("CC", "CCK");
        this.s.put("CO", "COL");
        this.s.put("KM", "COM");
        this.s.put("CG", "COG");
        this.s.put("CD", "COD");
        this.s.put("CK", "COK");
        this.s.put("CR", "CRI");
        this.s.put("CI", "CIV");
        this.s.put("HR", "HRV");
        this.s.put("CU", "CUB");
        this.s.put("CW", "CUW");
        this.s.put("CY", "CYP");
        this.s.put("CZ", "CZE");
        this.s.put("DK", "DNK");
        this.s.put("DJ", "DJI");
        this.s.put("DM", "DMA");
        this.s.put("DO", "DOM");
        this.s.put("EC", "ECU");
        this.s.put("EG", "EGY");
        this.s.put("SV", "SLV");
        this.s.put("GQ", "GNQ");
        this.s.put("ER", "ERI");
        this.s.put("EE", "EST");
        this.s.put("ET", "ETH");
        this.s.put("FK", "FLK");
        this.s.put("FO", "FRO");
        this.s.put("FJ", "FJI");
        this.s.put("FI", "FIN");
        this.s.put("FR", "FRA");
        this.s.put("GF", "GUF");
        this.s.put("PF", "PYF");
        this.s.put("TF", "ATF");
        this.s.put("GA", "GAB");
        this.s.put("GM", "GMB");
        this.s.put("GE", "GEO");
        this.s.put("DE", "DEU");
        this.s.put("GH", "GHA");
        this.s.put("GI", "GIB");
        this.s.put("GR", "GRC");
        this.s.put("GL", "GRL");
        this.s.put("GD", "GRD");
        this.s.put("GP", "GLP");
        this.s.put("GU", "GUM");
        this.s.put("GT", "GTM");
        this.s.put("GG", "GGY");
        this.s.put("GN", "GIN");
        this.s.put("GW", "GNB");
        this.s.put("GY", "GUY");
        this.s.put("HT", "HTI");
        this.s.put("HM", "HMD");
        this.s.put("VA", "VAT");
        this.s.put("HN", "HND");
        this.s.put("HK", "HKG");
        this.s.put("HU", "HUN");
        this.s.put(IronSourceConstants.INTERSTITIAL_EVENT_TYPE, "ISL");
        this.s.put("IN", "IND");
        this.s.put(SchemaSymbols.ATTVAL_ID, "IND");
        this.s.put("IR", "IRN");
        this.s.put("IQ", "IRQ");
        this.s.put("IE", "IRL");
        this.s.put("IM", "IMN");
        this.s.put("IL", "ISR");
        this.s.put("IT", "ITA");
        this.s.put("JM", "JAM");
        this.s.put("JP", "JPN");
        this.s.put("JE", "JEY");
        this.s.put("JO", "JOR");
        this.s.put("KZ", "KAZ");
        this.s.put("KE", "KEN");
        this.s.put("KI", "KIR");
        this.s.put("KP", "PRK");
        this.s.put("KR", "KOR");
        this.s.put("KW", "KWT");
        this.s.put("KG", "KGZ");
        this.s.put("LA", "LAO");
        this.s.put("LV", "LVA");
        this.s.put("LB", "LBN");
        this.s.put("LS", "LSO");
        this.s.put("LR", "LBR");
        this.s.put("LY", "LBY");
        this.s.put("LI", "LIE");
        this.s.put("LT", "LTU");
        this.s.put("LU", "LUX");
        this.s.put("MO", "MAC");
        this.s.put("MK", "MKD");
        this.s.put("MG", "MDG");
        this.s.put("MW", "MWI");
        this.s.put("MY", "MYS");
        this.s.put("MV", "MDV");
        this.s.put("ML", "MLI");
        this.s.put("MT", "MLT");
        this.s.put("MH", "MHL");
        this.s.put("MQ", "MTQ");
        this.s.put("MR", "MRT");
        this.s.put("MU", "MUS");
        this.s.put("YT", "MYT");
        this.s.put("MX", "MEX");
        this.s.put("FM", "FSM");
        this.s.put("MD", "MDA");
        this.s.put("MC", "MCO");
        this.s.put("MN", "MNG");
        this.s.put("ME", "MNE");
        this.s.put("MS", "MSR");
        this.s.put("MA", "MAR");
        this.s.put("MZ", "MOZ");
        this.s.put("MM", "MMR");
        this.s.put("NA", "NAM");
        this.s.put("NR", "NRU");
        this.s.put("NP", "NPL");
        this.s.put("NL", "NLD");
        this.s.put("NC", "NCL");
        this.s.put("NZ", "NZL");
        this.s.put("NI", "NIC");
        this.s.put("NE", "NER");
        this.s.put("NG", "NGA");
        this.s.put("NU", "NIU");
        this.s.put("NF", "NFK");
        this.s.put("MP", "MNP");
        this.s.put("NO", "NOR");
        this.s.put("OM", "OMN");
        this.s.put("PK", "PAK");
        this.s.put("PW", "PLW");
        this.s.put("PS", "PSE");
        this.s.put("PA", "PAN");
        this.s.put("PG", "PNG");
        this.s.put("PY", "PRY");
        this.s.put("PE", "PER");
        this.s.put("PH", "PHL");
        this.s.put("PN", "PCN");
        this.s.put("PL", "POL");
        this.s.put("PT", "PRT");
        this.s.put("PR", "PRI");
        this.s.put("QA", "QAT");
        this.s.put("RE", "REU");
        this.s.put("RO", "ROU");
        this.s.put("RU", "RUS");
        this.s.put("RW", "RWA");
        this.s.put("BL", "BLM");
        this.s.put("SH", "SHN");
        this.s.put("KN", "KNA");
        this.s.put("LC", "LCA");
        this.s.put("MF", "MAF");
        this.s.put("PM", "SPM");
        this.s.put("VC", "VCT");
        this.s.put("WS", "WSM");
        this.s.put("SM", "SMR");
        this.s.put("ST", "STP");
        this.s.put("SA", "SAU");
        this.s.put("SN", "SEN");
        this.s.put("RS", "SRB");
        this.s.put("SC", "SYC");
        this.s.put("SL", "SLE");
        this.s.put("SG", "SGP");
        this.s.put("SX", "SXM");
        this.s.put("SK", "SVK");
        this.s.put("SI", "SVN");
        this.s.put("SB", "SLB");
        this.s.put("SO", "SOM");
        this.s.put("ZA", "ZAF");
        this.s.put("GS", "SGS");
        this.s.put("SS", "SSD");
        this.s.put("ES", "ESP");
        this.s.put("LK", "LKA");
        this.s.put("SD", "SDN");
        this.s.put("SR", "SUR");
        this.s.put("SJ", "SJM");
        this.s.put("SZ", "SWZ");
        this.s.put("SE", "SWE");
        this.s.put("CH", "CHE");
        this.s.put("SY", "SYR");
        this.s.put("TW", "TWN");
        this.s.put("TJ", "TJK");
        this.s.put("TZ", "TZA");
        this.s.put("TH", "THA");
        this.s.put("TL", "TLS");
        this.s.put("TG", "TGO");
        this.s.put("TK", "TKL");
        this.s.put("TO", "TON");
        this.s.put("TT", "TTO");
        this.s.put("TN", "TUN");
        this.s.put("TR", "TUR");
        this.s.put("TM", "TKM");
        this.s.put("TC", "TCA");
        this.s.put("TV", "TUV");
        this.s.put("UG", "UGA");
        this.s.put("UA", "UKR");
        this.s.put("AE", "ARE");
        this.s.put("GB", "GBR");
        this.s.put(Values.COUNTRY, "USA");
        this.s.put("UM", "UMI");
        this.s.put("UY", "URY");
        this.s.put("UZ", "UZB");
        this.s.put("VU", "VUT");
        this.s.put("VE", "VEN");
        this.s.put("VN", "VNM");
        this.s.put("VG", "VGB");
        this.s.put("VI", "VIR");
        this.s.put("WF", "WLF");
        this.s.put("EH", "ESH");
        this.s.put("YE", "YEM");
        this.s.put("ZM", "ZMB");
        this.s.put("ZW", "ZWE");
        this.c = context.getApplicationContext();
        this.e = threads;
        this.b.post(new Runnable() { // from class: iqzone.al.1
            @Override // java.lang.Runnable
            public void run() {
                al.this.i = new WebView(context).getSettings().getUserAgentString();
            }
        });
        final BroadcastReceiver connectionStatusReceiver = new AnonymousClass2(this, threads);
        fl handler = a();
        handler.a(new Runnable() { // from class: iqzone.al.3
            @Override // java.lang.Runnable
            public void run() {
                if (!al.f) {
                    boolean unused = al.f = true;
                    context.registerReceiver(connectionStatusReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                }
            }
        });
    }

    /* JADX INFO: renamed from: iqzone.al$2, reason: invalid class name */
    /* JADX INFO: compiled from: IQzoneAndroidContext.java */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass2 extends BroadcastReceiver {
        final /* synthetic */ ExecutorService a;
        final /* synthetic */ al b;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass2(al this$0, ExecutorService executorService) {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/al$2;-><init>(Liqzone/al;Ljava/util/concurrent/ExecutorService;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(this$0, executorService, startTimeStats);
            startTimeStats.stopMeasure("Liqzone/al$2;-><init>(Liqzone/al;Ljava/util/concurrent/ExecutorService;)V");
        }

        public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
            com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
            return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context arg0, Intent intent) {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/al$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/al$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_al$2_onReceive_0a51eb364db2f35ee966bf88b38a7e02(arg0, intent);
                startTimeStats.stopMeasure("Liqzone/al$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass2(al p1, ExecutorService p2, StartTimeStats p3) {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/al$2;-><init>(Liqzone/al;Ljava/util/concurrent/ExecutorService;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/al$2;-><init>(Liqzone/al;Ljava/util/concurrent/ExecutorService;)V")) {
                this.b = p1;
                this.a = p2;
            } else {
                this.b = p1;
                this.a = p2;
            }
        }

        public void safedk_al$2_onReceive_0a51eb364db2f35ee966bf88b38a7e02(Context p0, Intent p1) {
            al.a.debug("TIMINGLOGS networkstatebroadcast onReceive");
            try {
                if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p1) != null) {
                    NetworkInfo ni = (NetworkInfo) safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p1).get("networkInfo");
                    if (ni != null && ni.getState() == NetworkInfo.State.CONNECTED) {
                        al.a.debug("connected leak");
                        al.a.debug("timinglogs networkListeners.size 0 = " + this.b.d.size());
                        IQzoneThreadBridge.executorExecute(this.a, new Runnable() { // from class: iqzone.al.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                hj.a(false);
                                al.a.debug("timinglogs networkListeners.size 1 = " + AnonymousClass2.this.b.d.size());
                                HashSet<fn> myListeners = new HashSet<>(AnonymousClass2.this.b.d);
                                al.a.debug("timinglogs networkListeners = " + AnonymousClass2.this.b.d);
                                for (fn listener : myListeners) {
                                    al.a.debug("timinglogs v = " + listener);
                                    listener.a(true);
                                }
                            }
                        });
                    } else {
                        HashSet<fn> myListeners = new HashSet<>(this.b.d);
                        for (fn listener : myListeners) {
                            listener.a(false);
                        }
                    }
                }
            } catch (Throwable t) {
                al.a.error(HttpFunctions.ERROR_PREFIX, t);
            }
        }
    }

    @Override // iqzone.fj
    public fl a() {
        return new fl() { // from class: iqzone.al.4
            @Override // iqzone.fl
            public void a(Runnable runnable) {
                al.this.b.post(runnable);
            }

            @Override // iqzone.fl
            public void a(Runnable runnable, long l) {
                al.this.b.postDelayed(runnable, l);
            }
        };
    }

    @Override // iqzone.fj
    public boolean b() {
        int res = this.c.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE");
        return res == 0;
    }

    @Override // iqzone.fj
    public void a(Runnable runnable, fl iQzoneHandler) {
        try {
            if (Looper.getMainLooper() == Looper.myLooper()) {
                try {
                    runnable.run();
                } catch (Throwable t) {
                    a.error(HttpFunctions.ERROR_PREFIX, t);
                }
            } else {
                iQzoneHandler.a(runnable);
            }
        } catch (Throwable t2) {
            a.error("ERROR running thread: ", t2);
        }
    }

    @Override // iqzone.fj
    public File c() {
        return Environment.getExternalStorageDirectory();
    }

    @Override // iqzone.fj
    public File d() {
        return this.c.getCacheDir();
    }

    @Override // iqzone.fj
    public fk a(File file) throws lp {
        Bitmap decoded = BitmapFactory.decodeFile(file.getAbsolutePath());
        return new ag(new BitmapDrawable(decoded));
    }

    @Override // iqzone.fj
    public File a(String s) {
        return this.c.getDir(s, 0);
    }

    @Override // iqzone.fj
    public fp e() {
        a.debug("createViewGroup");
        ViewGroup returnVal = new RelativeLayout(this.c);
        return new aj(this, returnVal);
    }

    @Override // iqzone.fj
    public boolean f() {
        ConnectivityManager cm = (ConnectivityManager) this.c.getSystemService("connectivity");
        NetworkInfo activeNetwork = IQzoneNetworkBridge.connectivityManagerGetActiveNetworkInfo(cm);
        return activeNetwork != null && IQzoneNetworkBridge.networkInfoIsConnectedOrConnecting(activeNetwork);
    }

    @Override // iqzone.fj
    public void a(fn iQzoneNetworkListener) {
        this.d.add(iQzoneNetworkListener);
    }

    @Override // iqzone.fj
    public void b(fn iQzoneNetworkListener) {
        this.d.remove(iQzoneNetworkListener);
    }

    @Override // iqzone.fj
    public String g() {
        if (this.h != null && !this.h.isEmpty()) {
            return this.h;
        }
        String id = "";
        am adInfo = null;
        try {
            try {
                adInfo = an.a(this.c);
            } catch (Throwable e) {
                a.error("ERROR: " + e.getMessage(), e);
            }
            id = adInfo != null ? adInfo.a() : "";
        } catch (Throwable t) {
            a.warn("error getting ad info", t);
        }
        this.h = id;
        return this.h;
    }

    @Override // iqzone.fj
    public String h() {
        return this.i == null ? "" : this.i;
    }

    @Override // iqzone.fj
    public String i() {
        if (this.j != null) {
            return this.j;
        }
        lv encoder = new lv();
        try {
            this.j = encoder.b(Build.MODEL);
        } catch (lp e1) {
            a.error("ERRORL:", (Throwable) e1);
            this.j = "unknown";
        }
        return this.j;
    }

    @Override // iqzone.fj
    public String j() {
        NetworkInfo.State mobile;
        NetworkInfo.State wifi;
        ConnectivityManager conMan = (ConnectivityManager) this.c.getSystemService("connectivity");
        NetworkInfo temp = IQzoneNetworkBridge.connectivityManagerGetNetworkInfo(conMan, 0);
        if (temp != null) {
            mobile = temp.getState();
        } else {
            mobile = null;
        }
        NetworkInfo temp2 = IQzoneNetworkBridge.connectivityManagerGetNetworkInfo(conMan, 1);
        if (temp2 != null) {
            wifi = temp2.getState();
        } else {
            wifi = null;
        }
        if (mobile == NetworkInfo.State.CONNECTED || mobile == NetworkInfo.State.CONNECTING) {
            return TapjoyConstants.TJC_CONNECTION_TYPE_MOBILE;
        }
        if (wifi == NetworkInfo.State.CONNECTED || wifi == NetworkInfo.State.CONNECTING) {
            return "wifi";
        }
        return "";
    }

    @Override // iqzone.fj
    public String k() {
        return Build.BRAND;
    }

    @Override // iqzone.fj
    public String l() {
        return Build.MANUFACTURER;
    }

    @Override // iqzone.fj
    public String m() {
        return Build.PRODUCT;
    }

    @Override // iqzone.fj
    public String n() {
        return Build.MODEL;
    }

    @Override // iqzone.fj
    public String o() {
        return Build.DEVICE;
    }

    @Override // iqzone.fj
    public String p() {
        String str;
        a.debug("getting network class");
        try {
            TelephonyManager mTelephonyManager = (TelephonyManager) this.c.getSystemService("phone");
            int networkType = mTelephonyManager.getNetworkType();
            switch (networkType) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                    a.debug("getting network class 2G");
                    str = "2G";
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                    a.debug("getting network class 3G");
                    str = "3G";
                    break;
                case 13:
                    a.debug("getting network class 4G");
                    str = "4G";
                    break;
                default:
                    a.debug("getting network class blank");
                    str = "";
                    break;
            }
            return str;
        } catch (Exception ignored) {
            a.debug("Exception ignored while getting network class: " + ignored);
            return "";
        }
    }

    @Override // iqzone.fj
    public int[] q() {
        if (this.k == null) {
            Display display = ((WindowManager) this.c.getSystemService("window")).getDefaultDisplay();
            int[] screenWandH = {-1, -1};
            try {
                Point screenSize = new Point();
                display.getSize(screenSize);
                screenWandH[0] = screenSize.x;
                screenWandH[1] = screenSize.y;
            } catch (NoSuchMethodError e) {
                screenWandH[0] = display.getWidth();
                screenWandH[1] = display.getHeight();
            }
            this.k = screenWandH;
        }
        return (int[]) this.k.clone();
    }

    @Override // iqzone.fj
    public int[] r() {
        if (this.k == null) {
            Display display = ((WindowManager) this.c.getSystemService("window")).getDefaultDisplay();
            int[] screenWandH = {-1, -1};
            try {
                Point screenSize = new Point();
                display.getSize(screenSize);
                screenWandH[0] = a(this.c.getResources(), screenSize.x);
                screenWandH[1] = a(this.c.getResources(), screenSize.y);
            } catch (NoSuchMethodError e) {
                screenWandH[0] = a(this.c.getResources(), display.getWidth());
                screenWandH[1] = a(this.c.getResources(), display.getHeight());
            }
            this.k = screenWandH;
        }
        return (int[]) this.k.clone();
    }

    private int a(Resources r, int px) {
        return (int) (px / r.getDisplayMetrics().density);
    }

    @Override // iqzone.fj
    public String s() {
        return "android";
    }

    @Override // iqzone.fj
    public String t() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    @Override // iqzone.fj
    public String u() {
        return Build.VERSION.RELEASE;
    }

    @Override // iqzone.fj
    public String v() {
        String density = "";
        try {
            density = String.valueOf(this.c.getResources().getDisplayMetrics().density);
        } catch (Exception ignored) {
            a.warn("ignoring this: ", (Throwable) ignored);
        }
        a.debug("getting density: " + density);
        return density;
    }

    private static int[] a(WindowManager windowManager) {
        Display display = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        display.getMetrics(displayMetrics);
        int[] returnVal = {displayMetrics.widthPixels, displayMetrics.heightPixels};
        if (Build.VERSION.SDK_INT >= 14 && Build.VERSION.SDK_INT < 17) {
            try {
                returnVal[0] = ((Integer) Display.class.getMethod("getRawWidth", new Class[0]).invoke(display, new Object[0])).intValue();
                returnVal[1] = ((Integer) Display.class.getMethod("getRawHeight", new Class[0]).invoke(display, new Object[0])).intValue();
            } catch (Exception ignored) {
                a.warn("ignoring this: ", (Throwable) ignored);
            }
        }
        if (Build.VERSION.SDK_INT >= 17) {
            try {
                Point realSize = new Point();
                Display.class.getMethod("getRealSize", Point.class).invoke(display, realSize);
                returnVal[0] = realSize.x;
                returnVal[1] = realSize.y;
            } catch (Exception ignored2) {
                a.warn("ignoring this: ", (Throwable) ignored2);
            }
        }
        return returnVal;
    }

    private static boolean b(WindowManager windowManager) {
        int[] dimensions = a(windowManager);
        DisplayMetrics dm = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(dm);
        double x = Math.pow(dimensions[0] / dm.xdpi, 2.0d);
        double y = Math.pow(dimensions[1] / dm.ydpi, 2.0d);
        double screenInches = Math.sqrt(x + y);
        boolean returnVal = screenInches >= 7.0d;
        a.debug("istablet = " + returnVal);
        return returnVal;
    }

    @Override // iqzone.fj
    public boolean w() {
        if (this.l != null) {
            return this.l.booleanValue();
        }
        boolean isTablet = b((WindowManager) this.c.getSystemService("window"));
        this.l = Boolean.valueOf(isTablet);
        return isTablet;
    }

    @Override // iqzone.fj
    public String x() {
        if (this.m != null) {
            return this.m;
        }
        String appVersion = "";
        try {
            PackageInfo pinfo = this.c.getPackageManager().getPackageInfo(z(), 0);
            appVersion = pinfo.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            a.error("ERROR from getAppVersionNumber(): ", (Throwable) e);
        }
        this.m = appVersion;
        return appVersion;
    }

    @Override // iqzone.fj
    public String y() {
        if (this.n != null) {
            return this.n;
        }
        String appBuild = "";
        try {
            PackageInfo pinfo = this.c.getPackageManager().getPackageInfo(z(), 0);
            appBuild = Integer.toString(pinfo.versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            a.error("ERROR from getAppBuildNumber(): ", (Throwable) e);
        }
        this.n = appBuild;
        return appBuild;
    }

    @Override // iqzone.fj
    public String z() {
        return this.c.getPackageName();
    }

    public Context A() {
        return this.c;
    }

    @Override // iqzone.fj
    public String B() {
        TelephonyManager manager = (TelephonyManager) this.c.getSystemService("phone");
        return manager.getNetworkOperatorName();
    }

    @Override // iqzone.fj
    public String C() {
        if (this.o != null) {
            return this.o;
        }
        this.o = Settings.Secure.getString(this.c.getContentResolver(), "android_id");
        return this.o;
    }

    @Override // iqzone.fj
    public String D() {
        if (this.p != null) {
            return this.p;
        }
        String imei = "";
        try {
            if (hd.a(this.c, "android.permission.READ_PHONE_STATE")) {
                TelephonyManager telephonyManager = (TelephonyManager) this.c.getSystemService("phone");
                imei = telephonyManager.getDeviceId();
            }
        } catch (Throwable e) {
            a.error("ERROR from getIMEI(): ", e);
        }
        this.p = imei;
        return imei;
    }

    @Override // iqzone.fj
    public String E() {
        if (this.q != null) {
            return this.q;
        }
        String appLanguage = "";
        try {
            Resources resources = this.c.getResources();
            appLanguage = resources.getConfiguration().locale.getLanguage();
        } catch (Exception e) {
            a.debug("Couldn't get App Name: " + e);
        }
        this.q = appLanguage;
        return appLanguage;
    }

    @Override // iqzone.fj
    public String F() {
        if (this.r != null) {
            return this.r;
        }
        String appName = "";
        try {
            Resources resources = this.c.getResources();
            appName = resources.getText(resources.getIdentifier("app_name", SchemaSymbols.ATTVAL_STRING, this.c.getPackageName())).toString();
        } catch (Exception e) {
            a.debug("Couldn't get App Name: " + e);
        }
        this.r = appName;
        return appName;
    }

    @Override // iqzone.fj
    public List<String> G() {
        try {
            PackageManager pm = this.c.getPackageManager();
            List<ApplicationInfo> packages = IQzonePackagemanagerBridge.packageManagerGetInstalledApplications(pm, 128);
            List<String> returnVals = new ArrayList<>();
            for (ApplicationInfo packageInfo : packages) {
                returnVals.add(packageInfo.packageName);
            }
            return returnVals;
        } catch (Throwable t) {
            a.error("ERROR", t);
            return new ArrayList();
        }
    }

    @Override // iqzone.fj
    public String H() {
        String code;
        HashMap<String, String> location = I();
        if (location.get("GPS_FOUND").equals("true")) {
            code = location.get("GPS_COUNTRY");
        } else {
            code = Locale.getDefault().getCountry();
        }
        if (this.s.containsKey(code.toUpperCase())) {
            return this.s.get(code.toUpperCase());
        }
        return "";
    }

    @Override // iqzone.fj
    public HashMap<String, String> I() {
        a.debug("getting location");
        HashMap<String, String> location = new HashMap<>();
        Location lastKnownLocation = null;
        try {
            LocationManager locationManager = (LocationManager) this.c.getSystemService(com.my.target.i.LOCATION);
            lastKnownLocation = locationManager.getLastKnownLocation("gps");
            if (lastKnownLocation != null) {
                location.put("GPS_FOUND", "true");
                location.put("GPS_LAT", String.valueOf(lastKnownLocation.getLatitude()));
                location.put("GPS_LONG", String.valueOf(lastKnownLocation.getLongitude()));
                location.put("GPS_COUNTRY", a(this.c, lastKnownLocation.getLatitude(), lastKnownLocation.getLongitude()));
            }
        } catch (Throwable t) {
            a.error("ERROR from getLocation(): ", t);
        }
        if (lastKnownLocation == null) {
            location.put("GPS_FOUND", "false");
            location.put("GPS_LAT", "0");
            location.put("GPS_LONG", "0");
            location.put("GPS_COUNTRY", "");
        }
        a.debug("returning location");
        return location;
    }

    public static String a(Context context, double latitude, double longitude) {
        Geocoder geocoder = new Geocoder(context, Locale.getDefault());
        try {
            List<Address> addresses = geocoder.getFromLocation(latitude, longitude, 1);
            if (addresses != null && !addresses.isEmpty()) {
                return addresses.get(0).getCountryCode();
            }
            return "";
        } catch (IOException e) {
            return "";
        }
    }

    @Override // iqzone.fj
    public gq a(fj iQzoneContext, Map<String, String> map, gr renderEngineListener) throws gv {
        return new dz(this.c, this, map, renderEngineListener, this.e);
    }

    @Override // iqzone.fj
    public gq b(fj iQzoneContext, Map<String, String> map, gr renderEngineListener) throws gv {
        return new dy(this.c, iQzoneContext, map, renderEngineListener, this.e);
    }

    @Override // iqzone.fj
    public gq c(fj iQzoneContext, Map<String, String> map, gr renderEngineListener) throws gv {
        return new ea(this.c, iQzoneContext, map, renderEngineListener, this.e);
    }

    @Override // iqzone.fj
    public gq d(fj iQzoneContext, Map<String, String> map, gr renderEngineListener) throws gv {
        return new dx(this.c, iQzoneContext, map, renderEngineListener, this.e);
    }

    @Override // iqzone.fj
    public gq e(fj iQzoneContext, Map<String, String> map, gr renderEngineListener) throws gv {
        return new du(this.c, iQzoneContext, map, renderEngineListener, this.e);
    }

    @Override // iqzone.fj
    public String J() {
        return "";
    }

    @Override // iqzone.fj
    public gq f(fj iQzoneContext, Map<String, String> map, gr renderEngineListener) throws gv {
        return new dr(this.c, iQzoneContext, map, renderEngineListener, this.e);
    }

    @Override // iqzone.fj
    public void a(fj iQzoneContext, Map<String, String> map, gr renderEngineListener, kw<Void, gk> callback) throws gv {
        new he(this.c, iQzoneContext, map, renderEngineListener, this.e, callback);
    }

    @Override // iqzone.fj
    public u a(int adProvider, x postitialControlObject, ExecutorService executorService) {
        u ceVar;
        try {
            a.debug("Creating module " + adProvider);
            switch (adProvider) {
                case 4:
                    ceVar = new cm(this, postitialControlObject, executorService);
                    break;
                case 11:
                    ceVar = new bt(this, postitialControlObject, executorService);
                    break;
                case 13:
                    a.debug("getRefreshable case = MoPubAdModule");
                    ceVar = new ce(this, postitialControlObject, executorService, this.g);
                    break;
                case 69:
                    ceVar = new dl(this, postitialControlObject, executorService);
                    break;
                case 101:
                    ceVar = new ap(this, postitialControlObject, executorService);
                    break;
                case 102:
                    ceVar = new au(this, postitialControlObject, executorService);
                    break;
                case 256:
                    a.debug("getRefreshable case = AppMonetAdModule");
                    ceVar = new bo(this, postitialControlObject, executorService);
                    break;
                case 257:
                    ceVar = new de(this, postitialControlObject, executorService);
                    break;
                case 264:
                    ceVar = new cu(this, postitialControlObject, executorService);
                    break;
                case 267:
                    ceVar = new bk(this, postitialControlObject, executorService);
                    break;
                case 268:
                    ceVar = new bf(this, postitialControlObject, executorService);
                    break;
                case 271:
                    a.debug("getRefreshable case = AppLovinAdModule");
                    ceVar = new az(this, postitialControlObject, executorService);
                    break;
                case 272:
                    a.debug("getRefreshable case = IronSourceAdModule");
                    ceVar = new bz(this, postitialControlObject, executorService);
                    break;
                case 273:
                    a.debug("getRefreshable case = UnityAdModule");
                    ceVar = new cz(this, postitialControlObject, executorService);
                    break;
                default:
                    ceVar = null;
                    break;
            }
            return ceVar;
        } catch (Throwable t) {
            a.error("ERROR", t);
            return null;
        }
    }
}
