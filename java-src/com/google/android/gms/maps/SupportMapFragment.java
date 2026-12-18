package com.google.android.gms.maps;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.support.v4.app.Fragment;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamic.OnDelegateCreatedListener;
import com.google.android.gms.maps.internal.IMapFragmentDelegate;
import com.google.android.gms.maps.internal.MapLifecycleDelegate;
import com.google.android.gms.maps.internal.zzby;
import com.google.android.gms.maps.internal.zzbz;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SupportMapFragment extends Fragment {
    private final zzb zzcg;

    @VisibleForTesting
    static class zza implements MapLifecycleDelegate {
        private final Fragment fragment;
        private final IMapFragmentDelegate zzba;

        public zza(Fragment fragment, IMapFragmentDelegate iMapFragmentDelegate) {
            this.zzba = (IMapFragmentDelegate) Preconditions.checkNotNull(iMapFragmentDelegate);
            this.fragment = (Fragment) Preconditions.checkNotNull(fragment);
        }

        @Override // com.google.android.gms.maps.internal.MapLifecycleDelegate
        public final void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
            try {
                this.zzba.getMapAsync(new zzak(this, onMapReadyCallback));
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onCreate(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                zzby.zza(bundle, bundle2);
                Bundle arguments = this.fragment.getArguments();
                if (arguments != null && arguments.containsKey("MapOptions")) {
                    zzby.zza(bundle2, "MapOptions", arguments.getParcelable("MapOptions"));
                }
                this.zzba.onCreate(bundle2);
                zzby.zza(bundle2, bundle);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                zzby.zza(bundle, bundle2);
                IObjectWrapper iObjectWrapperOnCreateView = this.zzba.onCreateView(ObjectWrapper.wrap(layoutInflater), ObjectWrapper.wrap(viewGroup), bundle2);
                zzby.zza(bundle2, bundle);
                return (View) ObjectWrapper.unwrap(iObjectWrapperOnCreateView);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroy() {
            try {
                this.zzba.onDestroy();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroyView() {
            try {
                this.zzba.onDestroyView();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        public final void onEnterAmbient(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                zzby.zza(bundle, bundle2);
                this.zzba.onEnterAmbient(bundle2);
                zzby.zza(bundle2, bundle);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        public final void onExitAmbient() {
            try {
                this.zzba.onExitAmbient();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
            GoogleMapOptions googleMapOptions = (GoogleMapOptions) bundle.getParcelable("MapOptions");
            try {
                Bundle bundle3 = new Bundle();
                zzby.zza(bundle2, bundle3);
                this.zzba.onInflate(ObjectWrapper.wrap(activity), googleMapOptions, bundle3);
                zzby.zza(bundle3, bundle2);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onLowMemory() {
            try {
                this.zzba.onLowMemory();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onPause() {
            try {
                this.zzba.onPause();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onResume() {
            try {
                this.zzba.onResume();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onSaveInstanceState(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                zzby.zza(bundle, bundle2);
                this.zzba.onSaveInstanceState(bundle2);
                zzby.zza(bundle2, bundle);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStart() {
            try {
                this.zzba.onStart();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStop() {
            try {
                this.zzba.onStop();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }
    }

    @VisibleForTesting
    static class zzb extends DeferredLifecycleHelper<zza> {
        private final Fragment fragment;
        private OnDelegateCreatedListener<zza> zzbc;
        private Activity zzbd;
        private final List<OnMapReadyCallback> zzbe = new ArrayList();

        @VisibleForTesting
        zzb(Fragment fragment) {
            this.fragment = fragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setActivity(Activity activity) {
            this.zzbd = activity;
            zzc();
        }

        private final void zzc() {
            if (this.zzbd == null || this.zzbc == null || getDelegate() != null) {
                return;
            }
            try {
                MapsInitializer.initialize(this.zzbd);
                IMapFragmentDelegate iMapFragmentDelegateZzc = zzbz.zza(this.zzbd).zzc(ObjectWrapper.wrap(this.zzbd));
                if (iMapFragmentDelegateZzc == null) {
                    return;
                }
                this.zzbc.onDelegateCreated(new zza(this.fragment, iMapFragmentDelegateZzc));
                Iterator<OnMapReadyCallback> it = this.zzbe.iterator();
                while (it.hasNext()) {
                    getDelegate().getMapAsync(it.next());
                }
                this.zzbe.clear();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            } catch (GooglePlayServicesNotAvailableException e2) {
            }
        }

        @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
        protected final void createDelegate(OnDelegateCreatedListener<zza> onDelegateCreatedListener) {
            this.zzbc = onDelegateCreatedListener;
            zzc();
        }

        public final void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
            if (getDelegate() != null) {
                getDelegate().getMapAsync(onMapReadyCallback);
            } else {
                this.zzbe.add(onMapReadyCallback);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SupportMapFragment() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;-><init>()V");
    }

    private SupportMapFragment(StartTimeStats p1) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.maps|Lcom/google/android/gms/maps/SupportMapFragment;-><init>()V")) {
            this.zzcg = new zzb(this);
        }
    }

    public static SupportMapFragment newInstance() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->newInstance()Lcom/google/android/gms/maps/SupportMapFragment;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            return (SupportMapFragment) DexBridge.generateEmptyObject("Lcom/google/android/gms/maps/SupportMapFragment;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->newInstance()Lcom/google/android/gms/maps/SupportMapFragment;");
        SupportMapFragment supportMapFragmentSafedk_SupportMapFragment_newInstance_af3b3d32dd3c38df5cc3099c816443a7 = safedk_SupportMapFragment_newInstance_af3b3d32dd3c38df5cc3099c816443a7();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->newInstance()Lcom/google/android/gms/maps/SupportMapFragment;");
        return supportMapFragmentSafedk_SupportMapFragment_newInstance_af3b3d32dd3c38df5cc3099c816443a7;
    }

    public static SupportMapFragment newInstance(GoogleMapOptions googleMapOptions) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->newInstance(Lcom/google/android/gms/maps/GoogleMapOptions;)Lcom/google/android/gms/maps/SupportMapFragment;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            return (SupportMapFragment) DexBridge.generateEmptyObject("Lcom/google/android/gms/maps/SupportMapFragment;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->newInstance(Lcom/google/android/gms/maps/GoogleMapOptions;)Lcom/google/android/gms/maps/SupportMapFragment;");
        SupportMapFragment supportMapFragmentSafedk_SupportMapFragment_newInstance_3330b235a8c01677dd294b5263c04be7 = safedk_SupportMapFragment_newInstance_3330b235a8c01677dd294b5263c04be7(googleMapOptions);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->newInstance(Lcom/google/android/gms/maps/GoogleMapOptions;)Lcom/google/android/gms/maps/SupportMapFragment;");
        return supportMapFragmentSafedk_SupportMapFragment_newInstance_3330b235a8c01677dd294b5263c04be7;
    }

    public static SupportMapFragment safedk_SupportMapFragment_newInstance_3330b235a8c01677dd294b5263c04be7(GoogleMapOptions p0) {
        SupportMapFragment supportMapFragment = new SupportMapFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("MapOptions", p0);
        if (supportMapFragment != null) {
            supportMapFragment.setArguments(bundle);
        }
        return supportMapFragment;
    }

    public static SupportMapFragment safedk_SupportMapFragment_newInstance_af3b3d32dd3c38df5cc3099c816443a7() {
        return new SupportMapFragment();
    }

    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->getMapAsync(Lcom/google/android/gms/maps/OnMapReadyCallback;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->getMapAsync(Lcom/google/android/gms/maps/OnMapReadyCallback;)V");
            safedk_SupportMapFragment_getMapAsync_79b09bcf85275a84eb96240a79b5ec59(onMapReadyCallback);
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->getMapAsync(Lcom/google/android/gms/maps/OnMapReadyCallback;)V");
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onActivityCreated(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        safedk_SupportMapFragment_onActivityCreated_79ef1e1c8b11ebed2d12d334a8a13958(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onActivityCreated(Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onAttach(Landroid/app/Activity;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onAttach(activity);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onAttach(Landroid/app/Activity;)V");
        safedk_SupportMapFragment_onAttach_de8aebc8b7d1be464b1d03aaf35dbb24(activity);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onAttach(Landroid/app/Activity;)V");
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onCreate(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onCreate(Landroid/os/Bundle;)V");
        safedk_SupportMapFragment_onCreate_d05954e7bd34f40bf1ecd419765fe07b(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onCreate(Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            View view = new View(getActivity());
            view.setVisibility(8);
            return view;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        View viewSafedk_SupportMapFragment_onCreateView_8a9bc47bb961b339e2807c53458dd3e0 = safedk_SupportMapFragment_onCreateView_8a9bc47bb961b339e2807c53458dd3e0(layoutInflater, viewGroup, bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        return viewSafedk_SupportMapFragment_onCreateView_8a9bc47bb961b339e2807c53458dd3e0;
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onDestroy()V");
        safedk_SupportMapFragment_onDestroy_a4cc958e3626953b6e5765cc1ec6cb2e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onDestroy()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onDestroyView()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onDestroyView();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onDestroyView()V");
        safedk_SupportMapFragment_onDestroyView_a6af603a59285615a3c661c6cd4b7dd1();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onDestroyView()V");
    }

    public final void onEnterAmbient(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onEnterAmbient(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onEnterAmbient(Landroid/os/Bundle;)V");
            safedk_SupportMapFragment_onEnterAmbient_fb20d03a0440b1a38974e10ceefb7b84(bundle);
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onEnterAmbient(Landroid/os/Bundle;)V");
        }
    }

    public final void onExitAmbient() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onExitAmbient()V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onExitAmbient()V");
            safedk_SupportMapFragment_onExitAmbient_e746332ba99dc2b9f30493890725d9f2();
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onExitAmbient()V");
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onInflate(activity, attributeSet, bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
        safedk_SupportMapFragment_onInflate_6ada1f7c90447281a5b892a76bf704a5(activity, attributeSet, bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onLowMemory()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onLowMemory();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onLowMemory()V");
        safedk_SupportMapFragment_onLowMemory_bb5afffdd5888c0bcea56355383eb904();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onLowMemory()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onPause()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onPause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onPause()V");
        safedk_SupportMapFragment_onPause_13167b38211bf0de0ed37297b8cdc6cb();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onPause()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onResume()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onResume();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onResume()V");
        safedk_SupportMapFragment_onResume_7eb2cba99bc02278b45627d60b28f5a3();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onResume()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onSaveInstanceState(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
        safedk_SupportMapFragment_onSaveInstanceState_fe7d3cbf59b177492e6da615d8f11dfb(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onStart()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onStart();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onStart()V");
        safedk_SupportMapFragment_onStart_0846f5f9597b8b4ffe7dff624d48a952();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onStart()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->onStop()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onStop();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->onStop()V");
        safedk_SupportMapFragment_onStop_f2e7592ddba1cc39d8408a8edd630d47();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->onStop()V");
    }

    public void safedk_SupportMapFragment_getMapAsync_79b09bcf85275a84eb96240a79b5ec59(OnMapReadyCallback p0) {
        Preconditions.checkMainThread("getMapAsync must be called on the main thread.");
        this.zzcg.getMapAsync(p0);
    }

    public void safedk_SupportMapFragment_onActivityCreated_79ef1e1c8b11ebed2d12d334a8a13958(Bundle p0) {
        if (p0 != null) {
            p0.setClassLoader(SupportMapFragment.class.getClassLoader());
            if (this == null) {
                return;
            }
        }
        super.onActivityCreated(p0);
    }

    public void safedk_SupportMapFragment_onAttach_de8aebc8b7d1be464b1d03aaf35dbb24(Activity p0) {
        if (this != null) {
            super.onAttach(p0);
        }
        this.zzcg.setActivity(p0);
    }

    public View safedk_SupportMapFragment_onCreateView_8a9bc47bb961b339e2807c53458dd3e0(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        View viewOnCreateView = this.zzcg.onCreateView(p0, p1, p2);
        viewOnCreateView.setClickable(true);
        return viewOnCreateView;
    }

    public void safedk_SupportMapFragment_onCreate_d05954e7bd34f40bf1ecd419765fe07b(Bundle p0) {
        if (this != null) {
            super.onCreate(p0);
        }
        this.zzcg.onCreate(p0);
    }

    public void safedk_SupportMapFragment_onDestroyView_a6af603a59285615a3c661c6cd4b7dd1() {
        this.zzcg.onDestroyView();
        if (this != null) {
            super.onDestroyView();
        }
    }

    public void safedk_SupportMapFragment_onDestroy_a4cc958e3626953b6e5765cc1ec6cb2e() {
        this.zzcg.onDestroy();
        if (this != null) {
            super.onDestroy();
        }
    }

    public void safedk_SupportMapFragment_onEnterAmbient_fb20d03a0440b1a38974e10ceefb7b84(Bundle p0) {
        Preconditions.checkMainThread("onEnterAmbient must be called on the main thread.");
        zzb zzbVar = this.zzcg;
        if (zzbVar.getDelegate() != null) {
            zzbVar.getDelegate().onEnterAmbient(p0);
        }
    }

    public void safedk_SupportMapFragment_onExitAmbient_e746332ba99dc2b9f30493890725d9f2() {
        Preconditions.checkMainThread("onExitAmbient must be called on the main thread.");
        zzb zzbVar = this.zzcg;
        if (zzbVar.getDelegate() != null) {
            zzbVar.getDelegate().onExitAmbient();
        }
    }

    public void safedk_SupportMapFragment_onInflate_6ada1f7c90447281a5b892a76bf704a5(Activity p0, AttributeSet p1, Bundle p2) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        if (this != null) {
            try {
                super.onInflate(p0, p1, p2);
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        }
        this.zzcg.setActivity(p0);
        GoogleMapOptions googleMapOptionsCreateFromAttributes = GoogleMapOptions.createFromAttributes(p0, p1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("MapOptions", googleMapOptionsCreateFromAttributes);
        this.zzcg.onInflate(p0, bundle, p2);
    }

    public void safedk_SupportMapFragment_onLowMemory_bb5afffdd5888c0bcea56355383eb904() {
        this.zzcg.onLowMemory();
        if (this != null) {
            super.onLowMemory();
        }
    }

    public void safedk_SupportMapFragment_onPause_13167b38211bf0de0ed37297b8cdc6cb() {
        this.zzcg.onPause();
        if (this != null) {
            super.onPause();
        }
    }

    public void safedk_SupportMapFragment_onResume_7eb2cba99bc02278b45627d60b28f5a3() {
        if (this != null) {
            super.onResume();
        }
        this.zzcg.onResume();
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000f  */
    public void safedk_SupportMapFragment_onSaveInstanceState_fe7d3cbf59b177492e6da615d8f11dfb(Bundle p0) {
        if (p0 != null) {
            p0.setClassLoader(SupportMapFragment.class.getClassLoader());
            if (this != null) {
                super.onSaveInstanceState(p0);
            }
        } else {
            super.onSaveInstanceState(p0);
        }
        this.zzcg.onSaveInstanceState(p0);
    }

    public void safedk_SupportMapFragment_onStart_0846f5f9597b8b4ffe7dff624d48a952() {
        if (this != null) {
            super.onStart();
        }
        this.zzcg.onStart();
    }

    public void safedk_SupportMapFragment_onStop_f2e7592ddba1cc39d8408a8edd630d47() {
        this.zzcg.onStop();
        if (this != null) {
            super.onStop();
        }
    }

    public void safedk_SupportMapFragment_setArguments_da7a30011c9949dfc562889cc4bae01c(Bundle p0) {
        if (this != null) {
            super.setArguments(p0);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void setArguments(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportMapFragment;->setArguments(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.setArguments(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportMapFragment;->setArguments(Landroid/os/Bundle;)V");
        safedk_SupportMapFragment_setArguments_da7a30011c9949dfc562889cc4bae01c(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportMapFragment;->setArguments(Landroid/os/Bundle;)V");
    }
}
