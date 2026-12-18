package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.VideoData;
import java.util.Iterator;

/* JADX INFO: compiled from: InstreamAdResultProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fp extends e<fq> {
    @Override // com.my.target.e
    @Nullable
    public final /* synthetic */ ak a(@NonNull ak akVar, @NonNull b bVar, @NonNull Context context) {
        fq fqVar = (fq) akVar;
        Iterator<al<VideoData>> it = fqVar.i().iterator();
        while (it.hasNext()) {
            it.next().U();
        }
        return fqVar;
    }

    @NonNull
    public static fp e() {
        return new fp();
    }

    private fp() {
    }
}
