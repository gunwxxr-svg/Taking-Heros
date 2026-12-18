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
import com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate;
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

/* JADX INFO: loaded from: classes.dex */
public class SupportStreetViewPanoramaFragment extends Fragment {
    private final zzb zzch;

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static class zza implements StreetViewLifecycleDelegate {
        private final Fragment fragment;
        private final IStreetViewPanoramaFragmentDelegate zzbt;

        public zza(Fragment fragment, IStreetViewPanoramaFragmentDelegate iStreetViewPanoramaFragmentDelegate) {
            this.zzbt = (IStreetViewPanoramaFragmentDelegate) Preconditions.checkNotNull(iStreetViewPanoramaFragmentDelegate);
            this.fragment = (Fragment) Preconditions.checkNotNull(fragment);
        }

        @Override // com.google.android.gms.maps.internal.StreetViewLifecycleDelegate
        public final void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
            try {
                this.zzbt.getStreetViewPanoramaAsync(new zzal(this, onStreetViewPanoramaReadyCallback));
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
                if (arguments != null && arguments.containsKey("StreetViewPanoramaOptions")) {
                    zzby.zza(bundle2, "StreetViewPanoramaOptions", arguments.getParcelable("StreetViewPanoramaOptions"));
                }
                this.zzbt.onCreate(bundle2);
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
                IObjectWrapper iObjectWrapperOnCreateView = this.zzbt.onCreateView(ObjectWrapper.wrap(layoutInflater), ObjectWrapper.wrap(viewGroup), bundle2);
                zzby.zza(bundle2, bundle);
                return (View) ObjectWrapper.unwrap(iObjectWrapperOnCreateView);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroy() {
            try {
                this.zzbt.onDestroy();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onDestroyView() {
            try {
                this.zzbt.onDestroyView();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onInflate(Activity activity, Bundle bundle, Bundle bundle2) {
            try {
                Bundle bundle3 = new Bundle();
                zzby.zza(bundle2, bundle3);
                this.zzbt.onInflate(ObjectWrapper.wrap(activity), null, bundle3);
                zzby.zza(bundle3, bundle2);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onLowMemory() {
            try {
                this.zzbt.onLowMemory();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onPause() {
            try {
                this.zzbt.onPause();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onResume() {
            try {
                this.zzbt.onResume();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onSaveInstanceState(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                zzby.zza(bundle, bundle2);
                this.zzbt.onSaveInstanceState(bundle2);
                zzby.zza(bundle2, bundle);
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStart() {
            try {
                this.zzbt.onStart();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }

        @Override // com.google.android.gms.dynamic.LifecycleDelegate
        public final void onStop() {
            try {
                this.zzbt.onStop();
            } catch (RemoteException e) {
                throw new RuntimeRemoteException(e);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @VisibleForTesting
    static class zzb extends DeferredLifecycleHelper<zza> {
        private final Fragment fragment;
        private OnDelegateCreatedListener<zza> zzbc;
        private Activity zzbd;
        private final List<OnStreetViewPanoramaReadyCallback> zzbv = new ArrayList();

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
                this.zzbc.onDelegateCreated(new zza(this.fragment, zzbz.zza(this.zzbd).zzd(ObjectWrapper.wrap(this.zzbd))));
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

        @Override // com.google.android.gms.dynamic.DeferredLifecycleHelper
        protected final void createDelegate(OnDelegateCreatedListener<zza> onDelegateCreatedListener) {
            this.zzbc = onDelegateCreatedListener;
            zzc();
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
    public SupportStreetViewPanoramaFragment() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;-><init>()V");
    }

    private SupportStreetViewPanoramaFragment(StartTimeStats p1) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.maps|Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;-><init>()V")) {
            this.zzch = new zzb(this);
        }
    }

    public static SupportStreetViewPanoramaFragment newInstance() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->newInstance()Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            return (SupportStreetViewPanoramaFragment) DexBridge.generateEmptyObject("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->newInstance()Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;");
        SupportStreetViewPanoramaFragment supportStreetViewPanoramaFragmentSafedk_SupportStreetViewPanoramaFragment_newInstance_5ce00d420185525314ae0fc77cae052b = safedk_SupportStreetViewPanoramaFragment_newInstance_5ce00d420185525314ae0fc77cae052b();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->newInstance()Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;");
        return supportStreetViewPanoramaFragmentSafedk_SupportStreetViewPanoramaFragment_newInstance_5ce00d420185525314ae0fc77cae052b;
    }

    public static SupportStreetViewPanoramaFragment newInstance(StreetViewPanoramaOptions streetViewPanoramaOptions) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->newInstance(Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            return (SupportStreetViewPanoramaFragment) DexBridge.generateEmptyObject("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->newInstance(Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;");
        SupportStreetViewPanoramaFragment supportStreetViewPanoramaFragmentSafedk_SupportStreetViewPanoramaFragment_newInstance_49d6a2fff6295bdcf169baaf8b5a4c1f = safedk_SupportStreetViewPanoramaFragment_newInstance_49d6a2fff6295bdcf169baaf8b5a4c1f(streetViewPanoramaOptions);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->newInstance(Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;");
        return supportStreetViewPanoramaFragmentSafedk_SupportStreetViewPanoramaFragment_newInstance_49d6a2fff6295bdcf169baaf8b5a4c1f;
    }

    public static SupportStreetViewPanoramaFragment safedk_SupportStreetViewPanoramaFragment_newInstance_49d6a2fff6295bdcf169baaf8b5a4c1f(StreetViewPanoramaOptions p0) {
        SupportStreetViewPanoramaFragment supportStreetViewPanoramaFragment = new SupportStreetViewPanoramaFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("StreetViewPanoramaOptions", p0);
        if (supportStreetViewPanoramaFragment != null) {
            supportStreetViewPanoramaFragment.setArguments(bundle);
        }
        return supportStreetViewPanoramaFragment;
    }

    public static SupportStreetViewPanoramaFragment safedk_SupportStreetViewPanoramaFragment_newInstance_5ce00d420185525314ae0fc77cae052b() {
        return new SupportStreetViewPanoramaFragment();
    }

    public void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->getStreetViewPanoramaAsync(Lcom/google/android/gms/maps/OnStreetViewPanoramaReadyCallback;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->getStreetViewPanoramaAsync(Lcom/google/android/gms/maps/OnStreetViewPanoramaReadyCallback;)V");
            safedk_SupportStreetViewPanoramaFragment_getStreetViewPanoramaAsync_d94c1c40a1de140ecf1a22b8567ed6f2(onStreetViewPanoramaReadyCallback);
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->getStreetViewPanoramaAsync(Lcom/google/android/gms/maps/OnStreetViewPanoramaReadyCallback;)V");
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onActivityCreated(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        safedk_SupportStreetViewPanoramaFragment_onActivityCreated_dfeaedb81d961eb87babf475959a5e76(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onActivityCreated(Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment
    public void onAttach(Activity activity) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onAttach(Landroid/app/Activity;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onAttach(activity);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onAttach(Landroid/app/Activity;)V");
        safedk_SupportStreetViewPanoramaFragment_onAttach_15117f40f21257bf156d24697bc745f6(activity);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onAttach(Landroid/app/Activity;)V");
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onCreate(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onCreate(Landroid/os/Bundle;)V");
        safedk_SupportStreetViewPanoramaFragment_onCreate_db9010beac2be8f3b438cfb36031bbd9(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onCreate(Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            View view = new View(getActivity());
            view.setVisibility(8);
            return view;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        View viewSafedk_SupportStreetViewPanoramaFragment_onCreateView_bef66edee35322e70a10315b92c253a9 = safedk_SupportStreetViewPanoramaFragment_onCreateView_bef66edee35322e70a10315b92c253a9(layoutInflater, viewGroup, bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        return viewSafedk_SupportStreetViewPanoramaFragment_onCreateView_bef66edee35322e70a10315b92c253a9;
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onDestroy()V");
        safedk_SupportStreetViewPanoramaFragment_onDestroy_ec7d78d10bb235150d9ba07e1e1c2493();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onDestroy()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onDestroyView()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onDestroyView();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onDestroyView()V");
        safedk_SupportStreetViewPanoramaFragment_onDestroyView_42bb9c903106ff26aaf4a832890b93d3();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onDestroyView()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onInflate(activity, attributeSet, bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
        safedk_SupportStreetViewPanoramaFragment_onInflate_dbebc76ec2ccc326f58d832ba4ce45bd(activity, attributeSet, bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onLowMemory()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onLowMemory();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onLowMemory()V");
        safedk_SupportStreetViewPanoramaFragment_onLowMemory_13bff151bf62ed091a7a605dbcb9ccbe();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onLowMemory()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onPause()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onPause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onPause()V");
        safedk_SupportStreetViewPanoramaFragment_onPause_38da133e16ee1b1425e9988bd6dae1ce();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onPause()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onResume()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onResume();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onResume()V");
        safedk_SupportStreetViewPanoramaFragment_onResume_bbc2e662f7851ba5404e3f2c72cde7b0();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onResume()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onSaveInstanceState(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
        safedk_SupportStreetViewPanoramaFragment_onSaveInstanceState_ee7285c6f0a0e6375105d93b7327500a(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
    }

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onStart()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onStart();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onStart()V");
        safedk_SupportStreetViewPanoramaFragment_onStart_65c36fe3f112d8089f9b0cf8847fc768();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onStart()V");
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onStop()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onStop();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onStop()V");
        safedk_SupportStreetViewPanoramaFragment_onStop_69bb23764e066b04688ade1e6453ee00();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->onStop()V");
    }

    public void safedk_SupportStreetViewPanoramaFragment_getStreetViewPanoramaAsync_d94c1c40a1de140ecf1a22b8567ed6f2(OnStreetViewPanoramaReadyCallback p0) {
        Preconditions.checkMainThread("getStreetViewPanoramaAsync() must be called on the main thread");
        this.zzch.getStreetViewPanoramaAsync(p0);
    }

    public void safedk_SupportStreetViewPanoramaFragment_onActivityCreated_dfeaedb81d961eb87babf475959a5e76(Bundle p0) {
        if (p0 != null) {
            p0.setClassLoader(SupportStreetViewPanoramaFragment.class.getClassLoader());
            if (this == null) {
                return;
            }
        }
        super.onActivityCreated(p0);
    }

    public void safedk_SupportStreetViewPanoramaFragment_onAttach_15117f40f21257bf156d24697bc745f6(Activity p0) {
        if (this != null) {
            super.onAttach(p0);
        }
        this.zzch.setActivity(p0);
    }

    public View safedk_SupportStreetViewPanoramaFragment_onCreateView_bef66edee35322e70a10315b92c253a9(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return this.zzch.onCreateView(p0, p1, p2);
    }

    public void safedk_SupportStreetViewPanoramaFragment_onCreate_db9010beac2be8f3b438cfb36031bbd9(Bundle p0) {
        if (this != null) {
            super.onCreate(p0);
        }
        this.zzch.onCreate(p0);
    }

    public void safedk_SupportStreetViewPanoramaFragment_onDestroyView_42bb9c903106ff26aaf4a832890b93d3() {
        this.zzch.onDestroyView();
        if (this != null) {
            super.onDestroyView();
        }
    }

    public void safedk_SupportStreetViewPanoramaFragment_onDestroy_ec7d78d10bb235150d9ba07e1e1c2493() {
        this.zzch.onDestroy();
        if (this != null) {
            super.onDestroy();
        }
    }

    public void safedk_SupportStreetViewPanoramaFragment_onInflate_dbebc76ec2ccc326f58d832ba4ce45bd(Activity p0, AttributeSet p1, Bundle p2) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        if (this != null) {
            try {
                super.onInflate(p0, p1, p2);
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        }
        this.zzch.setActivity(p0);
        this.zzch.onInflate(p0, new Bundle(), p2);
    }

    public void safedk_SupportStreetViewPanoramaFragment_onLowMemory_13bff151bf62ed091a7a605dbcb9ccbe() {
        this.zzch.onLowMemory();
        if (this != null) {
            super.onLowMemory();
        }
    }

    public void safedk_SupportStreetViewPanoramaFragment_onPause_38da133e16ee1b1425e9988bd6dae1ce() {
        this.zzch.onPause();
        if (this != null) {
            super.onPause();
        }
    }

    public void safedk_SupportStreetViewPanoramaFragment_onResume_bbc2e662f7851ba5404e3f2c72cde7b0() {
        if (this != null) {
            super.onResume();
        }
        this.zzch.onResume();
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000f  */
    public void safedk_SupportStreetViewPanoramaFragment_onSaveInstanceState_ee7285c6f0a0e6375105d93b7327500a(Bundle p0) {
        if (p0 != null) {
            p0.setClassLoader(SupportStreetViewPanoramaFragment.class.getClassLoader());
            if (this != null) {
                super.onSaveInstanceState(p0);
            }
        } else {
            super.onSaveInstanceState(p0);
        }
        this.zzch.onSaveInstanceState(p0);
    }

    public void safedk_SupportStreetViewPanoramaFragment_onStart_65c36fe3f112d8089f9b0cf8847fc768() {
        if (this != null) {
            super.onStart();
        }
        this.zzch.onStart();
    }

    public void safedk_SupportStreetViewPanoramaFragment_onStop_69bb23764e066b04688ade1e6453ee00() {
        this.zzch.onStop();
        if (this != null) {
            super.onStop();
        }
    }

    public void safedk_SupportStreetViewPanoramaFragment_setArguments_ec81d909b0715a293cf5a92f03d95d04(Bundle p0) {
        if (this != null) {
            super.setArguments(p0);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void setArguments(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->setArguments(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.setArguments(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->setArguments(Landroid/os/Bundle;)V");
        safedk_SupportStreetViewPanoramaFragment_setArguments_ec81d909b0715a293cf5a92f03d95d04(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/SupportStreetViewPanoramaFragment;->setArguments(Landroid/os/Bundle;)V");
    }
}
