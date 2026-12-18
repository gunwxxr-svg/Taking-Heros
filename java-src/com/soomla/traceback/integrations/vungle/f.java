package com.soomla.traceback.integrations.vungle;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.WebView;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.Advertising;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import com.soomla.traceback.SoomlaConnector;
import com.tonyodev.fetch.FetchService;
import com.vungle.publisher.VunglePub;
import dagger.internal.Factory;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends c {

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static int f2620;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f2621;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static long f2622;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f2623;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/f;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/f;-><clinit>()V");
            safedk_f_clinit_d52a14b85611123e3b284b9d9b17a3fe();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/f;-><clinit>()V");
        }
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    static void safedk_f_clinit_d52a14b85611123e3b284b9d9b17a3fe() {
        f2620 = 0;
        f2623 = 1;
        f2622 = -1482701772605276263L;
        char[] cArr = new char[667];
        ByteBuffer.wrap("@x\u007fí?Dþþ¾\t}\u0093=ãýS¼¿|\u001f;Ïûø»Bz¼:)ù\u0085¹øyZ8¼ø2·ÁwÛ7OöÅ¶*u\u008e5×õM´Ët\"3¦óÿ³IrÇ2,ñ\u009e±Þqb0ìð7¯\u0087oó/wîÁ®#m\u0087;~\u0004ëDB\u0085øÅ\u000f\u0006\u0095Få\u0086UÇ¹\u0007\u0019@É\u0080þÀD\u0001ºA/\u0082\u0083Âþ\u0002\\Cº\u00834ÌÇ\fÆLR\u008dÆÍ \u000e\u0083NÑ\u008eKÏÍ\u000f$H \u0088ùÈO\tÁI*\u008a\u0098ÊØ\ndKê\u008b1Ô\u0081\u0014õTq\u0095ÇÕ%\u0016\u0081\u0000c?ö\u007f_¾åþ\u0012=\u0088}ø½Hü¤<\u0004{Ô»ãûY:§z2¹\u009eùã9Ax§¸)÷Ú7ËwJ¶Úö 5§uãµFôË4\u0014s\u008a³ÆóC2Ír;±\u009dñí1ipÏ\u0083È¼pü\u0094=;}\u0097¾\u0015þw>Å\u007f+¿Çø\u000f8qxÁ¹cù¾:\u001ezcºÁû \u009e¿¡\u0005áµ E`á£qã)#ó\u0000S?Ö\u007f}¾\u0086þ(=¼}¶½{üº<\u0000{\u0099»öûN:¤z=¹\u009cùÆ9\\x¬¸<÷\u00987èwp¶\u008a\u0093^¬ðì[-¿m\r®Æîê.Qo§¯\u000eè\u0088(æhP©þé$*\u009cjûª{ë½+`d\u0089¤ÿäX%Èe'\u0000:\u0000u?ê\u007fW¾\u009cþ\u0001=\u009f}Õ½Güº<\u000e{\u0097»öûo:©z7¹\u0092ùþ9]\u0000E?ë\u007f@¾¤þ\u0016=Ý}õ½]ü\u00ad<\u0000{\u008e»úûB:¢z~¹\u0084ùõ9]x·¸+÷Ô7ýwG¶Íö95\u009cuùµ\u0019ô\u009c\u0000 ?´\u007f\u0012\u0000{\u0000m?ü\u007fF¾£þ\u000b=\u0099\u0000c?õ\u007f]¾¸þ\u0001\u0000a?ú\u007fF¾¢þ\u000b=\u0093GÌxA8êù\u001f¹¯\u0000E?ë\u007f@¾¤þ\u0016=Ý}ÿ½Aüè<\u000e{\u0094»ÄûI:§z\u001d¹\u009fùâ9Fx¯¸>÷·7áwO¶Úö65\u0085uÏµUôÙ4;s\u009a\u0000c?ö\u007f_¾åþ\u0012=\u0088}ø½Hü¤<\u0004{Ô\u0000E?ë\u007f@¾¤þ\u0016=Ç}¶Ö\bé\u008d©+hÐ(yëè«\u008bk9*ÄêK\u00adçm\u008d-1ìÏ¬Coá/\u008bï4®ónG\u0000i?ê\u007fm¾¢þ\n=\u009e}ó½Aü¼<\b{\u008c»úûV: z:\u0000,³H\u008c×Ì{\r\u0092\u0000c?ö\u007f_¾åþ\u0012=\u0088}ø½Hü¤<\u0004{Ô»ãûY:§z2¹\u009eùã9Ax§¸)÷Úh;Wµ\u0017\u000bÖì\u0096^UÐ\u0015ºÕ\u0003\u0094ÿTW\u0013ÝÓ¾\u0093\u0006Rñ8\u001d\u0007\u0095G>\u0086ùÆy\u0005ìE\u008f|=Cµ\u0003\u001eÂè\u0082VAÀ\u0001§Á\u0016\u0013Ú,Rlù\u00ad4íº.5nN£\u009b\u009c\u0013Ü¸\u001dN]ú\u009ebÞ\u001f\u001e¶_@\u009fòØp\u0018\u001dX¿\u0099PÙÊJ'u¯5\u0004ôä´FÉïöA¶êw\u000e7¼ôw´[tà5\u0016õ¿²9rW2áóO³\u009dp00JðÜ±\rq\u0089>*þU¾í\u009dª¢\"â\u0089#scÉ Zà$ \u0081aq¡\u0084æR&7f\u008a\u0000a?ý\u007fX¾¾þ\u0017=\u0089}¸½Lü§<\f\u0000k?ö\u007fQ¾£þ\u0005=\u008b}÷½\u0001ü«<\u000e{\u0097\u0000a?é\u007fA¾ªþ\b=\u009c}ä½\u0001ü«<\u000e{\u0097\u0000p?õ\u007fS¾²þJ=\u0096}ÿ½Aü¯<O{\u0099»üûA:êz=¹\u009bùù9Jx©Qyné.Pï®¯\u0007l\u0087,¶ì\u0010\u00adºm\u001f*\u0086\u009b¢¤2ä\u008b%ueÜ¦\\æn&Ëga§Äà]ý¶Â&\u0082\u009fCa\u0003ÈÀH\u0080{@ß\u0001uÁÐ\u0086I\u0000a?é\u007f[¾æþT=Ì}¸½Lü§<\f\u0000a?é\u007f[¾æþT=Ï}¸½Lü§<\f\u0000a?é\u007f[¾æþT=Î}¸½Lü§<\f\u0000a?é\u007f[¾æþT=É}¸½Lü§<\f\u0000a?é\u007f[¾æþT=È}¸½Lü§<\f^\u0096a\u0007!¨àC êct#\bã¹¢Vbô%uå\t¥§dW$\u008bço§\u0004g¿8\u001f\u0007\u009eG7\u0086ËÆ!\u0005ÿE\u0092\u0000h?í\u007fF¾»þ^=Ò}¹³\u0083\u008c\u0006Ì\u00ad\rPMü\u008e,ÎR\u000eë\u0000m?ø\u007f@¾ þ\u0001=\u0089}¬½\u0000üç\u0000.".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 667);
        f2621 = cArr;
    }

    public f(SoomlaConnector soomlaConnector) {
        super(soomlaConnector);
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void setupListeners() {
        int i = f2620 + 55;
        f2623 = i % 128;
        if (i % 2 == 0) {
        }
        if (!(m1989(m1983((char) 16411, 0, 46).intern()) | m1989(m1983((char) 15133, 46, 46).intern())) && !m1989(m1983((char) 0, 92, 39).intern())) {
            throw new RuntimeException(m1983((char) 33670, 131, 19).intern());
        }
        int i2 = f2623 + 117;
        f2620 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                int i3 = 39 / 0;
                return;
            default:
                return;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void register() {
        int i = f2620 + 109;
        f2623 = i % 128;
        switch (i % 2 == 0 ? '2' : (char) 19) {
            case '2':
                mo1971(m1983((char) 40681, 4457, 71).intern());
                break;
            default:
                mo1971(m1983((char) 40681, 150, 8).intern());
                break;
        }
    }

    @Override // com.soomla.traceback.IConnectorAdListener
    public final void destroy() {
        int i = f2623 + 103;
        f2620 = i % 128;
        if (i % 2 != 0) {
        }
        m1987(m1983((char) 16411, 0, 46).intern());
        m1987(m1983((char) 15133, 46, 46).intern());
        m1987(m1983((char) 0, 92, 39).intern());
        int i2 = f2623 + 43;
        f2620 = i2 % 128;
        if (i2 % 2 != 0) {
        }
    }

    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˋ */
    public final String mo1972() {
        String str = null;
        int i = f2623 + 73;
        f2620 = i % 128;
        try {
            switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                case 0:
                    m1985((Object) null, VunglePub.getInstance(), 0);
                    str = ((c) this).f2593;
                    break;
                default:
                    m1985((Object) null, VunglePub.getInstance(), 0);
                    str = ((c) this).f2593;
                    break;
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1983((char) 0, 158, 24).intern(), m1983((char) 37659, 182, 25).intern(), getConnector().getConnectorDisplayName(), e);
        }
        return str;
    }

    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˊ */
    public final void mo1971(String str) {
        super.mo1971(str);
        registerForEvent(new StringBuilder().append(this.EVENT_WEB_CHROME_CLIENT).append(m1983((char) 0, 207, 1).intern()).append(str).toString(), new LocalEvent() { // from class: com.soomla.traceback.integrations.vungle.f.5
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                f.this.m1990(jSONObject);
            }
        });
        int i = f2623 + 91;
        f2620 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean m1989(String str) {
        int i = f2623 + 35;
        f2620 = i % 128;
        if (i % 2 != 0) {
        }
        switch (m1984(str) ? (char) 0 : (char) 1) {
            case 0:
                getAgent().setupActivityListener(mo1970(str, m1983((char) 40681, 150, 8).intern()));
                int i2 = f2623 + 53;
                f2620 = i2 % 128;
                switch (i2 % 2 != 0 ? 'D' : '\\') {
                    case 'D':
                        Object[] objArr = null;
                        int length = objArr.length;
                        return true;
                    default:
                        return true;
                }
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private void m1987(String str) {
        switch (m1984(str) ? (char) 5 : 'A') {
            case 'A':
                break;
            default:
                int i = f2620 + 45;
                f2623 = i % 128;
                switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                    case 0:
                        getAgent().removeActivityListener(mo1970(str, m1983((char) 40681, 9613, 102).intern()));
                        break;
                    default:
                        getAgent().removeActivityListener(mo1970(str, m1983((char) 40681, 150, 8).intern()));
                        break;
                }
                int i2 = f2620 + 51;
                f2623 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean m1984(String str) {
        int i;
        boolean z = false;
        int i2 = f2620 + 67;
        f2623 = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                switch (Class.forName(str) != null ? (char) 0 : (char) 1) {
                    case 1:
                        break;
                    default:
                        i = f2623 + 19;
                        f2620 = i % 128;
                        if (i % 2 != 0) {
                        }
                        z = true;
                        break;
                }
            } else {
                Class<?> cls = Class.forName(str);
                Object obj = null;
                super.hashCode();
                switch (cls != null ? (char) 0 : (char) 1) {
                    case 0:
                        i = f2623 + 19;
                        f2620 = i % 128;
                        if (i % 2 != 0) {
                        }
                        z = true;
                        break;
                }
            }
        } catch (Exception e) {
        }
        return z;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:11:0x0035. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v8 */
    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˊ */
    public final JSONObject mo1970(String str, String str2) {
        int i = f2620 + 59;
        f2623 = i % 128;
        ?? r0 = i % 2 == 0 ? 95 : 57;
        try {
            switch (r0) {
                case 57:
                    JSONObject jSONObjectMo1970 = super.mo1970(str, str2);
                    jSONObjectMo1970.put(m1983((char) 0, 208, 18).intern(), true);
                    r0 = jSONObjectMo1970;
                    break;
                default:
                    JSONObject jSONObjectMo1971 = super.mo1970(str, str2);
                    jSONObjectMo1971.put(m1983((char) 0, 18056, 73).intern(), false);
                    r0 = jSONObjectMo1971;
                    break;
            }
            int i2 = f2623 + 69;
            f2620 = i2 % 128;
            switch (i2 % 2 != 0 ? ':' : 'X') {
            }
        } catch (JSONException e) {
            LogUtils.LogError(m1983((char) 0, 158, 24).intern(), new StringBuilder().append(m1983((char) 0, 226, 29).intern()).append(e).append(m1983((char) 0, 255, 3).intern()).append(e.getLocalizedMessage()).toString());
        }
        return r0;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final void m1990(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(this.EVENT_KEY_WCC_PARAMS);
        jSONObject.remove(this.EVENT_KEY_WCC_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            int i = f2620 + 35;
            f2623 = i % 128;
            if (i % 2 == 0) {
            }
            if (jSONObjectOptJSONObject.optString(this.EVENT_KEY_WCC_METHOD_NAME).equals(this.WCC_METHOD_ON_JS_PROMPT)) {
                String strOptString = jSONObjectOptJSONObject.optString(this.EVENT_KEY_WCC_MESSAGE);
                try {
                    String strOptString2 = new JSONObject(strOptString.substring(strOptString.indexOf(m1983((char) 0, 258, 1).intern()))).optString(m1983((char) 0, 259, 6).intern());
                    switch (!TextUtils.isEmpty(strOptString2) ? (char) 1 : (char) 0) {
                        case 0:
                            return;
                        default:
                            switch (m1983((char) 0, 265, 5).intern().equals(strOptString2) ? (char) 0 : (char) 1) {
                                case 0:
                                    return;
                                default:
                                    int i2 = f2623 + 97;
                                    f2620 = i2 % 128;
                                    if (i2 % 2 != 0) {
                                    }
                                    try {
                                        jSONObject.put(m1983((char) 0, 270, 6).intern(), strOptString2);
                                        jSONObject.put(this.EVENT_KEY_CLICK_SOURCE, m1983((char) 18363, 276, 5).intern());
                                        int i3 = f2623 + 79;
                                        f2620 = i3 % 128;
                                        if (i3 % 2 != 0) {
                                        }
                                    } catch (JSONException e) {
                                    }
                                    m1976(jSONObject);
                                    return;
                            }
                    }
                } catch (Exception e2) {
                    getAgent().sendErrorForIntegration(m1983((char) 0, 158, 24).intern(), m1983((char) 0, 281, 31).intern(), getConnector().getConnectorDisplayName(), e2);
                }
                getAgent().sendErrorForIntegration(m1983((char) 0, 158, 24).intern(), m1983((char) 0, 281, 31).intern(), getConnector().getConnectorDisplayName(), e2);
            }
        }
        int i4 = f2620 + 25;
        f2623 = i4 % 128;
        if (i4 % 2 == 0) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x014d A[Catch: IllegalAccessException -> 0x00d0, TryCatch #0 {IllegalAccessException -> 0x00d0, blocks: (B:14:0x002f, B:16:0x003e, B:20:0x004e, B:25:0x0064, B:27:0x0070, B:28:0x0072, B:33:0x00a0, B:35:0x00a8, B:39:0x00c0, B:46:0x0111, B:52:0x0129, B:55:0x014a, B:56:0x014d, B:57:0x0158), top: B:64:0x002f }] */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private void m1985(Object obj, Object obj2, int i) {
        Field[] fieldArrCombineFields;
        if (i == 4) {
            return;
        }
        if (i == 0) {
            int i2 = f2620 + 51;
            f2623 = i2 % 128;
            switch (i2 % 2 == 0 ? 'S' : '6') {
                case '6':
                    fieldArrCombineFields = obj2.getClass().getSuperclass().getDeclaredFields();
                    break;
                default:
                    Field[] declaredFields = obj2.getClass().getSuperclass().getDeclaredFields();
                    Object[] objArr = null;
                    int length = objArr.length;
                    fieldArrCombineFields = declaredFields;
                    break;
            }
        } else {
            fieldArrCombineFields = getAgent().combineFields(obj2.getClass().getDeclaredFields(), obj2.getClass().getFields());
        }
        int length2 = fieldArrCombineFields.length;
        int i3 = 0;
        while (i3 < length2) {
            Field field = fieldArrCombineFields[i3];
            try {
                field.setAccessible(true);
                if (!field.getType().equals(String.class)) {
                    if (!(field.get(obj2) instanceof WeakReference) || ((WeakReference) field.get(obj2)).get() == null) {
                        if (field.get(obj2) instanceof Object) {
                            int i4 = f2620 + 93;
                            f2623 = i4 % 128;
                            switch (i4 % 2 == 0 ? (char) 0 : (char) 1) {
                                case 1:
                                    if (field.get(obj2).getClass().getName().startsWith(m1983((char) 0, FetchService.ACTION_RESUME, 11).intern())) {
                                        m1985(obj2, field.get(obj2), i + 1);
                                    }
                                    break;
                                default:
                                    switch (field.get(obj2).getClass().getName().startsWith(m1983((char) 0, 27013, 95).intern()) ? '[' : '\n') {
                                        case '\n':
                                            break;
                                        default:
                                            m1985(obj2, field.get(obj2), i + 1);
                                            break;
                                    }
                                    break;
                            }
                        }
                    } else {
                        int i5 = f2623 + 27;
                        f2620 = i5 % 128;
                        if (i5 % 2 != 0) {
                        }
                        m1985(obj2, ((WeakReference) field.get(obj2)).get(), i + 1);
                    }
                } else if (((c) this).f2593 == null) {
                    int i6 = f2620 + 91;
                    f2623 = i6 % 128;
                    if (i6 % 2 == 0) {
                    }
                    String str = (String) field.get(obj2);
                    if (str != null && obj != null) {
                        int i7 = f2620 + 17;
                        f2623 = i7 % 128;
                        if (i7 % 2 == 0) {
                        }
                        if (Factory.class.isAssignableFrom(obj.getClass())) {
                            ((c) this).f2593 = str;
                        }
                    }
                }
                if (((c) this).f2593 != null) {
                    return;
                }
            } catch (IllegalAccessException e) {
                LogUtils.LogError(m1983((char) 0, 158, 24).intern(), new StringBuilder().append(m1983((char) 0, FetchService.ACTION_ON_UPDATE_INTERVAL, 7).intern()).append(e.getLocalizedMessage()).toString());
            }
            i3++;
            int i8 = f2623 + 97;
            f2620 = i8 % 128;
            if (i8 % 2 != 0) {
            }
        }
    }

    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˎ */
    public final JSONObject mo1975(Activity activity) {
        JSONObject jSONObjectM1988;
        Object[] objArr = null;
        ObjectField<Object> objectField = getAgent().getObjectField(activity, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.vungle.f.2

            /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
            private static int f2625;

            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            private static char f2626;

            /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
            private static char f2627;

            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
            private static char f2628;

            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
            private static char f2629;

            /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
            private static int f2630;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/f$2;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/f$2;-><clinit>()V");
                    safedk_f$2_clinit_81be7fb653a24b43018153e69c5fd9ed();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/f$2;-><clinit>()V");
                }
            }

            static void safedk_f$2_clinit_81be7fb653a24b43018153e69c5fd9ed() {
                f2630 = 0;
                f2625 = 1;
                f2629 = (char) 55333;
                f2626 = (char) 39696;
                f2627 = (char) 34664;
                f2628 = (char) 16495;
            }

            /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0051. Please report as an issue. */
            @Override // com.soomla.traceback.ObjectFieldChecker
            public final boolean check(ObjectField objectField2) {
                int i = f2630 + 9;
                f2625 = i % 128;
                switch (i % 2 == 0 ? (char) 5 : 'L') {
                    case 'L':
                        switch (objectField2.getValue() == null ? '\f' : (char) 5) {
                            case 5:
                                break;
                            default:
                                return false;
                        }
                        break;
                    default:
                        Object value = objectField2.getValue();
                        Object[] objArr2 = null;
                        int length = objArr2.length;
                        if (value == null) {
                            return false;
                        }
                        break;
                }
                int i2 = f2625 + 115;
                f2630 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                switch (objectField2.getValue().toString().startsWith(m1991("槛\ueef4鈰䱒ࠏ⁋").intern()) ? (char) 0 : (char) 1) {
                    case 1:
                        return false;
                    default:
                        int i3 = f2630 + 43;
                        f2625 = i3 % 128;
                        switch (i3 % 2 == 0 ? (char) 1 : (char) 0) {
                        }
                        return true;
                }
            }

            /* JADX WARN: Code duplicated, block: B:11:0x0025  */
            /* JADX WARN: Code duplicated, block: B:19:0x0062  */
            /* JADX WARN: Code duplicated, block: B:26:0x0078  */
            /* JADX WARN: Code duplicated, block: B:7:0x0015  */
            /* JADX WARN: Code duplicated, block: B:9:0x0021  */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static String m1991(String str) {
                Object charArray;
                int i;
                char c;
                Object obj = null;
                Object[] objArr2 = 0;
                int i2 = f2625 + 27;
                f2630 = i2 % 128;
                switch (i2 % 2 != 0 ? (char) 1 : (char) 0) {
                    case 1:
                        super.hashCode();
                        switch (str != null ? (char) 27 : ')') {
                            case 27:
                                i = f2630 + 79;
                                f2625 = i % 128;
                                if (i % 2 == 0) {
                                    c = 1;
                                } else {
                                    c = 0;
                                }
                                switch (c) {
                                    case 1:
                                        Object charArray2 = str.toCharArray();
                                        int length = (objArr2 == true ? 1 : 0).length;
                                        charArray = charArray2;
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
                        break;
                    default:
                        if (str != null) {
                            i = f2630 + 79;
                            f2625 = i % 128;
                            if (i % 2 == 0) {
                                c = 1;
                            } else {
                                c = 0;
                            }
                            switch (c) {
                                case 1:
                                    Object charArray3 = str.toCharArray();
                                    int length2 = (objArr2 == true ? 1 : 0).length;
                                    charArray = charArray3;
                                    break;
                                default:
                                    charArray = str.toCharArray();
                                    break;
                            }
                        } else {
                            charArray = str;
                            break;
                        }
                        break;
                }
                char[] cArr = (char[]) charArray;
                char[] cArr2 = new char[cArr.length];
                char[] cArr3 = new char[2];
                for (int i3 = 0; i3 < cArr.length; i3 += 2) {
                    cArr3[0] = cArr[i3];
                    cArr3[1] = cArr[i3 + 1];
                    a.m1956(cArr3, f2626, f2629, f2627, f2628);
                    cArr2[i3] = cArr3[0];
                    cArr2[i3 + 1] = cArr3[1];
                }
                return new String(cArr2, 1, (int) cArr2[0]);
            }
        }, new FieldGetter() { // from class: com.soomla.traceback.integrations.vungle.f.1
            @Override // com.soomla.traceback.FieldGetter
            public final Field[] get(Object obj) {
                return f.this.getAgent().getFields(obj, true);
            }
        }, Arrays.asList(m1983((char) 0, 370, 21).intern()), 7);
        switch (objectField != null ? (char) 1 : (char) 0) {
            case 0:
                return null;
            default:
                int i = f2623 + 103;
                f2620 = i % 128;
                switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                    case 0:
                        jSONObjectM1988 = m1988(objectField);
                        int length = objArr.length;
                        break;
                    default:
                        jSONObjectM1988 = m1988(objectField);
                        break;
                }
                int i2 = f2623 + 109;
                f2620 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                return jSONObjectM1988;
        }
    }

    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˋ */
    public final JSONObject mo1973(WebView webView) {
        ObjectField objectField = getAgent().getObjectField(webView, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.vungle.f.7

            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            private static long f2639;

            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
            private static char[] f2640;

            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
            private static int f2641;

            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static int f2642;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/f$7;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/f$7;-><clinit>()V");
                    safedk_f$7_clinit_7e8b2a227cace9cedfc4cce8ec3ebd80();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/f$7;-><clinit>()V");
                }
            }

            static void safedk_f$7_clinit_7e8b2a227cace9cedfc4cce8ec3ebd80() {
                f2642 = 0;
                f2641 = 1;
                f2639 = -4006863961169745180L;
                f2640 = new char[]{'C', 43696, 21897, 243, 43986, 22049, 268, 44136, 22383, 586, 44215, 22425, 738, 44504};
            }

            @Override // com.soomla.traceback.ObjectFieldChecker
            public final boolean check(ObjectField objectField2) {
                int i = f2642 + 3;
                f2641 = i % 128;
                if (i % 2 == 0) {
                }
                if (!JSONObject.class.isAssignableFrom(objectField2.getField().getType())) {
                    return false;
                }
                switch (objectField2.getValue() != null ? (char) 1 : (char) 0) {
                    case 1:
                        int i2 = f2641 + 91;
                        f2642 = i2 % 128;
                        if (i2 % 2 != 0) {
                        }
                        switch (((JSONObject) objectField2.getValue()).has(m1993((char) 0, 0, 14).intern()) ? (char) 0 : (char) 1) {
                            case 1:
                                return false;
                            default:
                                return true;
                        }
                    default:
                        return false;
                }
            }

            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            private static String m1993(char c, int i, int i2) {
                char[] cArr;
                int i3 = 0;
                int i4 = f2641 + 123;
                f2642 = i4 % 128;
                switch (i4 % 2 != 0 ? (char) 0 : (char) 1) {
                    case 1:
                        cArr = new char[i2];
                        break;
                    default:
                        cArr = new char[i2];
                        break;
                }
                int i5 = f2641 + 79;
                f2642 = i5 % 128;
                if (i5 % 2 != 0) {
                }
                while (true) {
                    switch (i3 < i2 ? 'E' : 'a') {
                        case 'E':
                            cArr[i3] = (char) ((((long) f2640[i + i3]) ^ (((long) i3) * f2639)) ^ ((long) c));
                            i3++;
                            break;
                        default:
                            return new String(cArr);
                    }
                }
            }
        }, new FieldGetter() { // from class: com.soomla.traceback.integrations.vungle.f.9
            @Override // com.soomla.traceback.FieldGetter
            public final Field[] get(Object obj) {
                return f.this.getAgent().getFields(obj, true);
            }
        }, Arrays.asList(m1983((char) 0, 370, 21).intern()), 7);
        if (objectField == null) {
            int i = f2623 + 103;
            f2620 = i % 128;
            if (i % 2 != 0) {
            }
            return null;
        }
        JSONObject jSONObject = (JSONObject) objectField.getValue();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put(this.EVENT_KEY_DESTINATION_URL, jSONObject.optString(m1983((char) 26744, 391, 14).intern()));
            jSONObject2.put(m1983((char) 14460, IronSourceConstants.BANNER_AD_OPENED, 7).intern(), jSONObject.optString(m1983((char) 31868, IronSourceConstants.RELOAD_BANNER_CODE, 8).intern(), null));
            jSONObject2.put(m1983((char) 5051, 420, 7).intern(), jSONObject.optString(m1983((char) 41946, 427, 15).intern(), null));
        } catch (JSONException e) {
        }
        int i2 = f2620 + 97;
        f2623 = i2 % 128;
        if (i2 % 2 == 0) {
        }
        return jSONObject2;
    }

    /* JADX WARN: Code duplicated, block: B:124:0x0309  */
    /* JADX WARN: Code duplicated, block: B:127:0x0314  */
    /* JADX WARN: Code duplicated, block: B:132:0x0323  */
    /* JADX WARN: Code duplicated, block: B:15:0x0075 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:21:0x0091 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:33:0x00de  */
    /* JADX WARN: Code duplicated, block: B:58:0x018a A[Catch: Exception -> 0x024a, TRY_LEAVE, TryCatch #0 {Exception -> 0x024a, blocks: (B:3:0x0007, B:5:0x002f, B:7:0x003d, B:9:0x0049, B:11:0x005b, B:14:0x0072, B:31:0x00cb, B:17:0x0078, B:25:0x00a0, B:26:0x00a7, B:29:0x00c3, B:105:0x02a8, B:90:0x0243, B:100:0x028d, B:34:0x00e0, B:36:0x00f3, B:38:0x0106, B:40:0x0119, B:45:0x013e, B:48:0x014d, B:49:0x0150, B:56:0x017c, B:58:0x018a, B:66:0x01b4, B:74:0x01d9, B:77:0x01e9, B:79:0x01ee, B:81:0x0201, B:83:0x0214, B:86:0x022a, B:87:0x022d, B:120:0x02ef, B:101:0x0294, B:103:0x029c, B:104:0x02a2, B:117:0x02df, B:30:0x00c6), top: B:133:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x019d  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x01ee A[Catch: Exception -> 0x024a, TryCatch #0 {Exception -> 0x024a, blocks: (B:3:0x0007, B:5:0x002f, B:7:0x003d, B:9:0x0049, B:11:0x005b, B:14:0x0072, B:31:0x00cb, B:17:0x0078, B:25:0x00a0, B:26:0x00a7, B:29:0x00c3, B:105:0x02a8, B:90:0x0243, B:100:0x028d, B:34:0x00e0, B:36:0x00f3, B:38:0x0106, B:40:0x0119, B:45:0x013e, B:48:0x014d, B:49:0x0150, B:56:0x017c, B:58:0x018a, B:66:0x01b4, B:74:0x01d9, B:77:0x01e9, B:79:0x01ee, B:81:0x0201, B:83:0x0214, B:86:0x022a, B:87:0x022d, B:120:0x02ef, B:101:0x0294, B:103:0x029c, B:104:0x02a2, B:117:0x02df, B:30:0x00c6), top: B:133:0x0007 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:115:0x02d8. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:54:0x0172. Please report as an issue. */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x0075, please report this as an issue */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private JSONObject m1988(ObjectField<Object> objectField) {
        String str;
        boolean z;
        char c;
        int i;
        char c2;
        int i2;
        char c3;
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        try {
            Field[] fieldArrCombineFields = getAgent().combineFields(objectField.getValue().getClass().getDeclaredFields(), objectField.getValue().getClass().getSuperclass().getDeclaredFields());
            int length = fieldArrCombineFields.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    Field field = fieldArrCombineFields[i3];
                    field.setAccessible(true);
                    if (field.getType() == String.class && (str = (String) field.get(objectField.getValue())) != null) {
                        if (!str.startsWith(m1983((char) 0, 642, 7).intern())) {
                            switch (!str.startsWith(m1983((char) 46059, 649, 8).intern()) ? '9' : '>') {
                                case '9':
                                    int i4 = f2620 + 97;
                                    f2623 = i4 % 128;
                                    switch (i4 % 2 == 0 ? (char) 1 : (char) 0) {
                                        case 0:
                                            z = str.startsWith(m1983((char) 0, 657, 9).intern());
                                            break;
                                        default:
                                            if (!str.startsWith(m1983((char) 0, 8798, 6).intern())) {
                                            }
                                            break;
                                    }
                                default:
                                    break;
                            }
                        }
                        if (z) {
                            switch (!m1986(str, m1983((char) 40395, 470, 13).intern()) ? (char) 0 : (char) 1) {
                                case 0:
                                    if (!m1986(str, m1983((char) 0, 483, 10).intern()) && !m1986(str, m1983((char) 0, 493, 11).intern()) && !m1986(str, m1983((char) 0, 504, 11).intern()) && !m1986(str, m1983((char) 0, 515, 19).intern())) {
                                        int i5 = f2620 + 17;
                                        f2623 = i5 % 128;
                                        if (i5 % 2 == 0) {
                                        }
                                        switch (!m1986(str, m1983((char) 20753, 534, 11).intern()) ? (char) 0 : (char) 1) {
                                            default:
                                                if (!m1986(str, m1983((char) 39882, 545, 11).intern())) {
                                                    int i6 = f2620 + 49;
                                                    f2623 = i6 % 128;
                                                    switch (i6 % 2 == 0 ? (char) 1 : (char) 0) {
                                                        case 1:
                                                            if (!m1986(str, m1983((char) 64990, 31535, 12).intern())) {
                                                                if (m1986(str, m1983((char) 0, 567, 10).intern())) {
                                                                    c = 0;
                                                                } else {
                                                                    c = 1;
                                                                }
                                                                switch (c) {
                                                                    case 1:
                                                                        i = f2623 + 55;
                                                                        f2620 = i % 128;
                                                                        if (i % 2 != 0) {
                                                                        }
                                                                        if (m1986(str, m1983((char) 0, 577, 10).intern())) {
                                                                            c2 = 0;
                                                                        } else {
                                                                            c2 = 1;
                                                                        }
                                                                        switch (c2) {
                                                                            case 1:
                                                                                i2 = f2623 + 9;
                                                                                f2620 = i2 % 128;
                                                                                if (i2 % 2 != 0) {
                                                                                }
                                                                                if (m1986(str, m1983((char) 0, 587, 10).intern())) {
                                                                                    c3 = 'A';
                                                                                } else {
                                                                                    c3 = 26;
                                                                                }
                                                                                switch (c3) {
                                                                                    case 26:
                                                                                        if (m1986(str, m1983((char) 0, 597, 10).intern()) && !m1986(str, m1983((char) 0, 607, 10).intern())) {
                                                                                            switch (!m1986(str, m1983((char) 24315, 617, 18).intern()) ? '\r' : '^') {
                                                                                                default:
                                                                                                    if (!m1986(str, m1983((char) 14443, 635, 7).intern())) {
                                                                                                        z2 = false;
                                                                                                        break;
                                                                                                    }
                                                                                                case '^':
                                                                                                    z2 = true;
                                                                                                    break;
                                                                                            }
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        break;
                                                                                }
                                                                            default:
                                                                                z2 = true;
                                                                                break;
                                                                        }
                                                                    default:
                                                                        z2 = true;
                                                                        break;
                                                                }
                                                            }
                                                            break;
                                                        default:
                                                            if (!m1986(str, m1983((char) 64990, 556, 11).intern())) {
                                                                if (m1986(str, m1983((char) 0, 567, 10).intern())) {
                                                                    c = 1;
                                                                } else {
                                                                    c = 0;
                                                                }
                                                                switch (c) {
                                                                    case 1:
                                                                        i = f2623 + 55;
                                                                        f2620 = i % 128;
                                                                        if (i % 2 != 0) {
                                                                        }
                                                                        if (m1986(str, m1983((char) 0, 577, 10).intern())) {
                                                                            c2 = 1;
                                                                        } else {
                                                                            c2 = 0;
                                                                        }
                                                                        switch (c2) {
                                                                            case 1:
                                                                                i2 = f2623 + 9;
                                                                                f2620 = i2 % 128;
                                                                                if (i2 % 2 != 0) {
                                                                                }
                                                                                if (m1986(str, m1983((char) 0, 587, 10).intern())) {
                                                                                    c3 = 26;
                                                                                } else {
                                                                                    c3 = 'A';
                                                                                }
                                                                                switch (c3) {
                                                                                    case 26:
                                                                                        if (m1986(str, m1983((char) 0, 597, 10).intern())) {
                                                                                        }
                                                                                        break;
                                                                                    default:
                                                                                        break;
                                                                                }
                                                                            default:
                                                                                z2 = true;
                                                                                break;
                                                                        }
                                                                    default:
                                                                        z2 = true;
                                                                        break;
                                                                }
                                                            }
                                                            break;
                                                    }
                                                }
                                            case 1:
                                                z2 = true;
                                                break;
                                        }
                                    }
                                default:
                                    z2 = true;
                                    break;
                            }
                            if (z2) {
                                jSONObject.put(this.EVENT_KEY_DESTINATION_URL, str);
                            } else {
                                int i7 = f2620 + 85;
                                f2623 = i7 % 128;
                                if (i7 % 2 == 0) {
                                    jSONObject.put(this.EVENT_KEY_FINAL_URL, str);
                                    Object[] objArr = null;
                                    int length2 = objArr.length;
                                } else {
                                    jSONObject.put(this.EVENT_KEY_FINAL_URL, str);
                                }
                            }
                            String queryParameter = getAgent().getQueryParameter(str, m1983((char) 19014, 442, 5).intern());
                            switch (!TextUtils.isEmpty(queryParameter) ? (char) 0 : (char) 1) {
                                case 0:
                                    jSONObject.put(this.EVENT_KEY_ADVERTISER_ID, queryParameter);
                                    jSONObject.put(this.EVENT_KEY_ADVERTISER_ID_TYPE, Advertising.AdvertiserIdType.PACKAGE_NAME.getValue());
                                    break;
                            }
                        } else if (jSONObject.has(this.EVENT_KEY_DESTINATION_URL)) {
                            jSONObject.put(this.EVENT_KEY_FINAL_URL, str);
                        } else {
                            jSONObject.put(this.EVENT_KEY_DESTINATION_URL, str);
                        }
                    }
                    i3++;
                } else {
                    int i8 = f2623 + 73;
                    f2620 = i8 % 128;
                    if (i8 % 2 != 0) {
                    }
                }
            }
        } catch (Exception e) {
            getAgent().sendErrorForIntegration(m1983((char) 0, 158, 24).intern(), m1983((char) 51626, 447, 23).intern(), getConnector().getConnectorDisplayName(), e);
        }
        if (jSONObject.length() <= 0) {
            return null;
        }
        int i9 = f2623 + 3;
        f2620 = i9 % 128;
        if (i9 % 2 == 0) {
            return jSONObject;
        }
        int i10 = 83 / 0;
        return jSONObject;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static boolean m1986(String str, String str2) {
        if (str.startsWith(new StringBuilder().append(m1983((char) 0, 642, 7).intern()).append(str2).toString())) {
            return true;
        }
        switch (!str.startsWith(new StringBuilder().append(m1983((char) 46059, 649, 8).intern()).append(str2).toString()) ? (char) 22 : 'U') {
            case 'U':
                return true;
            default:
                int i = f2623 + 5;
                f2620 = i % 128;
                if (i % 2 != 0) {
                }
                switch (str.substring(str.indexOf(m1983((char) 0, 666, 1).intern()) + 1).startsWith(str2) ? 'E' : (char) 25) {
                    case 25:
                        int i2 = f2620 + 7;
                        f2623 = i2 % 128;
                        if (i2 % 2 == 0) {
                        }
                        return false;
                    default:
                        return true;
                }
        }
    }

    @Override // com.soomla.traceback.integrations.vungle.c
    /* JADX INFO: renamed from: ˋ */
    public final void mo1974(Activity activity) {
        boolean zContains;
        Advertising.AdType adType;
        this.f2594 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(activity.getIntent(), m1983((char) 54904, 330, 20).intern());
        ObjectField objectField = getAgent().getObjectField(activity, new ObjectFieldChecker() { // from class: com.soomla.traceback.integrations.vungle.f.3

            /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
            private static int f2632;

            /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
            private static long f2633;

            /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
            private static int f2634;

            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static char[] f2635;

            static {
                Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/integrations/vungle/f$3;-><clinit>()V");
                if (DexBridge.isSDKEnabled("com.soomla")) {
                    StartTimeStats startTimeStats = StartTimeStats.getInstance();
                    startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/integrations/vungle/f$3;-><clinit>()V");
                    safedk_f$3_clinit_37fd5b30f38c6e3d8062b93346c4406b();
                    startTimeStats.stopMeasure("Lcom/soomla/traceback/integrations/vungle/f$3;-><clinit>()V");
                }
            }

            static void safedk_f$3_clinit_37fd5b30f38c6e3d8062b93346c4406b() {
                f2632 = 0;
                f2634 = 1;
                f2633 = -3595908141667924000L;
                f2635 = new char[]{'i', 51091, 36767, 22473, 8174, 59139, 44837, 30542, 16244, 1673, 52918, 38601, 24314, 9733, 60964};
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.soomla.traceback.ObjectFieldChecker
            public final boolean check(ObjectField objectField2) {
                Object obj = null;
                Object[] objArr = 0;
                int i = f2632 + 125;
                f2634 = i % 128;
                switch (i % 2 == 0 ? (char) 0 : (char) 1) {
                    case 1:
                        switch (objectField2.getValue() != null ? (char) 1 : (char) 0) {
                            case 1:
                                break;
                            default:
                                return false;
                        }
                        break;
                    default:
                        Object value = objectField2.getValue();
                        int length = (objArr == true ? 1 : 0).length;
                        switch (value != null ? (char) 0 : (char) 1) {
                            case 0:
                                break;
                            default:
                                return false;
                        }
                        break;
                }
                if (!objectField2.getValue().toString().contains(m1992((char) 0, 0, 15).intern())) {
                    return false;
                }
                int i2 = f2634 + 77;
                f2632 = i2 % 128;
                if (i2 % 2 == 0) {
                    return true;
                }
                super.hashCode();
                return true;
            }

            /* JADX WARN: Switch 'out' block B:5:0x0010 for B:7:0x0014 already processed. Defaulting to fallback option. */
            /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
            private static String m1992(char c, int i, int i2) {
                int i3 = f2632 + 31;
                f2634 = i3 % 128;
                if (i3 % 2 == 0) {
                }
                char[] cArr = new char[i2];
                int i4 = 0;
                while (true) {
                    switch (i4 < i2 ? '6' : '-') {
                        case '-':
                            break;
                        default:
                            int i5 = f2634 + 37;
                            f2632 = i5 % 128;
                            switch (i5 % 2 != 0 ? (char) 0 : (char) 1) {
                                case 1:
                                    cArr[i4] = (char) ((((long) f2635[i + i4]) ^ (((long) i4) * f2633)) ^ ((long) c));
                                    i4++;
                                    break;
                                default:
                                    cArr[i4] = (char) ((((long) f2635[i >>> i4]) & (((long) i4) / f2633)) / ((long) c));
                                    i4 += 15;
                                    break;
                            }
                            break;
                    }
                    return new String(cArr);
                }
            }
        }, new FieldGetter() { // from class: com.soomla.traceback.integrations.vungle.f.4
            @Override // com.soomla.traceback.FieldGetter
            public final Field[] get(Object obj) {
                return f.this.getAgent().getFields(obj, true);
            }
        }, Arrays.asList(m1983((char) 0, 370, 21).intern()), 7);
        if (objectField != null) {
            String string = objectField.getValue().toString();
            switch (string.contains(m1983((char) 0, 350, 15).intern()) ? (char) 0 : (char) 1) {
                case 0:
                    String strSubstring = string.substring(string.indexOf(m1983((char) 0, 350, 15).intern()) + m1983((char) 0, 350, 15).intern().length());
                    switch (strSubstring.contains(m1983((char) 0, 365, 1).intern()) ? '9' : '@') {
                        case '9':
                            zContains = strSubstring.substring(0, strSubstring.indexOf(m1983((char) 0, 365, 1).intern())).contains(m1983((char) 45884, 366, 4).intern());
                            break;
                    }
                default:
                    zContains = false;
                    break;
            }
        } else {
            int i = f2623 + 117;
            f2620 = i % 128;
            if (i % 2 != 0) {
            }
            zContains = false;
        }
        switch (zContains ? (char) 1 : (char) 0) {
            case 0:
                adType = Advertising.AdType.VIDEO;
                break;
            default:
                int i2 = f2620 + 9;
                f2623 = i2 % 128;
                if (i2 % 2 != 0) {
                    adType = Advertising.AdType.REWARDED_VIDEO;
                } else {
                    adType = Advertising.AdType.REWARDED_VIDEO;
                    Object[] objArr = null;
                    int length = objArr.length;
                }
                break;
        }
        this.f2596 = adType;
        ((c) this).f2595 = mo1975(activity);
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1983(char c, int i, int i2) {
        int i3 = 0;
        int i4 = f2623 + 61;
        f2620 = i4 % 128;
        if (i4 % 2 != 0) {
        }
        char[] cArr = new char[i2];
        int i5 = f2623 + 97;
        f2620 = i5 % 128;
        switch (i5 % 2 != 0 ? (char) 4 : (char) 24) {
        }
        while (true) {
            switch (i3 < i2 ? (char) 1 : (char) 0) {
                case 0:
                    String str = new String(cArr);
                    int i6 = f2623 + 75;
                    f2620 = i6 % 128;
                    if (i6 % 2 != 0) {
                    }
                    return str;
                default:
                    cArr[i3] = (char) ((((long) f2621[i + i3]) ^ (((long) i3) * f2622)) ^ ((long) c));
                    i3++;
                    break;
            }
        }
    }
}
