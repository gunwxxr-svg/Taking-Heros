package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzs implements Parcelable.Creator<zzr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr[] newArray(int i) {
        return new zzr[i];
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        String strCreateString = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        zzt zztVar = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 1:
                    i = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(1);
                    break;
                case 2:
                    zzt zztVar2 = (zzt) SafeParcelReader.createParcelable(parcel, header, zzt.CREATOR);
                    hashSet.add(2);
                    zztVar = zztVar2;
                    break;
                case 3:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(3);
                    break;
                case 4:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(4);
                    break;
                case 5:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    hashSet.add(5);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        if (parcel.dataPosition() != iValidateObjectHeader) {
            throw new SafeParcelReader.ParseException(new StringBuilder(37).append("Overread allowed size end=").append(iValidateObjectHeader).toString(), parcel);
        }
        return new zzr(hashSet, i, zztVar, strCreateString3, strCreateString2, strCreateString);
    }
}
