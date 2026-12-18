package com.mintegral.msdk.video.js.b;

import com.mintegral.msdk.video.module.MintegralContainerView;

/* JADX INFO: compiled from: JSContainerModule.java */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends c {
    private MintegralContainerView a;

    public i(MintegralContainerView mintegralContainerView) {
        this.a = mintegralContainerView;
    }

    @Override // com.mintegral.msdk.video.js.b.c, com.mintegral.msdk.video.js.d
    public final void showVideoClickView(int i) {
        super.showVideoClickView(i);
        if (this.a != null) {
            this.a.showVideoClickView(i);
        }
    }

    @Override // com.mintegral.msdk.video.js.b.c, com.mintegral.msdk.video.js.d
    public final void showEndcard(int i) {
        super.showEndcard(i);
        try {
            if (this.a != null) {
                this.a.showEndcard(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mintegral.msdk.video.js.b.c, com.mintegral.msdk.video.js.f
    public final void toggleCloseBtn(int i) {
        super.toggleCloseBtn(i);
        try {
            if (this.a != null) {
                this.a.toggleCloseBtn(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.mintegral.msdk.video.js.b.c, com.mintegral.msdk.video.js.d
    public final boolean endCardShowing() {
        try {
            if (this.a != null) {
                return this.a.endCardShowing();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return super.endCardShowing();
    }

    @Override // com.mintegral.msdk.video.js.b.c, com.mintegral.msdk.video.js.d
    public final void readyStatus(int i) {
        try {
            if (this.a != null) {
                this.a.readyStatus(i);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        super.readyStatus(i);
    }
}
