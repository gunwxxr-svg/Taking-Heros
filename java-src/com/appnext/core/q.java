package com.appnext.core;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    private ServiceConnection mConnection = new ServiceConnection() { // from class: com.appnext.core.q.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            q.this.mMessenger = new Messenger(iBinder);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            q.this.mMessenger = null;
        }
    };
    private Messenger mMessenger;

    public static boolean safedk_Context_bindService_ee8273f64819172bf9413c425be38921(Context p0, Intent p1, ServiceConnection p2, int p3) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z");
        if (p1 == null) {
            return false;
        }
        return p0.bindService(p1, p2, p3);
    }

    public static ComponentName safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;");
        return p1 == null ? (ComponentName) DexBridge.generateEmptyObject("Landroid/content/ComponentName;") : p0.startService(p1);
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    protected abstract void a(Intent intent);

    public void C(Context context) {
        Intent intent = new Intent(context, B());
        a(intent);
        try {
            safedk_Context_bindService_ee8273f64819172bf9413c425be38921(context, intent, this.mConnection, 1);
            Message messageObtain = Message.obtain(null, AdsService.ADD_PACK, 0, 0);
            messageObtain.setData(safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(intent));
            this.mMessenger.send(messageObtain);
        } catch (Throwable th) {
            safedk_Context_startService_6ae7f170382bc5a7e5b5893ec7d84902(context, intent);
        }
    }

    protected Class<?> B() {
        return AdsService.class;
    }

    public void d(Context context) {
        try {
            context.unbindService(this.mConnection);
            this.mMessenger = null;
            this.mConnection = null;
        } catch (Throwable th) {
        }
    }
}
