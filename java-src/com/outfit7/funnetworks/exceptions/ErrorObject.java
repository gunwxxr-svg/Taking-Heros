package com.outfit7.funnetworks.exceptions;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.outfit7.funnetworks.AppConfig;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.util.Util;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class ErrorObject implements Parcelable {
    public static final Parcelable.Creator<ErrorObject> CREATOR = new Parcelable.Creator<ErrorObject>() { // from class: com.outfit7.funnetworks.exceptions.ErrorObject.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ErrorObject createFromParcel(Parcel in) {
            return new ErrorObject(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ErrorObject[] newArray(int size) {
            return new ErrorObject[size];
        }
    };
    public static final int ERROR_TYPE_ANR = 1;
    public static final int ERROR_TYPE_EXC = 0;
    public String an;
    public String bv;
    public String cc;
    public String cpu;
    public String dm;
    public String dv;
    public int h;
    public String lc;
    public String lv;
    public String m;
    public long maa;
    public long mam;
    public long mat;
    public boolean msl;
    public String os;
    public String pid;
    public String sdk;
    public String ssc;
    public String ssf;
    public String[] st;
    public long ts;
    public int tzo;
    public String uid;
    public String v;
    public int vc;
    public int w;
    public int wifi;

    public ErrorObject(Context context, String[] stackTrace, String appId, String playerId) {
        this.an = appId == null ? context.getPackageName() : appId;
        try {
            PackageInfo pInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            this.v = pInfo.versionName;
            this.vc = pInfo.versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            this.v = "000";
            this.vc = 0;
        }
        this.lv = FunNetworks.LIBRARY_VERSION;
        this.bv = AppConfig.BUILD_TYPE;
        this.uid = FunNetworks.getUDID();
        this.m = Build.MODEL;
        this.dv = Build.FINGERPRINT;
        this.dm = Build.MANUFACTURER;
        updateStats(context);
        this.ts = System.currentTimeMillis();
        this.st = stackTrace;
        this.cc = Locale.getDefault().getCountry();
        this.lc = Util.getO7LanguageCodeParam();
        this.os = Build.VERSION.RELEASE;
        this.sdk = Integer.toString(Build.VERSION.SDK_INT);
        this.tzo = TimeZone.getDefault().getRawOffset() / 1000;
        this.wifi = 0;
        if (Util.isOnline(context)) {
            this.wifi = 1;
            if (Util.isWifi(context)) {
                this.wifi = 2;
            }
        }
        ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        activityManager.getMemoryInfo(mi);
        this.mam = mi.threshold;
        this.maa = mi.availMem / 1048576;
        if (Build.VERSION.SDK_INT >= 16) {
            this.mat = mi.totalMem;
        } else {
            this.mat = -1L;
        }
        this.msl = mi.lowMemory;
        this.pid = playerId;
    }

    @SuppressLint({"DefaultLocale"})
    private void updateStats(Context context) {
        DisplayMetrics metrics = new DisplayMetrics();
        WindowManager wm = (WindowManager) context.getSystemService("window");
        wm.getDefaultDisplay().getMetrics(metrics);
        this.w = metrics.widthPixels;
        this.h = metrics.heightPixels;
        this.ssc = String.format("%s,%.1f,%.1f", context.getString(R.string.scaleFactor), Float.valueOf(metrics.xdpi), Float.valueOf(metrics.xdpi));
        this.ssf = (context.getResources().getConfiguration().screenLayout & 15) + "," + metrics.densityDpi;
        this.cpu = Util.getCPUSpeed() + "," + Util.getNumCores() + "," + (Util.isNonARMArchitecture() ? "0" : "1") + ",1";
    }

    private ErrorObject(Parcel in) {
        this.an = in.readString();
        this.v = in.readString();
        this.vc = in.readInt();
        this.lv = in.readString();
        this.bv = in.readString();
        this.uid = in.readString();
        this.m = in.readString();
        this.dv = in.readString();
        this.dm = in.readString();
        this.cpu = in.readString();
        this.w = in.readInt();
        this.h = in.readInt();
        this.ssc = in.readString();
        this.ssf = in.readString();
        this.ts = in.readLong();
        Object[] objects = in.readArray(null);
        this.st = new String[objects.length];
        for (int i = 0; i < objects.length; i++) {
            this.st[i] = (String) objects[i];
        }
        this.cc = in.readString();
        this.lc = in.readString();
        this.os = in.readString();
        this.sdk = in.readString();
        this.tzo = in.readInt();
        this.wifi = in.readInt();
        this.mam = in.readLong();
        this.maa = in.readLong();
        this.mat = in.readLong();
        this.msl = Boolean.parseBoolean(in.readString());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.an);
        dest.writeString(this.v);
        dest.writeInt(this.vc);
        dest.writeString(this.lv);
        dest.writeString(this.bv);
        dest.writeString(this.uid);
        dest.writeString(this.m);
        dest.writeString(this.dv);
        dest.writeString(this.dm);
        dest.writeString(this.cpu);
        dest.writeInt(this.w);
        dest.writeInt(this.h);
        dest.writeString(this.ssc);
        dest.writeString(this.ssf);
        dest.writeLong(this.ts);
        dest.writeArray(this.st);
        dest.writeString(this.cc);
        dest.writeString(this.lc);
        dest.writeString(this.os);
        dest.writeString(this.sdk);
        dest.writeInt(this.tzo);
        dest.writeInt(this.wifi);
        dest.writeLong(this.mam);
        dest.writeLong(this.maa);
        dest.writeLong(this.mat);
        dest.writeString(Boolean.toString(this.msl));
    }
}
