package com.google.android.gms.maps;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate;
import com.google.android.gms.maps.internal.StreetViewLifecycleDelegate;
import com.google.android.gms.maps.internal.zzby;
import com.google.android.gms.maps.internal.zzbz;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class StreetViewPanoramaView extends FrameLayout {
    private final zzb zzcc;

    /* JADX INFO: loaded from: classes2.dex */
    @VisibleForTesting
    static class zza implements StreetViewLifecycleDelegate {
        private final ViewGroup parent;
        private final IStreetViewPanoramaViewDelegate zzcd;
        private View zzce;

        public zza(ViewGroup viewGroup, IStreetViewPanoramaViewDelegate iStreetViewPanoramaViewDelegate) {
            this.zzcd = (IStreetViewPanoramaViewDelegate) Preconditions.checkNotNull(iStreetViewPanoramaViewDelegate);
            this.parent = (ViewGroup) Preconditions.checkNotNull(viewGroup);
        }

        @Override // com.google.android.gms.maps.internal.StreetViewLifecycleDelegate
        public final void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
            try {
                this.zzcd.getStreetViewPanoramaAsync(new zzaj(this, onStreetViewPanoramaReadyCallback));
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onCreate(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                zzby.zza(bundle, bundle2);
                this.zzcd.onCreate(bundle2);
                zzby.zza(bundle2, bundle);
                this.zzce = (View) ObjectWrapper.unwrap(this.zzcd.getView());
                this.parent.removeAllViews();
                ViewGroup viewGroup = this.parent;
                View view = this.zzce;
                if (view != null) {
                    viewGroup.addView(view);
                }
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            throw new UnsupportedOperationException("onCreateView not allowed on StreetViewPanoramaViewDelegate");
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroy() {
            try {
                this.zzcd.onDestroy();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroyView() {
            throw new UnsupportedOperationException("onDestroyView not allowed on StreetViewPanoramaViewDelegate");
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
            throw new UnsupportedOperationException("onInflate not allowed on StreetViewPanoramaViewDelegate");
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onLowMemory() {
            try {
                this.zzcd.onLowMemory();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onPause() {
            try {
                this.zzcd.onPause();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onResume() {
            try {
                this.zzcd.onResume();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onSaveInstanceState(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                zzby.zza(bundle, bundle2);
                this.zzcd.onSaveInstanceState(bundle2);
                zzby.zza(bundle2, bundle);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStart() {
            try {
                this.zzcd.onStart();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStop() {
            try {
                this.zzcd.onStop();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @VisibleForTesting
    static class zzb extends DeferredLifecycleHelper<zza> {
        private OnDelegateCreatedListener<zza> zzbc;
        private final ViewGroup zzbi;
        private final Context zzbj;
        private final List<OnStreetViewPanoramaReadyCallback> zzbv = new ArrayList();
        private final StreetViewPanoramaOptions zzcf;

        @VisibleForTesting
        zzb(ViewGroup viewGroup, Context context, StreetViewPanoramaOptions streetViewPanoramaOptions) {
            this.zzbi = viewGroup;
            this.zzbj = context;
            this.zzcf = streetViewPanoramaOptions;
        }

        @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
        protected final void createDelegate(OnDelegateCreatedListener<zza> onDelegateCreatedListener) {
            this.zzbc = onDelegateCreatedListener;
            if (this.zzbc == null || getDelegate() != null) {
                return;
            }
            try {
                MapsInitializer.initialize(this.zzbj);
                this.zzbc.onDelegateCreated(new zza(this.zzbi, zzbz.zza(this.zzbj).zza(ObjectWrapper.wrap(this.zzbj), this.zzcf)));
                Iterator<OnStreetViewPanoramaReadyCallback> it = this.zzbv.iterator();
                while (it.hasNext()) {
                    getDelegate().getStreetViewPanoramaAsync(it.next());
                }
                this.zzbv.clear();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            } catch (GooglePlayServicesNotAvailableException e2) {
            }
        }

        public final void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
            if (getDelegate() != null) {
                getDelegate().getStreetViewPanoramaAsync(onStreetViewPanoramaReadyCallback);
            } else {
                this.zzbv.add(onStreetViewPanoramaReadyCallback);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StreetViewPanoramaView(Context context) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StreetViewPanoramaView(Context context, AttributeSet attributeSet) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StreetViewPanoramaView(Context context, AttributeSet attributeSet, int i) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, attributeSet, i, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StreetViewPanoramaView(Context p1, AttributeSet p2, int p3, StartTimeStats p4) {
        super(p1, p2, p3);
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.maps|Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V")) {
        } else {
            super(p1, p2, p3);
            this.zzcc = new zzb(this, p1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StreetViewPanoramaView(Context p1, AttributeSet p2, StartTimeStats p3) {
        super(p1, p2);
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.maps|Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V")) {
        } else {
            super(p1, p2);
            this.zzcc = new zzb(this, p1, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public StreetViewPanoramaView(Context context, StreetViewPanoramaOptions streetViewPanoramaOptions) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, streetViewPanoramaOptions, startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StreetViewPanoramaView(Context p1, StreetViewPanoramaOptions p2, StartTimeStats p3) {
        super(p1);
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.maps|Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)V")) {
        } else {
            super(p1);
            this.zzcc = new zzb(this, p1, p2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private StreetViewPanoramaView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.maps|Lcom/google/android/gms/maps/StreetViewPanoramaView;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.zzcc = new zzb(this, p1, null);
        }
    }

    public void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;->getStreetViewPanoramaAsync(Lcom/google/android/gms/maps/OnStreetViewPanoramaReadyCallback;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaView;->getStreetViewPanoramaAsync(Lcom/google/android/gms/maps/OnStreetViewPanoramaReadyCallback;)V");
            safedk_StreetViewPanoramaView_getStreetViewPanoramaAsync_fc7535eca318d2a39fc7a9be56f6acee(onStreetViewPanoramaReadyCallback);
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;->getStreetViewPanoramaAsync(Lcom/google/android/gms/maps/OnStreetViewPanoramaReadyCallback;)V");
        }
    }

    public final void onCreate(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;->onCreate(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaView;->onCreate(Landroid/os/Bundle;)V");
            safedk_StreetViewPanoramaView_onCreate_243d36116266dd9b816a0c4127eff874(bundle);
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    public void onDestroy() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;->onDestroy()V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaView;->onDestroy()V");
            safedk_StreetViewPanoramaView_onDestroy_54f80f827cbef0de942907ff9c644a15();
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;->onDestroy()V");
        }
    }

    public final void onLowMemory() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;->onLowMemory()V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaView;->onLowMemory()V");
            safedk_StreetViewPanoramaView_onLowMemory_aead8fa774819f69dd4fd4a599ea03fc();
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;->onLowMemory()V");
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public final void onPause() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;->onPause()V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaView;->onPause()V");
            safedk_StreetViewPanoramaView_onPause_95c73316d1c6248215288144aa7273d0();
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;->onPause()V");
        }
    }

    public void onResume() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;->onResume()V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaView;->onResume()V");
            safedk_StreetViewPanoramaView_onResume_25c130e5310bf90910910a9f57504091();
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;->onResume()V");
        }
    }

    public final void onSaveInstanceState(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;->onSaveInstanceState(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaView;->onSaveInstanceState(Landroid/os/Bundle;)V");
            safedk_StreetViewPanoramaView_onSaveInstanceState_58c393f87efc999c6aa2edd65be9806d(bundle);
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;->onSaveInstanceState(Landroid/os/Bundle;)V");
        }
    }

    public void onStart() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;->onStart()V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaView;->onStart()V");
            safedk_StreetViewPanoramaView_onStart_93b4f9af64e59584ded97575860560b1();
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;->onStart()V");
        }
    }

    public void onStop() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaView;->onStop()V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaView;->onStop()V");
            safedk_StreetViewPanoramaView_onStop_208151746e02b9f7a9b357d6d2638977();
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaView;->onStop()V");
        }
    }

    public void safedk_StreetViewPanoramaView_getStreetViewPanoramaAsync_fc7535eca318d2a39fc7a9be56f6acee(OnStreetViewPanoramaReadyCallback p0) {
        Preconditions.checkMainThread("getStreetViewPanoramaAsync() must be called on the main thread");
        this.zzcc.getStreetViewPanoramaAsync(p0);
    }

    public void safedk_StreetViewPanoramaView_onCreate_243d36116266dd9b816a0c4127eff874(Bundle p0) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            this.zzcc.onCreate(p0);
            if (this.zzcc.getDelegate() == null) {
                DeferredLifecycleHelper.showGooglePlayUnavailableMessage(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public void safedk_StreetViewPanoramaView_onDestroy_54f80f827cbef0de942907ff9c644a15() {
        this.zzcc.onDestroy();
    }

    public void safedk_StreetViewPanoramaView_onLowMemory_aead8fa774819f69dd4fd4a599ea03fc() {
        this.zzcc.onLowMemory();
    }

    public void safedk_StreetViewPanoramaView_onPause_95c73316d1c6248215288144aa7273d0() {
        this.zzcc.onPause();
    }

    public void safedk_StreetViewPanoramaView_onResume_25c130e5310bf90910910a9f57504091() {
        this.zzcc.onResume();
    }

    public void safedk_StreetViewPanoramaView_onSaveInstanceState_58c393f87efc999c6aa2edd65be9806d(Bundle p0) {
        this.zzcc.onSaveInstanceState(p0);
    }

    public void safedk_StreetViewPanoramaView_onStart_93b4f9af64e59584ded97575860560b1() {
        this.zzcc.onStart();
    }

    public void safedk_StreetViewPanoramaView_onStop_208151746e02b9f7a9b357d6d2638977() {
        this.zzcc.onStop();
    }
}
