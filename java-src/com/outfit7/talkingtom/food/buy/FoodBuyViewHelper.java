package com.outfit7.talkingtom.food.buy;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ViewFlipper;
import com.outfit7.funnetworks.ui.event.ActivateListener;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.InterstitialTransitionScene;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.talkingfriends.gui.FlipperViewHelper;
import com.outfit7.talkingfriends.gui.view.recordermenu.OnBannerChangeListener;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.WardrobeAction;
import com.outfit7.talkingfriends.gui.view.wardrobe.offers.view.WardrobeOffersView;
import com.outfit7.talkingfriends.iap.IapPackManager;
import com.outfit7.talkingfriends.offers.OfferProvider;
import com.outfit7.talkingfriends.offers.Offers;
import com.outfit7.talkingfriends.ui.state.UiState;
import com.outfit7.talkingfriends.ui.state.UiStateManager;
import com.outfit7.talkingtom.Main;
import com.outfit7.talkingtom.R;
import com.outfit7.talkingtom.food.FoodManager;
import com.outfit7.talkingtom.food.FoodPurchaseHelper;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class FoodBuyViewHelper extends FlipperViewHelper implements EventListener, OfferProvider.OfferListener, OnBannerChangeListener {
    private static int VIEW_INDEX_BUY = 0;
    private static int VIEW_INDEX_OFFERS = 1;
    private final FoodBuyState buyState;
    private FoodBuyView buyView;
    private final EventBus eventBus;
    private boolean foodBuyItemClickEnabled;
    private final FoodManager foodManager;
    private final FoodPurchaseHelper foodPurchaseHelper;
    private final IapPackManager iapPackManager;
    private final MainProxy mainProxy;
    private View mainView;
    private final FoodOffersState offersState;
    private WardrobeOffersView offersView;
    private final ViewGroup parentViewGroup;
    private boolean showNoAdsInstrucions;
    private final UiStateManager stateManager;

    public FoodBuyViewHelper(Main main, int includeId, IapPackManager iapPackManager, FoodPurchaseHelper foodPurchaseHelper) {
        super(main);
        this.showNoAdsInstrucions = false;
        this.foodBuyItemClickEnabled = true;
        this.mainProxy = main;
        this.parentViewGroup = (ViewGroup) main.findViewById(includeId);
        this.eventBus = main.getEventBus();
        this.foodManager = main.getFoodManager();
        this.iapPackManager = iapPackManager;
        this.foodPurchaseHelper = foodPurchaseHelper;
        this.stateManager = new UiStateManager();
        this.buyState = new FoodBuyState();
        this.offersState = new FoodOffersState();
        this.buyState.setViewHelper(this);
        this.offersState.setViewHelper(this);
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean canShowInternal() {
        return this.foodManager.isReady();
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void showInternal() {
        this.mainView = this.main.getLayoutInflater().inflate(R.layout.food_buy, (ViewGroup) null);
        if (this.showNoAdsInstrucions) {
            this.mainView.findViewById(R.id.wardrobeOffersHeaderDescriptionTextView).setVisibility(0);
        }
        this.foodBuyItemClickEnabled = true;
        this.viewFlipper = (ViewFlipper) this.mainView.findViewById(R.id.foodBuyViewFlipper);
        this.offersView = (WardrobeOffersView) this.mainView.findViewById(R.id.foodOffersViewInclude);
        this.buyView = (FoodBuyView) this.mainView.findViewById(R.id.foodBuyViewInclude);
        this.buyView.setShowOnlyPaidItems(this.showNoAdsInstrucions);
        this.offersView.init(this.stateManager);
        this.buyView.init(this.stateManager);
        this.viewFlipper.setDisplayedChild(VIEW_INDEX_BUY);
        this.stateManager.fireAction(this.buyState, WardrobeAction.FORWARD);
        ViewGroup viewGroup = this.parentViewGroup;
        View view = this.mainView;
        if (view != null) {
            viewGroup.addView(view);
        }
        this.parentViewGroup.setVisibility(0);
        int bannerHeightInPx = this.mainProxy.mO7adsManager.getBannerHeightInPx(this.mainProxy.getApplicationContext());
        for (int index = 0; index < ((ViewGroup) this.mainView).getChildCount(); index++) {
            ((ViewGroup) this.mainView).getChildAt(index).setPadding(0, bannerHeightInPx, 0, 0);
        }
        this.mainProxy.mO7adsManager.addOnBannerChangeListener(this);
        this.eventBus.addListener(2, this);
        loadOffers();
        MainProxy.messageQueue.startProcessing(this.main);
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void hideInternal() {
        this.parentViewGroup.setVisibility(8);
        this.eventBus.removeListener(2, this);
        this.stateManager.fireAction((UiState) null, WardrobeAction.CLOSE);
        this.viewFlipper = null;
        this.offersView = null;
        this.buyView = null;
        this.parentViewGroup.removeView(this.mainView);
        this.mainView = null;
        MainProxy.messageQueue.stopProcessing();
        this.mainProxy.mO7adsManager.removeOnBannerChangeListener(this);
        TalkingFriendsApplication.getMainActivity().showInterstitial(InterstitialTransitionScene.SCENE_PURCHASE, InterstitialTransitionScene.SCENE_MAIN);
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean onBackPressedInternal() {
        Logger.verbose("Firing BACK (hardware) button action");
        this.stateManager.fireAction(WardrobeAction.BACK);
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void cancelInternal() {
        this.stateManager.fireAction(WardrobeAction.CLOSE);
    }

    public void close() {
        ActivateListener view = (ActivateListener) this.viewFlipper.getCurrentView();
        view.onDeactivate();
        this.buyState.setEventClipShownReported(false);
        this.mainProxy.checkAndCloseSoftView(!this.showNoAdsInstrucions ? 3 : 4);
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        this.buyState.onEvent(eventId, eventData);
        this.offersState.onEvent(eventId, eventData);
    }

    public void showOffersView() {
        showView(VIEW_INDEX_OFFERS);
    }

    public void showBuyGCView() {
        showView(VIEW_INDEX_BUY);
    }

    private void showView(int viewIndex) {
        if (this.viewFlipper.getDisplayedChild() != viewIndex) {
            ActivateListener view = (ActivateListener) this.viewFlipper.getCurrentView();
            view.onDeactivate();
            int currentViewIndex = this.viewFlipper.getDisplayedChild();
            if (currentViewIndex < VIEW_INDEX_BUY && viewIndex < VIEW_INDEX_BUY) {
                flipToView(viewIndex);
            } else if (currentViewIndex < viewIndex) {
                flipToView(viewIndex, AnimationUtils.loadAnimation(this.main, R.anim.push_down_in), AnimationUtils.loadAnimation(this.main, R.anim.push_none));
            } else {
                flipToView(viewIndex, AnimationUtils.loadAnimation(this.main, R.anim.push_none), AnimationUtils.loadAnimation(this.main, R.anim.push_down_out));
            }
            ActivateListener view2 = (ActivateListener) this.viewFlipper.getCurrentView();
            view2.onActivate();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.outfit7.talkingtom.food.buy.FoodBuyViewHelper$1] */
    private void loadOffers() {
        new Thread("OfferCheck") { // from class: com.outfit7.talkingtom.food.buy.FoodBuyViewHelper.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Offers.loadOffers("feature_unlock", FoodBuyViewHelper.this);
            }
        }.start();
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider.OfferListener
    public void startOffersLoading() {
        this.main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.food.buy.FoodBuyViewHelper.2
            @Override // java.lang.Runnable
            public void run() {
                if (FoodBuyViewHelper.this.offersView != null) {
                    Logger.debug("==010==", "start loading offers");
                    FoodBuyViewHelper.this.offersView.showOffersLoading();
                }
            }
        });
    }

    @Override // com.outfit7.talkingfriends.offers.OfferProvider.OfferListener
    public void offersLoaded(final List<OfferProvider.Offer> offers) {
        this.main.runOnUiThread(new Runnable() { // from class: com.outfit7.talkingtom.food.buy.FoodBuyViewHelper.3
            @Override // java.lang.Runnable
            public void run() {
                if (FoodBuyViewHelper.this.offersView != null) {
                    Logger.debug("==010==", "loaded offers = " + offers);
                    FoodBuyViewHelper.this.offersView.updateView(offers);
                }
            }
        });
    }

    public boolean isReady() {
        return this.foodManager.isReady() && this.iapPackManager.isReady();
    }

    public MainProxy getMainProxy() {
        return this.mainProxy;
    }

    public EventBus getEventBus() {
        return this.eventBus;
    }

    public FoodManager getFoodManager() {
        return this.foodManager;
    }

    public IapPackManager getIapPackManager() {
        return this.iapPackManager;
    }

    public FoodPurchaseHelper getFoodPurchaseHelper() {
        return this.foodPurchaseHelper;
    }

    public UiStateManager getStateManager() {
        return this.stateManager;
    }

    public FoodBuyState getBuyState() {
        return this.buyState;
    }

    public FoodBuyView getBuyView() {
        return this.buyView;
    }

    public FoodOffersState getOffersState() {
        return this.offersState;
    }

    public WardrobeOffersView getOffersView() {
        return this.offersView;
    }

    public void setShowNoAdsInstrucions(boolean showNoAdsInstrucions) {
        this.showNoAdsInstrucions = showNoAdsInstrucions;
    }

    public boolean getFoodBuyItemClickEnabled() {
        return this.foodBuyItemClickEnabled;
    }

    public void setFoodBuyItemClickEnabled(boolean foodBuyItemClickEnabled) {
        this.foodBuyItemClickEnabled = foodBuyItemClickEnabled;
    }

    @Override // com.outfit7.talkingfriends.gui.view.recordermenu.OnBannerChangeListener
    public void onBannerChange(int bannerHeightInPx) {
        for (int index = 0; index < ((ViewGroup) this.mainView).getChildCount(); index++) {
            ((ViewGroup) this.mainView).getChildAt(index).setPadding(0, bannerHeightInPx, 0, 0);
        }
    }
}
