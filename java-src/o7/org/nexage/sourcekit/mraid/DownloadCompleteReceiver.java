package o7.org.nexage.sourcekit.mraid;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class DownloadCompleteReceiver extends BroadcastReceiver {
    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.startActivity(p1);
    }

    public static long safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(Intent p0, String p1, long p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J");
        if (p0 == null) {
            return 0L;
        }
        return p0.getLongExtra(p1, p2);
    }

    public static Intent safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(Intent p0, Uri p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setDataAndType(p1, p2);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        com.outfit7.funnetworks.util.Logger.debug("==819==", "intent = %s", (Object) intent);
        long id = safedk_Intent_getLongExtra_e0064dfd30fdda4d5f10e3342cf55d2f(intent, "extra_download_id", 0L);
        com.outfit7.funnetworks.util.Logger.debug("==819==", "id = %s", (Object) Long.valueOf(id));
        if (MRAIDBrowser.isMyDownload(id, context)) {
            com.outfit7.funnetworks.util.Logger.debug("==819==", "Handling id = %s", (Object) Long.valueOf(id));
            DownloadManager downloadManager = (DownloadManager) context.getSystemService("download");
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(id);
            Cursor cursor = downloadManager.query(query);
            if (!cursor.moveToFirst()) {
                com.outfit7.funnetworks.util.Logger.error("==819==", "Empty result set");
                return;
            }
            int statusIndex = cursor.getColumnIndex("status");
            if (8 != cursor.getInt(statusIndex)) {
                com.outfit7.funnetworks.util.Logger.error("==819==", "Download not successful");
                return;
            }
            int idx = cursor.getColumnIndex("local_filename");
            String filename = cursor.getString(idx);
            int idx2 = cursor.getColumnIndex("media_type");
            String mediaType = cursor.getString(idx2);
            com.outfit7.funnetworks.util.Logger.debug("==819==", "filename  = %s", (Object) filename);
            com.outfit7.funnetworks.util.Logger.debug("==819==", "mediaType = %s", (Object) mediaType);
            try {
                Intent install = safedk_Intent_setDataAndType_19b1fba41943ebb5d3e869865decade0(new Intent("android.intent.action.VIEW"), Uri.fromFile(new File(filename)), mediaType);
                safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(context, install);
            } catch (Throwable e) {
                com.outfit7.funnetworks.util.Logger.error("==819==", "", e);
            }
        }
    }
}
