package com.mintegral.msdk.rover;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.mintegral.msdk.base.common.net.l;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.s;
import java.util.ArrayList;

/* JADX INFO: compiled from: RoverController.java */
/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static b d;
    Context a;
    long b = 259200000;
    private Handler c = new Handler() { // from class: com.mintegral.msdk.rover.b.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            b.a(b.this);
        }
    };

    private b() {
    }

    public final void a(Context context) {
        this.a = context;
    }

    public static b a() {
        if (d == null) {
            synchronized (b.class) {
                if (d == null) {
                    d = new b();
                }
            }
        }
        return d;
    }

    public final void b() {
        if (this.a == null) {
            com.mintegral.msdk.base.utils.h.d("RoverController", "Context is null");
            return;
        }
        if (!c()) {
            return;
        }
        Object objB = s.b(this.a, a.f, 0L);
        long jLongValue = objB instanceof Long ? ((Long) objB).longValue() : 1L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iW = a.e;
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB != null && aVarB.W() > 0) {
            iW = (int) aVarB.W();
        }
        if (jCurrentTimeMillis - jLongValue > ((long) iW) && jLongValue != 1) {
            this.c.sendEmptyMessageDelayed(0, 30000L);
        }
    }

    private boolean c() {
        boolean z = false;
        if (this.a != null) {
            try {
                long j = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).lastUpdateTime;
                long jCurrentTimeMillis = System.currentTimeMillis();
                z = jCurrentTimeMillis - j > this.b;
                com.mintegral.msdk.base.utils.h.a("", "currentTime=" + jCurrentTimeMillis + ",lastUpdateTime:" + j);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return z;
    }

    static /* synthetic */ void a(b bVar) {
        s.a(bVar.a, a.f, Long.valueOf(System.currentTimeMillis()));
        new g(bVar.a, (byte) 0).a(a.a, new l(), new h() { // from class: com.mintegral.msdk.rover.b.2
            @Override // com.mintegral.msdk.rover.h
            public final void a(RoverCampaignUnit roverCampaignUnit) {
                ArrayList<CampaignEx> arrayList = roverCampaignUnit.ads;
                if (arrayList != null) {
                    for (CampaignEx campaignEx : arrayList) {
                        if (campaignEx != null) {
                            new c(campaignEx, b.this.a);
                        }
                    }
                }
            }
        });
    }
}
