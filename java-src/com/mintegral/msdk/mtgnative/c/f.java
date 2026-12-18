package com.mintegral.msdk.mtgnative.c;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.support.v4.view.ViewCompat;
import android.view.View;

/* JADX INFO: compiled from: Views.java */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    private static View a(View view) {
        if (view == null) {
            return null;
        }
        try {
            ViewCompat.isAttachedToWindow(view);
        } catch (Throwable th) {
        }
        try {
            View rootView = view.getRootView();
            if (rootView == null) {
                return null;
            }
            View viewFindViewById = rootView.findViewById(R.id.content);
            return viewFindViewById == null ? rootView : viewFindViewById;
        } catch (Throwable th2) {
            return null;
        }
    }

    public static View a(Context context, View view) {
        View viewFindViewById = null;
        if (context != null && (context instanceof Activity)) {
            viewFindViewById = ((Activity) context).getWindow().getDecorView().findViewById(R.id.content);
        }
        return viewFindViewById != null ? viewFindViewById : a(view);
    }
}
