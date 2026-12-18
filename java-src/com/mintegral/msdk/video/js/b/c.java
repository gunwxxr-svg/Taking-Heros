package com.mintegral.msdk.video.js.b;

/* JADX INFO: compiled from: DefaultJSContainerModule.java */
/* JADX INFO: loaded from: classes4.dex */
public class c implements com.mintegral.msdk.video.js.d, com.mintegral.msdk.video.js.f {
    @Override // com.mintegral.msdk.video.js.d
    public void showVideoClickView(int i) {
        com.mintegral.msdk.base.utils.h.a("js", "showVideoClickView:" + i);
    }

    @Override // com.mintegral.msdk.video.js.d
    public void showEndcard(int i) {
        com.mintegral.msdk.base.utils.h.a("js", "showEndcard,type=" + i);
    }

    @Override // com.mintegral.msdk.video.js.d
    public boolean endCardShowing() {
        com.mintegral.msdk.base.utils.h.a("js", "endCardShowing");
        return true;
    }

    @Override // com.mintegral.msdk.video.js.f
    public void toggleCloseBtn(int i) {
        com.mintegral.msdk.base.utils.h.a("js", "toggleCloseBtn:state=" + i);
    }

    @Override // com.mintegral.msdk.video.js.d
    public void readyStatus(int i) {
        com.mintegral.msdk.base.utils.h.a("js", "readyStatus:isReady=" + i);
    }
}
