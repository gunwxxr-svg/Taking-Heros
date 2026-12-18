package com.facebook.ads.internal.view.component;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.facebook.ads.internal.w.b.w;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a extends c {
    private final String b;
    private final com.facebook.ads.internal.x.a c;
    private final w d;

    @Nullable
    private final com.facebook.ads.internal.s.c e;

    @Nullable
    private final com.facebook.ads.internal.view.a.InterfaceC0055a f;

    /* JADX INFO: renamed from: com.facebook.ads.internal.view.component.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC0060a {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, boolean z, boolean z2, String str, com.facebook.ads.internal.adapters.b.h hVar, com.facebook.ads.internal.s.c cVar, com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055a, com.facebook.ads.internal.x.a aVar, w wVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;-><init>(Landroid/content/Context;ZZLjava/lang/String;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, z, z2, str, hVar, cVar, interfaceC0055a, aVar, wVar, startTimeStats);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;-><init>(Landroid/content/Context;ZZLjava/lang/String;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private a(Context p1, boolean p2, boolean p3, String p4, com.facebook.ads.internal.adapters.b.h p5, com.facebook.ads.internal.s.c p6, com.facebook.ads.internal.view.a.InterfaceC0055a p7, com.facebook.ads.internal.x.a p8, w p9, StartTimeStats p10) {
        super(p1, p2, p3, p5);
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;-><init>(Landroid/content/Context;ZZLjava/lang/String;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.facebook.ads|Lcom/facebook/ads/internal/view/component/a;-><init>(Landroid/content/Context;ZZLjava/lang/String;Lcom/facebook/ads/internal/adapters/b/h;Lcom/facebook/ads/internal/s/c;Lcom/facebook/ads/internal/view/a$a;Lcom/facebook/ads/internal/x/a;Lcom/facebook/ads/internal/w/b/w;)V")) {
            return;
        }
        super(p1, p2, p3, p5);
        this.e = p6;
        this.f = p7;
        this.b = p4;
        this.c = p8;
        this.d = p9;
    }

    @Nullable
    private com.facebook.ads.internal.a.b a(Uri uri, String str, Map<String, String> map, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->a(Landroid/net/Uri;Ljava/lang/String;Ljava/util/Map;Z)Lcom/facebook/ads/internal/a/b;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->a(Landroid/net/Uri;Ljava/lang/String;Ljava/util/Map;Z)Lcom/facebook/ads/internal/a/b;");
        com.facebook.ads.internal.a.b bVarSafedk_a_a_2fdd067ba4b4e3698f33d7947198c103 = safedk_a_a_2fdd067ba4b4e3698f33d7947198c103(uri, str, map, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->a(Landroid/net/Uri;Ljava/lang/String;Ljava/util/Map;Z)Lcom/facebook/ads/internal/a/b;");
        return bVarSafedk_a_a_2fdd067ba4b4e3698f33d7947198c103;
    }

    static /* synthetic */ com.facebook.ads.internal.a.b a(a aVar, Uri uri, String str, Map map, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/view/component/a;Landroid/net/Uri;Ljava/lang/String;Ljava/util/Map;Z)Lcom/facebook/ads/internal/a/b;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/view/component/a;Landroid/net/Uri;Ljava/lang/String;Ljava/util/Map;Z)Lcom/facebook/ads/internal/a/b;");
        com.facebook.ads.internal.a.b bVarSafedk_a_a_75eff53d0bd3436bda0a83a833e43472 = safedk_a_a_75eff53d0bd3436bda0a83a833e43472(aVar, uri, str, map, z);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/view/component/a;Landroid/net/Uri;Ljava/lang/String;Ljava/util/Map;Z)Lcom/facebook/ads/internal/a/b;");
        return bVarSafedk_a_a_75eff53d0bd3436bda0a83a833e43472;
    }

    static /* synthetic */ w a(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/w/b/w;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/w/b/w;");
        w wVarSafedk_a_a_4e3fe85c4246932f4dafd6a8a23e0c72 = safedk_a_a_4e3fe85c4246932f4dafd6a8a23e0c72(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/w/b/w;");
        return wVarSafedk_a_a_4e3fe85c4246932f4dafd6a8a23e0c72;
    }

    private void a(String str, String str2, String str3, Map<String, String> map, boolean z, @Nullable InterfaceC0060a interfaceC0060a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLcom/facebook/ads/internal/view/component/a$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLcom/facebook/ads/internal/view/component/a$a;)V");
            safedk_a_a_58506eab7fe75a72f5bdb050c29fffa0(str, str2, str3, map, z, interfaceC0060a);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLcom/facebook/ads/internal/view/component/a$a;)V");
        }
    }

    static /* synthetic */ com.facebook.ads.internal.s.c b(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->b(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/s/c;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->b(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/s/c;");
        com.facebook.ads.internal.s.c cVarSafedk_a_b_48322f248a2a0c17ebb4150ccbbb69c8 = safedk_a_b_48322f248a2a0c17ebb4150ccbbb69c8(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->b(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/s/c;");
        return cVarSafedk_a_b_48322f248a2a0c17ebb4150ccbbb69c8;
    }

    static /* synthetic */ com.facebook.ads.internal.x.a c(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->c(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/x/a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->c(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/x/a;");
        com.facebook.ads.internal.x.a aVarSafedk_a_c_fe566fb0bd098e8ee1b2a860714a4cb9 = safedk_a_c_fe566fb0bd098e8ee1b2a860714a4cb9(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->c(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/x/a;");
        return aVarSafedk_a_c_fe566fb0bd098e8ee1b2a860714a4cb9;
    }

    static /* synthetic */ com.facebook.ads.internal.view.a.InterfaceC0055a d(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->d(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/view/a$a;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->d(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/view/a$a;");
        com.facebook.ads.internal.view.a.InterfaceC0055a interfaceC0055aSafedk_a_d_db1781879123a2fd8c6211ab78acd896 = safedk_a_d_db1781879123a2fd8c6211ab78acd896(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->d(Lcom/facebook/ads/internal/view/component/a;)Lcom/facebook/ads/internal/view/a$a;");
        return interfaceC0055aSafedk_a_d_db1781879123a2fd8c6211ab78acd896;
    }

    static /* synthetic */ String e(a aVar) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->e(Lcom/facebook/ads/internal/view/component/a;)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.facebook.ads")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->e(Lcom/facebook/ads/internal/view/component/a;)Ljava/lang/String;");
        String strSafedk_a_e_65472a840a665ed7fe554ec84cf5783e = safedk_a_e_65472a840a665ed7fe554ec84cf5783e(aVar);
        startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->e(Lcom/facebook/ads/internal/view/component/a;)Ljava/lang/String;");
        return strSafedk_a_e_65472a840a665ed7fe554ec84cf5783e;
    }

    @Nullable
    private com.facebook.ads.internal.a.b safedk_a_a_2fdd067ba4b4e3698f33d7947198c103(Uri p0, String p1, Map<String, String> map, boolean p3) {
        return com.facebook.ads.internal.a.c.a(getContext(), this.e, p1, p0, map, p3, false);
    }

    static w safedk_a_a_4e3fe85c4246932f4dafd6a8a23e0c72(a p0) {
        return p0.d;
    }

    private void safedk_a_a_58506eab7fe75a72f5bdb050c29fffa0(String p0, final String p1, final String p2, final Map<String, String> map, final boolean p4, final InterfaceC0060a p5) {
        if (TextUtils.isEmpty(p0) || TextUtils.isEmpty(p1) || this.e == null) {
            setVisibility(8);
        } else {
            setText(p0);
            setOnClickListener(new View.OnClickListener() { // from class: com.facebook.ads.internal.view.component.a.1
                /* JADX INFO: Access modifiers changed from: private */
                public void a() {
                    if (!com.facebook.ads.internal.r.a.k(a.this.getContext()) || a.a(a.this).b()) {
                        try {
                            Uri uri = Uri.parse(p1);
                            a.c(a.this).a(map);
                            map.put("touch", com.facebook.ads.internal.w.b.k.a(a.a(a.this).e()));
                            com.facebook.ads.internal.a.b bVarA = a.a(a.this, uri, p2, map, p4);
                            if (bVarA != null && p5 == null) {
                                bVarA.a();
                            } else if (p5 != null) {
                                p5.a();
                            }
                            if (a.d(a.this) != null) {
                                a.d(a.this).a(a.e(a.this));
                            }
                        } catch (ActivityNotFoundException e) {
                            Log.e(String.valueOf(a.class), "Error while opening " + p1, e);
                        } catch (Exception e2) {
                            Log.e(String.valueOf(a.class), "Error executing action", e2);
                        }
                    }
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (a.a(a.this).a(a.this.getContext())) {
                        if (a.b(a.this) != null) {
                            a.b(a.this).i(p2, map);
                        }
                    } else {
                        if (!com.facebook.ads.internal.r.a.e(a.this.getContext())) {
                            a();
                            return;
                        }
                        if (a.b(a.this) != null) {
                            a.b(a.this).j(p2, map);
                        }
                        com.facebook.ads.internal.w.b.g.a(new DialogInterface.OnClickListener() { // from class: com.facebook.ads.internal.view.component.a.1.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                map.put("is_two_step", "true");
                                a();
                            }
                        }, new DialogInterface.OnClickListener() { // from class: com.facebook.ads.internal.view.component.a.1.2
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i) {
                                if (a.b(a.this) != null) {
                                    a.b(a.this).k(p2, map);
                                }
                            }
                        }, com.facebook.ads.internal.w.a.b.a());
                    }
                }
            });
        }
    }

    static com.facebook.ads.internal.a.b safedk_a_a_75eff53d0bd3436bda0a83a833e43472(a p0, Uri p1, String p2, Map p3, boolean p4) {
        return p0.a(p1, p2, (Map<String, String>) p3, p4);
    }

    static com.facebook.ads.internal.s.c safedk_a_b_48322f248a2a0c17ebb4150ccbbb69c8(a p0) {
        return p0.e;
    }

    static com.facebook.ads.internal.x.a safedk_a_c_fe566fb0bd098e8ee1b2a860714a4cb9(a p0) {
        return p0.c;
    }

    static com.facebook.ads.internal.view.a.InterfaceC0055a safedk_a_d_db1781879123a2fd8c6211ab78acd896(a p0) {
        return p0.f;
    }

    static String safedk_a_e_65472a840a665ed7fe554ec84cf5783e(a p0) {
        return p0.b;
    }

    public void a(com.facebook.ads.internal.adapters.b.i iVar, String str, Map<String, String> map) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;)V");
            safedk_a_a_5382dcfbe33290aecaae5d4712c369a6(iVar, str, map);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;)V");
        }
    }

    public void a(com.facebook.ads.internal.adapters.b.i iVar, String str, Map<String, String> map, @Nullable InterfaceC0060a interfaceC0060a) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/ads/internal/view/component/a$a;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/ads/internal/view/component/a$a;)V");
            safedk_a_a_4017881bc2d4808561109b4888e4f352(iVar, str, map, interfaceC0060a);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/ads/internal/view/component/a$a;)V");
        }
    }

    public void a(com.facebook.ads.internal.adapters.b.i iVar, String str, Map<String, String> map, boolean z) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;Z)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;Z)V");
            safedk_a_a_5087f209dd964108e0bdeaeb5348dde1(iVar, str, map, z);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->a(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;Z)V");
        }
    }

    public void b(com.facebook.ads.internal.adapters.b.i iVar, String str, Map<String, String> map) {
        Logger.d("FacebookAudienceNetwork|SafeDK: Execution> Lcom/facebook/ads/internal/view/component/a;->b(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.facebook.ads", "Lcom/facebook/ads/internal/view/component/a;->b(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;)V");
            safedk_a_b_d59367d05b72ed66ea32924f9eb10257(iVar, str, map);
            startTimeStats.stopMeasure("Lcom/facebook/ads/internal/view/component/a;->b(Lcom/facebook/ads/internal/adapters/b/i;Ljava/lang/String;Ljava/util/Map;)V");
        }
    }

    @Override // com.facebook.ads.internal.view.component.c, android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.facebook.ads")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void safedk_a_a_4017881bc2d4808561109b4888e4f352(com.facebook.ads.internal.adapters.b.i p0, String p1, Map<String, String> map, InterfaceC0060a p3) {
        a(p0.b(), p0.a(), p1, map, false, p3);
    }

    public void safedk_a_a_5087f209dd964108e0bdeaeb5348dde1(com.facebook.ads.internal.adapters.b.i p0, String p1, Map<String, String> map, boolean p3) {
        a(p0.b(), p0.a(), p1, map, p3, null);
    }

    public void safedk_a_a_5382dcfbe33290aecaae5d4712c369a6(com.facebook.ads.internal.adapters.b.i p0, String p1, Map<String, String> map) {
        a(p0.b(), p0.a(), p1, map, false, null);
    }

    public void safedk_a_b_d59367d05b72ed66ea32924f9eb10257(com.facebook.ads.internal.adapters.b.i p0, String p1, Map<String, String> map) {
        Uri uri = Uri.parse(p0.a());
        this.c.a(map);
        map.put("touch", com.facebook.ads.internal.w.b.k.a(this.d.e()));
        com.facebook.ads.internal.a.b bVarA = a(uri, p1, map, false);
        if (bVarA != null) {
            bVarA.b();
        }
    }
}
