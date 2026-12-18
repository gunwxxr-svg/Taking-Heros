package com.google.obf;

import java.util.logging.Logger;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
final class ja {
    private static final Logger a = Logger.getLogger(ja.class.getName());
    private static final iz b = a();

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    private static final class a implements iz {
        private a() {
        }
    }

    private ja() {
    }

    static boolean a(String str) {
        return str == null || str.isEmpty();
    }

    private static iz a() {
        return new a();
    }
}
