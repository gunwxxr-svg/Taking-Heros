package okio.hyprmx;

import android.support.v4.media.session.PlaybackStateCompat;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class e {

    @Nullable
    static d a;
    static long b;

    private e() {
    }

    static d a() {
        synchronized (e.class) {
            if (a != null) {
                d dVar = a;
                a = dVar.f;
                dVar.f = null;
                b -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                return dVar;
            }
            return new d();
        }
    }

    static void a(d dVar) {
        if (dVar.f != null || dVar.g != null) {
            throw new IllegalArgumentException();
        }
        if (!dVar.d) {
            synchronized (e.class) {
                if (b + PlaybackStateCompat.ACTION_PLAY_FROM_URI <= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                    b += PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                    dVar.f = a;
                    dVar.c = 0;
                    dVar.b = 0;
                    a = dVar;
                }
            }
        }
    }
}
