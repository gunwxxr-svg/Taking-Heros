package com.mintegral.msdk.video.js.b;

import com.mintegral.msdk.video.module.MintegralVideoView;

/* JADX INFO: compiled from: DefaultJSNotifyProxy.java */
/* JADX INFO: loaded from: classes4.dex */
public class d implements com.mintegral.msdk.video.js.e {
    @Override // com.mintegral.msdk.video.js.e
    public void a(int i) {
        com.mintegral.msdk.base.utils.h.a("js", "onVideoStatusNotify:" + i);
    }

    @Override // com.mintegral.msdk.video.js.e
    public void a(int i, String str) {
        com.mintegral.msdk.base.utils.h.a("js", "onClick:" + i + ",pt:" + str);
    }

    @Override // com.mintegral.msdk.video.js.e
    public void a(MintegralVideoView.a aVar) {
        com.mintegral.msdk.base.utils.h.a("js", "onProgressNotify:" + aVar.toString());
    }

    @Override // com.mintegral.msdk.video.js.e
    public void a() {
        com.mintegral.msdk.base.utils.h.a("js", "onWebviewShow");
    }

    @Override // com.mintegral.msdk.video.js.e
    public void a(int i, int i2, int i3, int i4) {
        com.mintegral.msdk.base.utils.h.a("js", "showDataInfo");
    }
}
