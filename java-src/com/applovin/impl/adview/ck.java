package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import android.view.TextureView;
import android.widget.FrameLayout;
import com.applovin.impl.sdk.gh;
import com.applovin.sdk.AppLovinLogger;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
class ck extends FrameLayout implements TextureView.SurfaceTextureListener, cp {
    private final AppLovinLogger a;
    private final TextureView b;
    private final MediaPlayer c;
    private final Runnable d;
    private int e;
    private int f;
    private int g;

    /* JADX WARN: Illegal instructions before constructor call */
    ck(AppLovinSdk appLovinSdk, Context context, Runnable runnable) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Ljava/lang/Runnable;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(appLovinSdk, context, runnable, startTimeStats);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Ljava/lang/Runnable;)V");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private ck(AppLovinSdk p1, Context p2, Runnable p3, StartTimeStats p4) {
        super(p2);
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Ljava/lang/Runnable;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.applovin|Lcom/applovin/impl/adview/ck;-><init>(Lcom/applovin/sdk/AppLovinSdk;Landroid/content/Context;Ljava/lang/Runnable;)V")) {
            return;
        }
        super(p2);
        this.a = p1.getLogger();
        this.c = new MediaPlayer();
        this.d = p3;
        this.b = new TextureView(p2);
        this.b.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
        this.b.setSurfaceTextureListener(this);
        TextureView textureView = this.b;
        if (textureView != null) {
            addView(textureView);
        }
    }

    private void a() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->a()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->a()V");
            safedk_ck_a_d681455c57ee4ee92e280f8d32ea04d8();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->a()V");
        }
    }

    private void safedk_ck_a_d681455c57ee4ee92e280f8d32ea04d8() {
        AppLovinSdkUtils.runOnUiThreadDelayed(this.d, 250L);
    }

    @Override // com.applovin.impl.adview.cp
    public int getCurrentPosition() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->getCurrentPosition()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->getCurrentPosition()I");
        int iSafedk_ck_getCurrentPosition_41db8f71293b62577b22c5035a20f491 = safedk_ck_getCurrentPosition_41db8f71293b62577b22c5035a20f491();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->getCurrentPosition()I");
        return iSafedk_ck_getCurrentPosition_41db8f71293b62577b22c5035a20f491;
    }

    @Override // com.applovin.impl.adview.cp
    public int getDuration() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->getDuration()I");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->getDuration()I");
        int iSafedk_ck_getDuration_e12fb7a55b9d9919977f4f5cc35a75a7 = safedk_ck_getDuration_e12fb7a55b9d9919977f4f5cc35a75a7();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->getDuration()I");
        return iSafedk_ck_getDuration_e12fb7a55b9d9919977f4f5cc35a75a7;
    }

    @Override // com.applovin.impl.adview.cp
    public boolean isPlaying() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->isPlaying()Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->isPlaying()Z");
        boolean zSafedk_ck_isPlaying_34122631e1bab5d0ac9f379bdaf24632 = safedk_ck_isPlaying_34122631e1bab5d0ac9f379bdaf24632();
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->isPlaying()Z");
        return zSafedk_ck_isPlaying_34122631e1bab5d0ac9f379bdaf24632;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
            safedk_ck_onSurfaceTextureAvailable_8e9a8f598027984ca0db71b34e908ffb(surfaceTexture, i, i2);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        if (!DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        boolean zSafedk_ck_onSurfaceTextureDestroyed_f9faaa66b0612c33c3bf6628a30d2ab8 = safedk_ck_onSurfaceTextureDestroyed_f9faaa66b0612c33c3bf6628a30d2ab8(surfaceTexture);
        startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z");
        return zSafedk_ck_onSurfaceTextureDestroyed_f9faaa66b0612c33c3bf6628a30d2ab8;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
            safedk_ck_onSurfaceTextureSizeChanged_e2bc99fcd6c2238b6d1d30f8ccb1de63(surfaceTexture, i, i2);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
            safedk_ck_onSurfaceTextureUpdated_e138b79e7d8a9588c94e012427f92304(surfaceTexture);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V");
        }
    }

    @Override // com.applovin.impl.adview.cp
    public void pause() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->pause()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->pause()V");
            safedk_ck_pause_7b959b54bc9eff36846d09b278ae6580();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->pause()V");
        }
    }

    public int safedk_ck_getCurrentPosition_41db8f71293b62577b22c5035a20f491() {
        return this.c.getCurrentPosition();
    }

    public int safedk_ck_getDuration_e12fb7a55b9d9919977f4f5cc35a75a7() {
        return this.c.getDuration();
    }

    public boolean safedk_ck_isPlaying_34122631e1bab5d0ac9f379bdaf24632() {
        return this.c.isPlaying();
    }

    public void safedk_ck_onSurfaceTextureAvailable_8e9a8f598027984ca0db71b34e908ffb(SurfaceTexture p0, int p1, int p2) {
        Surface surface = new Surface(p0);
        try {
            this.c.setSurface(surface);
            this.c.setAudioStreamType(3);
            this.c.prepare();
        } catch (Throwable th) {
            this.a.e("TextureVideoView", "Failed to prepare media player", th);
            surface.release();
            a();
        }
    }

    public boolean safedk_ck_onSurfaceTextureDestroyed_f9faaa66b0612c33c3bf6628a30d2ab8(SurfaceTexture p0) {
        return true;
    }

    public void safedk_ck_onSurfaceTextureSizeChanged_e2bc99fcd6c2238b6d1d30f8ccb1de63(SurfaceTexture p0, int p1, int p2) {
    }

    public void safedk_ck_onSurfaceTextureUpdated_e138b79e7d8a9588c94e012427f92304(SurfaceTexture p0) {
    }

    public void safedk_ck_pause_7b959b54bc9eff36846d09b278ae6580() {
        this.c.pause();
    }

    public void safedk_ck_seekTo_14fa03f38884de7e3015a62123e8fc85(int p0) {
        this.c.seekTo(p0);
    }

    public void safedk_ck_setOnCompletionListener_e640b589837b33c98fe34d823c32d8a7(MediaPlayer.OnCompletionListener p0) {
        this.c.setOnCompletionListener(p0);
    }

    public void safedk_ck_setOnErrorListener_7c2e39c6f315fe57e8836213ccb7f1dc(MediaPlayer.OnErrorListener p0) {
        this.c.setOnErrorListener(p0);
    }

    public void safedk_ck_setOnPreparedListener_5f37d7db17daefe94704178fb827f2c6(MediaPlayer.OnPreparedListener p0) {
        this.c.setOnPreparedListener(p0);
    }

    public void safedk_ck_setVideoSize_e0fc41cc0bd79d304e746b6e24c6c922(int p0, int p1) {
        int width;
        int height;
        int i;
        int iA = gh.a(getContext());
        if (this.e == 0) {
            width = this.b.getWidth();
            height = this.b.getHeight();
            this.e = iA;
            this.f = width;
            this.g = height;
        } else if (iA == this.e) {
            width = this.f;
            height = this.g;
        } else {
            width = this.g;
            height = this.f;
        }
        float f = p1 / p0;
        int i2 = (int) (width * f);
        if (height >= i2) {
            i = width;
        } else {
            i = (int) (height / f);
            i2 = height;
        }
        try {
            Matrix matrix = new Matrix();
            this.b.getTransform(matrix);
            matrix.setScale(i / width, i2 / height);
            matrix.postTranslate((width - i) / 2, (height - i2) / 2);
            this.b.setTransform(matrix);
            invalidate();
            requestLayout();
        } catch (Throwable th) {
            this.a.e("TextureVideoView", "Failed to set video size to width: " + p0 + " height: " + p1);
            a();
        }
    }

    public void safedk_ck_setVideoURI_b7e9386cebde566cde0ab543f434095a(Uri p0) {
        try {
            this.c.setDataSource(p0.toString());
        } catch (Throwable th) {
            this.a.e("TextureVideoView", "Failed to set video URI: " + p0, th);
            a();
        }
    }

    public void safedk_ck_start_21066e3a54629620bfae430a3c968a9e() {
        this.c.start();
    }

    public void safedk_ck_stopPlayback_acd7ba9fca499ea15c4e4a5f7e5f8f7d() {
        this.c.stop();
    }

    @Override // com.applovin.impl.adview.cp
    public void seekTo(int i) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->seekTo(I)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->seekTo(I)V");
            safedk_ck_seekTo_14fa03f38884de7e3015a62123e8fc85(i);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->seekTo(I)V");
        }
    }

    @Override // com.applovin.impl.adview.cp
    public void setOnCompletionListener(MediaPlayer.OnCompletionListener onCompletionListener) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V");
            safedk_ck_setOnCompletionListener_e640b589837b33c98fe34d823c32d8a7(onCompletionListener);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V");
        }
    }

    @Override // com.applovin.impl.adview.cp
    public void setOnErrorListener(MediaPlayer.OnErrorListener onErrorListener) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V");
            safedk_ck_setOnErrorListener_7c2e39c6f315fe57e8836213ccb7f1dc(onErrorListener);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->setOnErrorListener(Landroid/media/MediaPlayer$OnErrorListener;)V");
        }
    }

    @Override // com.applovin.impl.adview.cp
    public void setOnPreparedListener(MediaPlayer.OnPreparedListener onPreparedListener) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V");
            safedk_ck_setOnPreparedListener_5f37d7db17daefe94704178fb827f2c6(onPreparedListener);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V");
        }
    }

    @Override // com.applovin.impl.adview.cp
    public void setVideoSize(int i, int i2) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->setVideoSize(II)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->setVideoSize(II)V");
            safedk_ck_setVideoSize_e0fc41cc0bd79d304e746b6e24c6c922(i, i2);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->setVideoSize(II)V");
        }
    }

    @Override // com.applovin.impl.adview.cp
    public void setVideoURI(Uri uri) {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->setVideoURI(Landroid/net/Uri;)V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->setVideoURI(Landroid/net/Uri;)V");
            safedk_ck_setVideoURI_b7e9386cebde566cde0ab543f434095a(uri);
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->setVideoURI(Landroid/net/Uri;)V");
        }
    }

    @Override // com.applovin.impl.adview.cp
    public void start() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->start()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->start()V");
            safedk_ck_start_21066e3a54629620bfae430a3c968a9e();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->start()V");
        }
    }

    @Override // com.applovin.impl.adview.cp
    public void stopPlayback() {
        Logger.d("AppLovin|SafeDK: Execution> Lcom/applovin/impl/adview/ck;->stopPlayback()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.g)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.g, "Lcom/applovin/impl/adview/ck;->stopPlayback()V");
            safedk_ck_stopPlayback_acd7ba9fca499ea15c4e4a5f7e5f8f7d();
            startTimeStats.stopMeasure("Lcom/applovin/impl/adview/ck;->stopPlayback()V");
        }
    }
}
