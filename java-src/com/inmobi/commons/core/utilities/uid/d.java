package com.inmobi.commons.core.utilities.uid;

import android.util.Base64;
import com.mintegral.msdk.base.utils.CommonMD5;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: UidMap.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {
    private Map<String, Boolean> a;

    public d(Map<String, Boolean> map) {
        this.a = map;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003f  */
    public final Map<String, String> a(String str, boolean z) {
        String strA;
        HashMap map = new HashMap();
        try {
            if (!this.a.get("GPID").booleanValue()) {
                strA = null;
                a(str, z, map, strA);
            } else {
                c.a();
                a aVarF = c.f();
                if (aVarF == null) {
                    strA = null;
                } else {
                    strA = aVarF.a;
                    if (strA != null) {
                        if (z) {
                            try {
                                strA = a(strA, str);
                            } catch (Exception e) {
                                d.class.getSimpleName();
                                a(str, z, map, strA);
                            }
                        }
                        map.put("GPID", strA);
                    }
                }
                a(str, z, map, strA);
            }
        } catch (Exception e2) {
            strA = null;
        }
        return map;
    }

    private void a(String str, boolean z, Map<String, String> map, String str2) {
        try {
            if (this.a.get("UM5").booleanValue() && str2 == null) {
                c.a();
                c.a();
                String strA = c.a(c.e(), CommonMD5.TAG);
                if (z) {
                    strA = a(strA, str);
                }
                map.put("UM5", strA);
            }
            if (this.a.get("O1").booleanValue() && str2 == null) {
                c.a();
                c.a();
                String strA2 = c.a(c.e(), "SHA-1");
                if (z) {
                    strA2 = a(strA2, str);
                }
                map.put("O1", strA2);
            }
        } catch (Exception e) {
            d.class.getSimpleName();
        }
    }

    private static String a(String str, String str2) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            byte[] bArr = new byte[bytes.length];
            byte[] bytes2 = str2.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                bArr[i] = (byte) (bytes[i] ^ bytes2[i % bytes2.length]);
            }
            return new String(Base64.encode(bArr, 2), "UTF-8");
        } catch (UnsupportedEncodingException e) {
            return "";
        }
    }
}
