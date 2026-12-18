package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.UiElement;
import com.google.obf.ew;
import com.google.obf.ge;
import com.google.obf.gf;
import com.google.obf.gg;
import com.google.obf.iy;
import com.ironsource.sdk.constants.Constants;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class m implements UiElement {
    public static final ew<m> GSON_TYPE_ADAPTER = null;
    private final String name;

    static {
        Logger.d("InteractiveMediaAds|SafeDK: Execution> Lcom/google/ads/interactivemedia/v3/impl/data/m;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.google.ads.interactivemedia.v3")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.google.ads.interactivemedia.v3", "Lcom/google/ads/interactivemedia/v3/impl/data/m;-><clinit>()V");
            safedk_m_clinit_ef303023f3e2ee284b727a269e00fe2a();
            startTimeStats.stopMeasure("Lcom/google/ads/interactivemedia/v3/impl/data/m;-><clinit>()V");
        }
    }

    public m(String str) {
        this.name = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.UiElement
    public String getName() {
        return this.name;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m)) {
            return false;
        }
        return this.name.equals(((m) obj).name);
    }

    public int hashCode() {
        return iy.a(this.name);
    }

    public String toString() {
        String str = this.name;
        return new StringBuilder(String.valueOf(str).length() + 20).append("UiElementImpl[name=").append(str).append(Constants.RequestParameters.RIGHT_BRACKETS).toString();
    }

    static void safedk_m_clinit_ef303023f3e2ee284b727a269e00fe2a() {
        GSON_TYPE_ADAPTER = new ew<m>() { // from class: com.google.ads.interactivemedia.v3.impl.data.m.1
            @Override // com.google.obf.ew
            public void write(gg ggVar, m mVar) throws IOException {
                if (mVar == null) {
                    ggVar.f();
                } else {
                    ggVar.b(mVar.getName());
                }
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.google.obf.ew
            public m read(ge geVar) throws IOException {
                if (geVar.f() != gf.NULL) {
                    return new m(geVar.h());
                }
                geVar.j();
                return null;
            }
        };
    }
}
