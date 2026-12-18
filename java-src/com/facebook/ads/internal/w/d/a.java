package com.facebook.ads.internal.w.d;

import android.content.Context;
import com.facebook.ads.internal.w.h.b;
import com.safedk.android.internal.partials.FacebookAudienceNetworkFilesBridge;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static boolean a(Context context) {
        try {
            return FacebookAudienceNetworkFilesBridge.fileExists(new File(context.getFilesDir(), "com.facebook.ads.ipc"));
        } catch (Exception e) {
            com.facebook.ads.internal.w.h.a.a(context, "ipc", b.ac, e);
            return false;
        }
    }
}
