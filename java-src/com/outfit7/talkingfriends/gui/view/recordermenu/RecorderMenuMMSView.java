package com.outfit7.talkingfriends.gui.view.recordermenu;

import com.outfit7.talkingfriends.R;
import com.outfit7.video.publish.PublishViaMMS;

/* JADX INFO: loaded from: classes4.dex */
public class RecorderMenuMMSView extends RecorderViewHelper {
    private RecorderMenuView recorderMenuView;

    public RecorderMenuMMSView(RecorderMenuView recorderMenuView) {
        this.recorderMenuView = recorderMenuView;
        this.progressIconRID = recorderMenuView.getMain().getResources().getIdentifier(recorderMenuView.getMain().getString(R.string.recorder_menu_button_icon_mms_large_id), "drawable", recorderMenuView.getMain().getPackageName());
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean showViewInternal() {
        this.recorderMenuView.getViewHandler().setFlagExternalAppLaunched();
        PublishViaMMS.showMMSClientWithVideoAttachment(this.recorderMenuView.getMain());
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean hideViewInternal() {
        this.recorderMenuView.showMainMenuView();
        return true;
    }
}
