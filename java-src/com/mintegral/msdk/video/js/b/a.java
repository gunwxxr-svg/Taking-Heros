package com.mintegral.msdk.video.js.b;

import android.content.res.Configuration;

/* JADX INFO: compiled from: DefaultJSActivity.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements com.mintegral.msdk.video.js.a {
    @Override // com.mintegral.msdk.video.js.a
    public void a() {
        com.mintegral.msdk.base.utils.h.a("js", "DefaultJSActivity-onPause");
    }

    @Override // com.mintegral.msdk.video.js.a
    public void b() {
        com.mintegral.msdk.base.utils.h.a("js", "DefaultJSActivity-onResume");
    }

    @Override // com.mintegral.msdk.video.js.a
    public void c() {
        com.mintegral.msdk.base.utils.h.a("js", "DefaultJSActivity-onDestory");
    }

    @Override // com.mintegral.msdk.video.js.a
    public void a(Configuration configuration) {
        com.mintegral.msdk.base.utils.h.a("js", "DefaultJSActivity-onConfigurationChanged:" + configuration.orientation);
    }

    @Override // com.mintegral.msdk.video.js.a
    public void d() {
        com.mintegral.msdk.base.utils.h.a("js", "DefaultJSActivity-onBackPressed");
    }

    @Override // com.mintegral.msdk.video.js.a
    public int e() {
        com.mintegral.msdk.base.utils.h.a("js", "isSystemResume");
        return 0;
    }

    @Override // com.mintegral.msdk.video.js.a
    public void a(int i) {
        com.mintegral.msdk.base.utils.h.a("js", "setSystemResume,isResume:" + i);
    }
}
