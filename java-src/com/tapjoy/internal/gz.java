package com.tapjoy.internal;

import android.graphics.Bitmap;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class gz {
    public static final bn e = null;
    private static final as f = null;
    public URL a;
    public Bitmap b;
    public byte[] c;
    public hg d;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gz;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gz;-><clinit>()V");
            safedk_gz_clinit_f39ca73c82be8fa0e59d2ca094a096e6();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gz;-><clinit>()V");
        }
    }

    static void safedk_gz_clinit_f39ca73c82be8fa0e59d2ca094a096e6() {
        as awVar = new aw();
        if (!(awVar instanceof ax)) {
            awVar = new au.a((av) awVar);
        }
        f = awVar;
        e = new bn() { // from class: com.tapjoy.internal.gz.1
            @Override // com.tapjoy.internal.bn
            public final /* synthetic */ Object a(bs bsVar) {
                return new gz(bsVar);
            }
        };
    }

    public gz(URL url) {
        this.a = url;
    }

    public final boolean a() {
        return (this.b == null && this.c == null) ? false : true;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
        jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: com.tapjoy.internal.gv.2.<init>(com.tapjoy.internal.gv, java.net.URL, java.io.InputStream, long):void, class status: GENERATED_AND_UNLOADED
        	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:309)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
        	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:224)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:93)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
        	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
        */
    public final void b() {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tapjoy.internal.gz.b():void");
    }

    private ByteArrayInputStream a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        da.a(inputStream, byteArrayOutputStream);
        byteArrayOutputStream.close();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArray);
        hh hhVar = new hh();
        hhVar.a(byteArray);
        hg hgVarA = hhVar.a();
        if (hgVarA.b == 0) {
            this.c = byteArray;
            this.d = hgVarA;
        } else {
            u uVar = u.a;
            this.b = u.a(byteArrayInputStream);
            byteArrayInputStream.reset();
        }
        return byteArrayInputStream;
    }

    gz(bs bsVar) {
        if (bsVar.k() == bx.f) {
            this.a = bsVar.e();
            return;
        }
        bsVar.h();
        String strL = bsVar.l();
        while (bsVar.j()) {
            if ("url".equals(strL)) {
                this.a = bsVar.e();
            } else {
                bsVar.s();
            }
        }
        bsVar.i();
    }
}
