package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: LogImpressionGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class hs implements ho<ib> {
    private static final Logger a = null;
    private static final DateFormat b = null;
    private static final DateFormat c = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hs;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hs;-><clinit>()V");
            safedk_hs_clinit_593e7717e2357913383840ecb186f5ed();
            startTimeStats.stopMeasure("Liqzone/hs;-><clinit>()V");
        }
    }

    public hs() {
        b.setTimeZone(TimeZone.getTimeZone("UTC"));
        c.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    static void safedk_hs_clinit_593e7717e2357913383840ecb186f5ed() {
        a = LoggerFactory.getLogger(hs.class);
        b = new SimpleDateFormat("yyyy-MM-dd");
        c = new SimpleDateFormat("HH:mm:ss");
    }

    /* JADX INFO: renamed from: iqzone.hs$1, reason: invalid class name */
    /* JADX INFO: compiled from: LogImpressionGenerator.java */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a = null;

        static {
            com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hs$1;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.IQzone")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.IQzone", "Liqzone/hs$1;-><clinit>()V");
                safedk_hs$1_clinit_5af91e6f1fb935dcd4a96fde320b4820();
                startTimeStats.stopMeasure("Liqzone/hs$1;-><clinit>()V");
            }
        }

        static void safedk_hs$1_clinit_5af91e6f1fb935dcd4a96fde320b4820() {
            a = new int[fi.values().length];
            try {
                a[fi.b.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[fi.a.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    public static int a(fi launchType) {
        switch (AnonymousClass1.a[launchType.ordinal()]) {
        }
        return 2;
    }

    @Override // iqzone.ho
    public d.b a(ib job) {
        a.info("logevent Starting impression job");
        Date time = new Date(job.f());
        String eventData = b.format(time) + "T" + c.format(time) + "Z";
        List<d.a> ems = new ArrayList<>();
        d.a em1 = new d.a("PartnerAdSourceId", String.valueOf(job.g().c()));
        ems.add(em1);
        d.a em2 = new d.a("AdTriggeringEventId", String.valueOf(job.d()));
        ems.add(em2);
        d.a em3 = new d.a("AdTypeId", String.valueOf(job.e()));
        ems.add(em3);
        d.a em4 = new d.a("AdSourceId", String.valueOf(job.a()));
        ems.add(em4);
        d.a em5 = new d.a("AdTypePriorityList", nh.a(job.g().d(), ","));
        ems.add(em5);
        d.b event = new d.b(ems, job.h(), eventData, 18, job.c(), job.b());
        a.info("logevent made impression event " + event);
        return event;
    }
}
