package com.outfit7.talkingfriends.gui.view.sharinglist;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.outfit7.talkingfriends.R;

/* JADX INFO: loaded from: classes3.dex */
public class SharingListStatusView extends RelativeLayout {
    private TextView sharingListStatusInviteButton;
    private LinearLayout sharingListStatusInviteLayout;
    private ImageView statusIcon;
    private ProgressBar statusProgressBar;
    private TextView statusText;

    public SharingListStatusView(Context context) {
        super(context);
    }

    public SharingListStatusView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public SharingListStatusView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        init();
    }

    private void init() {
        this.statusIcon = (ImageView) findViewById(R.id.sharingListStatusIcon);
        this.statusText = (TextView) findViewById(R.id.sharingListStatusText);
        this.statusProgressBar = (ProgressBar) findViewById(R.id.sharingListStatusIndeterminateProgressBar);
        this.sharingListStatusInviteLayout = (LinearLayout) findViewById(R.id.sharingListStatusInvite);
        this.sharingListStatusInviteButton = (TextView) findViewById(R.id.sharingListStatusInviteButton);
        showIndeterminateProgressBar(false);
    }

    public void destroyView() {
        hideView();
        this.statusIcon.setImageDrawable(null);
        this.statusIcon = null;
        this.statusText = null;
        this.statusProgressBar = null;
    }

    public void showView() {
        setVisibility(0);
    }

    public void hideView() {
        setVisibility(8);
    }

    public void showIndeterminateProgressBar(boolean show) {
        if (show) {
            this.statusProgressBar.setVisibility(0);
        } else {
            this.statusProgressBar.setVisibility(8);
        }
    }

    public void showSharingListStatusInviteLayout(boolean show) {
        if (show) {
            this.sharingListStatusInviteLayout.setVisibility(0);
        } else {
            this.sharingListStatusInviteLayout.setVisibility(8);
        }
    }

    public void setStatusText(String text) {
        this.statusText.setText(text);
    }

    public void setStatusText(int stringRID) {
        this.statusText.setText(stringRID);
    }

    public ImageView getStatusIcon() {
        return this.statusIcon;
    }

    public void setStatusIcon(int statusIconRID) {
        this.statusIcon.setImageResource(statusIconRID);
    }

    public void setStatusIcon(Bitmap statusIconBitmap) {
        this.statusIcon.setImageBitmap(statusIconBitmap);
    }

    public void setStatusIcon(Drawable statusIconDrawable) {
        this.statusIcon.setImageDrawable(statusIconDrawable);
    }

    public TextView getStatusText() {
        return this.statusText;
    }

    public void setSharingListStatusInviteButtonText(String text) {
        this.sharingListStatusInviteButton.setText(text);
    }

    public LinearLayout getSharingListStatusInviteLayout() {
        return this.sharingListStatusInviteLayout;
    }
}
