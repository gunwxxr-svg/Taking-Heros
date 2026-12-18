package com.applovin.impl.adview;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
class aw implements View.OnClickListener {
    final /* synthetic */ ar a;

    aw(ar arVar) {
        this.a = arVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.a.h.isClickable()) {
            this.a.h.performClick();
        }
    }
}
