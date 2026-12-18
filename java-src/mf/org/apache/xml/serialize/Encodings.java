package mf.org.apache.xml.serialize;

import com.google.android.exoplayer2.C;
import com.safedk.android.internal.special.SpecialsBridge;
import java.io.UnsupportedEncodingException;
import java.util.Hashtable;
import java.util.Locale;
import mf.org.apache.xerces.util.EncodingMap;

/* JADX INFO: loaded from: classes2.dex */
public class Encodings {
    static final int DEFAULT_LAST_PRINTABLE = 127;
    static final String JIS_DANGER_CHARS = "\\~\u007f¢£¥¬—―‖…‾‾∥∯〜＼～￠￡￢￣";
    static final int LAST_PRINTABLE_UNICODE = 65535;
    static final String DEFAULT_ENCODING = "UTF8";
    static final String[] UNICODE_ENCODINGS = {"Unicode", "UnicodeBig", "UnicodeLittle", "GB2312", DEFAULT_ENCODING, C.UTF16_NAME};
    static Hashtable _encodings = new Hashtable();

    static EncodingInfo getEncodingInfo(String encoding, boolean allowJavaNames) throws UnsupportedEncodingException {
        if (encoding == null) {
            EncodingInfo eInfo = (EncodingInfo) SpecialsBridge.hashtableGet(_encodings, DEFAULT_ENCODING);
            if (eInfo != null) {
                return eInfo;
            }
            EncodingInfo eInfo2 = new EncodingInfo(EncodingMap.getJava2IANAMapping(DEFAULT_ENCODING), DEFAULT_ENCODING, 65535);
            SpecialsBridge.hashtablePut(_encodings, DEFAULT_ENCODING, eInfo2);
            return eInfo2;
        }
        String encoding2 = encoding.toUpperCase(Locale.ENGLISH);
        String jName = EncodingMap.getIANA2JavaMapping(encoding2);
        if (jName == null) {
            if (allowJavaNames) {
                EncodingInfo.testJavaEncodingName(encoding2);
                EncodingInfo eInfo3 = (EncodingInfo) SpecialsBridge.hashtableGet(_encodings, encoding2);
                if (eInfo3 != null) {
                    return eInfo3;
                }
                int i = 0;
                while (i < UNICODE_ENCODINGS.length) {
                    if (!UNICODE_ENCODINGS[i].equalsIgnoreCase(encoding2)) {
                        i++;
                    } else {
                        eInfo3 = new EncodingInfo(EncodingMap.getJava2IANAMapping(encoding2), encoding2, 65535);
                        break;
                    }
                }
                if (i == UNICODE_ENCODINGS.length) {
                    eInfo3 = new EncodingInfo(EncodingMap.getJava2IANAMapping(encoding2), encoding2, DEFAULT_LAST_PRINTABLE);
                }
                SpecialsBridge.hashtablePut(_encodings, encoding2, eInfo3);
                return eInfo3;
            }
            throw new UnsupportedEncodingException(encoding2);
        }
        EncodingInfo eInfo4 = (EncodingInfo) SpecialsBridge.hashtableGet(_encodings, jName);
        if (eInfo4 != null) {
            return eInfo4;
        }
        int i2 = 0;
        while (i2 < UNICODE_ENCODINGS.length) {
            if (!UNICODE_ENCODINGS[i2].equalsIgnoreCase(jName)) {
                i2++;
            } else {
                eInfo4 = new EncodingInfo(encoding2, jName, 65535);
                break;
            }
        }
        if (i2 == UNICODE_ENCODINGS.length) {
            eInfo4 = new EncodingInfo(encoding2, jName, DEFAULT_LAST_PRINTABLE);
        }
        SpecialsBridge.hashtablePut(_encodings, jName, eInfo4);
        return eInfo4;
    }
}
