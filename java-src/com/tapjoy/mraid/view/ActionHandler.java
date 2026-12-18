package com.tapjoy.mraid.view;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import com.safedk.android.utils.b;
import com.tapjoy.mraid.controller.Abstract;
import com.tapjoy.mraid.listener.Player;
import com.tapjoy.mraid.util.MraidPlayer;
import com.tapjoy.mraid.util.Utils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ActionHandler extends Activity {
    private HashMap a;
    private RelativeLayout b;

    /* JADX WARN: Illegal instructions before constructor call */
    public ActionHandler() {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/ActionHandler;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/ActionHandler;-><init>()V");
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled(b.m);
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/ActionHandler;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled(b.m)) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/view/ActionHandler;->onCreate(Landroid/os/Bundle;)V");
            safedk_ActionHandler_onCreate_1b884780c0789dc616689bc90dda42d8(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/ActionHandler;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private ActionHandler(StartTimeStats p1) {
        Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/ActionHandler;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.tapjoy|Lcom/tapjoy/mraid/view/ActionHandler;-><init>()V")) {
            this.a = new HashMap();
        }
    }

    public void safedk_ActionHandler_onCreate_1b884780c0789dc616689bc90dda42d8(Bundle p0) {
        super.onCreate(p0);
        requestWindowFeature(1);
        Bundle bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
        this.b = new RelativeLayout(this);
        this.b.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.b.setBackgroundColor(-16777216);
        setContentView(this.b);
        String string = bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f.getString("action");
        if (string != null) {
            MraidView.Action actionValueOf = MraidView.Action.valueOf(string);
            switch (AnonymousClass2.a[actionValueOf.ordinal()]) {
                case 1:
                    a(bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f, actionValueOf).playAudio();
                    break;
                case 2:
                    a(bundleSafedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f, actionValueOf).playVideo();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.tapjoy.mraid.view.ActionHandler$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a = null;

        static {
            Logger.d("TapJoy|SafeDK: Execution> Lcom/tapjoy/mraid/view/ActionHandler$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled(b.m)) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure(b.m, "Lcom/tapjoy/mraid/view/ActionHandler$2;-><clinit>()V");
                safedk_ActionHandler$2_clinit_9df17fc6597ccbda5e91394562f5f826();
                startTimeStats.stopMeasure("Lcom/tapjoy/mraid/view/ActionHandler$2;-><clinit>()V");
            }
        }

        static void safedk_ActionHandler$2_clinit_9df17fc6597ccbda5e91394562f5f826() {
            a = new int[MraidView.Action.values().length];
            try {
                a[MraidView.Action.PLAY_AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                a[MraidView.Action.PLAY_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
        }
    }

    private MraidPlayer a(Bundle bundle, MraidView.Action action) {
        RelativeLayout.LayoutParams layoutParams;
        Abstract.PlayerProperties playerProperties = (Abstract.PlayerProperties) bundle.getParcelable(MraidView.PLAYER_PROPERTIES);
        Abstract.Dimensions dimensions = (Abstract.Dimensions) bundle.getParcelable(MraidView.DIMENSIONS);
        MraidPlayer mraidPlayer = new MraidPlayer(this);
        mraidPlayer.setPlayData(playerProperties, Utils.getData(MraidView.EXPAND_URL, bundle));
        if (!playerProperties.inline && playerProperties.startStyle.equals("fullscreen")) {
            getWindow().setFlags(1024, 1024);
            getWindow().setFlags(16777216, 16777216);
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(dimensions.width, dimensions.height);
            layoutParams.topMargin = dimensions.y;
            layoutParams.leftMargin = dimensions.x;
        }
        mraidPlayer.setLayoutParams(layoutParams);
        RelativeLayout relativeLayout = this.b;
        if (mraidPlayer != null) {
            relativeLayout.addView(mraidPlayer);
        }
        this.a.put(action, mraidPlayer);
        mraidPlayer.setListener(new Player() { // from class: com.tapjoy.mraid.view.ActionHandler.1
            @Override // com.tapjoy.mraid.listener.Player
            public final void onPrepared() {
            }

            @Override // com.tapjoy.mraid.listener.Player
            public final void onError() {
                ActionHandler.this.finish();
            }

            @Override // com.tapjoy.mraid.listener.Player
            public final void onComplete() {
                ActionHandler.this.finish();
            }
        });
        return mraidPlayer;
    }

    @Override // android.app.Activity
    protected void onStop() {
        for (Map.Entry entry : this.a.entrySet()) {
            switch (AnonymousClass2.a[((MraidView.Action) entry.getKey()).ordinal()]) {
                case 1:
                case 2:
                    ((MraidPlayer) entry.getValue()).releasePlayer();
                    break;
            }
        }
        super.onStop();
    }
}
