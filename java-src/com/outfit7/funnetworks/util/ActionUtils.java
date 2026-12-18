package com.outfit7.funnetworks.util;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.provider.Telephony;
import android.support.v4.content.FileProvider;
import android.widget.ProgressBar;
import com.facebook.ads.AudienceNetworkActivity;
import com.outfit7.funnetworks.FunNetworks;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.ui.dialog.ImmersiveDialog;
import com.safedk.android.internal.DexBridge;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class ActionUtils {
    private static final String TAG = ActionUtils.class.getName();

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
    }

    public static Intent safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(Intent p0, CharSequence p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : Intent.createChooser(p0, p1);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(Intent p0, String p1, Parcelable p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_79a417990f9665d4b09e93cd56efbd11(Intent p0, String p1, String[] p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;[Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putParcelableArrayListExtra_096b34cc15d638d8e580903da2b252b9(Intent p0, String p1, ArrayList p2) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putParcelableArrayListExtra(Ljava/lang/String;Ljava/util/ArrayList;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putParcelableArrayListExtra(p1, p2);
    }

    public static Intent safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setPackage(p1);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public static ActionOpenType openByUri(Activity activity, Uri uri) {
        return openByUri(activity, uri, -1);
    }

    public static ActionOpenType openByUri(Activity activity, Uri uri, int requestCode) {
        return openByUri(activity, uri, null, null, requestCode);
    }

    public static ActionOpenType openByUri(final Activity activity, final Uri uri, final IntentCallback intentCallback, final String chooserTitle, final int requestCode) {
        final Dialog progress = new ImmersiveDialog(activity);
        progress.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progress.requestWindowFeature(1);
        progress.setContentView(progressBar);
        progress.setCancelable(false);
        progress.setOwnerActivity(activity);
        try {
            progress.show();
        } catch (Exception e) {
        }
        QueueDispatcher.getInstance().post(new Runnable() { // from class: com.outfit7.funnetworks.util.ActionUtils.1
            public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
                com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
                if (p1 == null) {
                    return;
                }
                p0.startActivityForResult(p1, p2);
            }

            public static Intent safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(Intent p0, int p1) {
                com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.addFlags(p1);
            }

            public static Intent safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(Intent p0, CharSequence p1) {
                com.safedk.android.utils.Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : Intent.createChooser(p0, p1);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    ActionOpenType newsOrAd = ActionUtils.openNewsOrAddByRedirectUri(activity, uri, chooserTitle, requestCode);
                    if (newsOrAd == ActionOpenType.NORMAL) {
                        Uri finalUri = ActionUtils.handleInternally(uri, 0, activity);
                        ActionOpenType newsOrAd2 = ActionUtils.openRedirectUri(activity, finalUri, chooserTitle, requestCode);
                        if (newsOrAd2 != ActionOpenType.NORMAL) {
                            try {
                                progress.dismiss();
                                return;
                            } catch (Exception e2) {
                                return;
                            }
                        }
                        try {
                            progress.dismiss();
                        } catch (Exception e3) {
                        }
                        Intent intent = new Intent("android.intent.action.VIEW", finalUri);
                        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 524288);
                        if (intentCallback != null) {
                            intentCallback.setProperties(intent);
                        }
                        try {
                            safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, intent, requestCode);
                            return;
                        } catch (Exception e4) {
                            safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(intent, chooserTitle), requestCode);
                            return;
                        }
                    }
                    try {
                        progress.dismiss();
                    } catch (Exception e5) {
                    }
                } catch (Exception e6) {
                    e6.printStackTrace();
                    try {
                        progress.dismiss();
                    } catch (Exception e7) {
                    }
                }
            }
        });
        return ActionOpenType.NORMAL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Uri handleInternally(Uri uri, int count, Context context) {
        String hostPriorityList = FunNetworks.getHplList(context);
        String[] hosts = hostPriorityList.split(",");
        for (String host : hosts) {
            if (host.contains(uri.getHost()) && !uri.toString().contains("o7noredirectinapp") && count < 5) {
                try {
                    Logger.debug(TAG, "Calling O7 redirect #%d: %s", Integer.valueOf(count), uri);
                    MyHttpResponse response = RESTClient.getResponse(uri.toString(), false);
                    String location = response.getHeaderLocation();
                    response.closeConnection();
                    if (location != null) {
                        Uri locationUri = Uri.parse(location);
                        Logger.debug(TAG, "Got O7 redirect location: %s", (Object) locationUri);
                        return handleInternally(locationUri, count + 1, context);
                    }
                } catch (Exception e) {
                    Logger.warning(TAG, "Exception while resolving uri %s", uri, e);
                    return uri;
                }
            }
        }
        Logger.debug(TAG, "Not a O7 redirect or limit reached: %s", (Object) uri);
        return uri;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ActionOpenType openNewsOrAddByRedirectUri(Activity activity, Uri uri, String chooserTitle, int requestCode) {
        String redirectUrl = uri.getQueryParameter("redirectUrl");
        if (redirectUrl == null) {
            return ActionOpenType.NORMAL;
        }
        Uri redirectUri = Uri.parse(redirectUrl);
        return openRedirectUri(activity, redirectUri, chooserTitle, requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ActionOpenType openRedirectUri(Activity activity, Uri redirectUri, String chooserTitle, int requestCode) {
        String scheme = redirectUri.getScheme();
        if (scheme == null || (!scheme.equals("o7msg") && !scheme.equals("o7wardrobe") && !scheme.equals("o7talkingapp"))) {
            return ActionOpenType.NORMAL;
        }
        final String o7Url = redirectUri.toString();
        ActionOpenType actionOpenType = ActionOpenType.NORMAL;
        if (scheme.equals("o7msg")) {
            String o7msg = o7Url.replaceFirst(scheme + "://", "");
            String text = Uri.decode(o7msg);
            sendViaTextMessage(activity, text, chooserTitle, requestCode);
            ActionOpenType ret = ActionOpenType.O7MSG;
            return ret;
        }
        if (scheme.equals("o7wardrobe")) {
            activity.runOnUiThread(new Runnable() { // from class: com.outfit7.funnetworks.util.ActionUtils.2
                @Override // java.lang.Runnable
                public void run() {
                    FunNetworks.openItemThroughLink(o7Url);
                }
            });
            ActionOpenType ret2 = ActionOpenType.O7WARDROBE;
            return ret2;
        }
        if (scheme.equals("o7talkingapp")) {
            activity.runOnUiThread(new Runnable() { // from class: com.outfit7.funnetworks.util.ActionUtils.3
                @Override // java.lang.Runnable
                public void run() {
                    FunNetworks.openTalkingAppLink(o7Url);
                }
            });
            ActionOpenType ret3 = ActionOpenType.O7TALKINGAPP;
            return ret3;
        }
        return actionOpenType;
    }

    public static void sendViaEmail(Activity activity, String to, String subject, String body, int requestCode) {
        Uri uri = Uri.parse("mailto:" + to + "?subject=" + Uri.encode(subject) + "&body=" + Uri.encode(body));
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 524288);
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 1);
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, intent, requestCode);
    }

    public static void sendEmailWithFileAttachments(Activity activity, String to, String subject, String body, String[] filePaths, int requestCode) {
        Intent emailIntent = new Intent("android.intent.action.SEND_MULTIPLE");
        safedk_Intent_putExtra_79a417990f9665d4b09e93cd56efbd11(emailIntent, "android.intent.extra.EMAIL", new String[]{to});
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(emailIntent, "android.intent.extra.SUBJECT", subject);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(emailIntent, "android.intent.extra.TEXT", body);
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(emailIntent, 1);
        ArrayList<Uri> uris = new ArrayList<>();
        if (filePaths != null && filePaths.length > 0) {
            for (String filePath : filePaths) {
                File fileIn = new File(filePath);
                if (fileIn.exists()) {
                    String auth = FunnetworkFileProvider.getFileProviderAuth(activity);
                    Uri u = FileProvider.getUriForFile(activity, auth, fileIn);
                    uris.add(u);
                } else {
                    Logger.debug(TAG, "#Logs: No file found: %s", (Object) filePath);
                }
            }
        }
        safedk_Intent_putParcelableArrayListExtra_096b34cc15d638d8e580903da2b252b9(emailIntent, "android.intent.extra.STREAM", uris);
        safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(emailIntent, AudienceNetworkActivity.WEBVIEW_MIME_TYPE);
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, emailIntent, requestCode);
    }

    public static void sendViaTextMessage(Activity activity, String text, String chooserTitle, int requestCode) {
        sendViaMessage(activity, text, null, "vnd.android-dir/mms-sms", chooserTitle, requestCode);
    }

    public static void sendViaVideoMessage(Activity activity, String text, Uri videoUri, String videoType, String chooserTitle, int requestCode) {
        sendViaMessage(activity, text, videoUri, videoType, chooserTitle, requestCode);
    }

    private static void sendViaMessage(Activity activity, String body, Uri streamUri, String mimeType, String chooserTitle, int requestCode) {
        Preconditions.checkNotNull(body);
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                Intent intent = new Intent("android.intent.action.SEND");
                String defaultSms = Telephony.Sms.getDefaultSmsPackage(activity);
                if (defaultSms != null) {
                    safedk_Intent_setPackage_e511a47ad0d911d0a94434c2a77087ae(intent, defaultSms);
                }
                safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent, 524288);
                safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent, mimeType);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "sms_body", body);
                safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent, "android.intent.extra.TEXT", body);
                if (streamUri != null) {
                    safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent, "android.intent.extra.STREAM", streamUri);
                }
                Logger.debug(TAG, "Sending message with default sms app");
                safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(intent, chooserTitle), requestCode);
                return;
            }
        } catch (Exception e) {
        }
        Intent intent2 = new Intent("android.intent.action.SEND");
        safedk_Intent_addFlags_0e74ef143ff6b4db2d2ac3ec8bd8b4df(intent2, 524288);
        safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(intent2, mimeType);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent2, "sms_body", body);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(intent2, "android.intent.extra.TEXT", body);
        if (streamUri != null) {
            safedk_Intent_putExtra_5dc3696722178527a4a5d1e3c4427352(intent2, "android.intent.extra.STREAM", streamUri);
        }
        Logger.debug(TAG, "Sending message at generic try with chooser");
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(intent2, chooserTitle), requestCode);
    }
}
