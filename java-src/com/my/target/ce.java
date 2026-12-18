package com.my.target;

import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.Window;
import android.widget.FrameLayout;
import com.my.target.common.MyTargetActivity;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.BrandSafetyUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetCameraBridge;
import com.safedk.android.utils.Logger;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ClickHandler.java */
/* JADX INFO: loaded from: classes4.dex */
public class ce {

    @NonNull
    private static final WeakHashMap<ah, Boolean> jH = null;

    static {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/ce;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/ce;-><clinit>()V");
            safedk_ce_clinit_58bf00805ca9ffba858c9880184f08be();
            startTimeStats.stopMeasure("Lcom/my/target/ce;-><clinit>()V");
        }
    }

    static void safedk_ce_clinit_58bf00805ca9ffba858c9880184f08be() {
        jH = new WeakHashMap<>();
    }

    @NonNull
    public static ce bw() {
        return new ce();
    }

    private ce() {
    }

    public void a(@NonNull ah ahVar, @NonNull Context context) {
        a(ahVar, ahVar.getTrackingLink(), context);
    }

    public void a(@NonNull ah ahVar, @Nullable String str, @NonNull Context context) {
        if (!jH.containsKey(ahVar) && !a.a(ahVar).r(context)) {
            if (str != null) {
                a(str, ahVar, context);
            }
            cl.a(ahVar.getStatHolder().w("click"), context);
        }
    }

    private void a(@NonNull String str, @NonNull final ah ahVar, @NonNull final Context context) {
        if (ahVar.isDirectLink() || cn.S(str)) {
            b(str, ahVar, context);
        } else {
            jH.put(ahVar, true);
            cn.U(str).a(new cn.a() { // from class: com.my.target.ce.1
                @Override // com.my.target.cn.a
                public void M(@Nullable String str2) {
                    if (!TextUtils.isEmpty(str2)) {
                        ce.this.b(str2, ahVar, context);
                    }
                    ce.jH.remove(ahVar);
                }
            }).y(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(@NonNull String str, @NonNull ah ahVar, @NonNull Context context) {
        a.a(str, ahVar).r(context);
    }

    /* JADX INFO: compiled from: ClickHandler.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static abstract class a {

        @NonNull
        protected final ah jK;

        protected abstract boolean r(@NonNull Context context);

        @NonNull
        static a a(@NonNull ah ahVar) {
            return new b(ahVar);
        }

        @NonNull
        static a a(@NonNull String str, @NonNull ah ahVar) {
            return cn.S(str) ? new c(str, ahVar) : new d(str, ahVar);
        }

        protected a(@NonNull ah ahVar) {
            this.jK = ahVar;
        }
    }

    /* JADX INFO: compiled from: ClickHandler.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class b extends a {
        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.my.target");
            myTargetCameraBridge.activityStartActivity(p0, p1);
        }

        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
        }

        public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
        }

        private b(@NonNull ah ahVar) {
            super(ahVar);
        }

        @Override // com.my.target.ce.a
        protected boolean r(@NonNull Context context) {
            String bundleId;
            Intent launchIntentForPackage;
            if (!"store".equals(this.jK.getNavigationType()) || (bundleId = this.jK.getBundleId()) == null || (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(bundleId)) == null) {
                return false;
            }
            if (a(bundleId, this.jK.getDeeplink(), context)) {
                cl.a(this.jK.getStatHolder().w(aq.a.dy), context);
                return true;
            }
            if (!b(bundleId, this.jK.getUrlscheme(), context) && !a(launchIntentForPackage, context)) {
                return false;
            }
            cl.a(this.jK.getStatHolder().w("click"), context);
            String trackingLink = this.jK.getTrackingLink();
            if (trackingLink != null && !cn.S(trackingLink)) {
                cn.U(trackingLink).y(context);
            }
            return true;
        }

        private boolean a(@NonNull String str, @Nullable String str2, @NonNull Context context) {
            if (str2 == null) {
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
                if (!(context instanceof Activity)) {
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                }
                safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, str);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        private boolean b(@NonNull String str, @Nullable String str2, @NonNull Context context) {
            if (str2 == null) {
                return false;
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2));
                if (!(context instanceof Activity)) {
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                }
                safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, str);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        private boolean a(@NonNull Intent intent, @NonNull Context context) {
            try {
                if (!(context instanceof Activity)) {
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return true;
            } catch (Exception e) {
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: ClickHandler.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class c extends d {
        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.my.target");
            myTargetCameraBridge.activityStartActivity(p0, p1);
        }

        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
        }

        public static Intent safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(Intent p0, ComponentName p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setComponent(p1);
        }

        public static Intent safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(Intent p0, Uri p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setData(p1);
        }

        private c(@NonNull String str, @NonNull ah ahVar) {
            super(str, ahVar);
        }

        @Override // com.my.target.ce.d, com.my.target.ce.a
        protected boolean r(@NonNull Context context) {
            if (cn.T(this.url)) {
                if (j(this.url, context)) {
                    return true;
                }
            } else if (k(this.url, context)) {
                return true;
            }
            return super.r(context);
        }

        private boolean j(@NonNull String str, @NonNull Context context) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                if (!(context instanceof Activity)) {
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                }
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        private boolean k(@NonNull String str, @NonNull Context context) {
            try {
                if (this.jK.isUsePlayStoreAction()) {
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.android.vending");
                    if (launchIntentForPackage != null) {
                        safedk_Intent_setComponent_ea0a84c42c8ed9ec4df35f45393ece53(launchIntentForPackage, new ComponentName("com.android.vending", "com.google.android.finsky.activities.LaunchUrlHandlerActivity"));
                        if (!(context instanceof Activity)) {
                            safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(launchIntentForPackage, 268435456);
                        }
                        safedk_Intent_setData_4e47bd7213b3cd11747152f22aeac757(launchIntentForPackage, Uri.parse(str));
                        safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, launchIntentForPackage);
                    }
                } else {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    if (!(context instanceof Activity)) {
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                    }
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                }
                return true;
            } catch (Exception e) {
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: ClickHandler.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class d extends a {
        private static final String jL = "android.support.customtabs.extra.SESSION";

        @NonNull
        protected final String url;

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.my.target");
            myTargetCameraBridge.activityStartActivity(p0, p1);
        }

        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
        }

        public static Intent safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(Intent p0, Bundle p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtras(p1);
        }

        public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
        }

        private d(@NonNull String str, @NonNull ah ahVar) {
            super(ahVar);
            this.url = str;
        }

        @Override // com.my.target.ce.a
        protected boolean r(@NonNull Context context) {
            if (this.jK.isOpenInBrowser()) {
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(this.url));
                    if (!(context instanceof Activity)) {
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                    }
                    safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                    return true;
                } catch (Exception e) {
                    return false;
                }
            }
            if (Build.VERSION.SDK_INT < 18 || !m(this.url, context)) {
                return l(this.url, context);
            }
            return true;
        }

        private boolean l(@NonNull String str, @NonNull Context context) {
            e.N(str).s(context);
            return true;
        }

        @TargetApi(18)
        private boolean m(@NonNull String str, @NonNull Context context) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                Bundle bundle = new Bundle();
                bundle.putBinder("android.support.customtabs.extra.SESSION", null);
                if (!(context instanceof Activity)) {
                    safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
                }
                safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, "com.android.chrome");
                safedk_Intent_putExtras_42642d73f7d46c78fd467aa967dca426(intent, bundle);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
                return true;
            } catch (ActivityNotFoundException e) {
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: ClickHandler.java */
    /* JADX INFO: loaded from: classes2.dex */
    private static class e implements MyTargetActivity.ActivityEngine {

        @NonNull
        private final String jM;

        @Nullable
        private cb jN;

        public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
            if (p1 == null) {
                return;
            }
            BrandSafetyUtils.detectAdClick(p1, "com.my.target");
            myTargetCameraBridge.activityStartActivity(p0, p1);
        }

        public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
            return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
        }

        @NonNull
        public static e N(@NonNull String str) {
            return new e(str);
        }

        private e(@NonNull String str) {
            this.jM = str;
        }

        public void s(@NonNull Context context) {
            MyTargetActivity.activityEngine = this;
            Intent intent = new Intent(context, (Class<?>) MyTargetActivity.class);
            if (!(context instanceof Activity)) {
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 268435456);
            }
            safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, intent);
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityCreate(@NonNull final MyTargetActivity activity, @NonNull Intent intent, @NonNull FrameLayout rootLayout) {
            activity.setTheme(android.R.style.Theme.Light.NoTitleBar);
            if (Build.VERSION.SDK_INT >= 21) {
                Window window = activity.getWindow();
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(-12232092);
            }
            this.jN = new cb(activity);
            cb cbVar = this.jN;
            if (cbVar != null) {
                rootLayout.addView(cbVar);
            }
            this.jN.be();
            this.jN.setUrl(this.jM);
            this.jN.setListener(new cb.b() { // from class: com.my.target.ce.e.1
                @Override // com.my.target.cb.b
                public void bh() {
                    activity.finish();
                }
            });
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityStart() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityStop() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityPause() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityResume() {
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public void onActivityDestroy() {
            if (this.jN != null) {
                this.jN.destroy();
                this.jN = null;
            }
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public boolean onActivityBackPressed() {
            if (this.jN == null || !this.jN.canGoBack()) {
                return true;
            }
            this.jN.goBack();
            return false;
        }

        @Override // com.my.target.common.MyTargetActivity.ActivityEngine
        public boolean onActivityOptionsItemSelected(MenuItem item) {
            return false;
        }
    }
}
