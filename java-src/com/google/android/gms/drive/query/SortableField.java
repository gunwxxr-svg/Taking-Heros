package com.google.android.gms.drive.query;

import com.google.android.gms.drive.metadata.SortableMetadataField;
import com.google.android.gms.internal.drive.zzhp;
import com.google.android.gms.internal.drive.zzic;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class SortableField {
    public static final SortableMetadataField<Date> CREATED_DATE = null;
    public static final SortableMetadataField<Date> LAST_VIEWED_BY_ME = null;
    public static final SortableMetadataField<Date> MODIFIED_BY_ME_DATE = null;
    public static final SortableMetadataField<Date> MODIFIED_DATE = null;
    public static final SortableMetadataField<Long> QUOTA_USED = null;
    public static final SortableMetadataField<Date> SHARED_WITH_ME_DATE = null;
    public static final SortableMetadataField<String> TITLE = null;
    private static final SortableMetadataField<Date> zzli = null;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/query/SortableField;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/query/SortableField;-><clinit>()V");
        safedk_SortableField_clinit_112f71abbd3764a3bbf63700604fee07();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/query/SortableField;-><clinit>()V");
    }

    static void safedk_SortableField_clinit_112f71abbd3764a3bbf63700604fee07() {
        TITLE = zzhp.zzkb;
        CREATED_DATE = zzic.zzkn;
        MODIFIED_DATE = zzic.zzkp;
        MODIFIED_BY_ME_DATE = zzic.zzkq;
        LAST_VIEWED_BY_ME = zzic.zzko;
        SHARED_WITH_ME_DATE = zzic.zzkr;
        QUOTA_USED = zzhp.zzjy;
        zzli = zzic.zzks;
    }
}
