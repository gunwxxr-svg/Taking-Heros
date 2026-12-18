package iqzone;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;

/* JADX INFO: compiled from: ProgressInflater.java */
/* JADX INFO: loaded from: classes3.dex */
public class ez {
    private final Context a;

    public ez(Context context) {
        this.a = context;
    }

    public View a() {
        RelativeLayout top = new RelativeLayout(this.a);
        top.setId(ey.a);
        RelativeLayout.LayoutParams topParams = new RelativeLayout.LayoutParams(-1, -1);
        top.setLayoutParams(topParams);
        top.setBackgroundColor(-16777216);
        ProgressBar waiting = new ProgressBar(this.a);
        waiting.setId(ey.q);
        RelativeLayout.LayoutParams waitingParams = new RelativeLayout.LayoutParams(-2, -2);
        waitingParams.addRule(13);
        waiting.setClickable(false);
        waiting.setFocusable(false);
        waiting.setFocusableInTouchMode(false);
        if (waiting != null) {
            top.addView(waiting, waitingParams);
        }
        return top;
    }
}
