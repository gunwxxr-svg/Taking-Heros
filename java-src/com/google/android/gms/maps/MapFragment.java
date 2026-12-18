package com.google.android.gms.maps;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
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

/* JADX INFO: loaded from: classes3.dex */
@TargetApi(11)
public class MapFragment extends Fragment {
    private final zzb zzay;

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static class zza implements MapLifecycleDelegate {
        private final Fragment zzaz;
        private final IMapFragmentDelegate zzba;

        public zza(Fragment fragment, IMapFragmentDelegate iMapFragmentDelegate) {
            this.zzba = (IMapFragmentDelegate) Preconditions.checkNotNull(iMapFragmentDelegate);
            this.zzaz = (Fragment) Preconditions.checkNotNull(fragment);
        }

        @Override // com.google.android.gms.maps.internal.MapLifecycleDelegate
        public final void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
            try {
                this.zzba.getMapAsync(new zzab(this, onMapReadyCallback));
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onCreate(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                zzby.zza(bundle, bundle2);
                Bundle arguments = this.zzaz.getArguments();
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

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static class zzb extends DeferredLifecycleHelper<zza> {
        private final Fragment zzaz;
        private OnDelegateCreatedListener<zza> zzbc;
        private Activity zzbd;
        private final List<OnMapReadyCallback> zzbe = new ArrayList();

        @VisibleForTesting
        zzb(Fragment fragment) {
            this.zzaz = fragment;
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
                this.zzbc.onDelegateCreated(new zza(this.zzaz, iMapFragmentDelegateZzc));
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
    public MapFragment() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;-><init>()V");
    }

    private MapFragment(StartTimeStats p1) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.maps|Lcom/google/android/gms/maps/MapFragment;-><init>()V")) {
            this.zzay = new zzb(this);
        }
    }

    public static MapFragment newInstance() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->newInstance()Lcom/google/android/gms/maps/MapFragment;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            return (MapFragment) DexBridge.generateEmptyObject("Lcom/google/android/gms/maps/MapFragment;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->newInstance()Lcom/google/android/gms/maps/MapFragment;");
        MapFragment mapFragmentSafedk_MapFragment_newInstance_21b3110203bd2392ee20bb90e4436b1b = safedk_MapFragment_newInstance_21b3110203bd2392ee20bb90e4436b1b();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->newInstance()Lcom/google/android/gms/maps/MapFragment;");
        return mapFragmentSafedk_MapFragment_newInstance_21b3110203bd2392ee20bb90e4436b1b;
    }

    public static MapFragment newInstance(GoogleMapOptions googleMapOptions) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->newInstance(Lcom/google/android/gms/maps/GoogleMapOptions;)Lcom/google/android/gms/maps/MapFragment;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            return (MapFragment) DexBridge.generateEmptyObject("Lcom/google/android/gms/maps/MapFragment;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->newInstance(Lcom/google/android/gms/maps/GoogleMapOptions;)Lcom/google/android/gms/maps/MapFragment;");
        MapFragment mapFragmentSafedk_MapFragment_newInstance_a1cb279136196325f6e91e1c22573d65 = safedk_MapFragment_newInstance_a1cb279136196325f6e91e1c22573d65(googleMapOptions);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->newInstance(Lcom/google/android/gms/maps/GoogleMapOptions;)Lcom/google/android/gms/maps/MapFragment;");
        return mapFragmentSafedk_MapFragment_newInstance_a1cb279136196325f6e91e1c22573d65;
    }

    public static MapFragment safedk_MapFragment_newInstance_21b3110203bd2392ee20bb90e4436b1b() {
        return new MapFragment();
    }

    public static MapFragment safedk_MapFragment_newInstance_a1cb279136196325f6e91e1c22573d65(GoogleMapOptions p0) {
        MapFragment mapFragment = new MapFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("MapOptions", p0);
        if (mapFragment != null) {
            mapFragment.setArguments(bundle);
        }
        return mapFragment;
    }

    public void getMapAsync(OnMapReadyCallback onMapReadyCallback) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->getMapAsync(Lcom/google/android/gms/maps/OnMapReadyCallback;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->getMapAsync(Lcom/google/android/gms/maps/OnMapReadyCallback;)V");
            safedk_MapFragment_getMapAsync_3dbbecfdd6e87566c58c8004be83086b(onMapReadyCallback);
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->getMapAsync(Lcom/google/android/gms/maps/OnMapReadyCallback;)V");
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onActivityCreated(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        safedk_MapFragment_onActivityCreated_b99cdbcb9aa544e5498c618da986e9f1(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onActivityCreated(Landroid/os/Bundle;)V");
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onAttach(Landroid/app/Activity;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onAttach(activity);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onAttach(Landroid/app/Activity;)V");
        safedk_MapFragment_onAttach_73fe1bc57de0e087dd0aba83379e8f9d(activity);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onAttach(Landroid/app/Activity;)V");
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onCreate(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onCreate(Landroid/os/Bundle;)V");
        safedk_MapFragment_onCreate_239f76c50d5c9f8417ceba53de4c2bf8(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onCreate(Landroid/os/Bundle;)V");
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            View view = new View(getActivity());
            view.setVisibility(8);
            return view;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        View viewSafedk_MapFragment_onCreateView_481dbc3bc9497e7bc18034622295bfa8 = safedk_MapFragment_onCreateView_481dbc3bc9497e7bc18034622295bfa8(layoutInflater, viewGroup, bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        return viewSafedk_MapFragment_onCreateView_481dbc3bc9497e7bc18034622295bfa8;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onDestroy()V");
        safedk_MapFragment_onDestroy_bc03d149c40abdc3e1774798a53e883b();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onDestroy()V");
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onDestroyView()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onDestroyView();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onDestroyView()V");
        safedk_MapFragment_onDestroyView_23ca2a9751f6d43f174ab8c85e0fd17e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onDestroyView()V");
    }

    public final void onEnterAmbient(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onEnterAmbient(Landroid/os/Bundle;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onEnterAmbient(Landroid/os/Bundle;)V");
            safedk_MapFragment_onEnterAmbient_cc9e8bd2716fa1f85b3adbafeb5502c7(bundle);
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onEnterAmbient(Landroid/os/Bundle;)V");
        }
    }

    public final void onExitAmbient() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onExitAmbient()V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onExitAmbient()V");
            safedk_MapFragment_onExitAmbient_96205e7f30a78fd3ddc56c6ed6234db8();
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onExitAmbient()V");
        }
    }

    @Override // android.app.Fragment
    @SuppressLint({"NewApi"})
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onInflate(activity, attributeSet, bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
        safedk_MapFragment_onInflate_427cbf3d785cac574a2ede5c958b09cd(activity, attributeSet, bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onLowMemory()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onLowMemory();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onLowMemory()V");
        safedk_MapFragment_onLowMemory_e7e4f5d7d4df327a47d03dc487e1ef04();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onLowMemory()V");
    }

    @Override // android.app.Fragment
    public void onPause() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onPause()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onPause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onPause()V");
        safedk_MapFragment_onPause_2384f24c130360b8bd0d4e768bfd0d43();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onPause()V");
    }

    @Override // android.app.Fragment
    public void onResume() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onResume()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onResume();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onResume()V");
        safedk_MapFragment_onResume_10a335449f1ad554fb3e773286463c51();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onResume()V");
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onSaveInstanceState(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
        safedk_MapFragment_onSaveInstanceState_f97bc26611c98111c0187645e3ae8f0f(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
    }

    @Override // android.app.Fragment
    public void onStart() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onStart()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onStart();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onStart()V");
        safedk_MapFragment_onStart_16a2fed16398ce80fe7d67fb226a2b14();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onStart()V");
    }

    @Override // android.app.Fragment
    public void onStop() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->onStop()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onStop();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->onStop()V");
        safedk_MapFragment_onStop_da5d35990b71f5fbfd4ff1c952c6bca6();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->onStop()V");
    }

    public void safedk_MapFragment_getMapAsync_3dbbecfdd6e87566c58c8004be83086b(OnMapReadyCallback p0) {
        Preconditions.checkMainThread("getMapAsync must be called on the main thread.");
        this.zzay.getMapAsync(p0);
    }

    public void safedk_MapFragment_onActivityCreated_b99cdbcb9aa544e5498c618da986e9f1(Bundle p0) {
        if (p0 != null) {
            p0.setClassLoader(MapFragment.class.getClassLoader());
            if (this == null) {
                return;
            }
        }
        super.onActivityCreated(p0);
    }

    public void safedk_MapFragment_onAttach_73fe1bc57de0e087dd0aba83379e8f9d(Activity p0) {
        if (this != null) {
            super.onAttach(p0);
        }
        this.zzay.setActivity(p0);
    }

    public View safedk_MapFragment_onCreateView_481dbc3bc9497e7bc18034622295bfa8(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        View viewOnCreateView = this.zzay.onCreateView(p0, p1, p2);
        viewOnCreateView.setClickable(true);
        return viewOnCreateView;
    }

    public void safedk_MapFragment_onCreate_239f76c50d5c9f8417ceba53de4c2bf8(Bundle p0) {
        if (this != null) {
            super.onCreate(p0);
        }
        this.zzay.onCreate(p0);
    }

    public void safedk_MapFragment_onDestroyView_23ca2a9751f6d43f174ab8c85e0fd17e() {
        this.zzay.onDestroyView();
        if (this != null) {
            super.onDestroyView();
        }
    }

    public void safedk_MapFragment_onDestroy_bc03d149c40abdc3e1774798a53e883b() {
        this.zzay.onDestroy();
        if (this != null) {
            super.onDestroy();
        }
    }

    public void safedk_MapFragment_onEnterAmbient_cc9e8bd2716fa1f85b3adbafeb5502c7(Bundle p0) {
        Preconditions.checkMainThread("onEnterAmbient must be called on the main thread.");
        zzb zzbVar = this.zzay;
        if (zzbVar.getDelegate() != null) {
            zzbVar.getDelegate().onEnterAmbient(p0);
        }
    }

    public void safedk_MapFragment_onExitAmbient_96205e7f30a78fd3ddc56c6ed6234db8() {
        Preconditions.checkMainThread("onExitAmbient must be called on the main thread.");
        zzb zzbVar = this.zzay;
        if (zzbVar.getDelegate() != null) {
            zzbVar.getDelegate().onExitAmbient();
        }
    }

    @SuppressLint({"NewApi"})
    public void safedk_MapFragment_onInflate_427cbf3d785cac574a2ede5c958b09cd(Activity p0, AttributeSet p1, Bundle p2) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        if (this != null) {
            try {
                super.onInflate(p0, p1, p2);
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        }
        this.zzay.setActivity(p0);
        GoogleMapOptions googleMapOptionsCreateFromAttributes = GoogleMapOptions.createFromAttributes(p0, p1);
        Bundle bundle = new Bundle();
        bundle.putParcelable("MapOptions", googleMapOptionsCreateFromAttributes);
        this.zzay.onInflate(p0, bundle, p2);
    }

    public void safedk_MapFragment_onLowMemory_e7e4f5d7d4df327a47d03dc487e1ef04() {
        this.zzay.onLowMemory();
        if (this != null) {
            super.onLowMemory();
        }
    }

    public void safedk_MapFragment_onPause_2384f24c130360b8bd0d4e768bfd0d43() {
        this.zzay.onPause();
        if (this != null) {
            super.onPause();
        }
    }

    public void safedk_MapFragment_onResume_10a335449f1ad554fb3e773286463c51() {
        if (this != null) {
            super.onResume();
        }
        this.zzay.onResume();
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000f  */
    public void safedk_MapFragment_onSaveInstanceState_f97bc26611c98111c0187645e3ae8f0f(Bundle p0) {
        if (p0 != null) {
            p0.setClassLoader(MapFragment.class.getClassLoader());
            if (this != null) {
                super.onSaveInstanceState(p0);
            }
        } else {
            super.onSaveInstanceState(p0);
        }
        this.zzay.onSaveInstanceState(p0);
    }

    public void safedk_MapFragment_onStart_16a2fed16398ce80fe7d67fb226a2b14() {
        if (this != null) {
            super.onStart();
        }
        this.zzay.onStart();
    }

    public void safedk_MapFragment_onStop_da5d35990b71f5fbfd4ff1c952c6bca6() {
        this.zzay.onStop();
        if (this != null) {
            super.onStop();
        }
    }

    public void safedk_MapFragment_setArguments_95774aa2e3b704ef4e2d42be2fde1593(Bundle p0) {
        if (this != null) {
            super.setArguments(p0);
        }
    }

    @Override // android.app.Fragment
    public void setArguments(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/MapFragment;->setArguments(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.setArguments(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/MapFragment;->setArguments(Landroid/os/Bundle;)V");
        safedk_MapFragment_setArguments_95774aa2e3b704ef4e2d42be2fde1593(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/MapFragment;->setArguments(Landroid/os/Bundle;)V");
    }
}
