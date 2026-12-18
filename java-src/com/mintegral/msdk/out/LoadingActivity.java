package com.mintegral.msdk.out;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mintegral.msdk.base.common.c.b;
import com.mintegral.msdk.base.common.c.c;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.l;
import com.mintegral.msdk.widget.MTGImageView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class LoadingActivity extends Activity {
    BroadcastReceiver a;
    private RelativeLayout b;
    private ImageView c;
    private Bitmap d;
    private String e;
    private c f;
    private Drawable g;
    private RelativeLayout h;

    /* JADX INFO: loaded from: classes.dex */
    public interface OnLoadingDialogCallback {
        void onCancel(CampaignEx campaignEx);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public LoadingActivity() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/out/LoadingActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/LoadingActivity;-><init>()V");
    }

    public static void safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(IntentFilter p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V");
        if (p0 == null) {
            return;
        }
        p0.addAction(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    public static boolean safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->hasExtra(Ljava/lang/String;)Z");
        if (p0 == null) {
            return false;
        }
        return p0.hasExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/out/LoadingActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/LoadingActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_LoadingActivity_onCreate_2ed1226c3f4f49c0a36fad47c70f26de(bundle);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/LoadingActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/out/LoadingActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/LoadingActivity;->onDestroy()V");
        safedk_LoadingActivity_onDestroy_de6c6091b3b459e260c4ec516f5b6af6();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/LoadingActivity;->onDestroy()V");
    }

    private LoadingActivity(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/out/LoadingActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/out/LoadingActivity;-><init>()V")) {
            this.f = new c() { // from class: com.mintegral.msdk.out.LoadingActivity.1
                @Override // com.mintegral.msdk.base.common.c.c
                public void onSuccessLoad(Bitmap bitmap, String str) {
                    if (LoadingActivity.this.c != null && bitmap != null && !bitmap.isRecycled() && ((String) LoadingActivity.this.c.getTag()).equals(str)) {
                        LoadingActivity.this.c.setImageBitmap(bitmap);
                        LoadingActivity.this.d = bitmap;
                    }
                }

                @Override // com.mintegral.msdk.base.common.c.c
                public void onFailedLoad(String str, String str2) {
                }
            };
            this.a = new AnonymousClass2(this);
        }
    }

    /* JADX INFO: renamed from: com.mintegral.msdk.out.LoadingActivity$2, reason: invalid class name */
    /* JADX INFO: loaded from: classes2.dex */
    class AnonymousClass2 extends BroadcastReceiver {
        final /* synthetic */ LoadingActivity a;

        /* JADX WARN: Illegal instructions before constructor call */
        AnonymousClass2(LoadingActivity loadingActivity) {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/out/LoadingActivity$2;-><init>(Lcom/mintegral/msdk/out/LoadingActivity;)V");
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            this(loadingActivity, startTimeStats);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/LoadingActivity$2;-><init>(Lcom/mintegral/msdk/out/LoadingActivity;)V");
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/out/LoadingActivity$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/out/LoadingActivity$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
                safedk_LoadingActivity$2_onReceive_46c11eb4a281328d442d9063b448d87a(context, intent);
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/out/LoadingActivity$2;->onReceive(Landroid/content/Context;Landroid/content/Intent;)V");
            }
        }

        private AnonymousClass2(LoadingActivity p1, StartTimeStats p2) {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/out/LoadingActivity$2;-><init>(Lcom/mintegral/msdk/out/LoadingActivity;)V");
            if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/out/LoadingActivity$2;-><init>(Lcom/mintegral/msdk/out/LoadingActivity;)V")) {
                this.a = p1;
            } else {
                this.a = p1;
            }
        }

        public void safedk_LoadingActivity$2_onReceive_46c11eb4a281328d442d9063b448d87a(Context p0, Intent p1) {
            this.a.finish();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        IntentFilter intentFilter = new IntentFilter();
        safedk_IntentFilter_addAction_aa6dd695748b33fe53df15cb44487985(intentFilter, "ExitApp");
        if (this.a != null) {
            registerReceiver(this.a, intentFilter);
        }
    }

    protected void safedk_LoadingActivity_onDestroy_de6c6091b3b459e260c4ec516f5b6af6() {
        if (this.a != null) {
            unregisterReceiver(this.a);
        }
        if (this.c != null) {
            this.c.setImageBitmap(null);
        }
        this.c = null;
        this.b = null;
        this.f = null;
        this.g = null;
        if (this.h != null) {
            this.h.setBackgroundDrawable(null);
        }
        this.h = null;
        if (this.d != null && !this.d.isRecycled()) {
            this.d = null;
        }
        b.a(getApplicationContext()).c();
        super.onDestroy();
    }

    protected void safedk_LoadingActivity_onCreate_2ed1226c3f4f49c0a36fad47c70f26de(Bundle p0) {
        super.onCreate(p0);
        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), CampaignEx.JSON_KEY_ICON_URL)) {
            this.e = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), CampaignEx.JSON_KEY_ICON_URL);
        }
        if (this.b == null) {
            this.b = new RelativeLayout(this);
            this.h = new RelativeLayout(this);
            int iA = l.a(this, 15.0f);
            this.h.setPadding(iA, iA, iA, iA);
            this.h.setBackgroundResource(getResources().getIdentifier("mintegral_native_bg_loading_camera", "drawable", getPackageName()));
            TextView textView = new TextView(this);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(l.a(this, 140.0f), l.a(this, 31.5f));
            RelativeLayout relativeLayout = this.h;
            if (textView != null) {
                relativeLayout.addView(textView, layoutParams);
            }
            this.c = new MTGImageView(this);
            this.c.setId(l.b());
            this.c.setTag(this.e);
            if (!TextUtils.isEmpty(this.e)) {
                b.a(getApplicationContext()).a(this.e, this.f);
            }
            int iA2 = l.a(this, 64.0f);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iA2, iA2);
            layoutParams2.addRule(13, -1);
            RelativeLayout relativeLayout2 = this.h;
            ImageView imageView = this.c;
            if (imageView != null) {
                relativeLayout2.addView(imageView, layoutParams2);
            }
            TextView textView2 = new TextView(this);
            textView2.setSingleLine();
            textView2.setTextColor(-1);
            textView2.setTextSize(16.0f);
            textView2.setText("Relax while loading....");
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(3, this.c.getId());
            layoutParams3.addRule(14, -1);
            RelativeLayout relativeLayout3 = this.h;
            if (textView2 != null) {
                relativeLayout3.addView(textView2, layoutParams3);
            }
            RelativeLayout relativeLayout4 = this.b;
            RelativeLayout relativeLayout5 = this.h;
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
            if (relativeLayout5 != null) {
                relativeLayout4.addView(relativeLayout5, layoutParams4);
            }
        }
        setContentView(this.b);
    }
}
