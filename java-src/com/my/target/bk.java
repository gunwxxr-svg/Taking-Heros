package com.my.target;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.os.Build;
import android.provider.Settings;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.WorkerThread;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: compiled from: DeviceParamsDataProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public final class bk extends bm {

    @NonNull
    private static final String gH = "Android";
    private boolean gI = false;

    @NonNull
    private String gJ = "";

    @NonNull
    private String gK = "";

    @NonNull
    private String gL = "";

    @NonNull
    private String gM = "";

    @NonNull
    private String gN = "";

    @NonNull
    private String gO = "";

    @NonNull
    private String gP = "";

    @NonNull
    private String gQ = "";

    @NonNull
    private String gR = "";

    @NonNull
    private String gS = "";

    @NonNull
    private String gT = "";
    private int width = 0;
    private int height = 0;
    private int gU = 0;
    private float density = 0.0f;

    @NonNull
    private String gV = "";

    @NonNull
    private String gW = "";

    @NonNull
    private String gX = "";

    @NonNull
    private String timezone = "";

    @NonNull
    private String gY = "";

    @NonNull
    public String aw() {
        return this.gJ;
    }

    @NonNull
    public String ax() {
        return this.gL;
    }

    @NonNull
    public String ay() {
        return this.gM;
    }

    @NonNull
    public String az() {
        return this.gN;
    }

    @NonNull
    public String aA() {
        return this.gP;
    }

    @NonNull
    public String aB() {
        return this.gQ;
    }

    @NonNull
    public String getLang() {
        return this.gR;
    }

    @NonNull
    public String aC() {
        return this.gS;
    }

    @NonNull
    public String getCountryCode() {
        return this.gT;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int aD() {
        return this.gU;
    }

    public float aE() {
        return this.density;
    }

    @NonNull
    public String aF() {
        return this.gV;
    }

    @NonNull
    public String aG() {
        return this.gX;
    }

    @NonNull
    public String aH() {
        return this.gK;
    }

    @NonNull
    public String aI() {
        return this.gW;
    }

    @NonNull
    public String aJ() {
        return this.timezone;
    }

    @NonNull
    public String aK() {
        return this.gY;
    }

    @Override // com.my.target.bm
    @WorkerThread
    @SuppressLint({"HardwareIds"})
    public synchronized void collectData(@NonNull Context context) {
        if (!this.gI) {
            g.a("collect application info...");
            this.gJ = Build.DEVICE;
            this.gP = Build.MANUFACTURER;
            this.gQ = Build.MODEL;
            this.gL = Build.VERSION.RELEASE;
            this.gM = context.getPackageName();
            this.gR = Locale.getDefault().getLanguage();
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(this.gM, 0);
                this.gN = packageInfo.versionName;
                this.gO = Integer.toString(packageInfo.versionCode);
            } catch (PackageManager.NameNotFoundException e) {
            }
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver != null) {
                this.gK = Settings.Secure.getString(contentResolver, "android_id");
                if (this.gK == null) {
                    this.gK = "";
                }
            }
            this.gS = context.getResources().getConfiguration().locale.getLanguage();
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                this.gW = telephonyManager.getNetworkOperatorName();
                if (telephonyManager.getSimState() == 5) {
                    this.gX = telephonyManager.getSimOperator();
                }
                String networkOperator = telephonyManager.getNetworkOperator();
                if (!TextUtils.isEmpty(networkOperator) && networkOperator.length() > 3) {
                    this.gV = networkOperator.substring(3);
                    this.gT = networkOperator.substring(0, 3);
                } else {
                    this.gV = networkOperator;
                }
            }
            h(context);
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            this.gU = displayMetrics.densityDpi;
            this.density = displayMetrics.density;
            TimeZone timeZone = TimeZone.getDefault();
            this.timezone = timeZone.getDisplayName(false, 0) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + timeZone.getID();
            String strI = i(context);
            if (strI != null) {
                this.gY = strI;
            }
            addParam("android_id", this.gK);
            addParam("device", this.gJ);
            addParam("os", "Android");
            addParam(i.G, this.gP);
            addParam("osver", this.gL);
            addParam("app", this.gM);
            addParam(i.J, this.gN);
            addParam(i.K, this.gO);
            addParam(i.L, this.gR);
            addParam(i.O, this.gS);
            addParam(i.Q, this.gT);
            addParam(i.R, this.gQ);
            addParam(i.WIDTH, "" + this.width);
            addParam(i.HEIGHT, "" + this.height);
            addParam(i.S, "" + this.gU);
            addParam("density", "" + this.density);
            addParam(i.U, this.gV);
            addParam(i.V, this.gW);
            addParam(i.W, this.gX);
            addParam("timezone", this.timezone);
            addParam(i.ai, this.gY);
            for (Map.Entry<String, String> entry : getMap().entrySet()) {
                g.a(entry.getKey() + " = " + entry.getValue());
            }
            this.gI = true;
            g.a("collected");
        }
    }

    @NonNull
    public String g(@NonNull Context context) {
        Account[] accountsByType = null;
        try {
            accountsByType = AccountManager.get(context).getAccountsByType("com.google");
        } catch (Throwable th) {
        }
        return (accountsByType == null || accountsByType.length <= 0) ? "" : accountsByType[0].name;
    }

    private void h(@NonNull Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            if (Build.VERSION.SDK_INT >= 17) {
                defaultDisplay.getRealSize(point);
            } else {
                defaultDisplay.getSize(point);
            }
            this.width = point.x;
            this.height = point.y;
        }
    }

    @Nullable
    private String i(@NonNull Context context) {
        cj cjVarW;
        String strP = null;
        try {
            cjVarW = cj.w(context);
            try {
                strP = cjVarW.bB();
            } catch (Throwable th) {
                th = th;
                g.a("PreferencesManager error");
                th.printStackTrace();
            }
        } catch (Throwable th2) {
            th = th2;
            cjVarW = null;
        }
        if (TextUtils.isEmpty(strP)) {
            String str = Build.SERIAL;
            String strG = "";
            if (j(context)) {
                strG = g(context);
            }
            strP = cg.P(this.gK + str + strG);
            if (cjVarW != null) {
                cjVarW.Q(strP);
            }
        }
        return strP;
    }

    private boolean j(@NonNull Context context) {
        int iCheckCallingOrSelfPermission;
        try {
            iCheckCallingOrSelfPermission = context.checkCallingOrSelfPermission("android.permission.GET_ACCOUNTS");
        } catch (Throwable th) {
            g.a("unable to check android.permission.GET_ACCOUNTS permission! Unexpected throwable in Context.checkCallingOrSelfPermission() method: " + th.getMessage());
            iCheckCallingOrSelfPermission = -1;
        }
        return iCheckCallingOrSelfPermission == 0;
    }
}
