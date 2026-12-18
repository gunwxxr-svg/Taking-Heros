package iqzone;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.widget.MediaController;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: VideoView.java */
/* JADX INFO: loaded from: classes4.dex */
public class nj extends SurfaceView implements MediaController.MediaPlayerControl {
    private static final Logger d = null;
    private final MediaPlayer.OnErrorListener A;
    private final MediaPlayer.OnBufferingUpdateListener B;
    private int C;
    MediaPlayer.OnVideoSizeChangedListener a;
    MediaPlayer.OnPreparedListener b;
    SurfaceHolder.Callback c;
    private final String e;
    private Uri f;
    private int g;
    private int h;
    private int i;
    private SurfaceHolder j;
    private MediaPlayer k;
    private int l;
    private int m;
    private int n;
    private int o;
    private MediaController p;
    private MediaPlayer.OnCompletionListener q;
    private MediaPlayer.OnPreparedListener r;
    private int s;
    private MediaPlayer.OnErrorListener t;
    private int u;
    private boolean v;
    private boolean w;
    private boolean x;
    private final Context y;
    private final MediaPlayer.OnCompletionListener z;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;-><clinit>()V");
            safedk_nj_clinit_758125e1515898a14fec2e8edfd572c4();
            startTimeStats.stopMeasure("Liqzone/nj;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public nj(Context context) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Liqzone/nj;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ int a(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->a(Liqzone/nj;)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->a(Liqzone/nj;)I");
        int iSafedk_nj_a_0ac8e6de347d8ac04d963985ee8a4995 = safedk_nj_a_0ac8e6de347d8ac04d963985ee8a4995(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->a(Liqzone/nj;)I");
        return iSafedk_nj_a_0ac8e6de347d8ac04d963985ee8a4995;
    }

    static /* synthetic */ int a(nj x0, int x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->a(Liqzone/nj;I)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->a(Liqzone/nj;I)I");
        int iSafedk_nj_a_47c9d46f6b27c67507289e52a9ddab32 = safedk_nj_a_47c9d46f6b27c67507289e52a9ddab32(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->a(Liqzone/nj;I)I");
        return iSafedk_nj_a_47c9d46f6b27c67507289e52a9ddab32;
    }

    static /* synthetic */ SurfaceHolder a(nj x0, SurfaceHolder x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->a(Liqzone/nj;Landroid/view/SurfaceHolder;)Landroid/view/SurfaceHolder;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (SurfaceHolder) DexBridge.generateEmptyObject("Landroid/view/SurfaceHolder;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->a(Liqzone/nj;Landroid/view/SurfaceHolder;)Landroid/view/SurfaceHolder;");
        SurfaceHolder surfaceHolderSafedk_nj_a_904f260d1cae1f7a8ce1d3e8e87742d9 = safedk_nj_a_904f260d1cae1f7a8ce1d3e8e87742d9(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->a(Liqzone/nj;Landroid/view/SurfaceHolder;)Landroid/view/SurfaceHolder;");
        return surfaceHolderSafedk_nj_a_904f260d1cae1f7a8ce1d3e8e87742d9;
    }

    private void a(boolean cleartargetstate) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->a(Z)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->a(Z)V");
            safedk_nj_a_c76b99ad21d3616e1338a94f689b0f7a(cleartargetstate);
            startTimeStats.stopMeasure("Liqzone/nj;->a(Z)V");
        }
    }

    static /* synthetic */ boolean a(nj x0, boolean x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->a(Liqzone/nj;Z)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->a(Liqzone/nj;Z)Z");
        boolean zSafedk_nj_a_01f7d03b8bd6ab43b7e5dfe392245d9d = safedk_nj_a_01f7d03b8bd6ab43b7e5dfe392245d9d(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->a(Liqzone/nj;Z)Z");
        return zSafedk_nj_a_01f7d03b8bd6ab43b7e5dfe392245d9d;
    }

    static /* synthetic */ int b(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->b(Liqzone/nj;)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->b(Liqzone/nj;)I");
        int iSafedk_nj_b_7c2fe9fc510ae55dc6bfbbc7b59959a0 = safedk_nj_b_7c2fe9fc510ae55dc6bfbbc7b59959a0(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->b(Liqzone/nj;)I");
        return iSafedk_nj_b_7c2fe9fc510ae55dc6bfbbc7b59959a0;
    }

    static /* synthetic */ int b(nj x0, int x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->b(Liqzone/nj;I)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->b(Liqzone/nj;I)I");
        int iSafedk_nj_b_6ed38ddb231e97fa2f26ed4388aff931 = safedk_nj_b_6ed38ddb231e97fa2f26ed4388aff931(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->b(Liqzone/nj;I)I");
        return iSafedk_nj_b_6ed38ddb231e97fa2f26ed4388aff931;
    }

    static /* synthetic */ Logger b() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->b()Lorg/slf4j/Logger;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return null;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->b()Lorg/slf4j/Logger;");
        Logger loggerSafedk_nj_b_4f1c30dec048408a4edf3e4334a43bcb = safedk_nj_b_4f1c30dec048408a4edf3e4334a43bcb();
        startTimeStats.stopMeasure("Liqzone/nj;->b()Lorg/slf4j/Logger;");
        return loggerSafedk_nj_b_4f1c30dec048408a4edf3e4334a43bcb;
    }

    static /* synthetic */ boolean b(nj x0, boolean x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->b(Liqzone/nj;Z)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->b(Liqzone/nj;Z)Z");
        boolean zSafedk_nj_b_196d23540889e5d702439eb273765e6a = safedk_nj_b_196d23540889e5d702439eb273765e6a(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->b(Liqzone/nj;Z)Z");
        return zSafedk_nj_b_196d23540889e5d702439eb273765e6a;
    }

    static /* synthetic */ int c(nj x0, int x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->c(Liqzone/nj;I)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->c(Liqzone/nj;I)I");
        int iSafedk_nj_c_80c9aadbbbdcbc2fdf650727eec30bf7 = safedk_nj_c_80c9aadbbbdcbc2fdf650727eec30bf7(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->c(Liqzone/nj;I)I");
        return iSafedk_nj_c_80c9aadbbbdcbc2fdf650727eec30bf7;
    }

    static /* synthetic */ MediaPlayer.OnPreparedListener c(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->c(Liqzone/nj;)Landroid/media/MediaPlayer$OnPreparedListener;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (MediaPlayer.OnPreparedListener) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer$OnPreparedListener;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->c(Liqzone/nj;)Landroid/media/MediaPlayer$OnPreparedListener;");
        MediaPlayer.OnPreparedListener onPreparedListenerSafedk_nj_c_4d7967c665509db8f8f3084d407c344a = safedk_nj_c_4d7967c665509db8f8f3084d407c344a(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->c(Liqzone/nj;)Landroid/media/MediaPlayer$OnPreparedListener;");
        return onPreparedListenerSafedk_nj_c_4d7967c665509db8f8f3084d407c344a;
    }

    private void c() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->c()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->c()V");
            safedk_nj_c_22869324ed9ecc5da4d714d39ea61879();
            startTimeStats.stopMeasure("Liqzone/nj;->c()V");
        }
    }

    static /* synthetic */ boolean c(nj x0, boolean x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->c(Liqzone/nj;Z)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->c(Liqzone/nj;Z)Z");
        boolean zSafedk_nj_c_97ea926af357a4240ef509004e9b4b97 = safedk_nj_c_97ea926af357a4240ef509004e9b4b97(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->c(Liqzone/nj;Z)Z");
        return zSafedk_nj_c_97ea926af357a4240ef509004e9b4b97;
    }

    static /* synthetic */ int d(nj x0, int x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->d(Liqzone/nj;I)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->d(Liqzone/nj;I)I");
        int iSafedk_nj_d_e657176d7ba3768ec8c33f9cc1865d5e = safedk_nj_d_e657176d7ba3768ec8c33f9cc1865d5e(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->d(Liqzone/nj;I)I");
        return iSafedk_nj_d_e657176d7ba3768ec8c33f9cc1865d5e;
    }

    static /* synthetic */ MediaPlayer d(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->d(Liqzone/nj;)Landroid/media/MediaPlayer;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (MediaPlayer) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->d(Liqzone/nj;)Landroid/media/MediaPlayer;");
        MediaPlayer mediaPlayerSafedk_nj_d_80ba57cd9a564929f7f277e50efd3c1c = safedk_nj_d_80ba57cd9a564929f7f277e50efd3c1c(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->d(Liqzone/nj;)Landroid/media/MediaPlayer;");
        return mediaPlayerSafedk_nj_d_80ba57cd9a564929f7f277e50efd3c1c;
    }

    private void d() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->d()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->d()V");
            safedk_nj_d_c4acf7cd25d37623343d8585945dfd8e();
            startTimeStats.stopMeasure("Liqzone/nj;->d()V");
        }
    }

    static /* synthetic */ void d(nj x0, boolean x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->d(Liqzone/nj;Z)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->d(Liqzone/nj;Z)V");
            safedk_nj_d_e3f9f56afd70f5a45be26da5360422ec(x0, x1);
            startTimeStats.stopMeasure("Liqzone/nj;->d(Liqzone/nj;Z)V");
        }
    }

    static /* synthetic */ int e(nj x0, int x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->e(Liqzone/nj;I)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->e(Liqzone/nj;I)I");
        int iSafedk_nj_e_3dd2559d70cf6aab9e4b4519da898c04 = safedk_nj_e_3dd2559d70cf6aab9e4b4519da898c04(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->e(Liqzone/nj;I)I");
        return iSafedk_nj_e_3dd2559d70cf6aab9e4b4519da898c04;
    }

    static /* synthetic */ MediaController e(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->e(Liqzone/nj;)Landroid/widget/MediaController;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return new MediaController(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->e(Liqzone/nj;)Landroid/widget/MediaController;");
        MediaController mediaControllerSafedk_nj_e_083a1eed64964ea3358880b34b4587fc = safedk_nj_e_083a1eed64964ea3358880b34b4587fc(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->e(Liqzone/nj;)Landroid/widget/MediaController;");
        return mediaControllerSafedk_nj_e_083a1eed64964ea3358880b34b4587fc;
    }

    private void e() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->e()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->e()V");
            safedk_nj_e_02af6526349a4ccfad0965e671f12e8f();
            startTimeStats.stopMeasure("Liqzone/nj;->e()V");
        }
    }

    static /* synthetic */ int f(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->f(Liqzone/nj;)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->f(Liqzone/nj;)I");
        int iSafedk_nj_f_9f1fef10a3379b59ac7846e989028810 = safedk_nj_f_9f1fef10a3379b59ac7846e989028810(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->f(Liqzone/nj;)I");
        return iSafedk_nj_f_9f1fef10a3379b59ac7846e989028810;
    }

    static /* synthetic */ int f(nj x0, int x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->f(Liqzone/nj;I)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->f(Liqzone/nj;I)I");
        int iSafedk_nj_f_924316111ababbd156c4520cd91cee91 = safedk_nj_f_924316111ababbd156c4520cd91cee91(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->f(Liqzone/nj;I)I");
        return iSafedk_nj_f_924316111ababbd156c4520cd91cee91;
    }

    private void f() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->f()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->f()V");
            safedk_nj_f_91ec53042035afa278874cc0748f8fae();
            startTimeStats.stopMeasure("Liqzone/nj;->f()V");
        }
    }

    static /* synthetic */ int g(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->g(Liqzone/nj;)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->g(Liqzone/nj;)I");
        int iSafedk_nj_g_878bd105c3bf10a4c534ee3fa7b9ff96 = safedk_nj_g_878bd105c3bf10a4c534ee3fa7b9ff96(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->g(Liqzone/nj;)I");
        return iSafedk_nj_g_878bd105c3bf10a4c534ee3fa7b9ff96;
    }

    static /* synthetic */ int g(nj x0, int x1) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->g(Liqzone/nj;I)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->g(Liqzone/nj;I)I");
        int iSafedk_nj_g_8c578cc779f2c07e2b15f0cb9330cd78 = safedk_nj_g_8c578cc779f2c07e2b15f0cb9330cd78(x0, x1);
        startTimeStats.stopMeasure("Liqzone/nj;->g(Liqzone/nj;I)I");
        return iSafedk_nj_g_8c578cc779f2c07e2b15f0cb9330cd78;
    }

    private boolean g() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->g()Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->g()Z");
        boolean zSafedk_nj_g_eb2d4a32844f659657e5ab31d0799db6 = safedk_nj_g_eb2d4a32844f659657e5ab31d0799db6();
        startTimeStats.stopMeasure("Liqzone/nj;->g()Z");
        return zSafedk_nj_g_eb2d4a32844f659657e5ab31d0799db6;
    }

    static /* synthetic */ int h(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->h(Liqzone/nj;)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->h(Liqzone/nj;)I");
        int iSafedk_nj_h_33ab34a83a117e617ad0bbe07e391723 = safedk_nj_h_33ab34a83a117e617ad0bbe07e391723(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->h(Liqzone/nj;)I");
        return iSafedk_nj_h_33ab34a83a117e617ad0bbe07e391723;
    }

    static /* synthetic */ int i(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->i(Liqzone/nj;)I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->i(Liqzone/nj;)I");
        int iSafedk_nj_i_53abd99b734ae139a536a8be3d4a9253 = safedk_nj_i_53abd99b734ae139a536a8be3d4a9253(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->i(Liqzone/nj;)I");
        return iSafedk_nj_i_53abd99b734ae139a536a8be3d4a9253;
    }

    static /* synthetic */ MediaPlayer.OnCompletionListener j(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->j(Liqzone/nj;)Landroid/media/MediaPlayer$OnCompletionListener;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (MediaPlayer.OnCompletionListener) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer$OnCompletionListener;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->j(Liqzone/nj;)Landroid/media/MediaPlayer$OnCompletionListener;");
        MediaPlayer.OnCompletionListener onCompletionListenerSafedk_nj_j_f0e2682b80b3c337f3aefdd36fe81fc3 = safedk_nj_j_f0e2682b80b3c337f3aefdd36fe81fc3(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->j(Liqzone/nj;)Landroid/media/MediaPlayer$OnCompletionListener;");
        return onCompletionListenerSafedk_nj_j_f0e2682b80b3c337f3aefdd36fe81fc3;
    }

    static /* synthetic */ MediaPlayer.OnErrorListener k(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->k(Liqzone/nj;)Landroid/media/MediaPlayer$OnErrorListener;");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return (MediaPlayer.OnErrorListener) DexBridge.generateEmptyObject("Landroid/media/MediaPlayer$OnErrorListener;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->k(Liqzone/nj;)Landroid/media/MediaPlayer$OnErrorListener;");
        MediaPlayer.OnErrorListener onErrorListenerSafedk_nj_k_bcf78c6aca4b2f8cd9993f816de99956 = safedk_nj_k_bcf78c6aca4b2f8cd9993f816de99956(x0);
        startTimeStats.stopMeasure("Liqzone/nj;->k(Liqzone/nj;)Landroid/media/MediaPlayer$OnErrorListener;");
        return onErrorListenerSafedk_nj_k_bcf78c6aca4b2f8cd9993f816de99956;
    }

    static /* synthetic */ void l(nj x0) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->l(Liqzone/nj;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->l(Liqzone/nj;)V");
            safedk_nj_l_bf0290e4ab2d5652529cb8ee992bff26(x0);
            startTimeStats.stopMeasure("Liqzone/nj;->l(Liqzone/nj;)V");
        }
    }

    public void a() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->a()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->a()V");
            safedk_nj_a_fae9b08f69ade4a6122bde58a400c427();
            startTimeStats.stopMeasure("Liqzone/nj;->a()V");
        }
    }

    public void a(Uri uri, Map<String, String> map) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->a(Landroid/net/Uri;Ljava/util/Map;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->a(Landroid/net/Uri;Ljava/util/Map;)V");
            safedk_nj_a_77c5bcfc84ec510f7d405ec99e87124f(uri, map);
            startTimeStats.stopMeasure("Liqzone/nj;->a(Landroid/net/Uri;Ljava/util/Map;)V");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canPause() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->canPause()Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->canPause()Z");
        boolean zSafedk_nj_canPause_6c03f027501f454b2761534a0d6ef7d0 = safedk_nj_canPause_6c03f027501f454b2761534a0d6ef7d0();
        startTimeStats.stopMeasure("Liqzone/nj;->canPause()Z");
        return zSafedk_nj_canPause_6c03f027501f454b2761534a0d6ef7d0;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekBackward() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->canSeekBackward()Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->canSeekBackward()Z");
        boolean zSafedk_nj_canSeekBackward_d69d2ab11ffe5909f9a20048df715506 = safedk_nj_canSeekBackward_d69d2ab11ffe5909f9a20048df715506();
        startTimeStats.stopMeasure("Liqzone/nj;->canSeekBackward()Z");
        return zSafedk_nj_canSeekBackward_d69d2ab11ffe5909f9a20048df715506;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean canSeekForward() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->canSeekForward()Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->canSeekForward()Z");
        boolean zSafedk_nj_canSeekForward_d087e38b23973d768c084e44680a9c5b = safedk_nj_canSeekForward_d087e38b23973d768c084e44680a9c5b();
        startTimeStats.stopMeasure("Liqzone/nj;->canSeekForward()Z");
        return zSafedk_nj_canSeekForward_d087e38b23973d768c084e44680a9c5b;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getAudioSessionId() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->getAudioSessionId()I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->getAudioSessionId()I");
        int iSafedk_nj_getAudioSessionId_9066de73fa9e7c0cbdc2dd813be8e237 = safedk_nj_getAudioSessionId_9066de73fa9e7c0cbdc2dd813be8e237();
        startTimeStats.stopMeasure("Liqzone/nj;->getAudioSessionId()I");
        return iSafedk_nj_getAudioSessionId_9066de73fa9e7c0cbdc2dd813be8e237;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getBufferPercentage() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->getBufferPercentage()I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->getBufferPercentage()I");
        int iSafedk_nj_getBufferPercentage_b8ba4042dbe3d37125fe5dee9a5e24de = safedk_nj_getBufferPercentage_b8ba4042dbe3d37125fe5dee9a5e24de();
        startTimeStats.stopMeasure("Liqzone/nj;->getBufferPercentage()I");
        return iSafedk_nj_getBufferPercentage_b8ba4042dbe3d37125fe5dee9a5e24de;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getCurrentPosition() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->getCurrentPosition()I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->getCurrentPosition()I");
        int iSafedk_nj_getCurrentPosition_45db97a099c7eead3cb29b930ffd3d0c = safedk_nj_getCurrentPosition_45db97a099c7eead3cb29b930ffd3d0c();
        startTimeStats.stopMeasure("Liqzone/nj;->getCurrentPosition()I");
        return iSafedk_nj_getCurrentPosition_45db97a099c7eead3cb29b930ffd3d0c;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public int getDuration() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->getDuration()I");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->getDuration()I");
        int iSafedk_nj_getDuration_58c980e41504557106eda54b1547b5e9 = safedk_nj_getDuration_58c980e41504557106eda54b1547b5e9();
        startTimeStats.stopMeasure("Liqzone/nj;->getDuration()I");
        return iSafedk_nj_getDuration_58c980e41504557106eda54b1547b5e9;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public boolean isPlaying() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->isPlaying()Z");
        boolean zSafedk_nj_isPlaying_08034257a55230bed07093f33107518e = safedk_nj_isPlaying_08034257a55230bed07093f33107518e();
        startTimeStats.stopMeasure("Liqzone/nj;->isPlaying()Z");
        return zSafedk_nj_isPlaying_08034257a55230bed07093f33107518e;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onKeyDown(keyCode, event);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        boolean zSafedk_nj_onKeyDown_518c6f7936a441e6197c018b93ca32fb = safedk_nj_onKeyDown_518c6f7936a441e6197c018b93ca32fb(keyCode, event);
        startTimeStats.stopMeasure("Liqzone/nj;->onKeyDown(ILandroid/view/KeyEvent;)Z");
        return zSafedk_nj_onKeyDown_518c6f7936a441e6197c018b93ca32fb;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->onMeasure(II)V");
            safedk_nj_onMeasure_a7315236e25b665aaf4cf961ce5e4e8e(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Liqzone/nj;->onMeasure(II)V");
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onTouchEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_nj_onTouchEvent_84d3f0aba712ba166ee91d2a4304ea3c = safedk_nj_onTouchEvent_84d3f0aba712ba166ee91d2a4304ea3c(ev);
        startTimeStats.stopMeasure("Liqzone/nj;->onTouchEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_nj_onTouchEvent_84d3f0aba712ba166ee91d2a4304ea3c;
    }

    @Override // android.view.View
    public boolean onTrackballEvent(MotionEvent ev) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->onTrackballEvent(Landroid/view/MotionEvent;)Z");
        if (!DexBridge.isSDKEnabled("com.IQzone")) {
            super.onTrackballEvent(ev);
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->onTrackballEvent(Landroid/view/MotionEvent;)Z");
        boolean zSafedk_nj_onTrackballEvent_8545ed62a63493c51dc8e15a11f9dcdd = safedk_nj_onTrackballEvent_8545ed62a63493c51dc8e15a11f9dcdd(ev);
        startTimeStats.stopMeasure("Liqzone/nj;->onTrackballEvent(Landroid/view/MotionEvent;)Z");
        return zSafedk_nj_onTrackballEvent_8545ed62a63493c51dc8e15a11f9dcdd;
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void pause() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->pause()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->pause()V");
            safedk_nj_pause_fd72087679474f64eebcf98e5ffd4641();
            startTimeStats.stopMeasure("Liqzone/nj;->pause()V");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void seekTo(int msec) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->seekTo(I)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->seekTo(I)V");
            safedk_nj_seekTo_47325dc3f36c5963461df285515ac149(msec);
            startTimeStats.stopMeasure("Liqzone/nj;->seekTo(I)V");
        }
    }

    public void setMediaController(MediaController controller) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->setMediaController(Landroid/widget/MediaController;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->setMediaController(Landroid/widget/MediaController;)V");
            safedk_nj_setMediaController_d2f126853454b0ba89682500f2beee79(controller);
            startTimeStats.stopMeasure("Liqzone/nj;->setMediaController(Landroid/widget/MediaController;)V");
        }
    }

    public void setOnCompletionListener(MediaPlayer.OnCompletionListener l) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V");
            safedk_nj_setOnCompletionListener_91b125c04864fdca856013386012e561(l);
            startTimeStats.stopMeasure("Liqzone/nj;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V");
        }
    }

    public void setOnErrorListener(MediaPlayer.OnErrorListener l) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V");
            safedk_nj_setOnErrorListener_048883ee329a79fcaec3ec9eb6763b31(l);
            startTimeStats.stopMeasure("Liqzone/nj;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V");
        }
    }

    public void setOnPreparedListener(MediaPlayer.OnPreparedListener l) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V");
            safedk_nj_setOnPreparedListener_15eb50c787367e2e3376ee416cb139bd(l);
            startTimeStats.stopMeasure("Liqzone/nj;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V");
        }
    }

    public void setVideoPath(String path) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->setVideoPath(Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->setVideoPath(Ljava/lang/String;)V");
            safedk_nj_setVideoPath_9badcf4f3d0428897ff26615f5cd7bac(path);
            startTimeStats.stopMeasure("Liqzone/nj;->setVideoPath(Ljava/lang/String;)V");
        }
    }

    public void setVideoURI(Uri uri) {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->setVideoURI(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->setVideoURI(Landroid/net/Uri;)V");
            safedk_nj_setVideoURI_520cb61a5e00857f0480bcf2235d6179(uri);
            startTimeStats.stopMeasure("Liqzone/nj;->setVideoURI(Landroid/net/Uri;)V");
        }
    }

    @Override // android.widget.MediaController.MediaPlayerControl
    public void start() {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;->start()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/nj;->start()V");
            safedk_nj_start_a53b3367192f7e4feabb417474f6c331();
            startTimeStats.stopMeasure("Liqzone/nj;->start()V");
        }
    }

    static boolean safedk_nj_a_01f7d03b8bd6ab43b7e5dfe392245d9d(nj p0, boolean p1) {
        p0.v = p1;
        return p1;
    }

    static int safedk_nj_a_0ac8e6de347d8ac04d963985ee8a4995(nj p0) {
        return p0.l;
    }

    static int safedk_nj_a_47c9d46f6b27c67507289e52a9ddab32(nj p0, int p1) {
        p0.l = p1;
        return p1;
    }

    static SurfaceHolder safedk_nj_a_904f260d1cae1f7a8ce1d3e8e87742d9(nj p0, SurfaceHolder p1) {
        p0.j = p1;
        return p1;
    }

    static boolean safedk_nj_b_196d23540889e5d702439eb273765e6a(nj p0, boolean p1) {
        p0.w = p1;
        return p1;
    }

    static Logger safedk_nj_b_4f1c30dec048408a4edf3e4334a43bcb() {
        return d;
    }

    static int safedk_nj_b_6ed38ddb231e97fa2f26ed4388aff931(nj p0, int p1) {
        p0.m = p1;
        return p1;
    }

    static int safedk_nj_b_7c2fe9fc510ae55dc6bfbbc7b59959a0(nj p0) {
        return p0.m;
    }

    static MediaPlayer.OnPreparedListener safedk_nj_c_4d7967c665509db8f8f3084d407c344a(nj p0) {
        return p0.r;
    }

    static int safedk_nj_c_80c9aadbbbdcbc2fdf650727eec30bf7(nj p0, int p1) {
        p0.h = p1;
        return p1;
    }

    static boolean safedk_nj_c_97ea926af357a4240ef509004e9b4b97(nj p0, boolean p1) {
        p0.x = p1;
        return p1;
    }

    static MediaPlayer safedk_nj_d_80ba57cd9a564929f7f277e50efd3c1c(nj p0) {
        return p0.k;
    }

    static void safedk_nj_d_e3f9f56afd70f5a45be26da5360422ec(nj p0, boolean p1) {
        p0.a(p1);
    }

    static int safedk_nj_d_e657176d7ba3768ec8c33f9cc1865d5e(nj p0, int p1) {
        p0.i = p1;
        return p1;
    }

    static MediaController safedk_nj_e_083a1eed64964ea3358880b34b4587fc(nj p0) {
        return p0.p;
    }

    static int safedk_nj_e_3dd2559d70cf6aab9e4b4519da898c04(nj p0, int p1) {
        p0.s = p1;
        return p1;
    }

    static int safedk_nj_f_924316111ababbd156c4520cd91cee91(nj p0, int p1) {
        p0.n = p1;
        return p1;
    }

    static int safedk_nj_f_9f1fef10a3379b59ac7846e989028810(nj p0) {
        return p0.u;
    }

    static int safedk_nj_g_878bd105c3bf10a4c534ee3fa7b9ff96(nj p0) {
        return p0.n;
    }

    static int safedk_nj_g_8c578cc779f2c07e2b15f0cb9330cd78(nj p0, int p1) {
        p0.o = p1;
        return p1;
    }

    static int safedk_nj_h_33ab34a83a117e617ad0bbe07e391723(nj p0) {
        return p0.o;
    }

    static int safedk_nj_i_53abd99b734ae139a536a8be3d4a9253(nj p0) {
        return p0.i;
    }

    static MediaPlayer.OnCompletionListener safedk_nj_j_f0e2682b80b3c337f3aefdd36fe81fc3(nj p0) {
        return p0.q;
    }

    static MediaPlayer.OnErrorListener safedk_nj_k_bcf78c6aca4b2f8cd9993f816de99956(nj p0) {
        return p0.t;
    }

    static void safedk_nj_l_bf0290e4ab2d5652529cb8ee992bff26(nj p0) {
        p0.d();
    }

    static void safedk_nj_clinit_758125e1515898a14fec2e8edfd572c4() {
        d = LoggerFactory.getLogger(nj.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private nj(Context p1, StartTimeStats p2) {
        super(p1);
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/nj;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.IQzone|Liqzone/nj;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.e = "VideoView";
        this.h = 0;
        this.i = 0;
        this.j = null;
        this.k = null;
        this.a = new MediaPlayer.OnVideoSizeChangedListener() { // from class: iqzone.nj.1
            @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
            public void onVideoSizeChanged(MediaPlayer mp, int width, int height) {
                nj.a(nj.this, mp.getVideoWidth());
                nj.b(nj.this, mp.getVideoHeight());
                if (nj.a(nj.this) != 0 && nj.b(nj.this) != 0) {
                    nj.this.getHolder().setFixedSize(nj.a(nj.this), nj.b(nj.this));
                }
            }
        };
        this.b = new MediaPlayer.OnPreparedListener() { // from class: iqzone.nj.2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mp) {
                nj.c(nj.this, 2);
                Object data = null;
                try {
                    try {
                        try {
                            Method method = MediaPlayer.class.getMethod("getMetadata", Boolean.TYPE, Boolean.TYPE);
                            data = method != null ? method.invoke(mp, false, false) : null;
                        } catch (SecurityException e) {
                            nj.b().error("<VideoView><3>, videoview error security exception:", (Throwable) e);
                        }
                    } catch (IllegalArgumentException e2) {
                        nj.b().error("<VideoView><5>, error:", (Throwable) e2);
                    } catch (NoSuchMethodException e3) {
                        nj.b().error("<VideoView><4>, videoview error no such method exception:", (Throwable) e3);
                    }
                } catch (IllegalAccessException e4) {
                    nj.b().error("<VideoView><6>, error:", (Throwable) e4);
                } catch (InvocationTargetException e5) {
                    nj.b().error("<VideoView><7>, error:", (Throwable) e5);
                }
                try {
                    try {
                        try {
                            try {
                                if (data != null) {
                                    Method hasMethod = data.getClass().getMethod("has", Integer.TYPE);
                                    Method getBooleanMethod = data.getClass().getMethod("getBoolean", Integer.TYPE);
                                    nj.a(nj.this, !((Boolean) hasMethod.invoke(data, 29)).booleanValue() || ((Boolean) getBooleanMethod.invoke(data, 29)).booleanValue());
                                    nj.b(nj.this, !((Boolean) hasMethod.invoke(data, 30)).booleanValue() || ((Boolean) getBooleanMethod.invoke(data, 30)).booleanValue());
                                    nj.c(nj.this, !((Boolean) hasMethod.invoke(data, 31)).booleanValue() || ((Boolean) getBooleanMethod.invoke(data, 31)).booleanValue());
                                } else {
                                    nj.a(nj.this, nj.b(nj.this, nj.c(nj.this, true)));
                                }
                            } catch (InvocationTargetException e6) {
                                nj.b().error("<VideoView><10>, ERROR:", (Throwable) e6);
                            }
                        } catch (SecurityException e7) {
                            nj.b().error("<VideoView><11>, ERROR:", (Throwable) e7);
                        }
                    } catch (NoSuchMethodException e8) {
                        nj.b().error("<VideoView><12>, ERROR:", (Throwable) e8);
                    }
                } catch (IllegalAccessException e9) {
                    nj.b().error("<VideoView><9>, ERROR:", (Throwable) e9);
                } catch (IllegalArgumentException e10) {
                    nj.b().error("<VideoView><8>, ERROR:", (Throwable) e10);
                }
                if (nj.c(nj.this) != null) {
                    nj.c(nj.this).onPrepared(nj.d(nj.this));
                }
                if (nj.e(nj.this) != null) {
                    nj.e(nj.this).setEnabled(true);
                }
                nj.a(nj.this, mp.getVideoWidth());
                nj.b(nj.this, mp.getVideoHeight());
                int seekToPosition = nj.f(nj.this);
                if (seekToPosition != 0) {
                    nj.this.seekTo(seekToPosition);
                }
                if (nj.a(nj.this) != 0 && nj.b(nj.this) != 0) {
                    nj.this.getHolder().setFixedSize(nj.a(nj.this), nj.b(nj.this));
                    if (nj.g(nj.this) == nj.a(nj.this) && nj.h(nj.this) == nj.b(nj.this)) {
                        if (nj.i(nj.this) == 3) {
                            nj.this.start();
                            if (nj.e(nj.this) != null) {
                                nj.e(nj.this).show();
                                return;
                            }
                            return;
                        }
                        if (!nj.this.isPlaying()) {
                            if ((seekToPosition != 0 || nj.this.getCurrentPosition() > 0) && nj.e(nj.this) != null) {
                                nj.e(nj.this).show(0);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (nj.i(nj.this) == 3) {
                    nj.this.start();
                }
            }
        };
        this.z = new MediaPlayer.OnCompletionListener() { // from class: iqzone.nj.3
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mp) {
                nj.c(nj.this, 5);
                nj.d(nj.this, 5);
                if (nj.e(nj.this) != null) {
                    nj.e(nj.this).hide();
                }
                if (nj.j(nj.this) != null) {
                    nj.j(nj.this).onCompletion(nj.d(nj.this));
                }
            }
        };
        this.A = new MediaPlayer.OnErrorListener() { // from class: iqzone.nj.4
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mp, int framework_err, int impl_err) {
                nj.c(nj.this, -1);
                nj.d(nj.this, -1);
                if (nj.e(nj.this) != null) {
                    nj.e(nj.this).hide();
                }
                if ((nj.k(nj.this) == null || !nj.k(nj.this).onError(nj.d(nj.this), framework_err, impl_err)) && nj.this.getWindowToken() != null) {
                    if (framework_err == 200) {
                    }
                    nj.b().error(HttpFunctions.ERROR_PREFIX + framework_err);
                }
                return true;
            }
        };
        this.B = new MediaPlayer.OnBufferingUpdateListener() { // from class: iqzone.nj.5
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(MediaPlayer mp, int percent) {
                nj.e(nj.this, percent);
            }
        };
        this.c = new SurfaceHolder.Callback() { // from class: iqzone.nj.6
            @Override // android.view.SurfaceHolder.Callback
            public void surfaceChanged(SurfaceHolder holder, int format, int w, int h) {
                nj.f(nj.this, w);
                nj.g(nj.this, h);
                boolean isValidState = nj.i(nj.this) == 3;
                boolean hasValidSize = nj.a(nj.this) == w && nj.b(nj.this) == h;
                if (nj.d(nj.this) != null && isValidState && hasValidSize) {
                    if (nj.f(nj.this) != 0) {
                        nj.this.seekTo(nj.f(nj.this));
                    }
                    nj.this.start();
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceCreated(SurfaceHolder holder) {
                nj.a(nj.this, holder);
                nj.l(nj.this);
            }

            @Override // android.view.SurfaceHolder.Callback
            public void surfaceDestroyed(SurfaceHolder holder) {
                nj.a(nj.this, (SurfaceHolder) null);
                if (nj.e(nj.this) != null) {
                    nj.e(nj.this).hide();
                }
                nj.d(nj.this, true);
            }
        };
        this.C = 0;
        c();
        this.y = p1;
    }

    protected void safedk_nj_onMeasure_a7315236e25b665aaf4cf961ce5e4e8e(int p0, int p1) {
        int width = getDefaultSize(this.l, p0);
        int height = getDefaultSize(this.m, p1);
        if (this.l > 0 && this.m > 0) {
            if (this.l * height > this.m * width) {
                height = (this.m * width) / this.l;
            } else if (this.l * height < this.m * width) {
                width = (this.l * height) / this.m;
            }
        }
        setMeasuredDimension(width, height);
    }

    private void safedk_nj_c_22869324ed9ecc5da4d714d39ea61879() {
        this.l = 0;
        this.m = 0;
        getHolder().addCallback(this.c);
        if (Build.VERSION.SDK_INT < 11) {
            getHolder().setType(3);
        }
        setFocusable(true);
        setFocusableInTouchMode(true);
        requestFocus();
        this.h = 0;
        this.i = 0;
    }

    public void safedk_nj_setVideoPath_9badcf4f3d0428897ff26615f5cd7bac(String p0) {
        setVideoURI(Uri.parse(p0));
    }

    public void safedk_nj_setVideoURI_520cb61a5e00857f0480bcf2235d6179(Uri p0) {
        a(p0, (Map<String, String>) null);
    }

    public void safedk_nj_a_77c5bcfc84ec510f7d405ec99e87124f(Uri p0, Map<String, String> headers) {
        this.f = p0;
        this.u = 0;
        d();
        requestLayout();
        invalidate();
    }

    public void safedk_nj_a_fae9b08f69ade4a6122bde58a400c427() {
        if (this.k != null) {
            this.k.stop();
            this.k.release();
            this.k = null;
            this.h = 0;
            this.i = 0;
        }
    }

    private void safedk_nj_d_c4acf7cd25d37623343d8585945dfd8e() {
        if (this.f != null && this.j != null) {
            a(false);
            try {
                this.k = new MediaPlayer();
                this.k.setOnPreparedListener(this.b);
                this.k.setOnVideoSizeChangedListener(this.a);
                this.g = -1;
                this.k.setOnCompletionListener(this.z);
                this.k.setOnErrorListener(this.A);
                this.k.setOnBufferingUpdateListener(this.B);
                this.s = 0;
                this.k.setDataSource(this.y, this.f);
                this.k.setDisplay(this.j);
                this.k.setAudioStreamType(3);
                this.k.setScreenOnWhilePlaying(true);
                this.k.prepareAsync();
                this.h = 1;
                e();
            } catch (IOException ex) {
                Log.w("VideoView", "<1> Unable to open content: " + this.f, ex);
                this.h = -1;
                this.i = -1;
                this.A.onError(this.k, 1, 0);
            } catch (IllegalArgumentException ex2) {
                Log.w("VideoView", "<2> Unable to open content: " + this.f, ex2);
                this.h = -1;
                this.i = -1;
                this.A.onError(this.k, 1, 0);
            }
        }
    }

    public void safedk_nj_setMediaController_d2f126853454b0ba89682500f2beee79(MediaController p0) {
        if (this.p != null) {
            this.p.hide();
        }
        this.p = p0;
        e();
    }

    private void safedk_nj_e_02af6526349a4ccfad0965e671f12e8f() {
        if (this.k != null && this.p != null) {
            this.p.setMediaPlayer(this);
            View anchorView = getParent() instanceof View ? (View) getParent() : this;
            this.p.setAnchorView(anchorView);
            this.p.setEnabled(g());
        }
    }

    public void safedk_nj_setOnPreparedListener_15eb50c787367e2e3376ee416cb139bd(MediaPlayer.OnPreparedListener p0) {
        this.r = p0;
    }

    public void safedk_nj_setOnCompletionListener_91b125c04864fdca856013386012e561(MediaPlayer.OnCompletionListener p0) {
        this.q = p0;
    }

    public void safedk_nj_setOnErrorListener_048883ee329a79fcaec3ec9eb6763b31(MediaPlayer.OnErrorListener p0) {
        this.t = p0;
    }

    private void safedk_nj_a_c76b99ad21d3616e1338a94f689b0f7a(boolean p0) {
        if (this.k != null) {
            this.k.reset();
            this.k.release();
            this.k = null;
            this.h = 0;
            if (p0) {
                this.i = 0;
            }
        }
    }

    public boolean safedk_nj_onTouchEvent_84d3f0aba712ba166ee91d2a4304ea3c(MotionEvent p0) {
        if (g() && this.p != null) {
            f();
            return false;
        }
        return false;
    }

    public boolean safedk_nj_onTrackballEvent_8545ed62a63493c51dc8e15a11f9dcdd(MotionEvent p0) {
        if (g() && this.p != null) {
            f();
            return false;
        }
        return false;
    }

    public boolean safedk_nj_onKeyDown_518c6f7936a441e6197c018b93ca32fb(int p0, KeyEvent p1) {
        boolean isKeyCodeSupported = (p0 == 4 || p0 == 24 || p0 == 25 || p0 == 164 || p0 == 82 || p0 == 5 || p0 == 6) ? false : true;
        if (g() && isKeyCodeSupported && this.p != null) {
            if (p0 == 79 || p0 == 85) {
                if (this.k.isPlaying()) {
                    pause();
                    this.p.show();
                    return true;
                }
                start();
                this.p.hide();
                return true;
            }
            if (p0 == 126) {
                if (this.k.isPlaying()) {
                    return true;
                }
                start();
                this.p.hide();
                return true;
            }
            if (p0 == 86 || p0 == 127) {
                if (!this.k.isPlaying()) {
                    return true;
                }
                pause();
                this.p.show();
                return true;
            }
            f();
        }
        return super.onKeyDown(p0, p1);
    }

    private void safedk_nj_f_91ec53042035afa278874cc0748f8fae() {
        if (this.p.isShowing()) {
            this.p.hide();
        } else {
            this.p.show();
        }
    }

    public void safedk_nj_start_a53b3367192f7e4feabb417474f6c331() {
        if (g()) {
            this.k.start();
            this.h = 3;
        }
        this.i = 3;
    }

    public void safedk_nj_pause_fd72087679474f64eebcf98e5ffd4641() {
        if (g() && this.k.isPlaying()) {
            this.k.pause();
            this.h = 4;
        }
        this.i = 4;
    }

    public int safedk_nj_getDuration_58c980e41504557106eda54b1547b5e9() {
        if (g()) {
            if (this.g > 0) {
                return this.g;
            }
            this.g = this.k.getDuration();
            return this.g;
        }
        this.g = -1;
        return this.g;
    }

    public int safedk_nj_getCurrentPosition_45db97a099c7eead3cb29b930ffd3d0c() {
        if (g()) {
            return this.k.getCurrentPosition();
        }
        return 0;
    }

    public void safedk_nj_seekTo_47325dc3f36c5963461df285515ac149(int p0) {
        if (g()) {
            this.k.seekTo(p0);
            this.u = 0;
        } else if (p0 == 0) {
            this.u = 1;
        } else {
            this.u = p0;
        }
    }

    public boolean safedk_nj_isPlaying_08034257a55230bed07093f33107518e() {
        boolean mpip;
        boolean pb = g();
        if (this.k != null) {
            mpip = this.k.isPlaying();
        } else {
            mpip = false;
            if (Build.VERSION.SDK_INT == 9 || Build.VERSION.SDK_INT == 10) {
                mpip = true;
                pb = true;
            }
        }
        return pb && mpip;
    }

    public int safedk_nj_getBufferPercentage_b8ba4042dbe3d37125fe5dee9a5e24de() {
        if (this.k != null) {
            return this.s;
        }
        return 0;
    }

    private boolean safedk_nj_g_eb2d4a32844f659657e5ab31d0799db6() {
        return (this.k == null || this.h == -1 || this.h == 0 || this.h == 1) ? false : true;
    }

    public boolean safedk_nj_canPause_6c03f027501f454b2761534a0d6ef7d0() {
        return this.v;
    }

    public boolean safedk_nj_canSeekBackward_d69d2ab11ffe5909f9a20048df715506() {
        return this.w;
    }

    public boolean safedk_nj_canSeekForward_d087e38b23973d768c084e44680a9c5b() {
        return this.x;
    }

    public int safedk_nj_getAudioSessionId_9066de73fa9e7c0cbdc2dd813be8e237() {
        int i = this.C + 1;
        this.C = i;
        return i;
    }
}
