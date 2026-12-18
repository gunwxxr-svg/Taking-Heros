package com.outfit7.util;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.app.ActivityCompat;
import android.text.SpannableStringBuilder;
import android.text.style.ImageSpan;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.Toast;
import com.facebook.ads.AudienceNetworkActivity;
import com.outfit7.engine.animation.AnimatingThread;
import com.outfit7.funnetworks.util.MyHttpResponse;
import com.outfit7.funnetworks.util.QueueDispatcher;
import com.outfit7.funnetworks.util.RESTClient;
import com.outfit7.funnetworks.util.UnscaledBitmapLoader;
import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.net.AddOnDownloader;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Formatter;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class Util {
    public static final String TAG = Util.class.getName();
    public static final Random RANDOM_GEN = new Random();

    public static void safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(Activity p0, Intent p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/app/Activity;->startActivityForResult(Landroid/content/Intent;I)V");
        if (p1 == null) {
            return;
        }
        p0.startActivityForResult(p1, p2);
    }

    public static Intent safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(Intent p0, String p1, String p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putExtra(p1, p2);
    }

    public static Intent safedk_Intent_putParcelableArrayListExtra_096b34cc15d638d8e580903da2b252b9(Intent p0, String p1, ArrayList p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->putParcelableArrayListExtra(Ljava/lang/String;Ljava/util/ArrayList;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.putParcelableArrayListExtra(p1, p2);
    }

    public static Intent safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setType(p1);
    }

    public static int[] getRandomPermutation(int n) {
        Random random = new Random();
        random.nextInt(n);
        int[] p = new int[n];
        for (int i = 0; i < n; i++) {
            p[i] = i;
        }
        for (int i2 = n - 1; i2 > 0; i2--) {
            int j = random.nextInt(i2 + 1);
            int t = p[j];
            p[j] = p[i2];
            p[i2] = t;
        }
        return p;
    }

    public static void showToastFromOutsideUiThread(final Activity activity, Throwable e, final String msg) {
        activity.runOnUiThread(new Runnable() { // from class: com.outfit7.util.Util.1
            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(activity, msg, 0).show();
            }
        });
    }

    public static void showAlert(Context context, String title, String text) {
        AlertDialog.Builder alertBuilder = new AlertDialog.Builder(context);
        alertBuilder.setTitle(title);
        alertBuilder.setMessage(text);
        alertBuilder.create().show();
    }

    public static void copyFile(File sourceFile, File destFile) throws IOException {
        if (!destFile.exists()) {
            destFile.createNewFile();
        }
        FileChannel source = null;
        FileChannel destination = null;
        try {
            source = new FileInputStream(sourceFile).getChannel();
            destination = new FileOutputStream(destFile).getChannel();
            destination.transferFrom(source, 0L, source.size());
        } finally {
            if (source != null) {
                source.close();
            }
            if (destination != null) {
                destination.close();
            }
        }
    }

    public static void copyFile(InputStream in, File destFile) throws IOException {
        if (!destFile.exists()) {
            destFile.createNewFile();
        }
        OutputStream out = new FileOutputStream(destFile);
        try {
            byte[] buf = new byte[4096];
            while (true) {
                int len = in.read(buf);
                if (len > 0) {
                    out.write(buf, 0, len);
                } else {
                    out.close();
                    return;
                }
            }
        } catch (Throwable th) {
            out.close();
            throw th;
        }
    }

    public static void copyFile(byte[] in, File destFile) throws IOException {
        if (!destFile.exists()) {
            destFile.createNewFile();
        }
        OutputStream out = new FileOutputStream(destFile);
        try {
            out.write(in);
        } finally {
            out.close();
        }
    }

    public static int findNextNumberForFile(File file) {
        int nextNum = 1;
        if (file.exists()) {
            File dir = file.getParentFile();
            if (dir.exists()) {
                String fileName = file.getName();
                int dotIndex = fileName.lastIndexOf(46);
                String ext = fileName.substring(dotIndex);
                String sansExt = fileName.substring(0, dotIndex);
                nextNum = 2;
                while (new File(dir, sansExt + "(" + nextNum + ")" + ext).exists()) {
                    nextNum++;
                }
            }
        }
        return nextNum;
    }

    public static File ensureFileWithNextNumber(File file) {
        File target;
        File dir = file.getParentFile();
        String fileName = file.getName();
        int nextNum = findNextNumberForFile(file);
        if (nextNum == 1) {
            target = file;
        } else {
            int dotIndex = fileName.lastIndexOf(46);
            String ext = fileName.substring(dotIndex);
            String sansExt = fileName.substring(0, dotIndex);
            String newFileName = sansExt + "(" + nextNum + ")";
            target = new File(dir, newFileName + ext);
        }
        if (!dir.exists()) {
            dir.mkdir();
        }
        return target;
    }

    public static String[] getAssetsList(File sdCardAssetsDir, AssetManager am, String path) {
        return getAssetsList(sdCardAssetsDir, am, path, null);
    }

    private static String[] listPrecompiledAssets(String path, FilenameFilter filenameFilter) {
        List<String> assets;
        MainProxy main = TalkingFriendsApplication.getMainActivity();
        Map<String, List<String>> assetList = main.getAssetList();
        if (assetList == null || (assets = assetList.get(path)) == null) {
            return null;
        }
        if (filenameFilter == null) {
            return (String[]) assets.toArray(new String[0]);
        }
        List<String> filteredList = new ArrayList<>(assets.size());
        for (String filename : assets) {
            if (filenameFilter.accept(new File("."), filename)) {
                filteredList.add(filename);
            }
        }
        return (String[]) filteredList.toArray(new String[0]);
    }

    public static String[] getAssetsList(File sdCardAssetsDir, AssetManager am, String path, FilenameFilter filenameFilter) {
        if (path.endsWith("/")) {
            path = path.substring(0, path.length() - 1);
        }
        String[] list = listPrecompiledAssets(path, filenameFilter);
        if (list != null) {
            return list;
        }
        try {
            File file = new File(sdCardAssetsDir, path);
            String[] list2 = file.list(filenameFilter);
            if (list2 != null && list2.length > 0) {
                for (int i = 0; i < list2.length; i++) {
                    list2[i] = list2[i].replace(AddOnDownloader.DOT_SD, "");
                }
                Arrays.sort(list2);
                return list2;
            }
        } catch (Exception e) {
        }
        try {
            String[] list3 = am.list(path);
            if (list3.length == 0) {
                throw new IOException("No assets for path: " + path);
            }
            if (filenameFilter != null) {
                List<String> filtered = new LinkedList<>();
                for (int i2 = 0; i2 < list3.length; i2++) {
                    if (filenameFilter.accept(null, list3[i2])) {
                        filtered.add(list3[i2]);
                    }
                }
                list3 = (String[]) filtered.toArray(new String[0]);
            }
            return list3;
        } catch (IOException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static InputStream getAssetInputStream(File sdCardAssetsDir, AssetManager am, String name) throws IOException {
        if (TalkingFriendsApplication.internalAssets) {
            return getAssetInputStreamInternalFirst(sdCardAssetsDir, am, name);
        }
        String name2 = name.replace("//", "/");
        try {
            return new FileInputStream(new File(sdCardAssetsDir, name2 + AddOnDownloader.DOT_SD));
        } catch (Exception e) {
            try {
                return new FileInputStream(new File(sdCardAssetsDir, name2));
            } catch (Exception e2) {
                return am.open(name2);
            }
        }
    }

    public static InputStream getAssetInputStreamInternalFirst(File sdCardAssetsDir, AssetManager am, String name) throws IOException {
        String name2 = name.replace("//", "/");
        try {
            return am.open(name2);
        } catch (Exception e) {
            try {
                return new FileInputStream(new File(sdCardAssetsDir, name2 + AddOnDownloader.DOT_SD));
            } catch (Exception e2) {
                return new FileInputStream(new File(sdCardAssetsDir, name2));
            }
        }
    }

    public static void setMediaPlayerDataSource(MediaPlayer mp, AssetManager am, String filePath) throws IllegalStateException, IOException, IllegalArgumentException {
        AssetFileDescriptor afd = am.openFd(filePath);
        mp.setDataSource(afd.getFileDescriptor(), afd.getStartOffset(), afd.getLength());
        afd.close();
    }

    public static boolean isOnline(Context c) {
        ConnectivityManager cm = (ConnectivityManager) c.getSystemService("connectivity");
        NetworkInfo netInfo = cm.getActiveNetworkInfo();
        return netInfo != null && netInfo.isConnectedOrConnecting();
    }

    public static int closestSize(int width, int height, int[] heights) {
        if (heights.length != 0) {
            int ret = heights[0];
            int diff = Integer.MAX_VALUE;
            for (int i = 0; i < heights.length; i++) {
                int newHeightDiff = Math.abs(heights[i] - height);
                int newWidthDiff = Math.abs(((heights[i] * 2) / 3) - width);
                int newMinDiff = Math.min(newWidthDiff, newHeightDiff);
                if (newMinDiff < diff) {
                    ret = heights[i];
                    diff = newMinDiff;
                }
            }
            return ret;
        }
        return height;
    }

    private static String convToHex(byte[] data) {
        StringBuilder buf = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            int halfbyte = (data[i] >>> 4) & 15;
            int two_halfs = 0;
            while (true) {
                if (halfbyte >= 0 && halfbyte <= 9) {
                    buf.append((char) (halfbyte + 48));
                } else {
                    buf.append((char) ((halfbyte - 10) + 97));
                }
                halfbyte = data[i] & 15;
                int two_halfs2 = two_halfs + 1;
                if (two_halfs >= 1) {
                    break;
                }
                two_halfs = two_halfs2;
            }
        }
        return buf.toString();
    }

    public static String SHA1(String text) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] bArr = new byte[40];
            md.update(text.getBytes("iso-8859-1"), 0, text.length());
            byte[] sha1hash = md.digest();
            return convToHex(sha1hash);
        } catch (Exception e) {
            return "";
        }
    }

    public static String getUDID(Context c) {
        return com.outfit7.funnetworks.util.Util.getUDID(c);
    }

    public static String getUDID(Context c, boolean getUid) {
        return com.outfit7.funnetworks.util.Util.getUDID(c, getUid);
    }

    public static String getVersionName(Context c) {
        return com.outfit7.funnetworks.util.Util.getVersionName(c);
    }

    public static int getRandomIndex(int range) {
        return RANDOM_GEN.nextInt(range);
    }

    public static int getWeightedRandomIndex(int[] weights) {
        int sum = 0;
        for (int weight : weights) {
            sum += weight;
        }
        int random = RANDOM_GEN.nextInt(sum);
        int sum2 = 0;
        for (int i = 0; i < weights.length; i++) {
            sum2 += weights[i];
            if (sum2 > random) {
                return i;
            }
        }
        return -1;
    }

    public static BitmapDrawable resize(float newWidth, float newHeight, BitmapDrawable bdImage) {
        Bitmap bitmapOrig = bdImage.getBitmap();
        float scaleWidth = newWidth / bitmapOrig.getWidth();
        float scaleHeight = newHeight / bitmapOrig.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(scaleWidth, scaleHeight);
        Bitmap resizedBitmap = Bitmap.createBitmap(bitmapOrig, 0, 0, bitmapOrig.getWidth(), bitmapOrig.getHeight(), matrix, true);
        BitmapDrawable bitmapDrawableResized = new BitmapDrawable(resizedBitmap);
        return bitmapDrawableResized;
    }

    public static boolean isPhoneRooted() {
        return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
    }

    public static boolean fileExists(String pathToFile) {
        return fileExists(pathToFile, false);
    }

    public static boolean fileExists(String pathToFile, boolean shortName) {
        if (shortName) {
            pathToFile = TalkingFriendsApplication.getPathToApplicationDir() + pathToFile;
        }
        return new File(pathToFile).exists();
    }

    public static void loadBitmapImageFromFile(String pathToImage, ImageView imageView) {
        ImageView errorImage = new ImageView(imageView.getContext());
        errorImage.setImageResource(R.drawable.ic_delete);
        loadBitmapImageFromFile(pathToImage, imageView, errorImage);
    }

    public static void loadBitmapImageFromFile(String pathToImage, final ImageView imageView, final ImageView errorImage) {
        try {
            final Bitmap bitmap = UnscaledBitmapLoader.decodeFile(pathToImage, null, imageView.getLayoutParams().width, imageView.getLayoutParams().height);
            imageView.post(new Runnable() { // from class: com.outfit7.util.Util.2
                @Override // java.lang.Runnable
                public void run() {
                    if (errorImage != null) {
                        errorImage.setVisibility(8);
                    }
                    imageView.setImageBitmap(bitmap);
                    imageView.setVisibility(0);
                    imageView.invalidate();
                }
            });
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.error(e.getMessage());
            if (errorImage != null) {
                errorImage.post(new Runnable() { // from class: com.outfit7.util.Util.3
                    @Override // java.lang.Runnable
                    public void run() {
                        imageView.setImageDrawable(null);
                        imageView.setVisibility(8);
                        errorImage.setVisibility(0);
                        errorImage.invalidate();
                    }
                });
            }
        }
    }

    public static Runnable loadBitmapImageFromFileAsynch(final String pathToImage, final ImageView image) {
        Runnable runnable = new Runnable() { // from class: com.outfit7.util.Util.4
            @Override // java.lang.Runnable
            public void run() {
                Util.loadBitmapImageFromFile(pathToImage, image);
            }
        };
        QueueDispatcher.getInstance().postFirst(runnable);
        return runnable;
    }

    public static Bitmap loadBitmapImageFromURL(String url) {
        return loadBitmapImageFromURL(url, 0, 0);
    }

    public static Bitmap loadBitmapImageFromURL(String url, int width, int height) {
        try {
            URL aURL = new URL(url);
            URLConnection connection = aURL.openConnection();
            connection.setReadTimeout(5000);
            connection.connect();
            InputStream inputStream = connection.getInputStream();
            Bitmap bitmap = UnscaledBitmapLoader.decodeStream(inputStream, null, width, height);
            inputStream.close();
            return bitmap;
        } catch (Exception e) {
            com.outfit7.funnetworks.util.Logger.error(TAG, "Error - URL: " + url, (Throwable) e);
            return null;
        }
    }

    public static Runnable loadBitmapImageFromURLAsynch(final String url, final ImageView image) {
        Runnable runnable = new Runnable() { // from class: com.outfit7.util.Util.5
            @Override // java.lang.Runnable
            public void run() {
                final Bitmap bitmap = Util.loadBitmapImageFromURL(url, image.getWidth(), image.getHeight());
                image.post(new Runnable() { // from class: com.outfit7.util.Util.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        image.setImageBitmap(bitmap);
                        image.setVisibility(0);
                        image.invalidate();
                    }
                });
            }
        };
        QueueDispatcher.getInstance().postFirst(runnable);
        return runnable;
    }

    public static Bitmap fetchAndSaveBitmapToCacheFromURL(String url, String pathToFile) throws Exception {
        return fetchAndSaveBitmapToCacheFromURL(url, pathToFile, 0, 0);
    }

    public static Bitmap fetchAndSaveBitmapToCacheFromURL(String url, String pathToFile, int width, int height) throws Exception {
        MyHttpResponse httpResponse = RESTClient.getResponse(url);
        if (httpResponse != null) {
            if (httpResponse.getResponseCode() == 404) {
                httpResponse.closeConnection();
                throw new Exception(httpResponse.getResponseMessage());
            }
            InputStream inputStream = httpResponse.getResponse();
            File file = new File(pathToFile);
            if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
                httpResponse.closeConnection();
                return null;
            }
            try {
                byte[] buffer = new byte[1024];
                FileOutputStream fileOutputStream = new FileOutputStream(pathToFile);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
                for (int bytesRead = inputStream.read(buffer); bytesRead > 0; bytesRead = inputStream.read(buffer)) {
                    fileOutputStream.write(buffer, 0, bytesRead);
                    byteArrayOutputStream.write(buffer, 0, bytesRead);
                }
                inputStream.close();
                fileOutputStream.flush();
                fileOutputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                Bitmap bitmapDecodeStream = UnscaledBitmapLoader.decodeStream(byteArrayInputStream, null, width, height);
                byteArrayInputStream.close();
                return bitmapDecodeStream;
            } catch (Exception e) {
                com.outfit7.funnetworks.util.Logger.error("Error - URL: '" + url + "'");
                return null;
            } finally {
                httpResponse.closeConnection();
            }
        }
        return null;
    }

    public static Runnable fetchAndSaveBitmapToCacheFromURLAsynch(final String url, final String pathToFile, final ImageView imageView) {
        Runnable runnable = new Runnable() { // from class: com.outfit7.util.Util.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Bitmap imageBitmap = Util.fetchAndSaveBitmapToCacheFromURL(url, pathToFile, imageView.getLayoutParams().width, imageView.getLayoutParams().height);
                    Util.showImage(imageView, imageBitmap);
                } catch (Exception e) {
                    Util.showErrorImage(imageView);
                }
            }
        };
        QueueDispatcher.getInstance().postFirst(runnable);
        return runnable;
    }

    public static void showImage(final ImageView imageView, final Bitmap imageBitmap) {
        imageView.post(new Runnable() { // from class: com.outfit7.util.Util.7
            @Override // java.lang.Runnable
            public void run() {
                imageView.setImageBitmap(imageBitmap);
                imageView.setAnimation(AnimationUtils.loadAnimation(imageView.getContext(), com.outfit7.talkingfriends.R.anim.net_icon_fade_in));
                imageView.setVisibility(0);
                imageView.invalidate();
            }
        });
    }

    public static void showErrorImage(final ImageView errorImageView) {
        errorImageView.post(new Runnable() { // from class: com.outfit7.util.Util.8
            @Override // java.lang.Runnable
            public void run() {
                errorImageView.setScaleType(ImageView.ScaleType.CENTER);
                errorImageView.setImageResource(R.drawable.ic_delete);
                errorImageView.setVisibility(0);
                errorImageView.invalidate();
            }
        });
    }

    public static boolean saveBitmapToFile(String path, Bitmap bitmap) {
        File file = new File(path);
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            return false;
        }
        int size = bitmap.getHeight() * bitmap.getRowBytes();
        ByteBuffer buffer = ByteBuffer.allocate(size);
        bitmap.copyPixelsToBuffer(buffer);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(buffer.array());
            fileOutputStream.flush();
            fileOutputStream.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            com.outfit7.funnetworks.util.Logger.error(e.getMessage());
            return false;
        }
    }

    public static boolean checkSdCard(Context c) {
        String state = Environment.getExternalStorageState();
        if ("mounted".equals(state)) {
            return ActivityCompat.checkSelfPermission(c, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
        }
        if ("mounted_ro".equals(state)) {
        }
        return false;
    }

    public static boolean showSdCardNeededMessage(MainProxy activity) {
        if (activity.askForStoragePermission()) {
            return true;
        }
        String msg = activity.getString(com.outfit7.talkingfriends.R.string.sd_card_missing);
        Toast.makeText(activity, msg, 1).show();
        return false;
    }

    public static boolean isMicrophonePermissionGranted(Activity activity) {
        return ActivityCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") == 0;
    }

    public static void showNeutralAlertWindow(Activity activity, int rIDmessage) {
        showNeutralAlertWindow(activity, activity.getString(rIDmessage));
    }

    public static void showNeutralAlertWindow(final Activity activity, final String message) {
        activity.runOnUiThread(new Runnable() { // from class: com.outfit7.util.Util.9
            @Override // java.lang.Runnable
            public void run() {
                Util.showNeutralAlertWindowNonUIThread(activity, message);
            }
        });
    }

    public static AlertDialog showNeutralAlertWindowNonUIThread(Activity activity, String message) {
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setMessage(message);
        builder.setNeutralButton(com.outfit7.talkingfriends.R.string.ok, new DialogInterface.OnClickListener() { // from class: com.outfit7.util.Util.10
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        return builder.show();
    }

    public static String byteArray2Hex(byte[] hash) {
        Formatter formatter = new Formatter();
        for (byte b : hash) {
            formatter.format("%02x", Byte.valueOf(b));
        }
        return formatter.toString();
    }

    public static void resizeDialog(Dialog d, Context c) {
        if (MainProxy.shouldUseShortSide && c.getString(com.outfit7.talkingfriends.R.string.scaleFactor).equals("1.0")) {
            d.getWindow().setLayout(com.outfit7.funnetworks.util.Util.dpToPx(c, 384), -2);
        }
    }

    public static boolean isAnimationRunning(AnimatingThread animation) {
        if (animation == null || animation.quit) {
            return false;
        }
        return animation.isAnimationExecuting();
    }

    public static long getFreeInternalStorageSize() {
        File path = Environment.getDataDirectory();
        StatFs stat = new StatFs(path.getPath());
        long blockSize = stat.getBlockSize();
        long availableBlocks = stat.getAvailableBlocks();
        return availableBlocks * blockSize;
    }

    public static void sendEmailWithFileAttachments(String subject, String text, String[] filePaths, Activity activity) {
        Intent emailIntent = new Intent("android.intent.action.SEND_MULTIPLE");
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(emailIntent, "android.intent.extra.SUBJECT", subject);
        safedk_Intent_putExtra_123208af15330635a9d4be1224cecaa0(emailIntent, "android.intent.extra.TEXT", text);
        ArrayList<Uri> uris = new ArrayList<>();
        for (String file : filePaths) {
            File fileIn = new File(file);
            Uri u = Uri.fromFile(fileIn);
            uris.add(u);
        }
        safedk_Intent_putParcelableArrayListExtra_096b34cc15d638d8e580903da2b252b9(emailIntent, "android.intent.extra.STREAM", uris);
        safedk_Intent_setType_2c6cf40cea6f6cb27bf529de9a81db02(emailIntent, AudienceNetworkActivity.WEBVIEW_MIME_TYPE);
        safedk_Activity_startActivityForResult_206f42f0b65887e835d87ee52d14d221(activity, emailIntent, 1);
    }

    public static Typeface getFont(String pathToFont, AssetManager assetManager) {
        if (pathToFont == null || pathToFont.equals("")) {
            return null;
        }
        return Typeface.createFromAsset(assetManager, pathToFont);
    }

    public static SpannableStringBuilder getSpannableString(Context context, String firstPart, int img, String secondPart) {
        SpannableStringBuilder builder = new SpannableStringBuilder();
        if (Build.VERSION.SDK_INT >= 21) {
            builder.append((CharSequence) firstPart).append("i", new ImageSpan(context, img, 0), 0).append((CharSequence) secondPart);
        } else if (Build.VERSION.SDK_INT >= 1) {
            builder.append((CharSequence) firstPart).append((CharSequence) "i");
            builder.setSpan(new ImageSpan(context, img, 0), builder.length() - 1, builder.length(), 0);
            builder.append((CharSequence) secondPart);
        }
        return builder;
    }
}
