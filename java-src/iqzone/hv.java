package iqzone;

import com.p002iqzone.p003postitial.CoreValues;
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

/* JADX INFO: compiled from: LogSuitableGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class hv implements ho<ie> {
    private static final Logger a = null;
    private static final DateFormat b = null;
    private static final DateFormat c = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hv;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hv;-><clinit>()V");
            safedk_hv_clinit_7f99019b37a74f80570c8fbee93e4038();
            startTimeStats.stopMeasure("Liqzone/hv;-><clinit>()V");
        }
    }

    static void safedk_hv_clinit_7f99019b37a74f80570c8fbee93e4038() {
        a = LoggerFactory.getLogger(hv.class);
        b = new SimpleDateFormat("yyyy-MM-dd");
        c = new SimpleDateFormat("HH:mm:ss");
    }

    public hv() {
        b.setTimeZone(TimeZone.getTimeZone("UTC"));
        c.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // iqzone.ho
    public d.b a(ie job) {
        a.info("Starting suitable job");
        Date time = new Date(job.b());
        String eventData = b.format(time) + "T" + c.format(time) + "Z";
        List<d.a> ems = new ArrayList<>();
        d.a em2 = new d.a("AdTriggeringEventId", String.valueOf(job.a()));
        d.a em4 = new d.a("AdTypePriorityList", nh.a(job.d(), ","));
        ems.add(em2);
        ems.add(em4);
        d.b event = new d.b(ems, job.c(), eventData, 28, CoreValues.getCV(), CoreValues.getPI());
        return event;
    }
}
