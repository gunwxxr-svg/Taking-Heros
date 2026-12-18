package com.google.ads.interactivemedia.v3.impl.data;

import android.view.View;
import com.google.obf.is;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes.dex */
@is(a = d.class)
public abstract class a {

    /* JADX INFO: renamed from: com.google.ads.interactivemedia.v3.impl.data.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IMASDK */
    @is(a = e.class)
    public static abstract class AbstractC0071a {
        public abstract int height();

        public abstract int left();

        public abstract int top();

        public abstract int width();

        public static AbstractC0071a create(int i, int i2, int i3, int i4) {
            return new e(i, i2, i3, i4);
        }

        public static AbstractC0071a createFromLocationOnScreen(View view) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return create(iArr[0], iArr[1], view.getHeight(), view.getWidth());
        }
    }

    /* JADX INFO: compiled from: IMASDK */
    /* JADX INFO: loaded from: classes3.dex */
    public interface b {
        b appState(String str);

        a build();

        b eventId(String str);

        b nativeTime(long j);

        b nativeViewAttached(boolean z);

        b nativeViewBounds(AbstractC0071a abstractC0071a);

        b nativeViewHidden(boolean z);

        b nativeViewVisibleBounds(AbstractC0071a abstractC0071a);

        b nativeVolume(double d);

        b queryId(String str);

        b vastEvent(String str);
    }

    public abstract String appState();

    public abstract String eventId();

    public abstract long nativeTime();

    public abstract boolean nativeViewAttached();

    public abstract AbstractC0071a nativeViewBounds();

    public abstract boolean nativeViewHidden();

    public abstract AbstractC0071a nativeViewVisibleBounds();

    public abstract double nativeVolume();

    public abstract String queryId();

    public abstract String vastEvent();

    public static b builder() {
        return new d.a();
    }
}
