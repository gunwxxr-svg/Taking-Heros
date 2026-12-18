package com.google.obf;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
public final class an {
    private static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public final int a;
    public final int b;

    public static an a(String str, String str2) {
        if (!"iTunSMPB".equals(str)) {
            return null;
        }
        Matcher matcher = c.matcher(str2);
        if (!matcher.find()) {
            return null;
        }
        try {
            int i = Integer.parseInt(matcher.group(1), 16);
            int i2 = Integer.parseInt(matcher.group(2), 16);
            if (i == 0 && i2 == 0) {
                return null;
            }
            return new an(i, i2);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static an a(int i) {
        int i2 = i >> 12;
        int i3 = i & 4095;
        if (i2 == 0 && i3 == 0) {
            return null;
        }
        return new an(i2, i3);
    }

    private an(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
