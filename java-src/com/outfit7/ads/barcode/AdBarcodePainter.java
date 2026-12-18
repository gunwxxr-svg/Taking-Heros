package com.outfit7.ads.barcode;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.Util;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class AdBarcodePainter {
    private static int BIT_WIDTH_PX = 0;
    private static final int MAX_NUMBER_OF_BITS = 240;
    private static final int NUMBER_OF_BITS = 101;
    private static final String TAG = Logger.createTag(AdBarcodePainter.class);

    public static LinearLayout setupExtendedBarCode(Context context, long fingerprint, int type, int payload, long timestamp) {
        int shortestScreenLength = getShortestScreenLength((Activity) context);
        BIT_WIDTH_PX = shortestScreenLength / 240;
        Logger.debug(TAG, "screenSize = %s", (Object) Integer.valueOf(shortestScreenLength));
        Logger.debug(TAG, "bit width = %s", (Object) Integer.valueOf(BIT_WIDTH_PX));
        LinearLayout viewContainer = new LinearLayout(context);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        viewContainer.setLayoutParams(params);
        View v = new View(context);
        LinearLayout.LayoutParams params2 = new LinearLayout.LayoutParams(0, -1, 1.0f);
        v.setLayoutParams(params2);
        if (v != null) {
            viewContainer.addView(v);
        }
        LinearLayout barCode = new LinearLayout(context);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-2, -1);
        barCode.setLayoutParams(lp);
        LinearLayout barCode2 = addEmptyBits(context, barCode, 139);
        String cc = Util.getCountryCode(context);
        List<List<Boolean>> encodedDataList = AdBarcodeProcessor.getEncodedData(cc, payload, timestamp, fingerprint, type, 0);
        for (List<Boolean> data : encodedDataList) {
            barCode2 = viewFromBinary(context, data, barCode2);
        }
        LinearLayout barCode3 = addCheckBits(context, barCode2);
        if (barCode3 != null) {
            viewContainer.addView(barCode3);
        }
        return viewContainer;
    }

    private static LinearLayout addEmptyBits(Context context, LinearLayout barcodeContainer, int numberOfEmptyBits) {
        for (int i = 0; i < numberOfEmptyBits; i++) {
            View v = new View(context);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(BIT_WIDTH_PX, -1);
            v.setLayoutParams(params);
            if (v != null) {
                barcodeContainer.addView(v);
            }
            v.setBackgroundColor(-16777216);
        }
        return barcodeContainer;
    }

    private static int getShortestScreenLength(Activity activity) {
        DisplayMetrics displaymetrics = new DisplayMetrics();
        Display display = activity.getWindowManager().getDefaultDisplay();
        if (Build.VERSION.SDK_INT >= 17) {
            display.getRealMetrics(displaymetrics);
        } else {
            display.getMetrics(displaymetrics);
        }
        int w = displaymetrics.widthPixels;
        int h = displaymetrics.heightPixels;
        return w > h ? h : w;
    }

    private static LinearLayout addCheckBits(Context ctx, LinearLayout barcodeContainer) {
        for (int i = 0; i < 6; i++) {
            View v = new View(ctx);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(BIT_WIDTH_PX, -1);
            v.setLayoutParams(params);
            if (v != null) {
                barcodeContainer.addView(v);
            }
            int checkbitColor = -16777216;
            switch (i) {
                case 0:
                case 2:
                case 4:
                    checkbitColor = -16777216;
                    break;
                case 1:
                    checkbitColor = Color.parseColor("#003400");
                    break;
                case 3:
                    checkbitColor = Color.parseColor("#340000");
                    break;
                case 5:
                    checkbitColor = Color.parseColor("#000034");
                    break;
            }
            v.setBackgroundColor(checkbitColor);
        }
        return barcodeContainer;
    }

    private static LinearLayout viewFromBinary(Context ctx, List<Boolean> data, LinearLayout barcodeContainer) {
        Iterator<Boolean> it = data.iterator();
        while (it.hasNext()) {
            boolean bit = it.next().booleanValue();
            View v = new View(ctx);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(BIT_WIDTH_PX, -1);
            v.setLayoutParams(params);
            if (v != null) {
                barcodeContainer.addView(v);
            }
            v.setBackgroundColor(bit ? Color.parseColor("#000034") : -16777216);
        }
        return barcodeContainer;
    }

    public static LinearLayout setupShortBarCode(Context ctx, long fp) {
        LinearLayout linearLayout = new LinearLayout(ctx);
        int n = 0;
        BitSet bits = new BitSet();
        while (fp != 0) {
            if (fp % 2 == 1) {
                bits.set(n);
            }
            fp /= 2;
            n++;
        }
        for (int i = bits.length() - 1; i >= 0; i--) {
            FrameLayout fl = new FrameLayout(ctx);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, -1);
            params.setMargins(1, 0, 1, 0);
            params.weight = 1.0f;
            fl.setLayoutParams(params);
            fl.setBackgroundColor(-1);
            fl.setPadding(1, 0, 1, 0);
            if (fl != null) {
                linearLayout.addView(fl);
            }
            View v = new View(ctx);
            v.setBackgroundColor(bits.get(i) ? -16777216 : -1);
            if (v != null) {
                fl.addView(v);
            }
        }
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(bits.length() * 8, -1);
        lp.addRule(11);
        linearLayout.setLayoutParams(lp);
        return linearLayout;
    }
}
