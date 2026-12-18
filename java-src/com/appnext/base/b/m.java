package com.appnext.base.b;

import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public static Date d(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar.getTime();
    }
}
