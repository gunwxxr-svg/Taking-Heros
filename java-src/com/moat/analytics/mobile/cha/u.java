package com.moat.analytics.mobile.cha;

import android.app.Activity;
import android.graphics.Rect;
import android.location.Location;
import android.os.Build;
import android.support.annotation.VisibleForTesting;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import com.ironsource.sdk.constants.LocationConst;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class u {

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static int f207;

    /* JADX INFO: renamed from: ˋॱ, reason: contains not printable characters */
    private static int f208;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private Location f209;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private JSONObject f210;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private Rect f211;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private JSONObject f212;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private JSONObject f213;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Rect f214;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private Map<String, Object> f217 = new HashMap();

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    String f216 = "{}";

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private c f215 = new c();

    static {
        Logger.d("MoatAnalytics|SafeDK: Execution> Lcom/moat/analytics/mobile/cha/u;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.moat.analytics")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.moat.analytics", "Lcom/moat/analytics/mobile/cha/u;-><clinit>()V");
            safedk_u_clinit_ecbf26cdbf6c0f1d60e3d9889c3d380c();
            startTimeStats.stopMeasure("Lcom/moat/analytics/mobile/cha/u;-><clinit>()V");
        }
    }

    static void safedk_u_clinit_ecbf26cdbf6c0f1d60e3d9889c3d380c() {
        f207 = 0;
        f208 = 1;
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class c {

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        Rect f224 = new Rect(0, 0, 0, 0);

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        double f223 = 0.0d;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        double f225 = 0.0d;

        c() {
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class a {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final Rect f218;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final View f219;

        a(View view, a aVar) {
            this.f219 = view;
            if (aVar == null) {
                this.f218 = u.m205(view);
                return;
            }
            int i = aVar.f218.left;
            int i2 = aVar.f218.top;
            int left = i + view.getLeft();
            int top = i2 + view.getTop();
            this.f218 = new Rect(left, top, view.getWidth() + left, view.getHeight() + top);
        }
    }

    u() {
    }

    /* JADX WARN: Code duplicated, block: B:143:0x027a A[Catch: Exception -> 0x03c1, PHI: r2
      0x027a: PHI (r2v288 android.app.Activity) = (r2v287 android.app.Activity), (r2v293 android.app.Activity) binds: [B:142:0x0277, B:26:0x0055] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {Exception -> 0x03c1, blocks: (B:8:0x001b, B:15:0x0031, B:23:0x004a, B:26:0x0055, B:143:0x027a, B:28:0x0065, B:44:0x0090, B:47:0x0098, B:51:0x00a1, B:52:0x00a4, B:55:0x00ac, B:59:0x00b4, B:60:0x00b7, B:61:0x00bc, B:64:0x00e1, B:66:0x00e5, B:69:0x00f2, B:71:0x00f6, B:74:0x0103, B:76:0x0107, B:79:0x0126, B:80:0x0129, B:81:0x0133, B:84:0x0144, B:85:0x0147, B:91:0x015d, B:93:0x016b, B:96:0x017a, B:97:0x017d, B:100:0x01a7, B:106:0x01c8, B:109:0x01e8, B:112:0x01f0, B:113:0x01f3, B:116:0x0213, B:122:0x0229, B:125:0x0234, B:127:0x023c, B:134:0x0260, B:137:0x0267, B:238:0x03e6, B:241:0x042a, B:245:0x0432, B:249:0x043b, B:250:0x043e, B:251:0x0443, B:253:0x0450, B:252:0x0446, B:126:0x0237, B:115:0x01fd, B:108:0x01d2, B:233:0x03d1, B:236:0x03e1, B:99:0x018b, B:200:0x0347, B:203:0x035a, B:205:0x035f, B:208:0x036b, B:209:0x036e, B:210:0x0376, B:213:0x037f, B:215:0x0384, B:218:0x0391, B:219:0x0394, B:226:0x03b3, B:227:0x03b5, B:232:0x03cd, B:276:0x04d9, B:177:0x02fa, B:264:0x04aa, B:160:0x02c2, B:259:0x049d, B:262:0x04a5, B:150:0x029f, B:139:0x026b, B:142:0x0277, B:27:0x0058), top: B:329:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:205:0x035f A[Catch: Exception -> 0x03c1, PHI: r5
      0x035f: PHI (r5v10 android.graphics.Rect) = (r5v9 android.graphics.Rect), (r5v12 android.graphics.Rect) binds: [B:279:0x04eb, B:203:0x035a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x03c1, blocks: (B:8:0x001b, B:15:0x0031, B:23:0x004a, B:26:0x0055, B:143:0x027a, B:28:0x0065, B:44:0x0090, B:47:0x0098, B:51:0x00a1, B:52:0x00a4, B:55:0x00ac, B:59:0x00b4, B:60:0x00b7, B:61:0x00bc, B:64:0x00e1, B:66:0x00e5, B:69:0x00f2, B:71:0x00f6, B:74:0x0103, B:76:0x0107, B:79:0x0126, B:80:0x0129, B:81:0x0133, B:84:0x0144, B:85:0x0147, B:91:0x015d, B:93:0x016b, B:96:0x017a, B:97:0x017d, B:100:0x01a7, B:106:0x01c8, B:109:0x01e8, B:112:0x01f0, B:113:0x01f3, B:116:0x0213, B:122:0x0229, B:125:0x0234, B:127:0x023c, B:134:0x0260, B:137:0x0267, B:238:0x03e6, B:241:0x042a, B:245:0x0432, B:249:0x043b, B:250:0x043e, B:251:0x0443, B:253:0x0450, B:252:0x0446, B:126:0x0237, B:115:0x01fd, B:108:0x01d2, B:233:0x03d1, B:236:0x03e1, B:99:0x018b, B:200:0x0347, B:203:0x035a, B:205:0x035f, B:208:0x036b, B:209:0x036e, B:210:0x0376, B:213:0x037f, B:215:0x0384, B:218:0x0391, B:219:0x0394, B:226:0x03b3, B:227:0x03b5, B:232:0x03cd, B:276:0x04d9, B:177:0x02fa, B:264:0x04aa, B:160:0x02c2, B:259:0x049d, B:262:0x04a5, B:150:0x029f, B:139:0x026b, B:142:0x0277, B:27:0x0058), top: B:329:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:207:0x036a  */
    /* JADX WARN: Code duplicated, block: B:209:0x036e A[Catch: Exception -> 0x03c1, TryCatch #0 {Exception -> 0x03c1, blocks: (B:8:0x001b, B:15:0x0031, B:23:0x004a, B:26:0x0055, B:143:0x027a, B:28:0x0065, B:44:0x0090, B:47:0x0098, B:51:0x00a1, B:52:0x00a4, B:55:0x00ac, B:59:0x00b4, B:60:0x00b7, B:61:0x00bc, B:64:0x00e1, B:66:0x00e5, B:69:0x00f2, B:71:0x00f6, B:74:0x0103, B:76:0x0107, B:79:0x0126, B:80:0x0129, B:81:0x0133, B:84:0x0144, B:85:0x0147, B:91:0x015d, B:93:0x016b, B:96:0x017a, B:97:0x017d, B:100:0x01a7, B:106:0x01c8, B:109:0x01e8, B:112:0x01f0, B:113:0x01f3, B:116:0x0213, B:122:0x0229, B:125:0x0234, B:127:0x023c, B:134:0x0260, B:137:0x0267, B:238:0x03e6, B:241:0x042a, B:245:0x0432, B:249:0x043b, B:250:0x043e, B:251:0x0443, B:253:0x0450, B:252:0x0446, B:126:0x0237, B:115:0x01fd, B:108:0x01d2, B:233:0x03d1, B:236:0x03e1, B:99:0x018b, B:200:0x0347, B:203:0x035a, B:205:0x035f, B:208:0x036b, B:209:0x036e, B:210:0x0376, B:213:0x037f, B:215:0x0384, B:218:0x0391, B:219:0x0394, B:226:0x03b3, B:227:0x03b5, B:232:0x03cd, B:276:0x04d9, B:177:0x02fa, B:264:0x04aa, B:160:0x02c2, B:259:0x049d, B:262:0x04a5, B:150:0x029f, B:139:0x026b, B:142:0x0277, B:27:0x0058), top: B:329:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:212:0x037e  */
    /* JADX WARN: Code duplicated, block: B:214:0x0382 A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:215:0x0384 A[Catch: Exception -> 0x03c1, TryCatch #0 {Exception -> 0x03c1, blocks: (B:8:0x001b, B:15:0x0031, B:23:0x004a, B:26:0x0055, B:143:0x027a, B:28:0x0065, B:44:0x0090, B:47:0x0098, B:51:0x00a1, B:52:0x00a4, B:55:0x00ac, B:59:0x00b4, B:60:0x00b7, B:61:0x00bc, B:64:0x00e1, B:66:0x00e5, B:69:0x00f2, B:71:0x00f6, B:74:0x0103, B:76:0x0107, B:79:0x0126, B:80:0x0129, B:81:0x0133, B:84:0x0144, B:85:0x0147, B:91:0x015d, B:93:0x016b, B:96:0x017a, B:97:0x017d, B:100:0x01a7, B:106:0x01c8, B:109:0x01e8, B:112:0x01f0, B:113:0x01f3, B:116:0x0213, B:122:0x0229, B:125:0x0234, B:127:0x023c, B:134:0x0260, B:137:0x0267, B:238:0x03e6, B:241:0x042a, B:245:0x0432, B:249:0x043b, B:250:0x043e, B:251:0x0443, B:253:0x0450, B:252:0x0446, B:126:0x0237, B:115:0x01fd, B:108:0x01d2, B:233:0x03d1, B:236:0x03e1, B:99:0x018b, B:200:0x0347, B:203:0x035a, B:205:0x035f, B:208:0x036b, B:209:0x036e, B:210:0x0376, B:213:0x037f, B:215:0x0384, B:218:0x0391, B:219:0x0394, B:226:0x03b3, B:227:0x03b5, B:232:0x03cd, B:276:0x04d9, B:177:0x02fa, B:264:0x04aa, B:160:0x02c2, B:259:0x049d, B:262:0x04a5, B:150:0x029f, B:139:0x026b, B:142:0x0277, B:27:0x0058), top: B:329:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0390  */
    /* JADX WARN: Code duplicated, block: B:219:0x0394 A[Catch: Exception -> 0x03c1, TRY_LEAVE, TryCatch #0 {Exception -> 0x03c1, blocks: (B:8:0x001b, B:15:0x0031, B:23:0x004a, B:26:0x0055, B:143:0x027a, B:28:0x0065, B:44:0x0090, B:47:0x0098, B:51:0x00a1, B:52:0x00a4, B:55:0x00ac, B:59:0x00b4, B:60:0x00b7, B:61:0x00bc, B:64:0x00e1, B:66:0x00e5, B:69:0x00f2, B:71:0x00f6, B:74:0x0103, B:76:0x0107, B:79:0x0126, B:80:0x0129, B:81:0x0133, B:84:0x0144, B:85:0x0147, B:91:0x015d, B:93:0x016b, B:96:0x017a, B:97:0x017d, B:100:0x01a7, B:106:0x01c8, B:109:0x01e8, B:112:0x01f0, B:113:0x01f3, B:116:0x0213, B:122:0x0229, B:125:0x0234, B:127:0x023c, B:134:0x0260, B:137:0x0267, B:238:0x03e6, B:241:0x042a, B:245:0x0432, B:249:0x043b, B:250:0x043e, B:251:0x0443, B:253:0x0450, B:252:0x0446, B:126:0x0237, B:115:0x01fd, B:108:0x01d2, B:233:0x03d1, B:236:0x03e1, B:99:0x018b, B:200:0x0347, B:203:0x035a, B:205:0x035f, B:208:0x036b, B:209:0x036e, B:210:0x0376, B:213:0x037f, B:215:0x0384, B:218:0x0391, B:219:0x0394, B:226:0x03b3, B:227:0x03b5, B:232:0x03cd, B:276:0x04d9, B:177:0x02fa, B:264:0x04aa, B:160:0x02c2, B:259:0x049d, B:262:0x04a5, B:150:0x029f, B:139:0x026b, B:142:0x0277, B:27:0x0058), top: B:329:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:221:0x039c  */
    /* JADX WARN: Code duplicated, block: B:223:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:231:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:27:0x0058 A[Catch: Exception -> 0x03c1, FALL_THROUGH, TryCatch #0 {Exception -> 0x03c1, blocks: (B:8:0x001b, B:15:0x0031, B:23:0x004a, B:26:0x0055, B:143:0x027a, B:28:0x0065, B:44:0x0090, B:47:0x0098, B:51:0x00a1, B:52:0x00a4, B:55:0x00ac, B:59:0x00b4, B:60:0x00b7, B:61:0x00bc, B:64:0x00e1, B:66:0x00e5, B:69:0x00f2, B:71:0x00f6, B:74:0x0103, B:76:0x0107, B:79:0x0126, B:80:0x0129, B:81:0x0133, B:84:0x0144, B:85:0x0147, B:91:0x015d, B:93:0x016b, B:96:0x017a, B:97:0x017d, B:100:0x01a7, B:106:0x01c8, B:109:0x01e8, B:112:0x01f0, B:113:0x01f3, B:116:0x0213, B:122:0x0229, B:125:0x0234, B:127:0x023c, B:134:0x0260, B:137:0x0267, B:238:0x03e6, B:241:0x042a, B:245:0x0432, B:249:0x043b, B:250:0x043e, B:251:0x0443, B:253:0x0450, B:252:0x0446, B:126:0x0237, B:115:0x01fd, B:108:0x01d2, B:233:0x03d1, B:236:0x03e1, B:99:0x018b, B:200:0x0347, B:203:0x035a, B:205:0x035f, B:208:0x036b, B:209:0x036e, B:210:0x0376, B:213:0x037f, B:215:0x0384, B:218:0x0391, B:219:0x0394, B:226:0x03b3, B:227:0x03b5, B:232:0x03cd, B:276:0x04d9, B:177:0x02fa, B:264:0x04aa, B:160:0x02c2, B:259:0x049d, B:262:0x04a5, B:150:0x029f, B:139:0x026b, B:142:0x0277, B:27:0x0058), top: B:329:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:305:0x0548  */
    /* JADX WARN: Code duplicated, block: B:306:0x054b  */
    /* JADX WARN: Code duplicated, block: B:307:0x054e  */
    /* JADX WARN: Code duplicated, block: B:308:0x0551  */
    /* JADX WARN: Code duplicated, block: B:311:0x055b  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:95:0x0179  */
    /* JADX WARN: Code duplicated, block: B:97:0x017d A[Catch: Exception -> 0x03c1, TryCatch #0 {Exception -> 0x03c1, blocks: (B:8:0x001b, B:15:0x0031, B:23:0x004a, B:26:0x0055, B:143:0x027a, B:28:0x0065, B:44:0x0090, B:47:0x0098, B:51:0x00a1, B:52:0x00a4, B:55:0x00ac, B:59:0x00b4, B:60:0x00b7, B:61:0x00bc, B:64:0x00e1, B:66:0x00e5, B:69:0x00f2, B:71:0x00f6, B:74:0x0103, B:76:0x0107, B:79:0x0126, B:80:0x0129, B:81:0x0133, B:84:0x0144, B:85:0x0147, B:91:0x015d, B:93:0x016b, B:96:0x017a, B:97:0x017d, B:100:0x01a7, B:106:0x01c8, B:109:0x01e8, B:112:0x01f0, B:113:0x01f3, B:116:0x0213, B:122:0x0229, B:125:0x0234, B:127:0x023c, B:134:0x0260, B:137:0x0267, B:238:0x03e6, B:241:0x042a, B:245:0x0432, B:249:0x043b, B:250:0x043e, B:251:0x0443, B:253:0x0450, B:252:0x0446, B:126:0x0237, B:115:0x01fd, B:108:0x01d2, B:233:0x03d1, B:236:0x03e1, B:99:0x018b, B:200:0x0347, B:203:0x035a, B:205:0x035f, B:208:0x036b, B:209:0x036e, B:210:0x0376, B:213:0x037f, B:215:0x0384, B:218:0x0391, B:219:0x0394, B:226:0x03b3, B:227:0x03b5, B:232:0x03cd, B:276:0x04d9, B:177:0x02fa, B:264:0x04aa, B:160:0x02c2, B:259:0x049d, B:262:0x04a5, B:150:0x029f, B:139:0x026b, B:142:0x0277, B:27:0x0058), top: B:329:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:99:0x018b A[Catch: Exception -> 0x03c1, FALL_THROUGH, TryCatch #0 {Exception -> 0x03c1, blocks: (B:8:0x001b, B:15:0x0031, B:23:0x004a, B:26:0x0055, B:143:0x027a, B:28:0x0065, B:44:0x0090, B:47:0x0098, B:51:0x00a1, B:52:0x00a4, B:55:0x00ac, B:59:0x00b4, B:60:0x00b7, B:61:0x00bc, B:64:0x00e1, B:66:0x00e5, B:69:0x00f2, B:71:0x00f6, B:74:0x0103, B:76:0x0107, B:79:0x0126, B:80:0x0129, B:81:0x0133, B:84:0x0144, B:85:0x0147, B:91:0x015d, B:93:0x016b, B:96:0x017a, B:97:0x017d, B:100:0x01a7, B:106:0x01c8, B:109:0x01e8, B:112:0x01f0, B:113:0x01f3, B:116:0x0213, B:122:0x0229, B:125:0x0234, B:127:0x023c, B:134:0x0260, B:137:0x0267, B:238:0x03e6, B:241:0x042a, B:245:0x0432, B:249:0x043b, B:250:0x043e, B:251:0x0443, B:253:0x0450, B:252:0x0446, B:126:0x0237, B:115:0x01fd, B:108:0x01d2, B:233:0x03d1, B:236:0x03e1, B:99:0x018b, B:200:0x0347, B:203:0x035a, B:205:0x035f, B:208:0x036b, B:209:0x036e, B:210:0x0376, B:213:0x037f, B:215:0x0384, B:218:0x0391, B:219:0x0394, B:226:0x03b3, B:227:0x03b5, B:232:0x03cd, B:276:0x04d9, B:177:0x02fa, B:264:0x04aa, B:160:0x02c2, B:259:0x049d, B:262:0x04a5, B:150:0x029f, B:139:0x026b, B:142:0x0277, B:27:0x0058), top: B:329:0x001b }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:159:0x02bf. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:22:0x0047. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:43:0x008d. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r2v116, types: [java.util.HashSet, java.util.Set<android.graphics.Rect>] */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    final void m207(String str, View view) {
        DisplayMetrics displayMetrics;
        boolean z;
        boolean z2;
        boolean z3;
        float fM197;
        int i;
        int i2;
        int i3;
        Rect rectM205;
        Rect rect;
        int iHeight;
        char c2;
        char c3;
        b bVarM201;
        char c4;
        int iM198;
        char c5;
        int i4;
        boolean z4;
        HashMap map;
        JSONObject jSONObject;
        char c6;
        Activity activity;
        HashMap map2 = new HashMap();
        String string = "{}";
        boolean z5 = false;
        switch (view != null ? (char) 1 : (char) 0) {
            case 0:
                break;
            default:
                int i5 = f207 + 5;
                f208 = i5 % 128;
                if (i5 % 2 == 0) {
                }
                try {
                    switch (Build.VERSION.SDK_INT >= 17 ? (char) 0 : (char) 1) {
                        default:
                            int i6 = f208 + 113;
                            f207 = i6 % 128;
                            if (i6 % 2 != 0) {
                            }
                            switch (com.moat.analytics.mobile.cha.c.f42 != null ? '9' : (char) 25) {
                                default:
                                    int i7 = f207 + 57;
                                    f208 = i7 % 128;
                                    switch (i7 % 2 == 0 ? (char) 1 : (char) 0) {
                                        case 0:
                                            activity = com.moat.analytics.mobile.cha.c.f42.get();
                                            switch (activity != null ? '<' : '0') {
                                                case '0':
                                                    break;
                                                default:
                                                    DisplayMetrics displayMetrics2 = new DisplayMetrics();
                                                    activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics2);
                                                    displayMetrics = displayMetrics2;
                                                    break;
                                            }
                                            break;
                                        default:
                                            activity = com.moat.analytics.mobile.cha.c.f42.get();
                                            switch (activity != null ? (char) 1 : (char) 0) {
                                                case 1:
                                                    DisplayMetrics displayMetrics3 = new DisplayMetrics();
                                                    activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics3);
                                                    displayMetrics = displayMetrics3;
                                                    break;
                                            }
                                            break;
                                    }
                                case 25:
                                    displayMetrics = view.getContext().getResources().getDisplayMetrics();
                                    break;
                            }
                        case 1:
                            displayMetrics = view.getContext().getResources().getDisplayMetrics();
                            break;
                    }
                    switch (Build.VERSION.SDK_INT >= 19 ? (char) 0 : (char) 1) {
                        case 0:
                            int i8 = f207 + 51;
                            f208 = i8 % 128;
                            if (i8 % 2 == 0) {
                            }
                            switch (view != null ? (char) 1 : (char) 0) {
                                default:
                                    switch (view.isAttachedToWindow() ? (char) 1 : (char) 0) {
                                        case 1:
                                            int i9 = f208 + 69;
                                            f207 = i9 % 128;
                                            if (i9 % 2 != 0) {
                                            }
                                            z = true;
                                            break;
                                    }
                                case 0:
                                    z = false;
                                    break;
                            }
                            break;
                        default:
                            switch (view != null ? '9' : '\t') {
                                case '9':
                                    int i10 = f208 + 45;
                                    f207 = i10 % 128;
                                    switch (i10 % 2 != 0 ? (char) 1 : 'A') {
                                        case 1:
                                            switch (view.getWindowToken() != null ? 'Z' : (char) 20) {
                                                case 'Z':
                                                    z = true;
                                                    break;
                                                default:
                                                    break;
                                            }
                                            break;
                                        default:
                                            switch (view.getWindowToken() != null ? '[' : 'E') {
                                                case 'E':
                                                    break;
                                                default:
                                                    z = true;
                                                    break;
                                            }
                                            break;
                                    }
                                default:
                                    z = false;
                                    break;
                            }
                            break;
                    }
                    switch (view != null ? '6' : '%') {
                        default:
                            int i11 = f208 + 101;
                            f207 = i11 % 128;
                            switch (i11 % 2 != 0 ? '[' : (char) 31) {
                                case '[':
                                    switch (view.hasWindowFocus() ? (char) 1 : (char) 0) {
                                        case 1:
                                            z2 = true;
                                            break;
                                    }
                                    break;
                                default:
                                    switch (view.hasWindowFocus() ? (char) 14 : (char) 16) {
                                        case 16:
                                            break;
                                        default:
                                            z2 = true;
                                            break;
                                    }
                                    break;
                            }
                        case '%':
                            z2 = false;
                            break;
                    }
                    switch (view != null ? 'R' : (char) 4) {
                        default:
                            switch (!view.isShown() ? '@' : '%') {
                                case '%':
                                    z3 = false;
                                    break;
                            }
                        case 4:
                            z3 = true;
                            break;
                    }
                    switch (view == null ? (char) 1 : (char) 0) {
                        case 1:
                            fM197 = 0.0f;
                            break;
                        default:
                            fM197 = m197(view);
                            break;
                    }
                    map2.put("dr", Float.valueOf(displayMetrics.density));
                    map2.put("dv", Double.valueOf(r.m174()));
                    map2.put("adKey", str);
                    switch (z ? (char) 23 : (char) 30) {
                        case 23:
                            int i12 = f208 + 89;
                            f207 = i12 % 128;
                            switch (i12 % 2 != 0 ? '.' : 'O') {
                                case 'O':
                                    i = 1;
                                    break;
                                default:
                                    i = 1;
                                    break;
                            }
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    map2.put("isAttached", Integer.valueOf(i));
                    switch (z2 ? 'U' : (char) 1) {
                        case 'U':
                            int i13 = f207 + 19;
                            f208 = i13 % 128;
                            if (i13 % 2 == 0) {
                            }
                            i2 = 1;
                            break;
                        default:
                            i2 = 0;
                            break;
                    }
                    map2.put("inFocus", Integer.valueOf(i2));
                    switch (z3 ? '0' : '*') {
                        case '0':
                            int i14 = f208 + 27;
                            f207 = i14 % 128;
                            switch (i14 % 2 != 0 ? (char) 1 : (char) 0) {
                                case 1:
                                    i3 = 1;
                                    break;
                                default:
                                    i3 = 1;
                                    break;
                            }
                            break;
                        default:
                            i3 = 0;
                            break;
                    }
                    map2.put("isHidden", Integer.valueOf(i3));
                    map2.put("opacity", Float.valueOf(fM197));
                    Rect rect2 = new Rect(0, 0, displayMetrics.widthPixels, displayMetrics.heightPixels);
                    switch (view != null ? 'X' : '9') {
                        case 'X':
                            rectM205 = m205(view);
                            break;
                        default:
                            rectM205 = new Rect(0, 0, 0, 0);
                            break;
                    }
                    c cVar = new c();
                    int iHeight2 = rectM205.height() * rectM205.width();
                    switch (view != null ? (char) 5 : 'J') {
                        case 5:
                            int i15 = f208 + 21;
                            f207 = i15 % 128;
                            if (i15 % 2 != 0) {
                            }
                            switch (z ? 'C' : 'V') {
                                case 'V':
                                    break;
                                default:
                                    switch (z2 ? '\n' : '(') {
                                        case '(':
                                            break;
                                        default:
                                            int i16 = f207 + 87;
                                            f208 = i16 % 128;
                                            if (i16 % 2 == 0) {
                                            }
                                            switch (!z3 ? ')' : 'N') {
                                                case 'N':
                                                    break;
                                                default:
                                                    switch (iHeight2 > 0 ? (char) 1 : '\r') {
                                                        case 1:
                                                            int i17 = f208 + 101;
                                                            f207 = i17 % 128;
                                                            switch (i17 % 2 != 0 ? '&' : '9') {
                                                                case '&':
                                                                    rect = new Rect(0, 0, 0, 0);
                                                                    switch (m202(view, rect) ? (char) 1 : (char) 0) {
                                                                        case 1:
                                                                            iHeight = rect.height() * rect.width();
                                                                            if (iHeight < iHeight2) {
                                                                                c2 = 1;
                                                                            } else {
                                                                                c2 = 0;
                                                                            }
                                                                            switch (c2) {
                                                                                case 0:
                                                                                    break;
                                                                                default:
                                                                                    com.moat.analytics.mobile.cha.a.m34("VisibilityInfo", null, "Ad is clipped");
                                                                                    break;
                                                                            }
                                                                            if (view.getRootView() instanceof ViewGroup) {
                                                                                c3 = 1;
                                                                            } else {
                                                                                c3 = 0;
                                                                            }
                                                                            switch (c3) {
                                                                                case 1:
                                                                                    cVar.f224 = rect;
                                                                                    bVarM201 = m201(rect, view);
                                                                                    if (bVarM201.f220) {
                                                                                        c4 = 1;
                                                                                    } else {
                                                                                        c4 = 0;
                                                                                    }
                                                                                    switch (c4) {
                                                                                        case 1:
                                                                                            cVar.f225 = 1.0d;
                                                                                            break;
                                                                                        default:
                                                                                            iM198 = m198(rect, (Set<Rect>) bVarM201.f221);
                                                                                            if (iM198 > 0) {
                                                                                                c5 = 'Z';
                                                                                            } else {
                                                                                                c5 = 4;
                                                                                            }
                                                                                            switch (c5) {
                                                                                                case 4:
                                                                                                    break;
                                                                                                default:
                                                                                                    i4 = f208 + 35;
                                                                                                    f207 = i4 % 128;
                                                                                                    if (i4 % 2 != 0) {
                                                                                                    }
                                                                                                    cVar.f225 = ((double) iM198) / ((double) iHeight);
                                                                                                    break;
                                                                                            }
                                                                                            cVar.f223 = ((double) (iHeight - iM198)) / ((double) iHeight2);
                                                                                            break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                                default:
                                                                    rect = new Rect(0, 0, 0, 0);
                                                                    switch (m202(view, rect) ? '\t' : '1') {
                                                                        case '\t':
                                                                            iHeight = rect.height() * rect.width();
                                                                            if (iHeight < iHeight2) {
                                                                                c2 = 1;
                                                                            } else {
                                                                                c2 = 0;
                                                                            }
                                                                            switch (c2) {
                                                                                case 0:
                                                                                    break;
                                                                                default:
                                                                                    com.moat.analytics.mobile.cha.a.m34("VisibilityInfo", null, "Ad is clipped");
                                                                                    break;
                                                                            }
                                                                            if (view.getRootView() instanceof ViewGroup) {
                                                                                c3 = 1;
                                                                            } else {
                                                                                c3 = 0;
                                                                            }
                                                                            switch (c3) {
                                                                                case 1:
                                                                                    cVar.f224 = rect;
                                                                                    bVarM201 = m201(rect, view);
                                                                                    if (bVarM201.f220) {
                                                                                        c4 = 1;
                                                                                    } else {
                                                                                        c4 = 0;
                                                                                    }
                                                                                    switch (c4) {
                                                                                        case 1:
                                                                                            cVar.f225 = 1.0d;
                                                                                            break;
                                                                                        default:
                                                                                            iM198 = m198(rect, (Set<Rect>) bVarM201.f221);
                                                                                            if (iM198 > 0) {
                                                                                                c5 = 'Z';
                                                                                            } else {
                                                                                                c5 = 4;
                                                                                            }
                                                                                            switch (c5) {
                                                                                                case 4:
                                                                                                    break;
                                                                                                default:
                                                                                                    i4 = f208 + 35;
                                                                                                    f207 = i4 % 128;
                                                                                                    if (i4 % 2 != 0) {
                                                                                                    }
                                                                                                    cVar.f225 = ((double) iM198) / ((double) iHeight);
                                                                                                    break;
                                                                                            }
                                                                                            cVar.f223 = ((double) (iHeight - iM198)) / ((double) iHeight2);
                                                                                            break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    switch (this.f213 != null ? (char) 1 : (char) 0) {
                        default:
                            int i18 = f208 + 39;
                            f207 = i18 % 128;
                            if (i18 % 2 != 0) {
                                if (cVar.f223 == this.f215.f223) {
                                    if (cVar.f224.equals(this.f215.f224)) {
                                        c6 = 1;
                                    } else {
                                        c6 = 0;
                                    }
                                    switch (c6) {
                                        default:
                                            if (cVar.f225 != this.f215.f225) {
                                            }
                                        case 0:
                                            this.f215 = cVar;
                                            this.f213 = new JSONObject(m204(m199(this.f215.f224, displayMetrics)));
                                            z5 = true;
                                            break;
                                    }
                                }
                            } else {
                                switch (cVar.f223 == this.f215.f223 ? '&' : 'G') {
                                    case 'G':
                                        break;
                                    default:
                                        if (cVar.f224.equals(this.f215.f224)) {
                                            c6 = 1;
                                        } else {
                                            c6 = 0;
                                        }
                                        switch (c6) {
                                            default:
                                                if (cVar.f225 != this.f215.f225) {
                                                }
                                            case 0:
                                                this.f215 = cVar;
                                                this.f213 = new JSONObject(m204(m199(this.f215.f224, displayMetrics)));
                                                z5 = true;
                                                break;
                                        }
                                        break;
                                }
                            }
                        case 0:
                            this.f215 = cVar;
                            this.f213 = new JSONObject(m204(m199(this.f215.f224, displayMetrics)));
                            z5 = true;
                            break;
                    }
                    map2.put("coveredPercent", Double.valueOf(cVar.f225));
                    switch (this.f212 != null ? (char) 1 : (char) 0) {
                        default:
                            int i19 = f208 + 37;
                            f207 = i19 % 128;
                            if (i19 % 2 != 0) {
                            }
                            if (!rect2.equals(this.f214)) {
                            }
                        case 0:
                            this.f214 = rect2;
                            this.f212 = new JSONObject(m204(m199(rect2, displayMetrics)));
                            z5 = true;
                            break;
                    }
                    switch (this.f210 != null ? (char) 18 : 'G') {
                        default:
                            if (!rectM205.equals(this.f211)) {
                            }
                        case 'G':
                            this.f211 = rectM205;
                            this.f210 = new JSONObject(m204(m199(rectM205, displayMetrics)));
                            z5 = true;
                            break;
                    }
                    switch (this.f217 != null ? (char) 0 : (char) 1) {
                        default:
                            int i20 = f207 + 113;
                            f208 = i20 % 128;
                            if (i20 % 2 == 0) {
                            }
                            switch (!map2.equals(this.f217) ? (char) 0 : (char) 1) {
                                case 1:
                                    z4 = z5;
                                    break;
                            }
                        case 1:
                            this.f217 = map2;
                            z4 = true;
                            break;
                    }
                    Location locationM144 = n.m135().m144();
                    switch (!n.m134(locationM144, this.f209) ? (char) 21 : ']') {
                        case ']':
                            break;
                        default:
                            int i21 = f208 + 81;
                            f207 = i21 % 128;
                            if (i21 % 2 != 0) {
                            }
                            z4 = true;
                            this.f209 = locationM144;
                            break;
                    }
                    switch (z4 ? (char) 0 : (char) 1) {
                        case 0:
                            JSONObject jSONObject2 = new JSONObject(this.f217);
                            jSONObject2.accumulate("screen", this.f212);
                            jSONObject2.accumulate("view", this.f210);
                            jSONObject2.accumulate(TJAdUnitConstants.String.VISIBLE, this.f213);
                            jSONObject2.accumulate("maybe", this.f213);
                            jSONObject2.accumulate("visiblePercent", Double.valueOf(this.f215.f223));
                            switch (locationM144 != null ? '>' : '<') {
                                case '<':
                                    break;
                                default:
                                    switch (locationM144 == null ? (char) 1 : (char) 0) {
                                        case 0:
                                            HashMap map3 = new HashMap();
                                            map3.put(LocationConst.LATITUDE, Double.toString(locationM144.getLatitude()));
                                            map3.put(LocationConst.LONGITUDE, Double.toString(locationM144.getLongitude()));
                                            map3.put("timestamp", Long.toString(locationM144.getTime()));
                                            map3.put("horizontalAccuracy", Float.toString(locationM144.getAccuracy()));
                                            map = map3;
                                            break;
                                        default:
                                            map = null;
                                            break;
                                    }
                                    switch (map == null ? (char) 14 : 'U') {
                                        case 14:
                                            jSONObject = null;
                                            break;
                                        default:
                                            jSONObject = new JSONObject(map);
                                            break;
                                    }
                                    jSONObject2.accumulate(com.my.target.i.LOCATION, jSONObject);
                                    break;
                            }
                            string = jSONObject2.toString();
                            this.f216 = string;
                    }
                } catch (Exception e) {
                    o.m153(e);
                    this.f216 = string;
                    return;
                }
                o.m153(e);
                this.f216 = string;
                break;
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static float m197(View view) {
        float alpha = view.getAlpha();
        while (true) {
            switch (view != null ? (char) 25 : 'E') {
                case 25:
                    switch (view.getParent() != null ? (char) 1 : (char) 0) {
                        case 1:
                            switch (((double) alpha) != 0.0d ? (char) 1 : (char) 0) {
                                case 1:
                                    switch (view.getParent() instanceof View ? (char) 27 : ']') {
                                        case 27:
                                            alpha *= ((View) view.getParent()).getAlpha();
                                            view = (View) view.getParent();
                                            break;
                                        default:
                                            break;
                                    }
                                    break;
                                default:
                                    break;
                            }
                            break;
                        default:
                            break;
                    }
                    break;
                default:
                    break;
            }
        }
        return alpha;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static Rect m200(View view) {
        switch (view != null ? '+' : '>') {
            case '+':
                int i = f208 + 39;
                f207 = i % 128;
                switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                    case 0:
                        return m205(view);
                    default:
                        return m205(view);
                }
            default:
                return new Rect(0, 0, 0, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:71:0x0126 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:74:0x012c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    /* JADX WARN: Code duplicated, block: B:78:0x013b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0144  */
    /* JADX WARN: Failed to find 'out' block for switch in B:100:0x0187. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:66:0x0118. Please report as an issue. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static void m206(a aVar, Rect rect, b bVar) {
        boolean z;
        char c2;
        boolean z2;
        boolean z3;
        View view = aVar.f219;
        switch (view.isShown() ? (char) 19 : 'J') {
            default:
                switch (((double) view.getAlpha()) > 0.0d ? (char) 0 : (char) 1) {
                    case 0:
                        int i = f207 + 3;
                        f208 = i % 128;
                        if (i % 2 == 0) {
                        }
                        z = true;
                        break;
                }
            case 'J':
                z = false;
                break;
        }
        if (z) {
            switch (aVar.f219 instanceof ViewGroup ? (char) 0 : (char) 1) {
                case 0:
                    int i2 = f208 + 39;
                    f207 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    boolean zEquals = ViewGroup.class.equals(aVar.f219.getClass().getSuperclass());
                    View view2 = aVar.f219;
                    switch (Build.VERSION.SDK_INT >= 19 ? (char) 4 : (char) 1) {
                        case 4:
                            int i3 = f208 + 113;
                            f207 = i3 % 128;
                            switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
                                case 1:
                                    switch (view2.getBackground() != null ? '=' : (char) 6) {
                                        default:
                                            if (view2.getBackground().getAlpha() == 0) {
                                                c2 = 31;
                                            } else {
                                                c2 = '\r';
                                            }
                                            switch (c2) {
                                                case 31:
                                                    break;
                                                default:
                                                    z2 = false;
                                                    break;
                                            }
                                        case 6:
                                            z2 = true;
                                            break;
                                    }
                                    break;
                                default:
                                    switch (view2.getBackground() != null ? 'Y' : '0') {
                                        case 'Y':
                                            if (view2.getBackground().getAlpha() == 0) {
                                                c2 = 31;
                                            } else {
                                                c2 = '\r';
                                            }
                                            switch (c2) {
                                                case 31:
                                                    break;
                                                default:
                                                    z2 = false;
                                                    break;
                                            }
                                        default:
                                            z2 = true;
                                            break;
                                    }
                                    break;
                            }
                            break;
                        default:
                            z2 = true;
                            break;
                    }
                    switch (zEquals ? 'F' : '[') {
                        case 'F':
                            int i4 = f208 + 75;
                            f207 = i4 % 128;
                            switch (i4 % 2 != 0 ? (char) 0 : (char) 1) {
                                case 1:
                                    switch (z2 ? 'S' : '9') {
                                        case '9':
                                            break;
                                        default:
                                            z3 = false;
                                            break;
                                    }
                                    break;
                                default:
                                    switch (z2 ? (char) 1 : (char) 0) {
                                        case 0:
                                            break;
                                        default:
                                            z3 = false;
                                            break;
                                    }
                                    break;
                            }
                        default:
                            z3 = true;
                            break;
                    }
                    ViewGroup viewGroup = (ViewGroup) aVar.f219;
                    int childCount = viewGroup.getChildCount();
                    int i5 = 0;
                    while (true) {
                        switch (i5 < childCount ? 'Z' : 'c') {
                            case 'c':
                                break;
                            default:
                                int i6 = bVar.f222 + 1;
                                bVar.f222 = i6;
                                if (i6 > 500) {
                                    return;
                                }
                                m206(new a(viewGroup.getChildAt(i5), aVar), rect, bVar);
                                if (bVar.f220) {
                                    return;
                                } else {
                                    i5++;
                                }
                                break;
                        }
                    }
                    break;
                default:
                    z3 = true;
                    break;
            }
            switch (z3 ? '4' : (char) 16) {
                case '4':
                    Rect rect2 = aVar.f218;
                    switch (rect2.setIntersect(rect, rect2) ? 'Z' : '0') {
                        case '0':
                            break;
                        default:
                            switch (Build.VERSION.SDK_INT >= 22 ? (char) 0 : (char) 1) {
                                case 0:
                                    Rect rect3 = new Rect(0, 0, 0, 0);
                                    switch (m202(aVar.f219, rect3) ? (char) 0 : (char) 1) {
                                        case 0:
                                            rect2 = aVar.f218;
                                            if (!rect2.setIntersect(rect3, rect2)) {
                                            }
                                            break;
                                    }
                                    break;
                            }
                            switch (t.m187().f183 ? (char) 1 : (char) 0) {
                                case 0:
                                    break;
                                default:
                                    com.moat.analytics.mobile.cha.a.m34("VisibilityInfo", aVar.f219, String.format(Locale.ROOT, "Covered by %s-%s alpha=%f", aVar.f219.getClass().getName(), rect2.toString(), Float.valueOf(aVar.f219.getAlpha())));
                                    break;
                            }
                            bVar.f221.add(rect2);
                            switch (rect2.contains(rect) ? '[' : (char) 25) {
                                case 25:
                                    break;
                                default:
                                    int i7 = f208 + 39;
                                    f207 = i7 % 128;
                                    if (i7 % 2 != 0) {
                                    }
                                    bVar.f220 = true;
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static class b {

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        int f222 = 0;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final Set<Rect> f221 = new HashSet();

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        boolean f220 = false;

        b() {
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0155  */
    /* JADX WARN: Code duplicated, block: B:102:0x015a  */
    /* JADX WARN: Code duplicated, block: B:103:0x015c A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:104:0x015e A[Catch: Exception -> 0x0174, TRY_LEAVE, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x016a  */
    /* JADX WARN: Code duplicated, block: B:110:0x016f  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c8 A[Catch: Exception -> 0x0174, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:151:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:153:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:154:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:155:0x0202  */
    /* JADX WARN: Code duplicated, block: B:156:0x0206  */
    /* JADX WARN: Code duplicated, block: B:157:0x0209  */
    /* JADX WARN: Code duplicated, block: B:158:0x020d  */
    /* JADX WARN: Code duplicated, block: B:164:0x021e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0220  */
    /* JADX WARN: Code duplicated, block: B:166:0x0224  */
    /* JADX WARN: Code duplicated, block: B:176:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:177:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:184:0x0139 A[DONT_GENERATE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0 A[Catch: Exception -> 0x0174, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c5 A[Catch: Exception -> 0x0174, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00df A[Catch: Exception -> 0x0174, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e9 A[Catch: Exception -> 0x0174, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f5 A[Catch: Exception -> 0x0174, TRY_LEAVE, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x0100  */
    /* JADX WARN: Code duplicated, block: B:78:0x010c  */
    /* JADX WARN: Code duplicated, block: B:80:0x0111 A[Catch: Exception -> 0x0174, TRY_ENTER, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x011d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0121 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:86:0x0124  */
    /* JADX WARN: Code duplicated, block: B:88:0x0129 A[Catch: Exception -> 0x0174, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0135  */
    /* JADX WARN: Code duplicated, block: B:93:0x013d  */
    /* JADX WARN: Code duplicated, block: B:94:0x013f A[Catch: Exception -> 0x0174, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0145  */
    /* JADX WARN: Code duplicated, block: B:98:0x0149 A[Catch: Exception -> 0x0174, TryCatch #0 {Exception -> 0x0174, blocks: (B:3:0x0005, B:4:0x000d, B:15:0x0030, B:16:0x0038, B:36:0x0078, B:37:0x0082, B:40:0x0089, B:41:0x008c, B:44:0x009e, B:46:0x00a3, B:49:0x00ad, B:50:0x00b0, B:53:0x00c0, B:55:0x00c5, B:58:0x00cc, B:59:0x00cf, B:63:0x00df, B:66:0x00e6, B:67:0x00e9, B:70:0x00f2, B:71:0x00f5, B:80:0x0111, B:83:0x011e, B:87:0x0126, B:88:0x0129, B:91:0x0136, B:92:0x0139, B:104:0x015e, B:94:0x013f, B:97:0x0146, B:98:0x0149, B:101:0x0157, B:137:0x01c8, B:62:0x00dc, B:128:0x01a9, B:31:0x0060, B:34:0x006d, B:35:0x0070, B:26:0x0055, B:29:0x005c, B:118:0x018a), top: B:167:0x0005 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:79:0x010e. Please report as an issue. */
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
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static com.moat.analytics.mobile.cha.u.b m201(android.graphics.Rect r12, @android.support.annotation.NonNull android.view.View r13) {
        /*
            Method dump skipped, instruction units count: 714
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moat.analytics.mobile.cha.u.m201(android.graphics.Rect, android.view.View):com.moat.analytics.mobile.cha.u$b");
    }

    /* JADX WARN: Switch 'out' block B:17:0x005b for B:20:0x0065 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:27:0x00a8 for B:30:0x00b0 already processed. Defaulting to fallback option. */
    /* JADX WARN: Switch 'out' block B:5:0x0021 for B:8:0x0028 already processed. Defaulting to fallback option. */
    @VisibleForTesting
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int m198(Rect rect, Set<Rect> set) {
        if (set.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(set);
        Collections.sort(arrayList, new Comparator<Rect>() { // from class: com.moat.analytics.mobile.cha.u.1
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Rect rect2, Rect rect3) {
                return Integer.valueOf(rect2.top).compareTo(Integer.valueOf(rect3.top));
            }
        });
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            switch (it.hasNext() ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i = f207 + 59;
                    f208 = i % 128;
                    switch (i % 2 == 0 ? (char) 1 : (char) 0) {
                        case 1:
                            Rect rect2 = (Rect) it.next();
                            arrayList2.add(Integer.valueOf(rect2.left));
                            arrayList2.add(Integer.valueOf(rect2.right));
                            break;
                        default:
                            Rect rect3 = (Rect) it.next();
                            arrayList2.add(Integer.valueOf(rect3.left));
                            arrayList2.add(Integer.valueOf(rect3.right));
                            break;
                    }
                    break;
            }
            Collections.sort(arrayList2);
            int i2 = 0;
            int iMax = 0;
            while (true) {
                switch (i2 < arrayList2.size() + (-1) ? '&' : 'U') {
                    case 'U':
                        break;
                    default:
                        switch (!((Integer) arrayList2.get(i2)).equals(arrayList2.get(i2 + 1)) ? (char) 0 : (char) 1) {
                            case 0:
                                Rect rect4 = new Rect(((Integer) arrayList2.get(i2)).intValue(), rect.top, ((Integer) arrayList2.get(i2 + 1)).intValue(), rect.bottom);
                                int i3 = rect.top;
                                Iterator it2 = arrayList.iterator();
                                while (true) {
                                    int i4 = i3;
                                    switch (it2.hasNext() ? (char) 25 : '\t') {
                                        case '\t':
                                            continue;
                                            break;
                                        default:
                                            int i5 = f208 + 23;
                                            f207 = i5 % 128;
                                            if (i5 % 2 != 0) {
                                            }
                                            Rect rect5 = (Rect) it2.next();
                                            switch (Rect.intersects(rect5, rect4) ? (char) 1 : (char) 0) {
                                                case 1:
                                                    switch (rect5.bottom > i4 ? (char) 16 : 'A') {
                                                        case 16:
                                                            iMax += (rect5.bottom - Math.max(i4, rect5.top)) * rect4.width();
                                                            i4 = rect5.bottom;
                                                            break;
                                                    }
                                                    if (rect5.bottom == rect4.bottom) {
                                                    }
                                                    i3 = i4;
                                                    break;
                                                    break;
                                                default:
                                                    i3 = i4;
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

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static Map<String, String> m204(Rect rect) {
        HashMap map = new HashMap();
        map.put("x", String.valueOf(rect.left));
        map.put("y", String.valueOf(rect.top));
        map.put(com.my.target.i.WIDTH, String.valueOf(rect.right - rect.left));
        map.put(com.my.target.i.HEIGHT, String.valueOf(rect.bottom - rect.top));
        return map;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static Rect m199(Rect rect, DisplayMetrics displayMetrics) {
        float f = displayMetrics.density;
        switch (f == 0.0f ? (char) 0 : (char) 1) {
            case 1:
                return new Rect(Math.round(rect.left / f), Math.round(rect.top / f), Math.round(rect.right / f), Math.round(rect.bottom / f));
            default:
                return rect;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m202(View view, Rect rect) {
        switch (view.getGlobalVisibleRect(rect) ? 'Z' : (char) 1) {
            case 'Z':
                int[] iArr = {Integer.MIN_VALUE, Integer.MIN_VALUE};
                view.getLocationInWindow(iArr);
                int[] iArr2 = {Integer.MIN_VALUE, Integer.MIN_VALUE};
                view.getLocationOnScreen(iArr2);
                rect.offset(iArr2[0] - iArr[0], iArr2[1] - iArr[1]);
                return true;
            default:
                return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static Rect m205(View view) {
        int[] iArr = {Integer.MIN_VALUE, Integer.MIN_VALUE};
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        return new Rect(i, i2, view.getWidth() + i, view.getHeight() + i2);
    }
}
