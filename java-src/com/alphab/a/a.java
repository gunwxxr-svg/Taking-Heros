package com.alphab.a;

import android.text.TextUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AlphabBase64Util.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private static Map<Character, Character> a = null;
    private static Map<Character, Character> b = null;

    public static String safedk_a_a_decda8b47d4f9fc439e1fea1d5014a80(byte[] p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/a;->a([B)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/a;->a([B)Ljava/lang/String;");
        String strA = com.mintegral.msdk.base.utils.a.a(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/a;->a([B)Ljava/lang/String;");
        return strA;
    }

    public static byte[] safedk_a_a_f463ee6892b7daa69b8b61b8a004c5da(String p0) {
        Logger.d("Mintegral|SafeDK: Call> Lcom/mintegral/msdk/base/utils/a;->a(Ljava/lang/String;)[B");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (byte[]) DexBridge.generateEmptyObject("[B");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/base/utils/a;->a(Ljava/lang/String;)[B");
        byte[] bArrA = com.mintegral.msdk.base.utils.a.a(p0);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/base/utils/a;->a(Ljava/lang/String;)[B");
        return bArrA;
    }

    public static String a(String str) {
        char[] charArray;
        Character chValueOf;
        try {
            if (!TextUtils.isEmpty(str) && (charArray = safedk_a_a_decda8b47d4f9fc439e1fea1d5014a80(str.getBytes()).toCharArray()) != null && charArray.length > 0) {
                char[] cArr = new char[charArray.length];
                for (int i = 0; i < charArray.length; i++) {
                    char c = charArray[i];
                    if (a == null) {
                        HashMap map = new HashMap();
                        a = map;
                        map.put('A', 'u');
                        a.put('B', 'V');
                        a.put('C', 'U');
                        a.put('D', 'o');
                        a.put('E', 'X');
                        a.put('F', 'c');
                        a.put('G', '3');
                        a.put('H', 'p');
                        a.put('I', 'C');
                        a.put('J', 'n');
                        a.put('K', 'D');
                        a.put('L', 'F');
                        a.put('M', 'v');
                        a.put('N', 'b');
                        a.put('O', '8');
                        a.put('P', 'l');
                        a.put('Q', 'N');
                        a.put('R', 'J');
                        a.put('S', 'j');
                        a.put('T', '9');
                        a.put('U', 'Z');
                        a.put('V', 'H');
                        a.put('W', 'E');
                        a.put('X', 'i');
                        a.put('Y', 'a');
                        a.put('Z', '7');
                        a.put('a', 'Q');
                        a.put('b', 'Y');
                        a.put('c', 'r');
                        a.put('d', 'f');
                        a.put('e', 'S');
                        a.put('f', 'm');
                        a.put('g', 'R');
                        a.put('h', 'O');
                        a.put('i', 'k');
                        a.put('j', 'G');
                        a.put('k', 'K');
                        a.put('l', 'A');
                        a.put('m', '0');
                        a.put('n', 'e');
                        a.put('o', 'h');
                        a.put('p', 'I');
                        a.put('q', 'd');
                        a.put('r', 't');
                        a.put('s', 'z');
                        a.put('t', 'B');
                        a.put('u', '6');
                        a.put('v', '4');
                        a.put('w', 'M');
                        a.put('x', 'q');
                        a.put('y', '2');
                        a.put('z', 'g');
                        a.put('0', 'P');
                        a.put('1', '5');
                        a.put('2', 's');
                        a.put('3', 'y');
                        a.put('4', 'T');
                        a.put('5', 'L');
                        a.put('6', '1');
                        a.put('7', 'w');
                        a.put('8', 'W');
                        a.put('9', 'x');
                        a.put('+', '+');
                        a.put('/', '/');
                    }
                    if (a.containsKey(Character.valueOf(c))) {
                        chValueOf = a.get(Character.valueOf(c));
                    } else {
                        chValueOf = Character.valueOf(c);
                    }
                    cArr[i] = chValueOf.charValue();
                }
                return new String(cArr);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public static String b(String str) {
        String str2;
        String str3;
        Character chValueOf;
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            char[] charArray = str.toCharArray();
            if (charArray == null || charArray.length <= 0) {
                str3 = "";
            } else {
                char[] cArr = new char[charArray.length];
                for (int i = 0; i < charArray.length; i++) {
                    char c = charArray[i];
                    if (b == null) {
                        HashMap map = new HashMap();
                        b = map;
                        map.put('u', 'A');
                        b.put('V', 'B');
                        b.put('U', 'C');
                        b.put('o', 'D');
                        b.put('X', 'E');
                        b.put('c', 'F');
                        b.put('3', 'G');
                        b.put('p', 'H');
                        b.put('C', 'I');
                        b.put('n', 'J');
                        b.put('D', 'K');
                        b.put('F', 'L');
                        b.put('v', 'M');
                        b.put('b', 'N');
                        b.put('8', 'O');
                        b.put('l', 'P');
                        b.put('N', 'Q');
                        b.put('J', 'R');
                        b.put('j', 'S');
                        b.put('9', 'T');
                        b.put('Z', 'U');
                        b.put('H', 'V');
                        b.put('E', 'W');
                        b.put('i', 'X');
                        b.put('a', 'Y');
                        b.put('7', 'Z');
                        b.put('Q', 'a');
                        b.put('Y', 'b');
                        b.put('r', 'c');
                        b.put('f', 'd');
                        b.put('S', 'e');
                        b.put('m', 'f');
                        b.put('R', 'g');
                        b.put('O', 'h');
                        b.put('k', 'i');
                        b.put('G', 'j');
                        b.put('K', 'k');
                        b.put('A', 'l');
                        b.put('0', 'm');
                        b.put('e', 'n');
                        b.put('h', 'o');
                        b.put('I', 'p');
                        b.put('d', 'q');
                        b.put('t', 'r');
                        b.put('z', 's');
                        b.put('B', 't');
                        b.put('6', 'u');
                        b.put('4', 'v');
                        b.put('M', 'w');
                        b.put('q', 'x');
                        b.put('2', 'y');
                        b.put('g', 'z');
                        b.put('P', '0');
                        b.put('5', '1');
                        b.put('s', '2');
                        b.put('y', '3');
                        b.put('T', '4');
                        b.put('L', '5');
                        b.put('1', '6');
                        b.put('w', '7');
                        b.put('W', '8');
                        b.put('x', '9');
                        b.put('+', '+');
                        b.put('/', '/');
                    }
                    if (b.containsKey(Character.valueOf(c))) {
                        chValueOf = b.get(Character.valueOf(c));
                    } else {
                        chValueOf = Character.valueOf(c);
                    }
                    cArr[i] = chValueOf.charValue();
                }
                str3 = new String(cArr);
            }
            try {
                return new String(safedk_a_a_f463ee6892b7daa69b8b61b8a004c5da(str3));
            } catch (Exception e) {
                e = e;
                str2 = str3;
            }
        } catch (Exception e2) {
            e = e2;
            str2 = "";
        }
        e.printStackTrace();
        return str2;
    }
}
