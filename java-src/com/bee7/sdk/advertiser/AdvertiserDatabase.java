package com.bee7.sdk.advertiser;

import android.content.Context;
import com.bee7.sdk.common.AbstractDatabase;

/* JADX INFO: loaded from: classes4.dex */
final class AdvertiserDatabase extends AbstractDatabase {
    private static final String DATABASE_NAME = "advertiser.db";
    private static final int DATABASE_VERSION = 6;
    private static final String HASH_SUFFIX = "hDCEzXRAnwGT7EG6hkWT";

    public AdvertiserDatabase(Context context, String hashPrefix) {
        super(context, DATABASE_NAME, 6, hashPrefix + HASH_SUFFIX);
    }
}
