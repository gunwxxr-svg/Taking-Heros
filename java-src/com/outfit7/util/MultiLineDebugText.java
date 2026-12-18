package com.outfit7.util;

import android.graphics.Typeface;
import android.support.v4.internal.view.SupportMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.avocarrot.sdk.nativead.GridNativeAdView;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingtom.BuildConfig;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class MultiLineDebugText {
    private static MainProxy mainProxy;
    private static TextView tView;
    private static int MAX_COUNTER = 2;
    private static LinkedList<String> texts = new LinkedList<>();
    private static HashMap<String, TextView> tvMap = new HashMap<>();
    private static HashMap<String, String> msgMap = new HashMap<>();
    private static int topMargin = BuildConfig.VERSION_CODE;

    public static void showMultiLineDebugText(MainProxy mainProxy2, RelativeLayout topLevel, int maxLines) {
        if (mainProxy == null) {
            mainProxy = mainProxy2;
        }
        MAX_COUNTER = maxLines;
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, -2);
        lp.setMargins(0, GridNativeAdView.MIN_CELL_SIZE_IN_DP, 0, 0);
        tView = new TextView(mainProxy);
        tView.setLayoutParams(lp);
        tView.setTextSize(14.0f);
        tView.setTextColor(SupportMenu.CATEGORY_MASK);
        tView.setTypeface(Typeface.DEFAULT_BOLD);
        tView.setBackgroundColor(855638016);
        tView.setGravity(19);
        TextView textView = tView;
        int childCount = topLevel.getChildCount() - 1;
        if (textView != null) {
            topLevel.addView(textView, childCount);
        }
    }

    public static synchronized void setDebugText(String text) {
        if (TalkingFriendsApplication.isInDebugMode()) {
            SimpleDateFormat sdf = new SimpleDateFormat("HH-mm-ss-SSS");
            Date d = new Date(System.currentTimeMillis());
            if (texts.size() == MAX_COUNTER) {
                texts.remove(0);
            }
            texts.add(sdf.format(d) + "  " + text);
            final StringBuffer sb = new StringBuffer();
            if (tView != null) {
                for (String s : texts) {
                    sb.append(s + "\n");
                }
            }
            if (mainProxy != null) {
                mainProxy.getUiHandler().post(new Runnable() { // from class: com.outfit7.util.MultiLineDebugText.1
                    @Override // java.lang.Runnable
                    public void run() {
                        MultiLineDebugText.tView.setText(sb.toString());
                    }
                });
            }
        }
    }

    public static void showSingleLineDebugText(MainProxy mainProxy2, RelativeLayout topLevel, String id) {
        if (mainProxy == null) {
            mainProxy = mainProxy2;
        }
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, -2);
        lp.setMargins(0, topMargin, 0, 0);
        TextView tv2 = new TextView(mainProxy);
        tv2.setLayoutParams(lp);
        tv2.setTextSize(16.0f);
        tv2.setTextColor(-16777216);
        tv2.setTypeface(Typeface.DEFAULT_BOLD);
        tv2.setBackgroundColor(855638016);
        tv2.setGravity(19);
        int childCount = topLevel.getChildCount() - 1;
        if (tv2 != null) {
            topLevel.addView(tv2, childCount);
        }
        tvMap.put(id, tv2);
    }

    public static synchronized void setSingleDebugText(Object id, final String text) {
        final TextView tv2 = tvMap.get(id.toString());
        if (tv2 != null && mainProxy != null) {
            mainProxy.getUiHandler().post(new Runnable() { // from class: com.outfit7.util.MultiLineDebugText.2
                @Override // java.lang.Runnable
                public void run() {
                    tv2.setText(text);
                }
            });
            msgMap.put(id.toString(), text);
        }
    }

    public static synchronized void setSingleDebugText2(Object id, String text) {
        final TextView tv2 = tvMap.get(id);
        if (tv2 != null && mainProxy != null) {
            final String msg = msgMap.get(id) + text;
            mainProxy.getUiHandler().post(new Runnable() { // from class: com.outfit7.util.MultiLineDebugText.3
                @Override // java.lang.Runnable
                public void run() {
                    tv2.setText(msg);
                }
            });
        }
    }

    public static synchronized void setSingleTextColor(Object id, final int color) {
        final TextView tv2 = tvMap.get(id.toString());
        if (tv2 != null && mainProxy != null) {
            mainProxy.getUiHandler().post(new Runnable() { // from class: com.outfit7.util.MultiLineDebugText.4
                @Override // java.lang.Runnable
                public void run() {
                    tv2.setTextColor(color);
                }
            });
        }
    }

    public static synchronized void setSingleTextLayoutMargins(Object id, int left, int top, int right, int bottom) {
        final TextView tv2 = tvMap.get(id.toString());
        if (tv2 != null && mainProxy != null) {
            final RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, -2);
            lp.setMargins(left, top, right, bottom);
            mainProxy.getUiHandler().post(new Runnable() { // from class: com.outfit7.util.MultiLineDebugText.5
                @Override // java.lang.Runnable
                public void run() {
                    tv2.setLayoutParams(lp);
                }
            });
        }
    }
}
