package com.outfit7.promo.news;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.outfit7.funnetworks.ui.AbstractSoftViewHelper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ManualNewsSoftViewHelper extends AbstractSoftViewHelper {
    private int includeID;
    protected Activity main;
    protected boolean nonClassicEnabled;
    protected String placementId;

    public abstract void hideImpl();

    public ManualNewsSoftViewHelper(Activity main, int includeID) {
        this.main = main;
        this.includeID = includeID;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void showInternal() {
        ViewGroup gridTopLevel = (ViewGroup) this.main.findViewById(this.includeID);
        if (gridTopLevel != null) {
            gridTopLevel.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.promo.news.ManualNewsSoftViewHelper.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    return true;
                }
            });
            gridTopLevel.setVisibility(0);
        }
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void hideInternal() {
        ViewGroup gridTopLevel = (ViewGroup) this.main.findViewById(this.includeID);
        if (gridTopLevel != null) {
            gridTopLevel.setVisibility(8);
            this.nonClassicEnabled = false;
        }
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean canShowInternal() {
        return true;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void cancelInternal() {
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean onBackPressedInternal() {
        hideImpl();
        return true;
    }

    public void showNonClassic(String placement) {
        this.nonClassicEnabled = true;
        this.placementId = placement;
        show();
    }
}
