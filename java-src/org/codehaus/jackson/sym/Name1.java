package org.codehaus.jackson.sym;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class Name1 extends Name {
    static final Name1 sEmptyName = null;
    final int mQuad;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/sym/Name1;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/sym/Name1;-><clinit>()V");
            safedk_Name1_clinit_0f46ccdb86a42421d84767ec7a6a97ec();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/sym/Name1;-><clinit>()V");
        }
    }

    static void safedk_Name1_clinit_0f46ccdb86a42421d84767ec7a6a97ec() {
        sEmptyName = new Name1("", 0, 0);
    }

    Name1(String name, int hash, int quad) {
        super(name, hash);
        this.mQuad = quad;
    }

    static final Name1 getEmptyName() {
        return sEmptyName;
    }

    @Override // org.codehaus.jackson.sym.Name
    public boolean equals(int quad) {
        return quad == this.mQuad;
    }

    @Override // org.codehaus.jackson.sym.Name
    public boolean equals(int quad1, int quad2) {
        return quad1 == this.mQuad && quad2 == 0;
    }

    @Override // org.codehaus.jackson.sym.Name
    public boolean equals(int[] quads, int qlen) {
        return qlen == 1 && quads[0] == this.mQuad;
    }
}
