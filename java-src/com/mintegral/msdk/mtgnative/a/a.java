package com.mintegral.msdk.mtgnative.a;

import android.text.TextUtils;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: APICache.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends b<String, List<Campaign>> {
    private com.mintegral.msdk.base.b.f a = com.mintegral.msdk.base.b.f.a(i.a(com.mintegral.msdk.base.controller.a.d().i()));
    private int b;

    @Override // com.mintegral.msdk.mtgnative.a.b
    public final /* synthetic */ List<Campaign> a(String str, int i) {
        String str2 = str;
        List<CampaignEx> listA = this.a.a(str2, i, 2, this.b);
        if (listA == null) {
            return null;
        }
        if (a(listA, 2)) {
            this.a.a(str2, 2, this.b);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listA);
        return arrayList;
    }

    @Override // com.mintegral.msdk.mtgnative.a.b
    public final /* synthetic */ void a(String str, List<Campaign> list) {
        String str2 = str;
        List<Campaign> list2 = list;
        if (TextUtils.isEmpty(str2) || list2 == null || list2.size() <= 0) {
            return;
        }
        this.a.a(str2, 1, this.b);
        this.a.a(str2, 2, this.b);
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 >= list2.size()) {
                return;
            }
            CampaignEx campaignEx = (CampaignEx) list2.get(i2);
            campaignEx.setCacheLevel(1);
            this.a.a(campaignEx, str2, 1);
            i = i2 + 1;
        }
    }

    @Override // com.mintegral.msdk.mtgnative.a.b
    public final /* synthetic */ List<Campaign> b(String str, int i) {
        ArrayList arrayList;
        String str2 = str;
        List<CampaignEx> listA = this.a.a(str2, i, 1, this.b);
        if (listA == null) {
            return null;
        }
        if (!a(listA, 1)) {
            arrayList = new ArrayList();
            arrayList.addAll(listA);
        } else {
            int i2 = 0;
            while (true) {
                int i3 = i2;
                if (i3 >= listA.size()) {
                    break;
                }
                CampaignEx campaignEx = listA.get(i3);
                campaignEx.setCacheLevel(2);
                this.a.a(campaignEx, str2, 1);
                i2 = i3 + 1;
            }
            arrayList = null;
        }
        return arrayList;
    }

    public a(int i) {
        this.b = i;
    }

    private static boolean a(List<CampaignEx> list, int i) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long timestamp = list.get(0).getTimestamp();
        long jAe = 0;
        switch (i) {
            case 1:
                jAe = a();
                break;
            case 2:
                com.mintegral.msdk.b.b.a();
                com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                if (aVarB == null) {
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b();
                }
                jAe = aVarB.ae() * 1000;
                break;
        }
        return jCurrentTimeMillis - timestamp > jAe;
    }

    @Override // com.mintegral.msdk.mtgnative.a.b
    public final void a(String str, Campaign campaign) {
        if (campaign != null && !TextUtils.isEmpty(str)) {
            try {
                CampaignEx campaignEx = (CampaignEx) campaign;
                if (this.a.a(campaignEx.getId(), campaignEx.getTab(), str, campaignEx.getCacheLevel(), campaignEx.getType())) {
                    this.a.a(campaignEx.getId(), str, campaignEx.getCacheLevel(), this.b);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.mintegral.msdk.mtgnative.a.b
    public final void a(String str) {
    }
}
