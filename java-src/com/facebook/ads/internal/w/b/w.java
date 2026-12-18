package com.facebook.ads.internal.w.b;

import android.content.Context;
import android.os.Build;
import android.support.annotation.Nullable;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.View;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class w {
    private static final String a = null;
    private boolean b;
    private int c = -1;
    private int d = -1;
    private int e = -1;
    private int f = -1;
    private long g = -1;
    private int h = -1;
    private long i = -1;
    private long j = -1;
    private int k = -1;
    private int l = -1;
    private int m = -1;
    private int n = -1;
    private float o = -1.0f;
    private float p = -1.0f;
    private float q = -1.0f;

    @Nullable
    private View r;

    @Nullable
    private View s;

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/w/b/w;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/w/b/w;-><clinit>()V");
            safedk_w_clinit_9490181caac4421b769246548890d3e6();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/w/b/w;-><clinit>()V");
        }
    }

    static void safedk_w_clinit_9490181caac4421b769246548890d3e6() {
        a = w.class.getSimpleName();
    }

    public void a() {
        this.g = System.currentTimeMillis();
    }

    public void a(MotionEvent motionEvent, View view, View view2) {
        if (!this.b) {
            this.b = true;
            InputDevice device = motionEvent.getDevice();
            if (device != null) {
                InputDevice.MotionRange motionRange = device.getMotionRange(0);
                InputDevice.MotionRange motionRange2 = device.getMotionRange(1);
                if (motionRange != null && motionRange2 != null) {
                    this.q = Math.min(motionRange.getRange(), motionRange2.getRange());
                }
            }
            if (this.q <= 0.0f) {
                this.q = Math.min(view.getMeasuredWidth(), view.getMeasuredHeight());
            }
        }
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        view2.getLocationInWindow(iArr2);
        switch (motionEvent.getAction()) {
            case 0:
                this.c = (int) (iArr[0] / x.b);
                this.d = (int) (iArr[1] / x.b);
                this.e = (int) (view.getWidth() / x.b);
                this.f = (int) (view.getHeight() / x.b);
                this.h = 1;
                this.i = System.currentTimeMillis();
                this.k = (int) (((((int) (motionEvent.getX() + 0.5f)) + iArr2[0]) - iArr[0]) / x.b);
                this.l = (int) (((iArr2[1] + ((int) (motionEvent.getY() + 0.5f))) - iArr[1]) / x.b);
                this.o = motionEvent.getPressure();
                this.p = motionEvent.getSize();
                this.r = view2;
                break;
            case 1:
            case 3:
                this.j = System.currentTimeMillis();
                this.m = (int) (((((int) (motionEvent.getX() + 0.5f)) + iArr2[0]) - iArr[0]) / x.b);
                this.n = (int) (((iArr2[1] + ((int) (motionEvent.getY() + 0.5f))) - iArr[1]) / x.b);
                this.s = view2;
                break;
            case 2:
                this.o -= this.o / this.h;
                this.o += motionEvent.getPressure() / this.h;
                this.p -= this.p / this.h;
                this.p += motionEvent.getSize() / this.h;
                this.h++;
                break;
        }
    }

    public boolean a(Context context) {
        int iD = com.facebook.ads.internal.r.a.d(context);
        return iD >= 0 && c() < ((long) iD);
    }

    public boolean b() {
        return this.g != -1;
    }

    public long c() {
        if (b()) {
            return System.currentTimeMillis() - this.g;
        }
        return -1L;
    }

    public boolean d() {
        return this.b;
    }

    public Map<String, String> e() {
        j jVar;
        if (!this.b) {
            return null;
        }
        String strValueOf = String.valueOf((this.p * this.q) / 2.0f);
        long j = (this.g <= 0 || this.j <= this.g) ? -1L : this.j - this.g;
        HashMap map = new HashMap();
        map.put("adPositionX", String.valueOf(this.c));
        map.put("adPositionY", String.valueOf(this.d));
        map.put("width", String.valueOf(this.e));
        map.put("height", String.valueOf(this.f));
        map.put("clickDelayTime", String.valueOf(j));
        map.put("startTime", String.valueOf(this.i));
        map.put("endTime", String.valueOf(this.j));
        map.put("startX", String.valueOf(this.k));
        map.put("startY", String.valueOf(this.l));
        map.put("clickX", String.valueOf(this.m));
        map.put("clickY", String.valueOf(this.n));
        map.put("endX", String.valueOf(this.m));
        map.put("endY", String.valueOf(this.n));
        map.put("force", String.valueOf(this.o));
        map.put("radiusX", strValueOf);
        map.put("radiusY", strValueOf);
        if (this.r == null || this.s == null) {
            jVar = j.e;
        } else if (this.r != this.s) {
            jVar = j.b;
        } else if (Build.VERSION.SDK_INT < 4) {
            jVar = j.c;
        } else {
            Object tag = this.r.getTag(j.p);
            if (tag == null) {
                jVar = j.a;
            } else {
                jVar = !(tag instanceof j) ? j.d : (j) tag;
            }
        }
        map.put("clickedViewTag", String.valueOf(jVar.a()));
        return map;
    }
}
