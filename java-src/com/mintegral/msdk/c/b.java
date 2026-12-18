package com.mintegral.msdk.c;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ironsource.sdk.constants.Constants;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.activity.MTGCommonActivity;
import com.mintegral.msdk.base.b.f;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.common.c.c;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralPackagemanagerBridge;
import com.safedk.android.utils.Logger;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShortCutsManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static volatile b b;
    private WeakReference<Context> a;

    public static void safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    public static Intent safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addCategory(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static Intent safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setFlags(p1);
    }

    private b(Context context) {
        this.a = new WeakReference<>(context);
    }

    public static b a(Context context) {
        if (b == null) {
            synchronized (b.class) {
                if (b == null) {
                    b = new b(context);
                }
            }
        }
        return b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        Context context = this.a.get();
        return context != null && context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0070 A[EDGE_INSN: B:23:0x0070->B:21:0x006a BREAK  A[LOOP:0: B:14:0x0041->B:31:0x0041]] */
    public final void a(final CampaignEx campaignEx, final Activity activity) {
        boolean z;
        final Context context = this.a.get();
        if (context == null) {
            return;
        }
        if (context != null) {
            f fVarA = f.a(i.a(context));
            com.mintegral.msdk.b.b.a();
            com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
            if (aVarB == null) {
                com.mintegral.msdk.b.b.a();
                aVarB = com.mintegral.msdk.b.b.b();
            }
            List<CampaignEx> listF = fVarA.f(aVarB.e());
            if (listF != null && listF.size() > 0) {
                Iterator<CampaignEx> it = listF.iterator();
                while (true) {
                    if (it.hasNext()) {
                        CampaignEx next = it.next();
                        if (next.getId().equals(campaignEx.getId()) && next.getAppName().equals(campaignEx.getAppName())) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        if (z) {
            b(activity);
        } else if (!TextUtils.isEmpty(campaignEx.getIconUrl())) {
            com.mintegral.msdk.base.common.c.b.a(context).a(campaignEx.getIconUrl(), new c() { // from class: com.mintegral.msdk.c.b.1
                @Override // com.mintegral.msdk.base.common.c.c
                public final void onFailedLoad(String str, String str2) {
                    b.b(activity);
                }

                @Override // com.mintegral.msdk.base.common.c.c
                public final void onSuccessLoad(Bitmap bitmap, String str) {
                    f fVarA2 = f.a(i.a(context));
                    com.mintegral.msdk.b.b.a();
                    com.mintegral.msdk.b.a aVarB2 = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                    if (aVarB2 == null) {
                        com.mintegral.msdk.b.b.a();
                        aVarB2 = com.mintegral.msdk.b.b.b();
                    }
                    b.this.a(context, aVarB2);
                    if (b.this.b("com.android.launcher.permission.INSTALL_SHORTCUT")) {
                        int iC = b.this.c(campaignEx.getAppName());
                        b.a(context, bitmap, campaignEx, activity);
                        b.a(b.this, campaignEx, aVarB2, fVarA2, iC);
                    }
                }
            });
        } else {
            b(activity);
        }
    }

    private void a(Context context, CampaignEx campaignEx, int i) {
        Intent intent = new Intent("com.android.launcher.action.UNINSTALL_SHORTCUT");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "android.intent.extra.shortcut.NAME", campaignEx.getAppName());
        Intent intent2 = new Intent(context, (Class<?>) MTGCommonActivity.class);
        safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent2, "android.intent.action.VIEW");
        safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "android.intent.extra.shortcut.INTENT", intent2);
        safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(context, intent);
        f fVarA = f.a(i.a(context));
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB == null) {
            com.mintegral.msdk.b.b.a();
            aVarB = com.mintegral.msdk.b.b.b();
        }
        String strE = aVarB.e();
        if (b("com.android.launcher.permission.READ_SETTINGS") || b("com.google.android.launcher.permission.READ_SETTINGS")) {
            if (c(campaignEx.getAppName()) < i) {
                a(campaignEx, 2, 1);
                campaignEx.setIsDeleted(1);
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_deleted", (Integer) 1);
                fVarA.a(campaignEx.getId(), contentValues);
            } else {
                a(campaignEx, 2, 0);
            }
        } else {
            a(campaignEx, 2, -1);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("is_deleted", (Integer) 1);
            fVarA.a(campaignEx.getId(), contentValues2);
        }
        fVarA.c(strE);
    }

    public final int a() {
        Context context = this.a.get();
        if (context == null) {
            return 0;
        }
        f fVarA = f.a(i.a(context));
        com.mintegral.msdk.b.b.a();
        com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
        if (aVarB == null) {
            com.mintegral.msdk.b.b.a();
            aVarB = com.mintegral.msdk.b.b.b();
        }
        List<CampaignEx> listF = fVarA.f(aVarB.e());
        if (listF == null || listF.size() <= 0) {
            return 0;
        }
        return listF.size();
    }

    private boolean a(Context context, String str) {
        boolean z;
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        String strB = TextUtils.isEmpty(null) ? b(context) : null;
        if (TextUtils.isEmpty(strB)) {
            return false;
        }
        try {
            Cursor cursorA = a(strB, str, context);
            z = cursorA != null && cursorA.getCount() > 0;
            if (cursorA != null) {
                try {
                    if (!cursorA.isClosed()) {
                        cursorA.close();
                        return z;
                    }
                    return z;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    return z;
                }
            }
            return z;
        } catch (Exception e2) {
            e = e2;
            z = false;
        }
    }

    private static Cursor a(String str, String str2, Context context) {
        return context.getContentResolver().query(Uri.parse(str), new String[]{"title"}, "title=?", new String[]{str2}, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int c(String str) {
        Context context = this.a.get();
        if (context == null || !(b("com.android.launcher.permission.READ_SETTINGS") || b("com.google.android.launcher.permission.READ_SETTINGS"))) {
            return 0;
        }
        String strB = b(context);
        if (!TextUtils.isEmpty(strB)) {
            try {
                Cursor cursorA = a(strB, str, context);
                if (cursorA != null && cursorA.getCount() > 0) {
                    return cursorA.getCount();
                }
                if (cursorA != null && !cursorA.isClosed()) {
                    cursorA.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    public final String b() {
        ResolveInfo resolveInfoResolveActivity;
        Intent intent = new Intent("android.intent.action.MAIN");
        safedk_Intent_addCategory_3528dcb40e06aaf0fec96938958b295d(intent, "android.intent.category.HOME");
        Context context = this.a.get();
        if (context == null || (resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null || resolveInfoResolveActivity.activityInfo == null || resolveInfoResolveActivity.activityInfo.packageName.equals("android")) {
            return "";
        }
        return resolveInfoResolveActivity.activityInfo.packageName;
    }

    private String b(Context context, String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            List<PackageInfo> listPackageManagerGetInstalledPackages = MintegralPackagemanagerBridge.packageManagerGetInstalledPackages(context.getPackageManager(), 8);
            if (listPackageManagerGetInstalledPackages == null) {
                return "";
            }
            Iterator<PackageInfo> it = listPackageManagerGetInstalledPackages.iterator();
            String str3 = str;
            while (it.hasNext()) {
                ProviderInfo[] providerInfoArr = it.next().providers;
                if (providerInfoArr != null) {
                    str2 = str3;
                    for (ProviderInfo providerInfo : providerInfoArr) {
                        if (!b("com.android.launcher.permission.READ_SETTINGS")) {
                            str2 = "com.google.android.launcher.permission.READ_SETTINGS";
                        }
                        if ((str2.equals(providerInfo.readPermission) || str2.equals(providerInfo.writePermission)) && !TextUtils.isEmpty(providerInfo.authority) && providerInfo.authority.contains(".launcher.settings")) {
                            return providerInfo.authority;
                        }
                    }
                } else {
                    str2 = str3;
                }
                str3 = str2;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }

    public final String c() {
        String str;
        String str2;
        String str3;
        if (b("com.android.launcher.permission.INSTALL_SHORTCUT")) {
            str = "1";
        } else {
            str = "0";
        }
        if (b("com.android.launcher.permission.UNINSTALL_SHORTCUT")) {
            str2 = "1";
        } else {
            str2 = "0";
        }
        if (b("com.android.launcher.permission.READ_SETTINGS") || b("com.google.android.launcher.permission.READ_SETTINGS")) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        return Constants.RequestParameters.LEFT_BRACKETS + str + "," + str2 + "," + str3 + Constants.RequestParameters.RIGHT_BRACKETS;
    }

    private void a(CampaignEx campaignEx, int i, int i2) {
        if (this.a.get() != null && campaignEx.getIsDeleted() != 1) {
            com.mintegral.msdk.base.common.d.b.a(this.a.get(), campaignEx, i, i2);
        }
    }

    public final void a(com.mintegral.msdk.b.a aVar) {
        f fVarA;
        List<CampaignEx> listF;
        try {
            Context context = this.a.get();
            if (context != null && (listF = (fVarA = f.a(i.a(context))).f(aVar.e())) != null && listF.size() > 0) {
                for (CampaignEx campaignEx : listF) {
                    if (campaignEx.getIsAddSuccesful() == 0 && campaignEx.getIsDeleted() == 0) {
                        if (c(campaignEx.getAppName()) != 0) {
                            a(campaignEx, 1, 1);
                            com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.SHORTCUTS_CTIME, String.valueOf(System.currentTimeMillis()));
                        } else {
                            a(campaignEx, 1, 0);
                        }
                        campaignEx.setIsAddSuccesful(-1);
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("is_add_sucesful", Integer.valueOf(campaignEx.getIsAddSuccesful()));
                        fVarA.a(campaignEx.getId(), contentValues);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void a(String str) {
        final Context context = this.a.get();
        if (context != null) {
            com.mintegral.msdk.b.a aVarB = null;
            if (str != null) {
                com.mintegral.msdk.b.b.a();
                aVarB = com.mintegral.msdk.b.b.b(str);
            }
            if (aVarB == null) {
                com.mintegral.msdk.b.b.a();
                aVarB = com.mintegral.msdk.b.b.b();
            }
            a(aVarB);
            if (b(aVarB)) {
                new Handler().postDelayed(new Runnable() { // from class: com.mintegral.msdk.c.b.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        com.mintegral.msdk.b.b.a();
                        final com.mintegral.msdk.b.a aVarB2 = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                        if (aVarB2 == null) {
                            com.mintegral.msdk.b.b.a();
                            aVarB2 = com.mintegral.msdk.b.b.b();
                        }
                        if (aVarB2.c() == 1) {
                            a.a().a(context, a.c, new com.mintegral.msdk.c.a.a() { // from class: com.mintegral.msdk.c.b.2.1
                                @Override // com.mintegral.msdk.c.a.a
                                public final void a(List<CampaignEx> list) {
                                    if (list != null && list.size() > 0) {
                                        b.this.a(list.get(0), (Activity) null);
                                    }
                                }

                                @Override // com.mintegral.msdk.c.a.a
                                public final void a() {
                                }

                                @Override // com.mintegral.msdk.c.a.a
                                public final void b() {
                                    b.this.a(context, aVarB2);
                                }
                            });
                        }
                    }
                }, 30000L);
            }
        }
    }

    private static boolean b(com.mintegral.msdk.b.a aVar) {
        int iA = aVar.a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = 0;
        if (!com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.SHORTCUTS_CTIME).equals("")) {
            j = Long.parseLong(com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.SHORTCUTS_CTIME));
        }
        return (jCurrentTimeMillis - j) / 1000 > ((long) iA);
    }

    public final void b(CampaignEx campaignEx, final Activity activity) {
        if (Build.VERSION.SDK_INT < 26) {
            final Context context = this.a.get();
            if (context != null) {
                com.mintegral.msdk.b.b.a();
                final com.mintegral.msdk.b.a aVarB = com.mintegral.msdk.b.b.b(com.mintegral.msdk.base.controller.a.d().k());
                if (aVarB == null) {
                    com.mintegral.msdk.b.b.a();
                    aVarB = com.mintegral.msdk.b.b.b();
                }
                if (b(aVarB)) {
                    if (aVarB.c() == 1) {
                        a.a().a(context, campaignEx, new com.mintegral.msdk.c.a.a() { // from class: com.mintegral.msdk.c.b.3
                            @Override // com.mintegral.msdk.c.a.a
                            public final void a(List<CampaignEx> list) {
                                if (list == null || list.size() <= 0) {
                                    b.b(activity);
                                    return;
                                }
                                WeakReference weakReference = new WeakReference(activity);
                                if (weakReference.get() != null) {
                                    b.this.a(list.get(0), (Activity) weakReference.get());
                                }
                            }

                            @Override // com.mintegral.msdk.c.a.a
                            public final void a() {
                                b.b(activity);
                            }

                            @Override // com.mintegral.msdk.c.a.a
                            public final void b() {
                                b.this.a(context, aVarB);
                                b.b(activity);
                            }
                        });
                        return;
                    }
                    a.a().a(context, campaignEx, 1);
                } else {
                    a.a().a(context, campaignEx, 1);
                    b(activity);
                    return;
                }
            } else {
                return;
            }
        }
        b(activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Activity activity) {
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, com.mintegral.msdk.b.a aVar) {
        List<CampaignEx> listF;
        if (!TextUtils.isEmpty(aVar.e()) && (listF = f.a(i.a(context)).f(aVar.e())) != null && listF.size() > 0 && b("com.android.launcher.permission.UNINSTALL_SHORTCUT")) {
            for (CampaignEx campaignEx : listF) {
                int iC = c(campaignEx.getAppName());
                Context context2 = this.a.get();
                if (context2 != null) {
                    if (b("com.android.launcher.permission.READ_SETTINGS") || b("com.google.android.launcher.permission.READ_SETTINGS")) {
                        if (a(context2, campaignEx.getAppName())) {
                            a(context2, campaignEx, iC);
                        }
                    } else if (b("com.android.launcher.permission.UNINSTALL_SHORTCUT")) {
                        a(context2, campaignEx, iC);
                    }
                }
            }
        }
    }

    private String b(Context context) {
        String strB = b(context, "com.android.launcher.permission.READ_SETTINGS");
        if (strB == null || strB.trim().equals("")) {
            strB = b(context, b() + ".permission.READ_SETTINGS");
        }
        if (TextUtils.isEmpty(strB)) {
            int i = Build.VERSION.SDK_INT;
            if (i < 8) {
                strB = "com.android.launcher.settings";
            } else if (i < 19) {
                strB = "com.android.launcher2.settings";
            } else {
                strB = "com.android.launcher3.settings";
            }
        }
        return "content://" + strB + "/favorites?notify=true";
    }

    static /* synthetic */ void a(Context context, Bitmap bitmap, CampaignEx campaignEx, Activity activity) {
        if (!TextUtils.isEmpty(campaignEx.getAppName()) && bitmap != null) {
            try {
                Intent intent = new Intent("com.android.launcher.action.INSTALL_SHORTCUT");
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "android.intent.extra.shortcut.NAME", campaignEx.getAppName());
                safedk_Intent_putExtra_953d7b916bcb76133b3109abc28b3fc0(intent, "duplicate", false);
                safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "android.intent.extra.shortcut.ICON", Bitmap.createScaledBitmap(bitmap, 140, 140, true));
                Intent intent2 = new Intent(context, (Class<?>) MTGCommonActivity.class);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent2, "intent_flag", "shortcuts");
                JSONObject jSONObjectCampaignToJsonObject = null;
                try {
                    jSONObjectCampaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                if (jSONObjectCampaignToJsonObject != null) {
                    safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent2, "intent_jsonobject", jSONObjectCampaignToJsonObject.toString());
                }
                safedk_Intent_setFlags_c9741ede8d18c2a93a7c15cde8d92cfb(intent2, 32768);
                safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "android.intent.extra.shortcut.INTENT", intent2);
                safedk_Context_sendBroadcast_9f759633571f617da5deaafb5ce52e84(context, intent);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        b(activity);
    }

    static /* synthetic */ void a(b bVar, CampaignEx campaignEx, com.mintegral.msdk.b.a aVar, f fVar, int i) {
        campaignEx.setTimestamp(0L);
        if (bVar.b("com.android.launcher.permission.READ_SETTINGS") || bVar.b("com.google.android.launcher.permission.READ_SETTINGS")) {
            if (bVar.c(campaignEx.getAppName()) > i) {
                campaignEx.setIsAddSuccesful(1);
                fVar.a(campaignEx, aVar.e(), 0);
                bVar.a(campaignEx, 1, 1);
                campaignEx.setIsAddSuccesful(-1);
                com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.SHORTCUTS_CTIME, String.valueOf(System.currentTimeMillis()));
                return;
            }
            campaignEx.setIsAddSuccesful(0);
            fVar.a(campaignEx, aVar.e(), 0);
            com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.SHORTCUTS_CTIME, String.valueOf(System.currentTimeMillis()));
            return;
        }
        campaignEx.setIsAddSuccesful(1);
        bVar.a(campaignEx, 1, -1);
        campaignEx.setIsAddSuccesful(-1);
        fVar.a(campaignEx, aVar.e(), 0);
        com.mintegral.msdk.base.a.a.a.a().a(MIntegralConstans.SHORTCUTS_CTIME, String.valueOf(System.currentTimeMillis()));
    }
}
