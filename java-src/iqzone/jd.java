package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.mintegral.msdk.base.utils.CommonMD5;
import com.p002iqzone.p003postitial.loader.LoadedAd;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ExecutorService;
import org.codehaus.jackson.util.MinimalPrettyPrinter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: PriorityAdLoaderEngine.java */
/* JADX INFO: loaded from: classes3.dex */
public class jd {
    private static final Logger a = null;
    private static boolean b;
    private static boolean c;
    private final Random d = new Random(System.currentTimeMillis());
    private final fj e;
    private final iy f;
    private final hm.a g;
    private final iv h;
    private final mt<fq, u> i;
    private final Map<String, String> j;
    private final ExecutorService k;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/jd;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/jd;-><clinit>()V");
            safedk_jd_clinit_cc4f3afc6223c1fce326365018b90882();
            startTimeStats.stopMeasure("Liqzone/jd;-><clinit>()V");
        }
    }

    static void safedk_jd_clinit_cc4f3afc6223c1fce326365018b90882() {
        a = LoggerFactory.getLogger(jd.class);
    }

    public jd(fj context, iy adLoaderListener, hm.a adClientStateMachine, iv adStatesMachine, mt<fq, u> moduleLoader, Map<String, String> metaData, ExecutorService bulkThreads) {
        this.k = bulkThreads;
        this.j = metaData;
        this.i = moduleLoader;
        this.h = adStatesMachine;
        this.e = context;
        this.f = adLoaderListener;
        this.g = adClientStateMachine;
    }

    public static void a(boolean consentAvailable, boolean gdprApplies) {
        b = consentAvailable;
        c = gdprApplies;
        try {
            bu.a(consentAvailable, gdprApplies);
        } catch (Throwable t) {
            a.error("ERROR", t);
        }
        try {
            aq.a(consentAvailable, gdprApplies);
        } catch (Throwable t2) {
            a.error("ERROR", t2);
        }
        try {
            df.a(consentAvailable, gdprApplies);
        } catch (Throwable t3) {
            a.error("ERROR", t3);
        }
        try {
            cn.a(consentAvailable, gdprApplies);
        } catch (Throwable t4) {
            a.error("ERROR", t4);
        }
        try {
            bg.a(consentAvailable, gdprApplies);
        } catch (Throwable t5) {
            a.error("ERROR", t5);
        }
        try {
            ba.a(consentAvailable, gdprApplies);
        } catch (Throwable t6) {
            a.error("ERROR", t6);
        }
        try {
            bl.a(consentAvailable, gdprApplies);
        } catch (Throwable t7) {
            a.error("ERROR", t7);
        }
        try {
            cf.a(consentAvailable, gdprApplies);
        } catch (Throwable t8) {
            a.error("ERROR", t8);
        }
        try {
            ca.a(consentAvailable, gdprApplies);
        } catch (Throwable t9) {
            a.error("ERROR", t9);
        }
    }

    public iw a() throws ix {
        String userAgent;
        String mikesUserAgent;
        String modelEncoded;
        synchronized (jd.class) {
            ew assetsRunnable = new ew(this.e, new mx<String>() { // from class: iqzone.jd.1
                @Override // iqzone.mz
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public String b() throws lp {
                    return jd.this.g.a();
                }
            });
            assetsRunnable.a();
        }
        List<fq> priority = this.g.g();
        if (priority.size() == 0) {
            throw new ix("priority size 0");
        }
        nf stopWatch = new nf();
        stopWatch.a();
        if (!hk.a(hj.b())) {
            hj.a(false);
        }
        a.debug("TIMINGLOGS getpublicip: " + stopWatch.c());
        String idFinal = this.e.g();
        Map<String, String> systemParams = new HashMap<>();
        try {
            for (Map.Entry<String, String> entry : this.j.entrySet()) {
                systemParams.put("USER_DATA_" + entry.getKey(), entry.getValue());
            }
            systemParams.put("DEVICE_IP_ADDRESS", hj.b());
            systemParams.put("DEVICE_IP_ADDRESS_SECONDARY", hj.b());
            systemParams.put("SCREEN_WIDTH", this.e.q()[0] != -1 ? Integer.toString(this.e.q()[0]) : "");
            systemParams.put("SCREEN_HEIGHT", this.e.q()[1] != -1 ? Integer.toString(this.e.q()[1]) : "");
            systemParams.put("SCREEN_WIDTH_DP", this.e.r()[0] != -1 ? Integer.toString(this.e.r()[0]) : "");
            systemParams.put("SCREEN_HEIGHT_DP", this.e.r()[1] != -1 ? Integer.toString(this.e.r()[1]) : "");
            systemParams.put("DEVICE_DENSITY", this.e.v());
            systemParams.put("COUNTRY_THREE_DIGIT", this.e.H());
            systemParams.put("GDPR_CONSENT_AVAILABLE", String.valueOf(b));
            systemParams.put("GDPR_APPLIES", String.valueOf(c));
            Map<String, String> location = this.e.I();
            systemParams.put("GPS_FOUND", location.get("GPS_FOUND"));
            systemParams.put("GPS_LAT", location.get("GPS_LAT"));
            systemParams.put("GPS_LONG", location.get("GPS_LONG"));
            if (location.get("GPS_COUNTRY").trim().equals("")) {
                systemParams.put("COUNTRY", Locale.getDefault().getCountry());
            } else {
                systemParams.put("COUNTRY", location.get("GPS_COUNTRY"));
            }
            systemParams.put("LOCALE_COUNTRY", Locale.getDefault().getCountry());
            String networkType = this.e.j();
            systemParams.put("NETWORK_CONNECTION", networkType);
            systemParams.put("NETWORK_TYPE", networkType.equalsIgnoreCase("wifi") ? "2" : "3");
            systemParams.put("CARRIER", this.e.B());
            systemParams.put("MAX_DL_SPEED", this.e.p());
            systemParams.put("APPLICATION_NAME", this.e.F());
            systemParams.put("UNHASHED_APPLE_IDFA_OR_GOOGLE_ADID", idFinal);
            systemParams.put("GOOGLE_ID", idFinal);
            systemParams.put("LOCALE", Locale.getDefault().toString());
            String timeZoneOffsetString = "";
            String timeZoneDisplayNameString = "";
            try {
                TimeZone timeZone = TimeZone.getDefault();
                int timeZoneOffsetInt = timeZone.getOffset(System.currentTimeMillis());
                timeZoneOffsetString = String.valueOf(timeZoneOffsetInt);
                timeZoneDisplayNameString = timeZone.getDisplayName(false, 0) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + timeZone.getID();
            } catch (Exception e) {
                e.printStackTrace();
            }
            systemParams.put("TIMEZONE", timeZoneOffsetString);
            systemParams.put("TIMEZONE_DISPLAYNAME", timeZoneDisplayNameString);
            systemParams.put("LANGUAGE", Locale.getDefault().getLanguage());
            systemParams.put("APP_LANGUAGE", this.e.E());
            systemParams.put("APP_VERSION_NUMBER", this.e.x());
            systemParams.put("APP_BUILD_NUMBER", this.e.y());
            systemParams.put("DEVICE_MAKE", this.e.k());
            systemParams.put("DEVICE_MANUFACTURER", this.e.l());
            systemParams.put("DEVICE_PRODUCT", this.e.m());
            systemParams.put("DEVICE_MODEL", this.e.n());
            systemParams.put("DEVICE", this.e.o());
            systemParams.put("DEVICE_OS", this.e.s());
            systemParams.put("DEVICE_OSV", this.e.t());
            systemParams.put("DEVICE_OSV_NAME", this.e.u());
            systemParams.put("DEVICE_TYPE", this.e.w() ? "tablet" : "phone");
            systemParams.put("PACKAGE_NAME", this.e.z());
            systemParams.put("IOS_IDA", idFinal);
            systemParams.put("IOS_IDV", this.e.J());
            Random rnd = new Random();
            String cacheBuster = Integer.toString(rnd.nextInt(1000000) + 100);
            systemParams.put("CACHEBUSTER", cacheBuster);
            String android_id = this.e.C();
            systemParams.put("ANDROID_ID", android_id);
            try {
                try {
                    systemParams.put("ANDROID_ID_SHA1", b(android_id));
                } catch (UnsupportedEncodingException e1) {
                    a.error("ERROR: ", (Throwable) e1);
                }
            } catch (NoSuchAlgorithmException e2) {
                a.error("ERROR: ", (Throwable) e2);
            }
            try {
                try {
                    systemParams.put("ANDROID_ID_MD5", a(android_id));
                } catch (UnsupportedEncodingException e3) {
                    a.error("ERROR: ", (Throwable) e3);
                }
            } catch (NoSuchAlgorithmException e4) {
                a.error("ERROR: ", (Throwable) e4);
            }
            String userAgentNotEncoded = "";
            lv encoder = new lv();
            lw mikesEncoder = new lw();
            try {
                userAgentNotEncoded = this.e.h();
                if (userAgentNotEncoded == null) {
                    userAgentNotEncoded = "";
                }
                userAgent = encoder.b(userAgentNotEncoded);
                mikesUserAgent = mikesEncoder.b(userAgentNotEncoded);
                a.debug("USERAGENT = " + userAgent);
                modelEncoded = encoder.b(this.e.i());
            } catch (lp e5) {
                a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e5);
                userAgent = "";
                mikesUserAgent = "";
                modelEncoded = "";
            }
            systemParams.put("DEVICE_MODEL_ENCODED", modelEncoded);
            systemParams.put("ENCODED_USER_AGENT", userAgent);
            systemParams.put("ENCODED_USER_AGENT_ALT", mikesUserAgent);
            systemParams.put("USER_AGENT", userAgentNotEncoded);
            Map<Integer, Set<fq>> groups = new HashMap<>();
            for (fq terminationType : priority) {
                a.debug("determining group " + terminationType.j() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + terminationType.k());
                if (a(terminationType)) {
                    a.debug("skipping " + terminationType.e());
                    return new je();
                }
                Set<fq> currentGroup = groups.get(Integer.valueOf(terminationType.j()));
                if (currentGroup == null) {
                    currentGroup = new HashSet<>();
                    groups.put(Integer.valueOf(terminationType.j()), currentGroup);
                }
                currentGroup.add(terminationType);
            }
            List<Integer> groupIDs = new ArrayList<>(groups.keySet());
            Collections.sort(groupIDs);
            for (Integer groupID : groupIDs) {
                Set<fq> types = groups.get(groupID);
                Map<fq, ja> runningLoads = new HashMap<>();
                ExecutorService currentGroupThreads = new lc(this.k);
                nf timer = new nf();
                timer.a();
                try {
                    for (fq type : types) {
                        runningLoads.put(type, new ja(this.e, type, this.i, systemParams, currentGroupThreads));
                    }
                    while (true) {
                        try {
                            Thread.sleep(10L);
                            int heaviestStillRunning = Integer.MIN_VALUE;
                            boolean allNoAd = true;
                            fq heaviest = null;
                            for (fq type2 : types) {
                                ja running = runningLoads.get(type2);
                                iw loaded = running.a();
                                if (!allNoAd || loaded == null || !(loaded instanceof jc)) {
                                    allNoAd = false;
                                }
                                if (loaded == null && type2.k() > heaviestStillRunning) {
                                    heaviestStillRunning = type2.k();
                                } else if (loaded != null && !(loaded instanceof jc) && (heaviest == null || heaviest.k() < type2.k())) {
                                    heaviest = type2;
                                }
                            }
                            if (allNoAd) {
                                break;
                            }
                            if (heaviest != null && heaviest.k() >= heaviestStillRunning) {
                                iw iwVarA = runningLoads.get(heaviest).a();
                                for (ja runningLoad : runningLoads.values()) {
                                    runningLoad.b();
                                }
                                return iwVarA;
                            }
                        } catch (InterruptedException e6) {
                            a.warn("Interrupted, thread probably shut down", (Throwable) e6);
                            jc jcVar = new jc();
                            for (ja runningLoad2 : runningLoads.values()) {
                                runningLoad2.b();
                            }
                            return jcVar;
                        }
                    }
                    for (ja runningLoad3 : runningLoads.values()) {
                        runningLoad3.b();
                    }
                } catch (Throwable th) {
                    for (ja runningLoad4 : runningLoads.values()) {
                        runningLoad4.b();
                    }
                    throw th;
                }
            }
            return new jc();
        } catch (Throwable t) {
            a.error("ERROR", t);
            throw t;
        }
    }

    public static iw a(aa refreshable, Integer adTypePriority, fq terminationType, List<Integer> pendingTypes, Map<String, String> systemParams) {
        try {
            ad refreshed = refreshable.a(gy.a(adTypePriority.intValue()), new HashMap(systemParams));
            if (refreshed instanceof ab) {
                return new LoadedAd((ab) refreshed, terminationType, adTypePriority.intValue());
            }
        } catch (Throwable t) {
            t.printStackTrace();
            a.debug("UNCAUGHT EXCEPTION " + t.getMessage(), t);
        }
        if (pendingTypes.size() > 0) {
            Integer newType = pendingTypes.remove(0);
            return a(refreshable, newType, terminationType, pendingTypes, new HashMap(systemParams));
        }
        return new jc();
    }

    private synchronized boolean a(fq priorityString) {
        int chance;
        boolean chanceMet;
        boolean z = true;
        synchronized (this) {
            iv.a possibility = this.h.a(priorityString);
            if (possibility == iv.a.a) {
                chance = priorityString.h();
            } else {
                chance = priorityString.i();
            }
            if (chance == 0) {
                chanceMet = false;
            } else if (chance == 100) {
                chanceMet = true;
            } else {
                int randomNumber = this.d.nextInt(99) + 1;
                chanceMet = randomNumber <= chance;
            }
            if (chanceMet) {
                z = false;
            } else {
                this.h.b(priorityString);
            }
        }
        return z;
    }

    private static String a(byte[] data) {
        StringBuilder buf = new StringBuilder();
        for (byte b2 : data) {
            int halfbyte = (b2 >>> 4) & 15;
            int two_halfs = 0;
            while (true) {
                buf.append((halfbyte < 0 || halfbyte > 9) ? (char) ((halfbyte - 10) + 97) : (char) (halfbyte + 48));
                halfbyte = b2 & 15;
                int two_halfs2 = two_halfs + 1;
                if (two_halfs >= 1) {
                    break;
                }
                two_halfs = two_halfs2;
            }
        }
        return buf.toString();
    }

    private static String a(String md5) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest md = MessageDigest.getInstance(CommonMD5.TAG);
        byte[] array = md.digest(md5.getBytes("UTF-8"));
        StringBuffer sb = new StringBuffer();
        for (byte b2 : array) {
            sb.append(Integer.toHexString((b2 & 255) | 256).substring(1, 3));
        }
        return sb.toString();
    }

    private static String b(String text) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        MessageDigest md = MessageDigest.getInstance("SHA-1");
        md.update(text.getBytes("iso-8859-1"), 0, text.length());
        byte[] sha1hash = md.digest();
        return a(sha1hash);
    }
}
