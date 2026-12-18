package iqzone;

import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.sdk.constants.Constants;
import com.outfit7.talkingfriends.animations.DefaultSpeechAnimation;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.IQzoneFilesBridge;
import com.safedk.android.internal.partials.IQzoneNetworkBridge;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: AssetsRunnable.java */
/* JADX INFO: loaded from: classes3.dex */
public class ew {
    private static final Logger a = null;
    private static final Set<String> b = null;
    private static final my<Boolean> e = null;
    private final fj c;
    private final mz<String> d;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ew;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ew;-><clinit>()V");
            safedk_ew_clinit_c41b2af050920e10ee230f9807112903();
            startTimeStats.stopMeasure("Liqzone/ew;-><clinit>()V");
        }
    }

    static void safedk_ew_clinit_c41b2af050920e10ee230f9807112903() {
        a = LoggerFactory.getLogger(ew.class);
        b = new HashSet();
        b.add("venture".toLowerCase(Locale.getDefault()));
        b.add("HTC Wildfire S".toLowerCase(Locale.getDefault()));
        b.add("htc wildfire".toLowerCase(Locale.getDefault()));
        b.add("Prism".toLowerCase(Locale.getDefault()));
        b.add("C5120".toLowerCase(Locale.getDefault()));
        b.add("LG-VS700".toLowerCase(Locale.getDefault()));
        b.add("SPH-M580".toLowerCase(Locale.getDefault()));
        b.add("SPH-M820-BST".toLowerCase(Locale.getDefault()));
        b.add("Blade S".toLowerCase(Locale.getDefault()));
        b.add("HUAWEI-M920".toLowerCase(Locale.getDefault()));
        e = new mw();
    }

    public ew(fj context, mz<String> assets) {
        this.d = assets;
        this.c = context;
    }

    public void a() {
        File cacheDir;
        String imageNameMinusPNG;
        try {
            synchronized (e) {
                if (e.b() == null || !e.b().booleanValue()) {
                    a.info("ASSETS NOT READY, downloading them");
                    try {
                        a(this.c, this.d.b());
                        String assetLocation = this.d.b();
                        List<String> imageNames = new ArrayList<>();
                        imageNames.add("forward_demo.png");
                        imageNames.add("info_demo.png");
                        imageNames.add("pause_demo.png");
                        imageNames.add("play_demo.png");
                        imageNames.add("rewind_demo.png");
                        imageNames.add("sound_demo.png");
                        imageNames.add("sound_on_demo.png");
                        if (this.c.b()) {
                            cacheDir = new File(IQzoneFilesBridge.fileGetPath(this.c.c()) + "/iqzone/images");
                        } else {
                            cacheDir = new File(IQzoneFilesBridge.fileGetPath(this.c.d()) + "/iqzone/images");
                        }
                        IQzoneFilesBridge.fileMkdirs(cacheDir);
                        for (String imageName : imageNames) {
                            if (imageName.contains(".png")) {
                                imageNameMinusPNG = imageName.replace(".png", "");
                            } else {
                                imageNameMinusPNG = imageName.replace(DefaultSpeechAnimation.DOT_JPG, "");
                            }
                            File imageFile = new File(cacheDir, imageNameMinusPNG);
                            if (IQzoneFilesBridge.fileExists(imageFile)) {
                                if (IQzoneFilesBridge.fileLength(imageFile) == 0) {
                                    IQzoneFilesBridge.fileDelete(imageFile);
                                } else if (imageName.contains(".mp4")) {
                                    continue;
                                } else {
                                    fk bitmap = this.c.a(imageFile);
                                    if (bitmap == null) {
                                        IQzoneFilesBridge.fileDelete(imageFile);
                                    } else {
                                        continue;
                                    }
                                }
                            }
                            FileOutputStream out = IQzoneFilesBridge.fileOutputStreamCtor(imageFile);
                            a.debug("delete " + assetLocation + imageName);
                            a(out, assetLocation + imageName);
                            File downloaded = new File(cacheDir, imageNameMinusPNG);
                            if (IQzoneFilesBridge.fileLength(downloaded) == 0) {
                                a.error("<AssetsRunnable><1>, ERROR DOWNLOADING : " + imageName);
                                throw new Exception("<AssetsRunnable><2>, failed to download: " + imageName + " from:" + assetLocation + imageName);
                            }
                            if (imageName.contains(".mp4")) {
                                continue;
                            } else {
                                fk bitmap2 = this.c.a(imageFile);
                                if (bitmap2 == null) {
                                    throw new Exception("<AssetsRunnable><3>, failed to convert: " + imageName);
                                }
                            }
                        }
                        List<String> imageNames2 = new ArrayList<>();
                        File cacheDir2 = n.a("postitial-configuration/postitial-assets", this.c);
                        IQzoneFilesBridge.fileMkdirs(cacheDir2);
                        for (String imageName2 : imageNames2) {
                            File imageFile2 = new File(cacheDir2, imageName2);
                            if (IQzoneFilesBridge.fileExists(imageFile2)) {
                                if (IQzoneFilesBridge.fileLength(imageFile2) == 0) {
                                    IQzoneFilesBridge.fileDelete(imageFile2);
                                } else if (System.currentTimeMillis() - imageFile2.lastModified() > 259200000) {
                                    IQzoneFilesBridge.fileDelete(imageFile2);
                                } else {
                                    a.debug("deleted continueing");
                                }
                            }
                            FileOutputStream out2 = IQzoneFilesBridge.fileOutputStreamCtor(imageFile2);
                            a(out2, assetLocation + imageName2);
                            File downloaded2 = new File(cacheDir2, imageName2);
                            if (IQzoneFilesBridge.fileLength(downloaded2) == 0) {
                                throw new Exception("<AssetsRunnable><4>, failed to download: " + imageName2 + " from:" + assetLocation + imageName2);
                            }
                        }
                        a.debug("Assets done downloading.");
                        e.a(true);
                    } catch (Exception e2) {
                        a.error("<AssetsRunnable><5>, ERROR:", (Throwable) e2);
                    }
                }
            }
        } catch (Exception e3) {
            a.error(HttpFunctions.ERROR_PREFIX, (Throwable) e3);
        }
    }

    public static void a(OutputStream out, String urlString) throws Throwable {
        BufferedInputStream in = null;
        try {
            try {
                URL url = new URL(urlString);
                URI uri = new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef());
                BufferedInputStream in2 = new BufferedInputStream(IQzoneNetworkBridge.urlOpenStream(uri.toURL()));
                try {
                    byte[] data = new byte[1024];
                    while (true) {
                        int count = in2.read(data, 0, 1024);
                        if (count == -1) {
                            break;
                        } else {
                            out.write(data, 0, count);
                        }
                    }
                    out.flush();
                    if (in2 != null) {
                        in2.close();
                    }
                    if (out != null) {
                        out.close();
                    }
                } catch (URISyntaxException e2) {
                    e = e2;
                    throw new IOException(Constants.ParametersKeys.FAILED, e);
                } catch (Throwable th) {
                    th = th;
                    in = in2;
                    if (in != null) {
                        in.close();
                    }
                    if (out != null) {
                        out.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (URISyntaxException e3) {
            e = e3;
        }
    }

    private static void a(fj context, String assets) throws Throwable {
        try {
            List<String> imageNames = new ArrayList<>();
            imageNames.add("close.png");
            File cacheDir = n.a("postitial-configuration/postitial-assets", context);
            IQzoneFilesBridge.fileMkdirs(cacheDir);
            for (String imageName : imageNames) {
                String imageNameMinusPNG = imageName.replace(".png", "");
                File imageFile = new File(cacheDir, imageNameMinusPNG);
                if (IQzoneFilesBridge.fileExists(imageFile)) {
                    if (IQzoneFilesBridge.fileLength(imageFile) == 0) {
                        IQzoneFilesBridge.fileDelete(imageFile);
                    } else {
                        fk bitmap = context.a(imageFile);
                        if (bitmap == null) {
                            IQzoneFilesBridge.fileDelete(imageFile);
                        } else {
                            continue;
                        }
                    }
                }
                FileOutputStream out = IQzoneFilesBridge.fileOutputStreamCtor(imageFile);
                a(out, assets + imageName);
                File downloaded = new File(cacheDir, imageNameMinusPNG);
                if (IQzoneFilesBridge.fileLength(downloaded) == 0) {
                    throw new Exception("<AssetsRunnable><7>, failed to download: " + imageName);
                }
                fk bitmap2 = context.a(imageFile);
                if (bitmap2 == null) {
                    throw new Exception("<AssetsRunnable><8>, failed to convert: " + imageName);
                }
            }
        } catch (Exception e2) {
            a.error("<AssetsRunnable><9>, ERROR:", (Throwable) e2);
        }
    }
}
