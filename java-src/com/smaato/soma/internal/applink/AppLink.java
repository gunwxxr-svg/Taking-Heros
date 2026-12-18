package com.smaato.soma.internal.applink;

import android.content.Context;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes2.dex */
public class AppLink {
    String appClass;
    String appName;
    String appPackage;
    String appUrl;

    public AppLink() {
    }

    public AppLink(String appUrl, String appPackage, String appClass, String appName) {
        this.appUrl = appUrl;
        this.appPackage = appPackage;
        this.appClass = appClass;
        this.appName = appName;
    }

    public String getAppUrl() {
        return this.appUrl;
    }

    public void setAppUrl(String appUrl) {
        this.appUrl = appUrl;
    }

    public String getAppPackage() {
        return this.appPackage;
    }

    public void setAppPackage(String appPackage) {
        this.appPackage = appPackage;
    }

    public String getAppClass() {
        return this.appClass;
    }

    public void setAppClass(String appClass) {
        this.appClass = appClass;
    }

    public String getAppName() {
        return this.appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public boolean canStart(Context context) {
        if (getAppPackage() == null || getAppPackage().length() < 1) {
            return false;
        }
        return appInstalledOrNot(getAppPackage(), context);
    }

    private boolean appInstalledOrNot(String uri, Context context) {
        PackageManager pm = context.getPackageManager();
        try {
            pm.getPackageInfo(uri, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            return false;
        }
    }

    public String toString() {
        StringBuffer result = new StringBuffer();
        result.append("App Name : ");
        result.append(this.appName);
        result.append("App URL : ");
        result.append(this.appUrl);
        result.append("App Package : ");
        result.append(this.appPackage);
        result.append("App Class : ");
        result.append(this.appClass);
        return result.toString();
    }
}
