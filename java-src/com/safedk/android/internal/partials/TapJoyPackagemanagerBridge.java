package com.safedk.android.internal.partials;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: TapJoySourceFile */
/* JADX INFO: loaded from: classes.dex */
public class TapJoyPackagemanagerBridge {
    public static List<ApplicationInfo> packageManagerGetInstalledApplications(PackageManager targetInstance, int flags) {
        Logger.d("TapJoyPackagemanager|SafeDK: Partial-Packagemanager> Lcom/safedk/android/internal/partials/TapJoyPackagemanagerBridge;->packageManagerGetInstalledApplications(Landroid/content/pm/PackageManager;I)Ljava/util/List;");
        return PackagemanagerBridge.isPackageManagerEnabled(b.m) ? targetInstance.getInstalledApplications(flags) : new ArrayList();
    }
}
