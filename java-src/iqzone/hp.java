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

/* JADX INFO: compiled from: LogClickedGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class hp implements ho<hz> {
    private static final Logger a = null;
    private static final DateFormat b = null;
    private static final DateFormat c = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hp;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hp;-><clinit>()V");
            safedk_hp_clinit_db5d3ff2bb87deddf084ed7fa910dbd1();
            startTimeStats.stopMeasure("Liqzone/hp;-><clinit>()V");
        }
    }

    public hp() {
        b.setTimeZone(TimeZone.getTimeZone("UTC"));
        c.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    static void safedk_hp_clinit_db5d3ff2bb87deddf084ed7fa910dbd1() {
        a = LoggerFactory.getLogger(hp.class);
        b = new SimpleDateFormat("yyyy-MM-dd");
        c = new SimpleDateFormat("HH:mm:ss");
    }

    @Override // iqzone.ho
    public d.b a(hz job) {
        a.info("Starting clicked job");
        Date time = new Date(job.e());
        String eventData = b.format(time) + "T" + c.format(time) + "Z";
        List<d.a> ems = new ArrayList<>();
        d.a em1 = new d.a("PartnerAdSourceId", String.valueOf(job.f().c()));
        d.a em2 = new d.a("AdTriggeringEventId", String.valueOf(job.c()));
        d.a em3 = new d.a("AdTypeId", String.valueOf(job.d()));
        d.a em4 = new d.a("AdTypePriorityList", nh.a(job.f().d(), ","));
        ems.add(em1);
        ems.add(em2);
        ems.add(em3);
        ems.add(em4);
        d.b event = new d.b(ems, job.g(), eventData, 29, job.b(), job.a());
        return event;
    }
}
