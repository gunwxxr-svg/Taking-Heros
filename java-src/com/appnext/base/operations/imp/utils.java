package com.appnext.base.operations.imp;

import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.appnext.base.a.b.b;
import com.appnext.base.b.d;
import com.appnext.base.b.f;
import com.appnext.base.b.k;
import com.appnext.base.operations.c;
import com.my.target.i;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class utils extends c {
    private static final String KEY = null;

    static {
        Logger.d("AppNext|SafeDK: Execution> Lcom/appnext/base/operations/imp/utils;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.appnext")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.appnext", "Lcom/appnext/base/operations/imp/utils;-><clinit>()V");
            safedk_utils_clinit_10159fc2a4a1fd8d4b0f1d25a1fdea1a();
            startTimeStats.stopMeasure("Lcom/appnext/base/operations/imp/utils;-><clinit>()V");
        }
    }

    public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
    }

    static void safedk_utils_clinit_10159fc2a4a1fd8d4b0f1d25a1fdea1a() {
        KEY = utils.class.getSimpleName();
    }

    public utils(com.appnext.base.a.b.c cVar, Bundle bundle) {
        super(cVar, bundle);
    }

    @Override // com.appnext.base.operations.c
    protected boolean bF() {
        return true;
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        try {
            ArrayList arrayList = new ArrayList();
            String strCA = f.cA();
            if (!TextUtils.isEmpty(strCA)) {
                arrayList.add(new b(KEY, "dos", strCA, com.appnext.base.b.c.a.String.getType()));
            }
            String str = Build.MODEL;
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(new b(KEY, "dmod", str, com.appnext.base.b.c.a.String.getType()));
            }
            String strCB = f.cB();
            if (!TextUtils.isEmpty(strCB)) {
                arrayList.add(new b(KEY, "slang", strCB, com.appnext.base.b.c.a.String.getType()));
            }
            String strH = f.h(d.getContext());
            if (!TextUtils.isEmpty(strH)) {
                arrayList.add(new b(KEY, "mop", strH, com.appnext.base.b.c.a.String.getType()));
            }
            String deviceName = getDeviceName();
            if (!TextUtils.isEmpty(deviceName)) {
                arrayList.add(new b(KEY, "dname", deviceName, com.appnext.base.b.c.a.String.getType()));
            }
            arrayList.add(new b(KEY, "duse", String.valueOf(bN()), com.appnext.base.b.c.a.Boolean.getType()));
            String strCO = k.cO();
            if (!TextUtils.isEmpty(strCO)) {
                arrayList.add(new b(KEY, "tzone", strCO, com.appnext.base.b.c.a.String.getType()));
            }
            String strBM = bM();
            if (!TextUtils.isEmpty(strBM)) {
                arrayList.add(new b(KEY, "deflun", strBM, com.appnext.base.b.c.a.String.getType()));
            }
            String strBO = bO();
            if (!TextUtils.isEmpty(strBO)) {
                arrayList.add(new b(KEY, "inslun", strBO, com.appnext.base.b.c.a.String.getType()));
            }
            String strBQ = bQ();
            if (!TextUtils.isEmpty(strBQ)) {
                arrayList.add(new b(KEY, i.S, strBQ, com.appnext.base.b.c.a.String.getType()));
            }
            String strBP = bP();
            if (!TextUtils.isEmpty(strBP)) {
                arrayList.add(new b(KEY, "res", strBP, com.appnext.base.b.c.a.String.getType()));
            }
            String strBR = bR();
            if (!TextUtils.isEmpty(strBR)) {
                arrayList.add(new b(KEY, "fsc", strBR, com.appnext.base.b.c.a.String.getType()));
            }
            String strBS = bS();
            if (!TextUtils.isEmpty(strBS)) {
                arrayList.add(new b(KEY, "noa", strBS, com.appnext.base.b.c.a.Integer.getType()));
            }
            String strBU = bU();
            if (!TextUtils.isEmpty(strBU)) {
                arrayList.add(new b(KEY, "rmo", strBU, com.appnext.base.b.c.a.Integer.getType()));
            }
            String strBT = bT();
            if (!TextUtils.isEmpty(strBT)) {
                arrayList.add(new b(KEY, "flm", strBT, com.appnext.base.b.c.a.Boolean.getType()));
            }
            if (arrayList.size() == 0) {
                return null;
            }
            return arrayList;
        } catch (Throwable th) {
            return null;
        }
    }

    @Override // com.appnext.base.operations.c
    protected String aX() {
        return utils.class.getSimpleName();
    }

    @Override // com.appnext.base.operations.a
    public void bC() {
    }

    private String getDeviceName() {
        String name = null;
        if (f.g(d.getContext().getApplicationContext(), "android.permission.BLUETOOTH")) {
            try {
                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                if (defaultAdapter != null) {
                    name = defaultAdapter.getName();
                }
            } catch (Throwable th) {
            }
        }
        if (TextUtils.isEmpty(name)) {
            return Build.BRAND;
        }
        return name;
    }

    private String bM() {
        PackageManager packageManager = d.getPackageManager();
        Intent intent = new Intent("android.intent.action.MAIN");
        safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intent, "android.intent.category.HOME");
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
        if (resolveInfoResolveActivity.activityInfo == null) {
            return null;
        }
        return resolveInfoResolveActivity.activityInfo.packageName;
    }

    private boolean bN() {
        Boolean boolValueOf = false;
        try {
            boolValueOf = Boolean.valueOf(f.i(d.getContext()));
        } catch (Throwable th) {
            com.appnext.base.b.a(th);
        }
        return boolValueOf.booleanValue();
    }

    private String bO() {
        try {
            PackageManager packageManager = d.getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN");
            safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intent, "android.intent.category.HOME");
            return String.valueOf(packageManager.queryIntentActivities(intent, 0).size());
        } catch (Throwable th) {
            return "0";
        }
    }

    private String bP() {
        try {
            Display defaultDisplay = ((WindowManager) d.getContext().getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealMetrics(displayMetrics);
            } else {
                defaultDisplay.getMetrics(displayMetrics);
            }
            return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
        } catch (Throwable th) {
            return "";
        }
    }

    private String bQ() {
        try {
            return "" + d.getContext().getResources().getDisplayMetrics().densityDpi;
        } catch (Throwable th) {
            return "";
        }
    }

    private String bR() {
        try {
            return "" + d.getContext().getResources().getConfiguration().fontScale;
        } catch (Throwable th) {
            return "";
        }
    }

    private String bS() {
        try {
            PackageManager packageManager = d.getContext().getPackageManager();
            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
            safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intent, "android.intent.category.LAUNCHER");
            return "" + packageManager.queryIntentActivities(intent, 0).size();
        } catch (Throwable th) {
            return "";
        }
    }

    private String bT() {
        String strValueOf;
        try {
            if (Build.VERSION.SDK_INT < 17) {
                strValueOf = String.valueOf(Settings.System.getInt(d.getContext().getContentResolver(), "airplane_mode_on", 0) != 0);
            } else {
                strValueOf = String.valueOf(Settings.Global.getInt(d.getContext().getContentResolver(), "airplane_mode_on", 0) != 0);
            }
            return strValueOf;
        } catch (Throwable th) {
            return "";
        }
    }

    private String bU() {
        try {
            AudioManager audioManager = (AudioManager) d.getContext().getSystemService("audio");
            if (audioManager != null) {
                return String.valueOf(audioManager.getRingerMode());
            }
            return "";
        } catch (Throwable th) {
            return "";
        }
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return bE();
    }
}
