package com.my.target;

import android.content.Context;
import android.support.annotation.NonNull;

/* JADX INFO: compiled from: NotificationHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public final class fi {

    @NonNull
    private final b adConfig;

    @NonNull
    private final fg section;

    @NonNull
    public static fi a(@NonNull fg fgVar, @NonNull b bVar) {
        return new fi(fgVar, bVar);
    }

    private fi(@NonNull fg fgVar, @NonNull b bVar) {
        this.section = fgVar;
        this.adConfig = bVar;
    }

    public final void a(@NonNull final com.my.target.core.models.banners.i iVar, @NonNull Context context) {
        if (iVar.isHasNotification()) {
            iVar.setHasNotification(false);
            final Context applicationContext = context.getApplicationContext();
            h.a(new Runnable() { // from class: com.my.target.fi.1
                @Override // java.lang.Runnable
                public final void run() {
                    String strB = fi.this.b(iVar);
                    if (strB != null) {
                        cf cfVarT = cf.t(applicationContext);
                        if (cfVarT == null) {
                            g.a("unable to open disk cache and save text data for slotId: " + fi.this.adConfig.getSlotId());
                        } else {
                            cfVarT.a(fi.this.adConfig.getSlotId(), strB, true);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0027, code lost:
    
        r0 = null;
     */
    @android.support.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String b(@android.support.annotation.NonNull com.my.target.core.models.banners.i r9) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.my.target.fi.b(com.my.target.core.models.banners.i):java.lang.String");
    }
}
