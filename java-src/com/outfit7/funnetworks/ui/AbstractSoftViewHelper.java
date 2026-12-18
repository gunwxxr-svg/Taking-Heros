package com.outfit7.funnetworks.ui;

import android.app.Dialog;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractSoftViewHelper implements SoftViewHelper {
    private Dialog dialog;
    private boolean shown = false;

    protected abstract boolean canShowInternal();

    protected abstract void cancelInternal();

    protected abstract void hideInternal();

    protected abstract boolean onBackPressedInternal();

    protected abstract void showInternal();

    @Override // com.outfit7.funnetworks.ui.SoftViewHelper
    public boolean canShow() {
        if (this.shown) {
            return false;
        }
        return canShowInternal();
    }

    @Override // com.outfit7.funnetworks.ui.SoftViewHelper
    public void show() {
        if (!this.shown) {
            showInternal();
            this.shown = true;
        }
    }

    @Override // com.outfit7.funnetworks.ui.SoftViewHelper
    public void hide() {
        if (this.shown) {
            hideInternal();
            this.shown = false;
        }
    }

    @Override // com.outfit7.funnetworks.ui.SoftViewHelper
    public void cancel() {
        if (this.shown) {
            cancelInternal();
        }
    }

    @Override // com.outfit7.funnetworks.ui.SoftViewHelper
    public boolean onBackPressed() {
        if (this.shown) {
            return onBackPressedInternal();
        }
        return false;
    }

    @Override // com.outfit7.funnetworks.ui.SoftViewHelper
    public boolean isShown() {
        return this.shown;
    }

    @Deprecated
    protected void logEvent(String eventID, Object... args) {
    }

    @Override // com.outfit7.funnetworks.ui.SoftViewHelper
    public void setDialog(Dialog d) {
        this.dialog = d;
    }

    @Override // com.outfit7.funnetworks.ui.SoftViewHelper
    public Dialog getDialog() {
        return this.dialog;
    }
}
