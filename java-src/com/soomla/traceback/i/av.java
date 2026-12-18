package com.soomla.traceback.i;

import android.os.Build;
import android.view.View;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.LogUtils;
import com.soomla.traceback.SafeRunnable;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class av {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f1018;

    /* JADX INFO: renamed from: ʽ, reason: contains not printable characters */
    private static char[] f1019;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static Field f1020;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static Class f1021;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static Object f1022;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static int f1023;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private List<View> f1024 = new ArrayList();

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private List<d> f1025 = new ArrayList();

    public interface d {
        /* JADX INFO: renamed from: ˏ */
        void mo726(View view);

        /* JADX INFO: renamed from: ॱ */
        void mo727(View view);
    }

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/av;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/av;-><clinit>()V");
            safedk_av_clinit_d4f577af82f54253047ac4a0afea2e7a();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/av;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ List m827() {
        List<View> listM832;
        int i = f1018 + 67;
        f1023 = i % 128;
        switch (i % 2 == 0 ? '%' : '-') {
            case '-':
                listM832 = m832();
                break;
            default:
                listM832 = m832();
                int i2 = 59 / 0;
                break;
        }
        int i3 = f1023 + 73;
        f1018 = i3 % 128;
        switch (i3 % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                Object obj = null;
                super.hashCode();
            default:
                return listM832;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ List m828(av avVar) {
        int i = f1018 + 21;
        f1023 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                int i2 = 89 / 0;
                break;
        }
        return avVar.f1025;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    static /* synthetic */ List m833(av avVar) {
        int i = f1018 + 53;
        f1023 = i % 128;
        if (i % 2 == 0) {
        }
        List<View> list = avVar.f1024;
        int i2 = f1023 + 39;
        f1018 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        return list;
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.av$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    final class AnonymousClass2 extends SafeRunnable {

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private /* synthetic */ d f1027;

        AnonymousClass2(d dVar) {
            this.f1027 = dVar;
        }

        @Override // com.soomla.traceback.i.w
        public final void safeRun() {
            Iterator it = av.m833(av.this).iterator();
            while (it.hasNext()) {
                this.f1027.mo727((View) it.next());
            }
            av.m828(av.this).add(this.f1027);
            if (av.m828(av.this).size() == 1) {
                av.m830(av.this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x007f A[Catch: Throwable -> 0x00c5, TryCatch #0 {Throwable -> 0x00c5, blocks: (B:3:0x0005, B:5:0x000b, B:8:0x0011, B:23:0x007b, B:25:0x007f, B:28:0x00bc, B:27:0x0083, B:37:0x0113, B:9:0x0014, B:13:0x0024, B:15:0x0028, B:18:0x0065, B:17:0x002c), top: B:42:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0083 A[Catch: Throwable -> 0x00c5, TryCatch #0 {Throwable -> 0x00c5, blocks: (B:3:0x0005, B:5:0x000b, B:8:0x0011, B:23:0x007b, B:25:0x007f, B:28:0x00bc, B:27:0x0083, B:37:0x0113, B:9:0x0014, B:13:0x0024, B:15:0x0028, B:18:0x0065, B:17:0x002c), top: B:42:0x0005 }] */
    /* JADX WARN: Failed to find 'out' block for switch in B:36:0x0110. Please report as an issue. */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static List<View> m832() {
        try {
            if (Build.VERSION.SDK_INT >= 14) {
                switch (Build.VERSION.SDK_INT < 17 ? 'V' : '*') {
                    case 'V':
                        int i = f1023 + 1;
                        f1018 = i % 128;
                        switch (i % 2 != 0 ? (char) 0 : (char) 1) {
                            case 1:
                                if (f1021 == null) {
                                    Class<?> cls = Class.forName(m826(new int[]{0, 30, 0, 18}, true, "\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000").intern());
                                    f1021 = cls;
                                    f1022 = cls.getMethod(m826(new int[]{30, 10, 149, 7}, true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001").intern(), new Class[0]).invoke(null, new Object[0]);
                                } else if (f1022 == null) {
                                    Class<?> cls2 = Class.forName(m826(new int[]{0, 30, 0, 18}, true, "\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000").intern());
                                    f1021 = cls2;
                                    f1022 = cls2.getMethod(m826(new int[]{30, 10, 149, 7}, true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001").intern(), new Class[0]).invoke(null, new Object[0]);
                                }
                                break;
                            default:
                                Class cls3 = f1021;
                                Object obj = null;
                                super.hashCode();
                                if (cls3 == null) {
                                    Class<?> cls4 = Class.forName(m826(new int[]{0, 30, 0, 18}, true, "\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000").intern());
                                    f1021 = cls4;
                                    f1022 = cls4.getMethod(m826(new int[]{30, 10, 149, 7}, true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001").intern(), new Class[0]).invoke(null, new Object[0]);
                                } else if (f1022 == null) {
                                    Class<?> cls5 = Class.forName(m826(new int[]{0, 30, 0, 18}, true, "\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000").intern());
                                    f1021 = cls5;
                                    f1022 = cls5.getMethod(m826(new int[]{30, 10, 149, 7}, true, "\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001").intern(), new Class[0]).invoke(null, new Object[0]);
                                }
                                break;
                        }
                        return m829(f1021, f1022);
                }
                return new ArrayList();
            }
            if (Build.VERSION.SDK_INT >= 17) {
                int i2 = f1023 + 83;
                f1018 = i2 % 128;
                if (i2 % 2 != 0) {
                }
                if (f1021 == null || f1022 == null) {
                    Class<?> cls6 = Class.forName(m826(new int[]{40, 32, 0, 17}, false, "\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000").intern());
                    f1021 = cls6;
                    f1022 = cls6.getMethod(m826(new int[]{72, 11, 0, 4}, true, "\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001").intern(), new Class[0]).invoke(null, new Object[0]);
                }
                List<View> listM829 = m829(f1021, f1022);
                int i3 = f1023 + 1;
                f1018 = i3 % 128;
                if (i3 % 2 != 0) {
                }
                return listM829;
            }
        } catch (Throwable th) {
            LogUtils.LogDebug(m826(new int[]{83, 20, 0, 0}, true, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000").intern(), new StringBuilder().append(m826(new int[]{103, 35, 81, 15}, false, "\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000").intern()).append(th.getLocalizedMessage()).toString());
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static List<View> m829(Class cls, Object obj) throws Exception {
        if (f1020 == null) {
            Field declaredField = cls.getDeclaredField(m826(new int[]{TsExtractor.TS_STREAM_TYPE_DTS, 6, 155, 4}, false, "\u0000\u0000\u0000\u0000\u0000\u0001").intern());
            f1020 = declaredField;
            declaredField.setAccessible(true);
        }
        Object obj2 = f1020.get(obj);
        switch (obj2 instanceof List ? '-' : 'F') {
            case 'F':
                if (!(obj2 instanceof View[])) {
                    return new ArrayList();
                }
                int i = f1023 + 65;
                f1018 = i % 128;
                if (i % 2 != 0) {
                }
                return Arrays.asList((View[]) f1020.get(obj));
            default:
                int i2 = f1018 + 17;
                f1023 = i2 % 128;
                switch (i2 % 2 == 0 ? 'U' : 'T') {
                    case 'T':
                        return (List) f1020.get(obj);
                    default:
                        List<View> list = (List) f1020.get(obj);
                        Object[] objArr = null;
                        int length = objArr.length;
                        return list;
                }
        }
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m830(av avVar) {
        final ArrayList arrayList = new ArrayList(avVar.f1024);
        s.m1210().m1216(new FrameListener() { // from class: com.soomla.traceback.i.av.3
            @Override // com.soomla.traceback.FrameListener
            public final void onFrameChanged() {
                List listM827 = av.m827();
                arrayList.clear();
                for (int i = 0; i < av.m833(av.this).size(); i++) {
                    arrayList.add(av.m833(av.this).get(i));
                }
                for (int i2 = 0; i2 < listM827.size(); i2++) {
                    View view = (View) listM827.get(i2);
                    arrayList.remove(view);
                    if (!av.m833(av.this).contains(view)) {
                        av.m833(av.this).add(view);
                        av.m831(av.this, view);
                    }
                }
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    View view2 = (View) arrayList.get(i3);
                    av.m833(av.this).remove(view2);
                    av.m825(av.this, view2);
                }
                arrayList.clear();
            }
        });
        int i = f1018 + 41;
        f1023 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                break;
            default:
                Object obj = null;
                super.hashCode();
                break;
        }
    }

    /* JADX WARN: Switch 'out' block B:5:0x0012 for B:8:0x001a already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    static /* synthetic */ void m831(av avVar, View view) {
        int i = f1023 + 57;
        f1018 = i % 128;
        if (i % 2 != 0) {
        }
        Iterator<d> it = avVar.f1025.iterator();
        while (true) {
            switch (it.hasNext() ? '`' : 'B') {
                case 'B':
                    break;
                default:
                    int i2 = f1023 + 51;
                    f1018 = i2 % 128;
                    if (i2 % 2 != 0) {
                    }
                    it.next().mo727(view);
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Switch 'out' block B:6:0x0018 for B:9:0x001f already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    static /* synthetic */ void m825(av avVar, View view) {
        Iterator<d> it = avVar.f1025.iterator();
        int i = f1023 + 103;
        f1018 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
        }
        while (true) {
            switch (it.hasNext() ? (char) 1 : (char) 0) {
                case 1:
                    int i2 = f1023 + 63;
                    f1018 = i2 % 128;
                    if (i2 % 2 != 0) {
                        it.next().mo726(view);
                        Object[] objArr = null;
                        int length = objArr.length;
                    } else {
                        it.next().mo726(view);
                    }
                    break;
            }
            return;
        }
    }

    static void safedk_av_clinit_d4f577af82f54253047ac4a0afea2e7a() {
        f1018 = 0;
        f1023 = 1;
        f1019 = new char[]{'7', 'i', 'i', 'k', '`', 'B', 'R', 'n', 'g', 'o', 'R', 'I', 'f', 'l', 'p', 'k', 'i', 'g', 'f', 'n', 'n', '[', ']', 'k', 'f', 'd', 'g', 'g', 'W', 'b', '{', 248, 250, 233, 241, 257, 251, 258, 261, 261, '7', 'i', 'i', 's', 'b', 'W', 'g', 'g', 'd', 'f', 'k', '\\', 'Y', 'm', 'h', 'a', 'f', 'f', 'g', 'i', 'k', 'p', 'l', 'f', 'I', 'R', 'o', 'g', 'n', 'R', 'B', '`', '$', '^', 'l', 'f', 'f', 'd', 'h', 'g', 'j', 's', 'p', '9', 'k', 'f', 'd', 'g', 'g', 'W', 'b', 's', 'i', 'i', 'k', '`', ';', '0', 'F', 'L', 'N', 'O', 'Q', 'O', 168, 184, 184, 181, 183, 188, 154, 156, 192, 184, 191, 198, 167, '~', 131, 172, 195, 193, 193, 154, 148, 183, 189, 197, 191, 188, 187, 148, 140, 177, 188, 186, 186, 196, 130, 258, 265, 272, 267, 252};
        int i = f1023 + 41;
        f1018 = i % 128;
        switch (i % 2 == 0 ? (char) 1 : (char) 0) {
            case 1:
                break;
            default:
                Object[] objArr = null;
                int length = objArr.length;
                break;
        }
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static String m826(int[] iArr, boolean z, String str) throws UnsupportedEncodingException {
        byte[] bytes;
        char[] cArr;
        char[] cArr2;
        int i;
        char c;
        int i2 = f1023 + 25;
        f1018 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        switch (str != null ? '\f' : 'Q') {
            case 'Q':
                bytes = str;
                break;
            default:
                int i3 = f1023 + 9;
                f1018 = i3 % 128;
                if (i3 % 2 != 0) {
                }
                bytes = str.getBytes("ISO-8859-1");
                break;
        }
        byte[] bArr = bytes;
        int i4 = iArr[0];
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr3 = new char[i5];
        System.arraycopy(f1019, i4, cArr3, 0, i5);
        switch (bArr != null ? '\r' : '4') {
            case '4':
                cArr = cArr3;
                break;
            default:
                int i8 = f1018 + 57;
                f1023 = i8 % 128;
                if (i8 % 2 == 0) {
                    cArr2 = new char[i5];
                    i = 1;
                    c = 1;
                } else {
                    cArr2 = new char[i5];
                    i = 0;
                    c = 0;
                }
                while (i < i5) {
                    if (bArr[i] == 1) {
                        cArr2[i] = (char) (((cArr3[i] << 1) + 1) - c);
                    } else {
                        cArr2[i] = (char) ((cArr3[i] << 1) - c);
                    }
                    c = cArr2[i];
                    i++;
                }
                cArr = cArr2;
                break;
        }
        if (i7 > 0) {
            char[] cArr4 = new char[i5];
            System.arraycopy(cArr, 0, cArr4, 0, i5);
            System.arraycopy(cArr4, 0, cArr, i5 - i7, i7);
            System.arraycopy(cArr4, i7, cArr, 0, i5 - i7);
        }
        if (z) {
            char[] cArr5 = new char[i5];
            for (int i9 = 0; i9 < i5; i9++) {
                cArr5[i9] = cArr[(i5 - i9) - 1];
            }
            int i10 = f1023 + 45;
            f1018 = i10 % 128;
            if (i10 % 2 != 0) {
            }
            cArr = cArr5;
        }
        if (i6 > 0) {
            int i11 = f1018 + 73;
            f1023 = i11 % 128;
            if (i11 % 2 == 0) {
            }
            for (int i12 = 0; i12 < i5; i12++) {
                cArr[i12] = (char) (cArr[i12] - iArr[2]);
            }
        }
        return new String(cArr);
    }
}
