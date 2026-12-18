package com.adcolony.sdk;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
class be {
    private static int a;
    private static int b;
    private static int c;
    private static int d;

    static {
        Logger.d("AdColony|SafeDK: Execution> Lcom/adcolony/sdk/be;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.f)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.f, "Lcom/adcolony/sdk/be;-><clinit>()V");
            safedk_be_clinit_c01f31bdf83f766e3b1c6de6a7b9e2c7();
            startTimeStats.stopMeasure("Lcom/adcolony/sdk/be;-><clinit>()V");
        }
    }

    be() {
    }

    static void safedk_be_clinit_c01f31bdf83f766e3b1c6de6a7b9e2c7() {
        a = 0;
        b = 0;
        c = 0;
        d = 0;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0173  */
    public static float a(View view, Context context, boolean z, boolean z2, boolean z3) {
        float f;
        if (view == null || context == null || view.getVisibility() != 0 || a(view) == 0.0f || !z) {
            return 0.0f;
        }
        if (z3 && (context instanceof Activity) && !((Activity) context).hasWindowFocus()) {
            return 0.0f;
        }
        if (view.getHeight() > 0 && view.getWidth() > 0) {
            float height = view.getHeight() * view.getWidth();
            Rect rect = new Rect();
            boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
            int[] iArr = {-1, -1};
            view.getLocationInWindow(iArr);
            int[] iArr2 = {-1, -1};
            iArr2[0] = iArr[0] + view.getWidth();
            iArr2[1] = iArr[1] + view.getHeight();
            int iA = a(context);
            int iB = b(context);
            if (iArr2[0] >= 0 && iArr2[1] >= 0 && iArr[0] <= iB && iArr[1] <= iA && ((rect.top != 0 || iArr[1] <= iA / 2) && globalVisibleRect)) {
                float fHeight = rect.height() * rect.width();
                if (fHeight > 0.0f) {
                    if (z2) {
                        try {
                            float fA = a(view, rect, fHeight, false);
                            if (fA > 0.0f && fA <= fHeight) {
                                fHeight -= fA;
                            }
                        } catch (Exception e) {
                        }
                    }
                    float f2 = (fHeight / height) * 100.0f;
                    if (f2 < 0.0f) {
                        return 0.0f;
                    }
                    if (f2 > 100.0f) {
                        return 100.0f;
                    }
                    return f2;
                }
            }
        } else if (view.getLayoutParams().height == -2) {
            int[] iArr3 = {-1, -1};
            view.getLocationInWindow(iArr3);
            int[] iArr4 = {-1, -1};
            iArr4[0] = iArr3[0] + view.getWidth();
            iArr4[1] = iArr3[1] + 1;
            Rect rect2 = new Rect(iArr3[0], iArr3[1], iArr4[0], iArr4[1]);
            int iA2 = a(context);
            int iB2 = b(context);
            if (iArr4[0] < 0 || iArr4[1] < 0 || iArr3[0] > iB2 || iArr3[1] > iA2 || (rect2.top == 0 && iArr3[1] > iA2 / 2)) {
                return 0.0f;
            }
            float fHeight2 = rect2.height() * rect2.width();
            if (z2) {
                try {
                    float fA2 = a(view, rect2, fHeight2, true);
                    if (fA2 <= 0.0f || fA2 > fHeight2) {
                        f = fHeight2;
                    } else {
                        f = fHeight2 - fA2;
                    }
                } catch (Exception e2) {
                    f = fHeight2;
                }
            } else {
                f = fHeight2;
            }
            float f3 = (f / fHeight2) * 100.0f;
            if (f3 < 0.0f) {
                return 0.0f;
            }
            if (f3 > 100.0f) {
                return 100.0f;
            }
            return f3;
        }
        return 0.0f;
    }

    static float a(View view, Rect rect, float f, boolean z) {
        View viewFindViewById;
        boolean z2;
        float f2;
        float f3;
        float fWidth;
        LinkedList<View> linkedList = new LinkedList();
        LinkedList<Rect> linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        LinkedList linkedList4 = new LinkedList();
        ArrayList arrayList = new ArrayList();
        linkedList3.add(rect);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        View rootView = view.getRootView();
        try {
            viewFindViewById = ((Activity) view.getContext()).findViewById(R.id.content);
        } catch (Exception e) {
            viewFindViewById = null;
        }
        while (viewGroup != null && viewGroup.getParent() != rootView) {
            if (viewGroup.getVisibility() == 0 && a(viewGroup) != 0.0f) {
                if (viewFindViewById == null || !z || viewGroup == viewFindViewById || (viewGroup.getLayoutParams().height != 0 && viewGroup.getLayoutParams().width != 0)) {
                    linkedList.addFirst(viewGroup);
                    viewGroup = (ViewGroup) viewGroup.getParent();
                } else {
                    return f;
                }
            } else {
                return f;
            }
        }
        if (viewGroup != null) {
            for (View view2 : linkedList) {
                ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
                if (viewGroup2 != null) {
                    if (!"viewpager".equalsIgnoreCase(viewGroup2.getClass().getSimpleName()) && (iIndexOfChild = viewGroup2.indexOfChild(view2)) < viewGroup2.getChildCount() - 1) {
                        while (true) {
                            int iIndexOfChild = iIndexOfChild + 1;
                            if (iIndexOfChild < viewGroup2.getChildCount()) {
                                View childAt = viewGroup2.getChildAt(iIndexOfChild);
                                if (!c(childAt)) {
                                    if (childAt.getVisibility() == 0 && a(childAt) != 0.0f) {
                                        linkedList4.addFirst(childAt);
                                    }
                                } else {
                                    ArrayList<View> arrayListB = b(childAt);
                                    if (arrayListB != null) {
                                        linkedList4.addAll(0, arrayListB);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    return f;
                }
            }
            Iterator it = linkedList4.iterator();
            float f4 = 0.0f;
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    f2 = f4;
                    break;
                }
                View view3 = (View) it.next();
                if (f4 >= f) {
                    z2 = false;
                    f2 = f4;
                    break;
                }
                if (view3 != null) {
                    try {
                        if (view3.getTag() == null || !((String) view3.getTag()).contains("BTN_CLOSE")) {
                        }
                    } catch (Exception e2) {
                    }
                }
                Rect rect2 = new Rect();
                if (view3.getGlobalVisibleRect(rect2)) {
                    if (z) {
                        rect2.top++;
                    }
                    if (rect2.intersect(rect)) {
                        linkedList2.add(rect2);
                        fWidth = rect2.width() * rect2.height();
                        if (fWidth >= f) {
                            z2 = true;
                            f2 = fWidth;
                            break;
                        }
                    } else {
                        fWidth = f4;
                    }
                    f4 = fWidth;
                } else {
                    continue;
                }
            }
            if (!z2) {
                if (!linkedList2.isEmpty()) {
                    if (linkedList2.size() == 1) {
                        return f2;
                    }
                    for (Rect rect3 : linkedList2) {
                        arrayList.clear();
                        arrayList.addAll(linkedList3);
                        int i = 0;
                        while (true) {
                            int i2 = i;
                            if (i2 < arrayList.size()) {
                                Rect rect4 = (Rect) arrayList.get(i2);
                                if (rect3.intersect(rect4)) {
                                    linkedList3.remove(arrayList.get(i2));
                                    for (int i3 = 1; i3 < 9; i3++) {
                                        Rect rectA = a(rect4, rect3, i3);
                                        if (rectA.height() > 0 && rectA.width() > 0) {
                                            linkedList3.add(rectA);
                                        }
                                    }
                                }
                                i = i2 + 1;
                            }
                        }
                    }
                    if (!linkedList3.isEmpty()) {
                        float fHeight = 0.0f;
                        Iterator it2 = linkedList3.iterator();
                        while (true) {
                            f3 = fHeight;
                            if (!it2.hasNext()) {
                                break;
                            }
                            Rect rect5 = (Rect) it2.next();
                            fHeight = (rect5.height() * rect5.width()) + f3;
                        }
                        if (f3 < f) {
                            return f - f3;
                        }
                    }
                }
                return f2;
            }
            return f;
        }
        return f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static Rect a(Rect rect, Rect rect2, int i) {
        Rect rect3 = new Rect();
        switch (i) {
            case 1:
                rect3.set(rect.left, rect.top, rect2.left, rect2.top);
                return rect3;
            case 2:
                rect3.set(rect2.left, rect.top, rect2.right, rect2.top);
                return rect3;
            case 3:
                rect3.set(rect2.right, rect.top, rect.right, rect2.top);
                return rect3;
            case 4:
                rect3.set(rect2.right, rect2.top, rect.right, rect2.bottom);
                return rect3;
            case 5:
                rect3.set(rect2.right, rect2.bottom, rect.right, rect.bottom);
                return rect3;
            case 6:
                rect3.set(rect2.left, rect2.bottom, rect2.right, rect.bottom);
                return rect3;
            case 7:
                rect3.set(rect.left, rect2.bottom, rect2.left, rect.bottom);
                return rect3;
            case 8:
                rect3.set(rect.left, rect2.top, rect2.left, rect2.bottom);
                return rect3;
            default:
                return rect3;
        }
    }

    @SuppressLint({"NewApi"})
    static float a(View view) {
        if (view == null) {
            return 0.0f;
        }
        if (a() < 11) {
            return 1.0f;
        }
        return view.getAlpha();
    }

    private static ArrayList<View> b(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view.getVisibility() != 0 || a(view) == 0.0f) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        ArrayList<View> arrayList = new ArrayList<>();
        linkedList.add((ViewGroup) view);
        ListIterator listIterator = linkedList.listIterator();
        while (listIterator.hasNext()) {
            ViewGroup viewGroup = (ViewGroup) listIterator.next();
            listIterator.remove();
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0 && a(childAt) != 0.0f) {
                    if (childAt instanceof ViewGroup) {
                        if (c(childAt)) {
                            listIterator.add((ViewGroup) childAt);
                            listIterator.previous();
                        } else {
                            arrayList.add(childAt);
                        }
                    } else if (!c(childAt)) {
                        arrayList.add(childAt);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @SuppressLint({"NewApi"})
    private static boolean c(View view) {
        if (view == null) {
            return false;
        }
        return view.getBackground() == null || (a() > 18 && view.getBackground().getAlpha() == 0);
    }

    @SuppressLint({"NewApi"})
    public static int a(Context context) {
        int i;
        int height;
        if (context == null) {
            i = -1;
        } else {
            i = context.getResources().getConfiguration().orientation;
        }
        if (i == 2 && a > 0) {
            return a;
        }
        if (i == 1 && c > 0) {
            return c;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
            if (a() >= 13) {
                height = a.a(windowManager);
            } else {
                height = windowManager.getDefaultDisplay().getHeight();
            }
            if (i == 2) {
                a = height;
                return height;
            }
            if (i == 1) {
                c = height;
                return height;
            }
            return height;
        } catch (Exception e) {
            return 0;
        }
    }

    @SuppressLint({"NewApi"})
    public static int b(Context context) {
        int i;
        int width;
        if (context == null) {
            i = -1;
        } else {
            i = context.getResources().getConfiguration().orientation;
        }
        if (i == 2 && b > 0) {
            return b;
        }
        if (i == 1 && d > 0) {
            return d;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getApplicationContext().getSystemService("window");
            if (a() >= 13) {
                width = b.a(windowManager);
            } else {
                width = windowManager.getDefaultDisplay().getWidth();
            }
            if (i == 2) {
                b = width;
                return width;
            }
            if (i == 1) {
                d = width;
                return width;
            }
            return width;
        } catch (Exception e) {
            return 0;
        }
    }

    public static int a() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class b {
        private b() {
        }

        @SuppressLint({"NewApi"})
        public static int a(WindowManager windowManager) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            return point.x;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class a {
        private a() {
        }

        @SuppressLint({"NewApi"})
        public static int a(WindowManager windowManager) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getSize(point);
            return point.y;
        }
    }
}
