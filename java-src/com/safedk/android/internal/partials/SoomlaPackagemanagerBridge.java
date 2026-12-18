package com.safedk.android.internal.partials;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SoomlaSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class SoomlaPackagemanagerBridge {
    public static List<ApplicationInfo> packageManagerGetInstalledApplications(PackageManager targetInstance, int flags) {
        Logger.d("SoomlaPackagemanager|SafeDK: Partial-Packagemanager> Lcom/safedk/android/internal/partials/SoomlaPackagemanagerBridge;->packageManagerGetInstalledApplications(Landroid/content/pm/PackageManager;I)Ljava/util/List;");
        return PackagemanagerBridge.isPackageManagerEnabled("com.soomla") ? targetInstance.getInstalledApplications(flags) : new ArrayList();
    }
}
