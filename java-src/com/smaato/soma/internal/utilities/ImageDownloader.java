package com.smaato.soma.internal.utilities;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.util.Log;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.safedk.android.internal.partials.SmaatoSOMASDKFilesBridge;
import com.safedk.android.internal.partials.SmaatoSOMASDKNetworkBridge;
import com.smaato.soma.bannerutilities.constant.Values;
import com.smaato.soma.debug.DebugCategory;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.debug.LogMessage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class ImageDownloader extends AsyncTask<ImageDownloadProperties, Void, Void> {
    final String TAG = getClass().getCanonicalName();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    public Void doInBackground(ImageDownloadProperties... arg0) {
        Context context = arg0[0].getContext();
        String URL = arg0[0].getUrl();
        try {
            File storagePath = new File(Environment.getExternalStorageDirectory() + "/DCIM/Smaato/");
            SmaatoSOMASDKFilesBridge.fileMkdirs(storagePath);
            File file = new File(storagePath, "IMG_" + System.currentTimeMillis() + DefaultSpeechAnimation.DOT_JPG);
            URL url = new URL(URL);
            HttpURLConnection urlConnection = (HttpURLConnection) SmaatoSOMASDKNetworkBridge.urlOpenConnection(url);
            urlConnection.setRequestMethod(Values.GET);
            SmaatoSOMASDKNetworkBridge.urlConnectionConnect(urlConnection);
            FileOutputStream fileOutput = SmaatoSOMASDKFilesBridge.fileOutputStreamCtor(file);
            SmaatoSOMASDKNetworkBridge.urlConnectionGetInputStream(urlConnection);
            InputStream inputStream = SmaatoSOMASDKNetworkBridge.urlConnectionGetInputStream(urlConnection);
            byte[] buffer = new byte[1024];
            while (true) {
                int bufferLength = inputStream.read(buffer);
                if (bufferLength > 0) {
                    SmaatoSOMASDKFilesBridge.fileOutputStreamWrite(fileOutput, buffer, 0, bufferLength);
                } else {
                    fileOutput.close();
                    new SingleMediaScanner(context, file);
                    return null;
                }
            }
        } catch (MalformedURLException e) {
            Debugger.showLog(new LogMessage(this.TAG, "MalformedURL: " + e.getMessage(), 1, DebugCategory.WARNING));
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            Log.e(this.TAG, e2.getMessage(), e2);
            Debugger.showLog(new LogMessage(this.TAG, "Please enable permission WRITE_EXTERNAL_STORAGE!", 1, DebugCategory.WARNING));
            return null;
        }
    }

    public class SingleMediaScanner implements MediaScannerConnection.MediaScannerConnectionClient {
        private File mFile;
        private MediaScannerConnection mMs;

        public SingleMediaScanner(Context context, File file) {
            this.mFile = file;
            this.mMs = new MediaScannerConnection(context, this);
            this.mMs.connect();
        }

        @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
        public void onMediaScannerConnected() {
            this.mMs.scanFile(this.mFile.getAbsolutePath(), null);
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String path, Uri uri) {
            this.mMs.disconnect();
        }
    }
}
