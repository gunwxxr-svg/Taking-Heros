package com.outfit7.talkingfriends;

import com.outfit7.funnetworks.ui.ViewHelper;

/* JADX INFO: loaded from: classes.dex */
public class DefaultViewHandler extends ViewHandler {
    private ViewHelper mainView;
    private OnViewHidden onViewHidden;
    private OnViewShown onViewShown;

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnViewHidden {
        void onViewHidden();
    }

    /* JADX INFO: loaded from: classes4.dex */
    public interface OnViewShown {
        void onViewShown();
    }

    public DefaultViewHandler(ViewHelper viewHelper) {
        this.mainView = viewHelper;
    }

    @Override // com.outfit7.talkingfriends.ViewHandler
    public boolean onResume() {
        return true;
    }

    @Override // com.outfit7.talkingfriends.ViewHandler
    public boolean onPause() {
        return true;
    }

    @Override // com.outfit7.talkingfriends.ViewHandler
    public boolean isViewVisible() {
        return this.mainView.isShown();
    }

    @Override // com.outfit7.talkingfriends.ViewHandler
    public boolean onBackPressed() {
        super.onBackPressed();
        hideView(true, true);
        return false;
    }

    @Override // com.outfit7.talkingfriends.ViewHandler
    public void showView() {
        showView(false);
    }

    public void showView(boolean showMainView) {
        showView(showMainView, true);
    }

    public void showView(boolean showMainView, boolean pauseApp) {
        super.showView();
        if (showMainView) {
            if (!this.mainView.isShown()) {
                this.mainView.showView();
            } else {
                return;
            }
        }
        if (pauseApp) {
            TalkingFriendsApplication.getMainActivity().softPause();
        }
        TalkingFriendsApplication.getMainActivity().registerViewHandler(this);
        if (this.onViewShown != null) {
            this.onViewShown.onViewShown();
        }
    }

    @Override // com.outfit7.talkingfriends.ViewHandler
    public void hideView() {
        hideView(false, true);
    }

    public void hideView(boolean hideMainView, boolean resumeApp) {
        super.hideView();
        if (hideMainView) {
            if (this.mainView.isShown()) {
                this.mainView.hideView();
            } else {
                return;
            }
        }
        if (resumeApp) {
            if (this.externalAppLaunched) {
                TalkingFriendsApplication.getMainActivity().hardResume();
            } else {
                TalkingFriendsApplication.getMainActivity().softResume();
            }
            this.externalAppLaunched = false;
        }
        TalkingFriendsApplication.getMainActivity().unregisterViewHandler(this);
        if (this.onViewHidden != null) {
            this.onViewHidden.onViewHidden();
        }
    }

    public OnViewShown getOnViewShown() {
        return this.onViewShown;
    }

    public void setOnViewShown(OnViewShown onViewShown) {
        this.onViewShown = onViewShown;
    }

    public OnViewHidden getOnViewHidden() {
        return this.onViewHidden;
    }

    public void setOnViewHidden(OnViewHidden onViewHidden) {
        this.onViewHidden = onViewHidden;
    }
}
