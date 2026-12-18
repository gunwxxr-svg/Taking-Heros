package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.support.annotation.MainThread;
import android.support.annotation.VisibleForTesting;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zza extends ActivityLifecycleObserver {
    private final WeakReference<C0073zza> zzds;

    /* JADX INFO: renamed from: com.google.android.gms.common.api.internal.zza$zza, reason: collision with other inner class name */
    @VisibleForTesting(otherwise = 2)
    static class C0073zza extends LifecycleCallback {
        private List<Runnable> zzdt;

        private C0073zza(LifecycleFragment lifecycleFragment) {
            super(lifecycleFragment);
            this.zzdt = new ArrayList();
            this.mLifecycleFragment.addCallback("LifecycleObserverOnStop", this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static C0073zza zza(Activity activity) {
            C0073zza c0073zza;
            synchronized (activity) {
                LifecycleFragment fragment = getFragment(activity);
                c0073zza = (C0073zza) fragment.getCallbackOrNull("LifecycleObserverOnStop", C0073zza.class);
                if (c0073zza == null) {
                    c0073zza = new C0073zza(fragment);
                }
            }
            return c0073zza;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized void zza(Runnable runnable) {
            this.zzdt.add(runnable);
        }

        @Override // com.google.android.gms.common.api.internal.LifecycleCallback
        @MainThread
        public void onStop() {
            List<Runnable> list;
            synchronized (this) {
                list = this.zzdt;
                this.zzdt = new ArrayList();
            }
            Iterator<Runnable> it = list.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
    }

    public zza(Activity activity) {
        this(C0073zza.zza(activity));
    }

    @VisibleForTesting(otherwise = 2)
    private zza(C0073zza c0073zza) {
        this.zzds = new WeakReference<>(c0073zza);
    }

    @Override // com.google.android.gms.common.api.internal.ActivityLifecycleObserver
    public final ActivityLifecycleObserver onStopCallOnce(Runnable runnable) {
        C0073zza c0073zza = this.zzds.get();
        if (c0073zza == null) {
            throw new IllegalStateException("The target activity has already been GC'd");
        }
        c0073zza.zza(runnable);
        return this;
    }
}
