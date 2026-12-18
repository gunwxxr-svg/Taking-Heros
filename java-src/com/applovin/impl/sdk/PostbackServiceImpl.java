package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinPostbackService;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class PostbackServiceImpl implements AppLovinPostbackService {
    private final AppLovinSdkImpl a;

    PostbackServiceImpl(AppLovinSdkImpl appLovinSdkImpl) {
        this.a = appLovinSdkImpl;
    }

    @Override // com.applovin.sdk.AppLovinPostbackService
    public void dispatchPostbackAsync(String str, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackAsync(str, null, null, appLovinPostbackListener);
    }

    public void dispatchPostbackAsync(String str, Map<String, String> map, String str2, int i, long j, int i2, AppLovinPostbackListener appLovinPostbackListener) {
        if (!AppLovinSdkUtils.isValidString(str)) {
            this.a.getLogger().e("PostbackService", "Requested a postback dispatch for an empty URL; nothing to do...");
            if (appLovinPostbackListener != null) {
                appLovinPostbackListener.onPostbackFailure(str, -900);
                return;
            }
            return;
        }
        this.a.f();
        ew ewVar = new ew(this.a, str, map, new dv(this, appLovinPostbackListener));
        ewVar.a(i);
        ewVar.a(j);
        ewVar.b(i2);
        ewVar.a(str2);
        this.a.getTaskManager().a(ewVar, fi.c);
    }

    public void dispatchPostbackAsync(String str, Map<String, String> map, String str2, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackAsync(str, map, str2, ((Integer) this.a.get(ee.bn)).intValue(), ((Long) this.a.get(ee.t)).longValue(), ((Integer) this.a.get(ee.bm)).intValue(), appLovinPostbackListener);
    }
}
