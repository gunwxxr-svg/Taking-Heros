package com.outfit7.funnetworks.util;

import android.content.Context;
import android.os.Build;
import android.util.Base64;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.util.Random;

/* JADX INFO: loaded from: classes3.dex */
public class UserIdConverter {
    private static int[] uidInsertPositions = {2, 3, 5, 7, 11, 14, 17, 19, 23, 29, 31};
    private static int[] uidXor = {212, 162, 187, 147, 207, 241, 106, 94, 64, 144, 173, 247, 86, 209, 214, 248, 20, 216, 66, 37, 126, 159, 1, 200, 103, 198, 148, 149, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 210, 137, 7, 48, 22, 128, 96, 142, 14, 97, 110, 182, 179, 226, 246, 253, 247, 48, 180, 65, 237, 148, 137, 140, 35, 0, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 171, 178, 35, 228};

    public static String udidToUid(String udid, Context c) {
        Random random;
        StringBuilder sb = new StringBuilder(udid);
        int targetSdkVersion = 0;
        try {
            targetSdkVersion = c.getPackageManager().getApplicationInfo(c.getPackageName(), 0).targetSdkVersion;
        } catch (Exception e) {
        }
        if (Build.VERSION.SDK_INT < 26 && (!Util.hasReadPhoneStatePermission(c) || (targetSdkVersion >= 23 && Build.VERSION.SDK_INT >= 23))) {
            try {
                String seed = Util.obtainMarshmallowUDID(c).substring(0, 8);
                random = new Random(Long.parseLong(seed, 16));
            } catch (Exception e2) {
                e2.printStackTrace();
                random = new Random(12345678L);
            }
        } else {
            random = new Random();
        }
        for (int i = uidInsertPositions.length - 1; i >= 0; i--) {
            char randomChar = (char) (random.nextInt(94) + 33);
            if (uidInsertPositions[i] <= sb.length()) {
                sb.insert(uidInsertPositions[i], randomChar);
            }
        }
        try {
            byte[] data = sb.toString().getBytes("ISO-8859-1");
            for (int i2 = 0; i2 < data.length / 2; i2++) {
                byte tmp = data[i2];
                data[i2] = data[(data.length - i2) - 1];
                data[(data.length - i2) - 1] = tmp;
            }
            for (int i3 = 0; i3 < data.length && i3 < uidXor.length; i3++) {
                data[i3] = (byte) (data[i3] ^ uidXor[i3]);
            }
            String uid = Base64.encodeToString(data, 11);
            Logger.debug("==UID==", "Encoded value: %s -> %s", udid, uid);
            return uid;
        } catch (Exception e3) {
            Logger.debug("==UID==", "Encoding value failed: %s", udid, e3);
            return udid;
        }
    }
}
