package com.soomla.traceback.i;

import com.soomla.traceback.EventExpander;
import com.soomla.traceback.SafeRunnable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class o {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Set<EventExpander> f1560 = new HashSet();

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private v f1561;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private j f1562;

    public o(v vVar, j jVar) {
        this.f1561 = vVar;
        this.f1562 = jVar;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1199(String str, JSONObject jSONObject) {
        this.f1561.m1344(str, jSONObject, (JSONObject) null, true);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m1200(final String str, final JSONObject jSONObject) {
        this.f1562.getConnectorHandler().post(new SafeRunnable() { // from class: com.soomla.traceback.i.o.3
            @Override // com.soomla.traceback.i.w
            public final void safeRun() throws Exception {
                Iterator it = new HashSet(o.this.f1560).iterator();
                while (it.hasNext()) {
                    JSONObject dataToExpand = ((EventExpander) it.next()).getDataToExpand(jSONObject);
                    if (dataToExpand != null) {
                        br.m1014(jSONObject, dataToExpand);
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(bb.f1173, jSONObject.remove(bb.f1173));
                jSONObject2.put(bb.f1189, jSONObject.remove(bb.f1189));
                o.m1195(o.this, str, jSONObject, jSONObject2);
            }
        });
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1197(String str, String str2, String str3, String str4) {
        this.f1561.m1335(str, str2, str3, str4, null, false);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1198(String str, String str2, String str3, String str4, JSONObject jSONObject, boolean z) {
        this.f1561.m1335(str, str2, str3, str4, jSONObject, z);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m1196(EventExpander eventExpander) {
        this.f1560.add(eventExpander);
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ void m1195(o oVar, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        oVar.f1561.m1344(str, jSONObject, jSONObject2, true);
    }
}
