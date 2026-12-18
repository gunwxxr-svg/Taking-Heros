package com.inmobi.ads;

import android.os.Handler;
import android.os.Message;
import com.inmobi.rendering.RenderView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: RenderTimeoutHandler.java */
/* JADX INFO: loaded from: classes.dex */
final class bj extends Handler {
    private WeakReference<j> a;

    bj(j jVar) {
        this.a = new WeakReference<>(jVar);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026 A[Catch: Exception -> 0x0039, all -> 0x004a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0039, blocks: (B:8:0x0011, B:10:0x0015, B:12:0x001d, B:14:0x0026, B:17:0x0032), top: B:26:0x0011, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:16:0x002e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032 A[Catch: Exception -> 0x0039, all -> 0x004a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x0039, blocks: (B:8:0x0011, B:10:0x0015, B:12:0x001d, B:14:0x0026, B:17:0x0032), top: B:26:0x0011, outer: #1 }] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        RenderView renderView;
        j jVar = this.a.get();
        if (jVar == null) {
            return;
        }
        switch (message.what) {
            case 0:
                try {
                    try {
                        if (jVar instanceof x) {
                            x xVar = (x) jVar;
                            if (xVar.t != null) {
                                xVar.t.stopLoading();
                                jVar.z();
                            } else {
                                renderView = (RenderView) jVar.i();
                                if (renderView == null) {
                                    jVar.z();
                                } else {
                                    renderView.stopLoading();
                                    jVar.z();
                                }
                            }
                        } else {
                            renderView = (RenderView) jVar.i();
                            if (renderView == null) {
                                jVar.z();
                            } else {
                                renderView.stopLoading();
                                jVar.z();
                            }
                        }
                        return;
                    } catch (Exception e) {
                        com.inmobi.commons.core.a.a.a().a(new com.inmobi.commons.core.e.a(e));
                        jVar.z();
                        return;
                    }
                } catch (Throwable th) {
                    jVar.z();
                    throw th;
                }
            default:
                return;
        }
    }
}
