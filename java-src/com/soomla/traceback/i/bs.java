package com.soomla.traceback.i;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.soomla.traceback.FieldGetter;
import com.soomla.traceback.ObjectField;
import com.soomla.traceback.ObjectFieldChecker;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class bs {

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private static int f1349;

    /* JADX INFO: renamed from: ʼ, reason: contains not printable characters */
    private static boolean f1350;

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static b f1351;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static boolean f1352;

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private static char[] f1353;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static int f1354;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static b f1355;

    /* JADX INFO: renamed from: ॱॱ, reason: contains not printable characters */
    private static int f1356;

    /* JADX INFO: renamed from: ᐝ, reason: contains not printable characters */
    private static boolean f1357;

    static {
        Logger.d("Soomla|SafeDK: Execution> Lcom/soomla/traceback/i/bs;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.soomla")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.soomla", "Lcom/soomla/traceback/i/bs;-><clinit>()V");
            safedk_bs_clinit_ee14766fff9d084af718fd010ca5608e();
            startTimeStats.stopMeasure("Lcom/soomla/traceback/i/bs;-><clinit>()V");
        }
    }

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static ObjectField<WebViewClient> m1017(WebView webView, af afVar) {
        m1029(webView.getContext(), afVar);
        ObjectField<WebViewClient> objectFieldM1025 = m1025(webView, new AnonymousClass3(), f1351, afVar);
        int i = f1349 + 53;
        f1356 = i % 128;
        switch (i % 2 == 0 ? '\f' : (char) 18) {
            case '\f':
                Object[] objArr = null;
                int length = objArr.length;
            default:
                return objectFieldM1025;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static ObjectField<WebChromeClient> m1026(WebView webView, af afVar) {
        m1029(webView.getContext(), afVar);
        ObjectField<WebChromeClient> objectFieldM1025 = m1025(webView, new AnonymousClass4(), f1355, afVar);
        int i = f1349 + 91;
        f1356 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            default:
                int i2 = 7 / 0;
            case 1:
                return objectFieldM1025;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static void m1029(Context context, af afVar) {
        Object[] objArr = null;
        int i = f1349 + 55;
        f1356 = i % 128;
        switch (i % 2 == 0 ? (char) 0 : (char) 1) {
            case 0:
                boolean z = f1352;
                int length = objArr.length;
                if (z) {
                    f1352 = false;
                    try {
                        WebView webView = new WebView(context);
                        as asVar = new as(null, null);
                        webView.setWebViewClient(asVar);
                        aq aqVar = new aq(null, null);
                        webView.setWebChromeClient(aqVar);
                        f1351 = m1027(webView, asVar, new AnonymousClass3(), afVar);
                        f1355 = m1027(webView, aqVar, new AnonymousClass4(), afVar);
                    } catch (Throwable th) {
                        bo.m976(m1018(null, "\u008e\u008d\u0088\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0082\u0081", null, 127).intern(), m1018(null, "\u008e\u008c\u0095\u0089\u0088\u008d\u0092\u0086\u0090\u0089\u0095\u0095\u0088\u0086\u0090\u0091\u0097\u0086\u0096\u0095\u0088\u0094\u0092\u0089\u0093\u0092\u0086\u0090\u0091\u0090\u0090\u008f", null, 127).intern(), th, false);
                    }
                }
                break;
            default:
                if (f1352) {
                    f1352 = false;
                    WebView webView2 = new WebView(context);
                    as asVar2 = new as(null, null);
                    webView2.setWebViewClient(asVar2);
                    aq aqVar2 = new aq(null, null);
                    webView2.setWebChromeClient(aqVar2);
                    f1351 = m1027(webView2, asVar2, new AnonymousClass3(), afVar);
                    f1355 = m1027(webView2, aqVar2, new AnonymousClass4(), afVar);
                }
                break;
        }
        int i2 = f1356 + 93;
        f1349 = i2 % 128;
        switch (i2 % 2 == 0 ? (char) 0 : (char) 1) {
            case 1:
                int i3 = 88 / 0;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0065  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static <T> b m1027(WebView webView, T t, ObjectFieldChecker objectFieldChecker, af afVar) {
        Object obj = null;
        Object[] objArr = 0;
        b bVar = new b((byte) 0);
        ObjectField<T> objectFieldM1215 = s.m1210().m1215(webView, objectFieldChecker, new AnonymousClass2(), afVar.m637(), afVar.m634(), true);
        switch (objectFieldM1215 != null ? '!' : '&') {
            case '&':
                break;
            default:
                T value = objectFieldM1215.getValue();
                switch (value == t ? 'J' : '+') {
                    case 'J':
                        bVar.m1032();
                        break;
                    default:
                        ObjectField<T> objectFieldM1216 = s.m1210().m1215(value, objectFieldChecker, new AnonymousClass2(), afVar.m635(), afVar.m629(), true);
                        switch (objectFieldM1216 != null ? '/' : 'S') {
                            case 'S':
                                break;
                            default:
                                int i = f1356 + 35;
                                f1349 = i % 128;
                                switch (i % 2 != 0 ? (char) 1 : (char) 0) {
                                    case 0:
                                        switch (objectFieldM1216.getValue() != t ? (byte) 1 : (byte) 0) {
                                            case 0:
                                                bVar.m1031();
                                                break;
                                        }
                                        break;
                                    default:
                                        T value2 = objectFieldM1216.getValue();
                                        int length = (objArr == true ? 1 : 0).length;
                                        if (value2 == t) {
                                            bVar.m1031();
                                        }
                                        break;
                                }
                                break;
                        }
                        break;
                }
                break;
        }
        int i2 = f1349 + 117;
        f1356 = i2 % 128;
        if (i2 % 2 != 0) {
            return bVar;
        }
        super.hashCode();
        return bVar;
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.bs$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass2 implements FieldGetter {
        AnonymousClass2() {
        }

        @Override // com.soomla.traceback.FieldGetter
        public final Field[] get(Object obj) {
            return bt.m1088(obj, true);
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.bs$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass3 implements ObjectFieldChecker {
        AnonymousClass3() {
        }

        @Override // com.soomla.traceback.ObjectFieldChecker
        public final boolean check(ObjectField objectField) {
            return WebViewClient.class.equals(objectField.getField().getType());
        }
    }

    /* JADX INFO: renamed from: com.soomla.traceback.i.bs$4, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    static class AnonymousClass4 implements ObjectFieldChecker {
        AnonymousClass4() {
        }

        @Override // com.soomla.traceback.ObjectFieldChecker
        public final boolean check(ObjectField objectField) {
            return WebChromeClient.class.equals(objectField.getField().getType());
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    public static <E extends View> E m1016(Activity activity, Class<E> cls, int i, String str) {
        Object[] objArr = null;
        Object[] objArr2 = 0;
        int i2 = f1356 + 105;
        f1349 = i2 % 128;
        if (i2 % 2 != 0) {
        }
        List listM1023 = m1023(activity, cls, i, str, true, false, null);
        switch (listM1023 != null ? '\t' : (char) 24) {
            case '\t':
                int i3 = f1349 + 39;
                f1356 = i3 % 128;
                if (i3 % 2 == 0) {
                    int size = listM1023.size();
                    int length = objArr.length;
                    switch (size <= 0 ? (char) 0 : (char) 1) {
                        case 0:
                            break;
                        default:
                            return (E) listM1023.get(0);
                    }
                } else {
                    switch (listM1023.size() > 0 ? ' ' : (char) 22) {
                        case 22:
                            break;
                        default:
                            return (E) listM1023.get(0);
                    }
                }
                break;
        }
        int i4 = f1349 + 47;
        f1356 = i4 % 128;
        if (i4 % 2 != 0) {
            return null;
        }
        super.hashCode();
        return null;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static <E extends View> List<E> m1020(Activity activity, Class<E> cls, boolean z, List<Integer> list) {
        int i = f1349 + 123;
        f1356 = i % 128;
        if (i % 2 == 0) {
        }
        List<E> listM1023 = m1023(activity, cls, -1, null, false, z, list);
        int i2 = f1356 + 115;
        f1349 = i2 % 128;
        switch (i2 % 2 != 0 ? '_' : 'N') {
            case '_':
                int i3 = 86 / 0;
            default:
                return listM1023;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0042  */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static <E extends View> List<E> m1023(Activity activity, Class<E> cls, int i, String str, boolean z, boolean z2, List<Integer> list) {
        List listM1024;
        ArrayList arrayList;
        ArrayList arrayList2 = null;
        if (i != -1) {
            View viewFindViewById = activity.findViewById(i);
            if (cls.isInstance(viewFindViewById)) {
                arrayList2 = new ArrayList();
                arrayList2.add(viewFindViewById);
                switch (z ? '(' : '5') {
                    case '5':
                        break;
                    default:
                        return arrayList2;
                }
            }
            List listM1019 = m1019(viewFindViewById, cls, str, z, z2, list);
            switch (listM1019 != null ? (char) 1 : (char) 0) {
                case 0:
                    break;
                default:
                    int i2 = f1349 + 121;
                    f1356 = i2 % 128;
                    switch (i2 % 2 == 0 ? (char) 1 : (char) 0) {
                        case 0:
                            if (arrayList2 == null) {
                                arrayList = new ArrayList();
                            } else {
                                arrayList = arrayList2;
                            }
                            break;
                        default:
                            Object[] objArr = null;
                            int length = objArr.length;
                            if (arrayList2 != null) {
                                arrayList = arrayList2;
                            } else {
                                arrayList = new ArrayList();
                            }
                            break;
                    }
                    arrayList.addAll(listM1019);
                    arrayList2 = arrayList;
                    break;
            }
            if (arrayList2 != null) {
                int i3 = f1356 + 15;
                f1349 = i3 % 128;
                if (i3 % 2 != 0) {
                }
                if (arrayList2.size() > 0 && z) {
                    int i4 = f1356 + 65;
                    f1349 = i4 % 128;
                    switch (i4 % 2 != 0 ? ' ' : '0') {
                        case ' ':
                            Object[] objArr2 = null;
                            int length2 = objArr2.length;
                            return arrayList2;
                        default:
                            return arrayList2;
                    }
                }
            }
        }
        View viewFindViewById2 = activity.findViewById(R.id.content);
        if (viewFindViewById2 == null || (listM1024 = m1024(viewFindViewById2, cls, str, z, z2, list)) == null) {
            return arrayList2;
        }
        ArrayList arrayList3 = arrayList2 == null ? new ArrayList() : arrayList2;
        arrayList3.addAll(listM1024);
        return arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    /* JADX WARN: Code duplicated, block: B:22:0x004f  */
    /* JADX WARN: Code duplicated, block: B:25:0x000b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:5:0x0007  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private static <E extends android.view.View> java.util.List<E> m1024(android.view.View r6, java.lang.Class<E> r7, java.lang.String r8, boolean r9, boolean r10, java.util.List<java.lang.Integer> r11) {
        /*
            r0 = r6
        L1:
            android.view.ViewParent r1 = r0.getParent()
            if (r1 == 0) goto L4f
            r1 = 1
        L8:
            switch(r1) {
                case 1: goto L35;
                default: goto Lb;
            }
        Lb:
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            java.util.List r0 = m1019(r0, r1, r2, r3, r4, r5)
            return r0
        L15:
            android.view.ViewParent r1 = r0.getParent()
            boolean r1 = r1 instanceof android.view.ViewGroup
            if (r1 == 0) goto L4c
            r1 = 49
        L1f:
            switch(r1) {
                case 19: goto Lb;
                default: goto L22;
            }
        L22:
            android.view.ViewParent r0 = r0.getParent()
            android.view.View r0 = (android.view.View) r0
            int r1 = com.soomla.traceback.i.bs.f1356
            int r1 = r1 + 91
            int r2 = r1 % 128
            com.soomla.traceback.i.bs.f1349 = r2
            int r1 = r1 % 2
            if (r1 == 0) goto L1
            goto L1
        L35:
            int r1 = com.soomla.traceback.i.bs.f1349
            int r1 = r1 + 103
            int r2 = r1 % 128
            com.soomla.traceback.i.bs.f1356 = r2
            int r1 = r1 % 2
            if (r1 != 0) goto L15
            android.view.ViewParent r1 = r0.getParent()
            boolean r1 = r1 instanceof android.view.ViewGroup
            r2 = 0
            int r2 = r2.length
            if (r1 == 0) goto Lb
            goto L22
        L4c:
            r1 = 19
            goto L1f
        L4f:
            r1 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.soomla.traceback.i.bs.m1024(android.view.View, java.lang.Class, java.lang.String, boolean, boolean, java.util.List):java.util.List");
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public static <E extends View> E m1022(View view, Class<E> cls, boolean z) {
        Object obj = null;
        int i = f1349 + 77;
        f1356 = i % 128;
        if (i % 2 == 0) {
        }
        List listM1019 = m1019(view, cls, null, true, z, null);
        switch (listM1019 == null ? (char) 0 : (char) 1) {
            case 0:
                break;
            default:
                if (!listM1019.isEmpty()) {
                    E e = (E) listM1019.get(0);
                    int i2 = f1356 + 109;
                    f1349 = i2 % 128;
                    switch (i2 % 2 != 0 ? 'B' : (char) 15) {
                        case 'B':
                            super.hashCode();
                            return e;
                        default:
                            return e;
                    }
                }
                break;
        }
        return null;
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    public static <E extends View> List<E> m1028(View view, Class<E> cls, boolean z, List<Integer> list) {
        List<E> listM1019;
        Object obj = null;
        int i = f1356 + 39;
        f1349 = i % 128;
        switch (i % 2 != 0 ? (char) 1 : (char) 0) {
            case 1:
                listM1019 = m1019(view, cls, null, true, z, list);
                break;
            default:
                listM1019 = m1019(view, cls, null, false, z, list);
                break;
        }
        int i2 = f1349 + 93;
        f1356 = i2 % 128;
        switch (i2 % 2 != 0 ? (char) 0 : (char) 1) {
            default:
                super.hashCode();
            case 0:
                return listM1019;
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public static <E extends View> List<E> m1019(View view, Class<E> cls, String str, boolean z, boolean z2, List<Integer> list) {
        int i;
        ArrayList arrayList = null;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                int i3 = f1356 + 99;
                f1349 = i3 % 128;
                if (i3 % 2 != 0) {
                }
                View childAt = viewGroup.getChildAt(i2);
                switch (m1021(childAt, cls, str, list) ? (char) 1 : (char) 0) {
                    case 0:
                        List listM1019 = m1019(childAt, cls, str, z, z2, list);
                        switch (listM1019 != null ? (char) 1 : (char) 14) {
                            case 14:
                                break;
                            default:
                                int i4 = f1356 + 9;
                                f1349 = i4 % 128;
                                if (i4 % 2 != 0) {
                                }
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.addAll(listM1019);
                                break;
                        }
                        if (arrayList != null) {
                            int i5 = f1356 + 109;
                            f1349 = i5 % 128;
                            if (i5 % 2 != 0) {
                            }
                            switch (arrayList.size() > 0 ? (char) 0 : (char) 1) {
                                case 1:
                                    continue;
                                default:
                                    int i6 = f1349 + 85;
                                    f1356 = i6 % 128;
                                    if (i6 % 2 == 0) {
                                    }
                                    if (z) {
                                    }
                                    break;
                            }
                        } else {
                            continue;
                        }
                        break;
                    default:
                        int i7 = f1349 + 95;
                        f1356 = i7 % 128;
                        if (i7 % 2 == 0) {
                        }
                        if (arrayList == null) {
                            ArrayList arrayList2 = new ArrayList();
                            int i8 = f1349 + 1;
                            f1356 = i8 % 128;
                            if (i8 % 2 == 0) {
                            }
                            arrayList = arrayList2;
                        }
                        arrayList.add(childAt);
                        if (!z) {
                            switch (z2 ? (char) 0 : (char) 1) {
                                case 1:
                                    break;
                                default:
                                    int i9 = f1349 + 53;
                                    f1356 = i9 % 128;
                                    if (i9 % 2 == 0) {
                                    }
                                    List listM10110 = m1019(childAt, cls, str, z, z2, list);
                                    if (listM10110 != null) {
                                        int i10 = f1349 + 101;
                                        f1356 = i10 % 128;
                                        if (i10 % 2 == 0) {
                                        }
                                        arrayList.addAll(listM10110);
                                    }
                                    break;
                            }
                        } else {
                            break;
                        }
                        break;
                }
            }
            i = f1356 + 23;
            f1349 = i % 128;
            if (i % 2 != 0) {
            }
        } else {
            i = f1356 + 23;
            f1349 = i % 128;
            if (i % 2 != 0) {
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Failed to find 'out' block for switch in B:24:0x005f. Please report as an issue. */
    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static <E extends View> boolean m1021(View view, Class<E> cls, String str, List<Integer> list) {
        boolean z;
        if (!cls.isInstance(view)) {
            return false;
        }
        switch (list != null ? (char) 20 : (char) 30) {
            case 20:
                int i = f1356 + 85;
                f1349 = i % 128;
                switch (i % 2 != 0 ? 'B' : 'D') {
                    case 'B':
                        boolean zIsEmpty = list.isEmpty();
                        Object obj = null;
                        super.hashCode();
                        if (!zIsEmpty) {
                            z = false;
                            break;
                        }
                        break;
                    default:
                        switch (list.isEmpty() ? (char) 1 : (char) 0) {
                            case 1:
                                break;
                            default:
                                z = false;
                                break;
                        }
                        break;
                }
            default:
                int i2 = f1349 + 123;
                f1356 = i2 % 128;
                if (i2 % 2 == 0) {
                }
                z = true;
                break;
        }
        if (!z) {
            int i3 = f1349 + 17;
            f1356 = i3 % 128;
            if (i3 % 2 == 0) {
            }
            if (!list.contains(Integer.valueOf(view.getId()))) {
                return false;
            }
        }
        switch (str != null ? (char) 1 : (char) 0) {
            case 0:
                return true;
            default:
                int i4 = f1356 + 101;
                f1349 = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 43 / 0;
                    return view.getClass().getName().startsWith(str);
                }
                switch (view.getClass().getName().startsWith(str) ? ';' : ']') {
                    case ']':
                        return false;
                    default:
                        return true;
                }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static class b {

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        private boolean f1358;

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        private boolean f1359;

        private b() {
            this.f1359 = false;
            this.f1358 = false;
        }

        /* synthetic */ b(byte b) {
            this();
        }

        /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
        final boolean m1033() {
            return this.f1359;
        }

        /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
        final void m1032() {
            this.f1359 = true;
        }

        /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
        final boolean m1030() {
            return this.f1358;
        }

        /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
        final void m1031() {
            this.f1358 = true;
        }
    }

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private static <T> ObjectField<T> m1025(WebView webView, ObjectFieldChecker objectFieldChecker, b bVar, af afVar) {
        boolean z;
        try {
            switch (!bVar.m1033() ? (char) 1 : (char) 0) {
                case 1:
                    if (!bVar.m1030()) {
                        z = false;
                        break;
                    }
                default:
                    z = true;
                    break;
            }
            if (z) {
                ObjectField<T> objectFieldM1215 = s.m1210().m1215(webView, objectFieldChecker, new AnonymousClass2(), afVar.m637(), afVar.m634(), true);
                if (!bVar.m1030()) {
                    return objectFieldM1215;
                }
                int i = f1356 + 91;
                f1349 = i % 128;
                if (i % 2 != 0) {
                }
                switch (objectFieldM1215 != null ? (char) 1 : (char) 0) {
                    case 0:
                        return objectFieldM1215;
                    default:
                        T value = objectFieldM1215.getValue();
                        switch (value.getClass().equals(objectFieldM1215.getField().getType()) ? (char) 0 : (char) 1) {
                            case 1:
                                return s.m1210().m1215(value, objectFieldChecker, new AnonymousClass2(), afVar.m635(), afVar.m629(), true);
                            default:
                                int i2 = f1356 + 101;
                                f1349 = i2 % 128;
                                if (i2 % 2 != 0) {
                                }
                                return objectFieldM1215;
                        }
                }
                bo.m976(m1018(null, "\u008e\u008d\u0088\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0082\u0081", null, 127).intern(), m1018(null, "\u0098\u008d\u0089\u0088\u0097\u0086\u008c\u0095\u0089\u0088\u008d\u0092\u0086\u0096\u0095\u0088\u008c\u008c\u0089\u0096\u0086\u0090\u0091\u0090\u0090\u008f", null, 127).intern(), th, false);
            }
        } catch (Throwable th) {
            bo.m976(m1018(null, "\u008e\u008d\u0088\u008c\u008b\u008a\u0089\u0088\u0087\u0086\u0085\u0084\u0083\u0082\u0082\u0081", null, 127).intern(), m1018(null, "\u0098\u008d\u0089\u0088\u0097\u0086\u008c\u0095\u0089\u0088\u008d\u0092\u0086\u0096\u0095\u0088\u008c\u008c\u0089\u0096\u0086\u0090\u0091\u0090\u0090\u008f", null, 127).intern(), th, false);
        }
        return null;
    }

    static void safedk_bs_clinit_ee14766fff9d084af718fd010ca5608e() {
        byte b2 = 0;
        f1349 = 0;
        f1356 = 1;
        f1353 = new char[]{176, 172, 170, 169, 158, '}', 179, 198, 194, 212, 178, 209, 201, 208, 162, 207, 204, 192, 197, 200, 203, 196, 195, 193};
        f1357 = true;
        f1350 = true;
        f1354 = 93;
        f1352 = true;
        f1351 = new b(b2);
        f1355 = new b(b2);
        int i = f1356 + 23;
        f1349 = i % 128;
        if (i % 2 != 0) {
        }
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private static String m1018(int[] iArr, String str, String str2, int i) throws UnsupportedEncodingException {
        char[] charArray;
        byte[] bytes;
        int i2 = 0;
        int i3 = f1356 + 105;
        f1349 = i3 % 128;
        if (i3 % 2 != 0) {
        }
        switch (str2 != null ? 'D' : '\"') {
            case '\"':
                charArray = str2;
                break;
            default:
                charArray = str2.toCharArray();
                break;
        }
        char[] cArr = charArray;
        if (str != null) {
            int i4 = f1356 + 69;
            f1349 = i4 % 128;
            if (i4 % 2 != 0) {
            }
            bytes = str.getBytes("ISO-8859-1");
        } else {
            bytes = str;
        }
        byte[] bArr = bytes;
        char[] cArr2 = f1353;
        int i5 = f1354;
        if (f1357) {
            int length = bArr.length;
            char[] cArr3 = new char[length];
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = f1356 + 31;
                f1349 = i7 % 128;
                if (i7 % 2 != 0) {
                }
                cArr3[i6] = (char) (cArr2[bArr[(length - 1) - i6] + i] - i5);
            }
            String str3 = new String(cArr3);
            int i8 = f1349 + 29;
            f1356 = i8 % 128;
            switch (i8 % 2 == 0 ? (char) 0 : (char) 1) {
                case 1:
                    return str3;
                default:
                    Object obj = null;
                    super.hashCode();
                    return str3;
            }
        }
        if (f1350) {
            int i9 = f1349 + 13;
            f1356 = i9 % 128;
            if (i9 % 2 == 0) {
            }
            int length2 = cArr.length;
            char[] cArr4 = new char[length2];
            while (i2 < length2) {
                int i10 = f1349 + 9;
                f1356 = i10 % 128;
                if (i10 % 2 == 0) {
                }
                cArr4[i2] = (char) (cArr2[cArr[(length2 - 1) - i2] - i] - i5);
                i2++;
            }
            return new String(cArr4);
        }
        int length3 = iArr.length;
        char[] cArr5 = new char[length3];
        while (true) {
            switch (i2 < length3 ? 'E' : '_') {
                case '_':
                    return new String(cArr5);
                default:
                    cArr5[i2] = (char) (cArr2[iArr[(length3 - 1) - i2] - i] - i5);
                    i2++;
                    break;
            }
        }
    }
}
