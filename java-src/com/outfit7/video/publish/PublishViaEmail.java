package com.outfit7.video.publish;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Parcelable;
import android.text.Html;
import com.facebook.ads.AudienceNetworkActivity;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.talkingfriends.Analytics;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class PublishViaEmail {
    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_98e0fe6fa77d20e74eec183e3d653035(Intent p0, String p1, CharSequence p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/CharSequence;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public static void showMailClientWithVideoAttachment(Activity activity) {
        String subject = GridManager.getPromoSharingText(activity, "video", "MAILSUBJECT", new Object[0]);
        Uri aviUri = Uri.fromFile(TalkingFriendsApplication.getSdCardVideoFile());
        Intent emailIntent = new Intent("android.intent.action.SEND");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(emailIntent, "android.intent.extra.SUBJECT", subject);
        safedk_Intent_putExtra_98e0fe6fa77d20e74eec183e3d653035(emailIntent, "android.intent.extra.TEXT", Html.fromHtml(GridManager.getPromoSharingText(activity, "video", "MAIL", new Object[0])));
        safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(emailIntent, "android.intent.extra.STREAM", aviUri);
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(emailIntent, 1);
        safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(emailIntent, AudienceNetworkActivity.WEBVIEW_MIME_TYPE);
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, emailIntent, 1);
        Analytics.logEvent("ShareMenuCompleted", "video", "email");
    }
}
