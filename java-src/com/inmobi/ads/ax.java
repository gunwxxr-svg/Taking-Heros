package com.inmobi.ads;

import android.media.MediaMetadataRetriever;
import java.io.IOException;

/* JADX INFO: compiled from: NativeTimer.java */
/* JADX INFO: loaded from: classes.dex */
public final class ax {
    a a;
    a b;

    public ax(a aVar, a aVar2) {
        this.a = aVar;
        this.b = aVar2;
    }

    /* JADX INFO: compiled from: NativeTimer.java */
    public static class a {
        private long a;
        private long b;
        private String c;
        private ak d;

        public a(long j, long j2, String str, ak akVar) {
            this.a = j;
            this.b = j2;
            this.c = str;
            this.d = akVar;
        }

        public final long a() throws IOException {
            bb bbVar;
            String strB;
            long j = this.a;
            ag agVarB = this.d.b(this.c);
            if (agVarB == null || !(agVarB instanceof bb) || (bbVar = (bb) agVarB) == null || (strB = bbVar.b().b()) == null) {
                return j;
            }
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(strB);
            long jIntValue = (long) (((((long) Integer.valueOf(mediaMetadataRetriever.extractMetadata(9)).intValue()) / 1000) * ((this.b * 1.0d) / 100.0d)) + j);
            mediaMetadataRetriever.release();
            return jIntValue;
        }
    }
}
