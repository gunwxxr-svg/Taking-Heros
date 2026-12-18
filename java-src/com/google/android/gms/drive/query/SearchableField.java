package com.google.android.gms.drive.query;

import com.google.android.gms.drive.DriveId;
import com.google.android.gms.drive.metadata.SearchableCollectionMetadataField;
import com.google.android.gms.drive.metadata.SearchableMetadataField;
import com.google.android.gms.drive.metadata.SearchableOrderedMetadataField;
import com.google.android.gms.drive.metadata.internal.AppVisibleCustomProperties;
import com.google.android.gms.internal.drive.zzhp;
import com.google.android.gms.internal.drive.zzic;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.utils.Logger;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class SearchableField {
    public static final SearchableMetadataField<Boolean> IS_PINNED = null;
    public static final SearchableOrderedMetadataField<Date> LAST_VIEWED_BY_ME = null;
    public static final SearchableMetadataField<String> MIME_TYPE = null;
    public static final SearchableOrderedMetadataField<Date> MODIFIED_DATE = null;
    public static final SearchableCollectionMetadataField<DriveId> PARENTS = null;
    public static final SearchableMetadataField<Boolean> STARRED = null;
    public static final SearchableMetadataField<String> TITLE = null;
    public static final SearchableMetadataField<Boolean> TRASHED = null;
    public static final SearchableOrderedMetadataField<Date> zzle = null;
    public static final SearchableMetadataField<AppVisibleCustomProperties> zzlf = null;

    static {
        Logger.d("GoogleDrive|SafeDK: Execution> Lcom/google/android/gms/drive/query/SearchableField;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.google.android.gms.drive", "Lcom/google/android/gms/drive/query/SearchableField;-><clinit>()V");
        safedk_SearchableField_clinit_94aea7f45fa5adb634c238ed4208d53d();
        startTimeStats.stopMeasure("Lcom/google/android/gms/drive/query/SearchableField;-><clinit>()V");
    }

    static void safedk_SearchableField_clinit_94aea7f45fa5adb634c238ed4208d53d() {
        TITLE = zzhp.zzkb;
        MIME_TYPE = zzhp.zzjs;
        TRASHED = zzhp.zzkc;
        PARENTS = zzhp.zzjx;
        zzle = zzic.zzkr;
        STARRED = zzhp.zzjz;
        MODIFIED_DATE = zzic.zzkp;
        LAST_VIEWED_BY_ME = zzic.zzko;
        IS_PINNED = zzhp.zzjk;
        zzlf = zzhp.zzix;
    }
}
