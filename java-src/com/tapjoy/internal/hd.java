package com.tapjoy.internal;

/* JADX INFO: loaded from: classes.dex */
public final class hd {
    public float a;
    public int b;

    public static hd a(String str) {
        if (ct.c(str)) {
            return null;
        }
        try {
            hd hdVar = new hd();
            int length = str.length();
            char cCharAt = str.charAt(length - 1);
            if (cCharAt == 'w') {
                hdVar.a = Float.valueOf(str.substring(0, length - 1)).floatValue();
                hdVar.b = 1;
            } else if (cCharAt == 'h') {
                hdVar.a = Float.valueOf(str.substring(0, length - 1)).floatValue();
                hdVar.b = 2;
            } else {
                hdVar.a = Float.valueOf(str).floatValue();
                hdVar.b = 0;
            }
            return hdVar;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public final float a(float f, float f2) {
        if (this.b == 1) {
            return (this.a * f) / 100.0f;
        }
        if (this.b == 2) {
            return (this.a * f2) / 100.0f;
        }
        return this.a;
    }
}
