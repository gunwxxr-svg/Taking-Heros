package com.moat.analytics.mobile.iro;

import android.graphics.Rect;
import android.location.Location;
import android.support.annotation.VisibleForTesting;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
final class y {

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static int f430;

    /* JADX INFO: renamed from: ˏॱ, reason: contains not printable characters */
    private static int f431;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Location f432;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private JSONObject f434;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private Rect f436;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private JSONObject f438;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private Rect f439;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private JSONObject f440;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private Map<String, Object> f433 = new HashMap();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    String f437 = "{}";

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private a f435 = new a();

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/iro/y;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/iro/y;-><clinit>()V");
            safedk_y_clinit_9e5b20ffdd9ee6ec608c8f9a8ceb114d();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/iro/y;-><clinit>()V");
        }
    }

    static void safedk_y_clinit_9e5b20ffdd9ee6ec608c8f9a8ceb114d() {
        f430 = 0;
        f431 = 1;
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class a {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        Rect f441 = new Rect(0, 0, 0, 0);

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        double f442 = 0.0d;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        double f443 = 0.0d;

        a() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class b {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final View f444;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final boolean f445;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        final int f446;

        b(View view, int i, boolean z) {
            this.f444 = view;
            this.f446 = i;
            this.f445 = z;
        }
    }

    y() {
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027 A[Catch: Exception -> 0x0275, FALL_THROUGH, TryCatch #0 {Exception -> 0x0275, blocks: (B:9:0x001d, B:12:0x0024, B:13:0x0027, B:14:0x0034, B:17:0x003b, B:20:0x0042, B:21:0x0045, B:40:0x0077, B:43:0x009b, B:45:0x009f, B:48:0x00ab, B:50:0x00af, B:53:0x00bb, B:55:0x00bf, B:58:0x00dd, B:59:0x00e0, B:60:0x00e5, B:85:0x013b, B:88:0x014d, B:188:0x0339, B:191:0x0345, B:192:0x0348, B:199:0x0368, B:202:0x0374, B:203:0x0377, B:206:0x0381, B:208:0x0386, B:211:0x038e, B:212:0x0391, B:221:0x03c4, B:216:0x03a9, B:186:0x0334, B:89:0x0150, B:92:0x0157, B:93:0x015a, B:94:0x0176, B:102:0x019b, B:105:0x01bb, B:108:0x01c2, B:109:0x01c5, B:110:0x01db, B:113:0x01e2, B:114:0x01e5, B:115:0x01ea, B:122:0x020d, B:246:0x042a, B:129:0x0225, B:132:0x0268, B:133:0x026b, B:260:0x045b, B:263:0x049e, B:261:0x0460, B:241:0x0419, B:244:0x0424, B:288:0x0503, B:238:0x040d, B:235:0x0401, B:104:0x01a5, B:223:0x03c9, B:224:0x03cc, B:227:0x03db, B:228:0x03de, B:231:0x03ee, B:232:0x03f1, B:280:0x04e2, B:183:0x0324, B:176:0x0308, B:170:0x02f6, B:171:0x02f9, B:174:0x0301, B:272:0x04c5, B:163:0x02e4, B:166:0x02eb, B:154:0x02c9, B:156:0x02d0, B:159:0x02d8, B:139:0x028b, B:147:0x02a3, B:150:0x02af, B:151:0x02b2, B:264:0x04a4), top: B:339:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:151:0x02b2 A[Catch: Exception -> 0x0275, PHI: r2
      0x02b2: PHI (r2v23 android.app.Activity) = (r2v22 android.app.Activity), (r2v28 android.app.Activity) binds: [B:267:0x04b0, B:150:0x02af] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0275, blocks: (B:9:0x001d, B:12:0x0024, B:13:0x0027, B:14:0x0034, B:17:0x003b, B:20:0x0042, B:21:0x0045, B:40:0x0077, B:43:0x009b, B:45:0x009f, B:48:0x00ab, B:50:0x00af, B:53:0x00bb, B:55:0x00bf, B:58:0x00dd, B:59:0x00e0, B:60:0x00e5, B:85:0x013b, B:88:0x014d, B:188:0x0339, B:191:0x0345, B:192:0x0348, B:199:0x0368, B:202:0x0374, B:203:0x0377, B:206:0x0381, B:208:0x0386, B:211:0x038e, B:212:0x0391, B:221:0x03c4, B:216:0x03a9, B:186:0x0334, B:89:0x0150, B:92:0x0157, B:93:0x015a, B:94:0x0176, B:102:0x019b, B:105:0x01bb, B:108:0x01c2, B:109:0x01c5, B:110:0x01db, B:113:0x01e2, B:114:0x01e5, B:115:0x01ea, B:122:0x020d, B:246:0x042a, B:129:0x0225, B:132:0x0268, B:133:0x026b, B:260:0x045b, B:263:0x049e, B:261:0x0460, B:241:0x0419, B:244:0x0424, B:288:0x0503, B:238:0x040d, B:235:0x0401, B:104:0x01a5, B:223:0x03c9, B:224:0x03cc, B:227:0x03db, B:228:0x03de, B:231:0x03ee, B:232:0x03f1, B:280:0x04e2, B:183:0x0324, B:176:0x0308, B:170:0x02f6, B:171:0x02f9, B:174:0x0301, B:272:0x04c5, B:163:0x02e4, B:166:0x02eb, B:154:0x02c9, B:156:0x02d0, B:159:0x02d8, B:139:0x028b, B:147:0x02a3, B:150:0x02af, B:151:0x02b2, B:264:0x04a4), top: B:339:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:175:0x0304  */
    /* JADX WARN: Code duplicated, block: B:188:0x0339 A[Catch: Exception -> 0x0275, TryCatch #0 {Exception -> 0x0275, blocks: (B:9:0x001d, B:12:0x0024, B:13:0x0027, B:14:0x0034, B:17:0x003b, B:20:0x0042, B:21:0x0045, B:40:0x0077, B:43:0x009b, B:45:0x009f, B:48:0x00ab, B:50:0x00af, B:53:0x00bb, B:55:0x00bf, B:58:0x00dd, B:59:0x00e0, B:60:0x00e5, B:85:0x013b, B:88:0x014d, B:188:0x0339, B:191:0x0345, B:192:0x0348, B:199:0x0368, B:202:0x0374, B:203:0x0377, B:206:0x0381, B:208:0x0386, B:211:0x038e, B:212:0x0391, B:221:0x03c4, B:216:0x03a9, B:186:0x0334, B:89:0x0150, B:92:0x0157, B:93:0x015a, B:94:0x0176, B:102:0x019b, B:105:0x01bb, B:108:0x01c2, B:109:0x01c5, B:110:0x01db, B:113:0x01e2, B:114:0x01e5, B:115:0x01ea, B:122:0x020d, B:246:0x042a, B:129:0x0225, B:132:0x0268, B:133:0x026b, B:260:0x045b, B:263:0x049e, B:261:0x0460, B:241:0x0419, B:244:0x0424, B:288:0x0503, B:238:0x040d, B:235:0x0401, B:104:0x01a5, B:223:0x03c9, B:224:0x03cc, B:227:0x03db, B:228:0x03de, B:231:0x03ee, B:232:0x03f1, B:280:0x04e2, B:183:0x0324, B:176:0x0308, B:170:0x02f6, B:171:0x02f9, B:174:0x0301, B:272:0x04c5, B:163:0x02e4, B:166:0x02eb, B:154:0x02c9, B:156:0x02d0, B:159:0x02d8, B:139:0x028b, B:147:0x02a3, B:150:0x02af, B:151:0x02b2, B:264:0x04a4), top: B:339:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0344  */
    /* JADX WARN: Code duplicated, block: B:194:0x0355  */
    /* JADX WARN: Code duplicated, block: B:197:0x035c  */
    /* JADX WARN: Code duplicated, block: B:201:0x0372  */
    /* JADX WARN: Code duplicated, block: B:203:0x0377 A[Catch: Exception -> 0x0275, TryCatch #0 {Exception -> 0x0275, blocks: (B:9:0x001d, B:12:0x0024, B:13:0x0027, B:14:0x0034, B:17:0x003b, B:20:0x0042, B:21:0x0045, B:40:0x0077, B:43:0x009b, B:45:0x009f, B:48:0x00ab, B:50:0x00af, B:53:0x00bb, B:55:0x00bf, B:58:0x00dd, B:59:0x00e0, B:60:0x00e5, B:85:0x013b, B:88:0x014d, B:188:0x0339, B:191:0x0345, B:192:0x0348, B:199:0x0368, B:202:0x0374, B:203:0x0377, B:206:0x0381, B:208:0x0386, B:211:0x038e, B:212:0x0391, B:221:0x03c4, B:216:0x03a9, B:186:0x0334, B:89:0x0150, B:92:0x0157, B:93:0x015a, B:94:0x0176, B:102:0x019b, B:105:0x01bb, B:108:0x01c2, B:109:0x01c5, B:110:0x01db, B:113:0x01e2, B:114:0x01e5, B:115:0x01ea, B:122:0x020d, B:246:0x042a, B:129:0x0225, B:132:0x0268, B:133:0x026b, B:260:0x045b, B:263:0x049e, B:261:0x0460, B:241:0x0419, B:244:0x0424, B:288:0x0503, B:238:0x040d, B:235:0x0401, B:104:0x01a5, B:223:0x03c9, B:224:0x03cc, B:227:0x03db, B:228:0x03de, B:231:0x03ee, B:232:0x03f1, B:280:0x04e2, B:183:0x0324, B:176:0x0308, B:170:0x02f6, B:171:0x02f9, B:174:0x0301, B:272:0x04c5, B:163:0x02e4, B:166:0x02eb, B:154:0x02c9, B:156:0x02d0, B:159:0x02d8, B:139:0x028b, B:147:0x02a3, B:150:0x02af, B:151:0x02b2, B:264:0x04a4), top: B:339:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:205:0x037f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0384 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:208:0x0386 A[Catch: Exception -> 0x0275, TryCatch #0 {Exception -> 0x0275, blocks: (B:9:0x001d, B:12:0x0024, B:13:0x0027, B:14:0x0034, B:17:0x003b, B:20:0x0042, B:21:0x0045, B:40:0x0077, B:43:0x009b, B:45:0x009f, B:48:0x00ab, B:50:0x00af, B:53:0x00bb, B:55:0x00bf, B:58:0x00dd, B:59:0x00e0, B:60:0x00e5, B:85:0x013b, B:88:0x014d, B:188:0x0339, B:191:0x0345, B:192:0x0348, B:199:0x0368, B:202:0x0374, B:203:0x0377, B:206:0x0381, B:208:0x0386, B:211:0x038e, B:212:0x0391, B:221:0x03c4, B:216:0x03a9, B:186:0x0334, B:89:0x0150, B:92:0x0157, B:93:0x015a, B:94:0x0176, B:102:0x019b, B:105:0x01bb, B:108:0x01c2, B:109:0x01c5, B:110:0x01db, B:113:0x01e2, B:114:0x01e5, B:115:0x01ea, B:122:0x020d, B:246:0x042a, B:129:0x0225, B:132:0x0268, B:133:0x026b, B:260:0x045b, B:263:0x049e, B:261:0x0460, B:241:0x0419, B:244:0x0424, B:288:0x0503, B:238:0x040d, B:235:0x0401, B:104:0x01a5, B:223:0x03c9, B:224:0x03cc, B:227:0x03db, B:228:0x03de, B:231:0x03ee, B:232:0x03f1, B:280:0x04e2, B:183:0x0324, B:176:0x0308, B:170:0x02f6, B:171:0x02f9, B:174:0x0301, B:272:0x04c5, B:163:0x02e4, B:166:0x02eb, B:154:0x02c9, B:156:0x02d0, B:159:0x02d8, B:139:0x028b, B:147:0x02a3, B:150:0x02af, B:151:0x02b2, B:264:0x04a4), top: B:339:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:210:0x038c  */
    /* JADX WARN: Code duplicated, block: B:214:0x039d  */
    /* JADX WARN: Code duplicated, block: B:218:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:228:0x03de A[Catch: Exception -> 0x0275, TryCatch #0 {Exception -> 0x0275, blocks: (B:9:0x001d, B:12:0x0024, B:13:0x0027, B:14:0x0034, B:17:0x003b, B:20:0x0042, B:21:0x0045, B:40:0x0077, B:43:0x009b, B:45:0x009f, B:48:0x00ab, B:50:0x00af, B:53:0x00bb, B:55:0x00bf, B:58:0x00dd, B:59:0x00e0, B:60:0x00e5, B:85:0x013b, B:88:0x014d, B:188:0x0339, B:191:0x0345, B:192:0x0348, B:199:0x0368, B:202:0x0374, B:203:0x0377, B:206:0x0381, B:208:0x0386, B:211:0x038e, B:212:0x0391, B:221:0x03c4, B:216:0x03a9, B:186:0x0334, B:89:0x0150, B:92:0x0157, B:93:0x015a, B:94:0x0176, B:102:0x019b, B:105:0x01bb, B:108:0x01c2, B:109:0x01c5, B:110:0x01db, B:113:0x01e2, B:114:0x01e5, B:115:0x01ea, B:122:0x020d, B:246:0x042a, B:129:0x0225, B:132:0x0268, B:133:0x026b, B:260:0x045b, B:263:0x049e, B:261:0x0460, B:241:0x0419, B:244:0x0424, B:288:0x0503, B:238:0x040d, B:235:0x0401, B:104:0x01a5, B:223:0x03c9, B:224:0x03cc, B:227:0x03db, B:228:0x03de, B:231:0x03ee, B:232:0x03f1, B:280:0x04e2, B:183:0x0324, B:176:0x0308, B:170:0x02f6, B:171:0x02f9, B:174:0x0301, B:272:0x04c5, B:163:0x02e4, B:166:0x02eb, B:154:0x02c9, B:156:0x02d0, B:159:0x02d8, B:139:0x028b, B:147:0x02a3, B:150:0x02af, B:151:0x02b2, B:264:0x04a4), top: B:339:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:230:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:232:0x03f1 A[Catch: Exception -> 0x0275, TryCatch #0 {Exception -> 0x0275, blocks: (B:9:0x001d, B:12:0x0024, B:13:0x0027, B:14:0x0034, B:17:0x003b, B:20:0x0042, B:21:0x0045, B:40:0x0077, B:43:0x009b, B:45:0x009f, B:48:0x00ab, B:50:0x00af, B:53:0x00bb, B:55:0x00bf, B:58:0x00dd, B:59:0x00e0, B:60:0x00e5, B:85:0x013b, B:88:0x014d, B:188:0x0339, B:191:0x0345, B:192:0x0348, B:199:0x0368, B:202:0x0374, B:203:0x0377, B:206:0x0381, B:208:0x0386, B:211:0x038e, B:212:0x0391, B:221:0x03c4, B:216:0x03a9, B:186:0x0334, B:89:0x0150, B:92:0x0157, B:93:0x015a, B:94:0x0176, B:102:0x019b, B:105:0x01bb, B:108:0x01c2, B:109:0x01c5, B:110:0x01db, B:113:0x01e2, B:114:0x01e5, B:115:0x01ea, B:122:0x020d, B:246:0x042a, B:129:0x0225, B:132:0x0268, B:133:0x026b, B:260:0x045b, B:263:0x049e, B:261:0x0460, B:241:0x0419, B:244:0x0424, B:288:0x0503, B:238:0x040d, B:235:0x0401, B:104:0x01a5, B:223:0x03c9, B:224:0x03cc, B:227:0x03db, B:228:0x03de, B:231:0x03ee, B:232:0x03f1, B:280:0x04e2, B:183:0x0324, B:176:0x0308, B:170:0x02f6, B:171:0x02f9, B:174:0x0301, B:272:0x04c5, B:163:0x02e4, B:166:0x02eb, B:154:0x02c9, B:156:0x02d0, B:159:0x02d8, B:139:0x028b, B:147:0x02a3, B:150:0x02af, B:151:0x02b2, B:264:0x04a4), top: B:339:0x001d }] */
    /* JADX WARN: Code duplicated, block: B:234:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:311:0x0555  */
    /* JADX WARN: Code duplicated, block: B:312:0x0558  */
    /* JADX WARN: Code duplicated, block: B:313:0x055c  */
    /* JADX WARN: Code duplicated, block: B:314:0x055f  */
    /* JADX WARN: Code duplicated, block: B:315:0x0562  */
    /* JADX WARN: Code duplicated, block: B:316:0x0565  */
    /* JADX WARN: Code duplicated, block: B:317:0x0569  */
    /* JADX WARN: Code duplicated, block: B:318:0x056d  */
    /* JADX WARN: Code duplicated, block: B:319:0x0571  */
    /* JADX WARN: Code duplicated, block: B:322:0x057b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0112  */
    /* JADX WARN: Code duplicated, block: B:75:0x0116 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0118  */
    /* JADX WARN: Code duplicated, block: B:78:0x011d  */
    /* JADX WARN: Code duplicated, block: B:81:0x012b  */
    /* JADX WARN: Code duplicated, block: B:83:0x012f  */
    /* JADX WARN: Code duplicated, block: B:87:0x014c  */
    /* JADX WARN: Code duplicated, block: B:93:0x015a A[Catch: Exception -> 0x0275, FALL_THROUGH, TryCatch #0 {Exception -> 0x0275, blocks: (B:9:0x001d, B:12:0x0024, B:13:0x0027, B:14:0x0034, B:17:0x003b, B:20:0x0042, B:21:0x0045, B:40:0x0077, B:43:0x009b, B:45:0x009f, B:48:0x00ab, B:50:0x00af, B:53:0x00bb, B:55:0x00bf, B:58:0x00dd, B:59:0x00e0, B:60:0x00e5, B:85:0x013b, B:88:0x014d, B:188:0x0339, B:191:0x0345, B:192:0x0348, B:199:0x0368, B:202:0x0374, B:203:0x0377, B:206:0x0381, B:208:0x0386, B:211:0x038e, B:212:0x0391, B:221:0x03c4, B:216:0x03a9, B:186:0x0334, B:89:0x0150, B:92:0x0157, B:93:0x015a, B:94:0x0176, B:102:0x019b, B:105:0x01bb, B:108:0x01c2, B:109:0x01c5, B:110:0x01db, B:113:0x01e2, B:114:0x01e5, B:115:0x01ea, B:122:0x020d, B:246:0x042a, B:129:0x0225, B:132:0x0268, B:133:0x026b, B:260:0x045b, B:263:0x049e, B:261:0x0460, B:241:0x0419, B:244:0x0424, B:288:0x0503, B:238:0x040d, B:235:0x0401, B:104:0x01a5, B:223:0x03c9, B:224:0x03cc, B:227:0x03db, B:228:0x03de, B:231:0x03ee, B:232:0x03f1, B:280:0x04e2, B:183:0x0324, B:176:0x0308, B:170:0x02f6, B:171:0x02f9, B:174:0x0301, B:272:0x04c5, B:163:0x02e4, B:166:0x02eb, B:154:0x02c9, B:156:0x02d0, B:159:0x02d8, B:139:0x028b, B:147:0x02a3, B:150:0x02af, B:151:0x02b2, B:264:0x04a4), top: B:339:0x001d }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:146:0x02a0. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:170:0x02f6. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:223:0x03c9. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    final void m390(java.lang.String r19, android.view.View r20) {
        /*
            Method dump skipped, instruction units count: 1760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moat.analytics.mobile.iro.y.m390(java.lang.String, android.view.View):void");
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static float m382(View view) {
        float alpha = view.getAlpha();
        while (true) {
            switch (view != null ? 'S' : 'c') {
                case 'S':
                    switch (view.getParent() != null ? '\r' : (char) 18) {
                        case 18:
                            break;
                        default:
                            switch (((double) alpha) != 0.0d ? 'D' : (char) 5) {
                                case 5:
                                    break;
                                default:
                                    int i = f430 + 121;
                                    f431 = i % 128;
                                    if (i % 2 == 0) {
                                    }
                                    switch (view.getParent() instanceof View ? 'H' : (char) 1) {
                                        case 'H':
                                            int i2 = f430 + 117;
                                            f431 = i2 % 128;
                                            if (i2 % 2 == 0) {
                                            }
                                            alpha *= ((View) view.getParent()).getAlpha();
                                            view = (View) view.getParent();
                                            break;
                                        default:
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
                default:
                    break;
            }
        }
        return alpha;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static Rect m385(View view) {
        switch (view != null ? '\n' : 'Z') {
            case 'Z':
                return new Rect(0, 0, 0, 0);
            default:
                return m388(view);
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static void m386(ArrayDeque<b> arrayDeque, b bVar, boolean z) {
        switch (bVar.f444 instanceof ViewGroup ? '?' : '/') {
            case '/':
                break;
            default:
                int i = f431 + 107;
                f430 = i % 128;
                if (i % 2 != 0) {
                }
                switch (!(bVar.f444 instanceof ListView) ? (char) 1 : (char) 0) {
                    case 1:
                        ViewGroup viewGroup = (ViewGroup) bVar.f444;
                        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                            arrayDeque.add(new b(viewGroup.getChildAt(childCount), bVar.f446 + 1, z));
                        }
                        break;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:105:0x01b5 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x0261  */
    /* JADX WARN: Code duplicated, block: B:177:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:180:0x02b2 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0318  */
    /* JADX WARN: Code duplicated, block: B:231:0x0364  */
    /* JADX WARN: Code duplicated, block: B:232:0x0367  */
    /* JADX WARN: Code duplicated, block: B:233:0x036a  */
    /* JADX WARN: Code duplicated, block: B:234:0x036d  */
    /* JADX WARN: Code duplicated, block: B:235:0x0370  */
    /* JADX WARN: Code duplicated, block: B:248:0x039c  */
    /* JADX WARN: Code duplicated, block: B:249:0x039f  */
    /* JADX WARN: Code duplicated, block: B:250:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:251:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:252:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:267:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0129 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x024e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:273:0x0135 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:274:0x030c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:275:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:276:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:277:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:278:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:280:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:281:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:282:0x0129 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:287:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:303:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:306:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:307:0x00b3 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    /* JADX WARN: Code duplicated, block: B:75:0x011a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0124  */
    /* JADX WARN: Code duplicated, block: B:83:0x0131  */
    /* JADX WARN: Code duplicated, block: B:87:0x0141  */
    /* JADX WARN: Code duplicated, block: B:91:0x0152  */
    /* JADX WARN: Code duplicated, block: B:98:0x019d  */
    /* JADX WARN: Failed to find 'out' block for switch in B:184:0x02c2. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:196:0x02ec. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0012. Please report as an issue. */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    @android.support.annotation.VisibleForTesting
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static boolean m387(android.graphics.Rect r14, @android.support.annotation.NonNull android.view.View r15, java.util.Set<android.graphics.Rect> r16) {
        /*
            Method dump skipped, instruction units count: 1190
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moat.analytics.mobile.iro.y.m387(android.graphics.Rect, android.view.View, java.util.HashSet):boolean");
    }

    /* JADX WARN: Switch 'out' block B:10:0x0030 for B:13:0x0039 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:26:0x00ad for B:29:0x00b5 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:5:0x0021 for B:8:0x0028 already processed. Defaulting to fallback option. */
    @VisibleForTesting
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static int m383(Rect rect, Set<Rect> set) {
        if (set.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(set);
        Collections.sort(arrayList, new Comparator<Rect>() { // from class: com.moat.analytics.mobile.iro.y.2
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Rect rect2, Rect rect3) {
                return Integer.valueOf(rect2.top).compareTo(Integer.valueOf(rect3.top));
            }
        });
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            switch (it.hasNext() ? (char) 1 : (char) 0) {
                case 1:
                    int i = f430 + 101;
                    f431 = i % 128;
                    if (i % 2 == 0) {
                    }
                    Rect rect2 = (Rect) it.next();
                    arrayList2.add(Integer.valueOf(rect2.left));
                    arrayList2.add(Integer.valueOf(rect2.right));
                    break;
            }
            Collections.sort(arrayList2);
            int i2 = 0;
            int iMax = 0;
            while (true) {
                switch (i2 < arrayList2.size() + (-1) ? (char) 0 : (char) 1) {
                    case 0:
                        int i3 = f431 + 99;
                        f430 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        switch (!((Integer) arrayList2.get(i2)).equals(arrayList2.get(i2 + 1)) ? 'a' : '1') {
                            case '1':
                                break;
                            default:
                                Rect rect3 = new Rect(((Integer) arrayList2.get(i2)).intValue(), rect.top, ((Integer) arrayList2.get(i2 + 1)).intValue(), rect.bottom);
                                int i4 = rect.top;
                                Iterator it2 = arrayList.iterator();
                                while (true) {
                                    int i5 = i4;
                                    switch (it2.hasNext() ? '^' : (char) 17) {
                                        case 17:
                                            continue;
                                            break;
                                        default:
                                            Rect rect4 = (Rect) it2.next();
                                            switch (Rect.intersects(rect4, rect3) ? (char) 1 : (char) 0) {
                                                case 1:
                                                    switch (rect4.bottom > i5 ? (char) 3 : '/') {
                                                        case 3:
                                                            iMax += (rect4.bottom - Math.max(i5, rect4.top)) * rect3.width();
                                                            i5 = rect4.bottom;
                                                            break;
                                                    }
                                                    if (rect4.bottom == rect3.bottom) {
                                                    }
                                                    i4 = i5;
                                                    break;
                                                    break;
                                                default:
                                                    i4 = i5;
                                                    break;
                                            }
                                            break;
                                    }
                                }
                                break;
                        }
                        i2++;
                        break;
                }
                return iMax;
            }
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static Map<String, String> m389(Rect rect) {
        HashMap map = new HashMap();
        map.put("x", String.valueOf(rect.left));
        map.put("y", String.valueOf(rect.top));
        map.put(com.my.target.i.WIDTH, String.valueOf(rect.right - rect.left));
        map.put(com.my.target.i.HEIGHT, String.valueOf(rect.bottom - rect.top));
        return map;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static Rect m384(Rect rect, DisplayMetrics displayMetrics) {
        float f = displayMetrics.density;
        switch (f == 0.0f ? (char) 0 : (char) 1) {
            case 1:
                return new Rect(Math.round(rect.left / f), Math.round(rect.top / f), Math.round(rect.right / f), Math.round(rect.bottom / f));
            default:
                return rect;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static Rect m388(View view) {
        int[] iArr = {Integer.MIN_VALUE, Integer.MIN_VALUE};
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }
}
