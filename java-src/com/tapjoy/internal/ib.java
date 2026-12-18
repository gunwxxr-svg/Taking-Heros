package com.tapjoy.internal;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: classes2.dex */
final class ib {
    static ia a;
    static long b;

    private ib() {
    }

    static ia a() {
        synchronized (ib.class) {
            if (a != null) {
                ia iaVar = a;
                a = iaVar.f;
                iaVar.f = null;
                b -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                return iaVar;
            }
            return new ia();
        }
    }

    static void a(ia iaVar) {
        if (iaVar.f != null || iaVar.g != null) {
            throw new IllegalArgumentException();
        }
        if (!iaVar.d) {
            synchronized (ib.class) {
                if (b + PlaybackStateCompat.ACTION_PLAY_FROM_URI <= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    b += PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                    iaVar.f = a;
                    iaVar.c = 0;
                    iaVar.b = 0;
                    a = iaVar;
                }
            }
        }
    }
}
