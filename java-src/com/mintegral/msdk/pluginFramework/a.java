package com.mintegral.msdk.pluginFramework;

import android.content.Intent;
import android.os.IBinder;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.mtgdownload.c;

/* JADX INFO: compiled from: PluginServiceAgent.java */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public C0124a a;

    public a(C0124a c0124a) {
        this.a = c0124a;
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.pluginFramework.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PluginServiceAgent.java */
    /* JADX INFO: loaded from: classes2.dex */
    public static class C0124a {
        c a;

        public C0124a(c cVar) {
            this.a = cVar;
        }

        public final IBinder a() {
            try {
                return this.a.a();
            } catch (Exception e) {
                h.c("PluginServiceContext", "invoke onBind error", e);
                return null;
            }
        }

        public final int a(Intent intent) {
            try {
                return this.a.a(intent);
            } catch (Exception e) {
                h.c("PluginServiceContext", "invoke onStartCommand error", e);
                return 0;
            }
        }

        public final void b() {
            try {
                this.a.b();
            } catch (Exception e) {
                h.c("PluginServiceContext", "invoke onCreate error", e);
            }
        }

        public final void c() {
            try {
                this.a.c();
            } catch (Exception e) {
                h.c("PluginServiceContext", "invoke onDestroy error", e);
            }
        }
    }
}
