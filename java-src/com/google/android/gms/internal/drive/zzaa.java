package com.google.android.gms.internal.drive;

import com.google.android.gms.drive.Metadata;
import com.google.android.gms.drive.metadata.MetadataField;
import com.google.android.gms.drive.metadata.internal.MetadataBundle;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaa extends Metadata {
    private final MetadataBundle zzdr;

    public zzaa(MetadataBundle metadataBundle) {
        this.zzdr = metadataBundle;
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final /* synthetic */ Metadata freeze() {
        return new zzaa(this.zzdr.zzax());
    }

    @Override // com.google.android.gms.common.data.Freezable
    public final boolean isDataValid() {
        return this.zzdr != null;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzdr);
        return new StringBuilder(String.valueOf(strValueOf).length() + 17).append("Metadata [mImpl=").append(strValueOf).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }

    @Override // com.google.android.gms.drive.Metadata
    public final <T> T zza(MetadataField<T> metadataField) {
        return (T) this.zzdr.zza(metadataField);
    }
}
