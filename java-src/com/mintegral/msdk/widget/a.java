package com.mintegral.msdk.widget;

import android.view.View;
import java.util.Calendar;

/* JADX INFO: compiled from: MIntegralNoDoubleClick.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements View.OnClickListener {
    private long a = 0;

    protected abstract void a();

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        if (timeInMillis - this.a > 2000) {
            this.a = timeInMillis;
            a();
        }
    }
}
