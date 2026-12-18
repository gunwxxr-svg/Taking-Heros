package com.outfit7.ads.barcode;

import android.text.TextUtils;
import com.outfit7.funnetworks.util.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class AdBarcodeProcessor {
    private static final int BARCODE_VERSION = 2;
    private static final String TAG = Logger.createTag(AdBarcodeProcessor.class);
    private static final int[] FIELD_VALUES = {16, 5, 5, 36, 10, 6, 4, 8, 5};
    private static String logText = "";

    public static String getLogText() {
        return logText;
    }

    public static List<List<Boolean>> getEncodedData(String countrycode, long payload, long timestamp, long fingerprint, int adType, int platform) {
        logText = "";
        List<List<Boolean>> encodedDataList = new ArrayList<>();
        logText += TAG + "  adPayload = " + payload + "\n";
        encodedDataList.add(longToBinary(payload, FIELD_VALUES[0]));
        if (!TextUtils.isEmpty(countrycode)) {
            String countrycode2 = countrycode.toUpperCase();
            logText += TAG + "  countrycode = " + countrycode2 + "\n";
            int ccFirstChar = Integer.valueOf(countrycode2.charAt(0)).intValue() - 65;
            encodedDataList.add(longToBinary(ccFirstChar, FIELD_VALUES[1]));
            int ccSecondChar = Integer.valueOf(countrycode2.charAt(1)).intValue() - 65;
            encodedDataList.add(longToBinary(ccSecondChar, FIELD_VALUES[2]));
        } else {
            logText += TAG + " countrycode = undefined\n";
            Integer num = 88;
            encodedDataList.add(longToBinary(num.intValue() - 65, FIELD_VALUES[1]));
            Integer num2 = 88;
            encodedDataList.add(longToBinary(num2.intValue() - 65, FIELD_VALUES[2]));
        }
        logText += TAG + "  timestamp = " + timestamp + "\n";
        encodedDataList.add(longToBinary(timestamp, FIELD_VALUES[3]));
        logText += TAG + "  fingerprint = " + fingerprint + "\n";
        encodedDataList.add(longToBinary(fingerprint, FIELD_VALUES[4]));
        logText += TAG + "  adType = " + adType + "\n";
        encodedDataList.add(longToBinary(adType, FIELD_VALUES[5]));
        logText += TAG + "  platform = " + platform + "\n";
        encodedDataList.add(longToBinary(platform, FIELD_VALUES[6]));
        logText += TAG + "  store = \n";
        encodedDataList.add(longToBinary(0L, FIELD_VALUES[7]));
        logText += TAG + "  barcodeVersion = 2\n";
        encodedDataList.add(longToBinary(2L, FIELD_VALUES[8]));
        return encodedDataList;
    }

    private static List<Boolean> longToBinary(long n, int maxBits) {
        logText += TAG + "  longToBinary maxBits = " + maxBits + " n = " + n + "\n";
        List<Boolean> list = new ArrayList<>();
        for (long i = n; i > 0; i /= 2) {
            list.add(0, Boolean.valueOf(i % 2 == 1));
        }
        for (int a = list.size(); a < maxBits; a++) {
            list.add(0, false);
        }
        Iterator<Boolean> it = list.iterator();
        while (it.hasNext()) {
            boolean bool = it.next().booleanValue();
            logText += (bool ? "1" : "0");
        }
        logText += "\n";
        return list;
    }
}
