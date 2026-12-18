package com.mintegral.msdk.base.common.net;

import org.apache.http.Header;
import org.apache.http.HttpEntity;

/* JADX INFO: compiled from: CommonIResponseHandle.java */
/* JADX INFO: loaded from: classes2.dex */
interface g {
    void a(int i, int i2);

    void a(int i, Exception exc);

    void a(Header[] headerArr, Object obj);

    Object b(HttpEntity httpEntity) throws Exception;

    void b();

    void b(int i);

    void c();

    void d();
}
