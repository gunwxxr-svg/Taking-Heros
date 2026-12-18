package com.google.android.gms.internal.plus;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class zzs implements Parcelable.Creator<zzr> {
    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        HashSet hashSet = new HashSet();
        int i = 0;
        String strCreateString = null;
        zzr.zza zzaVar = null;
        String strCreateString2 = null;
        String strCreateString3 = null;
        int i2 = 0;
        zzr.zzb zzbVar = null;
        String strCreateString4 = null;
        String strCreateString5 = null;
        int i3 = 0;
        String strCreateString6 = null;
        zzr.zzc zzcVar = null;
        boolean z = false;
        String strCreateString7 = null;
        zzr.zzd zzdVar = null;
        String strCreateString8 = null;
        int i4 = 0;
        ArrayList arrayListCreateTypedList = null;
        ArrayList arrayListCreateTypedList2 = null;
        int i5 = 0;
        int i6 = 0;
        String strCreateString9 = null;
        String strCreateString10 = null;
        ArrayList arrayListCreateTypedList3 = null;
        boolean z2 = false;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 1:
                    i = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(1);
                    break;
                case 2:
                    strCreateString = SafeParcelReader.createString(parcel, header);
                    hashSet.add(2);
                    break;
                case 3:
                    zzr.zza zzaVar2 = (zzr.zza) SafeParcelReader.createParcelable(parcel, header, zzr.zza.CREATOR);
                    hashSet.add(3);
                    zzaVar = zzaVar2;
                    break;
                case 4:
                    strCreateString2 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(4);
                    break;
                case 5:
                    strCreateString3 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(5);
                    break;
                case 6:
                    i2 = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(6);
                    break;
                case 7:
                    zzr.zzb zzbVar2 = (zzr.zzb) SafeParcelReader.createParcelable(parcel, header, zzr.zzb.CREATOR);
                    hashSet.add(7);
                    zzbVar = zzbVar2;
                    break;
                case 8:
                    strCreateString4 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(8);
                    break;
                case 9:
                    strCreateString5 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(9);
                    break;
                case 10:
                case 11:
                case 13:
                case 17:
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
                case 12:
                    i3 = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(12);
                    break;
                case 14:
                    strCreateString6 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(14);
                    break;
                case 15:
                    zzr.zzc zzcVar2 = (zzr.zzc) SafeParcelReader.createParcelable(parcel, header, zzr.zzc.CREATOR);
                    hashSet.add(15);
                    zzcVar = zzcVar2;
                    break;
                case 16:
                    z = SafeParcelReader.readBoolean(parcel, header);
                    hashSet.add(16);
                    break;
                case 18:
                    strCreateString7 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(18);
                    break;
                case 19:
                    zzr.zzd zzdVar2 = (zzr.zzd) SafeParcelReader.createParcelable(parcel, header, zzr.zzd.CREATOR);
                    hashSet.add(19);
                    zzdVar = zzdVar2;
                    break;
                case 20:
                    strCreateString8 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(20);
                    break;
                case 21:
                    i4 = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(21);
                    break;
                case 22:
                    arrayListCreateTypedList = SafeParcelReader.createTypedList(parcel, header, zzr.zze.CREATOR);
                    hashSet.add(22);
                    break;
                case 23:
                    arrayListCreateTypedList2 = SafeParcelReader.createTypedList(parcel, header, zzr.zzf.CREATOR);
                    hashSet.add(23);
                    break;
                case 24:
                    i5 = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(24);
                    break;
                case 25:
                    i6 = SafeParcelReader.readInt(parcel, header);
                    hashSet.add(25);
                    break;
                case 26:
                    strCreateString9 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(26);
                    break;
                case 27:
                    strCreateString10 = SafeParcelReader.createString(parcel, header);
                    hashSet.add(27);
                    break;
                case 28:
                    arrayListCreateTypedList3 = SafeParcelReader.createTypedList(parcel, header, zzr.zzg.CREATOR);
                    hashSet.add(28);
                    break;
                case 29:
                    z2 = SafeParcelReader.readBoolean(parcel, header);
                    hashSet.add(29);
                    break;
            }
        }
        if (parcel.dataPosition() != iValidateObjectHeader) {
            throw new SafeParcelReader.ParseException(new StringBuilder(37).append("Overread allowed size end=").append(iValidateObjectHeader).toString(), parcel);
        }
        return new zzr(hashSet, i, strCreateString, zzaVar, strCreateString2, strCreateString3, i2, zzbVar, strCreateString4, strCreateString5, i3, strCreateString6, zzcVar, z, strCreateString7, zzdVar, strCreateString8, i4, arrayListCreateTypedList, arrayListCreateTypedList2, i5, i6, strCreateString9, strCreateString10, arrayListCreateTypedList3, z2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzr[] newArray(int i) {
        return new zzr[i];
    }
}
