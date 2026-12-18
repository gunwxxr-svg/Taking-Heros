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

/* JADX INFO: compiled from: LogRequestedGenerator.java */
/* JADX INFO: loaded from: classes4.dex */
public class ht implements ho<ic> {
    private static final Logger a = null;
    private static DateFormat b;
    private static DateFormat c;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ht;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ht;-><clinit>()V");
            safedk_ht_clinit_cbf2480c57c75f04f30b92b72116d1e8();
            startTimeStats.stopMeasure("Liqzone/ht;-><clinit>()V");
        }
    }

    static void safedk_ht_clinit_cbf2480c57c75f04f30b92b72116d1e8() {
        a = LoggerFactory.getLogger(ht.class);
        b = new SimpleDateFormat("yyyy-MM-dd");
        c = new SimpleDateFormat("HH:mm:ss");
    }

    public ht() {
        b.setTimeZone(TimeZone.getTimeZone("UTC"));
        c.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // iqzone.ho
    public d.b a(ic job) {
        a.info("Starting requested job");
        Date time = new Date(job.b());
        String eventData = b.format(time) + "T" + c.format(time) + "Z";
        List<d.a> ems = new ArrayList<>();
        d.a em2 = new d.a("AdTriggeringEventId", String.valueOf(job.a()));
        ems.add(em2);
        d.b event = new d.b(ems, job.c(), eventData, 1, CoreValues.getCV(), CoreValues.getPI());
        return event;
    }
}
