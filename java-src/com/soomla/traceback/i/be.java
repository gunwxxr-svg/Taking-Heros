package com.soomla.traceback.i;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.OnValueReceivedListener;
import com.soomla.traceback.SafeRunnable;
import java.nio.charset.Charset;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class be {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static long f1250;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static char[] f1251;

    /* JADX INFO: renamed from: ˊॱ, reason: contains not printable characters */
    private static int f1252;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String f1253;

    /* JADX INFO: renamed from: ॱˊ, reason: contains not printable characters */
    private static int f1254;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private af f1256;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private Context f1257;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private bm f1258;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private bj f1259;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private ae f1260;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private boolean f1261 = false;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private boolean f1255 = false;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/be;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/be;-><clinit>()V");
            safedk_be_clinit_734a0821713503e9c89f9c16415de68b();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/be;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    static /* synthetic */ boolean m912(be beVar) {
        int i = f1252 + 3;
        f1254 = i % 128;
        switch (i % 2 == 0 ? 'c' : '=') {
            case 'c':
                boolean z = beVar.f1261;
                Object obj = null;
                super.hashCode();
                return z;
            default:
                return beVar.f1261;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ boolean m914(be beVar) {
        int i = f1252 + 113;
        f1254 = i % 128;
        if (i % 2 == 0) {
        }
        beVar.f1255 = true;
        int i2 = f1252 + 69;
        f1254 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return true;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ boolean m916(be beVar) {
        int i = f1252 + 31;
        f1254 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                boolean z = beVar.f1255;
                Object obj = null;
                super.hashCode();
                return z;
            default:
                return beVar.f1255;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ bj m917(be beVar) {
        int i = f1254 + 101;
        f1252 = i % 128;
        if (i % 2 != 0) {
        }
        bj bjVar = beVar.f1259;
        int i2 = f1252 + 87;
        f1254 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 19 : ',') {
            case 19:
                int i3 = 7 / 0;
            default:
                return bjVar;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ String m918() {
        int i = f1254 + 59;
        f1252 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                return f1253;
            default:
                String str = f1253;
                Object[] objArr = null;
                int length = objArr.length;
                return str;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ bm m920(be beVar) {
        int i = f1254 + 19;
        f1252 = i % 128;
        if (i % 2 != 0) {
        }
        bm bmVar = beVar.f1258;
        int i2 = f1254 + 45;
        f1252 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return bmVar;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ boolean m922(be beVar, boolean z) {
        int i = f1252 + 21;
        f1254 = i % 128;
        if (i % 2 == 0) {
        }
        beVar.f1261 = z;
        int i2 = f1252 + 91;
        f1254 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
            default:
                Object obj = null;
                super.hashCode();
            case 0:
                return z;
        }
    }

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    static /* synthetic */ Context m923(be beVar) {
        int i = f1254 + 41;
        f1252 = i % 128;
        switch (i % 2 != 0 ? '7' : (char) 15) {
            case 15:
                return beVar.f1257;
            default:
                Context context = beVar.f1257;
                Object[] objArr = null;
                int length = objArr.length;
                return context;
        }
    }

    public be(Context context, af afVar, bj bjVar, bm bmVar, ae aeVar) {
        this.f1257 = context.getApplicationContext();
        this.f1256 = afVar;
        this.f1259 = bjVar;
        this.f1258 = bmVar;
        this.f1260 = aeVar;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public final String m925(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        int i = f1254 + 29;
        f1252 = i % 128;
        if (i % 2 != 0) {
        }
        String strM921 = m921(str, m915(0, 2, (char) 31022).intern(), str2, m915(2, 6, (char) 2853).intern(), onValueReceivedListener);
        int i2 = f1252 + 17;
        f1254 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return strM921;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final String m924(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        int i = f1252 + 89;
        f1254 = i % 128;
        if (i % 2 == 0) {
        }
        String strM921 = m921(str, m915(8, 2, (char) 0).intern(), str2, m915(2, 6, (char) 2853).intern(), onValueReceivedListener);
        int i2 = f1254 + 39;
        f1252 = i2 % 128;
        switch (i2 % 2 != 0 ? 'P' : '=') {
            case 'P':
                int i3 = 86 / 0;
            default:
                return strM921;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final String m926(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        String strM921;
        int i = f1254 + 59;
        f1252 = i % 128;
        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
            case 1:
                strM921 = m921(str, m915(10, 4, (char) 14153).intern(), str2, m915(14, 4, (char) 0).intern(), onValueReceivedListener);
                break;
            default:
                strM921 = m921(str, m915(53, 3, (char) 14153).intern(), str2, m915(104, 2, (char) 0).intern(), onValueReceivedListener);
                break;
        }
        int i2 = f1254 + 79;
        f1252 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return strM921;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private String m921(String str, String str2, String str3, String str4, OnValueReceivedListener onValueReceivedListener) {
        Object[] objArr = null;
        if (!TextUtils.isEmpty(str)) {
            int i = f1254 + 85;
            f1252 = i % 128;
            if (i % 2 != 0) {
            }
            switch (TextUtils.isEmpty(str3) ? 'U' : '9') {
                case '9':
                    String strM913 = m913(new StringBuilder().append(m915(18, 9, (char) 30410).intern()).append(str).append(m915(27, 1, (char) 0).intern()).append(str2).append(m915(28, 5, (char) 0).intern()).append(str3).append(m915(33, 1, (char) 0).intern()).append(str4).toString(), onValueReceivedListener);
                    int i2 = f1254 + 11;
                    f1252 = i2 % 128;
                    switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 1:
                            return strM913;
                        default:
                            int length = objArr.length;
                            return strM913;
                    }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private String m913(String str, OnValueReceivedListener onValueReceivedListener) {
        String string = new StringBuilder().append(this.f1260.m603()).append(m915(27, 1, (char) 0).intern()).append(str).toString();
        String strReplace = str.replace(m915(27, 1, (char) 0).intern(), m915(33, 1, (char) 0).intern());
        this.f1256.m631(new AnonymousClass4(strReplace, string, onValueReceivedListener));
        String strM948 = this.f1259.m948(strReplace);
        int i = f1254 + 69;
        f1252 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                Object obj = null;
                super.hashCode();
            default:
                return strM948;
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.be$4, reason: invalid class name */
    final class AnonymousClass4 implements ai {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private /* synthetic */ String f1262;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private /* synthetic */ OnValueReceivedListener f1264;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private /* synthetic */ String f1265;

        AnonymousClass4(String str, String str2, OnValueReceivedListener onValueReceivedListener) {
            this.f1262 = str;
            this.f1265 = str2;
            this.f1264 = onValueReceivedListener;
        }

        @Override // com.soomla.traceback.i.ai
        /* JADX INFO: renamed from: ˊ */
        public final void mo673(af afVar) {
            synchronized (this) {
                if (!be.m916(be.this)) {
                    be.m922(be.this, be.m917(be.this).m946(this.f1262, afVar.m625()));
                    be.m914(be.this);
                }
            }
            if (afVar.m640() && be.m912(be.this)) {
                bt.m1067(new AsyncTask<Object, Object, Object>() { // from class: com.soomla.traceback.i.be.4.5

                    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
                    private static long f1266;

                    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
                    private static int f1267;

                    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                    private static int f1268;

                    static {
                        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/be$4$5;-><clinit>()V");
                        if (DexBridge.isSDKEnabled("com.soomla")) {
                            StartTimeStats startTimeStats = StartTimeStats.getInstance();
                            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/be$4$5;-><clinit>()V");
                            safedk_be$4$5_clinit_f291048a1d72c3ef8d77306863ed19fd();
                            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/be$4$5;-><clinit>()V");
                        }
                    }

                    static void safedk_be$4$5_clinit_f291048a1d72c3ef8d77306863ed19fd() {
                        f1267 = 0;
                        f1268 = 1;
                        f1266 = 8510044873585216165L;
                    }

                    @Override // android.os.AsyncTask
                    protected final Object doInBackground(Object... objArr) throws Throwable {
                        try {
                            final String str = (String) objArr[0];
                            final String str2 = (String) objArr[1];
                            final OnValueReceivedListener onValueReceivedListener = (OnValueReceivedListener) objArr[2];
                            if (be.m920(be.this).m969()) {
                                try {
                                    bi biVarM951 = bk.m951(str);
                                    switch (biVarM951 != null ? '^' : (char) 1) {
                                        case '^':
                                            if (biVarM951.m939().m940() == 200) {
                                                final String strM955 = bk.m955(biVarM951);
                                                JSONObject jSONObject = new JSONObject(strM955);
                                                String strOptString = jSONObject.optString(m927("節靖齙햒弄汪욌").intern());
                                                switch (TextUtils.isEmpty(strOptString) ? (char) 1 : (char) 0) {
                                                    case 1:
                                                        break;
                                                    default:
                                                        strM955 = bt.m1076(strOptString, be.m918(), jSONObject.optString(m927("鏜鎵㖱罢‸⿓").intern()), jSONObject.optString(m927("鑋鐸ศ䓬\uf0b1斗\ue1ba㸡").intern()));
                                                        break;
                                                }
                                                if (!Charset.forName(m927("ꯖꮃ闲\udf04뎶⛑먏斡脑\ue088饆潫").intern()).newEncoder().canEncode(strM955)) {
                                                    bo.m976(m927("ﯬ﮿\ue991ꍻ㌭꘨嗄試턴鳩᧖肷꺡瘱䰵뼅萵⎴덬").intern(), new StringBuilder().append(m927("\u0e69อ蜍췍\ue700爩⥙\uf6c4⒄\uf244춃ﰢ嬥ᣠ頨쎧熧䴅杁꤈ꐙ玞䷁粔\udae0颤").intern()).append(str).append(m927("ኾኞ剒ᢔ줔就䇣鹢㡞✊\ue386钏䟥춿똪\uab1b浴顒䥛솠뢊ꚇ揈ᐵ옻䶩㙬").intern()).toString(), null, false);
                                                    break;
                                                } else if (!TextUtils.isEmpty(strM955)) {
                                                    be.m917(be.this).m944(str2, strM955);
                                                    new Handler(Looper.getMainLooper()).post(new SafeRunnable() { // from class: com.soomla.traceback.i.be.4.5.3
                                                        @Override // com.soomla.traceback.i.w
                                                        public final void safeRun() {
                                                            onValueReceivedListener.onValueReceived(str2, strM955);
                                                        }
                                                    });
                                                    int i = f1267 + 105;
                                                    f1268 = i % 128;
                                                    if (i % 2 == 0) {
                                                    }
                                                }
                                            }
                                        default:
                                            if (!be.m920(be.this).m969()) {
                                                bt.m1042(be.m923(be.this), bb.f1207, new LocalEvent() { // from class: com.soomla.traceback.i.be.4.5.5
                                                    @Override // com.soomla.traceback.LocalEvent
                                                    public final void onEvent(JSONObject jSONObject2, Object... objArr2) {
                                                        ax.m872(be.m923(be.this)).m875(getBroadcastReceiver());
                                                        be.m919(be.this, str, str2, onValueReceivedListener);
                                                    }
                                                });
                                            }
                                            break;
                                    }
                                } catch (Exception e) {
                                    if (be.m920(be.this).m969()) {
                                        bo.m976(m927("ﯬ﮿\ue991ꍻ㌭꘨嗄試턴鳩᧖肷꺡瘱䰵뼅萵⎴덬").intern(), new StringBuilder().append(m927("웛욞Ԛ俍嬓츫䳞鍞\uec3d瀃熒馸鎇骣\u2430꘧뤀콛\udb5f첐泦\uf180\uf1c5ᤄሟᫀꑱ⟿㧊佩媎䰙\uecb1燙焒髈鉛").intern()).append(str).toString(), e, false);
                                    } else {
                                        bt.m1042(be.m923(be.this), bb.f1207, new LocalEvent() { // from class: com.soomla.traceback.i.be.4.5.5
                                            @Override // com.soomla.traceback.LocalEvent
                                            public final void onEvent(JSONObject jSONObject2, Object... objArr2) {
                                                ax.m872(be.m923(be.this)).m875(getBroadcastReceiver());
                                                be.m919(be.this, str, str2, onValueReceivedListener);
                                            }
                                        });
                                    }
                                }
                            } else {
                                bt.m1042(be.m923(be.this), bb.f1207, new LocalEvent() { // from class: com.soomla.traceback.i.be.4.5.5
                                    @Override // com.soomla.traceback.LocalEvent
                                    public final void onEvent(JSONObject jSONObject2, Object... objArr2) {
                                        ax.m872(be.m923(be.this)).m875(getBroadcastReceiver());
                                        be.m919(be.this, str, str2, onValueReceivedListener);
                                    }
                                });
                            }
                        } catch (Exception e2) {
                            bo.m976(m927("ﯬ﮿\ue991ꍻ㌭꘨嗄試턴鳩᧖肷꺡瘱䰵뼅萵⎴덬").intern(), m927("佭伨퇧鬰杛\uf263鵘䋘斋꓾䷚䠾ᨱ乞ᡸ瞡ザᮦ\ue713ᴒ\ue551╧출죇鯯츜頢\uf666뀵鮈曄鷒攎ꔢ䵐䭧ᮯ").intern(), e2, false);
                        }
                        int i2 = f1267 + 73;
                        f1268 = i2 % 128;
                        if (i2 % 2 == 0) {
                        }
                        return null;
                    }

                    /* JADX WARN: Switch 'out' block B:10:0x0022 for B:13:0x0026 already processed. Defaulting to fallback option. */
                    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
                    private static String m927(String str) {
                        char[] charArray;
                        if (str != null) {
                            int i = f1268 + 59;
                            f1267 = i % 128;
                            switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                                case 0:
                                    charArray = str.toCharArray();
                                    Object[] objArr = null;
                                    int length = objArr.length;
                                    break;
                                default:
                                    charArray = str.toCharArray();
                                    break;
                            }
                        } else {
                            charArray = str;
                        }
                        char[] cArrM1103 = e.m1103(f1266, charArray);
                        int i2 = 4;
                        while (true) {
                            switch (i2 < cArrM1103.length ? (char) 1 : (char) 0) {
                                case 0:
                                    break;
                                default:
                                    int i3 = f1267 + 43;
                                    f1268 = i3 % 128;
                                    switch (i3 % 2 == 0 ? (char) 27 : '=') {
                                        case 27:
                                            cArrM1103[i2] = (char) (((long) (cArrM1103[i2] | cArrM1103[i2 >>> 2])) ^ (((long) (i2 << 3)) & f1266));
                                            i2 += 32;
                                            break;
                                        default:
                                            cArrM1103[i2] = (char) (((long) (cArrM1103[i2] ^ cArrM1103[i2 % 4])) ^ (((long) (i2 - 4)) * f1266));
                                            i2++;
                                            break;
                                    }
                                    break;
                            }
                            return new String(cArrM1103, 4, cArrM1103.length - 4);
                        }
                    }
                }, this.f1265, this.f1262, this.f1264);
            }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m919(be beVar, String str, String str2, OnValueReceivedListener onValueReceivedListener) {
        beVar.f1256.m631(beVar.new AnonymousClass4(str2, str, onValueReceivedListener));
        int i = f1254 + 99;
        f1252 = i % 128;
        if (i % 2 != 0) {
        }
    }

    static void safedk_be_clinit_734a0821713503e9c89f9c16415de68b() {
        f1252 = 0;
        f1254 = 1;
        f1250 = 7612292085316199617L;
        f1251 = new char[]{31067, 23945, 2895, 12183, 17033, 25859, 38991, 48259, 'w', 9399, 14122, 5095, 32421, 22892, 'j', 9394, 18925, 28205, 30392, 21102, 16165, 6374, 58810, 49514, 43560, 30703, 20717, '/', '.', 9376, 18924, 28199, 37674, '.', 50481, 57828, 36056, 43835, 22141, 29412, 6580, 50209, 58225, 36755, 43761, 20839, 31826, 6382, 51170, 57966, 35143, 46497, 20656, 32625, 6756, 50866, 60848, 34860, 46958, 21438, 32502, 9534, 49277, 60665, 35771, 46628, 23832, 31140, 9413, 49990, 60999, 35521, 45527, 23575, 31496, 10114, 49867, 59670, 37980, 45210, 24542, 31241, 8529, 52634, 59538, 38659, 45634, 24213, 1489, 8203, 53113, 60309, 38598, 48416, 22621, 1184, 9166, 52797, 62778, 36966, 48315, 23538, 1658, 11581};
        f1253 = m915(34, 70, (char) 50453).intern();
        int i = f1252 + 59;
        f1254 = i % 128;
        switch (i % 2 == 0 ? (char) 7 : (char) 0) {
            case 7:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m915(int i, int i2, char c) {
        int i3 = f1252 + 71;
        f1254 = i3 % 128;
        if (i3 % 2 == 0) {
        }
        char[] cArr = new char[i2];
        int i4 = f1254 + 109;
        f1252 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        int i5 = 0;
        while (true) {
            switch (i5 < i2 ? (char) 0 : (char) 1) {
                case 1:
                    return new String(cArr);
                default:
                    cArr[i5] = (char) ((((long) f1251[i + i5]) ^ (((long) i5) * f1250)) ^ ((long) c));
                    i5++;
                    break;
            }
        }
    }
}
