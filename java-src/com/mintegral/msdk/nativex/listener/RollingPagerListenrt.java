package com.mintegral.msdk.nativex.listener;

import android.content.Context;
import android.support.v4.view.ViewPager;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.out.Frame;
import com.mintegral.msdk.out.NativeListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RollingPagerListenrt implements ViewPager.OnPageChangeListener {
    private List<Frame> a;
    private com.mintegral.msdk.base.common.d.a b;
    private String c;
    private List<Integer> d = new ArrayList();
    private NativeListener.FilpListener e;

    public final void a(NativeListener.FilpListener filpListener) {
        this.e = filpListener;
    }

    public final void a(List<Frame> list, Context context, String str) {
        this.a = list;
        this.b = new com.mintegral.msdk.base.common.d.a(context, 2);
        this.c = str;
        this.d.clear();
        a(0);
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int i) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int i, float f, int i2) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        a(i);
    }

    public final void a(int i) {
        if (this.e != null) {
            this.e.filpEvent(i);
        }
        if (!this.d.contains(Integer.valueOf(i))) {
            this.d.add(Integer.valueOf(i));
            Frame frame = this.a.get(i);
            List<CampaignEx> campaigns = frame.getCampaigns();
            if (campaigns != null && !campaigns.isEmpty()) {
                CampaignEx campaignEx = campaigns.get(0);
                StringBuilder sb = new StringBuilder();
                for (int i2 = 0; i2 < campaigns.size(); i2++) {
                    campaignEx = campaigns.get(i2);
                    if (i2 == campaigns.size() - 1) {
                        sb.append(campaignEx.getId());
                    } else {
                        sb.append(campaignEx.getId() + ",");
                    }
                }
                HashMap map = new HashMap();
                map.put("rid", campaignEx.getRequestId());
                map.put("frame_id", new StringBuilder().append(i + 1).toString());
                map.put("template", Integer.valueOf(frame.getTemplate()));
                map.put("cids", sb.toString());
                map.put(MIntegralConstans.PROPERTIES_UNIT_ID, this.c);
                this.b.a("native_rollbc", com.mintegral.msdk.base.common.d.b.a("2000005", map), this.c, frame);
            }
        }
    }
}
