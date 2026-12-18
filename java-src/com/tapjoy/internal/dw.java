package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJConnectListener;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
final class dw extends dv {
    private final fe b = new fe() { // from class: com.tapjoy.internal.dw.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.tapjoy.internal.fe
        public final boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
            return dw.super.a(context, str, hashtable, tJConnectListener);
        }
    };

    dw() {
    }

    @Override // com.tapjoy.internal.dv, com.tapjoy.internal.du
    public final boolean a(Context context, String str, Hashtable hashtable, TJConnectListener tJConnectListener) {
        return this.b.b(context, str, hashtable, tJConnectListener);
    }
}
