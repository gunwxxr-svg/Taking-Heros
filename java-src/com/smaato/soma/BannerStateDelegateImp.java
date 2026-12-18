package com.smaato.soma;

import com.smaato.soma.bannerutilities.BannerAnimator;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.statemachine.BannerStateDelegate;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class BannerStateDelegateImp implements BannerStateDelegate {
    private WeakReference<BaseView> bannerViewRef;

    public BannerStateDelegateImp(BaseView baseView) {
        this.bannerViewRef = new WeakReference<>(baseView);
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void transitionDisplayBannerTriggered() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.BannerStateDelegateImp.1
        });
        BaseView temp = this.bannerViewRef.get();
        if (temp != null) {
            temp.switchViews();
        }
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void stateBannerExpandedEntered() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.BannerStateDelegateImp.2
        });
        BaseView tempBannerView = this.bannerViewRef.get();
        if (tempBannerView != null) {
            tempBannerView.getLoadingState().transitionBlockLoading();
        }
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void stateBannerExpandedExit() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.BannerStateDelegateImp.3
        });
        BaseView tempBannerView = this.bannerViewRef.get();
        if (tempBannerView != null) {
            tempBannerView.getLoadingState().transitionUnblockLoading();
            BannerAnimator.getInstance().closeView(tempBannerView.getCurrentPackage(), tempBannerView);
        }
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void transitionCloseNoOrmmaTriggered() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.BannerStateDelegateImp.4
        });
        BaseView tempBannerView = this.bannerViewRef.get();
        if (tempBannerView != null && tempBannerView.getBannerStateListener() != null) {
            BannerStateListener tempBannerStateListener = tempBannerView.getBannerStateListener();
            if (tempBannerStateListener != null) {
                tempBannerStateListener.onWillCloseLandingPage(tempBannerView);
            }
            tempBannerView.getCurrentPackage().close();
        }
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void transitionCloseOrmmaTriggered() {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.BannerStateDelegateImp.5
        });
        BaseView tempBannerView = this.bannerViewRef.get();
        BannerStateListener tempBannerStateListener = tempBannerView.getBannerStateListener();
        if (tempBannerStateListener != null) {
            tempBannerStateListener.onWillCloseLandingPage(tempBannerView);
        }
        if (tempBannerView != null && tempBannerView.getCurrentPackage() != null) {
            tempBannerView.getCurrentPackage().close();
        }
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void stateEmptyEntered() {
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void stateEmptyExit() {
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void stateBannerDisplayedEntered() {
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void stateBannerDisplayedExit() {
    }

    @Override // com.smaato.soma.internal.statemachine.BannerStateDelegate
    public void transitionExpandBannerTriggered() {
    }
}
