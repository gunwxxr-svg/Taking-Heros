package com.applovin.impl.sdk;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class aw implements ev {
    final /* synthetic */ dy a;
    final /* synthetic */ boolean b;
    final /* synthetic */ EventServiceImpl c;

    aw(EventServiceImpl eventServiceImpl, dy dyVar, boolean z) {
        this.c = eventServiceImpl;
        this.a = dyVar;
        this.b = z;
    }

    @Override // com.applovin.impl.sdk.ev
    public void a(an anVar) {
        try {
            HashMap mapA = this.c.a(this.a, anVar);
            String string = this.c.a(this.c.a(), (Map<String, String>) mapA).toString();
            String string2 = this.c.a(this.c.b(), (Map<String, String>) mapA).toString();
            if (this.b) {
                this.c.a.getPersistentPostbackManager().a(string, this.a.b(), true, string2);
            } else {
                this.c.a.getPostbackService().dispatchPostbackAsync(string, this.a.b(), string2, null);
            }
        } catch (Exception e) {
            this.c.a.getLogger().e("EventServiceImpl", "Unable to track event due to failure to convert event parameters into JSONObject for event: " + this.a, e);
        }
    }
}
