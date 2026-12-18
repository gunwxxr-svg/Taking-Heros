package com.soomla.traceback.i;

import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ax {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static ax f1070;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static long f1071;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f1072;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static int f1073;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static char[] f1074;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static final Object f1075 = null;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private final Context f1076;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private final Handler f1077;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private final HashMap<BroadcastReceiver, ArrayList<IntentFilter>> f1079 = new HashMap<>();

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private final HashMap<String, ArrayList<a>> f1080 = new HashMap<>();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private final ArrayList<b> f1078 = new ArrayList<>();

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ax;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ax;-><clinit>()V");
            safedk_ax_clinit_07abef4d75230780d8b591f909098d8d();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ax;-><clinit>()V");
        }
    }

    public static int safedk_IntentFilter_countActions_397b39afb53958ad4fb886c3026a2a31(IntentFilter p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->countActions()I");
        if (p0 == null) {
            return 0;
        }
        return p0.countActions();
    }

    public static String safedk_IntentFilter_getAction_1dfc888f1de1e9949d15d30723706097(IntentFilter p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->getAction(I)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction(p1);
    }

    public static int safedk_IntentFilter_match_ed818a30c28dcce78cf5c96178be2e49(IntentFilter p0, String p1, String p2, String p3, Uri p4, Set p5, String p6) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->match(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/util/Set;Ljava/lang/String;)I");
        if (p0 == null) {
            return 0;
        }
        return p0.match(p1, p2, p3, p4, p5, p6);
    }

    public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
    }

    public static Set safedk_Intent_getCategories_6e175c847442522baf870ab1c6d43fae(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getCategories()Ljava/util/Set;");
        return p0 == null ? (Set) DexBridge.generateEmptyObject("Ljava/util/Set;") : p0.getCategories();
    }

    public static Uri safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getData()Landroid/net/Uri;");
        return p0 == null ? (Uri) DexBridge.generateEmptyObject("Landroid/net/Uri;") : p0.getData();
    }

    public static int safedk_Intent_getFlags_23dfb2233a61b05587d1b30fc400effd(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getFlags()I");
        if (p0 == null) {
            return 0;
        }
        return p0.getFlags();
    }

    public static String safedk_Intent_getScheme_833ff826327703bdf9b2ad9391be0696(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getScheme()Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getScheme();
    }

    public static String safedk_Intent_resolveTypeIfNeeded_75e80ed49085f25859d11a4bb77acff4(Intent p0, ContentResolver p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->resolveTypeIfNeeded(Landroid/content/ContentResolver;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.resolveTypeIfNeeded(p1);
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class a {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static long f1082;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static int f1083;

        /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
        private static int f1084;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final BroadcastReceiver f1085;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final IntentFilter f1086;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        boolean f1087;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ax$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ax$a;-><clinit>()V");
                safedk_ax$a_clinit_33f246a5d4cbac9e57aa06893813a2de();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ax$a;-><clinit>()V");
            }
        }

        static void safedk_ax$a_clinit_33f246a5d4cbac9e57aa06893813a2de() {
            f1083 = 0;
            f1084 = 1;
            f1082 = -8281826749454376439L;
        }

        a(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f1086 = intentFilter;
            this.f1085 = broadcastReceiver;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append(m879("禮秼\uf326兊\udb7bؠ\uf1e3笑卙鼊踓榝\ue05e").intern());
            sb.append(this.f1085);
            sb.append(m879("邻邛ₛ苴ꧮ疺ᣫꢼ⇑\ued95﷏鏍").intern());
            sb.append(this.f1086);
            sb.append(m879("啔唩䦳轚ᬲ").intern());
            String string = sb.toString();
            int i = f1083 + 63;
            f1084 = i % 128;
            if (i % 2 == 0) {
            }
            return string;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static String m879(String str) {
            Object charArray;
            switch (str != null ? (char) 2 : ']') {
                case 2:
                    int i = f1084 + 107;
                    f1083 = i % 128;
                    switch (i % 2 != 0 ? '>' : '%') {
                        case '>':
                            charArray = str.toCharArray();
                            Object[] objArr = null;
                            int length = objArr.length;
                            break;
                        default:
                            charArray = str.toCharArray();
                            break;
                    }
                    break;
                default:
                    charArray = str;
                    break;
            }
            char[] cArrM1103 = e.m1103(f1082, (char[]) charArray);
            for (int i2 = 4; i2 < cArrM1103.length; i2++) {
                cArrM1103[i2] = (char) (((long) (cArrM1103[i2] ^ cArrM1103[i2 % 4])) ^ (((long) (i2 - 4)) * f1082));
            }
            String str2 = new String(cArrM1103, 4, cArrM1103.length - 4);
            int i3 = f1084 + 33;
            f1083 = i3 % 128;
            if (i3 % 2 != 0) {
            }
            return str2;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class b {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final Intent f1088;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final ArrayList<a> f1089;

        b(Intent intent, ArrayList<a> arrayList) {
            this.f1088 = intent;
            this.f1089 = arrayList;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static ax m872(Context context) {
        ax axVar;
        synchronized (f1075) {
            if (f1070 == null) {
                f1070 = new ax(context.getApplicationContext());
            }
            axVar = f1070;
        }
        return axVar;
    }

    private ax(Context context) {
        this.f1076 = context;
        this.f1077 = new Handler(context.getMainLooper()) { // from class: com.soomla.traceback.i.ax.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                switch (message.what) {
                    case 1:
                        ax.m873(ax.this);
                        break;
                    default:
                        super.handleMessage(message);
                        break;
                }
            }
        };
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m877(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f1079) {
            a aVar = new a(intentFilter, broadcastReceiver);
            ArrayList<IntentFilter> arrayList = this.f1079.get(broadcastReceiver);
            if (arrayList == null) {
                arrayList = new ArrayList<>(1);
                this.f1079.put(broadcastReceiver, arrayList);
            }
            arrayList.add(intentFilter);
            for (int i = 0; i < safedk_IntentFilter_countActions_397b39afb53958ad4fb886c3026a2a31(intentFilter); i++) {
                String strSafedk_IntentFilter_getAction_1dfc888f1de1e9949d15d30723706097 = safedk_IntentFilter_getAction_1dfc888f1de1e9949d15d30723706097(intentFilter, i);
                ArrayList<a> arrayList2 = this.f1080.get(strSafedk_IntentFilter_getAction_1dfc888f1de1e9949d15d30723706097);
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.f1080.put(strSafedk_IntentFilter_getAction_1dfc888f1de1e9949d15d30723706097, arrayList2);
                }
                arrayList2.add(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final void m875(BroadcastReceiver broadcastReceiver) {
        int i;
        synchronized (this.f1079) {
            ArrayList<IntentFilter> arrayListRemove = this.f1079.remove(broadcastReceiver);
            if (arrayListRemove != null) {
                for (int i2 = 0; i2 < arrayListRemove.size(); i2++) {
                    IntentFilter intentFilter = arrayListRemove.get(i2);
                    for (int i3 = 0; i3 < safedk_IntentFilter_countActions_397b39afb53958ad4fb886c3026a2a31(intentFilter); i3++) {
                        String strSafedk_IntentFilter_getAction_1dfc888f1de1e9949d15d30723706097 = safedk_IntentFilter_getAction_1dfc888f1de1e9949d15d30723706097(intentFilter, i3);
                        ArrayList<a> arrayList = this.f1080.get(strSafedk_IntentFilter_getAction_1dfc888f1de1e9949d15d30723706097);
                        if (arrayList != null) {
                            int i4 = 0;
                            while (i4 < arrayList.size()) {
                                if (arrayList.get(i4).f1085 == broadcastReceiver) {
                                    arrayList.remove(i4);
                                    i = i4 - 1;
                                } else {
                                    i = i4;
                                }
                                i4 = i + 1;
                            }
                            if (arrayList.size() <= 0) {
                                this.f1080.remove(strSafedk_IntentFilter_getAction_1dfc888f1de1e9949d15d30723706097);
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m878() {
        synchronized (this.f1079) {
            Iterator it = new HashMap(this.f1079).keySet().iterator();
            while (it.hasNext()) {
                m875((BroadcastReceiver) it.next());
            }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final boolean m876(Intent intent) {
        String strIntern;
        ArrayList arrayList;
        String strIntern2 = m874(0, 21, (char) 0).intern();
        if (s.m1210().m1229()) {
            return false;
        }
        synchronized (this.f1079) {
            String strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0 = safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent);
            String strSafedk_Intent_resolveTypeIfNeeded_75e80ed49085f25859d11a4bb77acff4 = safedk_Intent_resolveTypeIfNeeded_75e80ed49085f25859d11a4bb77acff4(intent, this.f1076.getContentResolver());
            Uri uriSafedk_Intent_getData_2ebe776b675128f3fe522db50182bab5 = safedk_Intent_getData_2ebe776b675128f3fe522db50182bab5(intent);
            String strSafedk_Intent_getScheme_833ff826327703bdf9b2ad9391be0696 = safedk_Intent_getScheme_833ff826327703bdf9b2ad9391be0696(intent);
            Set setSafedk_Intent_getCategories_6e175c847442522baf870ab1c6d43fae = safedk_Intent_getCategories_6e175c847442522baf870ab1c6d43fae(intent);
            boolean z = (safedk_Intent_getFlags_23dfb2233a61b05587d1b30fc400effd(intent) & 8) != 0;
            if (z) {
                Log.v(strIntern2, new StringBuilder().append(m874(21, 15, (char) 0).intern()).append(strSafedk_Intent_resolveTypeIfNeeded_75e80ed49085f25859d11a4bb77acff4).append(m874(36, 8, (char) 22199).intern()).append(strSafedk_Intent_getScheme_833ff826327703bdf9b2ad9391be0696).append(m874(44, 11, (char) 0).intern()).append(intent).toString());
            }
            ArrayList<a> arrayList2 = this.f1080.get(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(intent));
            if (arrayList2 != null) {
                if (z) {
                    Log.v(strIntern2, new StringBuilder().append(m874(55, 13, (char) 0).intern()).append(arrayList2).toString());
                }
                ArrayList arrayList3 = null;
                int i = 0;
                while (i < arrayList2.size()) {
                    a aVar = arrayList2.get(i);
                    if (z) {
                        Log.v(strIntern2, new StringBuilder().append(m874(68, 24, (char) 0).intern()).append(aVar.f1086).toString());
                    }
                    if (aVar.f1087) {
                        if (z) {
                            Log.v(strIntern2, m874(92, 31, (char) 0).intern());
                            arrayList = arrayList3;
                        } else {
                            arrayList = arrayList3;
                        }
                    } else {
                        int iSafedk_IntentFilter_match_ed818a30c28dcce78cf5c96178be2e49 = safedk_IntentFilter_match_ed818a30c28dcce78cf5c96178be2e49(aVar.f1086, strSafedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0, strSafedk_Intent_resolveTypeIfNeeded_75e80ed49085f25859d11a4bb77acff4, strSafedk_Intent_getScheme_833ff826327703bdf9b2ad9391be0696, uriSafedk_Intent_getData_2ebe776b675128f3fe522db50182bab5, setSafedk_Intent_getCategories_6e175c847442522baf870ab1c6d43fae, strIntern2);
                        if (iSafedk_IntentFilter_match_ed818a30c28dcce78cf5c96178be2e49 >= 0) {
                            if (z) {
                                Log.v(strIntern2, new StringBuilder().append(m874(123, 27, (char) 0).intern()).append(Integer.toHexString(iSafedk_IntentFilter_match_ed818a30c28dcce78cf5c96178be2e49)).toString());
                            }
                            arrayList = arrayList3 == null ? new ArrayList() : arrayList3;
                            arrayList.add(aVar);
                            aVar.f1087 = true;
                        } else {
                            if (z) {
                                switch (iSafedk_IntentFilter_match_ed818a30c28dcce78cf5c96178be2e49) {
                                    case -4:
                                        strIntern = m874(156, 8, (char) 0).intern();
                                        break;
                                    case -3:
                                        strIntern = m874(150, 6, (char) 0).intern();
                                        break;
                                    case -2:
                                        strIntern = m874(164, 4, (char) 14776).intern();
                                        break;
                                    case -1:
                                        strIntern = m874(168, 4, (char) 52447).intern();
                                        break;
                                    default:
                                        strIntern = m874(172, 14, (char) 0).intern();
                                        break;
                                }
                                Log.v(strIntern2, new StringBuilder().append(m874(186, 24, (char) 52431).intern()).append(strIntern).toString());
                            }
                            arrayList = arrayList3;
                        }
                    }
                    i++;
                    arrayList3 = arrayList;
                }
                if (arrayList3 != null) {
                    for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                        ((a) arrayList3.get(i2)).f1087 = false;
                    }
                    this.f1078.add(new b(intent, arrayList3));
                    if (!this.f1077.hasMessages(1)) {
                        this.f1077.sendEmptyMessage(1);
                    }
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m873(ax axVar) {
        b[] bVarArr;
        while (true) {
            synchronized (axVar.f1079) {
                int size = axVar.f1078.size();
                if (size <= 0) {
                    return;
                }
                bVarArr = new b[size];
                axVar.f1078.toArray(bVarArr);
                axVar.f1078.clear();
            }
            for (b bVar : bVarArr) {
                for (int i = 0; i < bVar.f1089.size(); i++) {
                    bVar.f1089.get(i).f1085.onReceive(axVar.f1076, bVar.f1088);
                }
            }
        }
    }

    static void safedk_ax_clinit_07abef4d75230780d8b591f909098d8d() {
        f1072 = 0;
        f1073 = 1;
        f1071 = 4435505363526645283L;
        f1074 = new char[]{'L', 30284, 60453, 25096, 55520, 20205, 50336, 15002, 45433, 10079, 40253, 5088, 35287, 65459, 30119, 60524, 25182, 55346, 19985, 50428, 15054, 'R', 30278, 60469, 25094, 55520, 20185, 50363, 15003, 45439, 10011, 40234, 5112, 35284, 65442, 30154, 22167, 8423, 47762, 13494, 36446, 6261, 37376, 27746, ' ', 30284, 60448, 25161, 55525, 20161, 50342, 14992, 45430, 10063, 40318, 'A', 30272, 60466, 25088, 55523, 20161, 50418, 15001, 45425, 10056, 40234, 5051, 35204, 'M', 30274, 60466, 25098, 55524, 20166, 50364, 14994, 45368, 10074, 40249, 5088, 35277, 65449, 30105, 60537, 25104, 55349, 19999, 50421, 15048, 45242, 10096, 40197, ' ', 30211, 60416, 25088, 55520, 20187, 50359, 14983, 45375, 10056, 40318, 5109, 35269, 65461, 30093, 60520, 25156, 55411, 19991, 50421, 15054, 45242, 10083, 40257, 4913, 35147, 65519, 30165, 60336, 24978, 55422, ' ', 30211, 60416, 25088, 55520, 20187, 50359, 14983, 45368, 10070, 40255, 5109, 35271, 65455, 30095, 60521, 25105, 55411, 20054, 50420, 15069, 45227, 10081, 40269, 4981, 35163, 65526, 'a', 30272, 60466, 25088, 55523, 20161, 'c', 30274, 60466, 25100, 55531, 20160, 50336, 14988, 14812, 20474, 54666, 23472, 52395, 47749, 8425, 44755, 'u', 30285, 60461, 25095, 55523, 20184, 50364, 15061, 45418, 10078, 40255, 5106, 35275, 65449, 52463, 47820, 8399, 44751, 5167, 33300, 2168, 63048, 32247, 60304, 20984, 57130, 17739, 13158, 47434, 8374, 44767, 5361, 33496, 2082, 62992, 31864, 60407, 20938};
        f1075 = new Object();
        int i = f1072 + 121;
        f1073 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 0:
                break;
            default:
                int i2 = 88 / 0;
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0005 for B:5:0x0008 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m874(int i, int i2, char c) {
        char[] cArr = new char[i2];
        int i3 = 0;
        while (true) {
            switch (i3 < i2 ? (char) 0 : (char) 1) {
                case 0:
                    int i4 = f1072 + 103;
                    f1073 = i4 % 128;
                    switch (i4 % 2 == 0 ? (char) 0 : (char) 1) {
                        case 1:
                            cArr[i3] = (char) ((((long) f1074[i + i3]) ^ (((long) i3) * f1071)) ^ ((long) c));
                            i3++;
                            break;
                        default:
                            cArr[i3] = (char) ((((long) f1074[i - i3]) * (((long) i3) - f1071)) | ((long) c));
                            i3 += 99;
                            break;
                    }
                    break;
            }
            String str = new String(cArr);
            int i5 = f1072 + 65;
            f1073 = i5 % 128;
            if (i5 % 2 == 0) {
                Object[] objArr = null;
                int length = objArr.length;
            }
            return str;
        }
    }
}
