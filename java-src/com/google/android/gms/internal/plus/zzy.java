package com.google.android.gms.internal.plus;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzy implements Parcelable.Creator<zzr.zzd> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr.zzd createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        String strCreateString = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        String strCreateString4 = null;
        String strCreateString5 = null;
        String strCreateString6 = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 1:
                    i = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(1);
                    break;
                case 2:
                    strCreateString6 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(2);
                    break;
                case 3:
                    strCreateString5 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(3);
                    break;
                case 4:
                    strCreateString4 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(4);
                    break;
                case 5:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(5);
                    break;
                case 6:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(6);
                    break;
                case 7:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    hashSet.add(7);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        if (parcel.dataPosition() != iValidateObjectHeader) {
            throw new SafeParcelReader.ParseException(new StringBuilder(37).append("Overread allowed size end=").append(iValidateObjectHeader).toString(), parcel);
        }
        return new zzr.zzd(hashSet, i, strCreateString6, strCreateString5, strCreateString4, strCreateString3, strCreateString2, strCreateString);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr.zzd[] newArray(int i) {
        return new zzr.zzd[i];
    }
}
