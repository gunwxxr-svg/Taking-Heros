package com.outfit7.talkingfriends.gui.view.recordermenu;

import android.app.Activity;
import android.graphics.Typeface;
import android.widget.ImageView;
import android.widget.TextView;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.gui.O7ProgressBar;
import com.outfit7.util.Util;

/* JADX INFO: loaded from: classes2.dex */
public class RecorderMenuProgressView extends RecorderViewHelper {
    private TextView convertText;
    private double currentProgress;
    private Activity main;
    private O7ProgressBar progressBar;
    private ImageView progressIcon;
    private double progressMax;
    private TextView title;

    public RecorderMenuProgressView(RecorderMenuView recorderMenuView) {
        this.main = recorderMenuView.getMain();
        this.mainView = this.main.findViewById(R.id.recorderMenuProgressInclude);
        this.title = (TextView) this.mainView.findViewById(R.id.recorderMenuProgressTitleTextView);
        this.convertText = (TextView) this.mainView.findViewById(R.id.o7ProgressBarText);
        this.progressBar = (O7ProgressBar) this.mainView.findViewById(R.id.recorderMenuProgressProgressBar);
        this.progressBar.init(this.main.getResources(), R.drawable.progress_bar1_layer1, R.drawable.progress_bar1_layer2, R.drawable.progress_bar1_mask);
        this.progressIcon = (ImageView) this.mainView.findViewById(R.id.recorderMenuProgressIcon);
    }

    private void initView() {
        this.progressBar.setPercentage(0.0d);
        Typeface semiBoldTypeface = Util.getFont(this.main.getString(R.string.info_web_screen_semi_bold_typeface), this.main.getAssets());
        if (semiBoldTypeface != null) {
            this.title.setTypeface(semiBoldTypeface);
            this.convertText.setTypeface(semiBoldTypeface);
        }
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean showViewInternal() {
        initView();
        this.mainView.setVisibility(0);
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.ViewHelper
    protected boolean hideViewInternal() {
        this.mainView.setVisibility(8);
        return true;
    }

    public void setProgress(double progress) {
        if (this.progressMax > 0.0d) {
            this.currentProgress = (progress / this.progressMax) * 100.0d;
        } else {
            this.currentProgress = progress;
        }
        this.progressBar.setPercentage(this.currentProgress);
    }

    public void setProgressText(String text) {
        this.progressBar.setProgressText(text);
    }

    public void setProgressText(int rID) {
        this.progressBar.setProgressText(rID);
    }

    public void setProgressIcon(int rID) {
        this.progressIcon.setImageResource(rID);
    }

    public double getProgressMax() {
        return this.progressMax;
    }

    public void setTitleText(int rID) {
        this.title.setText(this.main.getString(rID).toUpperCase());
    }

    public void setTitleText(String titleText) {
        this.title.setText(titleText);
    }

    public void setProgressMax(double progressMax) {
        this.progressMax = progressMax;
    }

    public double getCurrentProgress() {
        return this.currentProgress;
    }

    public ImageView getProgressIcon() {
        return this.progressIcon;
    }
}
