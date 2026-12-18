package com.safedk.android.internal.partials;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ironSourceSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class ironSourcePackagemanagerBridge {
    public static List<ApplicationInfo> packageManagerGetInstalledApplications(PackageManager targetInstance, int flags) {
        Logger.d("ironSourcePackagemanager|SafeDK: Partial-Packagemanager> Lcom/safedk/android/internal/partials/ironSourcePackagemanagerBridge;->packageManagerGetInstalledApplications(Landroid/content/pm/PackageManager;I)Ljava/util/List;");
        return PackagemanagerBridge.isPackageManagerEnabled(b.e) ? targetInstance.getInstalledApplications(flags) : new ArrayList();
    }
}
