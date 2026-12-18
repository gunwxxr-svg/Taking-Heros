package com.avocarrot.sdk.nativead.adapters;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.UiThread;
import com.avocarrot.sdk.adapters.ServerAdMediationAdapter;
import com.avocarrot.sdk.base.GetServerAdCommand;
import com.avocarrot.sdk.base.ShowAdCommand;
import com.avocarrot.sdk.mediation.ImpressionOptions;
import com.avocarrot.sdk.mediation.InvalidConfigurationException;
import com.avocarrot.sdk.mediation.MediationLogger;
import com.avocarrot.sdk.mediation.VisibilityChecker;
import com.avocarrot.sdk.nativead.NativeAdView;
import com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter;
import com.avocarrot.sdk.nativead.mediation.NativeMediationListener;
import com.avocarrot.sdk.nativead.mediation.PhasedLoadable;
import com.avocarrot.sdk.network.GetAdLoadable;

/* JADX INFO: loaded from: classes4.dex */
public class ServerAdNativeMediationAdapter extends ServerAdMediationAdapter<NativeMediationListener, AvocarrotNativeAdapter> implements NativeMediationAdapter, PhasedLoadable {

    @NonNull
    private final MediationLogger mediationLogger;

    @Nullable
    private final PhasedLoadable.Listener phasedListener;
    private final boolean videoAllowed;

    public ServerAdNativeMediationAdapter(@NonNull Context context, @NonNull GetServerAdCommand mediationCommand, boolean videoAllowed, @NonNull GetAdLoadable loadable, @Nullable PhasedLoadable.Listener phasedListener, @NonNull NativeMediationListener mediationListener, @NonNull MediationLogger mediationLogger) {
        super(context, mediationCommand, loadable, mediationListener);
        this.mediationLogger = mediationLogger;
        this.videoAllowed = videoAllowed;
        this.phasedListener = phasedListener;
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter
    @UiThread
    public void renderAdView(@NonNull NativeAdView nativeAdView, @NonNull VisibilityChecker visibilityChecker, @NonNull ImpressionOptions impressionOptions) {
        if (this.adapter != null) {
            ((AvocarrotNativeAdapter) this.adapter).renderAdView(nativeAdView, visibilityChecker, impressionOptions);
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter
    public void clear() {
        if (this.adapter != null) {
            ((AvocarrotNativeAdapter) this.adapter).clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AvocarrotNativeAdapter initAvocarrotAdapter(@NonNull ShowAdCommand showAdCommand) throws InvalidConfigurationException {
        return new AvocarrotNativeAdapter(this.context, showAdCommand.getNativeData(), showAdCommand.getCallbacks(), this.videoAllowed, this.phasedListener, (NativeMediationListener) this.mediationListener, this.mediationLogger);
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public void loadAdResources(@NonNull PhasedLoadable.Listener listener) {
        if (this.adapter != null) {
            ((AvocarrotNativeAdapter) this.adapter).loadAdResources(listener);
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public void checkVideoAvailable(@NonNull PhasedLoadable.Listener listener) {
        if (this.adapter != null) {
            ((AvocarrotNativeAdapter) this.adapter).checkVideoAvailable(listener);
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public void completeLoading() {
        if (this.adapter != null) {
            ((AvocarrotNativeAdapter) this.adapter).completeLoading();
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public boolean isVideoAvailable() {
        return this.adapter != null && ((AvocarrotNativeAdapter) this.adapter).isVideoAvailable();
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public void setVideoAvailable(boolean videoAvailable) {
        if (this.adapter != null) {
            ((AvocarrotNativeAdapter) this.adapter).setVideoAvailable(videoAvailable);
        }
    }

    @Override // com.avocarrot.sdk.nativead.mediation.PhasedLoadable
    public boolean isVideoAllowed() {
        return this.videoAllowed;
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter
    public int getUniqueId() {
        return 3;
    }

    @Override // com.avocarrot.sdk.nativead.mediation.NativeMediationAdapter
    public void onClose() {
        if (!this.isDestroyed) {
            ((NativeMediationListener) this.mediationListener).onBannerClose();
        }
    }
}
