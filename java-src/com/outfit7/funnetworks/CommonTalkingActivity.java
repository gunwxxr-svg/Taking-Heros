package com.outfit7.funnetworks;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.content.FileProvider;
import com.outfit7.funnetworks.util.FunnetworkFileProvider;
import com.outfit7.funnetworks.util.Util;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class CommonTalkingActivity extends Activity {
    public static final String TAG = "==UID== " + CommonTalkingActivity.class.getName();
    Intent mResultIntent;

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(Intent p0, Uri p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setDataAndType(p1, p2);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        com.outfit7.funnetworks.util.Logger.debug(TAG, "onCreate");
        this.mResultIntent = new Intent(getPackageName() + ".ACTION_RETURN_FILE");
        File requestFile = new File(getFilesDir(), Util.UID_FILE_NAME);
        if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "Requesting file: %s", (Object) requestFile.getAbsolutePath());
        }
        Uri fileUri = FileProvider.getUriForFile(this, FunnetworkFileProvider.getFileProviderAuth(this), requestFile);
        if (com.outfit7.funnetworks.util.Logger.isDebugEnabled()) {
            com.outfit7.funnetworks.util.Logger.debug(TAG, "==UID== Returning URI: %s", (Object) fileUri.getPath());
        }
        if (fileUri != null) {
            safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(this.mResultIntent, fileUri, getContentResolver().getType(fileUri));
            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(this.mResultIntent, 1);
            setResult(-1, this.mResultIntent);
        } else {
            safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(this.mResultIntent, null, "");
            setResult(0, this.mResultIntent);
        }
        com.outfit7.funnetworks.util.Logger.debug(TAG, "finishing");
        finish();
    }
}
