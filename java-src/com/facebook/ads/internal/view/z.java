package com.facebook.ads.internal.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class z implements a {
    private final com.facebook.ads.internal.view.i.b.l a = new com.facebook.ads.internal.view.i.b.l() { // from class: com.facebook.ads.internal.view.z.1
        @Override // com.facebook.ads.internal.o.f
        public void a(com.facebook.ads.internal.view.i.b.k kVar) {
            z.this.h.a("videoInterstitalEvent", kVar);
        }
    };
    private final com.facebook.ads.internal.view.i.b.j b = new com.facebook.ads.internal.view.i.b.j() { // from class: com.facebook.ads.internal.view.z.2
        @Override // com.facebook.ads.internal.o.f
        public void a(com.facebook.ads.internal.view.i.b.i iVar) {
            z.this.h.a("videoInterstitalEvent", iVar);
        }
    };
    private final com.facebook.ads.internal.view.i.b.d c = new com.facebook.ads.internal.view.i.b.d() { // from class: com.facebook.ads.internal.view.z.3
        @Override // com.facebook.ads.internal.o.f
        public void a(com.facebook.ads.internal.view.i.b.c cVar) {
            z.this.h.a("videoInterstitalEvent", cVar);
        }
    };
    private final com.facebook.ads.internal.view.i.b.f d = new com.facebook.ads.internal.view.i.b.f() { // from class: com.facebook.ads.internal.view.z.4
        @Override // com.facebook.ads.internal.o.f
        public void a(com.facebook.ads.internal.view.i.b.e eVar) {
            z.this.e.finish();
        }
    };
    private final AudienceNetworkActivity e;
    private final com.facebook.ads.internal.s.c f;
    private final com.facebook.ads.internal.view.i.a g;
    private final a.InterfaceC0055a h;
    private com.facebook.ads.internal.view.i.b i;
    private int j;

    public z(final AudienceNetworkActivity audienceNetworkActivity, com.facebook.ads.internal.s.c cVar, a.InterfaceC0055a interfaceC0055a) {
        this.e = audienceNetworkActivity;
        this.f = cVar;
        this.g = new com.facebook.ads.internal.view.i.a(audienceNetworkActivity);
        this.g.a(new com.facebook.ads.internal.view.i.c.b(audienceNetworkActivity));
        this.g.getEventBus().a(this.a, this.b, this.c, this.d);
        this.h = interfaceC0055a;
        this.g.setIsFullScreen(true);
        this.g.setVolume(1.0f);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(15);
        this.g.setLayoutParams(layoutParams);
        interfaceC0055a.a(this.g);
        g gVar = new g(audienceNetworkActivity);
        gVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.z.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                audienceNetworkActivity.finish();
            }
        });
        interfaceC0055a.a(gVar);
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static Bundle safedk_Intent_getBundleExtra_aa13548829c4c12a05bfa44e63fc1e6e(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBundleExtra(Ljava/lang/String;)Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getBundleExtra(p1);
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public void a(int i) {
        this.g.setVideoProgressReportIntervalMs(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.facebook.ads.internal.view.a
    public void a(Intent intent, Bundle bundle, AudienceNetworkActivity audienceNetworkActivity) {
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "useNativeCtaButton");
        if (strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 != null && !strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412.isEmpty()) {
            com.facebook.ads.internal.view.e.b bVar = new com.facebook.ads.internal.view.e.b(audienceNetworkActivity, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            int i = (int) (com.facebook.ads.internal.w.b.x.b * 16.0f);
            layoutParams.setMargins(i, i, i, i);
            layoutParams.addRule(10);
            layoutParams.addRule(9);
            bVar.setLayoutParams(layoutParams);
            bVar.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.z.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    z.this.h.a("performCtaClick");
                }
            });
            this.h.a(bVar);
        }
        this.j = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, AudienceNetworkActivity.VIDEO_SEEK_TIME, 0);
        this.i = new com.facebook.ads.internal.view.i.b(audienceNetworkActivity, this.f, this.g, safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, AudienceNetworkActivity.CLIENT_TOKEN), safedk_Intent_getBundleExtra_aa13548829c4c12a05bfa44e63fc1e6e(intent, AudienceNetworkActivity.VIDEO_LOGGER));
        this.g.setVideoMPD(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, AudienceNetworkActivity.VIDEO_MPD));
        this.g.setVideoURI(safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, AudienceNetworkActivity.VIDEO_URL));
        if (this.j > 0) {
            this.g.a(this.j);
        }
        if (safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(intent, "autoplay", false)) {
            this.g.a(com.facebook.ads.internal.view.i.a.a.b);
        }
    }

    @Override // com.facebook.ads.internal.view.a
    public void a(Bundle bundle) {
    }

    public void a(View view) {
        this.g.setControlsAnchorView(view);
    }

    @Override // com.facebook.ads.internal.view.a
    public void a_(boolean z) {
        this.h.a("videoInterstitalEvent", new com.facebook.ads.internal.view.i.b.g());
        this.g.e();
    }

    @Override // com.facebook.ads.internal.view.a
    public void b(boolean z) {
        this.h.a("videoInterstitalEvent", new com.facebook.ads.internal.view.i.b.h());
        this.g.a(com.facebook.ads.internal.view.i.a.a.b);
    }

    @Override // com.facebook.ads.internal.view.a
    public void onDestroy() {
        this.h.a("videoInterstitalEvent", new com.facebook.ads.internal.view.i.b.q(this.j, this.g.getCurrentPositionInMillis()));
        this.i.b(this.g.getCurrentPositionInMillis());
        this.g.g();
        this.g.l();
    }

    @Override // com.facebook.ads.internal.view.a
    public void setListener(a.InterfaceC0055a interfaceC0055a) {
    }
}
