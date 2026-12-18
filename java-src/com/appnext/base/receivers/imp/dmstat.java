package com.appnext.base.receivers.imp;

import android.text.TextUtils;
import com.appnext.base.b;
import com.appnext.base.b.a;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.b.i;
import com.appnext.base.b.k;
import com.appnext.base.b.l;
import com.appnext.base.receivers.c;
import com.google.android.gms.location.DetectedActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class dmstat implements a.c, c {
    private static final int MINUTE = 60000;
    protected static final String TAG = null;
    private static final String hV = "threshold";
    private static final String hW = "wpuld";
    private static final String hX = "wpulw";
    private static final String hY = "last_dmstat";
    private static final String hZ = "value";
    private static final String ia = "accuracy";
    private static final int ib = 75;
    private static final int ic = 15;
    private static final int id = 35;
    private static final int ie = 2;
    private a ii = null;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private int f1if = 75;
    private int ig = 15;
    private int ih = 35;
    private com.appnext.base.a.b.c gP = com.appnext.base.a.a.aM().aR().ac(TAG);

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/dmstat;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/dmstat;-><clinit>()V");
            safedk_dmstat_clinit_bd6735edb1db426f23a6621e09b8f44f();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/dmstat;-><clinit>()V");
        }
    }

    static void safedk_dmstat_clinit_bd6735edb1db426f23a6621e09b8f44f() {
        TAG = dmstat.class.getSimpleName();
    }

    @Override // com.appnext.base.receivers.c
    public boolean hasPermission() {
        return f.g(d.getContext(), "com.google.android.gms.permission.ACTIVITY_RECOGNITION");
    }

    public void bB() {
        long jLongValue;
        try {
            if (hasPermission()) {
                synchronized (this) {
                    try {
                        jLongValue = Long.valueOf(this.gP.bb()).longValue() * 60000;
                    } catch (Throwable th) {
                        jLongValue = 600000;
                    }
                    this.ii = new a();
                    this.ii.a(this);
                    this.ii.b(jLongValue);
                }
            }
        } catch (Throwable th2) {
            b.a(th2);
        }
    }

    public void bC() {
        synchronized (this) {
            if (this.ii != null) {
                this.ii.a((a.c) null);
                this.ii.stop();
                this.ii = null;
            }
        }
    }

    private void g(List<DetectedActivity> list) {
        ListIterator<DetectedActivity> listIterator = list.listIterator();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (listIterator.hasNext()) {
            DetectedActivity next = listIterator.next();
            int type = next.getType();
            if (next.getConfidence() > this.ig && (type == 0 || type == 1)) {
                z3 = true;
            }
            if (next.getConfidence() > this.ih && (type == 7 || type == 8)) {
                z2 = true;
            }
            boolean z4 = (next.getConfidence() == 100 && type == 3) ? true : z;
            if (z2 || (z4 && !z3)) {
                k.e(com.appnext.base.b.c.jN, String.valueOf(false), com.appnext.base.b.c.a.Boolean);
                return;
            } else {
                if (z3) {
                    k.e(com.appnext.base.b.c.jN, String.valueOf(true), com.appnext.base.b.c.a.Boolean);
                }
                z = z4;
            }
        }
    }

    @Override // com.appnext.base.b.a.c
    public void h(List<DetectedActivity> list) {
        final String str = null;
        if (list != null) {
            try {
                try {
                    if (list.size() != 0) {
                        if (this.gP == null) {
                            this.f1if = 75;
                            this.ig = 15;
                            this.ih = 35;
                        } else {
                            this.f1if = this.gP.b(hV, 75);
                            this.ig = this.gP.b(hW, 15);
                            this.ih = this.gP.b(hX, 35);
                        }
                        Collections.sort(list, new DetectedActivityComparator());
                        ListIterator<DetectedActivity> listIterator = list.listIterator();
                        while (listIterator.hasNext()) {
                            DetectedActivity next = listIterator.next();
                            int type = next.getType();
                            if (next.getConfidence() < this.f1if || (type != 0 && type != 3 && type != 1 && type != 7 && type != 8)) {
                                listIterator.remove();
                            }
                        }
                        g(list);
                        if (list.size() == 0) {
                            AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.receivers.imp.dmstat.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    dmstat.this.ao(str);
                                }
                            }));
                            return;
                        }
                        DetectedActivity detectedActivity = list.get(0);
                        list.remove(0);
                        final String strA = a(detectedActivity, list);
                        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.receivers.imp.dmstat.1
                            @Override // java.lang.Runnable
                            public void run() {
                                dmstat.this.ao(strA);
                            }
                        }));
                        return;
                        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.receivers.imp.dmstat.1
                            @Override // java.lang.Runnable
                            public void run() {
                                dmstat.this.ao(str);
                            }
                        }));
                        throw th;
                    }
                } catch (Throwable th) {
                    l.n(TAG, th.toString());
                    AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.receivers.imp.dmstat.1
                        @Override // java.lang.Runnable
                        public void run() {
                            dmstat.this.ao(str);
                        }
                    }));
                    return;
                }
            } catch (Throwable th2) {
                AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.receivers.imp.dmstat.1
                    @Override // java.lang.Runnable
                    public void run() {
                        dmstat.this.ao(str);
                    }
                }));
                throw th2;
            }
        }
        AppNextThreadBridge.threadStart(new Thread(new Runnable() { // from class: com.appnext.base.receivers.imp.dmstat.1
            @Override // java.lang.Runnable
            public void run() {
                dmstat.this.ao(str);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ao(String str) {
        if (!TextUtils.isEmpty(str)) {
            k.d(TAG, str, com.appnext.base.b.c.a.JSONArray);
        }
    }

    @Override // com.appnext.base.b.a.c
    public void onError(String str) {
    }

    private String a(DetectedActivity detectedActivity, List<DetectedActivity> list) {
        String string;
        if (detectedActivity == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(a(detectedActivity.getType(), detectedActivity.getConfidence()));
        if (list != null && list.size() > 0) {
            for (int i = 0; i < 1; i++) {
                DetectedActivity detectedActivity2 = list.get(i);
                if (detectedActivity2 != null && detectedActivity.getConfidence() - detectedActivity2.getConfidence() <= 10) {
                    jSONArray.put(a(detectedActivity2.getType(), detectedActivity2.getConfidence()));
                }
            }
        }
        String string2 = i.cE().getString(hY, null);
        i.cE().putString(hY, jSONArray.toString());
        if (string2 == null) {
            return jSONArray.toString();
        }
        try {
            JSONArray jSONArray2 = new JSONArray(string2);
            if (jSONArray2.length() != jSONArray.length()) {
                string = jSONArray.toString();
            } else {
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    if (jSONArray2.getJSONObject(i2).getInt("value") != jSONArray.getJSONObject(i2).getInt("value")) {
                        string = jSONArray.toString();
                    }
                }
                string = null;
            }
            return string;
        } catch (Throwable th) {
            return jSONArray.toString();
        }
    }

    private JSONObject a(int i, int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("value", i);
            jSONObject.put("accuracy", i2);
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.appnext.base.receivers.c
    public boolean register() {
        bB();
        return true;
    }

    @Override // com.appnext.base.receivers.c
    public void unregister() {
        bC();
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class DetectedActivityComparator implements Comparator<DetectedActivity> {
        private DetectedActivityComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(DetectedActivity detectedActivity, DetectedActivity detectedActivity2) {
            return detectedActivity.getConfidence() > detectedActivity2.getConfidence() ? 1 : 0;
        }
    }
}
