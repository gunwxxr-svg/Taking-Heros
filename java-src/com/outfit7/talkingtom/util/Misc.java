package com.outfit7.talkingtom.util;

import android.app.Activity;
import com.outfit7.talkingtom.TalkingTomApplication;

/* JADX INFO: loaded from: classes2.dex */
public class Misc {
    public static final String TAG = Misc.class.getName();

    public void onCreate(Activity activity) {
        TalkingTomApplication.getSettings().onCreate(activity);
    }

    public void onDestroy() {
        TalkingTomApplication.getSettings().onDestroy();
    }
}
