package com.soomla.traceback.i;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LogUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1498;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static m f1499;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static long f1500;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f1501;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private List<q> f1502;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    boolean f1503 = false;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Context f1504;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m;-><clinit>()V");
            safedk_m_clinit_4a03cfd0103f2c59706e6ec31dfc4207();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m;-><clinit>()V");
        }
    }

    static void safedk_m_clinit_4a03cfd0103f2c59706e6ec31dfc4207() {
        f1498 = 0;
        f1501 = 1;
        f1500 = 101023455422684744L;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public abstract boolean mo1154();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public abstract Activity mo1156();

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public abstract void mo1157();

    m(Application application, Activity activity) {
        if (application != null) {
            this.f1504 = application.getApplicationContext();
        } else if (activity != null) {
            this.f1504 = activity.getApplicationContext();
        }
        this.f1502 = new ArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static m m1152(Application application, Activity activity) {
        int i;
        int i2 = f1501 + 89;
        f1498 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                int i3 = 12 / 0;
                switch (f1499 == null ? '=' : '5') {
                    case '5':
                        break;
                    default:
                        if (Build.VERSION.SDK_INT >= 14) {
                            f1499 = new d(application, activity);
                            i = f1498 + 43;
                            f1501 = i % 128;
                            if (i % 2 == 0) {
                            }
                        } else {
                            f1499 = new a(application, activity);
                            LogUtils.LogDebug(m1151("渵뗟㪍湦쒚ᜊ⯘㳱돂ْḏ䶱鱉묢⣧퍰մ∟ꇗ塙誂").intern(), m1151("븧湻ⷍ빳怘윷\uf041\ue709ꓰᄴ몥\ue932䰓悠㾊矎핧麗뚪ﳩ媚狨ぐ֘\ue3f3௯譫芯棖蔮Ȗ\u0b52\uf1e6ḇ鴠遒真靭").intern());
                            break;
                        }
                        break;
                }
                break;
            default:
                switch (f1499 == null ? (char) 3 : 'N') {
                    case 3:
                        if (Build.VERSION.SDK_INT >= 14) {
                            f1499 = new d(application, activity);
                            i = f1498 + 43;
                            f1501 = i % 128;
                            if (i % 2 == 0) {
                            }
                        } else {
                            f1499 = new a(application, activity);
                            LogUtils.LogDebug(m1151("渵뗟㪍湦쒚ᜊ⯘㳱돂ْḏ䶱鱉묢⣧퍰մ∟ꇗ塙誂").intern(), m1151("븧湻ⷍ빳怘윷\uf041\ue709ꓰᄴ몥\ue932䰓悠㾊矎핧麗뚪ﳩ媚狨ぐ֘\ue3f3௯譫芯棖蔮Ȗ\u0b52\uf1e6ḇ鴠遒真靭").intern());
                            break;
                        }
                        break;
                }
                break;
        }
        return f1499;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    protected final Context m1155() {
        int i = f1501 + 41;
        f1498 = i % 128;
        if (i % 2 != 0) {
        }
        Context context = this.f1504;
        int i2 = f1498 + 61;
        f1501 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 1:
                return context;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1158(q qVar) {
        int i = f1498 + 13;
        f1501 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                this.f1502.add(qVar);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                this.f1502.add(qVar);
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    protected final List<q> m1153() {
        ArrayList arrayList = new ArrayList(this.f1502);
        int i = f1498 + 55;
        f1501 = i % 128;
        if (i % 2 == 0) {
        }
        return arrayList;
    }

    static class a extends m {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private static int f1505;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static long f1506;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static int f1507;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m$a;-><clinit>()V");
                safedk_m$a_clinit_3bb1f6daa098da3722cd56154074d79a();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$a;-><clinit>()V");
            }
        }

        static void safedk_m$a_clinit_3bb1f6daa098da3722cd56154074d79a() {
            f1505 = 0;
            f1507 = 1;
            f1506 = 4618892329569096891L;
        }

        @Override // com.soomla.traceback.i.m
        /* JADX INFO: renamed from: ॱ */
        public final void mo1157() {
            int i = f1505 + 111;
            f1507 = i % 128;
            if (i % 2 == 0) {
            }
        }

        a(Application application, Activity activity) {
            super(application, activity);
        }

        @Override // com.soomla.traceback.i.m
        /* JADX INFO: renamed from: ˏ */
        public final Activity mo1156() {
            int i = f1507 + 61;
            f1505 = i % 128;
            if (i % 2 != 0) {
            }
            int i2 = f1505 + 31;
            f1507 = i2 % 128;
            if (i2 % 2 == 0) {
            }
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x0097 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x006b A[SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:7:0x002d, code lost:
        
            if (r0 == null) goto L8;
         */
        @Override // com.soomla.traceback.i.m
        /* JADX INFO: renamed from: ˋ */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean mo1154() {
            /*
                Method dump skipped, instruction units count: 210
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.m.a.mo1154():boolean");
        }

        /* JADX WARN: Switch 'out' block B:11:0x002c for B:14:0x0031 already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static String m1159(String str) {
            char[] charArray;
            switch (str != null ? (char) 1 : (char) 0) {
                case 0:
                    charArray = str;
                    break;
                default:
                    int i = f1507 + 77;
                    f1505 = i % 128;
                    if (i % 2 != 0) {
                    }
                    charArray = str.toCharArray();
                    int i2 = f1507 + 5;
                    f1505 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    break;
            }
            char[] cArrM1103 = e.m1103(f1506, charArray);
            int i3 = 4;
            while (true) {
                switch (i3 < cArrM1103.length ? 'V' : '$') {
                    case '$':
                        break;
                    default:
                        int i4 = f1507 + 97;
                        f1505 = i4 % 128;
                        if (i4 % 2 != 0) {
                        }
                        cArrM1103[i3] = (char) (((long) (cArrM1103[i3] ^ cArrM1103[i3 % 4])) ^ (((long) (i3 - 4)) * f1506));
                        i3++;
                        break;
                }
                return new String(cArrM1103, 4, cArrM1103.length - 4);
            }
        }
    }

    @TargetApi(14)
    static class d extends m implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
        private static int f1508;

        /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
        private static int f1509;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static char[] f1510;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static char f1511;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private WeakReference<Application> f1512;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private WeakReference<Activity> f1513;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private Map<Activity, Boolean> f1514;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m$d;-><clinit>()V");
                safedk_m$d_clinit_4232948331f05f70a14c75ae16aee7b9();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$d;-><clinit>()V");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        d(Application application, Activity activity) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;-><init>(Landroid/app/Application;Landroid/app/Activity;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(application, activity, startTimeStats);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$d;-><init>(Landroid/app/Application;Landroid/app/Activity;)V");
        }

        public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
        }

        static void safedk_m$d_clinit_4232948331f05f70a14c75ae16aee7b9() {
            f1509 = 0;
            f1508 = 1;
            f1510 = new char[]{'S', 'O', 'M', 'L', 'A', ' ', 'F', 'o', 'r', 'e', 'g', 'u', 'n', 'd', 'i', 'a', 'c', 't', 'v', 'y', 'f', 'E', 'j', 's', ':', 'm', '.', '3', 'p', 'l', 'U', 'P', 'x', 'b', 'k', 'T'};
            f1511 = (char) 6;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m$d;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_m$d_onActivityCreated_0512d7c8fb264a1bdf80aa01e3f45c8a(activity, bundle);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$d;->onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;->onActivityDestroyed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m$d;->onActivityDestroyed(Landroid/app/Activity;)V");
                safedk_m$d_onActivityDestroyed_abf0c82f56b4e40cfddbd5d1a29bdc02(activity);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$d;->onActivityDestroyed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;->onActivityPaused(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m$d;->onActivityPaused(Landroid/app/Activity;)V");
                safedk_m$d_onActivityPaused_a93c0fa90c67218ee85089d59062286b(activity);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$d;->onActivityPaused(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;->onActivityResumed(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m$d;->onActivityResumed(Landroid/app/Activity;)V");
                safedk_m$d_onActivityResumed_16997b2019d5541064368b57221dbf82(activity);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$d;->onActivityResumed(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m$d;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
                safedk_m$d_onActivitySaveInstanceState_90f5fd2b13b409989b8dc5116990f54b(activity, bundle);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$d;->onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;->onActivityStarted(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m$d;->onActivityStarted(Landroid/app/Activity;)V");
                safedk_m$d_onActivityStarted_05391e0fdf7b79d2f545964a98526ec1(activity);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$d;->onActivityStarted(Landroid/app/Activity;)V");
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;->onActivityStopped(Landroid/app/Activity;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/m$d;->onActivityStopped(Landroid/app/Activity;)V");
                safedk_m$d_onActivityStopped_fb1e4acd5191b76eaab7f94ea3388790(activity);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/m$d;->onActivityStopped(Landroid/app/Activity;)V");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private d(Application p1, Activity p2, StartTimeStats p3) {
            super(p1, p2);
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/m$d;-><init>(Landroid/app/Application;Landroid/app/Activity;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/traceback/i/m$d;-><init>(Landroid/app/Application;Landroid/app/Activity;)V")) {
                return;
            }
            super(p1, p2);
            this.f1514 = new WeakHashMap();
            this.f1512 = new WeakReference<>(p1);
            if (p2 != null) {
                this.f1513 = new WeakReference<>(p2);
                bq.m989(p2);
                synchronized (this) {
                    this.f1514.put(p2, Boolean.TRUE);
                }
                if (this == null) {
                    return;
                }
            }
            p1.registerActivityLifecycleCallbacks(this);
        }

        @Override // com.soomla.traceback.i.m
        /* JADX INFO: renamed from: ˏ */
        public final Activity mo1156() {
            Activity activity;
            Object[] objArr = null;
            switch (this.f1513 != null ? (char) 0 : (char) 1) {
                case 1:
                    return null;
                default:
                    int i = f1509 + 1;
                    f1508 = i % 128;
                    switch (i % 2 == 0 ? 'L' : (char) 31) {
                        case 'L':
                            activity = this.f1513.get();
                            int i2 = 6 / 0;
                            break;
                        default:
                            activity = this.f1513.get();
                            break;
                    }
                    int i3 = f1508 + 97;
                    f1509 = i3 % 128;
                    switch (i3 % 2 != 0 ? 'c' : (char) 26) {
                        case 'c':
                            int length = objArr.length;
                            return activity;
                        default:
                            return activity;
                    }
            }
        }

        @Override // com.soomla.traceback.i.m
        /* JADX INFO: renamed from: ˋ */
        public final synchronized boolean mo1154() {
            boolean z = false;
            synchronized (this) {
                switch (this.f1514.size() > 0 ? (char) 0 : (char) 1) {
                    case 1:
                        int i = f1509 + 7;
                        f1508 = i % 128;
                        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                            case 1:
                                Object obj = null;
                                super.hashCode();
                                break;
                        }
                        break;
                    default:
                        int i2 = f1508 + 109;
                        f1509 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                        z = true;
                        break;
                }
            }
            return z;
        }

        @Override // com.soomla.traceback.i.m
        /* JADX INFO: renamed from: ॱ */
        public final void mo1157() {
            switch (this.f1512 != null ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int i = f1508 + 87;
                    f1509 = i % 128;
                    if (i % 2 != 0) {
                    }
                    Application application = this.f1512.get();
                    if (application != null) {
                        int i2 = f1509 + 53;
                        f1508 = i2 % 128;
                        if (i2 % 2 == 0) {
                        }
                        application.unregisterActivityLifecycleCallbacks(this);
                    }
                    break;
            }
            int i3 = f1509 + 111;
            f1508 = i3 % 128;
            switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    Object[] objArr = null;
                    int length = objArr.length;
                    break;
            }
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private void m1161(Activity activity, String str, Bundle bundle) {
            LogUtils.LogDebug(m1160("\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\t\b\u0006\u0011Â", 17, (byte) 94).intern(), new StringBuilder().append(m1160("\u0003\u0006\r\u000e\u000f\r\u000b\u0004\u0010\u0011\f\u000f\u0014\f\r\u0017\u0003\u000b\u0015\u0006\r\f\u007f", 23, (byte) 95).intern()).append(str).append(m1160("\u0002\u0017\b\t;", 5, (byte) 27).intern()).append(activity).toString());
            try {
                Intent intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0 = safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(new Intent(str), bb.f1223, new JSONObject().put(bb.f1171, activity.getClass().getName()).toString()), new StringBuilder().append(bb.f1157).append(0).toString(), bt.m1052(activity, str));
                if (bundle != null) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0, new StringBuilder().append(bb.f1157).append(1).toString(), bt.m1052(bundle, str));
                    int i = f1509 + 113;
                    f1508 = i % 128;
                    if (i % 2 == 0) {
                    }
                }
                ax.m872(m1155()).m876(intentSafedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0);
            } catch (JSONException e) {
                LogUtils.LogError(m1160("\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\t\b\u0006\u0011Â", 17, (byte) 94).intern(), new StringBuilder().append(m1160("\u0014\t\t\b\u000b\u0002\u000e\n\u000f\u0015\f\u000f\u0010\u0006\u0004\u0017\u0013\u000b\u0012\u001eq", 21, (byte) 81).intern()).append(e.getLocalizedMessage()).toString());
            }
        }

        public void safedk_m$d_onActivityCreated_0512d7c8fb264a1bdf80aa01e3f45c8a(Activity p0, Bundle p1) {
            synchronized (m.class) {
                if (this.f1513 == null) {
                    this.f1513 = new WeakReference<>(p0);
                    bq.m989(p0);
                    m.class.notifyAll();
                }
            }
            m1161(p0, bb.f1200, p1);
        }

        public void safedk_m$d_onActivityStarted_05391e0fdf7b79d2f545964a98526ec1(Activity p0) {
            if (this.f1513 == null) {
                this.f1513 = new WeakReference<>(p0);
                bq.m989(p0);
            }
            synchronized (this) {
                this.f1514.put(p0, Boolean.TRUE);
            }
            m1161(p0, bb.f1185, null);
            if (!p0.getLocalClassName().equals(m1160("\r\n\u001a\u001b\u0006\u0011\u000f\f\u0015\u0019\u000e\u0019\u001d\u0018\r\u0015\n\t\u0018 \r\u000f\r\u0017#\u0019\r\u0015\n\t \u0007\b\u001f\u0016\u0001\u0011\f\f\u0014\u000f\f\u00ad", 43, (byte) 52).intern())) {
                synchronized (this) {
                    if (this.f1514.size() != 1 || this.f1503) {
                        LogUtils.LogDebug(m1160("\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\t\b\u0006\u0011Â", 17, (byte) 94).intern(), m1160("\u001d\u0017\u0011\u001a#\u000b\u0013\b\t\n\u000b\t\b\u0006\r\u000e", 16, (byte) 14).intern());
                    } else {
                        ax.m872(m1155()).m876(new Intent(bb.f1204));
                        Iterator<q> it = m1153().iterator();
                        while (it.hasNext()) {
                            it.next();
                        }
                        LogUtils.LogDebug(m1160("\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\t\b\u0006\u0011Â", 17, (byte) 94).intern(), m1160("\u0003\u000f\u0011\u0010\u001b\u0007\u0002\u0017\b\t\n\u000b\t\b\u0006\u0011Ê", 17, (byte) 102).intern());
                    }
                }
            }
        }

        public void safedk_m$d_onActivityStopped_fb1e4acd5191b76eaab7f94ea3388790(Activity p0) {
            m1161(p0, bb.f1177, null);
            this.f1503 = p0.isChangingConfigurations();
            int size = -1;
            synchronized (this) {
                if (this.f1514.containsKey(p0) && !p0.getLocalClassName().equals(m1160("\r\n\u001a\u001b\u0006\u0011\u000f\f\u0015\u0019\u000e\u0019\u001d\u0018\r\u0015\n\t\u0018 \r\u000f\r\u0017#\u0019\r\u0015\n\t \u0007\b\u001f\u0016\u0001\u0011\f\f\u0014\u000f\f\u00ad", 43, (byte) 52).intern())) {
                    this.f1514.remove(p0);
                    size = this.f1514.size();
                }
            }
            if (size >= 0) {
                if (size != 0 || this.f1503) {
                    LogUtils.LogDebug(m1160("\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\t\b\u0006\u0011Â", 17, (byte) 94).intern(), m1160("\u001d\u0017\u0011\u001a#\u000b\u0013\b\t\n\u000b\t\b\u0006\r\u000e", 16, (byte) 14).intern());
                    return;
                }
                ax.m872(m1155()).m876(new Intent(bb.f1183));
                Iterator<q> it = m1153().iterator();
                while (it.hasNext()) {
                    it.next().mo1209();
                }
                LogUtils.LogDebug(m1160("\u0001\u0002\u0002\u0003\u0004\u0005\u0000\u000b\b\t\n\u000b\t\b\u0006\u0011Â", 17, (byte) 94).intern(), m1160("\u0003\u000f\u0011\u0010\u001b\u0007\u0003#\u0010\u0011\u0004\u0010\t\b\u0006\u0011\u0093", 17, (byte) 47).intern());
            }
        }

        public void safedk_m$d_onActivitySaveInstanceState_90f5fd2b13b409989b8dc5116990f54b(Activity p0, Bundle p1) {
            int i = f1509 + 89;
            f1508 = i % 128;
            switch (i % 2 == 0 ? 'Y' : (char) 1) {
                case 'Y':
                    m1161(p0, bb.f1154, p1);
                    Object obj = null;
                    super.hashCode();
                    break;
                default:
                    m1161(p0, bb.f1154, p1);
                    break;
            }
            int i2 = f1508 + 105;
            f1509 = i2 % 128;
            if (i2 % 2 != 0) {
            }
        }

        public void safedk_m$d_onActivityResumed_16997b2019d5541064368b57221dbf82(Activity p0) {
            Object[] objArr = null;
            this.f1513 = new WeakReference<>(p0);
            bq.m989(p0);
            m1161(p0, bb.f1196, null);
            int i = f1509 + 15;
            f1508 = i % 128;
            switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int length = objArr.length;
                    break;
            }
        }

        public void safedk_m$d_onActivityPaused_a93c0fa90c67218ee85089d59062286b(Activity p0) {
            int i = f1508 + 3;
            f1509 = i % 128;
            if (i % 2 != 0) {
            }
            m1161(p0, bb.f1214, null);
            int i2 = f1509 + 71;
            f1508 = i2 % 128;
            if (i2 % 2 == 0) {
            }
        }

        public void safedk_m$d_onActivityDestroyed_abf0c82f56b4e40cfddbd5d1a29bdc02(Activity p0) {
            Object[] objArr = null;
            int i = f1509 + 55;
            f1508 = i % 128;
            if (i % 2 == 0) {
            }
            m1161(p0, bb.f1224, null);
            int i2 = f1508 + 93;
            f1509 = i2 % 128;
            switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    int length = objArr.length;
                    break;
            }
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static String m1160(String str, int i, byte b) {
            char c;
            char c2;
            char[] charArray = str != null ? str.toCharArray() : str;
            char[] cArr = f1510;
            char c3 = f1511;
            char[] cArr2 = new char[i];
            if (i % 2 != 0) {
                int i2 = f1509 + 47;
                f1508 = i2 % 128;
                if (i2 % 2 == 0) {
                    i += 127;
                    cArr2[i] = (char) (charArray[i] >> b);
                } else {
                    i--;
                    cArr2[i] = (char) (charArray[i] - b);
                }
            }
            switch (i > 1 ? (char) 25 : (char) 29) {
                case 25:
                    int i3 = f1509 + 5;
                    f1508 = i3 % 128;
                    if (i3 % 2 == 0) {
                    }
                    for (int i4 = 0; i4 < i; i4 += 2) {
                        int i5 = f1508 + 119;
                        f1509 = i5 % 128;
                        if (i5 % 2 == 0 ? (c = charArray[i4]) == (c2 = charArray[i4 + 1]) : (c = charArray[i4]) == (c2 = charArray[i4 >> 1])) {
                            cArr2[i4] = (char) (c - b);
                            cArr2[i4 + 1] = (char) (c2 - b);
                        } else {
                            int iM1099 = com.soomla.traceback.i.d.m1099(c, c3);
                            int iM1102 = com.soomla.traceback.i.d.m1102(c, c3);
                            int iM10910 = com.soomla.traceback.i.d.m1099(c2, c3);
                            int iM1103 = com.soomla.traceback.i.d.m1102(c2, c3);
                            if (iM1102 == iM1103) {
                                int iM1100 = com.soomla.traceback.i.d.m1100(iM1099, c3);
                                int iM1101 = com.soomla.traceback.i.d.m1100(iM10910, c3);
                                int iM1104 = com.soomla.traceback.i.d.m1101(iM1100, iM1102, c3);
                                int iM1105 = com.soomla.traceback.i.d.m1101(iM1101, iM1103, c3);
                                cArr2[i4] = cArr[iM1104];
                                cArr2[i4 + 1] = cArr[iM1105];
                            } else if (iM1099 == iM10910) {
                                int iM1106 = com.soomla.traceback.i.d.m1100(iM1102, c3);
                                int iM1107 = com.soomla.traceback.i.d.m1100(iM1103, c3);
                                int iM1108 = com.soomla.traceback.i.d.m1101(iM1099, iM1106, c3);
                                int iM1109 = com.soomla.traceback.i.d.m1101(iM10910, iM1107, c3);
                                cArr2[i4] = cArr[iM1108];
                                cArr2[i4 + 1] = cArr[iM1109];
                            } else {
                                int iM11010 = com.soomla.traceback.i.d.m1101(iM1099, iM1103, c3);
                                int iM11011 = com.soomla.traceback.i.d.m1101(iM10910, iM1102, c3);
                                cArr2[i4] = cArr[iM11010];
                                cArr2[i4 + 1] = cArr[iM11011];
                            }
                        }
                    }
                    break;
            }
            String str2 = new String(cArr2);
            int i6 = f1508 + 123;
            f1509 = i6 % 128;
            switch (i6 % 2 != 0 ? '!' : 'K') {
                case '!':
                    Object[] objArr = null;
                    int length = objArr.length;
                default:
                    return str2;
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1151(String str) {
        char[] charArray;
        int i = f1498 + 31;
        f1501 = i % 128;
        if (i % 2 == 0) {
        }
        switch (str != null ? (char) 0 : (char) 1) {
            case 1:
                charArray = str;
                break;
            default:
                int i2 = f1501 + 81;
                f1498 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                charArray = str.toCharArray();
                break;
        }
        char[] cArrM1103 = e.m1103(f1500, charArray);
        int i3 = 4;
        while (i3 < cArrM1103.length) {
            int i4 = f1501 + 39;
            f1498 = i4 % 128;
            switch (i4 % 2 != 0 ? (char) 0 : (char) 1) {
                case 1:
                    cArrM1103[i3] = (char) (((long) (cArrM1103[i3] ^ cArrM1103[i3 % 4])) ^ (((long) (i3 - 4)) * f1500));
                    i3++;
                    break;
                default:
                    cArrM1103[i3] = (char) (((long) (cArrM1103[i3] & cArrM1103[i3 % 4])) ^ (((long) (i3 >>> 2)) | f1500));
                    i3 += 106;
                    break;
            }
        }
        return new String(cArrM1103, 4, cArrM1103.length - 4);
    }
}
