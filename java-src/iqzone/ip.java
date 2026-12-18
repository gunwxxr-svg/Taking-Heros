package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: TerminationTypeMarshaller.java */
/* JADX INFO: loaded from: classes3.dex */
public class ip implements lt<String, fq> {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ip;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ip;-><clinit>()V");
            safedk_ip_clinit_97429b1324392167f6bafe3b5fa940ca();
            startTimeStats.stopMeasure("Liqzone/ip;-><clinit>()V");
        }
    }

    static void safedk_ip_clinit_97429b1324392167f6bafe3b5fa940ca() {
        a = LoggerFactory.getLogger(ip.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public fq b(String old) throws lp {
        int groupID;
        int groupWeight;
        int firstPercentage;
        int subsequentPercentage;
        try {
            nm topOb = new nm(old);
            int sourceTypeID = topOb.c("sourceTypeID");
            int partnerAdSourceId = topOb.c("partnerAdSourceId");
            String partnerAdSourceAccountId = topOb.g("partnerAdSourceAccountId");
            int priority = topOb.c("priority");
            if (topOb.h("groupID")) {
                groupID = topOb.c("groupID");
            } else {
                groupID = 1;
            }
            if (topOb.h("groupWeight")) {
                groupWeight = topOb.c("groupWeight");
            } else {
                groupWeight = 1;
            }
            int refreshInterval = topOb.c("refreshInterval");
            String adTypePriorityString = topOb.g("adTypePriority");
            List<Integer> adTypePriority = new ArrayList<>();
            int triggerID = topOb.c("triggerID");
            if (topOb.h("firstPercentage")) {
                firstPercentage = topOb.c("firstPercentage");
            } else {
                firstPercentage = 100;
            }
            if (topOb.h("subsequentPercentage")) {
                subsequentPercentage = topOb.c("subsequentPercentage");
            } else {
                subsequentPercentage = 100;
            }
            boolean kitkatRMEnable = topOb.b("kitkatRMEnable");
            if (!adTypePriorityString.trim().equals("")) {
                String[] split = adTypePriorityString.split(",");
                for (String elem : split) {
                    try {
                        adTypePriority.add(Integer.valueOf(elem));
                    } catch (Exception e) {
                        a.error("Failed to parse " + elem, (Throwable) e);
                    }
                }
            }
            return new fq(sourceTypeID, partnerAdSourceId, partnerAdSourceAccountId, priority, refreshInterval, adTypePriority, triggerID, firstPercentage, subsequentPercentage, kitkatRMEnable, groupID, groupWeight);
        } catch (nl e2) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e2);
            throw new lp("Failed to convert", e2);
        }
    }

    @Override // iqzone.lt
    public String a(fq newVal) throws lp {
        nm topOb = new nm();
        try {
            topOb.a("sourceTypeID", newVal.b());
            topOb.a("partnerAdSourceId", newVal.c());
            topOb.a("partnerAdSourceAccountId", newVal.e());
            topOb.a("priority", newVal.f());
            topOb.a("refreshInterval", newVal.g());
            topOb.a("adTypePriority", nh.a(newVal.d(), ","));
            topOb.a("triggerID", newVal.a());
            topOb.a("firstPercentage", newVal.h());
            topOb.a("subsequentPercentage", newVal.i());
            topOb.a("kitkatRMEnable", newVal.l());
            topOb.a("groupID", newVal.j());
            topOb.a("groupWeight", newVal.k());
            return topOb.toString();
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to generate json", e);
        }
    }
}
