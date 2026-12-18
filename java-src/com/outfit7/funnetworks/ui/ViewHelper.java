package com.outfit7.funnetworks.ui;

import android.view.View;
import android.widget.ImageView;
import com.outfit7.funnetworks.util.UnscaledBitmapLoader;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewHelper {
    private int backgroundImageDrawableRID;
    private ImageView backgroundImageView;
    protected View mainView;
    protected boolean initViewOnFirstShow = false;
    protected boolean viewInitialised = false;
    private boolean isShown = false;

    protected abstract boolean hideViewInternal();

    protected abstract boolean showViewInternal();

    public boolean showView() {
        if (!this.isShown) {
            if (this.initViewOnFirstShow && !this.viewInitialised) {
                initViewInternal();
                this.viewInitialised = true;
            }
            if (showViewInternal()) {
                if (this.backgroundImageView != null) {
                    this.backgroundImageView.setImageBitmap(UnscaledBitmapLoader.decodeResource(this.mainView.getResources(), this.backgroundImageDrawableRID));
                }
                this.isShown = true;
            }
        }
        return this.isShown;
    }

    public boolean hideView() {
        if (this.isShown && hideViewInternal()) {
            if (this.backgroundImageView != null) {
                this.backgroundImageView.setImageDrawable(null);
            }
            this.isShown = false;
        }
        return this.isShown;
    }

    public void setLoadUnloadBackgroundView(ImageView backgroundImageView, int backgroundImageDrawableRID) {
        this.backgroundImageView = backgroundImageView;
        this.backgroundImageDrawableRID = backgroundImageDrawableRID;
    }

    @Deprecated
    public void logEvent(String eventID, Object... args) {
    }

    protected void initViewInternal() {
    }

    public boolean isShown() {
        return this.isShown;
    }

    public View getMainView() {
        return this.mainView;
    }
}
