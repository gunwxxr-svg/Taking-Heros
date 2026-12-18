package com.google.android.gms.tagmanager;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.util.VisibleForTesting;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public class PreviewActivity extends Activity {
    public static void safedk_PreviewActivity_startActivity_29a388bd11d40a2a04bc307991ae016d(PreviewActivity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/google/android/gms/tagmanager/PreviewActivity;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            zzdi.zzdi("Preview activity");
            Uri data = getIntent().getData();
            if (!TagManager.getInstance(this).zzb(data)) {
                String strValueOf = String.valueOf(data);
                String string = new StringBuilder(String.valueOf(strValueOf).length() + 73).append("Cannot preview the app with the uri: ").append(strValueOf).append(". Launching current version instead.").toString();
                zzdi.zzab(string);
                AlertDialog alertDialogCreate = new AlertDialog.Builder(this).create();
                alertDialogCreate.setTitle("Preview failure");
                alertDialogCreate.setMessage(string);
                alertDialogCreate.setButton(-1, "Continue", new zzeg(this));
                alertDialogCreate.show();
            }
            Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
            if (launchIntentForPackage == null) {
                String strValueOf2 = String.valueOf(getPackageName());
                zzdi.zzdi(strValueOf2.length() != 0 ? "No launch activity found for package name: ".concat(strValueOf2) : new String("No launch activity found for package name: "));
            } else {
                String strValueOf3 = String.valueOf(getPackageName());
                zzdi.zzdi(strValueOf3.length() != 0 ? "Invoke the launch activity for package name: ".concat(strValueOf3) : new String("Invoke the launch activity for package name: "));
                safedk_PreviewActivity_startActivity_29a388bd11d40a2a04bc307991ae016d(this, launchIntentForPackage);
            }
        } catch (Exception e) {
            String strValueOf4 = String.valueOf(e.getMessage());
            zzdi.e(strValueOf4.length() != 0 ? "Calling preview threw an exception: ".concat(strValueOf4) : new String("Calling preview threw an exception: "));
        }
    }
}
