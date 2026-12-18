package com.tapjoy.internal;

import com.safedk.android.internal.partials.TapJoyFilesBridge;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public final class aa {
    public static String a(File file, File file2) {
        String string = null;
        String strB = TapJoyFilesBridge.fileExists(file) ? ct.b(bl.a(file)) : null;
        if (file2 != null && TapJoyFilesBridge.fileExists(file2)) {
            string = ct.b(bl.a(file2));
        }
        Object[] objArr = {file, file2, strB, string};
        if (strB == null) {
            if (string == null) {
                string = UUID.randomUUID().toString();
                if (file2 != null) {
                    try {
                        bl.a(file2, string);
                    } catch (IOException e) {
                    }
                }
            }
            try {
                bl.a(file, string);
            } catch (IOException e2) {
            }
            if (!string.equals(bl.a(file))) {
            }
            return string;
        }
        if (string == null && file2 != null) {
            try {
                bl.a(file2, strB);
                return strB;
            } catch (IOException e3) {
            }
        }
        return strB;
    }
}
