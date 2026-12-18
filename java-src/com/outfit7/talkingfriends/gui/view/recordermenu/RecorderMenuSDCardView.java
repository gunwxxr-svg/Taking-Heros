package com.outfit7.talkingfriends.gui.view.recordermenu;

import android.app.Activity;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.util.Util;
import com.outfit7.video.publish.PublishToSDCard;

/* JADX INFO: loaded from: classes4.dex */
public class RecorderMenuSDCardView extends RecorderViewHelper {
    private Activity main;
    private RecorderMenuView recorderMenuView;

    public RecorderMenuSDCardView(RecorderMenuView recorderMenuView) {
        this.recorderMenuView = recorderMenuView;
        this.main = recorderMenuView.getMain();
        this.mainView = this.main.findViewById(R.id.recorderMenuSDCardInclude);
        this.progressIconRID = this.main.getResources().getIdentifier(this.main.getString(R.string.recorder_menu_button_icon_gallery_large_id), "drawable", this.main.getPackageName());
        Typeface semiBoldTypeface = Util.getFont(this.main.getString(R.string.info_web_screen_semi_bold_typeface), this.main.getAssets());
        if (semiBoldTypeface != null) {
            ((TextView) this.mainView.findViewById(R.id.recorderSDCardConvertingTextView)).setTypeface(semiBoldTypeface);
        }
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean showViewInternal() {
        this.mainView.setVisibility(0);
        PublishToSDCard.getInstance().saveVideoToSDCard(this.main);
        TalkingFriendsApplication.getMainActivity().checkAndOpenDialog(-26);
        this.mainView.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuSDCardView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                RecorderMenuSDCardView.this.recorderMenuView.onBackPressed();
            }
        });
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean hideViewInternal() {
        this.mainView.setVisibility(8);
        this.mainView.setOnClickListener(null);
        return true;
    }
}
