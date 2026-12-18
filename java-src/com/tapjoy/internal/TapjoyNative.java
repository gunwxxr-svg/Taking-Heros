package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacementListener;

/* JADX INFO: loaded from: classes2.dex */
@ew
public class TapjoyNative {
    @ew
    public static Object createPlacement(Context context, String placementName, TJPlacementListener listener) {
        return ff.a().a(context, placementName, listener);
    }
}
