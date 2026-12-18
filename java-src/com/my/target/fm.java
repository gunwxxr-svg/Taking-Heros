package com.my.target;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.common.models.AudioData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: InstreamAudioAdSection.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fm extends ak {

    @NonNull
    private final HashMap<String, al<AudioData>> E = new HashMap<>();

    @NonNull
    public static fm h() {
        return new fm();
    }

    private fm() {
        this.E.put(al.a.cY, al.r(al.a.cY));
        this.E.put(al.a.da, al.r(al.a.da));
        this.E.put(al.a.db, al.r(al.a.db));
        this.E.put("postroll", al.r("postroll"));
    }

    @Nullable
    public final al<AudioData> a(@NonNull String str) {
        return this.E.get(str);
    }

    @NonNull
    public final ArrayList<al<AudioData>> i() {
        return new ArrayList<>(this.E.values());
    }

    @Override // com.my.target.ak
    public final int getBannersCount() {
        int bannersCount = 0;
        Iterator<al<AudioData>> it = this.E.values().iterator();
        while (true) {
            int i = bannersCount;
            if (it.hasNext()) {
                bannersCount = it.next().getBannersCount() + i;
            } else {
                return i;
            }
        }
    }

    public final boolean hasContent() {
        for (al<AudioData> alVar : this.E.values()) {
            if (alVar.getBannersCount() > 0 || alVar.V()) {
                return true;
            }
        }
        return false;
    }
}
