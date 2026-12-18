package com.outfit7.util;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.support.v4.internal.view.SupportMenu;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.outfit7.talkingfriends.MainProxy;
import com.safedk.android.utils.Logger;
import com.smaato.soma.bannerutilities.constant.Values;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
public class LocalizationDebugView {
    private static MainProxy mainProxy;

    /* JADX INFO: renamed from: tv, reason: collision with root package name */
    private static TextView f2670tv;
    private static int MAX_COUNTER = 2;
    public static String LOCALIZATION_KEY = "localizationTestStringKey";
    private static LinkedList<String> texts = new LinkedList<>();
    private static String[] locales = {Values.LANGUAGE, "ar", "de", "es", "fr", "it", "ja", "ko", "pt", "ru", "zh"};

    public static void showMultiLineDebugText(final MainProxy mainProxy2, RelativeLayout relativeLayout, final Intent starterIntent) {
        mainProxy = mainProxy2;
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, -1);
        lp.setMargins(0, GridNativeAdView.MIN_CELL_SIZE_IN_DP, 0, 0);
        LinearLayout linLayout = new LinearLayout(mainProxy2);
        linLayout.setLayoutParams(lp);
        linLayout.setOrientation(1);
        linLayout.setHorizontalGravity(5);
        LinearLayout.LayoutParams linLayParmas = new LinearLayout.LayoutParams(-2, -2);
        for (int i = 0; i < locales.length; i++) {
            final String locale = locales[i];
            TextView tv2 = new TextView(mainProxy2);
            tv2.setLayoutParams(linLayParmas);
            tv2.setTextSize(20.0f);
            if (i % 2 == 0) {
                tv2.setTextColor(SupportMenu.CATEGORY_MASK);
            } else {
                tv2.setTextColor(-16776961);
            }
            tv2.setTypeface(Typeface.DEFAULT_BOLD);
            tv2.setBackgroundColor(855638016);
            tv2.setGravity(19);
            tv2.setText(locale);
            tv2.setHeight(50);
            tv2.setOnClickListener(new View.OnClickListener() { // from class: com.outfit7.util.LocalizationDebugView.1
                public static void safedk_MainProxy_startActivity_9237e080b8d19a8b8bcd302d3a2d5c35(MainProxy p0, Intent p1) {
                    Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingfriends/MainProxy;->startActivity(Landroid/content/Intent;)V");
                    if (p1 == null) {
                        return;
                    }
                    p0.startActivity(p1);
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    SharedPreferences settings = mainProxy2.getSharedPreferences(mainProxy2.getPreferencesName(), 0);
                    settings.edit().putString(LocalizationDebugView.LOCALIZATION_KEY, locale).apply();
                    safedk_MainProxy_startActivity_9237e080b8d19a8b8bcd302d3a2d5c35(mainProxy2, starterIntent);
                    mainProxy2.finish();
                }
            });
            if (tv2 != null) {
                linLayout.addView(tv2);
            }
        }
        int childCount = relativeLayout.getChildCount() - 1;
        if (linLayout != null) {
            relativeLayout.addView(linLayout, childCount);
        }
    }
}
