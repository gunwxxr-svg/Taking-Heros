package com.facebook.ads.internal.adapters.a;

import android.support.annotation.Nullable;
import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.ads.internal.t.f;
import com.facebook.ads.internal.t.g;
import com.facebook.ads.internal.view.c.d;
import com.facebook.ads.internal.view.e;
import com.facebook.ads.internal.view.j;
import com.facebook.ads.internal.w.b.x;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends RecyclerView.Adapter<e> {
    private static final int c = 0;
    final List<com.facebook.ads.internal.t.e> a;
    private final int b;

    @Nullable
    private InterfaceC0042a d;
    private final com.facebook.ads.internal.x.a.AbstractC0070a e = new com.facebook.ads.internal.x.a.AbstractC0070a() { // from class: com.facebook.ads.internal.adapters.a.a.1
        @Override // com.facebook.ads.internal.x.a.AbstractC0070a
        public void a() {
            if (a.this.d != null) {
                a.this.d.a();
            }
        }
    };

    /* JADX INFO: renamed from: com.facebook.ads.internal.adapters.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes2.dex */
    public interface InterfaceC0042a {
        void a();
    }

    static {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/adapters/a/a;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/adapters/a/a;-><clinit>()V");
            safedk_a_clinit_2f588e81dfaee13ef89a353f1ccbeb2d();
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/adapters/a/a;-><clinit>()V");
        }
    }

    a(j jVar, List<com.facebook.ads.internal.t.e> list) {
        this.b = jVar.getChildSpacing();
        this.a = list;
    }

    static void safedk_a_clinit_2f588e81dfaee13ef89a353f1ccbeb2d() {
        c = (int) (4.0f * x.b);
    }

    void a(ImageView imageView, final int i) {
        final com.facebook.ads.internal.t.e eVar = this.a.get(i);
        g gVarJ = eVar.j();
        if (gVarJ != null) {
            d dVarA = new d(imageView).a();
            dVarA.a(new com.facebook.ads.internal.view.c.e() { // from class: com.facebook.ads.internal.adapters.a.a.2
                @Override // com.facebook.ads.internal.view.c.e
                public void a(boolean z) {
                    if (i == 0) {
                        eVar.a(a.this.e);
                    }
                    eVar.a(z, true);
                }
            });
            dVarA.a(gVarJ.a());
        }
    }

    public void a(InterfaceC0042a interfaceC0042a) {
        this.d = interfaceC0042a;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(e eVar, int i) {
        f fVarA = eVar.a();
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -1);
        marginLayoutParams.setMargins(i == 0 ? this.b * 2 : this.b, 0, i >= this.a.size() + (-1) ? this.b * 2 : this.b, 0);
        fVarA.setLayoutParams(marginLayoutParams);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.a.size();
    }
}
