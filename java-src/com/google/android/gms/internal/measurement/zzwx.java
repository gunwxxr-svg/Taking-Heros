package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
final class zzwx<T> implements zzxj<T> {
    private static final int[] zzcax = new int[0];
    private static final Unsafe zzcay = zzyh.zzyk();
    private final int[] zzcaz;
    private final Object[] zzcba;
    private final int zzcbb;
    private final int zzcbc;
    private final zzwt zzcbd;
    private final boolean zzcbe;
    private final boolean zzcbf;
    private final boolean zzcbg;
    private final boolean zzcbh;
    private final int[] zzcbi;
    private final int zzcbj;
    private final int zzcbk;
    private final zzxa zzcbl;
    private final zzwd zzcbm;
    private final zzyb<?, ?> zzcbn;
    private final zzva<?> zzcbo;
    private final zzwo zzcbp;

    private zzwx(int[] iArr, Object[] objArr, int i, int i2, zzwt zzwtVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, zzxa zzxaVar, zzwd zzwdVar, zzyb<?, ?> zzybVar, zzva<?> zzvaVar, zzwo zzwoVar) {
        this.zzcaz = iArr;
        this.zzcba = objArr;
        this.zzcbb = i;
        this.zzcbc = i2;
        this.zzcbf = zzwtVar instanceof zzvm;
        this.zzcbg = z;
        this.zzcbe = zzvaVar != null && zzvaVar.zze(zzwtVar);
        this.zzcbh = false;
        this.zzcbi = iArr2;
        this.zzcbj = i3;
        this.zzcbk = i4;
        this.zzcbl = zzxaVar;
        this.zzcbm = zzwdVar;
        this.zzcbn = zzybVar;
        this.zzcbo = zzvaVar;
        this.zzcbd = zzwtVar;
        this.zzcbp = zzwoVar;
    }

    /* JADX WARN: Code duplicated, block: B:191:0x0515  */
    static <T> zzwx<T> zza(Class<T> cls, zzwr zzwrVar, zzxa zzxaVar, zzwd zzwdVar, zzyb<?, ?> zzybVar, zzva<?> zzvaVar, zzwo zzwoVar) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr;
        int i10;
        int i11;
        int i12;
        char cCharAt;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        char cCharAt5;
        char cCharAt6;
        char cCharAt7;
        char cCharAt8;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        Field fieldZza;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        Field fieldZza2;
        Field fieldZza3;
        char cCharAt10;
        char cCharAt11;
        char cCharAt12;
        int i27;
        char cCharAt13;
        char cCharAt14;
        if (zzwrVar instanceof zzxh) {
            zzxh zzxhVar = (zzxh) zzwrVar;
            boolean z = zzxhVar.zzxg() == zzvm.zze.zzbzc;
            String strZzxp = zzxhVar.zzxp();
            int length = strZzxp.length();
            int i28 = 1;
            char cCharAt15 = strZzxp.charAt(0);
            if (cCharAt15 >= 55296) {
                int i29 = cCharAt15 & 8191;
                int i30 = 13;
                while (true) {
                    i2 = i28 + 1;
                    cCharAt14 = strZzxp.charAt(i28);
                    if (cCharAt14 < 55296) {
                        break;
                    }
                    i29 |= (cCharAt14 & 8191) << i30;
                    i30 += 13;
                    i28 = i2;
                }
                i = (cCharAt14 << i30) | i29;
            } else {
                i = cCharAt15;
                i2 = 1;
            }
            int i31 = i2 + 1;
            int iCharAt = strZzxp.charAt(i2);
            if (iCharAt >= 55296) {
                int i32 = iCharAt & 8191;
                int i33 = 13;
                while (true) {
                    i27 = i31 + 1;
                    cCharAt13 = strZzxp.charAt(i31);
                    if (cCharAt13 < 55296) {
                        break;
                    }
                    i32 |= (cCharAt13 & 8191) << i33;
                    i33 += 13;
                    i31 = i27;
                }
                iCharAt = (cCharAt13 << i33) | i32;
                i3 = i27;
            } else {
                i3 = i31;
            }
            if (iCharAt == 0) {
                i11 = 0;
                i5 = 0;
                i6 = 0;
                i7 = 0;
                i9 = 0;
                iArr = zzcax;
                i10 = 0;
                i12 = 0;
            } else {
                int i34 = i3 + 1;
                int iCharAt2 = strZzxp.charAt(i3);
                if (iCharAt2 >= 55296) {
                    int i35 = iCharAt2 & 8191;
                    int i36 = 13;
                    while (true) {
                        i4 = i34 + 1;
                        cCharAt8 = strZzxp.charAt(i34);
                        if (cCharAt8 < 55296) {
                            break;
                        }
                        i35 |= (cCharAt8 & 8191) << i36;
                        i36 += 13;
                        i34 = i4;
                    }
                    iCharAt2 = (cCharAt8 << i36) | i35;
                } else {
                    i4 = i34;
                }
                int i37 = i4 + 1;
                int iCharAt3 = strZzxp.charAt(i4);
                if (iCharAt3 >= 55296) {
                    int i38 = iCharAt3 & 8191;
                    int i39 = 13;
                    while (true) {
                        int i40 = i37;
                        i37 = i40 + 1;
                        cCharAt7 = strZzxp.charAt(i40);
                        if (cCharAt7 < 55296) {
                            break;
                        }
                        i38 |= (cCharAt7 & 8191) << i39;
                        i39 += 13;
                    }
                    iCharAt3 = (cCharAt7 << i39) | i38;
                }
                int i41 = i37 + 1;
                int iCharAt4 = strZzxp.charAt(i37);
                if (iCharAt4 >= 55296) {
                    int i42 = iCharAt4 & 8191;
                    int i43 = 13;
                    while (true) {
                        int i44 = i41;
                        i41 = i44 + 1;
                        cCharAt6 = strZzxp.charAt(i44);
                        if (cCharAt6 < 55296) {
                            break;
                        }
                        i42 |= (cCharAt6 & 8191) << i43;
                        i43 += 13;
                    }
                    iCharAt4 = (cCharAt6 << i43) | i42;
                }
                int i45 = i41 + 1;
                char cCharAt16 = strZzxp.charAt(i41);
                if (cCharAt16 >= 55296) {
                    int i46 = cCharAt16 & 8191;
                    int i47 = 13;
                    while (true) {
                        int i48 = i45;
                        i45 = i48 + 1;
                        cCharAt5 = strZzxp.charAt(i48);
                        if (cCharAt5 < 55296) {
                            break;
                        }
                        i46 |= (cCharAt5 & 8191) << i47;
                        i47 += 13;
                    }
                    i5 = (cCharAt5 << i47) | i46;
                } else {
                    i5 = cCharAt16;
                }
                int i49 = i45 + 1;
                char cCharAt17 = strZzxp.charAt(i45);
                if (cCharAt17 >= 55296) {
                    int i50 = cCharAt17 & 8191;
                    int i51 = 13;
                    while (true) {
                        int i52 = i49;
                        i49 = i52 + 1;
                        cCharAt4 = strZzxp.charAt(i52);
                        if (cCharAt4 < 55296) {
                            break;
                        }
                        i50 |= (cCharAt4 & 8191) << i51;
                        i51 += 13;
                    }
                    i6 = (cCharAt4 << i51) | i50;
                } else {
                    i6 = cCharAt17;
                }
                int i53 = i49 + 1;
                char cCharAt18 = strZzxp.charAt(i49);
                if (cCharAt18 >= 55296) {
                    int i54 = cCharAt18 & 8191;
                    int i55 = 13;
                    while (true) {
                        int i56 = i53;
                        i53 = i56 + 1;
                        cCharAt3 = strZzxp.charAt(i56);
                        if (cCharAt3 < 55296) {
                            break;
                        }
                        i54 |= (cCharAt3 & 8191) << i55;
                        i55 += 13;
                    }
                    i7 = (cCharAt3 << i55) | i54;
                } else {
                    i7 = cCharAt18;
                }
                int i57 = i53 + 1;
                int iCharAt5 = strZzxp.charAt(i53);
                if (iCharAt5 >= 55296) {
                    int i58 = iCharAt5 & 8191;
                    int i59 = 13;
                    while (true) {
                        i8 = i57 + 1;
                        cCharAt2 = strZzxp.charAt(i57);
                        if (cCharAt2 < 55296) {
                            break;
                        }
                        i58 |= (cCharAt2 & 8191) << i59;
                        i59 += 13;
                        i57 = i8;
                    }
                    iCharAt5 = (cCharAt2 << i59) | i58;
                } else {
                    i8 = i57;
                }
                i3 = i8 + 1;
                char cCharAt19 = strZzxp.charAt(i8);
                if (cCharAt19 >= 55296) {
                    int i60 = cCharAt19 & 8191;
                    int i61 = 13;
                    while (true) {
                        int i62 = i3;
                        i3 = i62 + 1;
                        cCharAt = strZzxp.charAt(i62);
                        if (cCharAt < 55296) {
                            break;
                        }
                        i60 |= (cCharAt & 8191) << i61;
                        i61 += 13;
                    }
                    i9 = (cCharAt << i61) | i60;
                } else {
                    i9 = cCharAt19;
                }
                iArr = new int[iCharAt5 + i9 + i7];
                i10 = iCharAt3 + (iCharAt2 << 1);
                i11 = iCharAt4;
                i12 = iCharAt2;
            }
            Unsafe unsafe = zzcay;
            Object[] objArrZzxq = zzxhVar.zzxq();
            int i63 = 0;
            Class<?> cls2 = zzxhVar.zzxi().getClass();
            int[] iArr2 = new int[i6 * 3];
            Object[] objArr = new Object[i6 << 1];
            int i64 = i9 + i7;
            int i65 = 0;
            int i66 = i9;
            int i67 = i10;
            while (i3 < length) {
                int i68 = i3 + 1;
                char cCharAt20 = strZzxp.charAt(i3);
                if (cCharAt20 >= 55296) {
                    int i69 = cCharAt20 & 8191;
                    int i70 = 13;
                    while (true) {
                        i14 = i68 + 1;
                        cCharAt12 = strZzxp.charAt(i68);
                        if (cCharAt12 < 55296) {
                            break;
                        }
                        i69 |= (cCharAt12 & 8191) << i70;
                        i70 += 13;
                        i68 = i14;
                    }
                    i13 = (cCharAt12 << i70) | i69;
                } else {
                    i13 = cCharAt20;
                    i14 = i68;
                }
                int i71 = i14 + 1;
                char cCharAt21 = strZzxp.charAt(i14);
                if (cCharAt21 >= 55296) {
                    int i72 = cCharAt21 & 8191;
                    int i73 = 13;
                    while (true) {
                        int i74 = i71;
                        i71 = i74 + 1;
                        cCharAt11 = strZzxp.charAt(i74);
                        if (cCharAt11 < 55296) {
                            break;
                        }
                        i72 |= (cCharAt11 & 8191) << i73;
                        i73 += 13;
                    }
                    i15 = (cCharAt11 << i73) | i72;
                    i16 = i71;
                } else {
                    i15 = cCharAt21;
                    i16 = i71;
                }
                int i75 = i15 & 255;
                if ((i15 & 1024) != 0) {
                    iArr[i63] = i65;
                    i17 = i63 + 1;
                } else {
                    i17 = i63;
                }
                if (i75 > zzvg.MAP.id()) {
                    int i76 = i16 + 1;
                    int iCharAt6 = strZzxp.charAt(i16);
                    if (iCharAt6 >= 55296) {
                        int i77 = iCharAt6 & 8191;
                        int i78 = 13;
                        while (true) {
                            i25 = i76 + 1;
                            cCharAt10 = strZzxp.charAt(i76);
                            if (cCharAt10 < 55296) {
                                break;
                            }
                            i77 |= (cCharAt10 & 8191) << i78;
                            i78 += 13;
                            i76 = i25;
                        }
                        iCharAt6 = (cCharAt10 << i78) | i77;
                    } else {
                        i25 = i76;
                    }
                    if (i75 == zzvg.MESSAGE.id() + 51 || i75 == zzvg.GROUP.id() + 51) {
                        i26 = i67 + 1;
                        objArr[((i65 / 3) << 1) + 1] = objArrZzxq[i67];
                    } else if (i75 == zzvg.ENUM.id() + 51 && (i & 1) == 1) {
                        i26 = i67 + 1;
                        objArr[((i65 / 3) << 1) + 1] = objArrZzxq[i67];
                    } else {
                        i26 = i67;
                    }
                    int i79 = iCharAt6 << 1;
                    Object obj = objArrZzxq[i79];
                    if (obj instanceof Field) {
                        fieldZza2 = (Field) obj;
                    } else {
                        fieldZza2 = zza(cls2, (String) obj);
                        objArrZzxq[i79] = fieldZza2;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza2);
                    int i80 = i79 + 1;
                    Object obj2 = objArrZzxq[i80];
                    if (obj2 instanceof Field) {
                        fieldZza3 = (Field) obj2;
                    } else {
                        fieldZza3 = zza(cls2, (String) obj2);
                        objArrZzxq[i80] = fieldZza3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza3);
                    i19 = 0;
                    i20 = i66;
                    i21 = i26;
                    i16 = i25;
                } else {
                    int i81 = i67 + 1;
                    Field fieldZza4 = zza(cls2, (String) objArrZzxq[i67]);
                    if (i75 == zzvg.MESSAGE.id() || i75 == zzvg.GROUP.id()) {
                        objArr[((i65 / 3) << 1) + 1] = fieldZza4.getType();
                        i18 = i66;
                    } else if (i75 == zzvg.MESSAGE_LIST.id() || i75 == zzvg.GROUP_LIST.id()) {
                        objArr[((i65 / 3) << 1) + 1] = objArrZzxq[i81];
                        i18 = i66;
                        i81++;
                    } else if (i75 == zzvg.ENUM.id() || i75 == zzvg.ENUM_LIST.id() || i75 == zzvg.ENUM_LIST_PACKED.id()) {
                        if ((i & 1) == 1) {
                            objArr[((i65 / 3) << 1) + 1] = objArrZzxq[i81];
                            i18 = i66;
                            i81++;
                        } else {
                            i18 = i66;
                        }
                    } else if (i75 == zzvg.MAP.id()) {
                        int i82 = i66 + 1;
                        iArr[i66] = i65;
                        int i83 = i81 + 1;
                        objArr[(i65 / 3) << 1] = objArrZzxq[i81];
                        if ((i15 & 2048) != 0) {
                            i81 = i83 + 1;
                            objArr[((i65 / 3) << 1) + 1] = objArrZzxq[i83];
                            i18 = i82;
                        } else {
                            i18 = i82;
                            i81 = i83;
                        }
                    } else {
                        i18 = i66;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZza4);
                    if ((i & 1) == 1 && i75 <= zzvg.GROUP.id()) {
                        int i84 = i16 + 1;
                        char cCharAt22 = strZzxp.charAt(i16);
                        if (cCharAt22 >= 55296) {
                            int i85 = cCharAt22 & 8191;
                            int i86 = 13;
                            while (true) {
                                i23 = i84 + 1;
                                cCharAt9 = strZzxp.charAt(i84);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i85 |= (cCharAt9 & 8191) << i86;
                                i86 += 13;
                                i84 = i23;
                            }
                            i22 = (cCharAt9 << i86) | i85;
                        } else {
                            i22 = cCharAt22;
                            i23 = i84;
                        }
                        int i87 = (i22 / 32) + (i12 << 1);
                        Object obj3 = objArrZzxq[i87];
                        if (obj3 instanceof Field) {
                            fieldZza = (Field) obj3;
                        } else {
                            fieldZza = zza(cls2, (String) obj3);
                            objArrZzxq[i87] = fieldZza;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZza);
                        i19 = i22 % 32;
                        i20 = i18;
                        i21 = i81;
                        i16 = i23;
                    } else {
                        iObjectFieldOffset2 = 0;
                        i19 = 0;
                        i20 = i18;
                        i21 = i81;
                    }
                }
                if (i75 < 18 || i75 > 49) {
                    i24 = i64;
                } else {
                    i24 = i64 + 1;
                    iArr[i64] = iObjectFieldOffset;
                }
                int i88 = i65 + 1;
                iArr2[i65] = i13;
                int i89 = i88 + 1;
                iArr2[i88] = ((i15 & 256) != 0 ? 268435456 : 0) | ((i15 & 512) != 0 ? 536870912 : 0) | (i75 << 20) | iObjectFieldOffset;
                iArr2[i89] = (i19 << 20) | iObjectFieldOffset2;
                i65 = i89 + 1;
                i64 = i24;
                i66 = i20;
                i63 = i17;
                i67 = i21;
                i3 = i16;
            }
            return new zzwx<>(iArr2, objArr, i11, i5, zzxhVar.zzxi(), z, false, iArr, i9, i9 + i7, zzxaVar, zzwdVar, zzybVar, zzvaVar, zzwoVar);
        }
        ((zzxw) zzwrVar).zzxg();
        throw new NoSuchMethodError();
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            throw new RuntimeException(new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(name).length() + String.valueOf(string).length()).append("Field ").append(str).append(" for ").append(name).append(" not found. Known fields are ").append(string).toString());
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzxj
    public final T newInstance() {
        return (T) this.zzcbl.newInstance(this.zzcbd);
    }

    @Override // com.google.android.gms.internal.measurement.zzxj
    public final boolean equals(T t, T t2) {
        boolean zZze;
        int length = this.zzcaz.length;
        for (int i = 0; i < length; i += 3) {
            int iZzbq = zzbq(i);
            long j = iZzbq & 1048575;
            switch ((iZzbq & 267386880) >>> 20) {
                case 0:
                    zZze = zzc(t, t2, i) && zzyh.zzl(t, j) == zzyh.zzl(t2, j);
                    break;
                case 1:
                    zZze = zzc(t, t2, i) && zzyh.zzk(t, j) == zzyh.zzk(t2, j);
                    break;
                case 2:
                    zZze = zzc(t, t2, i) && zzyh.zzl(t, j) == zzyh.zzl(t2, j);
                    break;
                case 3:
                    zZze = zzc(t, t2, i) && zzyh.zzl(t, j) == zzyh.zzl(t2, j);
                    break;
                case 4:
                    zZze = zzc(t, t2, i) && zzyh.zzk(t, j) == zzyh.zzk(t2, j);
                    break;
                case 5:
                    zZze = zzc(t, t2, i) && zzyh.zzl(t, j) == zzyh.zzl(t2, j);
                    break;
                case 6:
                    zZze = zzc(t, t2, i) && zzyh.zzk(t, j) == zzyh.zzk(t2, j);
                    break;
                case 7:
                    zZze = zzc(t, t2, i) && zzyh.zzm(t, j) == zzyh.zzm(t2, j);
                    break;
                case 8:
                    zZze = zzc(t, t2, i) && zzxl.zze(zzyh.zzp(t, j), zzyh.zzp(t2, j));
                    break;
                case 9:
                    zZze = zzc(t, t2, i) && zzxl.zze(zzyh.zzp(t, j), zzyh.zzp(t2, j));
                    break;
                case 10:
                    zZze = zzc(t, t2, i) && zzxl.zze(zzyh.zzp(t, j), zzyh.zzp(t2, j));
                    break;
                case 11:
                    zZze = zzc(t, t2, i) && zzyh.zzk(t, j) == zzyh.zzk(t2, j);
                    break;
                case 12:
                    zZze = zzc(t, t2, i) && zzyh.zzk(t, j) == zzyh.zzk(t2, j);
                    break;
                case 13:
                    zZze = zzc(t, t2, i) && zzyh.zzk(t, j) == zzyh.zzk(t2, j);
                    break;
                case 14:
                    zZze = zzc(t, t2, i) && zzyh.zzl(t, j) == zzyh.zzl(t2, j);
                    break;
                case 15:
                    zZze = zzc(t, t2, i) && zzyh.zzk(t, j) == zzyh.zzk(t2, j);
                    break;
                case 16:
                    zZze = zzc(t, t2, i) && zzyh.zzl(t, j) == zzyh.zzl(t2, j);
                    break;
                case 17:
                    zZze = zzc(t, t2, i) && zzxl.zze(zzyh.zzp(t, j), zzyh.zzp(t2, j));
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZze = zzxl.zze(zzyh.zzp(t, j), zzyh.zzp(t2, j));
                    break;
                case 50:
                    zZze = zzxl.zze(zzyh.zzp(t, j), zzyh.zzp(t2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    int iZzbr = zzbr(i);
                    zZze = zzyh.zzk(t, iZzbr & 1048575) == zzyh.zzk(t2, iZzbr & 1048575) && zzxl.zze(zzyh.zzp(t, j), zzyh.zzp(t2, j));
                    break;
                default:
                    zZze = true;
                    break;
            }
            if (!zZze) {
                return false;
            }
        }
        if (!this.zzcbn.zzah(t).equals(this.zzcbn.zzah(t2))) {
            return false;
        }
        if (this.zzcbe) {
            return this.zzcbo.zzs(t).equals(this.zzcbo.zzs(t2));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzxj
    public final int hashCode(T t) {
        int length = this.zzcaz.length;
        int i = 0;
        int iHashCode = 0;
        while (i < length) {
            int iZzbq = zzbq(i);
            int i2 = this.zzcaz[i];
            long j = 1048575 & iZzbq;
            switch ((iZzbq & 267386880) >>> 20) {
                case 0:
                    iHashCode = (iHashCode * 53) + zzvo.zzbf(Double.doubleToLongBits(zzyh.zzo(t, j)));
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 1:
                    iHashCode = (iHashCode * 53) + Float.floatToIntBits(zzyh.zzn(t, j));
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 2:
                    iHashCode = (iHashCode * 53) + zzvo.zzbf(zzyh.zzl(t, j));
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 3:
                    iHashCode = (iHashCode * 53) + zzvo.zzbf(zzyh.zzl(t, j));
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 4:
                    iHashCode = (iHashCode * 53) + zzyh.zzk(t, j);
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 5:
                    iHashCode = (iHashCode * 53) + zzvo.zzbf(zzyh.zzl(t, j));
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 6:
                    iHashCode = (iHashCode * 53) + zzyh.zzk(t, j);
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 7:
                    iHashCode = (iHashCode * 53) + zzvo.zzw(zzyh.zzm(t, j));
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 8:
                    iHashCode = ((String) zzyh.zzp(t, j)).hashCode() + (iHashCode * 53);
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 9:
                    Object objZzp = zzyh.zzp(t, j);
                    iHashCode = (objZzp != null ? objZzp.hashCode() : 37) + (iHashCode * 53);
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 10:
                    iHashCode = (iHashCode * 53) + zzyh.zzp(t, j).hashCode();
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 11:
                    iHashCode = (iHashCode * 53) + zzyh.zzk(t, j);
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 12:
                    iHashCode = (iHashCode * 53) + zzyh.zzk(t, j);
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 13:
                    iHashCode = (iHashCode * 53) + zzyh.zzk(t, j);
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 14:
                    iHashCode = (iHashCode * 53) + zzvo.zzbf(zzyh.zzl(t, j));
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 15:
                    iHashCode = (iHashCode * 53) + zzyh.zzk(t, j);
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 16:
                    iHashCode = (iHashCode * 53) + zzvo.zzbf(zzyh.zzl(t, j));
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 17:
                    Object objZzp2 = zzyh.zzp(t, j);
                    iHashCode = (objZzp2 != null ? objZzp2.hashCode() : 37) + (iHashCode * 53);
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    iHashCode = (iHashCode * 53) + zzyh.zzp(t, j).hashCode();
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 50:
                    iHashCode = (iHashCode * 53) + zzyh.zzp(t, j).hashCode();
                    continue;
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 51:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzvo.zzbf(Double.doubleToLongBits(zzf(t, j)));
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 52:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + Float.floatToIntBits(zzg(t, j));
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 53:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzvo.zzbf(zzi(t, j));
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 54:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzvo.zzbf(zzi(t, j));
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 55:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzh(t, j);
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 56:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzvo.zzbf(zzi(t, j));
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 57:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzh(t, j);
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 58:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzvo.zzw(zzj(t, j));
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 59:
                    if (zza(t, i2, i)) {
                        iHashCode = ((String) zzyh.zzp(t, j)).hashCode() + (iHashCode * 53);
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 60:
                    if (zza(t, i2, i)) {
                        iHashCode = zzyh.zzp(t, j).hashCode() + (iHashCode * 53);
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 61:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzyh.zzp(t, j).hashCode();
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 62:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzh(t, j);
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 63:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzh(t, j);
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 64:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzh(t, j);
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 65:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzvo.zzbf(zzi(t, j));
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 66:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzh(t, j);
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 67:
                    if (zza(t, i2, i)) {
                        iHashCode = (iHashCode * 53) + zzvo.zzbf(zzi(t, j));
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
                case 68:
                    if (zza(t, i2, i)) {
                        iHashCode = zzyh.zzp(t, j).hashCode() + (iHashCode * 53);
                    }
                    i += 3;
                    iHashCode = iHashCode;
                    break;
            }
            i += 3;
            iHashCode = iHashCode;
        }
        int iHashCode2 = (iHashCode * 53) + this.zzcbn.zzah(t).hashCode();
        if (this.zzcbe) {
            return (iHashCode2 * 53) + this.zzcbo.zzs(t).hashCode();
        }
        return iHashCode2;
    }

    @Override // com.google.android.gms.internal.measurement.zzxj
    public final void zzd(T t, T t2) {
        if (t2 == null) {
            throw new NullPointerException();
        }
        for (int i = 0; i < this.zzcaz.length; i += 3) {
            int iZzbq = zzbq(i);
            long j = 1048575 & iZzbq;
            int i2 = this.zzcaz[i];
            switch ((iZzbq & 267386880) >>> 20) {
                case 0:
                    if (zzb(t2, i)) {
                        zzyh.zza(t, j, zzyh.zzo(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 1:
                    if (zzb(t2, i)) {
                        zzyh.zza((Object) t, j, zzyh.zzn(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 2:
                    if (zzb(t2, i)) {
                        zzyh.zza((Object) t, j, zzyh.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 3:
                    if (zzb(t2, i)) {
                        zzyh.zza((Object) t, j, zzyh.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 4:
                    if (zzb(t2, i)) {
                        zzyh.zzb(t, j, zzyh.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 5:
                    if (zzb(t2, i)) {
                        zzyh.zza((Object) t, j, zzyh.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 6:
                    if (zzb(t2, i)) {
                        zzyh.zzb(t, j, zzyh.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 7:
                    if (zzb(t2, i)) {
                        zzyh.zza(t, j, zzyh.zzm(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 8:
                    if (zzb(t2, i)) {
                        zzyh.zza(t, j, zzyh.zzp(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 9:
                    zza(t, t2, i);
                    break;
                case 10:
                    if (zzb(t2, i)) {
                        zzyh.zza(t, j, zzyh.zzp(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 11:
                    if (zzb(t2, i)) {
                        zzyh.zzb(t, j, zzyh.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 12:
                    if (zzb(t2, i)) {
                        zzyh.zzb(t, j, zzyh.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 13:
                    if (zzb(t2, i)) {
                        zzyh.zzb(t, j, zzyh.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 14:
                    if (zzb(t2, i)) {
                        zzyh.zza((Object) t, j, zzyh.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 15:
                    if (zzb(t2, i)) {
                        zzyh.zzb(t, j, zzyh.zzk(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 16:
                    if (zzb(t2, i)) {
                        zzyh.zza((Object) t, j, zzyh.zzl(t2, j));
                        zzc(t, i);
                    }
                    break;
                case 17:
                    zza(t, t2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.zzcbm.zza(t, t2, j);
                    break;
                case 50:
                    zzxl.zza(this.zzcbp, t, t2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zza(t2, i2, i)) {
                        zzyh.zza(t, j, zzyh.zzp(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 60:
                    zzb(t, t2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zza(t2, i2, i)) {
                        zzyh.zza(t, j, zzyh.zzp(t2, j));
                        zzb(t, i2, i);
                    }
                    break;
                case 68:
                    zzb(t, t2, i);
                    break;
            }
        }
        if (!this.zzcbg) {
            zzxl.zza(this.zzcbn, t, t2);
            if (this.zzcbe) {
                zzxl.zza(this.zzcbo, t, t2);
            }
        }
    }

    private final void zza(T t, T t2, int i) {
        long jZzbq = zzbq(i) & 1048575;
        if (zzb(t2, i)) {
            Object objZzp = zzyh.zzp(t, jZzbq);
            Object objZzp2 = zzyh.zzp(t2, jZzbq);
            if (objZzp != null && objZzp2 != null) {
                zzyh.zza(t, jZzbq, zzvo.zzb(objZzp, objZzp2));
                zzc(t, i);
            } else if (objZzp2 != null) {
                zzyh.zza(t, jZzbq, objZzp2);
                zzc(t, i);
            }
        }
    }

    private final void zzb(T t, T t2, int i) {
        int iZzbq = zzbq(i);
        int i2 = this.zzcaz[i];
        long j = iZzbq & 1048575;
        if (zza(t2, i2, i)) {
            Object objZzp = zzyh.zzp(t, j);
            Object objZzp2 = zzyh.zzp(t2, j);
            if (objZzp != null && objZzp2 != null) {
                zzyh.zza(t, j, zzvo.zzb(objZzp, objZzp2));
                zzb(t, i2, i);
            } else if (objZzp2 != null) {
                zzyh.zza(t, j, objZzp2);
                zzb(t, i2, i);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzxj
    public final int zzae(T t) {
        int i;
        int i2;
        if (this.zzcbg) {
            Unsafe unsafe = zzcay;
            int iZzc = 0;
            int i3 = 0;
            while (true) {
                int i4 = i3;
                if (i4 < this.zzcaz.length) {
                    int iZzbq = zzbq(i4);
                    int i5 = (267386880 & iZzbq) >>> 20;
                    int i6 = this.zzcaz[i4];
                    long j = iZzbq & 1048575;
                    if (i5 >= zzvg.DOUBLE_LIST_PACKED.id() && i5 <= zzvg.SINT64_LIST_PACKED.id()) {
                        i2 = this.zzcaz[i4 + 2] & 1048575;
                    } else {
                        i2 = 0;
                    }
                    switch (i5) {
                        case 0:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzb(i6, 0.0d);
                            }
                            break;
                        case 1:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzb(i6, 0.0f);
                            }
                            break;
                        case 2:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzd(i6, zzyh.zzl(t, j));
                            }
                            break;
                        case 3:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zze(i6, zzyh.zzl(t, j));
                            }
                            break;
                        case 4:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzh(i6, zzyh.zzk(t, j));
                            }
                            break;
                        case 5:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzg(i6, 0L);
                            }
                            break;
                        case 6:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzk(i6, 0);
                            }
                            break;
                        case 7:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzc(i6, true);
                            }
                            break;
                        case 8:
                            if (zzb(t, i4)) {
                                Object objZzp = zzyh.zzp(t, j);
                                if (objZzp instanceof zzud) {
                                    iZzc += zzut.zzc(i6, (zzud) objZzp);
                                } else {
                                    iZzc += zzut.zzc(i6, (String) objZzp);
                                }
                            }
                            break;
                        case 9:
                            if (zzb(t, i4)) {
                                iZzc += zzxl.zzc(i6, zzyh.zzp(t, j), zzbn(i4));
                            }
                            break;
                        case 10:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzc(i6, (zzud) zzyh.zzp(t, j));
                            }
                            break;
                        case 11:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzi(i6, zzyh.zzk(t, j));
                            }
                            break;
                        case 12:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzm(i6, zzyh.zzk(t, j));
                            }
                            break;
                        case 13:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzl(i6, 0);
                            }
                            break;
                        case 14:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzh(i6, 0L);
                            }
                            break;
                        case 15:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzj(i6, zzyh.zzk(t, j));
                            }
                            break;
                        case 16:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzf(i6, zzyh.zzl(t, j));
                            }
                            break;
                        case 17:
                            if (zzb(t, i4)) {
                                iZzc += zzut.zzc(i6, (zzwt) zzyh.zzp(t, j), zzbn(i4));
                            }
                            break;
                        case 18:
                            iZzc += zzxl.zzw(i6, zze(t, j), false);
                            break;
                        case 19:
                            iZzc += zzxl.zzv(i6, zze(t, j), false);
                            break;
                        case 20:
                            iZzc += zzxl.zzo(i6, zze(t, j), false);
                            break;
                        case 21:
                            iZzc += zzxl.zzp(i6, zze(t, j), false);
                            break;
                        case 22:
                            iZzc += zzxl.zzs(i6, zze(t, j), false);
                            break;
                        case 23:
                            iZzc += zzxl.zzw(i6, zze(t, j), false);
                            break;
                        case 24:
                            iZzc += zzxl.zzv(i6, zze(t, j), false);
                            break;
                        case 25:
                            iZzc += zzxl.zzx(i6, zze(t, j), false);
                            break;
                        case 26:
                            iZzc += zzxl.zzc(i6, zze(t, j));
                            break;
                        case 27:
                            iZzc += zzxl.zzc(i6, (List<?>) zze(t, j), zzbn(i4));
                            break;
                        case 28:
                            iZzc += zzxl.zzd(i6, zze(t, j));
                            break;
                        case 29:
                            iZzc += zzxl.zzt(i6, zze(t, j), false);
                            break;
                        case 30:
                            iZzc += zzxl.zzr(i6, zze(t, j), false);
                            break;
                        case 31:
                            iZzc += zzxl.zzv(i6, zze(t, j), false);
                            break;
                        case 32:
                            iZzc += zzxl.zzw(i6, zze(t, j), false);
                            break;
                        case 33:
                            iZzc += zzxl.zzu(i6, zze(t, j), false);
                            break;
                        case 34:
                            iZzc += zzxl.zzq(i6, zze(t, j), false);
                            break;
                        case 35:
                            int iZzaf = zzxl.zzaf((List) unsafe.getObject(t, j));
                            if (iZzaf > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzaf);
                                }
                                iZzc += iZzaf + zzut.zzbb(i6) + zzut.zzbd(iZzaf);
                            }
                            break;
                        case 36:
                            int iZzae = zzxl.zzae((List) unsafe.getObject(t, j));
                            if (iZzae > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzae);
                                }
                                iZzc += iZzae + zzut.zzbb(i6) + zzut.zzbd(iZzae);
                            }
                            break;
                        case 37:
                            int iZzx = zzxl.zzx((List<Long>) unsafe.getObject(t, j));
                            if (iZzx > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzx);
                                }
                                iZzc += iZzx + zzut.zzbb(i6) + zzut.zzbd(iZzx);
                            }
                            break;
                        case 38:
                            int iZzy = zzxl.zzy((List) unsafe.getObject(t, j));
                            if (iZzy > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzy);
                                }
                                iZzc += iZzy + zzut.zzbb(i6) + zzut.zzbd(iZzy);
                            }
                            break;
                        case 39:
                            int iZzab = zzxl.zzab((List) unsafe.getObject(t, j));
                            if (iZzab > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzab);
                                }
                                iZzc += iZzab + zzut.zzbb(i6) + zzut.zzbd(iZzab);
                            }
                            break;
                        case 40:
                            int iZzaf2 = zzxl.zzaf((List) unsafe.getObject(t, j));
                            if (iZzaf2 > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzaf2);
                                }
                                iZzc += iZzaf2 + zzut.zzbb(i6) + zzut.zzbd(iZzaf2);
                            }
                            break;
                        case 41:
                            int iZzae2 = zzxl.zzae((List) unsafe.getObject(t, j));
                            if (iZzae2 > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzae2);
                                }
                                iZzc += iZzae2 + zzut.zzbb(i6) + zzut.zzbd(iZzae2);
                            }
                            break;
                        case 42:
                            int iZzag = zzxl.zzag((List) unsafe.getObject(t, j));
                            if (iZzag > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzag);
                                }
                                iZzc += iZzag + zzut.zzbb(i6) + zzut.zzbd(iZzag);
                            }
                            break;
                        case 43:
                            int iZzac = zzxl.zzac((List) unsafe.getObject(t, j));
                            if (iZzac > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzac);
                                }
                                iZzc += iZzac + zzut.zzbb(i6) + zzut.zzbd(iZzac);
                            }
                            break;
                        case 44:
                            int iZzaa = zzxl.zzaa((List) unsafe.getObject(t, j));
                            if (iZzaa > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzaa);
                                }
                                iZzc += iZzaa + zzut.zzbb(i6) + zzut.zzbd(iZzaa);
                            }
                            break;
                        case 45:
                            int iZzae3 = zzxl.zzae((List) unsafe.getObject(t, j));
                            if (iZzae3 > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzae3);
                                }
                                iZzc += iZzae3 + zzut.zzbb(i6) + zzut.zzbd(iZzae3);
                            }
                            break;
                        case 46:
                            int iZzaf3 = zzxl.zzaf((List) unsafe.getObject(t, j));
                            if (iZzaf3 > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzaf3);
                                }
                                iZzc += iZzaf3 + zzut.zzbb(i6) + zzut.zzbd(iZzaf3);
                            }
                            break;
                        case 47:
                            int iZzad = zzxl.zzad((List) unsafe.getObject(t, j));
                            if (iZzad > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzad);
                                }
                                iZzc += iZzad + zzut.zzbb(i6) + zzut.zzbd(iZzad);
                            }
                            break;
                        case 48:
                            int iZzz = zzxl.zzz((List) unsafe.getObject(t, j));
                            if (iZzz > 0) {
                                if (this.zzcbh) {
                                    unsafe.putInt(t, i2, iZzz);
                                }
                                iZzc += iZzz + zzut.zzbb(i6) + zzut.zzbd(iZzz);
                            }
                            break;
                        case 49:
                            iZzc += zzxl.zzd(i6, zze(t, j), zzbn(i4));
                            break;
                        case 50:
                            iZzc += this.zzcbp.zzb(i6, zzyh.zzp(t, j), zzbo(i4));
                            break;
                        case 51:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzb(i6, 0.0d);
                            }
                            break;
                        case 52:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzb(i6, 0.0f);
                            }
                            break;
                        case 53:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzd(i6, zzi(t, j));
                            }
                            break;
                        case 54:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zze(i6, zzi(t, j));
                            }
                            break;
                        case 55:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzh(i6, zzh(t, j));
                            }
                            break;
                        case 56:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzg(i6, 0L);
                            }
                            break;
                        case 57:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzk(i6, 0);
                            }
                            break;
                        case 58:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzc(i6, true);
                            }
                            break;
                        case 59:
                            if (zza(t, i6, i4)) {
                                Object objZzp2 = zzyh.zzp(t, j);
                                if (objZzp2 instanceof zzud) {
                                    iZzc += zzut.zzc(i6, (zzud) objZzp2);
                                } else {
                                    iZzc += zzut.zzc(i6, (String) objZzp2);
                                }
                            }
                            break;
                        case 60:
                            if (zza(t, i6, i4)) {
                                iZzc += zzxl.zzc(i6, zzyh.zzp(t, j), zzbn(i4));
                            }
                            break;
                        case 61:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzc(i6, (zzud) zzyh.zzp(t, j));
                            }
                            break;
                        case 62:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzi(i6, zzh(t, j));
                            }
                            break;
                        case 63:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzm(i6, zzh(t, j));
                            }
                            break;
                        case 64:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzl(i6, 0);
                            }
                            break;
                        case 65:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzh(i6, 0L);
                            }
                            break;
                        case 66:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzj(i6, zzh(t, j));
                            }
                            break;
                        case 67:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzf(i6, zzi(t, j));
                            }
                            break;
                        case 68:
                            if (zza(t, i6, i4)) {
                                iZzc += zzut.zzc(i6, (zzwt) zzyh.zzp(t, j), zzbn(i4));
                            }
                            break;
                    }
                    i3 = i4 + 3;
                } else {
                    return zza(this.zzcbn, t) + iZzc;
                }
            }
        } else {
            int iZzc2 = 0;
            Unsafe unsafe2 = zzcay;
            int i7 = -1;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                int i10 = i9;
                if (i10 < this.zzcaz.length) {
                    int iZzbq2 = zzbq(i10);
                    int i11 = this.zzcaz[i10];
                    int i12 = (267386880 & iZzbq2) >>> 20;
                    int i13 = 0;
                    if (i12 <= 17) {
                        i = this.zzcaz[i10 + 2];
                        int i14 = 1048575 & i;
                        int i15 = 1 << (i >>> 20);
                        if (i14 != i7) {
                            i8 = unsafe2.getInt(t, i14);
                            i7 = i14;
                        }
                        i13 = i15;
                    } else if (!this.zzcbh || i12 < zzvg.DOUBLE_LIST_PACKED.id() || i12 > zzvg.SINT64_LIST_PACKED.id()) {
                        i = 0;
                    } else {
                        i = this.zzcaz[i10 + 2] & 1048575;
                    }
                    long j2 = 1048575 & iZzbq2;
                    switch (i12) {
                        case 0:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzb(i11, 0.0d);
                            }
                            break;
                        case 1:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzb(i11, 0.0f);
                            }
                            break;
                        case 2:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzd(i11, unsafe2.getLong(t, j2));
                            }
                            break;
                        case 3:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zze(i11, unsafe2.getLong(t, j2));
                            }
                            break;
                        case 4:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzh(i11, unsafe2.getInt(t, j2));
                            }
                            break;
                        case 5:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzg(i11, 0L);
                            }
                            break;
                        case 6:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzk(i11, 0);
                            }
                            break;
                        case 7:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzc(i11, true);
                            }
                            break;
                        case 8:
                            if ((i13 & i8) != 0) {
                                Object object = unsafe2.getObject(t, j2);
                                if (object instanceof zzud) {
                                    iZzc2 += zzut.zzc(i11, (zzud) object);
                                } else {
                                    iZzc2 += zzut.zzc(i11, (String) object);
                                }
                            }
                            break;
                        case 9:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzxl.zzc(i11, unsafe2.getObject(t, j2), zzbn(i10));
                            }
                            break;
                        case 10:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzc(i11, (zzud) unsafe2.getObject(t, j2));
                            }
                            break;
                        case 11:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzi(i11, unsafe2.getInt(t, j2));
                            }
                            break;
                        case 12:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzm(i11, unsafe2.getInt(t, j2));
                            }
                            break;
                        case 13:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzl(i11, 0);
                            }
                            break;
                        case 14:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzh(i11, 0L);
                            }
                            break;
                        case 15:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzj(i11, unsafe2.getInt(t, j2));
                            }
                            break;
                        case 16:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzf(i11, unsafe2.getLong(t, j2));
                            }
                            break;
                        case 17:
                            if ((i13 & i8) != 0) {
                                iZzc2 += zzut.zzc(i11, (zzwt) unsafe2.getObject(t, j2), zzbn(i10));
                            }
                            break;
                        case 18:
                            iZzc2 += zzxl.zzw(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 19:
                            iZzc2 += zzxl.zzv(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 20:
                            iZzc2 += zzxl.zzo(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 21:
                            iZzc2 += zzxl.zzp(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 22:
                            iZzc2 += zzxl.zzs(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 23:
                            iZzc2 += zzxl.zzw(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 24:
                            iZzc2 += zzxl.zzv(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 25:
                            iZzc2 += zzxl.zzx(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 26:
                            iZzc2 += zzxl.zzc(i11, (List) unsafe2.getObject(t, j2));
                            break;
                        case 27:
                            iZzc2 += zzxl.zzc(i11, (List<?>) unsafe2.getObject(t, j2), zzbn(i10));
                            break;
                        case 28:
                            iZzc2 += zzxl.zzd(i11, (List) unsafe2.getObject(t, j2));
                            break;
                        case 29:
                            iZzc2 += zzxl.zzt(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 30:
                            iZzc2 += zzxl.zzr(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 31:
                            iZzc2 += zzxl.zzv(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 32:
                            iZzc2 += zzxl.zzw(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 33:
                            iZzc2 += zzxl.zzu(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 34:
                            iZzc2 += zzxl.zzq(i11, (List) unsafe2.getObject(t, j2), false);
                            break;
                        case 35:
                            int iZzaf4 = zzxl.zzaf((List) unsafe2.getObject(t, j2));
                            if (iZzaf4 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzaf4);
                                }
                                iZzc2 += iZzaf4 + zzut.zzbb(i11) + zzut.zzbd(iZzaf4);
                            }
                            break;
                        case 36:
                            int iZzae4 = zzxl.zzae((List) unsafe2.getObject(t, j2));
                            if (iZzae4 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzae4);
                                }
                                iZzc2 += iZzae4 + zzut.zzbb(i11) + zzut.zzbd(iZzae4);
                            }
                            break;
                        case 37:
                            int iZzx2 = zzxl.zzx((List<Long>) unsafe2.getObject(t, j2));
                            if (iZzx2 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzx2);
                                }
                                iZzc2 += iZzx2 + zzut.zzbb(i11) + zzut.zzbd(iZzx2);
                            }
                            break;
                        case 38:
                            int iZzy2 = zzxl.zzy((List) unsafe2.getObject(t, j2));
                            if (iZzy2 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzy2);
                                }
                                iZzc2 += iZzy2 + zzut.zzbb(i11) + zzut.zzbd(iZzy2);
                            }
                            break;
                        case 39:
                            int iZzab2 = zzxl.zzab((List) unsafe2.getObject(t, j2));
                            if (iZzab2 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzab2);
                                }
                                iZzc2 += iZzab2 + zzut.zzbb(i11) + zzut.zzbd(iZzab2);
                            }
                            break;
                        case 40:
                            int iZzaf5 = zzxl.zzaf((List) unsafe2.getObject(t, j2));
                            if (iZzaf5 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzaf5);
                                }
                                iZzc2 += iZzaf5 + zzut.zzbb(i11) + zzut.zzbd(iZzaf5);
                            }
                            break;
                        case 41:
                            int iZzae5 = zzxl.zzae((List) unsafe2.getObject(t, j2));
                            if (iZzae5 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzae5);
                                }
                                iZzc2 += iZzae5 + zzut.zzbb(i11) + zzut.zzbd(iZzae5);
                            }
                            break;
                        case 42:
                            int iZzag2 = zzxl.zzag((List) unsafe2.getObject(t, j2));
                            if (iZzag2 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzag2);
                                }
                                iZzc2 += iZzag2 + zzut.zzbb(i11) + zzut.zzbd(iZzag2);
                            }
                            break;
                        case 43:
                            int iZzac2 = zzxl.zzac((List) unsafe2.getObject(t, j2));
                            if (iZzac2 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzac2);
                                }
                                iZzc2 += iZzac2 + zzut.zzbb(i11) + zzut.zzbd(iZzac2);
                            }
                            break;
                        case 44:
                            int iZzaa2 = zzxl.zzaa((List) unsafe2.getObject(t, j2));
                            if (iZzaa2 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzaa2);
                                }
                                iZzc2 += iZzaa2 + zzut.zzbb(i11) + zzut.zzbd(iZzaa2);
                            }
                            break;
                        case 45:
                            int iZzae6 = zzxl.zzae((List) unsafe2.getObject(t, j2));
                            if (iZzae6 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzae6);
                                }
                                iZzc2 += iZzae6 + zzut.zzbb(i11) + zzut.zzbd(iZzae6);
                            }
                            break;
                        case 46:
                            int iZzaf6 = zzxl.zzaf((List) unsafe2.getObject(t, j2));
                            if (iZzaf6 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzaf6);
                                }
                                iZzc2 += iZzaf6 + zzut.zzbb(i11) + zzut.zzbd(iZzaf6);
                            }
                            break;
                        case 47:
                            int iZzad2 = zzxl.zzad((List) unsafe2.getObject(t, j2));
                            if (iZzad2 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzad2);
                                }
                                iZzc2 += iZzad2 + zzut.zzbb(i11) + zzut.zzbd(iZzad2);
                            }
                            break;
                        case 48:
                            int iZzz2 = zzxl.zzz((List) unsafe2.getObject(t, j2));
                            if (iZzz2 > 0) {
                                if (this.zzcbh) {
                                    unsafe2.putInt(t, i, iZzz2);
                                }
                                iZzc2 += iZzz2 + zzut.zzbb(i11) + zzut.zzbd(iZzz2);
                            }
                            break;
                        case 49:
                            iZzc2 += zzxl.zzd(i11, (List) unsafe2.getObject(t, j2), zzbn(i10));
                            break;
                        case 50:
                            iZzc2 += this.zzcbp.zzb(i11, unsafe2.getObject(t, j2), zzbo(i10));
                            break;
                        case 51:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzb(i11, 0.0d);
                            }
                            break;
                        case 52:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzb(i11, 0.0f);
                            }
                            break;
                        case 53:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzd(i11, zzi(t, j2));
                            }
                            break;
                        case 54:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zze(i11, zzi(t, j2));
                            }
                            break;
                        case 55:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzh(i11, zzh(t, j2));
                            }
                            break;
                        case 56:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzg(i11, 0L);
                            }
                            break;
                        case 57:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzk(i11, 0);
                            }
                            break;
                        case 58:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzc(i11, true);
                            }
                            break;
                        case 59:
                            if (zza(t, i11, i10)) {
                                Object object2 = unsafe2.getObject(t, j2);
                                if (object2 instanceof zzud) {
                                    iZzc2 += zzut.zzc(i11, (zzud) object2);
                                } else {
                                    iZzc2 += zzut.zzc(i11, (String) object2);
                                }
                            }
                            break;
                        case 60:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzxl.zzc(i11, unsafe2.getObject(t, j2), zzbn(i10));
                            }
                            break;
                        case 61:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzc(i11, (zzud) unsafe2.getObject(t, j2));
                            }
                            break;
                        case 62:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzi(i11, zzh(t, j2));
                            }
                            break;
                        case 63:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzm(i11, zzh(t, j2));
                            }
                            break;
                        case 64:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzl(i11, 0);
                            }
                            break;
                        case 65:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzh(i11, 0L);
                            }
                            break;
                        case 66:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzj(i11, zzh(t, j2));
                            }
                            break;
                        case 67:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzf(i11, zzi(t, j2));
                            }
                            break;
                        case 68:
                            if (zza(t, i11, i10)) {
                                iZzc2 += zzut.zzc(i11, (zzwt) unsafe2.getObject(t, j2), zzbn(i10));
                            }
                            break;
                    }
                    i9 = i10 + 3;
                } else {
                    int iZza = zza(this.zzcbn, t) + iZzc2;
                    if (this.zzcbe) {
                        return iZza + this.zzcbo.zzs(t).zzvu();
                    }
                    return iZza;
                }
            }
        }
    }

    private static <UT, UB> int zza(zzyb<UT, UB> zzybVar, T t) {
        return zzybVar.zzae(zzybVar.zzah(t));
    }

    private static <E> List<E> zze(Object obj, long j) {
        return (List) zzyh.zzp(obj, j);
    }

    @Override // com.google.android.gms.internal.measurement.zzxj
    public final void zza(T t, zzyw zzywVar) throws IOException {
        if (zzywVar.zzvj() == zzvm.zze.zzbzf) {
            zza(this.zzcbn, t, zzywVar);
            Iterator itDescendingIterator = null;
            Map.Entry<?, ?> entry = null;
            if (this.zzcbe) {
                zzvd<T> zzvdVarZzs = this.zzcbo.zzs(t);
                if (!zzvdVarZzs.isEmpty()) {
                    itDescendingIterator = zzvdVarZzs.descendingIterator();
                    entry = (Map.Entry) itDescendingIterator.next();
                }
            }
            int length = this.zzcaz.length - 3;
            while (length >= 0) {
                int iZzbq = zzbq(length);
                int i = this.zzcaz[length];
                Map.Entry<?, ?> entry2 = entry;
                while (entry2 != null && this.zzcbo.zzb(entry2) > i) {
                    this.zzcbo.zza(zzywVar, entry2);
                    entry2 = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
                }
                switch ((267386880 & iZzbq) >>> 20) {
                    case 0:
                        if (zzb(t, length)) {
                            zzywVar.zza(i, zzyh.zzo(t, 1048575 & iZzbq));
                        }
                        break;
                    case 1:
                        if (zzb(t, length)) {
                            zzywVar.zza(i, zzyh.zzn(t, 1048575 & iZzbq));
                        }
                        break;
                    case 2:
                        if (zzb(t, length)) {
                            zzywVar.zzi(i, zzyh.zzl(t, 1048575 & iZzbq));
                        }
                        break;
                    case 3:
                        if (zzb(t, length)) {
                            zzywVar.zza(i, zzyh.zzl(t, 1048575 & iZzbq));
                        }
                        break;
                    case 4:
                        if (zzb(t, length)) {
                            zzywVar.zzd(i, zzyh.zzk(t, 1048575 & iZzbq));
                        }
                        break;
                    case 5:
                        if (zzb(t, length)) {
                            zzywVar.zzc(i, zzyh.zzl(t, 1048575 & iZzbq));
                        }
                        break;
                    case 6:
                        if (zzb(t, length)) {
                            zzywVar.zzg(i, zzyh.zzk(t, 1048575 & iZzbq));
                        }
                        break;
                    case 7:
                        if (zzb(t, length)) {
                            zzywVar.zzb(i, zzyh.zzm(t, 1048575 & iZzbq));
                        }
                        break;
                    case 8:
                        if (zzb(t, length)) {
                            zza(i, zzyh.zzp(t, 1048575 & iZzbq), zzywVar);
                        }
                        break;
                    case 9:
                        if (zzb(t, length)) {
                            zzywVar.zza(i, zzyh.zzp(t, 1048575 & iZzbq), zzbn(length));
                        }
                        break;
                    case 10:
                        if (zzb(t, length)) {
                            zzywVar.zza(i, (zzud) zzyh.zzp(t, 1048575 & iZzbq));
                        }
                        break;
                    case 11:
                        if (zzb(t, length)) {
                            zzywVar.zze(i, zzyh.zzk(t, 1048575 & iZzbq));
                        }
                        break;
                    case 12:
                        if (zzb(t, length)) {
                            zzywVar.zzo(i, zzyh.zzk(t, 1048575 & iZzbq));
                        }
                        break;
                    case 13:
                        if (zzb(t, length)) {
                            zzywVar.zzn(i, zzyh.zzk(t, 1048575 & iZzbq));
                        }
                        break;
                    case 14:
                        if (zzb(t, length)) {
                            zzywVar.zzj(i, zzyh.zzl(t, 1048575 & iZzbq));
                        }
                        break;
                    case 15:
                        if (zzb(t, length)) {
                            zzywVar.zzf(i, zzyh.zzk(t, 1048575 & iZzbq));
                        }
                        break;
                    case 16:
                        if (zzb(t, length)) {
                            zzywVar.zzb(i, zzyh.zzl(t, 1048575 & iZzbq));
                        }
                        break;
                    case 17:
                        if (zzb(t, length)) {
                            zzywVar.zzb(i, zzyh.zzp(t, 1048575 & iZzbq), zzbn(length));
                        }
                        break;
                    case 18:
                        zzxl.zza(this.zzcaz[length], (List<Double>) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 19:
                        zzxl.zzb(this.zzcaz[length], (List<Float>) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 20:
                        zzxl.zzc(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 21:
                        zzxl.zzd(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 22:
                        zzxl.zzh(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 23:
                        zzxl.zzf(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 24:
                        zzxl.zzk(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 25:
                        zzxl.zzn(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 26:
                        zzxl.zza(this.zzcaz[length], (List<String>) zzyh.zzp(t, 1048575 & iZzbq), zzywVar);
                        break;
                    case 27:
                        zzxl.zza(this.zzcaz[length], (List<?>) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, zzbn(length));
                        break;
                    case 28:
                        zzxl.zzb(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar);
                        break;
                    case 29:
                        zzxl.zzi(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 30:
                        zzxl.zzm(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 31:
                        zzxl.zzl(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 32:
                        zzxl.zzg(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 33:
                        zzxl.zzj(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 34:
                        zzxl.zze(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, false);
                        break;
                    case 35:
                        zzxl.zza(this.zzcaz[length], (List<Double>) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 36:
                        zzxl.zzb(this.zzcaz[length], (List<Float>) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 37:
                        zzxl.zzc(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 38:
                        zzxl.zzd(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 39:
                        zzxl.zzh(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 40:
                        zzxl.zzf(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 41:
                        zzxl.zzk(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 42:
                        zzxl.zzn(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 43:
                        zzxl.zzi(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 44:
                        zzxl.zzm(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 45:
                        zzxl.zzl(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 46:
                        zzxl.zzg(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 47:
                        zzxl.zzj(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 48:
                        zzxl.zze(this.zzcaz[length], (List) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, true);
                        break;
                    case 49:
                        zzxl.zzb(this.zzcaz[length], (List<?>) zzyh.zzp(t, 1048575 & iZzbq), zzywVar, zzbn(length));
                        break;
                    case 50:
                        zza(zzywVar, i, zzyh.zzp(t, 1048575 & iZzbq), length);
                        break;
                    case 51:
                        if (zza(t, i, length)) {
                            zzywVar.zza(i, zzf(t, 1048575 & iZzbq));
                        }
                        break;
                    case 52:
                        if (zza(t, i, length)) {
                            zzywVar.zza(i, zzg(t, 1048575 & iZzbq));
                        }
                        break;
                    case 53:
                        if (zza(t, i, length)) {
                            zzywVar.zzi(i, zzi(t, 1048575 & iZzbq));
                        }
                        break;
                    case 54:
                        if (zza(t, i, length)) {
                            zzywVar.zza(i, zzi(t, 1048575 & iZzbq));
                        }
                        break;
                    case 55:
                        if (zza(t, i, length)) {
                            zzywVar.zzd(i, zzh(t, 1048575 & iZzbq));
                        }
                        break;
                    case 56:
                        if (zza(t, i, length)) {
                            zzywVar.zzc(i, zzi(t, 1048575 & iZzbq));
                        }
                        break;
                    case 57:
                        if (zza(t, i, length)) {
                            zzywVar.zzg(i, zzh(t, 1048575 & iZzbq));
                        }
                        break;
                    case 58:
                        if (zza(t, i, length)) {
                            zzywVar.zzb(i, zzj(t, 1048575 & iZzbq));
                        }
                        break;
                    case 59:
                        if (zza(t, i, length)) {
                            zza(i, zzyh.zzp(t, 1048575 & iZzbq), zzywVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i, length)) {
                            zzywVar.zza(i, zzyh.zzp(t, 1048575 & iZzbq), zzbn(length));
                        }
                        break;
                    case 61:
                        if (zza(t, i, length)) {
                            zzywVar.zza(i, (zzud) zzyh.zzp(t, 1048575 & iZzbq));
                        }
                        break;
                    case 62:
                        if (zza(t, i, length)) {
                            zzywVar.zze(i, zzh(t, 1048575 & iZzbq));
                        }
                        break;
                    case 63:
                        if (zza(t, i, length)) {
                            zzywVar.zzo(i, zzh(t, 1048575 & iZzbq));
                        }
                        break;
                    case 64:
                        if (zza(t, i, length)) {
                            zzywVar.zzn(i, zzh(t, 1048575 & iZzbq));
                        }
                        break;
                    case 65:
                        if (zza(t, i, length)) {
                            zzywVar.zzj(i, zzi(t, 1048575 & iZzbq));
                        }
                        break;
                    case 66:
                        if (zza(t, i, length)) {
                            zzywVar.zzf(i, zzh(t, 1048575 & iZzbq));
                        }
                        break;
                    case 67:
                        if (zza(t, i, length)) {
                            zzywVar.zzb(i, zzi(t, 1048575 & iZzbq));
                        }
                        break;
                    case 68:
                        if (zza(t, i, length)) {
                            zzywVar.zzb(i, zzyh.zzp(t, 1048575 & iZzbq), zzbn(length));
                        }
                        break;
                }
                length -= 3;
                entry = entry2;
            }
            while (entry != null) {
                this.zzcbo.zza(zzywVar, entry);
                entry = itDescendingIterator.hasNext() ? (Map.Entry) itDescendingIterator.next() : null;
            }
            return;
        }
        if (this.zzcbg) {
            Iterator it = null;
            Map.Entry<?, ?> entry3 = null;
            if (this.zzcbe) {
                zzvd<T> zzvdVarZzs2 = this.zzcbo.zzs(t);
                if (!zzvdVarZzs2.isEmpty()) {
                    it = zzvdVarZzs2.iterator();
                    entry3 = (Map.Entry) it.next();
                }
            }
            int length2 = this.zzcaz.length;
            int i2 = 0;
            while (i2 < length2) {
                int iZzbq2 = zzbq(i2);
                int i3 = this.zzcaz[i2];
                Map.Entry<?, ?> entry4 = entry3;
                while (entry4 != null && this.zzcbo.zzb(entry4) <= i3) {
                    this.zzcbo.zza(zzywVar, entry4);
                    entry4 = it.hasNext() ? (Map.Entry) it.next() : null;
                }
                switch ((267386880 & iZzbq2) >>> 20) {
                    case 0:
                        if (zzb(t, i2)) {
                            zzywVar.zza(i3, zzyh.zzo(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 1:
                        if (zzb(t, i2)) {
                            zzywVar.zza(i3, zzyh.zzn(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 2:
                        if (zzb(t, i2)) {
                            zzywVar.zzi(i3, zzyh.zzl(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 3:
                        if (zzb(t, i2)) {
                            zzywVar.zza(i3, zzyh.zzl(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 4:
                        if (zzb(t, i2)) {
                            zzywVar.zzd(i3, zzyh.zzk(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 5:
                        if (zzb(t, i2)) {
                            zzywVar.zzc(i3, zzyh.zzl(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 6:
                        if (zzb(t, i2)) {
                            zzywVar.zzg(i3, zzyh.zzk(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 7:
                        if (zzb(t, i2)) {
                            zzywVar.zzb(i3, zzyh.zzm(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 8:
                        if (zzb(t, i2)) {
                            zza(i3, zzyh.zzp(t, 1048575 & iZzbq2), zzywVar);
                        }
                        break;
                    case 9:
                        if (zzb(t, i2)) {
                            zzywVar.zza(i3, zzyh.zzp(t, 1048575 & iZzbq2), zzbn(i2));
                        }
                        break;
                    case 10:
                        if (zzb(t, i2)) {
                            zzywVar.zza(i3, (zzud) zzyh.zzp(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 11:
                        if (zzb(t, i2)) {
                            zzywVar.zze(i3, zzyh.zzk(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 12:
                        if (zzb(t, i2)) {
                            zzywVar.zzo(i3, zzyh.zzk(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 13:
                        if (zzb(t, i2)) {
                            zzywVar.zzn(i3, zzyh.zzk(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 14:
                        if (zzb(t, i2)) {
                            zzywVar.zzj(i3, zzyh.zzl(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 15:
                        if (zzb(t, i2)) {
                            zzywVar.zzf(i3, zzyh.zzk(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 16:
                        if (zzb(t, i2)) {
                            zzywVar.zzb(i3, zzyh.zzl(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 17:
                        if (zzb(t, i2)) {
                            zzywVar.zzb(i3, zzyh.zzp(t, 1048575 & iZzbq2), zzbn(i2));
                        }
                        break;
                    case 18:
                        zzxl.zza(this.zzcaz[i2], (List<Double>) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 19:
                        zzxl.zzb(this.zzcaz[i2], (List<Float>) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 20:
                        zzxl.zzc(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 21:
                        zzxl.zzd(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 22:
                        zzxl.zzh(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 23:
                        zzxl.zzf(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 24:
                        zzxl.zzk(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 25:
                        zzxl.zzn(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 26:
                        zzxl.zza(this.zzcaz[i2], (List<String>) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar);
                        break;
                    case 27:
                        zzxl.zza(this.zzcaz[i2], (List<?>) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, zzbn(i2));
                        break;
                    case 28:
                        zzxl.zzb(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar);
                        break;
                    case 29:
                        zzxl.zzi(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 30:
                        zzxl.zzm(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 31:
                        zzxl.zzl(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 32:
                        zzxl.zzg(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 33:
                        zzxl.zzj(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 34:
                        zzxl.zze(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, false);
                        break;
                    case 35:
                        zzxl.zza(this.zzcaz[i2], (List<Double>) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 36:
                        zzxl.zzb(this.zzcaz[i2], (List<Float>) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 37:
                        zzxl.zzc(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 38:
                        zzxl.zzd(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 39:
                        zzxl.zzh(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 40:
                        zzxl.zzf(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 41:
                        zzxl.zzk(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 42:
                        zzxl.zzn(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 43:
                        zzxl.zzi(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 44:
                        zzxl.zzm(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 45:
                        zzxl.zzl(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 46:
                        zzxl.zzg(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 47:
                        zzxl.zzj(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 48:
                        zzxl.zze(this.zzcaz[i2], (List) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, true);
                        break;
                    case 49:
                        zzxl.zzb(this.zzcaz[i2], (List<?>) zzyh.zzp(t, 1048575 & iZzbq2), zzywVar, zzbn(i2));
                        break;
                    case 50:
                        zza(zzywVar, i3, zzyh.zzp(t, 1048575 & iZzbq2), i2);
                        break;
                    case 51:
                        if (zza(t, i3, i2)) {
                            zzywVar.zza(i3, zzf(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 52:
                        if (zza(t, i3, i2)) {
                            zzywVar.zza(i3, zzg(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 53:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzi(i3, zzi(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 54:
                        if (zza(t, i3, i2)) {
                            zzywVar.zza(i3, zzi(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 55:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzd(i3, zzh(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 56:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzc(i3, zzi(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 57:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzg(i3, zzh(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 58:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzb(i3, zzj(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 59:
                        if (zza(t, i3, i2)) {
                            zza(i3, zzyh.zzp(t, 1048575 & iZzbq2), zzywVar);
                        }
                        break;
                    case 60:
                        if (zza(t, i3, i2)) {
                            zzywVar.zza(i3, zzyh.zzp(t, 1048575 & iZzbq2), zzbn(i2));
                        }
                        break;
                    case 61:
                        if (zza(t, i3, i2)) {
                            zzywVar.zza(i3, (zzud) zzyh.zzp(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 62:
                        if (zza(t, i3, i2)) {
                            zzywVar.zze(i3, zzh(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 63:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzo(i3, zzh(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 64:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzn(i3, zzh(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 65:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzj(i3, zzi(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 66:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzf(i3, zzh(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 67:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzb(i3, zzi(t, 1048575 & iZzbq2));
                        }
                        break;
                    case 68:
                        if (zza(t, i3, i2)) {
                            zzywVar.zzb(i3, zzyh.zzp(t, 1048575 & iZzbq2), zzbn(i2));
                        }
                        break;
                }
                i2 += 3;
                entry3 = entry4;
            }
            while (entry3 != null) {
                this.zzcbo.zza(zzywVar, entry3);
                entry3 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            zza(this.zzcbn, t, zzywVar);
            return;
        }
        zzb(t, zzywVar);
    }

    private final void zzb(T t, zzyw zzywVar) throws IOException {
        int i;
        int i2;
        int i3;
        Iterator it = null;
        Map.Entry<?, ?> entry = null;
        if (this.zzcbe) {
            zzvd<T> zzvdVarZzs = this.zzcbo.zzs(t);
            if (!zzvdVarZzs.isEmpty()) {
                it = zzvdVarZzs.iterator();
                entry = (Map.Entry) it.next();
            }
        }
        int i4 = -1;
        int i5 = 0;
        int length = this.zzcaz.length;
        Unsafe unsafe = zzcay;
        int i6 = 0;
        Map.Entry<?, ?> entry2 = entry;
        while (i6 < length) {
            int iZzbq = zzbq(i6);
            int i7 = this.zzcaz[i6];
            int i8 = (267386880 & iZzbq) >>> 20;
            if (this.zzcbg || i8 > 17) {
                i = 0;
                i2 = i5;
            } else {
                int i9 = this.zzcaz[i6 + 2];
                int i10 = i9 & 1048575;
                if (i10 != i4) {
                    i3 = unsafe.getInt(t, i10);
                } else {
                    i3 = i5;
                    i10 = i4;
                }
                i = 1 << (i9 >>> 20);
                i2 = i3;
                i4 = i10;
            }
            while (entry2 != null && this.zzcbo.zzb(entry2) <= i7) {
                this.zzcbo.zza(zzywVar, entry2);
                entry2 = it.hasNext() ? (Map.Entry) it.next() : null;
            }
            long j = 1048575 & iZzbq;
            switch (i8) {
                case 0:
                    if ((i2 & i) != 0) {
                        zzywVar.zza(i7, zzyh.zzo(t, j));
                    }
                    break;
                case 1:
                    if ((i2 & i) != 0) {
                        zzywVar.zza(i7, zzyh.zzn(t, j));
                    }
                    break;
                case 2:
                    if ((i2 & i) != 0) {
                        zzywVar.zzi(i7, unsafe.getLong(t, j));
                    }
                    break;
                case 3:
                    if ((i2 & i) != 0) {
                        zzywVar.zza(i7, unsafe.getLong(t, j));
                    }
                    break;
                case 4:
                    if ((i2 & i) != 0) {
                        zzywVar.zzd(i7, unsafe.getInt(t, j));
                    }
                    break;
                case 5:
                    if ((i2 & i) != 0) {
                        zzywVar.zzc(i7, unsafe.getLong(t, j));
                    }
                    break;
                case 6:
                    if ((i2 & i) != 0) {
                        zzywVar.zzg(i7, unsafe.getInt(t, j));
                    }
                    break;
                case 7:
                    if ((i2 & i) != 0) {
                        zzywVar.zzb(i7, zzyh.zzm(t, j));
                    }
                    break;
                case 8:
                    if ((i2 & i) != 0) {
                        zza(i7, unsafe.getObject(t, j), zzywVar);
                    }
                    break;
                case 9:
                    if ((i2 & i) != 0) {
                        zzywVar.zza(i7, unsafe.getObject(t, j), zzbn(i6));
                    }
                    break;
                case 10:
                    if ((i2 & i) != 0) {
                        zzywVar.zza(i7, (zzud) unsafe.getObject(t, j));
                    }
                    break;
                case 11:
                    if ((i2 & i) != 0) {
                        zzywVar.zze(i7, unsafe.getInt(t, j));
                    }
                    break;
                case 12:
                    if ((i2 & i) != 0) {
                        zzywVar.zzo(i7, unsafe.getInt(t, j));
                    }
                    break;
                case 13:
                    if ((i2 & i) != 0) {
                        zzywVar.zzn(i7, unsafe.getInt(t, j));
                    }
                    break;
                case 14:
                    if ((i2 & i) != 0) {
                        zzywVar.zzj(i7, unsafe.getLong(t, j));
                    }
                    break;
                case 15:
                    if ((i2 & i) != 0) {
                        zzywVar.zzf(i7, unsafe.getInt(t, j));
                    }
                    break;
                case 16:
                    if ((i2 & i) != 0) {
                        zzywVar.zzb(i7, unsafe.getLong(t, j));
                    }
                    break;
                case 17:
                    if ((i2 & i) != 0) {
                        zzywVar.zzb(i7, unsafe.getObject(t, j), zzbn(i6));
                    }
                    break;
                case 18:
                    zzxl.zza(this.zzcaz[i6], (List<Double>) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 19:
                    zzxl.zzb(this.zzcaz[i6], (List<Float>) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 20:
                    zzxl.zzc(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 21:
                    zzxl.zzd(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 22:
                    zzxl.zzh(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 23:
                    zzxl.zzf(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 24:
                    zzxl.zzk(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 25:
                    zzxl.zzn(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 26:
                    zzxl.zza(this.zzcaz[i6], (List<String>) unsafe.getObject(t, j), zzywVar);
                    break;
                case 27:
                    zzxl.zza(this.zzcaz[i6], (List<?>) unsafe.getObject(t, j), zzywVar, zzbn(i6));
                    break;
                case 28:
                    zzxl.zzb(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar);
                    break;
                case 29:
                    zzxl.zzi(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 30:
                    zzxl.zzm(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 31:
                    zzxl.zzl(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 32:
                    zzxl.zzg(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 33:
                    zzxl.zzj(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 34:
                    zzxl.zze(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, false);
                    break;
                case 35:
                    zzxl.zza(this.zzcaz[i6], (List<Double>) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 36:
                    zzxl.zzb(this.zzcaz[i6], (List<Float>) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 37:
                    zzxl.zzc(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 38:
                    zzxl.zzd(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 39:
                    zzxl.zzh(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 40:
                    zzxl.zzf(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 41:
                    zzxl.zzk(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 42:
                    zzxl.zzn(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 43:
                    zzxl.zzi(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 44:
                    zzxl.zzm(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 45:
                    zzxl.zzl(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 46:
                    zzxl.zzg(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 47:
                    zzxl.zzj(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 48:
                    zzxl.zze(this.zzcaz[i6], (List) unsafe.getObject(t, j), zzywVar, true);
                    break;
                case 49:
                    zzxl.zzb(this.zzcaz[i6], (List<?>) unsafe.getObject(t, j), zzywVar, zzbn(i6));
                    break;
                case 50:
                    zza(zzywVar, i7, unsafe.getObject(t, j), i6);
                    break;
                case 51:
                    if (zza(t, i7, i6)) {
                        zzywVar.zza(i7, zzf(t, j));
                    }
                    break;
                case 52:
                    if (zza(t, i7, i6)) {
                        zzywVar.zza(i7, zzg(t, j));
                    }
                    break;
                case 53:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzi(i7, zzi(t, j));
                    }
                    break;
                case 54:
                    if (zza(t, i7, i6)) {
                        zzywVar.zza(i7, zzi(t, j));
                    }
                    break;
                case 55:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzd(i7, zzh(t, j));
                    }
                    break;
                case 56:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzc(i7, zzi(t, j));
                    }
                    break;
                case 57:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzg(i7, zzh(t, j));
                    }
                    break;
                case 58:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzb(i7, zzj(t, j));
                    }
                    break;
                case 59:
                    if (zza(t, i7, i6)) {
                        zza(i7, unsafe.getObject(t, j), zzywVar);
                    }
                    break;
                case 60:
                    if (zza(t, i7, i6)) {
                        zzywVar.zza(i7, unsafe.getObject(t, j), zzbn(i6));
                    }
                    break;
                case 61:
                    if (zza(t, i7, i6)) {
                        zzywVar.zza(i7, (zzud) unsafe.getObject(t, j));
                    }
                    break;
                case 62:
                    if (zza(t, i7, i6)) {
                        zzywVar.zze(i7, zzh(t, j));
                    }
                    break;
                case 63:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzo(i7, zzh(t, j));
                    }
                    break;
                case 64:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzn(i7, zzh(t, j));
                    }
                    break;
                case 65:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzj(i7, zzi(t, j));
                    }
                    break;
                case 66:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzf(i7, zzh(t, j));
                    }
                    break;
                case 67:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzb(i7, zzi(t, j));
                    }
                    break;
                case 68:
                    if (zza(t, i7, i6)) {
                        zzywVar.zzb(i7, unsafe.getObject(t, j), zzbn(i6));
                    }
                    break;
            }
            i6 += 3;
            i5 = i2;
        }
        Map.Entry<?, ?> entry3 = entry2;
        while (entry3 != null) {
            this.zzcbo.zza(zzywVar, entry3);
            entry3 = it.hasNext() ? (Map.Entry) it.next() : null;
        }
        zza(this.zzcbn, t, zzywVar);
    }

    private final <K, V> void zza(zzyw zzywVar, int i, Object obj, int i2) throws IOException {
        if (obj != null) {
            zzywVar.zza(i, this.zzcbp.zzad(zzbo(i2)), this.zzcbp.zzz(obj));
        }
    }

    private static <UT, UB> void zza(zzyb<UT, UB> zzybVar, T t, zzyw zzywVar) throws IOException {
        zzybVar.zza(zzybVar.zzah(t), zzywVar);
    }

    /* JADX WARN: Code duplicated, block: B:183:0x06a9  */
    /* JADX WARN: Code duplicated, block: B:184:0x06ae  */
    /* JADX WARN: Code duplicated, block: B:192:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:281:0x00e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:392:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00de A[Catch: all -> 0x010a, TRY_LEAVE, TryCatch #1 {all -> 0x010a, blocks: (B:6:0x000e, B:8:0x0016, B:10:0x001a, B:12:0x0025, B:29:0x005d, B:34:0x0066, B:35:0x006a, B:37:0x0078, B:39:0x007d, B:36:0x0071, B:48:0x009e, B:52:0x00ac, B:63:0x00d9, B:65:0x00de, B:60:0x00cc, B:73:0x00fe, B:82:0x0123, B:83:0x012f, B:84:0x0140, B:85:0x0151, B:86:0x0162, B:87:0x0173, B:88:0x0184, B:89:0x018c, B:91:0x0192, B:92:0x01b1, B:93:0x01c6, B:94:0x01d7, B:95:0x01e8, B:97:0x01f2, B:100:0x0205, B:99:0x01f8, B:101:0x020b, B:102:0x021c, B:103:0x022d, B:104:0x023e, B:105:0x024f, B:107:0x0255, B:108:0x0274, B:109:0x0289, B:110:0x0299, B:111:0x02a9, B:112:0x02b9, B:113:0x02c9, B:114:0x02d9, B:115:0x02e9, B:116:0x02f9, B:117:0x0309, B:119:0x030f, B:120:0x031f, B:121:0x032f, B:122:0x0343, B:123:0x0353, B:124:0x0363, B:125:0x037b, B:126:0x038b, B:127:0x039b, B:128:0x03ab, B:129:0x03bb, B:130:0x03cb, B:131:0x03db, B:132:0x03eb, B:133:0x03fb, B:134:0x040b, B:135:0x041b, B:136:0x042b, B:137:0x043b, B:138:0x044b, B:139:0x0463, B:140:0x0473, B:141:0x0483, B:142:0x0493, B:143:0x04a3, B:144:0x04b7, B:146:0x04ca, B:147:0x04d3, B:148:0x04e4, B:150:0x04ec, B:151:0x04fb, B:152:0x0510, B:153:0x0525, B:154:0x053a, B:155:0x054f, B:156:0x0564, B:157:0x0579, B:158:0x058e, B:159:0x05a3, B:160:0x05ab, B:162:0x05b1, B:163:0x05ce, B:164:0x05d3, B:165:0x05e7, B:166:0x05f8, B:167:0x060d, B:169:0x0617, B:172:0x062e, B:171:0x061d, B:173:0x0634, B:174:0x0649, B:175:0x065e, B:176:0x0673, B:177:0x0688), top: B:199:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ee A[LOOP:3: B:69:0x00ea->B:71:0x00ee, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // com.google.android.gms.internal.measurement.zzxj
    public final void zza(T t, zzxi zzxiVar, zzuz zzuzVar) throws Throwable {
        Throwable th;
        Object objZza;
        int i;
        Object objZzye;
        Object objZza2;
        int i2;
        Object objZzac;
        if (zzuzVar == null) {
            throw new NullPointerException();
        }
        zzyb<?, ?> zzybVar = this.zzcbn;
        zzva<?> zzvaVar = this.zzcbo;
        Object objZza3 = null;
        zzvd zzvdVarZzt = null;
        while (true) {
            try {
                int iZzve = zzxiVar.zzve();
                if (iZzve >= this.zzcbb && iZzve <= this.zzcbc) {
                    int i3 = 0;
                    int length = (this.zzcaz.length / 3) - 1;
                    while (true) {
                        if (i3 <= length) {
                            int i4 = (length + i3) >>> 1;
                            i = i4 * 3;
                            int i5 = this.zzcaz[i];
                            if (iZzve != i5) {
                                if (iZzve < i5) {
                                    length = i4 - 1;
                                } else {
                                    i3 = i4 + 1;
                                }
                            }
                        } else {
                            i = -1;
                        }
                    }
                } else {
                    i = -1;
                }
                if (i < 0) {
                    if (iZzve == Integer.MAX_VALUE) {
                        for (int i6 = this.zzcbj; i6 < this.zzcbk; i6++) {
                            objZza3 = zza((Object) t, this.zzcbi[i6], objZza3, (zzyb<UT, Object>) zzybVar);
                        }
                        if (objZza3 != null) {
                            zzybVar.zzg(t, (Object) objZza3);
                            return;
                        }
                        return;
                    }
                    Object objZza4 = !this.zzcbe ? null : zzvaVar.zza(zzuzVar, this.zzcbd, iZzve);
                    if (objZza4 != null) {
                        if (zzvdVarZzt == null) {
                            zzvdVarZzt = zzvaVar.zzt(t);
                        }
                        objZza3 = zzvaVar.zza(zzxiVar, objZza4, zzuzVar, zzvdVarZzt, objZza3, zzybVar);
                    } else {
                        zzybVar.zza(zzxiVar);
                        objZza = objZza3 == null ? zzybVar.zzai(t) : objZza3;
                        try {
                            if (!zzybVar.zza((Object) objZza, zzxiVar)) {
                                for (int i7 = this.zzcbj; i7 < this.zzcbk; i7++) {
                                    objZza = zza((Object) t, this.zzcbi[i7], objZza, (zzyb<UT, Object>) zzybVar);
                                }
                                if (objZza != null) {
                                    zzybVar.zzg(t, (Object) objZza);
                                    return;
                                }
                                return;
                            }
                            objZza3 = objZza;
                        } catch (Throwable th2) {
                            th = th2;
                            for (int i8 = this.zzcbj; i8 < this.zzcbk; i8++) {
                                objZza = zza((Object) t, this.zzcbi[i8], objZza, (zzyb<UT, Object>) zzybVar);
                            }
                            if (objZza == null) {
                                throw th;
                            }
                            zzybVar.zzg(t, (Object) objZza);
                            throw th;
                        }
                    }
                } else {
                    int iZzbq = zzbq(i);
                    switch ((267386880 & iZzbq) >>> 20) {
                        case 0:
                            zzyh.zza(t, iZzbq & 1048575, zzxiVar.readDouble());
                            zzc(t, i);
                            break;
                        case 1:
                            zzyh.zza((Object) t, iZzbq & 1048575, zzxiVar.readFloat());
                            zzc(t, i);
                            break;
                        case 2:
                            zzyh.zza((Object) t, iZzbq & 1048575, zzxiVar.zzui());
                            zzc(t, i);
                            break;
                        case 3:
                            zzyh.zza((Object) t, iZzbq & 1048575, zzxiVar.zzuh());
                            zzc(t, i);
                            break;
                        case 4:
                            zzyh.zzb(t, iZzbq & 1048575, zzxiVar.zzuj());
                            zzc(t, i);
                            break;
                        case 5:
                            zzyh.zza((Object) t, iZzbq & 1048575, zzxiVar.zzuk());
                            zzc(t, i);
                            break;
                        case 6:
                            zzyh.zzb(t, iZzbq & 1048575, zzxiVar.zzul());
                            zzc(t, i);
                            break;
                        case 7:
                            zzyh.zza(t, iZzbq & 1048575, zzxiVar.zzum());
                            zzc(t, i);
                            break;
                        case 8:
                            zza(t, iZzbq, zzxiVar);
                            zzc(t, i);
                            break;
                        case 9:
                            if (zzb(t, i)) {
                                zzyh.zza(t, iZzbq & 1048575, zzvo.zzb(zzyh.zzp(t, 1048575 & iZzbq), zzxiVar.zza(zzbn(i), zzuzVar)));
                            } else {
                                zzyh.zza(t, iZzbq & 1048575, zzxiVar.zza(zzbn(i), zzuzVar));
                                zzc(t, i);
                            }
                            break;
                        case 10:
                            zzyh.zza(t, iZzbq & 1048575, zzxiVar.zzuo());
                            zzc(t, i);
                            break;
                        case 11:
                            zzyh.zzb(t, iZzbq & 1048575, zzxiVar.zzup());
                            zzc(t, i);
                            break;
                        case 12:
                            int iZzuq = zzxiVar.zzuq();
                            zzvr zzvrVarZzbp = zzbp(i);
                            if (zzvrVarZzbp == null || zzvrVarZzbp.zzb(iZzuq)) {
                                zzyh.zzb(t, iZzbq & 1048575, iZzuq);
                                zzc(t, i);
                            } else {
                                objZza3 = zzxl.zza(iZzve, iZzuq, objZza3, (zzyb<UT, Object>) zzybVar);
                            }
                            break;
                        case 13:
                            zzyh.zzb(t, iZzbq & 1048575, zzxiVar.zzur());
                            zzc(t, i);
                            break;
                        case 14:
                            zzyh.zza((Object) t, iZzbq & 1048575, zzxiVar.zzus());
                            zzc(t, i);
                            break;
                        case 15:
                            zzyh.zzb(t, iZzbq & 1048575, zzxiVar.zzut());
                            zzc(t, i);
                            break;
                        case 16:
                            zzyh.zza((Object) t, iZzbq & 1048575, zzxiVar.zzuu());
                            zzc(t, i);
                            break;
                        case 17:
                            if (zzb(t, i)) {
                                zzyh.zza(t, iZzbq & 1048575, zzvo.zzb(zzyh.zzp(t, 1048575 & iZzbq), zzxiVar.zzb(zzbn(i), zzuzVar)));
                            } else {
                                zzyh.zza(t, iZzbq & 1048575, zzxiVar.zzb(zzbn(i), zzuzVar));
                                zzc(t, i);
                            }
                            break;
                        case 18:
                            zzxiVar.zzh(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 19:
                            zzxiVar.zzi(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 20:
                            zzxiVar.zzk(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 21:
                            zzxiVar.zzj(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 22:
                            zzxiVar.zzl(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 23:
                            zzxiVar.zzm(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 24:
                            zzxiVar.zzn(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 25:
                            zzxiVar.zzo(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 26:
                            if (zzbs(iZzbq)) {
                                zzxiVar.zzp(this.zzcbm.zza(t, iZzbq & 1048575));
                            } else {
                                zzxiVar.readStringList(this.zzcbm.zza(t, iZzbq & 1048575));
                            }
                            break;
                        case 27:
                            zzxiVar.zza(this.zzcbm.zza(t, iZzbq & 1048575), zzbn(i), zzuzVar);
                            break;
                        case 28:
                            zzxiVar.zzq(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 29:
                            zzxiVar.zzr(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 30:
                            List<Integer> listZza = this.zzcbm.zza(t, iZzbq & 1048575);
                            zzxiVar.zzs(listZza);
                            objZza3 = zzxl.zza(iZzve, listZza, zzbp(i), objZza3, zzybVar);
                            break;
                        case 31:
                            zzxiVar.zzt(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 32:
                            zzxiVar.zzu(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 33:
                            zzxiVar.zzv(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 34:
                            zzxiVar.zzw(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 35:
                            zzxiVar.zzh(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 36:
                            zzxiVar.zzi(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 37:
                            zzxiVar.zzk(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 38:
                            zzxiVar.zzj(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 39:
                            zzxiVar.zzl(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 40:
                            zzxiVar.zzm(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 41:
                            zzxiVar.zzn(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 42:
                            zzxiVar.zzo(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 43:
                            zzxiVar.zzr(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 44:
                            List<Integer> listZza2 = this.zzcbm.zza(t, iZzbq & 1048575);
                            zzxiVar.zzs(listZza2);
                            objZza3 = zzxl.zza(iZzve, listZza2, zzbp(i), objZza3, zzybVar);
                            break;
                        case 45:
                            zzxiVar.zzt(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 46:
                            zzxiVar.zzu(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 47:
                            zzxiVar.zzv(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 48:
                            zzxiVar.zzw(this.zzcbm.zza(t, iZzbq & 1048575));
                            break;
                        case 49:
                            zzxiVar.zzb(this.zzcbm.zza(t, iZzbq & 1048575), zzbn(i), zzuzVar);
                            break;
                        case 50:
                            Object objZzbo = zzbo(i);
                            long jZzbq = zzbq(i) & 1048575;
                            Object objZzp = zzyh.zzp(t, jZzbq);
                            if (objZzp == null) {
                                objZzac = this.zzcbp.zzac(objZzbo);
                                zzyh.zza(t, jZzbq, objZzac);
                            } else if (this.zzcbp.zzaa(objZzp)) {
                                objZzac = this.zzcbp.zzac(objZzbo);
                                this.zzcbp.zzc(objZzac, objZzp);
                                zzyh.zza(t, jZzbq, objZzac);
                            } else {
                                objZzac = objZzp;
                            }
                            zzxiVar.zza(this.zzcbp.zzy(objZzac), this.zzcbp.zzad(objZzbo), zzuzVar);
                            break;
                        case 51:
                            zzyh.zza(t, iZzbq & 1048575, Double.valueOf(zzxiVar.readDouble()));
                            zzb(t, iZzve, i);
                            break;
                        case 52:
                            zzyh.zza(t, iZzbq & 1048575, Float.valueOf(zzxiVar.readFloat()));
                            zzb(t, iZzve, i);
                            break;
                        case 53:
                            zzyh.zza(t, iZzbq & 1048575, Long.valueOf(zzxiVar.zzui()));
                            zzb(t, iZzve, i);
                            break;
                        case 54:
                            zzyh.zza(t, iZzbq & 1048575, Long.valueOf(zzxiVar.zzuh()));
                            zzb(t, iZzve, i);
                            break;
                        case 55:
                            zzyh.zza(t, iZzbq & 1048575, Integer.valueOf(zzxiVar.zzuj()));
                            zzb(t, iZzve, i);
                            break;
                        case 56:
                            zzyh.zza(t, iZzbq & 1048575, Long.valueOf(zzxiVar.zzuk()));
                            zzb(t, iZzve, i);
                            break;
                        case 57:
                            zzyh.zza(t, iZzbq & 1048575, Integer.valueOf(zzxiVar.zzul()));
                            zzb(t, iZzve, i);
                            break;
                        case 58:
                            zzyh.zza(t, iZzbq & 1048575, Boolean.valueOf(zzxiVar.zzum()));
                            zzb(t, iZzve, i);
                            break;
                        case 59:
                            zza(t, iZzbq, zzxiVar);
                            zzb(t, iZzve, i);
                            break;
                        case 60:
                            if (zza(t, iZzve, i)) {
                                zzyh.zza(t, iZzbq & 1048575, zzvo.zzb(zzyh.zzp(t, 1048575 & iZzbq), zzxiVar.zza(zzbn(i), zzuzVar)));
                            } else {
                                zzyh.zza(t, iZzbq & 1048575, zzxiVar.zza(zzbn(i), zzuzVar));
                                zzc(t, i);
                            }
                            zzb(t, iZzve, i);
                            break;
                        case 61:
                            zzyh.zza(t, iZzbq & 1048575, zzxiVar.zzuo());
                            zzb(t, iZzve, i);
                            break;
                        case 62:
                            zzyh.zza(t, iZzbq & 1048575, Integer.valueOf(zzxiVar.zzup()));
                            zzb(t, iZzve, i);
                            break;
                        case 63:
                            int iZzuq2 = zzxiVar.zzuq();
                            zzvr zzvrVarZzbp2 = zzbp(i);
                            if (zzvrVarZzbp2 == null || zzvrVarZzbp2.zzb(iZzuq2)) {
                                zzyh.zza(t, iZzbq & 1048575, Integer.valueOf(iZzuq2));
                                zzb(t, iZzve, i);
                            } else {
                                objZza3 = zzxl.zza(iZzve, iZzuq2, objZza3, (zzyb<UT, Object>) zzybVar);
                            }
                            break;
                        case 64:
                            zzyh.zza(t, iZzbq & 1048575, Integer.valueOf(zzxiVar.zzur()));
                            zzb(t, iZzve, i);
                            break;
                        case 65:
                            zzyh.zza(t, iZzbq & 1048575, Long.valueOf(zzxiVar.zzus()));
                            zzb(t, iZzve, i);
                            break;
                        case 66:
                            zzyh.zza(t, iZzbq & 1048575, Integer.valueOf(zzxiVar.zzut()));
                            zzb(t, iZzve, i);
                            break;
                        case 67:
                            zzyh.zza(t, iZzbq & 1048575, Long.valueOf(zzxiVar.zzuu()));
                            zzb(t, iZzve, i);
                            break;
                        case 68:
                            zzyh.zza(t, iZzbq & 1048575, zzxiVar.zzb(zzbn(i), zzuzVar));
                            zzb(t, iZzve, i);
                            break;
                        default:
                            if (objZza3 == null) {
                                try {
                                    objZzye = zzybVar.zzye();
                                } catch (zzvu e) {
                                    zzybVar.zza(zzxiVar);
                                    if (objZza3 == null) {
                                        objZza2 = zzybVar.zzai(t);
                                    } else {
                                        objZza2 = objZza3;
                                    }
                                    if (!zzybVar.zza((Object) objZza2, zzxiVar)) {
                                        for (i2 = this.zzcbj; i2 < this.zzcbk; i2++) {
                                            objZza2 = zza((Object) t, this.zzcbi[i2], objZza2, (zzyb<UT, Object>) zzybVar);
                                        }
                                        if (objZza2 != null) {
                                            zzybVar.zzg(t, (Object) objZza2);
                                            return;
                                        }
                                        return;
                                    }
                                    objZza3 = objZza2;
                                }
                            } else {
                                objZzye = objZza3;
                            }
                            try {
                                if (!zzybVar.zza((Object) objZzye, zzxiVar)) {
                                    for (int i9 = this.zzcbj; i9 < this.zzcbk; i9++) {
                                        objZzye = zza((Object) t, this.zzcbi[i9], objZzye, (zzyb<UT, Object>) zzybVar);
                                    }
                                    if (objZzye != null) {
                                        zzybVar.zzg(t, (Object) objZzye);
                                        return;
                                    }
                                    return;
                                }
                                objZza3 = objZzye;
                            } catch (zzvu e2) {
                                objZza3 = objZzye;
                                zzybVar.zza(zzxiVar);
                                if (objZza3 == null) {
                                    objZza2 = zzybVar.zzai(t);
                                } else {
                                    objZza2 = objZza3;
                                }
                                if (!zzybVar.zza((Object) objZza2, zzxiVar)) {
                                    while (i2 < this.zzcbk) {
                                        objZza2 = zza((Object) t, this.zzcbi[i2], objZza2, (zzyb<UT, Object>) zzybVar);
                                    }
                                    if (objZza2 != null) {
                                        zzybVar.zzg(t, (Object) objZza2);
                                        return;
                                    }
                                    return;
                                }
                                objZza3 = objZza2;
                            }
                            break;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                objZza = objZza3;
            }
        }
    }

    private final zzxj zzbn(int i) {
        int i2 = (i / 3) << 1;
        zzxj zzxjVar = (zzxj) this.zzcba[i2];
        if (zzxjVar == null) {
            zzxj<T> zzxjVarZzi = zzxf.zzxn().zzi((Class) this.zzcba[i2 + 1]);
            this.zzcba[i2] = zzxjVarZzi;
            return zzxjVarZzi;
        }
        return zzxjVar;
    }

    private final Object zzbo(int i) {
        return this.zzcba[(i / 3) << 1];
    }

    private final zzvr zzbp(int i) {
        return (zzvr) this.zzcba[((i / 3) << 1) + 1];
    }

    @Override // com.google.android.gms.internal.measurement.zzxj
    public final void zzu(T t) {
        for (int i = this.zzcbj; i < this.zzcbk; i++) {
            long jZzbq = zzbq(this.zzcbi[i]) & 1048575;
            Object objZzp = zzyh.zzp(t, jZzbq);
            if (objZzp != null) {
                zzyh.zza(t, jZzbq, this.zzcbp.zzab(objZzp));
            }
        }
        int length = this.zzcbi.length;
        for (int i2 = this.zzcbk; i2 < length; i2++) {
            this.zzcbm.zzb(t, this.zzcbi[i2]);
        }
        this.zzcbn.zzu(t);
        if (this.zzcbe) {
            this.zzcbo.zzu(t);
        }
    }

    private final <UT, UB> UB zza(Object obj, int i, UB ub, zzyb<UT, UB> zzybVar) {
        zzvr zzvrVarZzbp;
        int i2 = this.zzcaz[i];
        Object objZzp = zzyh.zzp(obj, zzbq(i) & 1048575);
        if (objZzp != null && (zzvrVarZzbp = zzbp(i)) != null) {
            return (UB) zza(i, i2, this.zzcbp.zzy(objZzp), zzvrVarZzbp, ub, zzybVar);
        }
        return ub;
    }

    private final <K, V, UT, UB> UB zza(int i, int i2, Map<K, V> map, zzvr zzvrVar, UB ub, zzyb<UT, UB> zzybVar) {
        zzwm<?, ?> zzwmVarZzad = this.zzcbp.zzad(zzbo(i));
        Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, V> next = it.next();
            if (!zzvrVar.zzb(((Integer) next.getValue()).intValue())) {
                if (ub == null) {
                    ub = zzybVar.zzye();
                }
                zzuk zzukVarZzam = zzud.zzam(zzwl.zza(zzwmVarZzad, next.getKey(), next.getValue()));
                try {
                    zzwl.zza(zzukVarZzam.zzuf(), zzwmVarZzad, next.getKey(), next.getValue());
                    zzybVar.zza(ub, i2, zzukVarZzam.zzue());
                    it.remove();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return ub;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26, types: [com.google.android.gms.internal.measurement.zzxj] */
    /* JADX WARN: Type inference failed for: r0v49 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.google.android.gms.internal.measurement.zzxj] */
    @Override // com.google.android.gms.internal.measurement.zzxj
    public final boolean zzaf(T t) {
        int i;
        boolean z;
        boolean z2;
        int i2 = 0;
        int i3 = -1;
        for (int i4 = 0; i4 < this.zzcbj; i4++) {
            int i5 = this.zzcbi[i4];
            int i6 = this.zzcaz[i5];
            int iZzbq = zzbq(i5);
            if (this.zzcbg) {
                i = 0;
            } else {
                int i7 = this.zzcaz[i5 + 2];
                int i8 = i7 & 1048575;
                int i9 = 1 << (i7 >>> 20);
                if (i8 != i3) {
                    i2 = zzcay.getInt(t, i8);
                    i = i9;
                    i3 = i8;
                } else {
                    i = i9;
                }
            }
            if (((268435456 & iZzbq) != 0) && !zza(t, i5, i2, i)) {
                return false;
            }
            switch ((267386880 & iZzbq) >>> 20) {
                case 9:
                case 17:
                    if (zza(t, i5, i2, i) && !zza(t, iZzbq, zzbn(i5))) {
                        return false;
                    }
                    break;
                    break;
                case 27:
                case 49:
                    List list = (List) zzyh.zzp(t, iZzbq & 1048575);
                    if (list.isEmpty()) {
                        z2 = true;
                    } else {
                        ?? Zzbn = zzbn(i5);
                        int i10 = 0;
                        while (true) {
                            if (i10 >= list.size()) {
                                z2 = true;
                            } else if (Zzbn.zzaf(list.get(i10))) {
                                i10++;
                            } else {
                                z2 = false;
                            }
                        }
                    }
                    if (!z2) {
                        return false;
                    }
                    break;
                    break;
                case 50:
                    Map<?, ?> mapZzz = this.zzcbp.zzz(zzyh.zzp(t, iZzbq & 1048575));
                    if (mapZzz.isEmpty()) {
                        z = true;
                    } else if (this.zzcbp.zzad(zzbo(i5)).zzcat.zzyp() == zzyv.MESSAGE) {
                        ?? Zzi = 0;
                        Iterator<?> it = mapZzz.values().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Object next = it.next();
                                Zzi = Zzi;
                                if (Zzi == 0) {
                                    Zzi = zzxf.zzxn().zzi(next.getClass());
                                }
                                if (!Zzi.zzaf(next)) {
                                    z = false;
                                }
                            } else {
                                z = true;
                            }
                        }
                    } else {
                        z = true;
                    }
                    if (!z) {
                        return false;
                    }
                    break;
                    break;
                case 60:
                case 68:
                    if (zza(t, i6, i5) && !zza(t, iZzbq, zzbn(i5))) {
                        return false;
                    }
                    break;
                    break;
            }
        }
        return !this.zzcbe || this.zzcbo.zzs(t).isInitialized();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean zza(Object obj, int i, zzxj zzxjVar) {
        return zzxjVar.zzaf(zzyh.zzp(obj, 1048575 & i));
    }

    private static void zza(int i, Object obj, zzyw zzywVar) throws IOException {
        if (obj instanceof String) {
            zzywVar.zzb(i, (String) obj);
        } else {
            zzywVar.zza(i, (zzud) obj);
        }
    }

    private final void zza(Object obj, int i, zzxi zzxiVar) throws IOException {
        if (zzbs(i)) {
            zzyh.zza(obj, i & 1048575, zzxiVar.zzun());
        } else if (this.zzcbf) {
            zzyh.zza(obj, i & 1048575, zzxiVar.readString());
        } else {
            zzyh.zza(obj, i & 1048575, zzxiVar.zzuo());
        }
    }

    private final int zzbq(int i) {
        return this.zzcaz[i + 1];
    }

    private final int zzbr(int i) {
        return this.zzcaz[i + 2];
    }

    private static boolean zzbs(int i) {
        return (536870912 & i) != 0;
    }

    private static <T> double zzf(T t, long j) {
        return ((Double) zzyh.zzp(t, j)).doubleValue();
    }

    private static <T> float zzg(T t, long j) {
        return ((Float) zzyh.zzp(t, j)).floatValue();
    }

    private static <T> int zzh(T t, long j) {
        return ((Integer) zzyh.zzp(t, j)).intValue();
    }

    private static <T> long zzi(T t, long j) {
        return ((Long) zzyh.zzp(t, j)).longValue();
    }

    private static <T> boolean zzj(T t, long j) {
        return ((Boolean) zzyh.zzp(t, j)).booleanValue();
    }

    private final boolean zzc(T t, T t2, int i) {
        return zzb(t, i) == zzb(t2, i);
    }

    private final boolean zza(T t, int i, int i2, int i3) {
        if (this.zzcbg) {
            return zzb(t, i);
        }
        return (i2 & i3) != 0;
    }

    private final boolean zzb(T t, int i) {
        if (this.zzcbg) {
            int iZzbq = zzbq(i);
            long j = iZzbq & 1048575;
            switch ((iZzbq & 267386880) >>> 20) {
                case 0:
                    return zzyh.zzo(t, j) != 0.0d;
                case 1:
                    return zzyh.zzn(t, j) != 0.0f;
                case 2:
                    return zzyh.zzl(t, j) != 0;
                case 3:
                    return zzyh.zzl(t, j) != 0;
                case 4:
                    return zzyh.zzk(t, j) != 0;
                case 5:
                    return zzyh.zzl(t, j) != 0;
                case 6:
                    return zzyh.zzk(t, j) != 0;
                case 7:
                    return zzyh.zzm(t, j);
                case 8:
                    Object objZzp = zzyh.zzp(t, j);
                    if (objZzp instanceof String) {
                        return !((String) objZzp).isEmpty();
                    }
                    if (objZzp instanceof zzud) {
                        return !zzud.zzbtz.equals(objZzp);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    return zzyh.zzp(t, j) != null;
                case 10:
                    return !zzud.zzbtz.equals(zzyh.zzp(t, j));
                case 11:
                    return zzyh.zzk(t, j) != 0;
                case 12:
                    return zzyh.zzk(t, j) != 0;
                case 13:
                    return zzyh.zzk(t, j) != 0;
                case 14:
                    return zzyh.zzl(t, j) != 0;
                case 15:
                    return zzyh.zzk(t, j) != 0;
                case 16:
                    return zzyh.zzl(t, j) != 0;
                case 17:
                    return zzyh.zzp(t, j) != null;
                default:
                    throw new IllegalArgumentException();
            }
        }
        int iZzbr = zzbr(i);
        return (zzyh.zzk(t, (long) (iZzbr & 1048575)) & (1 << (iZzbr >>> 20))) != 0;
    }

    private final void zzc(T t, int i) {
        if (!this.zzcbg) {
            int iZzbr = zzbr(i);
            long j = iZzbr & 1048575;
            zzyh.zzb(t, j, zzyh.zzk(t, j) | (1 << (iZzbr >>> 20)));
        }
    }

    private final boolean zza(T t, int i, int i2) {
        return zzyh.zzk(t, (long) (zzbr(i2) & 1048575)) == i;
    }

    private final void zzb(T t, int i, int i2) {
        zzyh.zzb(t, zzbr(i2) & 1048575, i);
    }
}
