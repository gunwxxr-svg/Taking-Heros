package com.soomla.traceback.i;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.AbsListView;
import android.widget.VideoView;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.upstream.DataSourceInputStream;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.SoomlaThreadBridge;
import com.safedk.android.utils.Logger;
import com.soomla.keeva.Base64;
import com.soomla.traceback.FieldDefinition;
import com.soomla.traceback.FieldDefinitionBuilder;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import com.tonyodev.fetch.FetchService;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.Mac;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class bt {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static Field f1360;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static Rect f1361;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static Field f1362;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static d f1363;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static char[] f1364;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static Map<String, Integer> f1365;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private static final String f1366 = null;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static Map<String, Object> f1367;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static Map<String, Integer> f1368;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static Field f1369;

    /* JADX INFO: renamed from: ͺ, reason: contains not printable characters */
    private static int f1370;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static k f1371;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private static long f1372;

    /* JADX INFO: renamed from: ॱˎ, reason: contains not printable characters */
    private static int f1373;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static List<Field> f1374;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static Field f1375;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bt;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bt;-><clinit>()V");
            safedk_bt_clinit_516becd72dc8c51510cf49680f2ce636();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bt;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    static /* synthetic */ Map m1035() {
        int i = f1370 + 41;
        f1373 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                return f1367;
            default:
                Map<String, Object> map = f1367;
                Object[] objArr = null;
                int length = objArr.length;
                return map;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ Map m1066() {
        Map<String, Integer> map;
        int i = f1370 + 79;
        f1373 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                map = f1365;
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                map = f1365;
                break;
        }
        int i2 = f1373 + 91;
        f1370 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ Object m1080(String str) {
        Object objM1034;
        Object obj = null;
        Object[] objArr = 0;
        int i = f1370 + 119;
        f1373 = i % 128;
        switch (i % 2 == 0 ? 'R' : '-') {
            case 'R':
                objM1034 = m1034(str);
                super.hashCode();
                break;
            default:
                objM1034 = m1034(str);
                break;
        }
        int i2 = f1370 + 105;
        f1373 = i2 % 128;
        switch (i2 % 2 == 0 ? '\t' : (char) 26) {
            default:
                int length = (objArr == true ? 1 : 0).length;
            case 26:
                return objM1034;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.bt$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes.dex */
    static class AnonymousClass4 extends BroadcastReceiver {

        /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
        private static int f1384;

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private static int f1385;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private static long f1386;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private static char[] f1387;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private /* synthetic */ String f1388;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private /* synthetic */ LocalEvent f1389;

        static {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bt$4;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bt$4;-><clinit>()V");
                safedk_bt$4_clinit_4f0d31dde0de79f1967bb613ff064997();
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bt$4;-><clinit>()V");
            }
        }

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass4(String str, LocalEvent localEvent) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bt$4;-><init>(Ljava/lang/String;Lcom/soomla/traceback/LocalEvent;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(str, localEvent, startTimeStats);
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bt$4;-><init>(Ljava/lang/String;Lcom/soomla/traceback/LocalEvent;)V");
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
            return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
        }

        public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
        }

        static void safedk_bt$4_clinit_4f0d31dde0de79f1967bb613ff064997() {
            f1385 = 0;
            f1384 = 1;
            f1386 = -930754672697099897L;
            f1387 = new char[]{24489, 58930, 11451, 29474, 47530, 49176, 1776, 19743, 37808, 55844, 24799, 42834, 60876, 13376, 31483, 33144, 51167, 3705, 21741, 39571, 8453, 60771, 21715, 40540, 49601, 2884, 29412, 46206, 65508, 8489, 26859, 53761, 5529, 24331, 34462, 51315, 13495, 36199, 18416, 6262, 53987, 43796, 28127, 9811, 63681, 45388, 3005, 52287, 34531, 43584, 5090, 55659, 34545, 19577, 13698, 62276, 47314, 26195, 12251, 38180, 21176, 6261, ' ', 47600, 29543, 11489, 58996, 40835, 22879, 4804, 52305, 34267, 16230, ':', 'C', 47592, 29563, 11513, 59000, 40909, 22797, 4805, 52248, 34255, 16180, 63656, 45604, 27578, 9488, 56972, 38992, 20882, 2822, 50545, 32510, 14450, 61882, 43848, 25798, 7753, 55257, 37149, 19106, 1060, 48544, 30585, 12421, 59921, 41867, 23835, 5768, 53433, 35370, 'R', 47586, 29551, 11494, 58995, 40909, 22800, 4753, 'E', 47605, 29564, 11514, 58990, 40835, 22873, 4820, 52310, 34267, 16175, 63651, 45619, 27643, 9479, 56991, 38933, 20889, 2826, 50495, 32428, 'E', 47601, 29547, 11515, 58984, 40843, ')', 'D', 47586, 29562, 11508, 58997, 40911, 22873, 4747};
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bt$4;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.soomla")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bt$4;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_bt$4_onReceive_a3930a70df12814f636c64d3bfac3c57(context, intent);
                startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bt$4;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass4(String p1, LocalEvent p2, StartTimeStats p3) {
            Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bt$4;-><init>(Ljava/lang/String;Lcom/soomla/traceback/LocalEvent;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.soomla|Lcom/soomla/traceback/i/bt$4;-><init>(Ljava/lang/String;Lcom/soomla/traceback/LocalEvent;)V")) {
                this.f1388 = p1;
                this.f1389 = p2;
            } else {
                this.f1388 = p1;
                this.f1389 = p2;
            }
        }

        public void safedk_bt$4_onReceive_a3930a70df12814f636c64d3bfac3c57(Context p0, Intent p1) {
            JSONObject jSONObject;
            String strIntern = m1094(73, 1, (char) 0).intern();
            String strIntern2 = m1094(0, 21, (char) 24570).intern();
            LogUtils.LogDebug(strIntern2, new StringBuilder().append(m1094(21, 15, (char) 60721).intern()).append(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1)).append(m1094(36, 13, (char) 13463).intern()).append(safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(p1)).toString());
            JSONObject jSONObject2 = new JSONObject();
            ArrayList<String> arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            try {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p1, bb.f1223);
                jSONObject = strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null ? new JSONObject(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412) : jSONObject2;
                int i = 0;
                while (true) {
                    try {
                        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p1, new StringBuilder().append(bb.f1157).append(i).toString());
                        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 == null) {
                            break;
                        }
                        arrayList.add(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
                        Object objM1080 = bt.m1080(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
                        arrayList2.add(objM1080);
                        LogUtils.LogDebug(strIntern2, new StringBuilder().append(m1094(49, 13, (char) 43521).intern()).append(objM1080).append(m1094(62, 11, (char) 0).intern()).append(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413).toString());
                        i++;
                    } catch (JSONException e) {
                        e = e;
                        LogUtils.LogError(strIntern2, new StringBuilder().append(m1094(74, 39, (char) 0).intern()).append(this.f1388).toString());
                        LogUtils.LogError(strIntern2, new StringBuilder().append(m1094(113, 8, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
                    }
                }
                synchronized (bt.class) {
                    try {
                        for (String str : arrayList) {
                            Integer num = (Integer) bt.m1066().get(new StringBuilder().append(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1)).append(strIntern).append(str).toString());
                            if (num == null || num.intValue() == 1) {
                                bt.m1035().remove(str);
                                bt.m1066().remove(new StringBuilder().append(this.f1388).append(strIntern).append(str).toString());
                            } else {
                                bt.m1066().put(new StringBuilder().append(this.f1388).append(strIntern).append(str).toString(), Integer.valueOf(num.intValue() - 1));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (JSONException e2) {
                e = e2;
                jSONObject = jSONObject2;
            }
            try {
                this.f1389.onEvent(jSONObject, arrayList2.toArray());
            } catch (Throwable th2) {
                try {
                    String strSubstring = this.f1388;
                    if (strSubstring.contains(strIntern)) {
                        strSubstring = strSubstring.substring(strSubstring.indexOf(strIntern) + 1);
                    }
                    bo.m973(strIntern2, new StringBuilder().append(m1094(121, 21, (char) 0).intern()).append(this.f1388).toString(), new StringBuilder().append(m1094(142, 6, (char) 0).intern()).append(strSubstring).append(m1094(148, 1, (char) 0).intern()).toString(), th2);
                    LogUtils.LogError(strIntern2, new StringBuilder().append(m1094(121, 21, (char) 0).intern()).append(strSubstring).toString());
                    LogUtils.LogError(strIntern2, m1094(149, 8, (char) 0).intern(), th2);
                } catch (Exception e3) {
                }
            }
        }

        /* JADX WARN: Switch 'out' block B:3:0x0004 for B:5:0x0008 already processed. Defaulting to fallback option. */
        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private static String m1094(int i, int i2, char c) {
            char[] cArr = new char[i2];
            int i3 = 0;
            while (true) {
                switch (i3 < i2 ? '$' : '\\') {
                    case '$':
                        int i4 = f1385 + 125;
                        f1384 = i4 % 128;
                        switch (i4 % 2 == 0 ? (char) 0 : (char) 1) {
                            case 0:
                                cArr[i3] = (char) (((long) f1387[i << i3]) & (((long) i3) ^ f1386) & ((long) c));
                                i3 += 5;
                                break;
                            default:
                                cArr[i3] = (char) ((((long) f1387[i + i3]) ^ (((long) i3) * f1386)) ^ ((long) c));
                                i3++;
                                break;
                        }
                        break;
                }
                String str = new String(cArr);
                int i5 = f1385 + 11;
                f1384 = i5 % 128;
                switch (i5 % 2 == 0 ? '\r' : 'N') {
                    default:
                        Object[] objArr = null;
                        int length = objArr.length;
                    case 'N':
                        return str;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m1042(Context context, String str, LocalEvent localEvent) {
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(str, localEvent);
        localEvent.setBroadcastReceiver(anonymousClass4);
        ax.m872(context).m877(anonymousClass4, new IntentFilter(str));
        synchronized (bt.class) {
            Integer num = f1368.get(str);
            if (num == null) {
                num = 0;
            }
            f1368.put(str, Integer.valueOf(num.intValue() + 1));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m1055(Context context, LocalEvent localEvent) {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i = f1370 + 55;
        f1373 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                ax.m872(context).m875(localEvent.getBroadcastReceiver());
                int length = objArr.length;
                break;
            default:
                ax.m872(context).m875(localEvent.getBroadcastReceiver());
                break;
        }
        int i2 = f1370 + 71;
        f1373 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 15 : 'O') {
            case 15:
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static synchronized Object m1034(String str) {
        Object obj;
        int i = f1373 + 91;
        f1370 = i % 128;
        if (i % 2 != 0) {
        }
        switch (str == null ? 'Q' : (char) 0) {
            case 'Q':
                int i2 = f1373 + 109;
                f1370 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                obj = null;
                break;
            default:
                obj = f1367.get(str);
                int i3 = f1370 + 45;
                f1373 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                break;
        }
        return obj;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static synchronized String m1052(Object obj, String str) {
        String string;
        string = UUID.randomUUID().toString();
        f1367.put(string, obj);
        f1365.put(new StringBuilder().append(str).append(m1081(0, 1, (char) 0).intern()).append(string).toString(), f1368.get(str));
        int i = f1373 + 17;
        f1370 = i % 128;
        if (i % 2 != 0) {
        }
        return string;
    }

    @TargetApi(3)
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static void m1067(AsyncTask<Object, Object, Object> asyncTask, Object... objArr) {
        switch (Build.VERSION.SDK_INT >= 11 ? (char) 17 : 'K') {
            case 17:
                int i = f1370 + 5;
                f1373 = i % 128;
                if (i % 2 == 0) {
                }
                SoomlaThreadBridge.asyncTaskExecuteOnExecutor(asyncTask, AsyncTask.THREAD_POOL_EXECUTOR, objArr);
                int i2 = f1373 + 11;
                f1370 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 0 : ';') {
                    case ';':
                        break;
                    default:
                        int i3 = 49 / 0;
                        break;
                }
                break;
            default:
                SoomlaThreadBridge.asyncTaskExecute(asyncTask, objArr);
                break;
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:18:0x0050
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static java.lang.String m1082(java.lang.String r5, java.lang.String r6) {
        /*
            r1 = 0
            r0 = 1
            r2 = 5
            r3 = 20322(0x4f62, float:2.8477E-41)
            java.lang.String r0 = m1081(r0, r2, r3)     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = r0.intern()     // Catch: java.lang.Exception -> L50
            r2 = 6
            r3 = 1
            r4 = 0
            java.lang.String r2 = m1081(r2, r3, r4)     // Catch: java.lang.Exception -> L50
            java.lang.String r2 = r2.intern()     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = r5.replace(r0, r2)     // Catch: java.lang.Exception -> L50
            android.net.UrlQuerySanitizer r2 = new android.net.UrlQuerySanitizer     // Catch: java.lang.Exception -> L50
            r2.<init>(r0)     // Catch: java.lang.Exception -> L50
            boolean r0 = r2.hasParameter(r6)     // Catch: java.lang.Exception -> L50
            if (r0 == 0) goto L52
            r0 = 35
        L29:
            switch(r0) {
                case 35: goto L39;
                default: goto L2c;
            }     // Catch: java.lang.Exception -> L50
        L2c:
            r0 = r1
        L2d:
            return r0
        L2e:
            r0 = 84
        L30:
            switch(r0) {
                case 2: goto L47;
                default: goto L33;
            }     // Catch: java.lang.Exception -> L50
        L33:
            java.lang.String r0 = r2.getValue(r6)     // Catch: java.lang.Exception -> L50
        L37:
            goto L2d
        L39:
            int r0 = com.soomla.traceback.i.bt.f1373
            int r0 = r0 + 85
            int r3 = r0 % 128
            com.soomla.traceback.i.bt.f1370 = r3
            int r0 = r0 % 2
            if (r0 == 0) goto L2e
            r0 = 2
            goto L30
        L47:
            java.lang.String r0 = r2.getValue(r6)     // Catch: java.lang.Exception -> L50
            r2 = 0
            super.hashCode()     // Catch: java.lang.Exception -> L50
            goto L37
        L50:
            r0 = move-exception
            goto L2c
        L52:
            r0 = 47
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.bt.m1082(java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static List<String> m1041(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            String[] strArrSplit = str.split(str2);
            int i = f1370 + 37;
            f1373 = i % 128;
            switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            }
            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                arrayList.add(new StringBuilder().append(str2).append(strArrSplit[i2].split(m1081(7, 5, (char) 58460).intern())[0]).toString());
            }
        } catch (Exception e) {
            bo.m976(m1081(12, 21, (char) 14941).intern(), new StringBuilder().append(m1081(33, 14, (char) 5709).intern()).append(str2).append(m1081(47, 15, (char) 25351).intern()).toString(), e, false);
        }
        int i3 = f1370 + 55;
        f1373 = i3 % 128;
        switch (i3 % 2 == 0 ? '5' : '8') {
            default:
                int i4 = 2 / 0;
            case '8':
                return arrayList;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0102  */
    /* JADX WARN: Code duplicated, block: B:37:0x0112  */
    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static String m1036(String str) {
        int i;
        int i2 = f1370 + 33;
        f1373 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        switch (!str.contains(m1081(62, 1, (char) 6402).intern()) ? (char) 0 : (char) 1) {
            case 1:
                try {
                    for (String str2 : str.substring(str.indexOf(m1081(62, 1, (char) 6402).intern()) + 1).split(m1081(6, 1, (char) 0).intern())) {
                        String[] strArrSplit = str2.split(m1081(63, 1, (char) 33854).intern());
                        switch (strArrSplit.length > 1 ? 'M' : (char) 25) {
                            case 'M':
                                int i3 = f1373 + 59;
                                f1370 = i3 % 128;
                                if (i3 % 2 != 0) {
                                }
                                String strDecode = URLDecoder.decode(strArrSplit[1], m1081(64, 5, (char) 3110).intern());
                                switch (!strDecode.startsWith(m1081(69, 7, (char) 0).intern()) ? (char) 0 : (char) 1) {
                                    case 0:
                                        if (strDecode.startsWith(m1081(76, 8, (char) 49458).intern())) {
                                            str = m1036(strDecode);
                                        } else {
                                            continue;
                                        }
                                        break;
                                    default:
                                        str = m1036(strDecode);
                                        break;
                                }
                                break;
                            default:
                                continue;
                                break;
                        }
                        bo.m976(m1081(12, 21, (char) 14941).intern(), new StringBuilder().append(m1081(84, 29, (char) 1405).intern()).append(str).toString(), e, false);
                        i = f1373 + 59;
                        f1370 = i % 128;
                        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                            case 1:
                                break;
                            default:
                                Object obj = null;
                                super.hashCode();
                                break;
                        }
                    }
                } catch (Exception e) {
                    bo.m976(m1081(12, 21, (char) 14941).intern(), new StringBuilder().append(m1081(84, 29, (char) 1405).intern()).append(str).toString(), e, false);
                }
                i = f1373 + 59;
                f1370 = i % 128;
                switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                    case 1:
                        break;
                    default:
                        Object obj2 = null;
                        super.hashCode();
                        break;
                }
                break;
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    /* JADX WARN: Code duplicated, block: B:18:0x0067  */
    /* JADX WARN: Code duplicated, block: B:20:0x006a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0076  */
    /* JADX WARN: Code duplicated, block: B:24:0x007b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static int m1060(String str, String str2) {
        char c;
        int i;
        char c2;
        int i2 = f1373 + 13;
        f1370 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        String[] strArrSplit = str.replaceAll(m1081(113, 7, (char) 0).intern(), "").split(m1081(120, 2, (char) 0).intern());
        String[] strArrSplit2 = str2.replaceAll(m1081(113, 7, (char) 0).intern(), "").split(m1081(120, 2, (char) 0).intern());
        int i3 = 0;
        while (i3 < strArrSplit.length) {
            switch (i3 < strArrSplit2.length ? (char) 0 : (char) 1) {
                case 1:
                    break;
                default:
                    if (strArrSplit[i3].equals(strArrSplit2[i3])) {
                        i3++;
                    }
                    break;
            }
            if (i3 < strArrSplit.length) {
                c = '<';
            } else {
                c = '\'';
            }
            switch (c) {
                case '\'':
                    break;
                default:
                    if (i3 < strArrSplit2.length) {
                        i = f1370 + 19;
                        f1373 = i % 128;
                        if (i % 2 == 0) {
                            c2 = ',';
                        } else {
                            c2 = 22;
                        }
                        switch (c2) {
                            case 22:
                                return Integer.signum(Integer.valueOf(strArrSplit[i3]).compareTo(Integer.valueOf(strArrSplit2[i3])));
                            default:
                                int iSignum = Integer.signum(Integer.valueOf(strArrSplit[i3]).compareTo(Integer.valueOf(strArrSplit2[i3])));
                                Object[] objArr = null;
                                int length = objArr.length;
                                return iSignum;
                        }
                    }
                    break;
            }
            return Integer.signum(strArrSplit.length - strArrSplit2.length);
        }
        if (i3 < strArrSplit.length) {
            c = '<';
        } else {
            c = '\'';
        }
        switch (c) {
            case '\'':
                break;
            default:
                if (i3 < strArrSplit2.length) {
                    i = f1370 + 19;
                    f1373 = i % 128;
                    if (i % 2 == 0) {
                        c2 = ',';
                    } else {
                        c2 = 22;
                    }
                    switch (c2) {
                        case 22:
                            return Integer.signum(Integer.valueOf(strArrSplit[i3]).compareTo(Integer.valueOf(strArrSplit2[i3])));
                        default:
                            int iSignum2 = Integer.signum(Integer.valueOf(strArrSplit[i3]).compareTo(Integer.valueOf(strArrSplit2[i3])));
                            Object[] objArr2 = null;
                            int length2 = objArr2.length;
                            return iSignum2;
                    }
                }
                break;
        }
        return Integer.signum(strArrSplit.length - strArrSplit2.length);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static long m1070() {
        int i = f1373 + 67;
        f1370 = i % 128;
        if (i % 2 != 0) {
        }
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        int i2 = f1373 + 91;
        f1370 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                int i3 = 29 / 0;
            default:
                return timeInMillis;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static long m1050() {
        long jElapsedRealtime;
        Object obj = null;
        int i = f1370 + 63;
        f1373 = i % 128;
        switch (i % 2 == 0 ? '`' : '\'') {
            case '`':
                jElapsedRealtime = SystemClock.elapsedRealtime();
                super.hashCode();
                break;
            default:
                jElapsedRealtime = SystemClock.elapsedRealtime();
                break;
        }
        int i2 = f1373 + 117;
        f1370 = i2 % 128;
        switch (i2 % 2 != 0 ? '-' : (char) 4) {
            case '-':
                super.hashCode();
            default:
                return jElapsedRealtime;
        }
    }

    /* JADX WARN: Switch 'out' block B:6:0x001b for B:9:0x0023 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static boolean m1047(JSONObject jSONObject) {
        Iterator<String> it = m1091().iterator();
        int i = f1370 + 97;
        f1373 = i % 128;
        switch (i % 2 == 0 ? 'M' : (char) 4) {
        }
        do {
            switch (it.hasNext() ? ']' : '+') {
                case ']':
                    break;
                default:
                    return false;
            }
        } while (TextUtils.isEmpty(jSONObject.optString(it.next())));
        int i2 = f1370 + 67;
        f1373 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        int i3 = f1370 + 25;
        f1373 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                return true;
            default:
                Object obj = null;
                super.hashCode();
                return true;
        }
    }

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static List<String> m1091() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(bb.f1195);
        arrayList.add(bb.f1193);
        arrayList.add(bb.f1190);
        arrayList.add(bb.f1231);
        arrayList.add(bb.f1197);
        arrayList.add(bb.f1202);
        arrayList.add(bb.f1201);
        int i = f1373 + 67;
        f1370 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super.hashCode();
            default:
                return arrayList;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static SharedPreferences m1071(Context context) {
        int i = f1373 + 63;
        f1370 = i % 128;
        if (i % 2 != 0) {
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences(m1081(122, 16, (char) 0).intern(), 0);
        int i2 = f1370 + 115;
        f1373 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return sharedPreferences;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005b  */
    /* JADX WARN: Code duplicated, block: B:23:0x023e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0244  */
    /* JADX WARN: Code duplicated, block: B:29:0x0255  */
    /* JADX WARN: Code duplicated, block: B:31:0x0259  */
    /* JADX WARN: Code duplicated, block: B:32:0x0266  */
    /* JADX WARN: Code duplicated, block: B:33:0x0271 A[LOOP:1: B:15:0x0057->B:33:0x0271, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:39:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:40:0x02be  */
    /* JADX WARN: Code duplicated, block: B:45:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0249 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static String m1075(String str) {
        int i;
        char c;
        char c2;
        int i2;
        char c3;
        int i3 = f1373 + 71;
        f1370 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        int[] iArr = {40, 3, 5, 1, 9, 10, 12, 22, 18, 37, 1, 13, 34, 15, 11, 27, 17, 6, 33, 57, 4, 42};
        char[] cArr = {'@', 'p', '.', 'k', '3', 'L', '&', ']', 'C', 'o', '8', '7', 'e', '~', 'v', 't', 's', 'D', 'R', 't', '0'};
        m1081(TsExtractor.TS_STREAM_TYPE_DTS, 6, (char) 53474).intern();
        try {
            for (int i4 = 0; i4 < 21; i4++) {
                if (cArr[i4] % 2 == 0) {
                    int i5 = f1373 + 115;
                    f1370 = i5 % 128;
                    switch (i5 % 2 != 0 ? (char) 0 : (char) 1) {
                        case 0:
                            m1081(28416, 84, (char) 0).intern();
                            break;
                        default:
                            m1081(144, 7, (char) 0).intern();
                            break;
                    }
                    String str2 = new String(cArr);
                    i = 0;
                    while (true) {
                        if (i < 21) {
                            c = 22;
                        } else {
                            c = '$';
                        }
                        switch (c) {
                            case 22:
                                if (cArr[i] % 3 == 0) {
                                    c2 = 24;
                                } else {
                                    c2 = '\'';
                                }
                                switch (c2) {
                                    case '\'':
                                        i++;
                                        break;
                                    default:
                                        i2 = f1370 + 61;
                                        f1373 = i2 % 128;
                                        if (i2 % 2 == 0) {
                                            c3 = 1;
                                        } else {
                                            c3 = 0;
                                        }
                                        switch (c3) {
                                            case 0:
                                                m1081(151, 7, (char) 0).intern();
                                                break;
                                            default:
                                                m1081(8882, 88, (char) 0).intern();
                                                break;
                                        }
                                        break;
                                }
                                break;
                            default:
                                break;
                        }
                    }
                    String strM600 = ae.m600();
                    String str3 = f1366;
                    String string = new StringBuilder().append("!aO@Ih4v8*c4B36sNoR").append(str2).toString();
                    String string2 = new StringBuilder().append(str3).append(strM600).toString();
                    String string3 = new StringBuilder().append(string.substring(iArr[iArr[3]], iArr[iArr[3]] + iArr[2])).append(string.substring(iArr[iArr[14]], iArr[iArr[14]] + iArr[iArr[16]])).append(string.substring(iArr[5] + iArr[iArr[17]], iArr[5] + iArr[iArr[17]] + 4)).append(string.substring(iArr[iArr[13]], iArr[iArr[13]] + iArr[2])).append(string.substring(iArr[iArr[4]], iArr[iArr[4]] + iArr[10])).append(m1081(158, 1, (char) 63035).intern()).append(string2.substring(iArr[7] - (iArr[5] + iArr[iArr[17]]), ((iArr[7] - (iArr[5] + iArr[iArr[17]])) + iArr[2]) - iArr[1])).append(string2.substring(iArr[iArr[7] - 2], (iArr[iArr[7] - 2] + iArr[6]) - iArr[5])).append(string2.substring(iArr[iArr[7] - 2] << 1, ((iArr[iArr[7] - 2] << 1) + iArr[16]) - iArr[13])).append(string2.substring(iArr[12] - (iArr[7] - 2), (iArr[12] - (iArr[7] - 2)) + 1)).append(string2.substring((iArr[12] - (iArr[7] - (iArr[6] / 2))) - 2, iArr[2] + ((iArr[12] - (iArr[7] - (iArr[6] / 2))) - 2))).toString();
                    Mac mac = Mac.getInstance("HmacSHA1");
                    mac.init(new SecretKeySpec(string3.getBytes(m1081(64, 5, (char) 3110).intern()), mac.getAlgorithm()));
                    return Base64.encode(mac.doFinal(str.replaceAll(m1081(159, 1, (char) 62277).intern(), "").replaceAll(m1081(GridNativeAdView.MIN_CELL_SIZE_IN_DP, 1, (char) 0).intern(), "").getBytes(m1081(64, 5, (char) 3110).intern())));
                }
            }
            Mac mac2 = Mac.getInstance("HmacSHA1");
            mac2.init(new SecretKeySpec(string3.getBytes(m1081(64, 5, (char) 3110).intern()), mac2.getAlgorithm()));
            return Base64.encode(mac2.doFinal(str.replaceAll(m1081(159, 1, (char) 62277).intern(), "").replaceAll(m1081(GridNativeAdView.MIN_CELL_SIZE_IN_DP, 1, (char) 0).intern(), "").getBytes(m1081(64, 5, (char) 3110).intern())));
        } catch (Exception e) {
            LogUtils.LogError(m1081(12, 21, (char) 14941).intern(), new StringBuilder().append(m1081(161, 7, (char) 0).intern()).append(e.getLocalizedMessage()).toString());
            return null;
        }
        String str4 = new String(cArr);
        i = 0;
        while (true) {
            if (i < 21) {
                c = 22;
            } else {
                c = '$';
            }
            switch (c) {
                case 22:
                    if (cArr[i] % 3 == 0) {
                        c2 = 24;
                    } else {
                        c2 = '\'';
                    }
                    switch (c2) {
                        case '\'':
                            i++;
                            break;
                        default:
                            i2 = f1370 + 61;
                            f1373 = i2 % 128;
                            if (i2 % 2 == 0) {
                                c3 = 1;
                            } else {
                                c3 = 0;
                            }
                            switch (c3) {
                                case 0:
                                    m1081(151, 7, (char) 0).intern();
                                    break;
                                default:
                                    m1081(8882, 88, (char) 0).intern();
                                    break;
                            }
                            break;
                    }
                    break;
                default:
                    break;
            }
        }
        String strM601 = ae.m600();
        String str5 = f1366;
        String string4 = new StringBuilder().append("!aO@Ih4v8*c4B36sNoR").append(str4).toString();
        String string5 = new StringBuilder().append(str5).append(strM601).toString();
        String string6 = new StringBuilder().append(string4.substring(iArr[iArr[3]], iArr[iArr[3]] + iArr[2])).append(string4.substring(iArr[iArr[14]], iArr[iArr[14]] + iArr[iArr[16]])).append(string4.substring(iArr[5] + iArr[iArr[17]], iArr[5] + iArr[iArr[17]] + 4)).append(string4.substring(iArr[iArr[13]], iArr[iArr[13]] + iArr[2])).append(string4.substring(iArr[iArr[4]], iArr[iArr[4]] + iArr[10])).append(m1081(158, 1, (char) 63035).intern()).append(string5.substring(iArr[7] - (iArr[5] + iArr[iArr[17]]), ((iArr[7] - (iArr[5] + iArr[iArr[17]])) + iArr[2]) - iArr[1])).append(string5.substring(iArr[iArr[7] - 2], (iArr[iArr[7] - 2] + iArr[6]) - iArr[5])).append(string5.substring(iArr[iArr[7] - 2] << 1, ((iArr[iArr[7] - 2] << 1) + iArr[16]) - iArr[13])).append(string5.substring(iArr[12] - (iArr[7] - 2), (iArr[12] - (iArr[7] - 2)) + 1)).append(string5.substring((iArr[12] - (iArr[7] - (iArr[6] / 2))) - 2, iArr[2] + ((iArr[12] - (iArr[7] - (iArr[6] / 2))) - 2))).toString();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:27:0x00f6. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static String m1076(String str, String str2, String str3, String str4) throws Throwable {
        CipherInputStream cipherInputStream;
        int i;
        char c;
        byte[] bArrDecode = android.util.Base64.decode(str.getBytes(), 0);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecode, 16, bArrDecode.length);
        DataSourceInputStream dataSourceInputStream = 0;
        StringBuilder sb = new StringBuilder();
        try {
            try {
                byte[] bArrM1089 = m1089(str3);
                byte[] bArrM10810 = m1089(str4);
                Cipher cipher = Cipher.getInstance(m1081(168, 20, (char) 27842).intern());
                cipher.init(2, SecretKeyFactory.getInstance(m1081(188, 34, (char) 23700).intern(), m1081(222, 2, (char) 0).intern()).generateSecret(new PBEKeySpec(str2.toCharArray(), bArrM10810, 1, 256)), new IvParameterSpec(bArrM1089, 0, cipher.getBlockSize()));
                cipherInputStream = new CipherInputStream(new ByteArrayInputStream(bArrCopyOfRange), cipher);
                try {
                    m1081(64, 5, (char) 3110).intern();
                    byte[] bArr = new byte[8192];
                    for (int i2 = cipherInputStream.read(bArr); i2 >= 0; i2 = cipherInputStream.read(bArr)) {
                        sb.append(new String(bArr, 0, i2, m1081(64, 5, (char) 3110).intern()));
                    }
                    try {
                        cipherInputStream.close();
                    } catch (IOException e) {
                    }
                } catch (Exception e2) {
                    e = e2;
                    bo.m976(m1081(12, 21, (char) 14941).intern(), m1081(224, 23, (char) 0).intern(), e, false);
                    if (cipherInputStream != null) {
                        try {
                            cipherInputStream.close();
                            int i3 = f1373 + 47;
                            f1370 = i3 % 128;
                            if (i3 % 2 != 0) {
                            }
                        } catch (IOException e3) {
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                dataSourceInputStream = 16;
                if (dataSourceInputStream != 0) {
                    try {
                        dataSourceInputStream.close();
                        i = f1373 + 29;
                        f1370 = i % 128;
                        if (i % 2 != 0) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        switch (c) {
                        }
                    } catch (IOException e4) {
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            cipherInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            if (dataSourceInputStream != 0) {
                dataSourceInputStream.close();
                i = f1373 + 29;
                f1370 = i % 128;
                if (i % 2 != 0) {
                    c = 0;
                } else {
                    c = 1;
                }
                switch (c) {
                }
            }
            throw th;
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static byte[] m1089(String str) {
        byte[] bArr;
        int i;
        int i2;
        int i3 = f1370 + 77;
        f1373 = i3 % 128;
        switch (i3 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int length = str.length();
                bArr = new byte[length - 3];
                i = 1;
                i2 = length;
                break;
            default:
                int length2 = str.length();
                bArr = new byte[length2 / 2];
                i = 0;
                i2 = length2;
                break;
        }
        while (true) {
            switch (i < i2 ? (char) 1 : (char) 0) {
                case 0:
                    int i4 = f1373 + 65;
                    f1370 = i4 % 128;
                    if (i4 % 2 != 0) {
                        Object[] objArr = null;
                        int length3 = objArr.length;
                    }
                    return bArr;
                default:
                    bArr[i / 2] = (byte) ((Character.digit(str.charAt(i), 16) << 4) + Character.digit(str.charAt(i + 1), 16));
                    i += 2;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static Field[] m1088(Object obj, boolean z) {
        int i = f1373 + 11;
        f1370 = i % 128;
        if (i % 2 != 0) {
        }
        Field[] fieldArrM1048 = m1048(obj.getClass(), z, -1);
        int i2 = f1370 + 97;
        f1373 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int i3 = 5 / 0;
            default:
                return fieldArrM1048;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f A[FALL_THROUGH, PHI: r0
      0x002f: PHI (r0v9 java.lang.reflect.Field[]) = 
      (r0v6 java.lang.reflect.Field[])
      (r0v6 java.lang.reflect.Field[])
      (r0v6 java.lang.reflect.Field[])
      (r0v10 java.lang.reflect.Field[])
      (r0v10 java.lang.reflect.Field[])
     binds: [B:29:0x002f, B:28:0x002f, B:27:0x002f, B:9:0x002b, B:24:0x0077] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:13:0x003e A[PHI: r0
      0x003e: PHI (r0v5 java.lang.reflect.Field[]) = (r0v4 java.lang.reflect.Field[]), (r0v12 java.lang.reflect.Field[]) binds: [B:12:0x003c, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0046  */
    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0077  */
    /* JADX WARN: Code duplicated, block: B:25:0x007c  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f  */
    /* JADX WARN: Code duplicated, block: B:27:0x002f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x002f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0058 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001d A[PHI: r0
      0x001d: PHI (r0v10 java.lang.reflect.Field[]) = (r0v4 java.lang.reflect.Field[]), (r0v12 java.lang.reflect.Field[]) binds: [B:12:0x003c, B:5:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:8:0x0029  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Field[] m1048(Class cls, boolean z, int i) {
        Field[] fieldArrM1049;
        int i2;
        Class superclass;
        int i3;
        char c;
        int i4;
        char c2;
        Object obj = null;
        Object[] objArr = 0;
        int i5 = f1370 + 117;
        f1373 = i5 % 128;
        if (i5 % 2 == 0) {
            fieldArrM1049 = m1049(cls.getDeclaredFields(), cls.getFields());
            int length = (objArr == true ? 1 : 0).length;
            if (z) {
                i2 = 0;
                superclass = cls.getSuperclass();
                while (superclass != null) {
                    i3 = f1370 + 9;
                    f1373 = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i6 = 67 / 0;
                        if (i2 != i) {
                            fieldArrM1049 = m1049(m1049(fieldArrM1049, superclass.getDeclaredFields()), superclass.getFields());
                            superclass = superclass.getSuperclass();
                            i2++;
                        }
                    } else {
                        if (i2 != i) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        switch (c) {
                            case 1:
                                break;
                        }
                        fieldArrM1049 = m1049(m1049(fieldArrM1049, superclass.getDeclaredFields()), superclass.getFields());
                        superclass = superclass.getSuperclass();
                        i2++;
                    }
                }
            } else {
                i4 = f1370 + 47;
                f1373 = i4 % 128;
                if (i4 % 2 == 0) {
                    c2 = 'B';
                } else {
                    c2 = 'a';
                }
                switch (c2) {
                    case 'B':
                        super.hashCode();
                    default:
                        return fieldArrM1049;
                }
            }
        } else {
            fieldArrM1049 = m1049(cls.getDeclaredFields(), cls.getFields());
            if (z) {
                i2 = 0;
                superclass = cls.getSuperclass();
                while (superclass != null) {
                    i3 = f1370 + 9;
                    f1373 = i3 % 128;
                    if (i3 % 2 == 0) {
                        int i7 = 67 / 0;
                        if (i2 != i) {
                            fieldArrM1049 = m1049(m1049(fieldArrM1049, superclass.getDeclaredFields()), superclass.getFields());
                            superclass = superclass.getSuperclass();
                            i2++;
                        }
                    } else {
                        if (i2 != i) {
                            c = 0;
                        } else {
                            c = 1;
                        }
                        switch (c) {
                            case 1:
                                break;
                        }
                        fieldArrM1049 = m1049(m1049(fieldArrM1049, superclass.getDeclaredFields()), superclass.getFields());
                        superclass = superclass.getSuperclass();
                        i2++;
                    }
                }
            } else {
                i4 = f1370 + 47;
                f1373 = i4 % 128;
                if (i4 % 2 == 0) {
                    c2 = 'B';
                } else {
                    c2 = 'a';
                }
                switch (c2) {
                    case 'B':
                        super.hashCode();
                    default:
                        return fieldArrM1049;
                }
            }
        }
        return fieldArrM1049;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static Field[] m1049(Field[] fieldArr, Field[] fieldArr2) {
        int i = f1370 + 107;
        f1373 = i % 128;
        if (i % 2 == 0) {
        }
        int length = fieldArr.length;
        int length2 = fieldArr2.length;
        Field[] fieldArr3 = new Field[length + length2];
        System.arraycopy(fieldArr, 0, fieldArr3, 0, length);
        System.arraycopy(fieldArr2, 0, fieldArr3, length, length2);
        int i2 = f1373 + 125;
        f1370 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            default:
                Object[] objArr = null;
                int length3 = objArr.length;
            case 0:
                return fieldArr3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x0078  */
    /* JADX WARN: Code duplicated, block: B:14:0x007c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0098  */
    /* JADX WARN: Code duplicated, block: B:24:0x00af A[LOOP:0: B:11:0x0076->B:24:0x00af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:27:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:28:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x001b A[SYNTHETIC] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static String m1053(String str) {
        String strM1090;
        String[] strArr;
        int i;
        char c;
        int i2;
        Matcher matcher;
        char c2;
        int i3;
        String strGroup = null;
        int i4 = f1373 + 45;
        f1370 = i4 % 128;
        if (i4 % 2 == 0) {
            if (str != null) {
                strM1090 = m1090(str);
                strArr = new String[]{m1081(247, 65, (char) 3819).intern(), m1081(FetchService.ACTION_RESUME, 34, (char) 57039).intern(), m1081(346, 32, (char) 26017).intern(), m1081(378, 36, (char) 0).intern(), m1081(IronSourceConstants.BANNER_PLACEMENT_CAPPED, 43, (char) 42117).intern()};
                i = 0;
                while (true) {
                    if (i < 5) {
                        c = ' ';
                    } else {
                        c = 'O';
                    }
                    switch (c) {
                        case 'O':
                            break;
                        default:
                            i2 = f1370 + 13;
                            f1373 = i2 % 128;
                            if (i2 % 2 == 0) {
                            }
                            matcher = Pattern.compile(strArr[i]).matcher(strM1090);
                            if (matcher.matches()) {
                                c2 = 0;
                            } else {
                                c2 = 1;
                            }
                            switch (c2) {
                                case 1:
                                    i++;
                                    break;
                                default:
                                    strGroup = matcher.group(1);
                                    i3 = f1370 + 73;
                                    f1373 = i3 % 128;
                                    if (i3 % 2 == 0) {
                                    }
                                    break;
                            }
                            break;
                    }
                }
            }
        } else {
            super.hashCode();
            switch (str == null ? (char) 1 : (char) 0) {
                case 0:
                    strM1090 = m1090(str);
                    strArr = new String[]{m1081(247, 65, (char) 3819).intern(), m1081(FetchService.ACTION_RESUME, 34, (char) 57039).intern(), m1081(346, 32, (char) 26017).intern(), m1081(378, 36, (char) 0).intern(), m1081(IronSourceConstants.BANNER_PLACEMENT_CAPPED, 43, (char) 42117).intern()};
                    i = 0;
                    while (true) {
                        if (i < 5) {
                            c = ' ';
                        } else {
                            c = 'O';
                        }
                        switch (c) {
                            case 'O':
                                break;
                            default:
                                i2 = f1370 + 13;
                                f1373 = i2 % 128;
                                if (i2 % 2 == 0) {
                                }
                                matcher = Pattern.compile(strArr[i]).matcher(strM1090);
                                if (matcher.matches()) {
                                    c2 = 0;
                                } else {
                                    c2 = 1;
                                }
                                switch (c2) {
                                    case 1:
                                        i++;
                                        break;
                                    default:
                                        strGroup = matcher.group(1);
                                        i3 = f1370 + 73;
                                        f1373 = i3 % 128;
                                        if (i3 % 2 == 0) {
                                        }
                                        break;
                                }
                                break;
                        }
                    }
                default:
                    return strGroup;
            }
        }
        return strGroup;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static String m1038(String str) {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        switch (str == null ? (char) 1 : (char) 0) {
            case 0:
                Matcher matcher = Pattern.compile(m1081(457, 38, (char) 7553).intern()).matcher(m1090(str));
                switch (matcher.matches() ? (char) 0 : (char) 1) {
                    case 0:
                        String strGroup = matcher.group(1);
                        int i = f1373 + 33;
                        f1370 = i % 128;
                        if (i % 2 == 0) {
                            return strGroup;
                        }
                        int length = objArr.length;
                        return strGroup;
                    default:
                        return null;
                }
            default:
                int i2 = f1370 + 11;
                f1373 = i2 % 128;
                switch (i2 % 2 == 0 ? '<' : 'C') {
                    case 'C':
                        return null;
                    default:
                        super.hashCode();
                        return null;
                }
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static String m1062(String str) {
        String host;
        String strM1036 = m1036(str);
        try {
            return new URI(strM1036).getHost();
        } catch (URISyntaxException e) {
            try {
                if (!strM1036.contains(m1081(6, 1, (char) 0).intern())) {
                    if (strM1036.contains(m1081(62, 1, (char) 6402).intern())) {
                        host = new URI(strM1036.substring(0, strM1036.indexOf(m1081(62, 1, (char) 6402).intern()))).getHost();
                    }
                    int i = f1373 + 75;
                    f1370 = i % 128;
                    switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                        case 0:
                            return null;
                        default:
                            Object obj = null;
                            super.hashCode();
                            return null;
                    }
                }
                host = new URI(strM1036.substring(0, strM1036.indexOf(m1081(6, 1, (char) 0).intern()))).getHost();
                return host;
            } catch (URISyntaxException e2) {
                LogUtils.LogError(m1081(12, 21, (char) 14941).intern(), new StringBuilder().append(m1081(495, 29, (char) 41906).intern()).append(strM1036).toString(), e2);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a A[LOOP:1: B:13:0x003b->B:17:0x004a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0074  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078 A[LOOP:2: B:21:0x006a->B:25:0x0078, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e4 A[LOOP:4: B:38:0x00da->B:40:0x00e4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e6 A[LOOP:3: B:29:0x009d->B:41:0x00e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0111  */
    /* JADX WARN: Code duplicated, block: B:52:0x0115  */
    /* JADX WARN: Code duplicated, block: B:53:0x0117  */
    /* JADX WARN: Code duplicated, block: B:55:0x011f  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x0025 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:19:0x004e. Please report as an issue. */
    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static String m1090(String str) {
        CharSequence charSequenceIntern;
        CharSequence charSequenceIntern2;
        String str2;
        String strReplace;
        char c;
        int i;
        int i2;
        char c2;
        CharSequence charSequenceIntern3;
        CharSequence charSequenceIntern4;
        String str3;
        String strReplace2;
        char c3;
        int i3;
        CharSequence charSequenceIntern5;
        CharSequence charSequenceIntern6;
        String str4;
        String strReplace3;
        char c4;
        int i4;
        int i5;
        CharSequence charSequenceIntern7;
        CharSequence charSequenceIntern8;
        String str5;
        String strReplace4;
        String str6 = str;
        while (true) {
            try {
                String strDecode = URLDecoder.decode(str6, m1081(64, 5, (char) 3110).intern());
                switch (strDecode.equals(str6) ? 'M' : (char) 16) {
                    case 'M':
                        int i6 = f1370 + 9;
                        f1373 = i6 % 128;
                        if (i6 % 2 != 0) {
                            return strDecode;
                        }
                        Object[] objArr = null;
                        int length = objArr.length;
                        return strDecode;
                    default:
                        str6 = strDecode;
                        break;
                }
            } catch (Exception e) {
                charSequenceIntern = m1081(IronSourceError.ERROR_REACHED_CAP_LIMIT_PER_PLACEMENT, 3, (char) 0).intern();
                charSequenceIntern2 = m1081(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 1, (char) 0).intern();
                str2 = str6;
                while (true) {
                    strReplace = str2.replace(charSequenceIntern, charSequenceIntern2);
                    if (strReplace.equals(str2)) {
                        c = ':';
                    } else {
                        c = '9';
                    }
                    switch (c) {
                        case ':':
                            i = f1373 + 61;
                            f1370 = i % 128;
                            if (i % 2 != 0) {
                            }
                            i2 = f1373 + 123;
                            f1370 = i2 % 128;
                            if (i2 % 2 != 0) {
                                c2 = 'F';
                            } else {
                                c2 = '2';
                            }
                            switch (c2) {
                            }
                            charSequenceIntern3 = m1081(528, 3, (char) 58311).intern();
                            charSequenceIntern4 = m1081(62, 1, (char) 6402).intern();
                            str3 = strReplace;
                            while (true) {
                                strReplace2 = str3.replace(charSequenceIntern3, charSequenceIntern4);
                                if (strReplace2.equals(str3)) {
                                    c3 = 'D';
                                } else {
                                    c3 = 'V';
                                }
                                switch (c3) {
                                    case 'D':
                                        i3 = f1373 + 73;
                                        f1370 = i3 % 128;
                                        if (i3 % 2 != 0) {
                                        }
                                        charSequenceIntern5 = m1081(531, 3, (char) 0).intern();
                                        charSequenceIntern6 = m1081(63, 1, (char) 33854).intern();
                                        str4 = strReplace2;
                                        while (true) {
                                            strReplace3 = str4.replace(charSequenceIntern5, charSequenceIntern6);
                                            if (strReplace3.equals(str4)) {
                                                c4 = 'D';
                                            } else {
                                                c4 = 2;
                                            }
                                            switch (c4) {
                                                case 2:
                                                    str4 = strReplace3;
                                                    break;
                                                default:
                                                    i4 = f1370 + 125;
                                                    f1373 = i4 % 128;
                                                    if (i4 % 2 == 0) {
                                                    }
                                                    i5 = f1370 + 71;
                                                    f1373 = i5 % 128;
                                                    if (i5 % 2 == 0) {
                                                    }
                                                    charSequenceIntern7 = m1081(534, 3, (char) 42322).intern();
                                                    charSequenceIntern8 = m1081(537, 1, (char) 0).intern();
                                                    str5 = strReplace3;
                                                    while (true) {
                                                        strReplace4 = str5.replace(charSequenceIntern7, charSequenceIntern8);
                                                        if (!strReplace4.equals(str5)) {
                                                            return strReplace4;
                                                        }
                                                        str5 = strReplace4;
                                                    }
                                                    break;
                                            }
                                        }
                                        break;
                                    default:
                                        str3 = strReplace2;
                                        break;
                                }
                            }
                            break;
                        default:
                            str2 = strReplace;
                            break;
                    }
                }
            }
            charSequenceIntern = m1081(IronSourceError.ERROR_REACHED_CAP_LIMIT_PER_PLACEMENT, 3, (char) 0).intern();
            charSequenceIntern2 = m1081(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 1, (char) 0).intern();
            str2 = str6;
            while (true) {
                strReplace = str2.replace(charSequenceIntern, charSequenceIntern2);
                if (strReplace.equals(str2)) {
                    c = ':';
                } else {
                    c = '9';
                }
                switch (c) {
                    case ':':
                        i = f1373 + 61;
                        f1370 = i % 128;
                        if (i % 2 != 0) {
                        }
                        i2 = f1373 + 123;
                        f1370 = i2 % 128;
                        if (i2 % 2 != 0) {
                            c2 = 'F';
                        } else {
                            c2 = '2';
                        }
                        switch (c2) {
                        }
                        charSequenceIntern3 = m1081(528, 3, (char) 58311).intern();
                        charSequenceIntern4 = m1081(62, 1, (char) 6402).intern();
                        str3 = strReplace;
                        while (true) {
                            strReplace2 = str3.replace(charSequenceIntern3, charSequenceIntern4);
                            if (strReplace2.equals(str3)) {
                                c3 = 'D';
                            } else {
                                c3 = 'V';
                            }
                            switch (c3) {
                                case 'D':
                                    i3 = f1373 + 73;
                                    f1370 = i3 % 128;
                                    if (i3 % 2 != 0) {
                                    }
                                    charSequenceIntern5 = m1081(531, 3, (char) 0).intern();
                                    charSequenceIntern6 = m1081(63, 1, (char) 33854).intern();
                                    str4 = strReplace2;
                                    while (true) {
                                        strReplace3 = str4.replace(charSequenceIntern5, charSequenceIntern6);
                                        if (strReplace3.equals(str4)) {
                                            c4 = 'D';
                                        } else {
                                            c4 = 2;
                                        }
                                        switch (c4) {
                                            case 2:
                                                str4 = strReplace3;
                                                break;
                                            default:
                                                i4 = f1370 + 125;
                                                f1373 = i4 % 128;
                                                if (i4 % 2 == 0) {
                                                }
                                                i5 = f1370 + 71;
                                                f1373 = i5 % 128;
                                                if (i5 % 2 == 0) {
                                                }
                                                charSequenceIntern7 = m1081(534, 3, (char) 42322).intern();
                                                charSequenceIntern8 = m1081(537, 1, (char) 0).intern();
                                                str5 = strReplace3;
                                                while (true) {
                                                    strReplace4 = str5.replace(charSequenceIntern7, charSequenceIntern8);
                                                    if (!strReplace4.equals(str5)) {
                                                        return strReplace4;
                                                    }
                                                    str5 = strReplace4;
                                                }
                                                break;
                                        }
                                    }
                                    break;
                                default:
                                    str3 = strReplace2;
                                    break;
                            }
                        }
                        break;
                    default:
                        str2 = strReplace;
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static void m1087(final Context context, final String str) {
        new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.bt.3

            /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
            private static int f1377;

            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            private static char[] f1378;

            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private static long f1379;

            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static int f1380;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bt$3;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bt$3;-><clinit>()V");
                    safedk_bt$3_clinit_207818299efeecb659aa57ad407d7210();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bt$3;-><clinit>()V");
                }
            }

            static void safedk_bt$3_clinit_207818299efeecb659aa57ad407d7210() {
                f1380 = 0;
                f1377 = 1;
                f1379 = 6644754591035900387L;
                f1378 = new char[]{'S', 16812, 33673, 50660, 1984, 18734, 35698, 52579, 3965, 20617, 37549, 54440, 5835, 22761, 'O', 16808};
            }

            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                AlertDialog alertDialogCreate = new AlertDialog.Builder(context).create();
                alertDialogCreate.setTitle(m1093(0, 14, (char) 0).intern());
                alertDialogCreate.setMessage(str);
                alertDialogCreate.setButton(-3, m1093(14, 2, (char) 0).intern(), new DialogInterface.OnClickListener() { // from class: com.soomla.traceback.i.bt.3.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                });
                alertDialogCreate.show();
                int i = f1380 + 31;
                f1377 = i % 128;
                if (i % 2 == 0) {
                }
            }

            /* JADX WARN: Switch 'out' block B:8:0x0020 for B:10:0x0024 already processed. Defaulting to fallback option. */
            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private static String m1093(int i, int i2, char c) {
                int i3 = f1377 + 23;
                f1380 = i3 % 128;
                if (i3 % 2 != 0) {
                }
                char[] cArr = new char[i2];
                int i4 = 0;
                int i5 = f1380 + 43;
                f1377 = i5 % 128;
                switch (i5 % 2 == 0 ? '<' : '\r') {
                }
                while (true) {
                    switch (i4 < i2 ? '\n' : (char) 7) {
                        case '\n':
                            int i6 = f1380 + 125;
                            f1377 = i6 % 128;
                            if (i6 % 2 == 0) {
                            }
                            cArr[i4] = (char) ((((long) f1378[i + i4]) ^ (((long) i4) * f1379)) ^ ((long) c));
                            i4++;
                            break;
                    }
                    return new String(cArr);
                }
            }
        });
        int i = f1373 + 117;
        f1370 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static String m1061(Class cls, String str) {
        int i = f1373 + 81;
        f1370 = i % 128;
        if (i % 2 != 0) {
        }
        String strM1037 = m1037((Object) null, cls, str);
        int i2 = f1370 + 51;
        f1373 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strM1037;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static String m1074(Object obj, String str) {
        int i = f1373 + 115;
        f1370 = i % 128;
        if (i % 2 != 0) {
        }
        String strM1037 = m1037(obj, obj.getClass(), str);
        int i2 = f1373 + 19;
        f1370 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 1:
                return strM1037;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0077  */
    /* JADX WARN: Code duplicated, block: B:32:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x007d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x003c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x003c A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Switch 'out' block B:5:0x0014 for B:8:0x0019 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static String m1037(Object obj, Class cls, String str) {
        String str2;
        int i;
        char c;
        Object[] objArr = null;
        int i2 = f1370 + 55;
        f1373 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        Field[] declaredFields = cls.getDeclaredFields();
        int i3 = 0;
        while (true) {
            switch (i3 < declaredFields.length ? '?' : '0') {
                case '0':
                    return null;
                default:
                    int i4 = f1373 + 3;
                    f1370 = i4 % 128;
                    if (i4 % 2 != 0) {
                        boolean zEquals = declaredFields[i3].getType().equals(String.class);
                        int length = objArr.length;
                        switch (zEquals ? '2' : (char) 26) {
                            case '2':
                                declaredFields[i3].setAccessible(true);
                                try {
                                    str2 = (String) declaredFields[i3].get(obj);
                                    if (str2 != null) {
                                        i = f1370 + 59;
                                        f1373 = i % 128;
                                        if (i % 2 == 0) {
                                        }
                                        if (Pattern.compile(str).matcher(str2).matches()) {
                                            c = 0;
                                        } else {
                                            c = 1;
                                        }
                                        switch (c) {
                                            case 0:
                                                return str2;
                                        }
                                    }
                                    continue;
                                } catch (Exception e) {
                                }
                                break;
                        }
                    } else if (declaredFields[i3].getType().equals(String.class)) {
                        declaredFields[i3].setAccessible(true);
                        str2 = (String) declaredFields[i3].get(obj);
                        if (str2 != null) {
                            i = f1370 + 59;
                            f1373 = i % 128;
                            if (i % 2 == 0) {
                            }
                            if (Pattern.compile(str).matcher(str2).matches()) {
                                c = 0;
                            } else {
                                c = 1;
                            }
                            switch (c) {
                                case 0:
                                    return str2;
                            }
                        }
                        continue;
                    } else {
                        continue;
                    }
                    i3++;
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static Field m1084(Class cls, final String str) {
        d dVar = new d() { // from class: com.soomla.traceback.i.bt.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((byte) 0);
            }

            @Override // com.soomla.traceback.i.bt.d
            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
            public final boolean mo1092(Field field) {
                return field.getType().getName().toLowerCase().startsWith(str.toLowerCase());
            }
        };
        synchronized (bt.class) {
            if (f1374 == null) {
                f1374 = new ArrayList();
            }
            f1374.clear();
            m1057(cls, dVar, f1374);
            if (!f1374.isEmpty()) {
                return f1374.get(0);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static <T> Field m1040(Class cls, Class<T> cls2) {
        int i = f1370 + 21;
        f1373 = i % 128;
        if (i % 2 == 0) {
        }
        Field fieldM1065 = m1065(cls, cls2, 0, true, 8, 0, false, 0);
        int i2 = f1373 + 65;
        f1370 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return fieldM1065;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static <T> Field m1065(Class cls, Class<T> cls2, int i, boolean z, int i2, int i3, boolean z2, int i4) {
        Field fieldM1063;
        synchronized (bt.class) {
            if (f1371 == null) {
                f1371 = new k();
            }
            f1371.m1128(cls2, i, z, i2, i3, z2, i4);
            fieldM1063 = m1063(cls, f1371);
        }
        return fieldM1063;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static Field m1063(Class cls, FieldDefinition fieldDefinition) {
        synchronized (bt.class) {
            if (f1374 == null) {
                f1374 = new ArrayList();
            }
            f1374.clear();
            m1045(cls, fieldDefinition, f1374);
            if (!f1374.isEmpty()) {
                return f1374.get(0);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static List<Field> m1086(Class cls, FieldDefinition fieldDefinition) {
        ArrayList arrayList = new ArrayList();
        m1045(cls, fieldDefinition, arrayList);
        int i = f1370 + 1;
        f1373 = i % 128;
        if (i % 2 == 0) {
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static void m1045(Class cls, FieldDefinition fieldDefinition, List<Field> list) {
        synchronized (bt.class) {
            if (f1363 == null) {
                f1363 = new d((byte) 0);
            }
            f1363.m1095(fieldDefinition);
            m1057(cls, f1363, list);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static FieldDefinitionBuilder m1079() {
        k.d dVar = new k.d();
        int i = f1370 + 73;
        f1373 = i % 128;
        if (i % 2 == 0) {
        }
        return dVar;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static boolean m1046(View view) {
        boolean globalVisibleRect;
        int i = f1373 + 75;
        f1370 = i % 128;
        switch (i % 2 != 0 ? 'a' : (char) 16) {
            case 'a':
                view.getHitRect(f1361);
                globalVisibleRect = view.getGlobalVisibleRect(f1361);
                Object[] objArr = null;
                int length = objArr.length;
                break;
            default:
                view.getHitRect(f1361);
                globalVisibleRect = view.getGlobalVisibleRect(f1361);
                break;
        }
        int i2 = f1370 + 109;
        f1373 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            default:
                int i3 = 51 / 0;
            case 1:
                return globalVisibleRect;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static View.OnClickListener m1051(View view) {
        Class<?> cls;
        Object obj;
        try {
            Object objM1073 = m1073(view);
            if (objM1073 != null) {
                cls = objM1073.getClass();
                obj = objM1073;
            } else {
                cls = View.class;
                obj = view;
            }
            synchronized (bt.class) {
                if (f1362 == null) {
                    Field declaredField = cls.getDeclaredField(m1081(538, 16, (char) 30963).intern());
                    f1362 = declaredField;
                    declaredField.setAccessible(true);
                }
            }
            return (View.OnClickListener) f1362.get(obj);
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static View.OnTouchListener m1078(View view) {
        try {
            Class<?> cls = View.class;
            Object objM1073 = m1073(view);
            Object obj = view;
            if (objM1073 != null) {
                cls = objM1073.getClass();
                obj = objM1073;
            }
            synchronized (bt.class) {
                if (f1375 == null) {
                    Field declaredField = cls.getDeclaredField(m1081(554, 16, (char) 43361).intern());
                    f1375 = declaredField;
                    declaredField.setAccessible(true);
                }
            }
            return (View.OnTouchListener) f1375.get(obj);
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static Object m1073(View view) {
        try {
            if (Build.VERSION.SDK_INT > 14) {
                synchronized (bt.class) {
                    if (f1360 == null) {
                        Field declaredField = View.class.getDeclaredField(m1081(570, 13, (char) 56626).intern());
                        f1360 = declaredField;
                        declaredField.setAccessible(true);
                    }
                }
                return f1360.get(view);
            }
        } catch (Exception e) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e A[PHI: r0
      0x001e: PHI (r0v13 android.view.View$OnClickListener) = (r0v5 android.view.View$OnClickListener), (r0v14 android.view.View$OnClickListener) binds: [B:19:0x0041, B:9:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static void m1068(View view, View.OnClickListener onClickListener) {
        View.OnClickListener onClickListenerM1051;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i = f1370 + 73;
        f1373 = i % 128;
        switch (i % 2 == 0 ? '*' : 'D') {
            case 'D':
                onClickListenerM1051 = m1051(view);
                if (onClickListenerM1051 != null) {
                    if (!(onClickListenerM1051 instanceof bc)) {
                        view.setOnClickListener(new bc(onClickListenerM1051, onClickListener));
                    }
                }
                break;
            default:
                onClickListenerM1051 = m1051(view);
                int length = (objArr2 == true ? 1 : 0).length;
                switch (onClickListenerM1051 != null ? '/' : (char) 20) {
                    case 20:
                        break;
                    default:
                        if (!(onClickListenerM1051 instanceof bc)) {
                            view.setOnClickListener(new bc(onClickListenerM1051, onClickListener));
                        }
                        break;
                }
                break;
        }
        int i2 = f1370 + 31;
        f1373 = i2 % 128;
        switch (i2 % 2 == 0 ? '<' : '3') {
            case '<':
                int length2 = objArr.length;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c A[PHI: r0
      0x003c: PHI (r0v6 android.view.View$OnTouchListener) = (r0v5 android.view.View$OnTouchListener), (r0v11 android.view.View$OnTouchListener) binds: [B:17:0x0039, B:9:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x0040  */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static void m1077(View view, View.OnTouchListener onTouchListener) {
        View.OnTouchListener onTouchListenerM1078;
        int i = f1370 + 75;
        f1373 = i % 128;
        switch (i % 2 == 0 ? ')' : 'b') {
            case 'b':
                onTouchListenerM1078 = m1078(view);
                switch (onTouchListenerM1078 != null ? ']' : 'X') {
                    case 'X':
                        break;
                    default:
                        if (!(onTouchListenerM1078 instanceof bd)) {
                            view.setOnTouchListener(new bd(onTouchListenerM1078, onTouchListener));
                        }
                        break;
                }
                break;
            default:
                onTouchListenerM1078 = m1078(view);
                int i2 = 33 / 0;
                switch (onTouchListenerM1078 != null ? (char) 0 : (char) 1) {
                    case 0:
                        if (!(onTouchListenerM1078 instanceof bd)) {
                            view.setOnTouchListener(new bd(onTouchListenerM1078, onTouchListener));
                        }
                        break;
                }
                break;
        }
        int i3 = f1373 + 75;
        f1370 = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            super.hashCode();
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static void m1056(View view, MediaPlayer.OnCompletionListener onCompletionListener) {
        int i = f1370 + 89;
        f1373 = i % 128;
        if (i % 2 == 0) {
        }
        m1058(view.getClass(), view, onCompletionListener);
        int i2 = f1370 + 125;
        f1373 = i2 % 128;
        if (i2 % 2 == 0) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m1043(MediaPlayer mediaPlayer, MediaPlayer.OnCompletionListener onCompletionListener) {
        int i = f1370 + 89;
        f1373 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                m1058(MediaPlayer.class, mediaPlayer, onCompletionListener);
                break;
            default:
                m1058(MediaPlayer.class, mediaPlayer, onCompletionListener);
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
        int i2 = f1373 + 49;
        f1370 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static void m1058(Class cls, Object obj, MediaPlayer.OnCompletionListener onCompletionListener) {
        Field field;
        int i = f1370 + 65;
        f1373 = i % 128;
        try {
            if (i % 2 != 0) {
                Field fieldM1065 = m1065(cls, MediaPlayer.OnCompletionListener.class, 0, true, 0, 16, false, 0);
                switch (fieldM1065 != null ? (char) 1 : (char) 0) {
                    case 0:
                        return;
                    default:
                        field = fieldM1065;
                        break;
                }
            } else {
                Field fieldM1066 = m1065(cls, MediaPlayer.OnCompletionListener.class, 0, false, 0, 23, false, 0);
                if (fieldM1066 == null) {
                    return;
                } else {
                    field = fieldM1066;
                }
            }
            MediaPlayer.OnCompletionListener onCompletionListener2 = (MediaPlayer.OnCompletionListener) field.get(obj);
            switch (onCompletionListener2 != null ? '1' : (char) 26) {
                case 26:
                    return;
                default:
                    int i2 = f1370 + 47;
                    f1373 = i2 % 128;
                    if (i2 % 2 == 0) {
                    }
                    if (onCompletionListener2 instanceof bh) {
                        return;
                    }
                    field.set(obj, new bh(onCompletionListener2, onCompletionListener));
                    int i3 = f1373 + 109;
                    f1370 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                    return;
            }
        } catch (Exception e) {
            bo.m976(m1081(12, 21, (char) 14941).intern(), m1081(583, 41, (char) 0).intern(), e, false);
        }
        bo.m976(m1081(12, 21, (char) 14941).intern(), m1081(583, 41, (char) 0).intern(), e, false);
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static AbsListView.OnScrollListener m1072(AbsListView absListView) {
        try {
            Field fieldM1039 = m1039();
            switch (fieldM1039 != null ? (char) 29 : (char) 14) {
                case 29:
                    AbsListView.OnScrollListener onScrollListener = (AbsListView.OnScrollListener) fieldM1039.get(absListView);
                    int i = f1370 + 71;
                    f1373 = i % 128;
                    switch (i % 2 == 0 ? (char) 30 : 'E') {
                        case 'E':
                            return onScrollListener;
                        default:
                            int i2 = 40 / 0;
                            return onScrollListener;
                    }
                default:
                    int i3 = f1373 + 89;
                    f1370 = i3 % 128;
                    if (i3 % 2 != 0) {
                    }
                    return null;
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static Field m1039() {
        try {
            synchronized (bt.class) {
                if (f1369 == null) {
                    Field declaredField = AbsListView.class.getDeclaredField(m1081(663, 17, (char) 2283).intern());
                    f1369 = declaredField;
                    declaredField.setAccessible(true);
                }
            }
            return f1369;
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b A[PHI: r0
      0x004b: PHI (r0v7 java.lang.reflect.Field) = (r0v6 java.lang.reflect.Field), (r0v9 java.lang.reflect.Field) binds: [B:18:0x0048, B:11:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static void m1057(Class cls, d dVar, List<Field> list) {
        Field field;
        Field[] fieldArrM1059 = m1059(cls, dVar.m1096());
        int length = fieldArrM1059.length;
        int i = 0;
        while (i < length) {
            int i2 = f1370 + 77;
            f1373 = i2 % 128;
            switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                case 0:
                    field = fieldArrM1059[i];
                    switch (dVar.mo1092(field) ? '&' : 'F') {
                        case 'F':
                            break;
                        default:
                            field.setAccessible(true);
                            list.add(field);
                            break;
                    }
                    break;
                default:
                    field = fieldArrM1059[i];
                    boolean zMo1092 = dVar.mo1092(field);
                    Object obj = null;
                    super.hashCode();
                    switch (zMo1092 ? (char) 0 : (char) 1) {
                        case 0:
                            field.setAccessible(true);
                            list.add(field);
                            break;
                    }
                    break;
            }
            i++;
            int i3 = f1373 + 45;
            f1370 = i3 % 128;
            if (i3 % 2 != 0) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static Field[] m1059(Class cls, FieldDefinition fieldDefinition) {
        int i;
        int i2 = f1370 + 99;
        f1373 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            case 0:
                if (fieldDefinition != null) {
                    if (fieldDefinition.shouldSearchInSuperclass()) {
                        i = f1370 + 75;
                        f1373 = i % 128;
                        if (i % 2 == 0) {
                        }
                        return m1048(cls, fieldDefinition.shouldSearchInSuperclass(), fieldDefinition.getSuperLevelLimit());
                    }
                }
                return cls.getDeclaredFields();
            default:
                Object obj = null;
                super.hashCode();
                switch (fieldDefinition == null ? (char) 0 : (char) 1) {
                    case 0:
                        break;
                    default:
                        if (fieldDefinition.shouldSearchInSuperclass()) {
                            i = f1370 + 75;
                            f1373 = i % 128;
                            if (i % 2 == 0) {
                            }
                            return m1048(cls, fieldDefinition.shouldSearchInSuperclass(), fieldDefinition.getSuperLevelLimit());
                        }
                        break;
                }
                return cls.getDeclaredFields();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class d {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private FieldDefinition f1390;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private int f1391;

        private d() {
        }

        /* synthetic */ d(byte b) {
            this();
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        public final void m1095(FieldDefinition fieldDefinition) {
            this.f1390 = fieldDefinition;
            this.f1391 = this.f1390.getSkipFields();
        }

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        public final FieldDefinition m1096() {
            return this.f1390;
        }

        /* JADX INFO: renamed from: ˏ */
        public boolean mo1092(Field field) {
            boolean zIsAssignableFrom;
            if (this.f1390 == null || (field.getModifiers() & this.f1390.getModifiersToInclude()) != this.f1390.getModifiersToInclude() || (field.getModifiers() & this.f1390.getModifiersToExclude()) != 0 || this.f1390.getTypesToIgnore().contains(field.getType())) {
                return false;
            }
            if (this.f1390.shouldSearchForExactType()) {
                zIsAssignableFrom = field.getType().equals(this.f1390.getTypeToFind());
            } else {
                zIsAssignableFrom = this.f1390.getTypeToFind().isAssignableFrom(field.getType());
            }
            if (!zIsAssignableFrom) {
                return false;
            }
            if (this.f1391 == 0) {
                return true;
            }
            this.f1391--;
            return false;
        }
    }

    /* JADX WARN: Switch 'out' block B:6:0x0024 for B:9:0x002b already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static void m1069(JSONObject jSONObject) {
        List<String> listM1091 = m1091();
        listM1091.add(bb.f1234);
        listM1091.add(bb.f1233);
        Iterator<String> it = listM1091.iterator();
        int i = f1373 + 23;
        f1370 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
        }
        while (true) {
            switch (it.hasNext() ? (char) 0 : (char) 1) {
                case 0:
                    int i2 = f1370 + 51;
                    f1373 = i2 % 128;
                    switch (i2 % 2 == 0 ? '_' : '1') {
                        case '_':
                            jSONObject.remove(it.next());
                            int i3 = 93 / 0;
                            break;
                        default:
                            jSONObject.remove(it.next());
                            break;
                    }
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Switch 'out' block B:3:0x0019 for B:6:0x0020 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static JSONObject m1054(JSONObject jSONObject) {
        List<String> listM1091 = m1091();
        listM1091.add(bb.f1234);
        listM1091.add(bb.f1233);
        JSONObject jSONObject2 = new JSONObject();
        Iterator<String> it = listM1091.iterator();
        while (true) {
            switch (it.hasNext() ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i = f1373 + 13;
                    f1370 = i % 128;
                    switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                        case 1:
                            String next = it.next();
                            jSONObject2.put(next, jSONObject.opt(next));
                            int i2 = 77 / 0;
                            break;
                        default:
                            String next2 = it.next();
                            try {
                                jSONObject2.put(next2, jSONObject.opt(next2));
                            } catch (JSONException e) {
                            }
                            break;
                    }
                    break;
            }
            return jSONObject2;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static <T> Field m1085(Object obj, Class<T> cls) {
        int i = f1373 + 95;
        f1370 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                return m1065(obj.getClass(), cls, 0, true, 0, 0, false, 0);
            default:
                return m1065(obj.getClass(), cls, 0, true, 0, 1, false, 0);
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static <T> Field m1083(Class cls, Class<T> cls2) {
        int i = f1370 + 39;
        f1373 = i % 128;
        if (i % 2 == 0) {
        }
        Field fieldM1065 = m1065(cls, cls2, 0, true, 0, 0, false, 0);
        int i2 = f1373 + 25;
        f1370 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 22 : 'P') {
            default:
                Object[] objArr = null;
                int length = objArr.length;
            case 'P':
                return fieldM1065;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static <T> Field m1064(Class cls, Class<T> cls2, int i) {
        int i2 = f1370 + 57;
        f1373 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        Field fieldM1065 = m1065(cls, cls2, i, true, 0, 0, false, 0);
        int i3 = f1370 + 17;
        f1373 = i3 % 128;
        switch (i3 % 2 == 0 ? 'F' : 'S') {
            case 'F':
                Object obj = null;
                super.hashCode();
            default:
                return fieldM1065;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static void m1044(View view, MediaPlayer.OnPreparedListener onPreparedListener) {
        try {
            Field fieldM1063 = m1063(VideoView.class, new k.d().setTypeToFind(MediaPlayer.OnPreparedListener.class).build());
            switch (fieldM1063 != null ? (char) 0 : (char) 1) {
                case 1:
                    return;
                default:
                    int i = f1373 + 17;
                    f1370 = i % 128;
                    if (i % 2 != 0) {
                    }
                    MediaPlayer.OnPreparedListener onPreparedListener2 = (MediaPlayer.OnPreparedListener) fieldM1063.get(view);
                    if (onPreparedListener2 != null) {
                        int i2 = f1370 + 113;
                        f1373 = i2 % 128;
                        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
                            case 1:
                                if (onPreparedListener2 instanceof bf) {
                                    return;
                                }
                                break;
                            default:
                                boolean z = onPreparedListener2 instanceof bf;
                                Object obj = null;
                                super.hashCode();
                                if (z) {
                                    return;
                                }
                                break;
                        }
                        fieldM1063.set(view, new bf(onPreparedListener2, onPreparedListener));
                        return;
                    }
                    return;
            }
        } catch (Exception e) {
            bo.m976(m1081(12, 21, (char) 14941).intern(), m1081(624, 39, (char) 17295).intern(), e, false);
        }
        bo.m976(m1081(12, 21, (char) 14941).intern(), m1081(624, 39, (char) 17295).intern(), e, false);
    }

    static void safedk_bt_clinit_516becd72dc8c51510cf49680f2ce636() {
        f1370 = 0;
        f1373 = 1;
        f1372 = -3625373280604731216L;
        char[] cArr = new char[680];
        ByteBuffer.wrap("\u0000:OD\u0087³Þo\u0015\u0002m\u0099\u0000&ä\u0007,Ìu\u001b¾nÆÁ:\u000eò¢«r`\u0000\u0018ÑÑl\u008e]FÙ\u007f¯4\fìÞ¥¨R\u007f\nÌÃ\u009eøf±\bi\u0099&Tß!\u0097î\u0016\bÞ\u008f\u0087_L24ÿý\u001d¢\njøS¹\u0018\tÀÄ\u0089³~j&\u009dc'«Âò\u00159{A´\u0088W×A\u001f¥&èmZµÇüÿ\u000b3S\u009a\u009aË\u0019=\u0084\u0003\fsÄÂ\u009d\u0000V\u001b.Þ\u0000hÈÄ\u0091\u0014Z`\"úë_´\u000fÁZ\töP&\u009bRã\u0081*xu=½Í\u00058Í¿\u0094o_\u0002'Ïî-±:yÈ@\u0089\u000b9Óô\u009a\u0083mZ5\u00adü»ÇD\u008e\u0013V¬\u0019qàM¨Ès\u007f:1\u0002\u008dÕ\u009b\u009c?dò/\u0080ö\u001d\u0000[Èî\u0091PZ=\"ùë^´}\u0000\\È\u009e\u0000sÈß\u0091\u000fZ}\"¬ë\u0011´\r|¤Eò\u000eQÖ\u0083\u009fõh\"0\u0091ùÃÂ;Ð¬\u0018\u001dAÝ\u008a»òq;Ý\u0000RÈö\u0091#Z!\"õë@´\u0015\u0000IÈã\u0091/Z)\"ðë@´\u0011ö\u0016óe\u0000\n\u0000EÈÂ\u0091\u0012Z\u007f\"²ëJ´\u0000l\u0083¤7ýñ6ýNA\u0087ðØ¡\u0010=)\u0012b¹ºaó\u0001\u0004·\\b\u0095\u0003®öç¦?\u001bpÌ\u0089µ\\Ä\u0094fÍ±\u0006Ó~\u001d·°èü \t\u0019PR\u0091\u008a5ÃJ4\u0090lV¥\u0001\u009eò×Ö\u000fm@ ¹Åñ\u0011*·c\u0099[\u0007\u008cVÅç=YvK¯\u0084ç!Øz\u0011\u0097JÇ\u0082h\u0000BÈó\u0000EÈÂ\u0091\u0012Z\u007f\"²ëP´D|µEã\u000eBÖ\u0099\u009fàh40\u0099ùÎÂ7\u008b SÃ\u001c\u0014åb\u00ad©v\u001e?G\u000eÅÆq\u009fãT\u008f,_åëº¸r\u0004KQ\u0000ôØ$\u0091\u000bfÇ>z÷2Ìà\u0085Å]\u0006\u0012ìë\u0094£Dxü1§\t^Þ0\u0097õoV$\u0018ýÄµv\u008adCÈ\u0018\u009fÐ4©ù~\u009e6\u0004\u000fúÄ»\u009cKU\u0018*ôâo»\u001epßHz\u0001\"Ö×¯\u0098g\u0000<´õ¦ÍB\u0082ÿ[ö\u0013\u0013è0¡\u0087y|NU\u0007öß0\u0094bm\u0095\"ÁÞá\u0016UOÂ\u0084¾ü}5Ôj\u008a¢k\u009buÐÐ\b\u0000A;¶êîK'\u000e\u001cöU£\u008d\fÂô;àsR¨Öá\u008bÙ\"\u000egG¤¿sô(-¡ebZD\u0093¶Èá\u0000Ue\u008f\u00ad;ô¬?ÐG\u0013\u008eºÑä\u0019\u0005 \u001bk¾³núB\r\u0084U0\u009cs§\u0092îÉ6Jyþ\u0080ìÈ\u0010\u0013ìZ©b*µ}üæ\u0004oOl\u0096ÊÞxá/(Û\u0000.È\u009a\u0091\u0001Z}\"ºë\u001e´\u001a|ÿE¯\u000eQÖ\u0090\u009fàh30ßùÁÂ>\u008bdSÂ\u001c\u000fåy\u00ad¤v+?\u001f\u0007\u008dÐð\u0099\raÈ*Ëó\u001c»\u0087\u0084\u008eM\r\u0016+Þ\u0099§Np:¤«l\u001f5\u008dþá\u00861O\u0085\u0010ÖØjá?ª\u009arJ;tÌµ\u0094\u0005]~fû/Ø÷T¸\u0095Aå\t6Ò\u0093\u009bÉ£,t`=ÇÅ>\u008e;W\u0098\u001f\u0016 Jé¸²ªz\u001d\u0003¾ÔÉ\u009c2¥Ûnø6~ÿ,\u0080\u009bHO\u001d¯Õ\u001b\u008c\u0080Gü?;ö\u009f©\u009ba~X.\u0013ÐË\u0011\u0082au²-^ä@ß¿\u0096åNC\u0001\u008eøø°%kª\"\u009e\u001a\fÍ`\u0084Â|\b7\u007fîü¦Y\u0099zP\u008d\u000böÃlºÊm¸%o\u001cÛ£ñkm2§ùÎ\u0081\u0016H¬\u0017µß\u0016æ\u0012\u00adåu7<VËÒ\u0093&Z}a\u008f(Óðk¿¼F\u0082\u000e\u0014Õ°\u009cý¤\u000fs\u0012:÷Â \u0089NPÒ\u0000%È\u0082\u0091U\u0000%ãâ+Drá\u0000%È\u0083\u0091$¥wmÐ4t\u0000/x\u009e°\féý\" Z_\u0093êÌ°\u0004H=?vª®`ç\u0017\u0010ÖHm\u00816ºÑ©\fa\u009e8oó%\u008bÎBd\u001d\"ÕÙì\u00ad§8\u007fò6\u0085ÁD\u0099ÿP¤kCÝ_\u0015ÎL;\u0087Qÿ\u00866'i|¡\u0087\u0098ÀÓK\u000b¼BÄµ\u001d\u0000eÈÂ\u0091\u0012Z\u007f\"²ëP´I|¾E \u000eBÖ\u0085\u009fàh,0\u0091ùÃÂ5\u008bOSÞ\u001c-åu\u00ad¤v\u0019?A\u0007\u0093Ðï\u0099]a\u0090*üó%»\u0084\u0084ÉM?\u0016nÞü§\tpc8´\u0001\u0015ÊN\u0092µ[òCê\u008bMÒ\u009d\u0019ða=¨ß÷Æ?1\u0006/MÍ\u0095\nÜo+£s\u001eºL\u0081ºÈÀ\u0010Q_¢¦úî+5\u0096|ÎD\u000f\u0093}ÚÚ\"\u001fi~°½ø\u001aÇK\u000e\u0093Uæ\u009dLä\u009b3ú{!B\u009a\u0089Ý\b\u0086À\u0014\u0099åR¨*Hãé¼¤tWM\u0007\u0006\u0097Þb\u0097\b`ß8~ñ%ÊÞ\u0083\u0099".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 680);
        f1364 = cArr;
        f1367 = new HashMap();
        f1368 = new HashMap();
        f1365 = new HashMap();
        f1361 = new Rect();
        f1366 = "Cnn{9R}";
        int i = f1370 + 57;
        f1373 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static String m1081(int i, int i2, char c) {
        int i3 = f1373 + 103;
        f1370 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        char[] cArr = new char[i2];
        int i4 = 0;
        while (true) {
            switch (i4 < i2 ? (char) 16 : '[') {
                case 16:
                    int i5 = f1370 + 1;
                    f1373 = i5 % 128;
                    if (i5 % 2 == 0) {
                    }
                    cArr[i4] = (char) ((((long) f1364[i + i4]) ^ (((long) i4) * f1372)) ^ ((long) c));
                    i4++;
                    break;
            }
            return new String(cArr);
        }
    }
}
