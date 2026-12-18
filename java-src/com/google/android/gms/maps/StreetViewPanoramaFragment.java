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

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(11)
public class StreetViewPanoramaFragment extends Fragment {
    private final zzb zzbs;

    @VisibleForTesting
    static class zza implements StreetViewLifecycleDelegate {
        private final Fragment zzaz;
        private final IStreetViewPanoramaFragmentDelegate zzbt;

        public zza(Fragment fragment, IStreetViewPanoramaFragmentDelegate iStreetViewPanoramaFragmentDelegate) {
            this.zzbt = (IStreetViewPanoramaFragmentDelegate) Preconditions.checkNotNull(iStreetViewPanoramaFragmentDelegate);
            this.zzaz = (Fragment) Preconditions.checkNotNull(fragment);
        }

        @Override // com.google.android.gms.maps.internal.StreetViewLifecycleDelegate
        public final void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
            try {
                this.zzbt.getStreetViewPanoramaAsync(new zzah(this, onStreetViewPanoramaReadyCallback));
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

    @VisibleForTesting
    static class zzb extends DeferredLifecycleHelper<zza> {
        private final Fragment zzaz;
        private OnDelegateCreatedListener<zza> zzbc;
        private Activity zzbd;
        private final List<OnStreetViewPanoramaReadyCallback> zzbv = new ArrayList();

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
                this.zzbc.onDelegateCreated(new zza(this.zzaz, zzbz.zza(this.zzbd).zzd(ObjectWrapper.wrap(this.zzbd))));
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
    public StreetViewPanoramaFragment() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;-><init>()V");
    }

    private StreetViewPanoramaFragment(StartTimeStats p1) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.google.android.gms.maps|Lcom/google/android/gms/maps/StreetViewPanoramaFragment;-><init>()V")) {
            this.zzbs = new zzb(this);
        }
    }

    public static StreetViewPanoramaFragment newInstance() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->newInstance()Lcom/google/android/gms/maps/StreetViewPanoramaFragment;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            return (StreetViewPanoramaFragment) DexBridge.generateEmptyObject("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->newInstance()Lcom/google/android/gms/maps/StreetViewPanoramaFragment;");
        StreetViewPanoramaFragment streetViewPanoramaFragmentSafedk_StreetViewPanoramaFragment_newInstance_eebd965b9599d2a7a27a30f184edfde1 = safedk_StreetViewPanoramaFragment_newInstance_eebd965b9599d2a7a27a30f184edfde1();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->newInstance()Lcom/google/android/gms/maps/StreetViewPanoramaFragment;");
        return streetViewPanoramaFragmentSafedk_StreetViewPanoramaFragment_newInstance_eebd965b9599d2a7a27a30f184edfde1;
    }

    public static StreetViewPanoramaFragment newInstance(StreetViewPanoramaOptions streetViewPanoramaOptions) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->newInstance(Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)Lcom/google/android/gms/maps/StreetViewPanoramaFragment;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            return (StreetViewPanoramaFragment) DexBridge.generateEmptyObject("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->newInstance(Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)Lcom/google/android/gms/maps/StreetViewPanoramaFragment;");
        StreetViewPanoramaFragment streetViewPanoramaFragmentSafedk_StreetViewPanoramaFragment_newInstance_532baa00a13e324b60a25976df427c54 = safedk_StreetViewPanoramaFragment_newInstance_532baa00a13e324b60a25976df427c54(streetViewPanoramaOptions);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->newInstance(Lcom/google/android/gms/maps/StreetViewPanoramaOptions;)Lcom/google/android/gms/maps/StreetViewPanoramaFragment;");
        return streetViewPanoramaFragmentSafedk_StreetViewPanoramaFragment_newInstance_532baa00a13e324b60a25976df427c54;
    }

    public static StreetViewPanoramaFragment safedk_StreetViewPanoramaFragment_newInstance_532baa00a13e324b60a25976df427c54(StreetViewPanoramaOptions p0) {
        StreetViewPanoramaFragment streetViewPanoramaFragment = new StreetViewPanoramaFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("StreetViewPanoramaOptions", p0);
        if (streetViewPanoramaFragment != null) {
            streetViewPanoramaFragment.setArguments(bundle);
        }
        return streetViewPanoramaFragment;
    }

    public static StreetViewPanoramaFragment safedk_StreetViewPanoramaFragment_newInstance_eebd965b9599d2a7a27a30f184edfde1() {
        return new StreetViewPanoramaFragment();
    }

    public void getStreetViewPanoramaAsync(OnStreetViewPanoramaReadyCallback onStreetViewPanoramaReadyCallback) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->getStreetViewPanoramaAsync(Lcom/google/android/gms/maps/OnStreetViewPanoramaReadyCallback;)V");
        if (DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->getStreetViewPanoramaAsync(Lcom/google/android/gms/maps/OnStreetViewPanoramaReadyCallback;)V");
            safedk_StreetViewPanoramaFragment_getStreetViewPanoramaAsync_9bfce643fca573108fd7fea003cd18c7(onStreetViewPanoramaReadyCallback);
            startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->getStreetViewPanoramaAsync(Lcom/google/android/gms/maps/OnStreetViewPanoramaReadyCallback;)V");
        }
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onActivityCreated(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onActivityCreated(Landroid/os/Bundle;)V");
        safedk_StreetViewPanoramaFragment_onActivityCreated_407794b7b4cc72a0e6e3dd5d2c23264f(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onActivityCreated(Landroid/os/Bundle;)V");
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onAttach(Landroid/app/Activity;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onAttach(activity);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onAttach(Landroid/app/Activity;)V");
        safedk_StreetViewPanoramaFragment_onAttach_8e2e72161bbac84471be7cbd35949378(activity);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onAttach(Landroid/app/Activity;)V");
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onCreate(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onCreate(Landroid/os/Bundle;)V");
        safedk_StreetViewPanoramaFragment_onCreate_e2045eb114981695a995f2d36fd3025f(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onCreate(Landroid/os/Bundle;)V");
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            View view = new View(getActivity());
            view.setVisibility(8);
            return view;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        View viewSafedk_StreetViewPanoramaFragment_onCreateView_7e89dcca2831ec1405a54daf3b79d48e = safedk_StreetViewPanoramaFragment_onCreateView_7e89dcca2831ec1405a54daf3b79d48e(layoutInflater, viewGroup, bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;");
        return viewSafedk_StreetViewPanoramaFragment_onCreateView_7e89dcca2831ec1405a54daf3b79d48e;
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onDestroy()V");
        safedk_StreetViewPanoramaFragment_onDestroy_1fd453c79eda83f1c452b7e1ada3da8a();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onDestroy()V");
    }

    @Override // android.app.Fragment
    public void onDestroyView() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onDestroyView()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onDestroyView();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onDestroyView()V");
        safedk_StreetViewPanoramaFragment_onDestroyView_d8867c7174cb0b6261f845f9bc4a503e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onDestroyView()V");
    }

    @Override // android.app.Fragment
    @SuppressLint({"NewApi"})
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onInflate(activity, attributeSet, bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
        safedk_StreetViewPanoramaFragment_onInflate_967ee8a220dfed34b6672757774976ad(activity, attributeSet, bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onInflate(Landroid/app/Activity;Landroid/util/AttributeSet;Landroid/os/Bundle;)V");
    }

    @Override // android.app.Fragment, android.content.ComponentCallbacks
    public void onLowMemory() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onLowMemory()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onLowMemory();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onLowMemory()V");
        safedk_StreetViewPanoramaFragment_onLowMemory_5333c4f22fd82789a7c9a612c837836e();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onLowMemory()V");
    }

    @Override // android.app.Fragment
    public void onPause() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onPause()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onPause();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onPause()V");
        safedk_StreetViewPanoramaFragment_onPause_ccf2810961144128f7189ba361e6593b();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onPause()V");
    }

    @Override // android.app.Fragment
    public void onResume() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onResume()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onResume();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onResume()V");
        safedk_StreetViewPanoramaFragment_onResume_1cdfe5617b3cfd65110dfba82ed2773f();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onResume()V");
    }

    @Override // android.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onSaveInstanceState(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
        safedk_StreetViewPanoramaFragment_onSaveInstanceState_30a5fc897b6bf4ae5a8ab744ed154c2d(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onSaveInstanceState(Landroid/os/Bundle;)V");
    }

    @Override // android.app.Fragment
    public void onStart() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onStart()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onStart();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onStart()V");
        safedk_StreetViewPanoramaFragment_onStart_7439f595811fec38d33e95406e7e0c2c();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onStart()V");
    }

    @Override // android.app.Fragment
    public void onStop() {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onStop()V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.onStop();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onStop()V");
        safedk_StreetViewPanoramaFragment_onStop_61e1b25e4bcd29cc43d36fe6fd125368();
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->onStop()V");
    }

    public void safedk_StreetViewPanoramaFragment_getStreetViewPanoramaAsync_9bfce643fca573108fd7fea003cd18c7(OnStreetViewPanoramaReadyCallback p0) {
        Preconditions.checkMainThread("getStreetViewPanoramaAsync() must be called on the main thread");
        this.zzbs.getStreetViewPanoramaAsync(p0);
    }

    public void safedk_StreetViewPanoramaFragment_onActivityCreated_407794b7b4cc72a0e6e3dd5d2c23264f(Bundle p0) {
        if (p0 != null) {
            p0.setClassLoader(StreetViewPanoramaFragment.class.getClassLoader());
            if (this == null) {
                return;
            }
        }
        super.onActivityCreated(p0);
    }

    public void safedk_StreetViewPanoramaFragment_onAttach_8e2e72161bbac84471be7cbd35949378(Activity p0) {
        if (this != null) {
            super.onAttach(p0);
        }
        this.zzbs.setActivity(p0);
    }

    public View safedk_StreetViewPanoramaFragment_onCreateView_7e89dcca2831ec1405a54daf3b79d48e(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return this.zzbs.onCreateView(p0, p1, p2);
    }

    public void safedk_StreetViewPanoramaFragment_onCreate_e2045eb114981695a995f2d36fd3025f(Bundle p0) {
        if (this != null) {
            super.onCreate(p0);
        }
        this.zzbs.onCreate(p0);
    }

    public void safedk_StreetViewPanoramaFragment_onDestroyView_d8867c7174cb0b6261f845f9bc4a503e() {
        this.zzbs.onDestroyView();
        if (this != null) {
            super.onDestroyView();
        }
    }

    public void safedk_StreetViewPanoramaFragment_onDestroy_1fd453c79eda83f1c452b7e1ada3da8a() {
        this.zzbs.onDestroy();
        if (this != null) {
            super.onDestroy();
        }
    }

    @SuppressLint({"NewApi"})
    public void safedk_StreetViewPanoramaFragment_onInflate_967ee8a220dfed34b6672757774976ad(Activity p0, AttributeSet p1, Bundle p2) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        if (this != null) {
            try {
                super.onInflate(p0, p1, p2);
            } finally {
                StrictMode.setThreadPolicy(threadPolicy);
            }
        }
        this.zzbs.setActivity(p0);
        this.zzbs.onInflate(p0, new Bundle(), p2);
    }

    public void safedk_StreetViewPanoramaFragment_onLowMemory_5333c4f22fd82789a7c9a612c837836e() {
        this.zzbs.onLowMemory();
        if (this != null) {
            super.onLowMemory();
        }
    }

    public void safedk_StreetViewPanoramaFragment_onPause_ccf2810961144128f7189ba361e6593b() {
        this.zzbs.onPause();
        if (this != null) {
            super.onPause();
        }
    }

    public void safedk_StreetViewPanoramaFragment_onResume_1cdfe5617b3cfd65110dfba82ed2773f() {
        if (this != null) {
            super.onResume();
        }
        this.zzbs.onResume();
    }

    /* JADX WARN: Code duplicated, block: B:5:0x000f  */
    public void safedk_StreetViewPanoramaFragment_onSaveInstanceState_30a5fc897b6bf4ae5a8ab744ed154c2d(Bundle p0) {
        if (p0 != null) {
            p0.setClassLoader(StreetViewPanoramaFragment.class.getClassLoader());
            if (this != null) {
                super.onSaveInstanceState(p0);
            }
        } else {
            super.onSaveInstanceState(p0);
        }
        this.zzbs.onSaveInstanceState(p0);
    }

    public void safedk_StreetViewPanoramaFragment_onStart_7439f595811fec38d33e95406e7e0c2c() {
        if (this != null) {
            super.onStart();
        }
        this.zzbs.onStart();
    }

    public void safedk_StreetViewPanoramaFragment_onStop_61e1b25e4bcd29cc43d36fe6fd125368() {
        this.zzbs.onStop();
        if (this != null) {
            super.onStop();
        }
    }

    public void safedk_StreetViewPanoramaFragment_setArguments_5986b026e7cf93a77419926ea3b5b8d7(Bundle p0) {
        if (this != null) {
            super.setArguments(p0);
        }
    }

    @Override // android.app.Fragment
    public void setArguments(Bundle bundle) {
        Logger.d("GooglePlayMaps|SafeDK: Execution> Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->setArguments(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.google.android.gms.maps")) {
            super.setArguments(bundle);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.maps", "Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->setArguments(Landroid/os/Bundle;)V");
        safedk_StreetViewPanoramaFragment_setArguments_5986b026e7cf93a77419926ea3b5b8d7(bundle);
        startTimeStats.stopMeasure("Lcom/google/android/gms/maps/StreetViewPanoramaFragment;->setArguments(Landroid/os/Bundle;)V");
    }
}
