package com.google.android.gms.internal.plus;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzz implements Parcelable.Creator<zzr.zze> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr.zze createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        String strCreateString = null;
        String strCreateString2 = null;
        boolean z = false;
        String strCreateString3 = null;
        String strCreateString4 = null;
        String strCreateString5 = null;
        String strCreateString6 = null;
        String strCreateString7 = null;
        int i2 = 0;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 1:
                    i2 = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(1);
                    break;
                case 2:
                    strCreateString7 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(2);
                    break;
                case 3:
                    strCreateString6 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(3);
                    break;
                case 4:
                    strCreateString5 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(4);
                    break;
                case 5:
                    strCreateString4 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(5);
                    break;
                case 6:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(6);
                    break;
                case 7:
                    z = SafeParcelReader.readBoolean(parcel, header);
                    hashSet.add(7);
                    break;
                case 8:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(8);
                    break;
                case 9:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    hashSet.add(9);
                    break;
                case 10:
                    i = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(10);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        if (parcel.dataPosition() != iValidateObjectHeader) {
            throw new SafeParcelReader.ParseException(new StringBuilder(37).append("Overread allowed size end=").append(iValidateObjectHeader).toString(), parcel);
        }
        return new zzr.zze(hashSet, i2, strCreateString7, strCreateString6, strCreateString5, strCreateString4, strCreateString3, z, strCreateString2, strCreateString, i);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr.zze[] newArray(int i) {
        return new zzr.zze[i];
    }
}
