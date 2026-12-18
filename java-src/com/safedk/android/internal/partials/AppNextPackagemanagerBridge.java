package com.safedk.android.internal.partials;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AppNextSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class AppNextPackagemanagerBridge {
    public static List<ApplicationInfo> packageManagerGetInstalledApplications(PackageManager targetInstance, int flags) {
        Logger.d("AppNextPackagemanager|SafeDK: Partial-Packagemanager> Lcom/safedk/android/internal/partials/AppNextPackagemanagerBridge;->packageManagerGetInstalledApplications(Landroid/content/pm/PackageManager;I)Ljava/util/List;");
        return PackagemanagerBridge.isPackageManagerEnabled("com.appnext") ? targetInstance.getInstalledApplications(flags) : new ArrayList();
    }
}
