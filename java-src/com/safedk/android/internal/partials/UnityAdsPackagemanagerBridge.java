package com.safedk.android.internal.partials;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: UnityAdsSourceFile */
/* JADX INFO: loaded from: classes.dex */
public class UnityAdsPackagemanagerBridge {
    public static List<PackageInfo> packageManagerGetInstalledPackages(PackageManager targetInstance, int flags) {
        Logger.d("UnityAdsPackagemanager|SafeDK: Partial-Packagemanager> Lcom/safedk/android/internal/partials/UnityAdsPackagemanagerBridge;->packageManagerGetInstalledPackages(Landroid/content/pm/PackageManager;I)Ljava/util/List;");
        return PackagemanagerBridge.isPackageManagerEnabled("com.unity3d.ads") ? targetInstance.getInstalledPackages(flags) : new ArrayList();
    }
}
