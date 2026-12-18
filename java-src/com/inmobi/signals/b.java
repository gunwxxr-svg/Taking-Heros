package com.inmobi.signals;

import com.smaato.soma.bannerutilities.constant.Values;

/* JADX INFO: compiled from: CarbGetListNetworkRequest.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends com.inmobi.commons.core.network.c {
    private int a;
    private int b;

    b(String str, int i, int i2, com.inmobi.commons.core.utilities.uid.d dVar) {
        super(Values.POST, str, true, dVar);
        this.a = i;
        this.b = i2;
    }
}
