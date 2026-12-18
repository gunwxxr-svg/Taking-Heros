package iqzone;

import android.content.Context;
import android.content.pm.PackageInfo;

/* JADX INFO: compiled from: PermissionUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class hd {
    public static boolean a(Context context, String permission) {
        try {
            PackageInfo info = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
            if (info.requestedPermissions == null) {
                return false;
            }
            for (String p : info.requestedPermissions) {
                if (p.equals(permission)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
