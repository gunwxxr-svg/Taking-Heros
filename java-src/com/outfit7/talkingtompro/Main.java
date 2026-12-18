package com.outfit7.talkingtompro;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class Main extends Activity {
    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    public static Intent safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(Intent p0, Bundle p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtras(p1);
    }

    public static void safedk_Main_startActivity_d01ae865309a9e09536db76fc9877d37(Main p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/outfit7/talkingtompro/Main;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent main = new Intent(this, (Class<?>) com.outfit7.talkingtom.Main.class);
        if (safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()) != null) {
            safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(main, safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent()));
        }
        safedk_Main_startActivity_d01ae865309a9e09536db76fc9877d37(this, main);
        finish();
    }
}
