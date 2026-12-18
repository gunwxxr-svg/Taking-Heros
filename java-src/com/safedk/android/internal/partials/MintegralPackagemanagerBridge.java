package com.safedk.android.internal.partials;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MintegralSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class MintegralPackagemanagerBridge {
    public static List<PackageInfo> packageManagerGetInstalledPackages(PackageManager targetInstance, int flags) {
        Logger.d("MintegralPackagemanager|SafeDK: Partial-Packagemanager> Lcom/safedk/android/internal/partials/MintegralPackagemanagerBridge;->packageManagerGetInstalledPackages(Landroid/content/pm/PackageManager;I)Ljava/util/List;");
        return PackagemanagerBridge.isPackageManagerEnabled("com.mintegral.msdk") ? targetInstance.getInstalledPackages(flags) : new ArrayList();
    }
}
