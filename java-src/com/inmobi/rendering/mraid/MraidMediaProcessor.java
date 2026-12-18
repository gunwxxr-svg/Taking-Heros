package com.inmobi.rendering.mraid;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.inmobi.rendering.RenderView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"ClickableViewAccessibility"})
public final class MraidMediaProcessor {
    private static final String f = null;
    public RenderView a;
    public MediaRenderView b;
    public RingerModeChangeReceiver c;
    public a d;
    public HeadphonesPluggedChangeReceiver e;

    static {
        Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MraidMediaProcessor;-><clinit>()V");
        if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MraidMediaProcessor;-><clinit>()V");
            safedk_MraidMediaProcessor_clinit_79b3f3b400a7f83fd5e3a174a2a3e865();
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MraidMediaProcessor;-><clinit>()V");
        }
    }

    static void safedk_MraidMediaProcessor_clinit_79b3f3b400a7f83fd5e3a174a2a3e865() {
        f = MraidMediaProcessor.class.getSimpleName();
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class RingerModeChangeReceiver extends BroadcastReceiver {
        final /* synthetic */ MraidMediaProcessor a;
        private String b;

        /* JADX WARN: Illegal instructions before constructor call */
        public RingerModeChangeReceiver(MraidMediaProcessor mraidMediaProcessor, String str) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MraidMediaProcessor$RingerModeChangeReceiver;-><init>(Lcom/inmobi/rendering/mraid/MraidMediaProcessor;Ljava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(mraidMediaProcessor, str, startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MraidMediaProcessor$RingerModeChangeReceiver;-><init>(Lcom/inmobi/rendering/mraid/MraidMediaProcessor;Ljava/lang/String;)V");
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
            if (p0 == null) {
                return 0;
            }
            return p0.getIntExtra(p1, p2);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MraidMediaProcessor$RingerModeChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MraidMediaProcessor$RingerModeChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_MraidMediaProcessor$RingerModeChangeReceiver_onReceive_df716884cbb5ffb3fd40759b79093044(context, intent);
                startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MraidMediaProcessor$RingerModeChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private RingerModeChangeReceiver(MraidMediaProcessor p1, String p2, StartTimeStats p3) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MraidMediaProcessor$RingerModeChangeReceiver;-><init>(Lcom/inmobi/rendering/mraid/MraidMediaProcessor;Ljava/lang/String;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/rendering/mraid/MraidMediaProcessor$RingerModeChangeReceiver;-><init>(Lcom/inmobi/rendering/mraid/MraidMediaProcessor;Ljava/lang/String;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
                this.b = p2;
            }
        }

        public void safedk_MraidMediaProcessor$RingerModeChangeReceiver_onReceive_df716884cbb5ffb3fd40759b79093044(Context p0, Intent p1) {
            if (p1 != null && "android.media.RINGER_MODE_CHANGED".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(p1, "android.media.EXTRA_RINGER_MODE", 2);
                String unused = MraidMediaProcessor.f;
                MraidMediaProcessor.a(this.a, this.b, 2 != iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36);
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public final class HeadphonesPluggedChangeReceiver extends BroadcastReceiver {
        final /* synthetic */ MraidMediaProcessor a;
        private String b;

        /* JADX WARN: Illegal instructions before constructor call */
        public HeadphonesPluggedChangeReceiver(MraidMediaProcessor mraidMediaProcessor, String str) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MraidMediaProcessor$HeadphonesPluggedChangeReceiver;-><init>(Lcom/inmobi/rendering/mraid/MraidMediaProcessor;Ljava/lang/String;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(mraidMediaProcessor, str, startTimeStats);
            startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MraidMediaProcessor$HeadphonesPluggedChangeReceiver;-><init>(Lcom/inmobi/rendering/mraid/MraidMediaProcessor;Ljava/lang/String;)V");
        }

        public static String safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(Intent p0) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getAction()Ljava/lang/String;");
            return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getAction();
        }

        public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
            Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
            if (p0 == null) {
                return 0;
            }
            return p0.getIntExtra(p1, p2);
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MraidMediaProcessor$HeadphonesPluggedChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled(com.safedk.android.utils.b.l)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(com.safedk.android.utils.b.l, "Lcom/inmobi/rendering/mraid/MraidMediaProcessor$HeadphonesPluggedChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_MraidMediaProcessor$HeadphonesPluggedChangeReceiver_onReceive_99b097c90dfb97959aba2630817cd656(context, intent);
                startTimeStats.stopMeasure("Lcom/inmobi/rendering/mraid/MraidMediaProcessor$HeadphonesPluggedChangeReceiver;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private HeadphonesPluggedChangeReceiver(MraidMediaProcessor p1, String p2, StartTimeStats p3) {
            Logger.d("inMobi|SafeDK: Execution> Lcom/inmobi/rendering/mraid/MraidMediaProcessor$HeadphonesPluggedChangeReceiver;-><init>(Lcom/inmobi/rendering/mraid/MraidMediaProcessor;Ljava/lang/String;)V");
            if (!DexBridge.startMeasureIfSDKEnabled("com.inmobi|Lcom/inmobi/rendering/mraid/MraidMediaProcessor$HeadphonesPluggedChangeReceiver;-><init>(Lcom/inmobi/rendering/mraid/MraidMediaProcessor;Ljava/lang/String;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
                this.b = p2;
            }
        }

        public void safedk_MraidMediaProcessor$HeadphonesPluggedChangeReceiver_onReceive_99b097c90dfb97959aba2630817cd656(Context p0, Intent p1) {
            if (p1 != null && "android.intent.action.HEADSET_PLUG".equals(safedk_Intent_getAction_830d35ee9f1cbab50142a5e61188aff0(p1))) {
                int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(p1, "state", 0);
                String unused = MraidMediaProcessor.f;
                MraidMediaProcessor.b(this.a, this.b, 1 == iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36);
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public final class a extends ContentObserver {
        private Context b;
        private int c;
        private String d;

        public a(String str, Context context, Handler handler) {
            super(handler);
            this.d = str;
            this.b = context;
            this.c = -1;
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z) {
            int streamVolume;
            super.onChange(z);
            if (this.b != null && (streamVolume = ((AudioManager) this.b.getSystemService("audio")).getStreamVolume(3)) != this.c) {
                this.c = streamVolume;
                MraidMediaProcessor.a(MraidMediaProcessor.this, this.d, streamVolume);
            }
        }
    }

    public MraidMediaProcessor(RenderView renderView) {
        this.a = renderView;
    }

    public static boolean a() {
        Context contextB = com.inmobi.commons.a.a.b();
        return (contextB == null || 2 == ((AudioManager) contextB.getSystemService("audio")).getRingerMode()) ? false : true;
    }

    public final void b() {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB != null && this.c != null) {
            contextB.unregisterReceiver(this.c);
            this.c = null;
        }
    }

    public final void c() {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB != null && this.d != null) {
            contextB.getContentResolver().unregisterContentObserver(this.d);
            this.d = null;
        }
    }

    public static boolean d() {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB == null) {
            return false;
        }
        return ((AudioManager) contextB.getSystemService("audio")).isWiredHeadsetOn();
    }

    public final void e() {
        Context contextB = com.inmobi.commons.a.a.b();
        if (contextB != null && this.e != null) {
            contextB.unregisterReceiver(this.e);
            this.e = null;
        }
    }

    static /* synthetic */ void a(MraidMediaProcessor mraidMediaProcessor, String str, boolean z) {
        if (mraidMediaProcessor.a == null) {
            return;
        }
        mraidMediaProcessor.a.a(str, "fireDeviceMuteChangeEvent(" + z + ");");
    }

    static /* synthetic */ void b(MraidMediaProcessor mraidMediaProcessor, String str, boolean z) {
        if (mraidMediaProcessor.a == null) {
            return;
        }
        mraidMediaProcessor.a.a(str, "fireHeadphonePluggedEvent(" + z + ");");
    }

    static /* synthetic */ void a(MraidMediaProcessor mraidMediaProcessor, String str, int i) {
        if (mraidMediaProcessor.a == null) {
            return;
        }
        mraidMediaProcessor.a.a(str, "fireDeviceVolumeChangeEvent(" + i + ");");
    }
}
