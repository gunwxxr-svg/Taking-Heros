package com.tapjoy.mraid.util;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.MediaController;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.TapjoyLog;
import com.tapjoy.mraid.controller.Abstract;
import com.tapjoy.mraid.listener.Player;

/* JADX INFO: loaded from: classes4.dex */
public class MraidPlayer extends VideoView implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener {
    private static String h;
    private static String i;
    private Abstract.PlayerProperties a;
    private AudioManager b;
    private Player c;
    private int d;
    private String e;
    private RelativeLayout f;
    private ImageButton g;
    private boolean j;

    static {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;-><clinit>()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;-><clinit>()V");
            safedk_MraidPlayer_clinit_d44aa41f7cb716c233bf76424defb75c();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MraidPlayer(Context context) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;-><init>(Landroid/content/Context;)V");
    }

    private void a() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->a()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->a()V");
            safedk_MraidPlayer_a_755927c8eab48085130602cd54ca7b23();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->a()V");
        }
    }

    private void b() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->b()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->b()V");
            safedk_MraidPlayer_b_b7184c9b8d697671d28305b5488327a3();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->b()V");
        }
    }

    private void c() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->c()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->c()V");
            safedk_MraidPlayer_c_58b982ef2062f25a2c6a1bc5f79a6a4a();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->c()V");
        }
    }

    public ImageButton getCloseImageButton() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->getCloseImageButton()Landroid/widget/ImageButton;");
        if (!DexBridge.isSDKEnabled(b.m)) {
            return new ImageButton(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->getCloseImageButton()Landroid/widget/ImageButton;");
        ImageButton imageButtonSafedk_MraidPlayer_getCloseImageButton_19391d375e85190ffc8a1e8e89cbdcbe = safedk_MraidPlayer_getCloseImageButton_19391d375e85190ffc8a1e8e89cbdcbe();
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->getCloseImageButton()Landroid/widget/ImageButton;");
        return imageButtonSafedk_MraidPlayer_getCloseImageButton_19391d375e85190ffc8a1e8e89cbdcbe;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mp) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->onCompletion(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->onCompletion(Landroid/media/MediaPlayer;)V");
            safedk_MraidPlayer_onCompletion_aa0ed82304d44f229927bcfbea26aef2(mp);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->onCompletion(Landroid/media/MediaPlayer;)V");
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mp, int what, int extra) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->onError(Landroid/media/MediaPlayer;II)Z");
        if (!DexBridge.isSDKEnabled(b.m)) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->onError(Landroid/media/MediaPlayer;II)Z");
        boolean zSafedk_MraidPlayer_onError_85fb1ba86f94fcc3eaa9bfa1c928d331 = safedk_MraidPlayer_onError_85fb1ba86f94fcc3eaa9bfa1c928d331(mp, what, extra);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->onError(Landroid/media/MediaPlayer;II)Z");
        return zSafedk_MraidPlayer_onError_85fb1ba86f94fcc3eaa9bfa1c928d331;
    }

    @Override // android.widget.VideoView, android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled(b.m)) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mp) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->onPrepared(Landroid/media/MediaPlayer;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->onPrepared(Landroid/media/MediaPlayer;)V");
            safedk_MraidPlayer_onPrepared_d5b97200c11636885a87f37a5e2a6217(mp);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->onPrepared(Landroid/media/MediaPlayer;)V");
        }
    }

    public void playAudio() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->playAudio()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->playAudio()V");
            safedk_MraidPlayer_playAudio_c7cc4ebd0f8c27e23d26ca831def6b8d();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->playAudio()V");
        }
    }

    public void playVideo() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->playVideo()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->playVideo()V");
            safedk_MraidPlayer_playVideo_f573b788a5069a6b28846ecc9ed132e3();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->playVideo()V");
        }
    }

    public void releasePlayer() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->releasePlayer()V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->releasePlayer()V");
            safedk_MraidPlayer_releasePlayer_813b417146174861ff9423f14e101d14();
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->releasePlayer()V");
        }
    }

    public void setListener(Player listener) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->setListener(Lcom/tapjoy/mraid/listener/Player;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->setListener(Lcom/tapjoy/mraid/listener/Player;)V");
            safedk_MraidPlayer_setListener_3aad24348d3ad7c2217bb72646f416ae(listener);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->setListener(Lcom/tapjoy/mraid/listener/Player;)V");
        }
    }

    public void setPlayData(Abstract.PlayerProperties properties, String url) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;->setPlayData(Lcom/tapjoy/mraid/controller/Abstract$PlayerProperties;Ljava/lang/String;)V");
        if (DexBridge.isSDKEnabled(b.m)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/util/MraidPlayer;->setPlayData(Lcom/tapjoy/mraid/controller/Abstract$PlayerProperties;Ljava/lang/String;)V");
            safedk_MraidPlayer_setPlayData_d8374f027d61cd0280accad5f532ac1a(properties, url);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/util/MraidPlayer;->setPlayData(Lcom/tapjoy/mraid/controller/Abstract$PlayerProperties;Ljava/lang/String;)V");
        }
    }

    static void safedk_MraidPlayer_clinit_d44aa41f7cb716c233bf76424defb75c() {
        h = "Loading. Please Wait..";
        i = "MRAID Player";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MraidPlayer(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/util/MraidPlayer;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/mraid/util/MraidPlayer;-><init>(Landroid/content/Context;)V")) {
        } else {
            super(p1);
            this.b = (AudioManager) getContext().getSystemService("audio");
        }
    }

    public void safedk_MraidPlayer_setPlayData_d8374f027d61cd0280accad5f532ac1a(Abstract.PlayerProperties p0, String p1) {
        this.j = false;
        this.a = p0;
        this.e = p1;
    }

    public void safedk_MraidPlayer_playAudio_c7cc4ebd0f8c27e23d26ca831def6b8d() {
        a();
    }

    public ImageButton safedk_MraidPlayer_getCloseImageButton_19391d375e85190ffc8a1e8e89cbdcbe() {
        return this.g;
    }

    private void safedk_MraidPlayer_a_755927c8eab48085130602cd54ca7b23() {
        this.e = this.e.trim();
        this.e = Utils.convert(this.e);
        if (this.e == null && this.c != null) {
            b();
            this.c.onError();
            return;
        }
        setVideoURI(Uri.parse(this.e));
        TapjoyLog.d("player", Uri.parse(this.e).toString());
        if (this.a.showControl()) {
            MediaController mediaController = new MediaController(getContext());
            setMediaController(mediaController);
            mediaController.setAnchorView(this);
        }
        setOnCompletionListener(this);
        setOnErrorListener(this);
        setOnPreparedListener(this);
        if (!this.a.inline && !this.a.inline) {
            this.f = new RelativeLayout(getContext());
            this.f.setLayoutParams(getLayoutParams());
            TextView textView = new TextView(getContext());
            textView.setText(h);
            textView.setTextColor(-1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13);
            RelativeLayout relativeLayout = this.f;
            if (textView != null) {
                relativeLayout.addView(textView, layoutParams);
            }
            ViewGroup viewGroup = (ViewGroup) getParent();
            RelativeLayout relativeLayout2 = this.f;
            if (relativeLayout2 != null) {
                viewGroup.addView(relativeLayout2);
            }
        }
        if (!this.a.isAutoPlay()) {
            return;
        }
        start();
    }

    public void safedk_MraidPlayer_playVideo_f573b788a5069a6b28846ecc9ed132e3() {
        if (this.a.doMute()) {
            this.d = this.b.getStreamVolume(3);
            this.b.setStreamVolume(3, 0, 4);
        }
        a();
    }

    public void safedk_MraidPlayer_setListener_3aad24348d3ad7c2217bb72646f416ae(Player p0) {
        this.c = p0;
    }

    public void safedk_MraidPlayer_onCompletion_aa0ed82304d44f229927bcfbea26aef2(MediaPlayer p0) {
        if (this.a.doLoop()) {
            start();
        } else if (this.a.exitOnComplete() || this.a.inline) {
            releasePlayer();
        }
    }

    public boolean safedk_MraidPlayer_onError_85fb1ba86f94fcc3eaa9bfa1c928d331(MediaPlayer p0, int p1, int p2) {
        TapjoyLog.i(i, "Player error : " + p1);
        c();
        b();
        if (this.c != null) {
            this.c.onError();
            return false;
        }
        return false;
    }

    public void safedk_MraidPlayer_onPrepared_d5b97200c11636885a87f37a5e2a6217(MediaPlayer p0) {
        c();
        if (this.c != null) {
            this.c.onPrepared();
        }
    }

    private void safedk_MraidPlayer_b_b7184c9b8d697671d28305b5488327a3() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
    }

    public void safedk_MraidPlayer_releasePlayer_813b417146174861ff9423f14e101d14() {
        if (!this.j) {
            this.j = true;
            stopPlayback();
            b();
            if (this.a != null && this.a.doMute()) {
                this.b.setStreamVolume(3, this.d, 4);
            }
            if (this.c != null) {
                this.c.onComplete();
            }
        }
    }

    private void safedk_MraidPlayer_c_58b982ef2062f25a2c6a1bc5f79a6a4a() {
        if (this.f != null) {
            ((ViewGroup) getParent()).removeView(this.f);
        }
    }
}
