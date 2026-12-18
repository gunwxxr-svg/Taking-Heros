package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: TerminationTypeListMarshaller.java */
/* JADX INFO: loaded from: classes4.dex */
public class hn implements lt<String, List<fq>> {
    private static final Logger a = null;
    private final ip b = new ip();

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/hn;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/hn;-><clinit>()V");
            safedk_hn_clinit_f3cd64d91fca391c84fcad9ef918839e();
            startTimeStats.stopMeasure("Liqzone/hn;-><clinit>()V");
        }
    }

    static void safedk_hn_clinit_f3cd64d91fca391c84fcad9ef918839e() {
        a = LoggerFactory.getLogger(hn.class);
    }

    @Override // iqzone.lt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<fq> b(String old) throws lp {
        int groupID;
        int groupWeight;
        List<fq> returnVals = new ArrayList<>();
        try {
            nm topOb = new nm(old);
            nk listOfEntries = topOb.d("types");
            for (int entryIndex = 0; entryIndex < listOfEntries.a(); entryIndex++) {
                nm jsonEntry = listOfEntries.d(entryIndex);
                String partnerAdSourceAccountId = jsonEntry.g("partnerAdSourceAccountId");
                nk priorityItems = jsonEntry.d("adTypePriority");
                List<Integer> priority = new ArrayList<>();
                for (int priorityItemIndex = 0; priorityItemIndex < priorityItems.a(); priorityItemIndex++) {
                    int priorityItem = priorityItems.b(priorityItemIndex);
                    priority.add(Integer.valueOf(priorityItem));
                }
                int firstPercentage = jsonEntry.c("firstPercentage");
                int subsequentPercentage = jsonEntry.c("subsequentPercentage");
                int partnerAdSourceId = jsonEntry.c("partnerAdSourceId");
                int priorityIndex = jsonEntry.c("priority");
                int refreshInterval = jsonEntry.c("refreshInterval");
                int sourceTypeID = jsonEntry.c("sourceTypeID");
                boolean kitkatRMEnable = jsonEntry.b("kitkatRMEnable");
                int triggerID = jsonEntry.c("triggerID");
                if (jsonEntry.h("groupID")) {
                    groupID = jsonEntry.c("groupID");
                } else {
                    groupID = 1;
                }
                if (jsonEntry.h("groupWeight")) {
                    groupWeight = jsonEntry.c("groupWeight");
                } else {
                    groupWeight = 1;
                }
                returnVals.add(new fq(sourceTypeID, partnerAdSourceId, partnerAdSourceAccountId, priorityIndex, refreshInterval, priority, triggerID, firstPercentage, subsequentPercentage, kitkatRMEnable, groupID, groupWeight));
            }
            return returnVals;
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }

    @Override // iqzone.lt
    public String a(List<fq> newVal) throws lp {
        try {
            nm nmVar = new nm();
            nk nkVar = new nk();
            for (fq entry : newVal) {
                nm jsonEntry = new nm();
                jsonEntry.a("partnerAdSourceAccountId", entry.e());
                nk priorityItems = new nk();
                Iterator<Integer> it = entry.d().iterator();
                while (it.hasNext()) {
                    int priorityItem = it.next().intValue();
                    priorityItems.g(priorityItem);
                }
                jsonEntry.a("adTypePriority", priorityItems);
                jsonEntry.a("firstPercentage", entry.h());
                jsonEntry.a("subsequentPercentage", entry.i());
                jsonEntry.a("partnerAdSourceId", entry.c());
                jsonEntry.a("priority", entry.f());
                jsonEntry.a("refreshInterval", entry.g());
                jsonEntry.a("sourceTypeID", entry.b());
                jsonEntry.a("kitkatRMEnable", entry.l());
                jsonEntry.a("triggerID", entry.a());
                jsonEntry.a("groupID", entry.j());
                jsonEntry.a("groupWeight", entry.k());
                nkVar.a(jsonEntry);
            }
            nmVar.a("types", nkVar);
            return nmVar.toString();
        } catch (nl e) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e);
            throw new lp("Failed to convert");
        }
    }
}
