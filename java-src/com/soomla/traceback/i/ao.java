package com.soomla.traceback.i;

import android.app.Activity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class ao {

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static int f927;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static int[] f928;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static int f929;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private Map<a, c> f930 = new HashMap();

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/ao;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/ao;-><clinit>()V");
            safedk_ao_clinit_ef75e1e1936a83280de368dc314adc27();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/ao;-><clinit>()V");
        }
    }

    static void safedk_ao_clinit_ef75e1e1936a83280de368dc314adc27() {
        f929 = 0;
        f927 = 1;
        f928 = new int[]{-236548707, -1412697761, -476374085, -252402315, 1985327844, 126106851, -205136693, -1920089275, -252833259, 1706915421, -745036969, 1126470392, -1298777825, 989046799, -1550934932, 1438363925, -1468793407, 608935359};
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public final <T> ObjectField<T> m766(Object obj, ObjectFieldChecker objectFieldChecker, FieldGetter fieldGetter, List<String> list, int i, boolean z) {
        a aVar = new a(obj.getClass(), objectFieldChecker.getClass(), fieldGetter.getClass(), list, i);
        c cVar = this.f930.get(aVar);
        if (cVar != null) {
            int i2 = f927 + 63;
            f929 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            ObjectField<T> objectFieldM762 = m762(obj, cVar);
            switch (objectFieldM762 != null ? (char) 0 : '7') {
                case 0:
                    if (m760(objectFieldChecker, objectFieldM762)) {
                        int i3 = f927 + 103;
                        f929 = i3 % 128;
                        if (i3 % 2 != 0) {
                        }
                        return objectFieldM762;
                    }
                default:
                    this.f930.remove(aVar);
                    int i4 = f927 + 43;
                    f929 = i4 % 128;
                    if (i4 % 2 != 0) {
                    }
                    break;
            }
        }
        c cVar2 = new c(this, (byte) 0);
        ObjectField<T> objectFieldM761 = m761(obj, objectFieldChecker, fieldGetter, list, i, 0, z, new HashSet(), cVar2);
        switch (objectFieldM761 != null ? 'L' : '*') {
            case '*':
                break;
            default:
                this.f930.put(aVar, cVar2);
                break;
        }
        return objectFieldM761;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x002c. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0047. Please report as an issue. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static <T> ObjectField<T> m762(Object obj, c cVar) {
        Field next;
        int i = f927 + 123;
        f929 = i % 128;
        if (i % 2 != 0) {
        }
        try {
            Iterator<Field> it = cVar.m769().iterator();
            Object obj2 = null;
            Object obj3 = obj;
            Field field = null;
            while (it.hasNext()) {
                int i2 = f927 + 73;
                f929 = i2 % 128;
                switch (i2 % 2 != 0 ? '?' : '\\') {
                    case '\\':
                        next = it.next();
                        if (!WeakReference.class.isAssignableFrom(next.getType())) {
                            Object obj4 = obj3;
                            field = next;
                            obj3 = field.get(obj3);
                            obj2 = obj4;
                        } else {
                            field = next;
                            obj3 = ((WeakReference) field.get(obj)).get();
                            int i3 = f929 + 49;
                            f927 = i3 % 128;
                            obj2 = i3 % 2 == 0 ? obj3 : obj3;
                        }
                        break;
                    default:
                        next = it.next();
                        boolean zIsAssignableFrom = WeakReference.class.isAssignableFrom(next.getType());
                        Object obj5 = null;
                        super.hashCode();
                        switch (zIsAssignableFrom ? 'X' : (char) 17) {
                            case 17:
                                Object obj6 = obj3;
                                field = next;
                                obj3 = field.get(obj3);
                                obj2 = obj6;
                                break;
                            default:
                                field = next;
                                obj3 = ((WeakReference) field.get(obj)).get();
                                int i4 = f929 + 49;
                                f927 = i4 % 128;
                                if (i4 % 2 == 0) {
                                }
                                break;
                        }
                        break;
                }
            }
            return s.m1210().m1219(field, obj2);
        } catch (Exception e2) {
            LogUtils.LogError(m763(new int[]{-1713423999, 1130611582, -590451357, -708876852, -1293551969, 1112557908, -1069649397, -1144482694, 483248735, -818720693}, 19).intern(), m763(new int[]{1339785534, -1970432181, 549238057, -1464902157, 1834156148, -817928137, 1612738757, -422792388, -2013057870, -311564164, 623355654, -467964449, -971367552, 1220606953, 769589577, -390511656, -773067683, -2061717690}, 35).intern(), e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e1 A[Catch: IllegalAccessException -> 0x0113, Throwable -> 0x014d, FALL_THROUGH, TRY_ENTER, TryCatch #0 {IllegalAccessException -> 0x0113, blocks: (B:25:0x0055, B:27:0x006f, B:29:0x0079, B:33:0x008b, B:34:0x008e, B:36:0x00a2, B:39:0x00c8, B:40:0x00cb, B:44:0x00e1, B:47:0x00f1, B:49:0x00f6), top: B:66:0x0055, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f6 A[Catch: IllegalAccessException -> 0x0113, Throwable -> 0x014d, TRY_LEAVE, TryCatch #0 {IllegalAccessException -> 0x0113, blocks: (B:25:0x0055, B:27:0x006f, B:29:0x0079, B:33:0x008b, B:34:0x008e, B:36:0x00a2, B:39:0x00c8, B:40:0x00cb, B:44:0x00e1, B:47:0x00f1, B:49:0x00f6), top: B:66:0x0055, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x018e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0196  */
    /* JADX WARN: Switch 'out' block B:44:0x00e1 for B:33:0x008b already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private <T> ObjectField<T> m761(Object obj, ObjectFieldChecker objectFieldChecker, FieldGetter fieldGetter, List<String> list, int i, int i2, boolean z, Set<Object> set, c cVar) {
        char c2;
        ObjectField<T> objectFieldM761;
        char c3;
        if (i2 != i) {
            int i3 = f929 + 121;
            f927 = i3 % 128;
            if (i3 % 2 == 0) {
            }
            if (obj != null && !set.contains(obj)) {
                int i4 = f927 + 65;
                f929 = i4 % 128;
                if (i4 % 2 != 0) {
                    Object[] objArr = null;
                    int length = objArr.length;
                    if (i2 > 0) {
                        if (obj instanceof Activity) {
                            c3 = '!';
                        } else {
                            c3 = '6';
                        }
                        switch (c3) {
                        }
                    }
                } else if (i2 > 0) {
                    if (obj instanceof Activity) {
                        c3 = '!';
                    } else {
                        c3 = '6';
                    }
                    switch (c3) {
                    }
                }
                set.add(obj);
                try {
                    for (Field field : fieldGetter.get(obj)) {
                        try {
                            field.setAccessible(true);
                            cVar.m768(field);
                            e eVar = new e(field, obj);
                            if (m760(objectFieldChecker, eVar)) {
                                return eVar;
                            }
                            if (!(field.get(obj) instanceof WeakReference) || ((WeakReference) field.get(obj)).get() == null) {
                                if (m764(field.get(obj), list)) {
                                    c2 = '[';
                                } else {
                                    c2 = '\n';
                                }
                                switch (c2) {
                                    case '[':
                                        objectFieldM761 = m761(field.get(obj), objectFieldChecker, fieldGetter, list, i, i2 + 1, z, set, cVar);
                                        break;
                                    default:
                                        objectFieldM761 = null;
                                        break;
                                }
                            } else {
                                switch (z ? '.' : '%') {
                                    default:
                                        if (m764(((WeakReference) field.get(obj)).get(), list)) {
                                            objectFieldM761 = m761(((WeakReference) field.get(obj)).get(), objectFieldChecker, fieldGetter, list, i, i2 + 1, z, set, cVar);
                                            break;
                                        }
                                    case '%':
                                        if (m764(field.get(obj), list)) {
                                            c2 = '[';
                                        } else {
                                            c2 = '\n';
                                        }
                                        switch (c2) {
                                            case '[':
                                                objectFieldM761 = m761(field.get(obj), objectFieldChecker, fieldGetter, list, i, i2 + 1, z, set, cVar);
                                                break;
                                            default:
                                                objectFieldM761 = null;
                                                break;
                                        }
                                        break;
                                }
                            }
                            switch (objectFieldM761 != null ? 'A' : (char) 17) {
                                case 'A':
                                    int i5 = f927 + 29;
                                    f929 = i5 % 128;
                                    if (i5 % 2 == 0) {
                                        return objectFieldM761;
                                    }
                                    Object[] objArr2 = null;
                                    int length2 = objArr2.length;
                                    return objectFieldM761;
                                default:
                                    cVar.m767(field);
                                    int i6 = f929 + 31;
                                    f927 = i6 % 128;
                                    if (i6 % 2 == 0) {
                                    }
                                    break;
                            }
                        } catch (IllegalAccessException e2) {
                            LogUtils.LogError(m763(new int[]{-1713423999, 1130611582, -590451357, -708876852, -1293551969, 1112557908, -1069649397, -1144482694, 483248735, -818720693}, 19).intern(), new StringBuilder().append(m763(new int[]{1339785534, -1970432181, -813116687, 1476707010}, 7).intern()).append(e2.getLocalizedMessage()).toString());
                        }
                    }
                } catch (Throwable th) {
                    LogUtils.LogError(m763(new int[]{-1713423999, 1130611582, -590451357, -708876852, -1293551969, 1112557908, -1069649397, -1144482694, 483248735, -818720693}, 19).intern(), m763(new int[]{1339785534, -1970432181, 549238057, -1464902157, 1834156148, -817928137, 1612738757, -422792388, -2013057870, -311564164, 623355654, -467964449, -483598050, -1559747393}, 25).intern(), th);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean m760(ObjectFieldChecker objectFieldChecker, ObjectField objectField) {
        int i = f929 + 99;
        f927 = i % 128;
        if (i % 2 == 0) {
        }
        try {
            boolean zCheck = objectFieldChecker.check(objectField);
            int i2 = f927 + 1;
            f929 = i2 % 128;
            if (i2 % 2 != 0) {
            }
            return zCheck;
        } catch (Exception e2) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0031  */
    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:59:0x0114  */
    /* JADX WARN: Code duplicated, block: B:60:0x011b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0131  */
    /* JADX WARN: Code duplicated, block: B:64:0x0135  */
    /* JADX WARN: Code duplicated, block: B:67:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x0147  */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    /* JADX WARN: Code duplicated, block: B:71:0x014e  */
    /* JADX WARN: Code duplicated, block: B:74:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x003f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0035 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0035 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static boolean m764(Object obj, List<String> list) throws IllegalAccessException {
        Iterator<String> it;
        char c2;
        int i;
        char c3;
        Package r0;
        int i2;
        int i3;
        char c4;
        char c5;
        String next;
        int i4;
        int i5 = f929 + 7;
        f927 = i5 % 128;
        switch (i5 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                if (obj != null) {
                    if (list.isEmpty()) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                c2 = 1;
                            } else {
                                c2 = 0;
                            }
                            switch (c2) {
                                case 1:
                                    next = it.next();
                                    if (!next.equals("") || (obj.getClass().getPackage() != null && !obj.getClass().getPackage().getName().equals(""))) {
                                        if (!next.equals("")) {
                                            i4 = f927 + 119;
                                            f929 = i4 % 128;
                                            if (i4 % 2 != 0) {
                                            }
                                            if (obj.getClass().getName().startsWith(next)) {
                                            }
                                        }
                                        break;
                                    }
                                    return true;
                                default:
                                    if (!ao.class.getName().startsWith(m763(new int[]{543086610, 803693995, 52417534, -1482344327, -1692717316, 7542255}, 10).intern())) {
                                        i = f927 + 5;
                                        f929 = i % 128;
                                        if (i % 2 != 0) {
                                            c3 = 'Q';
                                        } else {
                                            c3 = '9';
                                        }
                                        switch (c3) {
                                            case 'Q':
                                                r0 = ao.class.getPackage();
                                                Object[] objArr = null;
                                                int length = objArr.length;
                                                if (r0 == null) {
                                                    if (obj.getClass().getPackage() != null) {
                                                        c5 = 1;
                                                    } else {
                                                        c5 = 0;
                                                    }
                                                    switch (c5) {
                                                        case 1:
                                                            break;
                                                        default:
                                                            return true;
                                                    }
                                                }
                                                if (ao.class.getPackage() != null) {
                                                    i3 = f929 + 37;
                                                    f927 = i3 % 128;
                                                    if (i3 % 2 == 0) {
                                                        c4 = '2';
                                                    } else {
                                                        c4 = ' ';
                                                    }
                                                    switch (c4) {
                                                        case ' ':
                                                            if (ao.class.getPackage().equals(obj.getClass().getPackage())) {
                                                                return true;
                                                            }
                                                            break;
                                                        default:
                                                            int i6 = 78 / 0;
                                                            if (ao.class.getPackage().equals(obj.getClass().getPackage())) {
                                                                return true;
                                                            }
                                                            break;
                                                    }
                                                }
                                                i2 = f927 + 57;
                                                f929 = i2 % 128;
                                                if (i2 % 2 != 0) {
                                                    return false;
                                                }
                                                int i7 = 9 / 0;
                                                return false;
                                            default:
                                                if (ao.class.getPackage() == null) {
                                                    if (obj.getClass().getPackage() != null) {
                                                        c5 = 1;
                                                    } else {
                                                        c5 = 0;
                                                    }
                                                    switch (c5) {
                                                        case 1:
                                                            break;
                                                        default:
                                                            return true;
                                                    }
                                                }
                                                if (ao.class.getPackage() != null) {
                                                    i3 = f929 + 37;
                                                    f927 = i3 % 128;
                                                    if (i3 % 2 == 0) {
                                                        c4 = '2';
                                                    } else {
                                                        c4 = ' ';
                                                    }
                                                    switch (c4) {
                                                        case ' ':
                                                            if (ao.class.getPackage().equals(obj.getClass().getPackage())) {
                                                                return true;
                                                            }
                                                            break;
                                                        default:
                                                            int i8 = 78 / 0;
                                                            if (ao.class.getPackage().equals(obj.getClass().getPackage())) {
                                                                return true;
                                                            }
                                                            break;
                                                    }
                                                }
                                                i2 = f927 + 57;
                                                f929 = i2 % 128;
                                                if (i2 % 2 != 0) {
                                                    return false;
                                                }
                                                int i9 = 9 / 0;
                                                return false;
                                        }
                                    }
                                    break;
                            }
                        }
                    } else {
                        return true;
                    }
                }
                break;
            default:
                int i10 = 29 / 0;
                if (obj != null) {
                    if (list.isEmpty()) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                c2 = 1;
                            } else {
                                c2 = 0;
                            }
                            switch (c2) {
                                case 1:
                                    next = it.next();
                                    if (!next.equals("")) {
                                        if (!next.equals("")) {
                                            i4 = f927 + 119;
                                            f929 = i4 % 128;
                                            if (i4 % 2 != 0) {
                                            }
                                            if (obj.getClass().getName().startsWith(next)) {
                                            }
                                        }
                                        break;
                                    } else {
                                        if (!next.equals("")) {
                                            i4 = f927 + 119;
                                            f929 = i4 % 128;
                                            if (i4 % 2 != 0) {
                                            }
                                            if (obj.getClass().getName().startsWith(next)) {
                                            }
                                        }
                                        break;
                                    }
                                    return true;
                                default:
                                    if (!ao.class.getName().startsWith(m763(new int[]{543086610, 803693995, 52417534, -1482344327, -1692717316, 7542255}, 10).intern())) {
                                        i = f927 + 5;
                                        f929 = i % 128;
                                        if (i % 2 != 0) {
                                            c3 = 'Q';
                                        } else {
                                            c3 = '9';
                                        }
                                        switch (c3) {
                                            case 'Q':
                                                r0 = ao.class.getPackage();
                                                Object[] objArr2 = null;
                                                int length2 = objArr2.length;
                                                if (r0 == null) {
                                                    if (obj.getClass().getPackage() != null) {
                                                        c5 = 1;
                                                    } else {
                                                        c5 = 0;
                                                    }
                                                    switch (c5) {
                                                        case 1:
                                                            break;
                                                        default:
                                                            return true;
                                                    }
                                                }
                                                if (ao.class.getPackage() != null) {
                                                    i3 = f929 + 37;
                                                    f927 = i3 % 128;
                                                    if (i3 % 2 == 0) {
                                                        c4 = '2';
                                                    } else {
                                                        c4 = ' ';
                                                    }
                                                    switch (c4) {
                                                        case ' ':
                                                            if (ao.class.getPackage().equals(obj.getClass().getPackage())) {
                                                                return true;
                                                            }
                                                            break;
                                                        default:
                                                            int i11 = 78 / 0;
                                                            if (ao.class.getPackage().equals(obj.getClass().getPackage())) {
                                                                return true;
                                                            }
                                                            break;
                                                    }
                                                }
                                                i2 = f927 + 57;
                                                f929 = i2 % 128;
                                                if (i2 % 2 != 0) {
                                                    return false;
                                                }
                                                int i12 = 9 / 0;
                                                return false;
                                            default:
                                                if (ao.class.getPackage() == null) {
                                                    if (obj.getClass().getPackage() != null) {
                                                        c5 = 1;
                                                    } else {
                                                        c5 = 0;
                                                    }
                                                    switch (c5) {
                                                        case 1:
                                                            break;
                                                        default:
                                                            return true;
                                                    }
                                                }
                                                if (ao.class.getPackage() != null) {
                                                    i3 = f929 + 37;
                                                    f927 = i3 % 128;
                                                    if (i3 % 2 == 0) {
                                                        c4 = '2';
                                                    } else {
                                                        c4 = ' ';
                                                    }
                                                    switch (c4) {
                                                        case ' ':
                                                            if (ao.class.getPackage().equals(obj.getClass().getPackage())) {
                                                                return true;
                                                            }
                                                            break;
                                                        default:
                                                            int i13 = 78 / 0;
                                                            if (ao.class.getPackage().equals(obj.getClass().getPackage())) {
                                                                return true;
                                                            }
                                                            break;
                                                    }
                                                }
                                                i2 = f927 + 57;
                                                f929 = i2 % 128;
                                                if (i2 % 2 != 0) {
                                                    return false;
                                                }
                                                int i14 = 9 / 0;
                                                return false;
                                        }
                                    }
                                    break;
                            }
                        }
                    } else {
                        return true;
                    }
                }
                break;
        }
        int i15 = f929 + 11;
        f927 = i15 % 128;
        if (i15 % 2 == 0) {
        }
        return false;
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final <T> ObjectField<T> m765(Field field, Object obj) {
        e eVar = new e(field, obj);
        int i = f927 + 17;
        f929 = i % 128;
        if (i % 2 != 0) {
        }
        return eVar;
    }

    /* JADX INFO: loaded from: classes2.dex */
    class e<T> implements ObjectField<T> {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private Field f939;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private Object f941;

        e(Field field, Object obj) {
            this.f939 = field;
            this.f941 = obj;
        }

        @Override // com.soomla.traceback.ObjectField
        public final T getValue() {
            try {
                return (T) this.f939.get(this.f941);
            } catch (Exception e) {
                return null;
            }
        }

        @Override // com.soomla.traceback.ObjectField
        public final void setValue(T t) {
            try {
                this.f939.set(this.f941, t);
            } catch (Exception e) {
            }
        }

        @Override // com.soomla.traceback.ObjectField
        public final Field getField() {
            return this.f939;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class a {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private Class f932;

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        private Class<? extends FieldGetter> f933;

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        private Class<? extends ObjectFieldChecker> f934;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private List<String> f935;

        /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
        private int f936;

        a(Class cls, Class<? extends ObjectFieldChecker> cls2, Class<? extends FieldGetter> cls3, List<String> list, int i) {
            this.f932 = cls;
            this.f934 = cls2;
            this.f933 = cls3;
            this.f935 = list;
            this.f936 = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f936 != aVar.f936) {
                return false;
            }
            if (this.f932 == null ? aVar.f932 != null : !this.f932.equals(aVar.f932)) {
                return false;
            }
            if (this.f934 == null ? aVar.f934 != null : !this.f934.equals(aVar.f934)) {
                return false;
            }
            if (this.f933 == null ? aVar.f933 != null : !this.f933.equals(aVar.f933)) {
                return false;
            }
            if (this.f935 != null) {
                return this.f935.equals(aVar.f935);
            }
            return aVar.f935 == null;
        }

        public final int hashCode() {
            return (((((this.f933 != null ? this.f933.hashCode() : 0) + (((this.f934 != null ? this.f934.hashCode() : 0) + ((this.f932 != null ? this.f932.hashCode() : 0) * 31)) * 31)) * 31) + (this.f935 != null ? this.f935.hashCode() : 0)) * 31) + this.f936;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    class c {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private List<Field> f937;

        private c() {
            this.f937 = new ArrayList();
        }

        /* synthetic */ c(ao aoVar, byte b) {
            this();
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final void m768(Field field) {
            this.f937.add(field);
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final void m767(Field field) {
            this.f937.remove(field);
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final List<Field> m769() {
            return this.f937;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0021 for B:8:0x0025 already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m763(int[] iArr, int i) {
        int i2 = f927 + 19;
        f929 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length << 1];
        int[] iArr2 = (int[]) f928.clone();
        int i3 = 0;
        while (true) {
            switch (i3 < iArr.length ? (char) 0 : (char) 1) {
                case 0:
                    int i4 = f929 + 23;
                    f927 = i4 % 128;
                    if (i4 % 2 == 0) {
                    }
                    cArr[0] = (char) (iArr[i3] >> 16);
                    cArr[1] = (char) iArr[i3];
                    cArr[2] = (char) (iArr[i3 + 1] >> 16);
                    cArr[3] = (char) iArr[i3 + 1];
                    h.m1114(cArr, iArr2, false);
                    cArr2[i3 << 1] = cArr[0];
                    cArr2[(i3 << 1) + 1] = cArr[1];
                    cArr2[(i3 << 1) + 2] = cArr[2];
                    cArr2[(i3 << 1) + 3] = cArr[3];
                    i3 += 2;
                    break;
            }
            return new String(cArr2, 0, i);
        }
    }
}
