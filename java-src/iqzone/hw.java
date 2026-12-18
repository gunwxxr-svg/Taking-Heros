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

/* JADX INFO: compiled from: LogTimeoutGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class hw implements ho<Cif> {
    private static final Logger a = null;
    private static final DateFormat b = null;
    private static final DateFormat c = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hw;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hw;-><clinit>()V");
            safedk_hw_clinit_121eb5fc9504ff7436eb263770f67e01();
            startTimeStats.stopMeasure("Liqzone/hw;-><clinit>()V");
        }
    }

    public hw() {
        b.setTimeZone(TimeZone.getTimeZone("UTC"));
        c.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    static void safedk_hw_clinit_121eb5fc9504ff7436eb263770f67e01() {
        a = LoggerFactory.getLogger(hw.class);
        b = new SimpleDateFormat("yyyy-MM-dd");
        c = new SimpleDateFormat("HH:mm:ss");
    }

    @Override // iqzone.ho
    public d.b a(Cif job) {
        a.info("Starting timeout job");
        Date time = new Date(job.d());
        String eventData = b.format(time) + "T" + c.format(time) + "Z";
        List<d.a> ems = new ArrayList<>();
        d.a em1 = new d.a("PartnerAdSourceId", String.valueOf(job.e().c()));
        d.a em3 = new d.a("AdTypeId", String.valueOf(job.c()));
        d.a em4 = new d.a("AdTypePriorityList", nh.a(job.e().d(), ","));
        ems.add(em1);
        ems.add(em3);
        ems.add(em4);
        d.b event = new d.b(ems, job.f(), eventData, 19, job.b(), job.a());
        return event;
    }
}
