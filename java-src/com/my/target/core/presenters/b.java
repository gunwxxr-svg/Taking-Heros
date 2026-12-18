package com.my.target.core.presenters;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.my.target.ah;
import com.my.target.dh;
import com.my.target.di;

/* JADX INFO: compiled from: StandardViewPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: StandardViewPresenter.java */
    /* JADX INFO: loaded from: classes4.dex */
    public interface a {
        void a(@NonNull ah ahVar);

        void a(@NonNull ah ahVar, @Nullable String str);

        void f();
    }

    @NonNull
    di C();

    void a(@Nullable a aVar);

    void b(@NonNull dh dhVar);

    void c(@NonNull dh dhVar);

    void destroy();

    void pause();

    void resume();

    void start();

    void stop();
}
