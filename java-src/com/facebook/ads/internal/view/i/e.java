package com.facebook.ads.internal.view.i;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
class e extends ContentObserver {
    private final c a;

    e(Handler handler, c cVar) {
        super(handler);
        this.a = cVar;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        return false;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        this.a.e();
    }
}
