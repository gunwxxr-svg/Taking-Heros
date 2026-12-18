package com.safedk.android.internal.partials;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: VungleSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class VunglePackagemanagerBridge {
    public static List<PackageInfo> packageManagerGetInstalledPackages(PackageManager targetInstance, int flags) {
        Logger.d("VunglePackagemanager|SafeDK: Partial-Packagemanager> Lcom/safedk/android/internal/partials/VunglePackagemanagerBridge;->packageManagerGetInstalledPackages(Landroid/content/pm/PackageManager;I)Ljava/util/List;");
        return PackagemanagerBridge.isPackageManagerEnabled(b.b) ? targetInstance.getInstalledPackages(flags) : new ArrayList();
    }
}
