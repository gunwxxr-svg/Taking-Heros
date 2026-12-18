package com.outfit7.util;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class DisableScrollbarFading {
    public static final DisableScrollbarFading instance;

    abstract void doit(View view);

    static {
        instance = Integer.parseInt(Build.VERSION.SDK) < 5 ? new Old() : new New();
    }

    public static void doIt(View lv) {
        instance.doit(lv);
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class Old extends DisableScrollbarFading {
        private Old() {
        }

        @Override // com.outfit7.util.DisableScrollbarFading
        void doit(View lv) {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class New extends DisableScrollbarFading {
        private New() {
        }

        @Override // com.outfit7.util.DisableScrollbarFading
        void doit(View lv) {
            lv.setScrollbarFadingEnabled(false);
        }
    }
}
