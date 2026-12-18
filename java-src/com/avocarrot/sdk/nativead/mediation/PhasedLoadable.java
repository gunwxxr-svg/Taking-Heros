package com.avocarrot.sdk.nativead.mediation;

/* JADX INFO: loaded from: classes4.dex */
public interface PhasedLoadable {

    /* JADX INFO: loaded from: classes2.dex */
    public interface Listener {
        void onResourcesLoaded(PhasedLoadable phasedLoadable);

        void onVideoChecked(boolean z, PhasedLoadable phasedLoadable);
    }

    void checkVideoAvailable(Listener listener);

    void completeLoading();

    boolean isVideoAllowed();

    boolean isVideoAvailable();

    void loadAdResources(Listener listener);

    void setVideoAvailable(boolean z);
}
