package com.outfit7.ads.barcode;

import com.outfit7.funnetworks.util.Logger;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes3.dex */
public class FingerprintPayload {
    public static final String TAG = Logger.createTag(FingerprintPayload.class);
    public int payload;
    public long timestamp;

    public FingerprintPayload() {
        TimeZone timeZone = TimeZone.getTimeZone("UTC");
        Calendar cal = Calendar.getInstance(timeZone);
        cal.set(cal.get(1), 0, 1);
        cal.set(11, 0);
        cal.set(12, 0);
        cal.set(13, 0);
        cal.set(14, 0);
        Calendar cld = Calendar.getInstance(timeZone);
        long currentTime = cld.getTimeInMillis();
        Logger.debug(TAG, "CurrentTime = %s", (Object) Long.valueOf(currentTime));
        this.timestamp = currentTime - cal.getTimeInMillis();
        Logger.debug(TAG, "TimeSince January 1. currentYear  = %s", (Object) Long.valueOf(this.timestamp));
        this.payload = (int) Math.floor(Math.random() * 65536.0d);
        Logger.debug(TAG, "Payload = %s", (Object) Integer.valueOf(this.payload));
    }
}
