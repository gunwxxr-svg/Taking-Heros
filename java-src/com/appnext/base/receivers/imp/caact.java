package com.appnext.base.receivers.imp;

import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.appnext.base.b;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.b.i;
import com.appnext.base.b.k;
import com.appnext.base.receivers.c;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.AppNextFilesBridge;
import com.safedk.android.internal.partials.AppNextThreadBridge;
import com.safedk.android.utils.Logger;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class caact implements c {
    private static final String CAMERA = "camera";
    private static final String hL = "[^a-zA-Z]+";
    private static final String hM = "dcim";
    private static Uri hN;
    private static Uri hO;
    public static final String he = null;
    private Handler hP;
    private CaactContentObserver hQ;
    private CaactContentObserver hR;
    private HandlerThread hS;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/receivers/imp/caact;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/receivers/imp/caact;-><clinit>()V");
            safedk_caact_clinit_e06affd0204bbfd567364021437c4c3f();
            startTimeStats.stopMeasure("Lcom/appnext/base/receivers/imp/caact;-><clinit>()V");
        }
    }

    static void safedk_caact_clinit_e06affd0204bbfd567364021437c4c3f() {
        he = caact.class.getSimpleName();
        hN = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        hO = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
    }

    public caact() {
        try {
            if (hasPermission()) {
                this.hS = new HandlerThread(he + "HandlerThread");
                AppNextThreadBridge.threadStart(this.hS);
                this.hP = new Handler(this.hS.getLooper());
                this.hR = new CaactContentObserver(this.hP, hO);
                this.hQ = new CaactContentObserver(this.hP, hN);
            }
        } catch (Throwable th) {
            b.a(th);
        }
    }

    @Override // com.appnext.base.receivers.c
    public boolean hasPermission() {
        return Build.VERSION.SDK_INT >= 16 ? f.g(d.getContext().getApplicationContext(), "android.permission.READ_EXTERNAL_STORAGE") : f.g(d.getContext().getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    @Override // com.appnext.base.receivers.c
    public boolean register() {
        try {
            d.getContext().getContentResolver().registerContentObserver(hN, true, this.hQ);
            d.getContext().getContentResolver().registerContentObserver(hO, true, this.hR);
        } catch (Throwable th) {
        }
        return true;
    }

    @Override // com.appnext.base.receivers.c
    public void unregister() {
        try {
            if (this.hQ != null) {
                d.getContext().getContentResolver().unregisterContentObserver(this.hQ);
            }
            if (this.hR != null) {
                d.getContext().getContentResolver().unregisterContentObserver(this.hR);
            }
            if (this.hP != null) {
                this.hP.removeCallbacks(null);
                this.hP = null;
            }
            if (this.hS != null) {
                this.hS.quit();
                this.hS = null;
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class CaactContentObserver extends ContentObserver {
        private Uri hT;

        private CaactContentObserver(Handler handler, Uri uri) {
            super(handler);
            this.hT = uri;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            try {
                if (caact.this.hasPermission() && a(this.hT)) {
                    cc();
                }
            } catch (Throwable th) {
            }
        }

        private void cc() {
            k.d(caact.he, "true", com.appnext.base.b.c.a.Boolean);
        }

        private boolean a(Uri uri) {
            Cursor cursorQuery = d.getContext().getContentResolver().query(uri, new String[]{"_data", "datetaken"}, null, null, "datetaken DESC");
            if (cursorQuery != null && cursorQuery.moveToNext()) {
                long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("datetaken"));
                String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                cursorQuery.close();
                String lowerCase = string.replaceAll(caact.hL, "").toLowerCase();
                if (!TextUtils.isEmpty(string) && (lowerCase.contains(caact.CAMERA) || lowerCase.contains(caact.hM))) {
                    if (!AppNextFilesBridge.fileExists(new File(string))) {
                        return false;
                    }
                    if (System.currentTimeMillis() - j > 40000 || i.cE().getString(caact.he + uri, "").equals(string)) {
                        return false;
                    }
                    i.cE().putString(caact.he + uri, string);
                    return true;
                }
            }
            return false;
        }
    }
}
