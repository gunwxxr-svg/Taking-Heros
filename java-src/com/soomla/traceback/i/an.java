package com.soomla.traceback.i;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import com.soomla.traceback.FrameListener;
import com.soomla.traceback.LocalEvent;
import com.soomla.traceback.SafeRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class an {

    /* JADX INFO: renamed from: ˊ, reason: contains not printable characters */
    private static boolean f916;

    /* JADX INFO: renamed from: ʻ, reason: contains not printable characters */
    private m f917;

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    private Choreographer.FrameCallback f918;

    /* JADX INFO: renamed from: ॱ, reason: contains not printable characters */
    private boolean f921;

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    private List<FrameListener> f920 = new ArrayList();

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    private Handler f919 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    static /* synthetic */ boolean m754(an anVar) {
        anVar.f921 = false;
        return false;
    }

    /* JADX INFO: renamed from: ˎ, reason: contains not printable characters */
    public static synchronized void m753() {
        f916 = true;
    }

    an(Context context, m mVar) {
        this.f917 = mVar;
        bt.m1042(context, bb.f1204, new LocalEvent() { // from class: com.soomla.traceback.i.an.3
            @Override // com.soomla.traceback.LocalEvent
            public final void onEvent(JSONObject jSONObject, Object... objArr) {
                an.this.m756();
            }
        });
    }

    /* JADX INFO: renamed from: ˋ, reason: contains not printable characters */
    public final void m758(FrameListener frameListener) {
        synchronized (this.f920) {
            if (!this.f920.contains(frameListener)) {
                this.f920.add(frameListener);
            }
        }
        m756();
    }

    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public final void m759(final FrameListener frameListener) {
        this.f919.post(new SafeRunnable() { // from class: com.soomla.traceback.i.an.4
            @Override // com.soomla.traceback.i.w
            public final void safeRun() {
                synchronized (an.this.f920) {
                    an.this.f920.remove(frameListener);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ˏ, reason: contains not printable characters */
    public void m756() {
        synchronized (this.f920) {
            if (!this.f920.isEmpty()) {
                synchronized (this) {
                    if (!this.f921) {
                        this.f921 = true;
                        this.f919.post(new SafeRunnable() { // from class: com.soomla.traceback.i.an.2
                            @Override // com.soomla.traceback.i.w
                            public final void safeRun() {
                                synchronized (an.this.f920) {
                                    Iterator it = an.this.f920.iterator();
                                    while (it.hasNext()) {
                                        ((FrameListener) it.next()).onFrameChanged();
                                    }
                                }
                                synchronized (an.this) {
                                    if (!an.this.f917.mo1154()) {
                                        an.m754(an.this);
                                        an.this.f918 = null;
                                    } else {
                                        synchronized (an.class) {
                                            if (!an.f916) {
                                                if (Build.VERSION.SDK_INT >= 16) {
                                                    if (an.this.f918 == null) {
                                                        an.this.f918 = new Choreographer.FrameCallback() { // from class: com.soomla.traceback.i.an.2.2
                                                            @Override // android.view.Choreographer.FrameCallback
                                                            public final void doFrame(long j) {
                                                                run();
                                                            }
                                                        };
                                                    }
                                                    Choreographer.getInstance().postFrameCallback(an.this.f918);
                                                } else {
                                                    an.this.f919.postDelayed(this, 50L);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            }
        }
    }
}
