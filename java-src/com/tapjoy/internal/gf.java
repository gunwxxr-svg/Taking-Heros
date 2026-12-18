package com.tapjoy.internal;

import com.safedk.android.internal.partials.TapJoyFilesBridge;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class gf {
    private final File a;

    public gf(File file) {
        this.a = file;
    }

    public final synchronized boolean a() {
        boolean z = false;
        synchronized (this) {
            if (b() == null) {
                try {
                    bl.a(this.a, UUID.randomUUID().toString());
                    if (b() != null) {
                        z = true;
                    }
                } catch (IOException e) {
                    try {
                        TapJoyFilesBridge.fileDelete(this.a);
                        throw e;
                    } catch (IOException e2) {
                    }
                }
            }
        }
        return z;
    }

    final String b() {
        if (TapJoyFilesBridge.fileExists(this.a)) {
            try {
                String strA = bl.a(this.a, ap.c);
                if (strA.length() > 0) {
                    return strA;
                }
            } catch (IOException e) {
            }
        }
        return null;
    }
}
