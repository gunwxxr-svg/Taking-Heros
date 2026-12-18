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

/* JADX INFO: compiled from: LogRetrievedGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class hu implements ho<id> {
    private static final Logger a = null;
    private static final DateFormat b = null;
    private static final DateFormat c = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hu;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hu;-><clinit>()V");
            safedk_hu_clinit_f425c38b2e3662827bca55149babde6e();
            startTimeStats.stopMeasure("Liqzone/hu;-><clinit>()V");
        }
    }

    static void safedk_hu_clinit_f425c38b2e3662827bca55149babde6e() {
        a = LoggerFactory.getLogger(hu.class);
        b = new SimpleDateFormat("yyyy-MM-dd");
        c = new SimpleDateFormat("HH:mm:ss");
    }

    public hu() {
        b.setTimeZone(TimeZone.getTimeZone("UTC"));
        c.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // iqzone.ho
    public d.b a(id job) {
        a.info("Starting retrieved job");
        Date time = new Date(job.e());
        String eventData = b.format(time) + "T" + c.format(time) + "Z";
        new ArrayList();
        List<d.a> ems = new ArrayList<>();
        d.a em1 = new d.a("PartnerAdSourceId", String.valueOf(job.f().c()));
        ems.add(em1);
        d.a em3 = new d.a("AdTypeId", String.valueOf(job.d()));
        ems.add(em3);
        d.a em4 = new d.a("AdSourceId", String.valueOf(job.a()));
        ems.add(em4);
        d.a em5 = new d.a("AdTypePriorityList", nh.a(job.f().d(), ","));
        ems.add(em5);
        d.b event = new d.b(ems, job.g(), eventData, 20, job.c(), job.b());
        return event;
    }
}
