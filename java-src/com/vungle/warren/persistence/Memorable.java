package com.vungle.warren.persistence;

import android.support.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface Memorable {
    @NonNull
    String getId();

    byte[] toByteArray();
}
