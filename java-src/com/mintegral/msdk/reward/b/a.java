package com.mintegral.msdk.reward.b;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.b.k;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.e;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.base.utils.s;
import com.mintegral.msdk.base.utils.t;
import com.mintegral.msdk.videocommon.download.j;
import com.mintegral.msdk.videocommon.listener.InterVideoOutListener;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: compiled from: RewardVideoController.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static String a;
    public static Map<String, d> b;
    private static String h;
    private static Map<String, Integer> x;
    private Context c;
    private int d;
    private int e;
    private int f;
    private com.mintegral.msdk.reward.a.c g;
    private com.mintegral.msdk.videocommon.e.c i;
    private String j;
    private Queue<Integer> k;
    private com.mintegral.msdk.videocommon.e.a l;
    private InterVideoOutListener m;
    private c n;
    private String o;
    private String p;
    private String q;
    private Queue<Integer> s;
    private Queue<Integer> t;
    private Queue<Integer> y;
    private String z;
    private int r = 0;
    private int v = 2;
    private boolean w = false;
    private i A = null;
    private Handler u = new Handler(Looper.getMainLooper()) { // from class: com.mintegral.msdk.reward.b.a.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            switch (message.what) {
                case 8:
                    if (a.this.c(true)) {
                        if (a.this.n != null) {
                            c.a(a.this.n, a.this.p);
                        }
                    } else if (a.this.n != null) {
                        c.b(a.this.n, "load timeout");
                    }
                    break;
                case 9:
                    if (a.this.m != null) {
                        Object obj = message.obj;
                        String string = "";
                        if (obj instanceof String) {
                            string = obj.toString();
                        }
                        a.this.m.onVideoLoadSuccess(string);
                    }
                    break;
                case 16:
                    if (a.this.m != null) {
                        Object obj2 = message.obj;
                        String string2 = "";
                        if (obj2 instanceof String) {
                            string2 = obj2.toString();
                        }
                        a.this.m.onVideoLoadFail(string2);
                    }
                    break;
            }
        }
    };

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/reward/b/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/reward/b/a;-><clinit>()V");
            safedk_a_clinit_da18c43c12bdc0ef8ace2790a3021fe8();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/reward/b/a;-><clinit>()V");
        }
    }

    static /* synthetic */ int f(a aVar) {
        aVar.r = 0;
        return 0;
    }

    static /* synthetic */ int g(a aVar) {
        int i = aVar.r;
        aVar.r = i + 1;
        return i;
    }

    static void safedk_a_clinit_da18c43c12bdc0ef8ace2790a3021fe8() {
        h = "RewardVideoController";
        x = new HashMap();
        b = new HashMap();
    }

    public final void a(boolean z) {
        this.w = z;
    }

    public final void a(int i) {
        this.v = i;
    }

    public static void a(String str, int i) {
        try {
            if (x != null && t.b(str)) {
                x.put(str, Integer.valueOf(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static int a(String str) {
        Integer num;
        try {
            if (t.b(str) && x != null && x.containsKey(str) && (num = x.get(str)) != null) {
                return num.intValue();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public static void insertExcludeId(String str, CampaignEx campaignEx) {
        if (!TextUtils.isEmpty(str) && campaignEx != null && com.mintegral.msdk.base.controller.a.d().i() != null) {
            k kVarA = k.a(i.a(com.mintegral.msdk.base.controller.a.d().i()));
            com.mintegral.msdk.base.entity.c cVar = new com.mintegral.msdk.base.entity.c();
            cVar.a(System.currentTimeMillis());
            cVar.b(str);
            cVar.a(campaignEx.getId());
            kVarA.a(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RewardVideoController.java */
    public static final class d implements com.mintegral.msdk.reward.a.d {
        private a a;
        private int b;

        /* synthetic */ d(a aVar, int i, byte b) {
            this(aVar, i);
        }

        private d(a aVar, int i) {
            this.a = aVar;
            this.b = i;
        }

        @Override // com.mintegral.msdk.reward.a.d
        public final void a() {
            try {
                if (this.a != null) {
                    this.a.b(this.b);
                    if (this.a.m != null) {
                        this.a.m.onAdShow();
                    }
                }
            } catch (Throwable th) {
                h.c(a.h, th.getMessage(), th);
            }
        }

        @Override // com.mintegral.msdk.reward.a.d
        public final void a(boolean z, com.mintegral.msdk.videocommon.b.c cVar) {
            try {
                if (this.a != null && this.a.m != null) {
                    if (cVar == null) {
                        cVar = com.mintegral.msdk.videocommon.b.c.a(this.a.q);
                    }
                    this.a.m.onAdClose(z, cVar.a(), cVar.b());
                    if (!this.a.w) {
                        this.a.b(false);
                    }
                    this.a = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.mintegral.msdk.reward.a.d
        public final void a(String str) {
            if (this.a != null) {
                if (this.a.m != null) {
                    this.a.m.onShowFail(str);
                }
                if (!this.a.w) {
                    this.a.b(false);
                }
            }
        }

        @Override // com.mintegral.msdk.reward.a.d
        public final void b(String str) {
            if (this.a != null && this.a.m != null) {
                this.a.m.onVideoAdClicked(str);
            }
        }
    }

    public final void a(InterVideoOutListener interVideoOutListener) {
        this.m = interVideoOutListener;
        this.n = new c(interVideoOutListener, this.u, (byte) 0);
    }

    public final void b(String str) {
        List<CampaignEx> listA;
        try {
            this.c = com.mintegral.msdk.base.controller.a.d().i();
            this.p = str;
            com.mintegral.msdk.videocommon.e.b.a();
            this.l = com.mintegral.msdk.videocommon.e.b.b();
            com.mintegral.msdk.reward.d.a.a(this.c, this.p);
            e.b();
            j.a().b();
            com.mintegral.msdk.videocommon.download.h.a().b();
            if (!TextUtils.isEmpty(this.p) && (listA = com.mintegral.msdk.videocommon.a.a.a().a(this.p, 1)) != null && listA.size() > 0) {
                com.mintegral.msdk.videocommon.download.c.getInstance().createUnitCache(this.c, this.p, listA, 3, null);
            }
            if (this.A == null) {
                this.A = i.a(com.mintegral.msdk.base.controller.a.d().i());
            }
        } catch (Throwable th) {
            h.c(h, th.getMessage(), th);
        }
    }

    public static void a() {
        e.a();
    }

    public final void b(final boolean z) {
        try {
            if (com.mintegral.msdk.system.a.a == null) {
                if (this.m != null && z) {
                    this.m.onVideoLoadFail("init error");
                    return;
                }
                return;
            }
            com.mintegral.msdk.videocommon.e.b.a();
            this.i = com.mintegral.msdk.videocommon.e.b.a(com.mintegral.msdk.base.controller.a.d().k(), this.p);
            if (this.i == null) {
                this.z = com.mintegral.msdk.base.controller.a.d().k();
                com.mintegral.msdk.videocommon.e.b.a();
                com.mintegral.msdk.videocommon.e.b.a(this.z, com.mintegral.msdk.base.controller.a.d().l(), this.p, new com.mintegral.msdk.videocommon.c.c() { // from class: com.mintegral.msdk.reward.b.a.2
                    @Override // com.mintegral.msdk.videocommon.c.c
                    public final void a() {
                        a.f(a.this);
                        a.this.b(z);
                    }

                    @Override // com.mintegral.msdk.videocommon.c.c
                    public final void a(String str) {
                        a.g(a.this);
                        if (a.this.r <= 1) {
                            a.this.b(z);
                            return;
                        }
                        if (z && a.this.u != null) {
                            Message messageObtain = Message.obtain();
                            messageObtain.obj = str;
                            messageObtain.what = 16;
                            a.this.u.sendMessage(messageObtain);
                        }
                    }
                });
                return;
            }
            this.k = this.i.I();
            this.y = this.i.J();
            if (d()) {
                try {
                    List<com.mintegral.msdk.videocommon.b.b> listH = this.i.H();
                    if (listH != null && listH.size() > 0) {
                        for (int i = 0; i < listH.size(); i++) {
                            s.a(this.c, this.j + "_" + listH.get(i).a(), 0);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (this.n != null) {
                if (this.n.b == 1 && this.m != null) {
                    if (z) {
                        this.m.onVideoLoadFail("current unit is loading");
                        this.n.b = 1;
                        return;
                    }
                    return;
                }
                if (z) {
                    this.n.b = 1;
                }
            }
            if (c(true) && this.n != null) {
                c.a(this.n, this.p);
                z = false;
            }
            if (z && e()) {
                if (this.n != null) {
                    c.b(this.n, "Play more than limit");
                }
                a(this.k, this.y, true, false);
                return;
            }
            a(this.k, this.y, true, z);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: compiled from: RewardVideoController.java */
    private static final class c {
        private WeakReference<InterVideoOutListener> a;
        private int b;
        private Handler c;

        /* synthetic */ c(InterVideoOutListener interVideoOutListener, Handler handler, byte b) {
            this(interVideoOutListener, handler);
        }

        private c(InterVideoOutListener interVideoOutListener, Handler handler) {
            this.b = 0;
            this.a = new WeakReference<>(interVideoOutListener);
            this.c = handler;
        }

        static /* synthetic */ void a(c cVar, String str) {
            if (cVar.a == null || cVar.a.get() == null || cVar.b != 1) {
                return;
            }
            cVar.b = 2;
            if (cVar.c == null) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.obj = str;
            messageObtain.what = 9;
            cVar.c.sendMessage(messageObtain);
        }

        static /* synthetic */ void b(c cVar, String str) {
            if (cVar.a == null || cVar.a.get() == null || cVar.b != 1) {
                return;
            }
            cVar.b = 2;
            if (cVar.c == null) {
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.obj = str;
            messageObtain.what = 16;
            cVar.c.sendMessage(messageObtain);
        }
    }

    private boolean d() {
        try {
            List<com.mintegral.msdk.videocommon.b.b> listH = this.i.H();
            Map<String, Integer> mapL = this.l.l();
            if (listH != null && listH.size() > 0) {
                for (int i = 0; i < listH.size(); i++) {
                    com.mintegral.msdk.videocommon.b.b bVar = listH.get(i);
                    int iIntValue = mapL.containsKey(new StringBuilder().append(bVar.a()).toString()) ? mapL.get(new StringBuilder().append(bVar.a()).toString()).intValue() : 0;
                    Object objB = s.b(this.c, this.j + "_" + bVar.a(), 0);
                    if ((objB != null ? ((Integer) objB).intValue() : 0) < iIntValue) {
                        return false;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            h.d(h, e.getMessage());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Queue<Integer> queue, Queue<Integer> queue2, boolean z, boolean z2) {
        int iIntValue;
        if (queue != null) {
            try {
                if (queue.size() > 0) {
                    int iIntValue2 = queue.poll().intValue();
                    if (queue2 == null || queue2.size() <= 0) {
                        iIntValue = 8;
                    } else {
                        iIntValue = queue2.poll().intValue();
                    }
                    if (z) {
                        com.mintegral.msdk.videocommon.e.b.a();
                        this.l = com.mintegral.msdk.videocommon.e.b.b();
                        Integer num = this.l.l().get(String.valueOf(iIntValue2));
                        Object objB = s.b(this.c, this.j + "_" + iIntValue2, 0);
                        int iIntValue3 = objB != null ? ((Integer) objB).intValue() : 0;
                        if (iIntValue3 >= num.intValue() && this.k.size() == 0) {
                            s.a(this.c, this.j + "_" + iIntValue2, 0);
                            b(z2);
                            return;
                        } else if (iIntValue3 >= num.intValue() && this.k.size() > 0) {
                            if (this.s == null) {
                                this.s = new LinkedList();
                            }
                            if (this.t == null) {
                                this.t = new LinkedList();
                            }
                            this.s.add(Integer.valueOf(iIntValue2));
                            this.t.add(Integer.valueOf(iIntValue));
                            a(this.k, this.y, true, z2);
                            return;
                        }
                    }
                    switch (iIntValue2) {
                        case 1:
                            try {
                                if (this.g == null || !this.p.equals(this.g.a())) {
                                    this.g = new com.mintegral.msdk.reward.a.c(this.c, this.p);
                                    this.g.a(this.w);
                                }
                                this.g.a(this.v);
                                this.g.b();
                                RunnableC0126a runnableC0126a = new RunnableC0126a(this.g, iIntValue2, z2);
                                b bVar = new b(this.g, z2);
                                bVar.a(runnableC0126a);
                                this.g.a(bVar);
                                this.u.postDelayed(runnableC0126a, iIntValue * 1000);
                                this.g.a(iIntValue2, iIntValue, z2);
                                return;
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        default:
                            a(queue, queue2, z, z2);
                            return;
                    }
                    e.printStackTrace();
                    if (this.n != null && z2) {
                        c.b(this.n, "can't show because unknow error");
                    }
                    h.d(h, e.getMessage());
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                if (this.n != null) {
                    c.b(this.n, "can't show because unknow error");
                }
                h.d(h, e2.getMessage());
                return;
            }
        }
        if (this.n != null && z2) {
            c.b(this.n, "no ads source");
        }
    }

    public final void b(int i) {
        try {
            com.mintegral.msdk.base.b.j jVarA = com.mintegral.msdk.base.b.j.a(this.A);
            if (jVarA != null) {
                jVarA.a(this.p);
            }
        } catch (Throwable th) {
            h.d(h, "can't find DailyPlayCapDao");
        }
        switch (i) {
            case 1:
                s.a(this.c, this.j + "_" + i, Integer.valueOf(this.f + 1));
                break;
        }
    }

    private void c(String str) {
        Map<String, Integer> mapL;
        try {
            if (this.i == null) {
                h.b(h, "unitSetting==null");
                if (this.m != null) {
                    this.m.onShowFail("can't show because load is failed");
                }
                if (!this.w) {
                    b(false);
                    return;
                }
                return;
            }
            Queue<Integer> queueI = this.i.I();
            while (queueI != null && queueI.size() > 0) {
                int iIntValue = queueI.poll().intValue();
                if (iIntValue == 1) {
                    com.mintegral.msdk.reward.a.c cVar = new com.mintegral.msdk.reward.a.c(this.c, this.p);
                    cVar.a(this.w);
                    int iIntValue2 = (this.l == null || (mapL = this.l.l()) == null || !mapL.containsKey("1")) ? 0 : mapL.get("1").intValue();
                    if (s.b(this.c, this.j + "_" + iIntValue, 0) != null) {
                        this.f = ((Integer) s.b(this.c, this.j + "_" + iIntValue, 0)).intValue();
                    }
                    h.b(h, "unitSettingMvApiCap:" + iIntValue2 + " mMvApiSpCap:" + this.f);
                    h.d(h, "controller 819");
                    if (cVar.c() && (this.f < iIntValue2 || iIntValue2 <= 0)) {
                        h.b(h, "invoke adapter show");
                        d dVar = new d(this, iIntValue, (byte) 0);
                        b.put(this.p, dVar);
                        cVar.a(dVar, str, this.o, this.v);
                        return;
                    }
                }
            }
            if (this.d != 0 || this.e != 0 || this.f != 0) {
                s.a(this.c, this.j + "_1", 0);
                c(str);
                return;
            }
            if (this.m != null) {
                this.m.onShowFail("can't show because load is failed");
            }
            if (!this.w) {
                b(false);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean c(boolean z) {
        boolean zC = false;
        try {
            if (!e()) {
                com.mintegral.msdk.reward.a.c cVar = new com.mintegral.msdk.reward.a.c(this.c, this.p);
                cVar.a(this.w);
                h.d(h, "controller 865");
                zC = cVar.c();
            }
            if (!zC && !z) {
                b(false);
            }
        } catch (Throwable th) {
            if (MIntegralConstans.DEBUG) {
                th.printStackTrace();
            }
        }
        return zC;
    }

    public final void a(String str, String str2) {
        try {
            this.q = str;
            this.o = str2;
            if (this.n != null && this.n.b == 1) {
                if (this.m != null) {
                    this.m.onShowFail("campaing is loading");
                    return;
                }
                return;
            }
            if (this.c == null) {
                if (this.m != null) {
                    this.m.onShowFail("context is null");
                    return;
                }
                return;
            }
            if (this.w && !l.b(this.c)) {
                if (this.m != null) {
                    this.m.onShowFail("network exception");
                    return;
                }
                return;
            }
            if (e()) {
                if (this.m != null) {
                    this.m.onShowFail("Play more than limit");
                }
                a(this.k, this.y, true, false);
                return;
            }
            if (TextUtils.isEmpty(this.o)) {
                this.o = com.mintegral.msdk.base.utils.c.k();
            }
            String str3 = new SimpleDateFormat("dd").format(new Date());
            String str4 = (String) s.b(this.c, "reward_date", "0");
            if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3) && !str4.equals(str3)) {
                s.a(this.c, "reward_date", str3);
                s.a(this.c, this.j + "_1", 0);
            }
            c(str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean e() {
        try {
            com.mintegral.msdk.base.b.j jVarA = com.mintegral.msdk.base.b.j.a(this.A);
            if (this.i == null) {
                com.mintegral.msdk.videocommon.e.b.a();
                this.i = com.mintegral.msdk.videocommon.e.b.a(com.mintegral.msdk.base.controller.a.d().k(), this.p);
            }
            int iC = this.i.c();
            if (jVarA == null || !jVarA.a(this.p, iC)) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            h.d(h, "cap check error");
            return false;
        }
    }

    public static void b() {
        try {
            if (b != null) {
                b.clear();
            }
            com.mintegral.msdk.base.common.net.a.b();
            com.mintegral.msdk.videocommon.a.b();
        } catch (Throwable th) {
            h.d(h, "destory failed");
        }
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.reward.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: RewardVideoController.java */
    public class RunnableC0126a implements Runnable {
        private com.mintegral.msdk.reward.a.a b;
        private int c;
        private boolean d;

        public RunnableC0126a(com.mintegral.msdk.reward.a.a aVar, int i, boolean z) {
            this.b = aVar;
            this.c = i;
            this.d = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            h.d(a.h, "adSource=" + this.c + " CommonCancelTimeTask mIsDevCall：" + this.d);
            a.this.a(a.this.k, a.this.y, true, this.d);
        }
    }

    /* JADX INFO: compiled from: RewardVideoController.java */
    public class b implements com.mintegral.msdk.reward.a.b {
        private com.mintegral.msdk.reward.a.a b;
        private boolean c;
        private Runnable d;

        public b(com.mintegral.msdk.reward.a.a aVar, boolean z) {
            this.b = aVar;
            this.c = z;
        }

        public final void a(Runnable runnable) {
            this.d = runnable;
        }

        @Override // com.mintegral.msdk.reward.a.b
        public final void b() {
            if (this.d != null) {
                h.d(a.h, "onCampaignLoadSuccess remove task ");
                a.this.u.removeCallbacks(this.d);
            }
        }

        @Override // com.mintegral.msdk.reward.a.b
        public final void a() {
            if (this.d != null) {
                h.d(a.h, "onVideoLoadSuccess remove task ");
                a.this.u.removeCallbacks(this.d);
            }
            if (a.this.n != null && this.c) {
                c.a(a.this.n, a.this.p);
            }
        }

        @Override // com.mintegral.msdk.reward.a.b
        public final void a(String str) {
            if (this.d != null) {
                h.d(a.h, "onVideoLoadFail remove task");
                a.this.u.removeCallbacks(this.d);
            }
            if (this.b != null) {
                this.b.a(null);
                this.b = null;
            }
            if (a.this.k == null || a.this.k.size() <= 0) {
                if (a.this.n != null && this.c) {
                    c.b(a.this.n, str);
                }
                a.this.a(a.this.s, a.this.t, false, this.c);
                return;
            }
            a.this.a(a.this.k, a.this.y, true, this.c);
        }
    }
}
