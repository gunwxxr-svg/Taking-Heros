package com.outfit7.talkingfriends.gui.view.agegate;

import android.content.Context;
import android.view.View;
import com.outfit7.funnetworks.ui.dialog.O7Dialog;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.ui.state.UiStateManager;

/* JADX INFO: loaded from: classes4.dex */
public class AgeGateDialog extends O7Dialog {
    private AgeGateView ageGateView;
    private OnResultListener onResultListener;
    private OnSharingButtonPressedListener onSharingButtonPressedListener;
    private AgeGateState state;
    private UiStateManager uiStateManager;

    /* JADX INFO: loaded from: classes2.dex */
    public interface OnResultListener {
        void onResultListener(com.outfit7.funnetworks.agegate.AgeGateState ageGateState, AgeGateDialog ageGateDialog);
    }

    public interface OnSharingButtonPressedListener {
        void onSharingButtonPressedListener(AgeGateAction ageGateAction, AgeGateDialog ageGateDialog);
    }

    public AgeGateDialog(Context context) {
        super((AgeGateView) View.inflate(context, R.layout.sharing_age_screening, null));
        this.ageGateView = (AgeGateView) getDialogInterface().getDialogView();
        setCanceledOnTouchOutside(true);
    }

    public AgeGateDialog(Context context, int filterColour) {
        super((AgeGateView) View.inflate(context, R.layout.sharing_age_screening, null));
        this.ageGateView = (AgeGateView) getDialogInterface().getDialogView();
        this.ageGateView.setFilterColour(filterColour);
        setCanceledOnTouchOutside(true);
    }

    @Override // com.outfit7.funnetworks.ui.dialog.ImmersiveDialog, android.app.Dialog
    public void show() {
        if (!this.ageGateView.isInitialised()) {
            init();
        }
        super.show();
        this.uiStateManager.fireAction(this.state, AgeGateAction.START);
    }

    public void init() {
        this.uiStateManager = new UiStateManager();
        this.state = new AgeGateState(this);
        this.state.setContext(getContext());
        this.ageGateView.init(this.uiStateManager);
    }

    public AgeGateView getAgeGateView() {
        return this.ageGateView;
    }

    public OnResultListener getOnResultListener() {
        return this.onResultListener;
    }

    public void setOnResultListener(OnResultListener onResultListener) {
        this.onResultListener = onResultListener;
    }

    public OnSharingButtonPressedListener getOnSharingButtonPressedListener() {
        return this.onSharingButtonPressedListener;
    }

    public void setOnSharingButtonPressedListener(OnSharingButtonPressedListener onSharingButtonPressedListener) {
        this.onSharingButtonPressedListener = onSharingButtonPressedListener;
    }
}
