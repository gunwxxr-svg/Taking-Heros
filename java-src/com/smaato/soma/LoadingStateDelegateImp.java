package com.smaato.soma;

import com.smaato.soma.bannerutilities.RichMediaBanner;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.statemachine.LoadingStateDelegate;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class LoadingStateDelegateImp implements LoadingStateDelegate {
    private WeakReference<BaseView> bannerViewRef;

    public LoadingStateDelegateImp(BaseView baseView) {
        this.bannerViewRef = new WeakReference<>(baseView);
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void stateBlockedEntered() {
        BaseView tempBannerView;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.LoadingStateDelegateImp.1
        });
        if (this.bannerViewRef != null && (tempBannerView = this.bannerViewRef.get()) != null && tempBannerView.getNextPackage() != null) {
            tempBannerView.getNextPackage().clear();
            tempBannerView.setNextPackage(null);
        }
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void stateIdleEntered() {
        BaseView tempBannerView;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.LoadingStateDelegateImp.2
        });
        if (this.bannerViewRef != null && (tempBannerView = this.bannerViewRef.get()) != null) {
            tempBannerView.isBannerIdle();
            if (tempBannerView.getNextPackage() != null) {
                tempBannerView.getNextPackage().clear();
                tempBannerView.setNextPackage(null);
            }
        }
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void stateBannerLoadingEntered() {
        BaseView tempBannerView;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.LoadingStateDelegateImp.3
        });
        if (this.bannerViewRef != null && (tempBannerView = this.bannerViewRef.get()) != null && tempBannerView.getNextPackage() != null) {
            ReceivedBannerInterface tempReceivedBannerInterface = tempBannerView.getNextPackage().getBanner();
            if (tempReceivedBannerInterface != null) {
                tempBannerView.getNextPackage().createBannerPage(tempBannerView.getContext(), tempBannerView, tempBannerView.getLoadingState(), tempBannerView.getBannerAnimatorHandler());
            }
        }
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void transitionLoadXmlTriggered() {
        BaseView tempBannerView;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.LoadingStateDelegateImp.4
        });
        if (this.bannerViewRef != null && (tempBannerView = this.bannerViewRef.get()) != null && tempBannerView.getAdDownloader() != null) {
            tempBannerView.getAdDownloader().asyncLoadNewBanner();
        }
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void transitionFinishLoadingTriggered() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.LoadingStateDelegateImp.5
        });
        if (this.bannerViewRef != null) {
            BaseView tempBannerView = this.bannerViewRef.get();
            if (tempBannerView != null && tempBannerView.getNextPackage() != null && tempBannerView.getNextPackage().getOrmmaConnector() != null) {
                if (tempBannerView.getNextPackage() instanceof RichMediaBanner) {
                    tempBannerView.getNextPackage().getOrmmaConnector().bannerHasBeenLoaded();
                }
                if (!(tempBannerView instanceof BannerView)) {
                    tempBannerView.getBannerState().transitionDisplayBanner();
                    return;
                }
                return;
            }
            if (tempBannerView != null && tempBannerView.getCurrentPackage() != null && tempBannerView.getCurrentPackage().getOrmmaConnector() != null && (tempBannerView.getCurrentPackage() instanceof RichMediaBanner)) {
                tempBannerView.getCurrentPackage().getOrmmaConnector().bannerHasBeenLoaded();
            }
        }
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void stateIdleExit() {
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void stateXmlLoadingEntered() {
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void stateXmlLoadingExit() {
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void stateBlockedExit() {
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void stateBannerLoadingExit() {
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void transitionLoadBannerTriggered() {
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void transitionBlockLoadingTriggered() {
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void transitionUnblockLoadingTriggered() {
    }

    @Override // com.smaato.soma.internal.statemachine.LoadingStateDelegate
    public void transitionErrorLoadingTriggered() {
    }
}
