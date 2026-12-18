package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.AudioData;
import java.util.Iterator;

/* JADX INFO: compiled from: InstreamAudioAdResultProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fl extends e<fm> {
    @Override // com.my.target.e
    @Nullable
    public final /* synthetic */ ak a(@NonNull ak akVar, @NonNull b bVar, @NonNull Context context) {
        fm fmVar = (fm) akVar;
        Iterator<al<AudioData>> it = fmVar.i().iterator();
        while (it.hasNext()) {
            it.next().U();
        }
        return fmVar;
    }

    @NonNull
    public static fl e() {
        return new fl();
    }

    private fl() {
    }
}
