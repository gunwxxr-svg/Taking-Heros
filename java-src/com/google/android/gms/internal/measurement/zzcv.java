package com.google.android.gms.internal.measurement;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcv {
    private final String name;
    private final long zzabv;
    private final /* synthetic */ zzct zzabw;

    private zzcv(zzct zzctVar, String str, long j) {
        this.zzabw = zzctVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkArgument(j > 0);
        this.name = str;
        this.zzabv = j;
    }

    private final void zzfl() {
        long jCurrentTimeMillis = this.zzabw.zzbx().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.zzabw.zzabr.edit();
        editorEdit.remove(zzfp());
        editorEdit.remove(zzfq());
        editorEdit.putLong(zzfo(), jCurrentTimeMillis);
        editorEdit.commit();
    }

    public final void zzad(String str) {
        if (zzfn() == 0) {
            zzfl();
        }
        if (str == null) {
            str = "";
        }
        synchronized (this) {
            long j = this.zzabw.zzabr.getLong(zzfp(), 0L);
            if (j > 0) {
                boolean z = (UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE) < Long.MAX_VALUE / (j + 1);
                SharedPreferences.Editor editorEdit = this.zzabw.zzabr.edit();
                if (z) {
                    editorEdit.putString(zzfq(), str);
                }
                editorEdit.putLong(zzfp(), j + 1);
                editorEdit.apply();
                return;
            }
            SharedPreferences.Editor editorEdit2 = this.zzabw.zzabr.edit();
            editorEdit2.putString(zzfq(), str);
            editorEdit2.putLong(zzfp(), 1L);
            editorEdit2.apply();
        }
    }

    public final Pair<String, Long> zzfm() {
        long jZzfn = zzfn();
        long jAbs = jZzfn == 0 ? 0L : Math.abs(jZzfn - this.zzabw.zzbx().currentTimeMillis());
        if (jAbs < this.zzabv) {
            return null;
        }
        if (jAbs > (this.zzabv << 1)) {
            zzfl();
            return null;
        }
        String string = this.zzabw.zzabr.getString(zzfq(), null);
        long j = this.zzabw.zzabr.getLong(zzfp(), 0L);
        zzfl();
        if (string == null || j <= 0) {
            return null;
        }
        return new Pair<>(string, Long.valueOf(j));
    }

    private final long zzfn() {
        return this.zzabw.zzabr.getLong(zzfo(), 0L);
    }

    private final String zzfo() {
        return String.valueOf(this.name).concat(":start");
    }

    private final String zzfp() {
        return String.valueOf(this.name).concat(":count");
    }

    @VisibleForTesting
    private final String zzfq() {
        return String.valueOf(this.name).concat(":value");
    }
}
