package com.tapjoy.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.tapjoy.TJContentActivity;
import com.tapjoy.TapjoyErrorMessage;
import com.tapjoy.TapjoyLog;

/* JADX INFO: loaded from: classes.dex */
public class gg extends gi {
    private static final String h = null;
    private static gg i;
    final String a;
    final gw b;
    private final gb j;
    private e k;
    private boolean l;
    private long m;
    private Context n;
    private boolean o = false;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/internal/gg;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.m, "Lcom/tapjoy/internal/gg;-><clinit>()V");
            safedk_gg_clinit_442dbd4797bf3f85f793dc1f06a9b1ee();
            startTimeStats.stopMeasure("Lcom/tapjoy/internal/gg;-><clinit>()V");
        }
    }

    static /* synthetic */ gg d() {
        i = null;
        return null;
    }

    static void safedk_gg_clinit_442dbd4797bf3f85f793dc1f06a9b1ee() {
        h = gg.class.getSimpleName();
    }

    public static void a() {
        gg ggVar = i;
        if (ggVar != null) {
            ggVar.e();
        }
    }

    public gg(gb gbVar, String str, gw gwVar, Context context) {
        this.j = gbVar;
        this.a = str;
        this.b = gwVar;
        this.n = context;
    }

    @Override // com.tapjoy.internal.gi
    public final void b() {
        gw gwVar = this.b;
        if (gwVar.a != null) {
            gwVar.a.b();
        }
        if (gwVar.b != null) {
            gwVar.b.b();
        }
        gwVar.c.b();
        if (gwVar.e != null) {
            gwVar.e.b();
        }
        if (gwVar.f != null) {
            gwVar.f.b();
        }
        if (gwVar.m == null || gwVar.m.a == null) {
            return;
        }
        gwVar.m.a.b();
    }

    @Override // com.tapjoy.internal.gi
    public final boolean c() {
        gw gwVar = this.b;
        return (gwVar.c == null || gwVar.c.b == null || (gwVar.m != null && gwVar.m.a != null && gwVar.m.a.b == null) || ((gwVar.b == null || gwVar.f == null || gwVar.b.b == null || gwVar.f.b == null) && (gwVar.a == null || gwVar.e == null || gwVar.a.b == null || gwVar.e.b == null))) ? false : true;
    }

    @Override // com.tapjoy.internal.gi
    public final void a(final gc gcVar, final ez ezVar) {
        Activity activityA = c.a(this.n);
        if (activityA != null && !activityA.isFinishing()) {
            try {
                a(activityA, gcVar, ezVar);
                new Object[1][0] = this.a;
                return;
            } catch (WindowManager.BadTokenException e) {
            }
        }
        Activity activityA2 = ft.a();
        boolean z = (activityA2 == null || (activityA2.getWindow().getAttributes().flags & 1024) == 0) ? false : true;
        try {
            TJContentActivity.start(gb.a().e, new TJContentActivity.AbstractContentProducer() { // from class: com.tapjoy.internal.gg.1
                @Override // com.tapjoy.TJContentActivity.ContentProducer
                public final void show(Activity activity) {
                    try {
                        gg.this.a(activity, gcVar, ezVar);
                    } catch (WindowManager.BadTokenException e2) {
                        fy.b("Failed to show the content for \"{}\" caused by invalid activity", gg.this.a);
                        gcVar.a(gg.this.a, gg.this.f, null);
                    }
                }

                @Override // com.tapjoy.TJContentActivity.AbstractContentProducer, com.tapjoy.TJContentActivity.ContentProducer
                public final void dismiss(Activity activity) {
                    gg.this.e();
                }
            }, z);
            new Object[1][0] = this.a;
        } catch (ActivityNotFoundException e2) {
            if (activityA2 != null && !activityA2.isFinishing()) {
                try {
                    a(activityA2, gcVar, ezVar);
                    new Object[1][0] = this.a;
                    return;
                } catch (WindowManager.BadTokenException e3) {
                    fy.b("Failed to show the content for \"{}\" caused by no registration of TJContentActivity", this.a);
                    gcVar.a(this.a, this.f, null);
                }
            }
            fy.b("Failed to show the content for \"{}\" caused by no registration of TJContentActivity", this.a);
            gcVar.a(this.a, this.f, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final Activity activity, final gc gcVar, ez ezVar) {
        boolean z;
        if (this.l) {
            TapjoyLog.e(h, new TapjoyErrorMessage(TapjoyErrorMessage.ErrorType.INTEGRATION_ERROR, "Content is already displayed"));
            return;
        }
        this.l = true;
        i = this;
        this.g = ezVar.a;
        this.k = new e(activity);
        this.k.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.tapjoy.internal.gg.2
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialog) {
                gcVar.d(gg.this.a);
            }
        });
        this.k.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.tapjoy.internal.gg.3
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialog) {
                String string;
                gg.d();
                gi.a(activity, gg.this.b.g);
                gg.this.j.a(gg.this.b.k, SystemClock.elapsedRealtime() - gg.this.m);
                if (!gg.this.d) {
                    gcVar.a(gg.this.a, gg.this.f, gg.this.b.h);
                }
                if (gg.this.o && gg.this.b.k != null && gg.this.b.k.containsKey("action_id") && (string = gg.this.b.k.get("action_id").toString()) != null && string.length() > 0) {
                    gb gbVar = gg.this.j;
                    if (gbVar.b != null) {
                        gk gkVar = gbVar.b;
                        String strA = gk.a();
                        String strA2 = gkVar.b.a();
                        String strA3 = gkVar.a.a();
                        if (strA3 == null || !strA.equals(strA3)) {
                            gkVar.a.a(strA);
                            strA2 = "";
                        }
                        if (strA2.length() == 0) {
                            strA2 = string;
                        } else if (!strA2.contains(string)) {
                            strA2 = strA2.concat("," + string);
                        }
                        gkVar.b.a(strA2);
                    }
                }
                if (activity instanceof TJContentActivity) {
                    activity.finish();
                }
            }
        });
        this.k.setCanceledOnTouchOutside(false);
        hr hrVar = new hr(activity, this.b, new hs(activity, this.b, new hs.a() { // from class: com.tapjoy.internal.gg.4
            @Override // com.tapjoy.internal.hs.a
            public final void a() {
                gg.this.k.cancel();
            }

            @Override // com.tapjoy.internal.hs.a
            public final void a(gu guVar) {
                ex exVar;
                if ((gg.this.g instanceof ex) && (exVar = (ex) gg.this.g) != null && exVar.c != null) {
                    exVar.c.a();
                }
                gg.this.j.a(gg.this.b.k, guVar.b);
                gi.a(activity, guVar.d);
                if (!ct.c(guVar.e)) {
                    gg.this.e.a(activity, guVar.e, ct.b(guVar.f));
                    gg.this.d = true;
                }
                gcVar.a(gg.this.a, guVar.g);
                if (guVar.c) {
                    gg.this.k.dismiss();
                }
            }

            @Override // com.tapjoy.internal.hs.a
            public final void b() {
                gg.this.o = !gg.this.o;
            }
        }));
        FrameLayout frameLayout = new FrameLayout(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 17);
        if (hrVar != null) {
            frameLayout.addView(hrVar, layoutParams);
        }
        this.k.setContentView(frameLayout);
        if (Boolean.FALSE.booleanValue()) {
            Window window = this.k.getWindow();
            if (Build.VERSION.SDK_INT != 16 || !"4.1.2".equals(Build.VERSION.RELEASE)) {
                z = true;
            } else if (Boolean.FALSE.equals(a(window.getContext()))) {
                z = false;
            } else {
                window.setFlags(16777216, 16777216);
                z = true;
            }
            if (z) {
                int i2 = ai.a.b;
                aj ajVar = new aj();
                switch (ai.AnonymousClass1.a[i2 - 1]) {
                    case 1:
                        al alVar = new al();
                        alVar.a = false;
                        alVar.b = 60.0f;
                        ajVar.a(alVar.a()).a(new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f)).a(new am().a(1.0f).b(0.3f).a());
                        break;
                    case 2:
                        al alVar2 = new al();
                        alVar2.a = false;
                        alVar2.b = -60.0f;
                        ajVar.a(alVar2.a()).a(new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f)).a(new am().a(-0.4f).b(0.3f).a());
                        break;
                    case 3:
                        al alVar3 = new al();
                        alVar3.a = true;
                        alVar3.b = -60.0f;
                        ajVar.a(alVar3.a()).a(new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f)).a(new am().a(0.3f).b(1.0f).a());
                        break;
                    case 4:
                        al alVar4 = new al();
                        alVar4.a = true;
                        alVar4.b = 60.0f;
                        ajVar.a(alVar4.a()).a(new ScaleAnimation(0.4f, 1.0f, 0.4f, 1.0f)).a(new am().a(0.3f).b(-0.4f).a());
                        break;
                }
                hrVar.startAnimation(ajVar.b().a());
            }
        }
        try {
            this.k.show();
            this.k.getWindow().setLayout(-1, -1);
            if ((activity.getWindow().getAttributes().flags & 1024) != 0) {
                this.k.getWindow().setFlags(1024, 1024);
            }
            this.m = SystemClock.elapsedRealtime();
            this.j.a(this.b.k);
            ezVar.a();
            et etVar = this.g;
            if (etVar != null) {
                etVar.b();
            }
            gcVar.c(this.a);
        } catch (WindowManager.BadTokenException e) {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        if (this.k != null) {
            this.k.dismiss();
        }
    }

    private static Boolean a(Context context) {
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                Object obj = bundle.get("tapjoy:hardwareAccelerated");
                if (obj instanceof Boolean) {
                    return (Boolean) obj;
                }
            }
        } catch (PackageManager.NameNotFoundException e) {
        }
        return null;
    }
}
