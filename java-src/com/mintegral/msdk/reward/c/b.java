package com.mintegral.msdk.reward.c;

import java.util.Random;

/* JADX INFO: compiled from: DeductionShowRewardListener.java */
/* JADX INFO: loaded from: classes4.dex */
public final class b extends c {
    private com.mintegral.msdk.reward.a.d a;
    private boolean b;
    private boolean c = false;
    private boolean d = false;
    private boolean e = false;

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    public b(com.mintegral.msdk.videocommon.e.c cVar, com.mintegral.msdk.reward.a.d dVar) {
        boolean z = true;
        this.b = true;
        this.a = dVar;
        if (cVar == null) {
            z = false;
        } else if (cVar.z() != 1.0d) {
            if (new Random().nextFloat() > ((float) cVar.z())) {
                z = false;
            }
        }
        this.b = z;
    }

    @Override // com.mintegral.msdk.reward.c.c, com.mintegral.msdk.reward.a.d
    public final void a() {
        super.a();
        if (this.a != null && !this.c && this.b) {
            this.a.a();
            this.c = true;
        }
    }

    @Override // com.mintegral.msdk.reward.c.c, com.mintegral.msdk.reward.a.d
    public final void a(boolean z, com.mintegral.msdk.videocommon.b.c cVar) {
        super.a(z, cVar);
        if (this.a != null && !this.e) {
            if (!this.b) {
                this.a.a("mediaplayer cannot play");
                this.a.a(false, cVar);
                this.e = true;
            } else {
                this.a.a(z, cVar);
                this.e = true;
            }
        }
    }

    @Override // com.mintegral.msdk.reward.c.c, com.mintegral.msdk.reward.a.d
    public final void a(String str) {
        super.a(str);
        if (this.a != null && !this.d) {
            this.a.a(str);
            this.d = true;
        }
    }

    @Override // com.mintegral.msdk.reward.c.c, com.mintegral.msdk.reward.a.d
    public final void b(String str) {
        super.b(str);
        if (this.a != null && this.b) {
            this.a.b(str);
        }
    }
}
