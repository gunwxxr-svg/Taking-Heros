package com.mintegral.msdk.shell;

import android.R;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.app.NotificationCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.MIntegralSDK;
import com.mintegral.msdk.appwall.g.a;
import com.mintegral.msdk.appwall.service.WallService;
import com.mintegral.msdk.base.common.c.b;
import com.mintegral.msdk.base.fragment.BaseFragment;
import com.mintegral.msdk.base.utils.h;
import com.mintegral.msdk.base.utils.j;
import com.mintegral.msdk.out.MIntegralSDKFactory;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class MTGActivity extends FragmentActivity {
    public static Object extra;
    Map<String, Object> a;
    BaseFragment b;
    a c;
    private com.mintegral.msdk.system.a d;
    private boolean e;
    private Intent f;
    private FrameLayout g;
    private String h;
    public boolean mIsReport;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGActivity;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/shell/MTGActivity;-><clinit>()V");
            safedk_MTGActivity_clinit_473fd8e03a96e3cb0900aca216caa745();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGActivity;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGActivity() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGActivity;-><init>()V");
    }

    public static FragmentTransaction safedk_FragmentTransaction_add_8aa4e730e01c5845d72543ddfbda2ae8(FragmentTransaction p0, int p1, Fragment p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/app/FragmentTransaction;->add(ILandroid/support/v4/app/Fragment;)Landroid/support/v4/app/FragmentTransaction;");
        return p2 == null ? p0 : p0.add(p1, p2);
    }

    public static FragmentTransaction safedk_FragmentTransaction_replace_5cc3848251df802e0bbc6d472108c1f3(FragmentTransaction p0, int p1, Fragment p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/support/v4/app/FragmentTransaction;->replace(ILandroid/support/v4/app/Fragment;)Landroid/support/v4/app/FragmentTransaction;");
        return p2 == null ? p0 : p0.replace(p1, p2);
    }

    public static boolean safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(Intent p0, String p1, boolean p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z");
        if (p0 == null) {
            return false;
        }
        return p0.getBooleanExtra(p1, p2);
    }

    public static int safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(Intent p0, String p1, int p2) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I");
        if (p0 == null) {
            return 0;
        }
        return p0.getIntExtra(p1, p2);
    }

    public static Parcelable safedk_Intent_getParcelableExtra_9406310cf6303e327ec9533ad047b4de(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;");
        return p0 == null ? (Parcelable) DexBridge.generateEmptyObject("Landroid/os/Parcelable;") : p0.getParcelableExtra(p1);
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

    public static Intent safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;");
        return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : p0.setAction(p1);
    }

    public static void safedk_MTGActivity_sendBroadcast_dc7386f344fbfe995fa7f963d78754d7(MTGActivity p0, Intent p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Lcom/mintegral/msdk/shell/MTGActivity;->sendBroadcast(Landroid/content/Intent;)V");
        if (p1 == null) {
            return;
        }
        p0.sendBroadcast(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/shell/MTGActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_MTGActivity_onCreate_44dc9db87a6994ba1f2a921e68f7eb87(bundle);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/shell/MTGActivity;->onDestroy()V");
        safedk_MTGActivity_onDestroy_679caf523b4b0df032e79febd73a8949();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGActivity;->onDestroy()V");
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGActivity;->onNewIntent(Landroid/content/Intent;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onNewIntent(intent);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/shell/MTGActivity;->onNewIntent(Landroid/content/Intent;)V");
            safedk_MTGActivity_onNewIntent_cfe70888980f732676193fc8dfc07856(intent);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/shell/MTGActivity;->onNewIntent(Landroid/content/Intent;)V");
        }
    }

    private MTGActivity(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/shell/MTGActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/shell/MTGActivity;-><init>()V")) {
            this.mIsReport = false;
            this.e = false;
        }
    }

    static void safedk_MTGActivity_clinit_473fd8e03a96e3cb0900aca216caa745() {
        extra = null;
    }

    protected void safedk_MTGActivity_onCreate_44dc9db87a6994ba1f2a921e68f7eb87(Bundle p0) {
        if (MIntegralConstans.APPWALL_IS_SHOW_WHEN_SCREEN_LOCK) {
            getWindow().addFlags(4718592);
        }
        requestWindowFeature(1);
        try {
            super.onCreate(p0);
            this.h = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), MIntegralConstans.PROPERTIES_UNIT_ID);
            initWall(p0, this.h);
        } catch (Fragment.InstantiationException e) {
            finish();
        }
    }

    public void initWall(Bundle bundle, String str) {
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a38;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a39;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a310;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a311;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a312;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a313;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a314;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a315;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a316;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a317;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a318;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a319;
        j.a(getApplication());
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), MIntegralConstans.PROPERTIES_UNIT_ID);
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = "wall";
        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), "type")) {
            strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "type");
        }
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 = null;
        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), NotificationCompat.CATEGORY_MESSAGE)) {
            strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), NotificationCompat.CATEGORY_MESSAGE);
        }
        this.a = new HashMap();
        this.a.put("type", strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
        this.a.put(NotificationCompat.CATEGORY_MESSAGE, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414);
        this.a.put(MIntegralConstans.PROPERTIES_UNIT_ID, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
        try {
            this.g = new FrameLayout(this);
            this.g.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            this.g.setId(R.id.primary);
            setContentView(this.g);
            a(getIntent());
            this.d = MIntegralSDKFactory.getMIntegralSDK();
            if (this.d.getStatus() != MIntegralSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
                MIntegralSDKFactory.getMIntegralSDK().a(getApplication());
                finish();
            }
            this.b = WallService.getFragment(this.a);
            if (this.b == null) {
                finish();
            }
            Bundle bundle2 = new Bundle();
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND)) {
                bundle2.putParcelable(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND, (Bitmap) safedk_Intent_getParcelableExtra_9406310cf6303e327ec9533ad047b4de(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND));
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO)) {
                bundle2.putParcelable(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO, (Bitmap) safedk_Intent_getParcelableExtra_9406310cf6303e327ec9533ad047b4de(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO));
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a319 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_ID, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a319);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a318 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_ID, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a318);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_MAIN_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a317 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_MAIN_BACKGROUND_ID, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_MAIN_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a317);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a316 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_BACKGROUND_ID, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a316);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_INDICATE_LINE_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a315 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_INDICATE_LINE_BACKGROUND_ID, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_INDICATE_LINE_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a315);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_BUTTON_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a314 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_BUTTON_BACKGROUND_ID, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_BUTTON_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a314);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_LOAD_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a313 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_LOAD_ID, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_LOAD_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a313);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_COLOR) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a312 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_COLOR, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_COLOR, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a312);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_FACEBOOK_PLACEMENT_ID)) {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), MIntegralConstans.PROPERTIES_WALL_FACEBOOK_PLACEMENT_ID);
                if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415)) {
                    bundle2.putString(MIntegralConstans.PROPERTIES_WALL_FACEBOOK_PLACEMENT_ID, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42415);
                }
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_SELECTED_TEXT_COLOR)) {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_SELECTED_TEXT_COLOR);
                if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416)) {
                    bundle2.putString(MIntegralConstans.PROPERTIES_WALL_TAB_SELECTED_TEXT_COLOR, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42416);
                }
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_UNSELECTED_TEXT_COLOR)) {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42417 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_UNSELECTED_TEXT_COLOR);
                if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42417)) {
                    bundle2.putString(MIntegralConstans.PROPERTIES_WALL_TAB_UNSELECTED_TEXT_COLOR, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42417);
                }
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT)) {
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42418 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT);
                if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42418)) {
                    bundle2.putCharSequence(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42418);
                }
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_COLOR) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a311 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_COLOR, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_COLOR, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a311);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_SIZE) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a310 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_SIZE, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_SIZE, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a310);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_TYPEFACE) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a39 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_TYPEFACE, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_TYPEFACE, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a39);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.CANCEL_ADMOB_AUTO_DOWNLOAD_IMAGE)) {
                bundle2.putBoolean(MIntegralConstans.CANCEL_ADMOB_AUTO_DOWNLOAD_IMAGE, safedk_Intent_getBooleanExtra_e6068b21c912ff007af22297aa28d38e(getIntent(), MIntegralConstans.CANCEL_ADMOB_AUTO_DOWNLOAD_IMAGE, false));
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_CURRENT_TAB_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a38 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_CURRENT_TAB_ID, 0)) > 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_CURRENT_TAB_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a38);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_COLOR) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_COLOR, 0)) >= 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_COLOR, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37);
            }
            if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_HEIGHT) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(getIntent(), MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_HEIGHT, 0)) >= 0) {
                bundle2.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_HEIGHT, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36);
            }
            BaseFragment baseFragment = this.b;
            if (baseFragment != null) {
                baseFragment.setArguments(bundle2);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            safedk_FragmentTransaction_add_8aa4e730e01c5845d72543ddfbda2ae8(fragmentTransactionBeginTransaction, R.id.primary, this.b);
            fragmentTransactionBeginTransaction.commit();
        } catch (Throwable th) {
            h.c("MTGActivity", "", th);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // android.support.v4.app.FragmentActivity
    protected void onResumeFragments() {
        int iIntValue;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a38;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a39;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a310;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a311;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a312;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a313;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a314;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a315;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a316;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a317;
        int iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a318;
        super.onResumeFragments();
        if (this.e) {
            Intent intent = this.f;
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = "wall";
            if (intent != null) {
                if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, "type")) {
                    strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, "type");
                }
                String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = null;
                if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, NotificationCompat.CATEGORY_MESSAGE)) {
                    strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, NotificationCompat.CATEGORY_MESSAGE);
                }
                this.a = new HashMap();
                this.a.put("type", strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412);
                this.a.put(NotificationCompat.CATEGORY_MESSAGE, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413);
                this.a.put(MIntegralConstans.PROPERTIES_UNIT_ID, this.h);
                try {
                    this.g = new FrameLayout(this);
                    this.g.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    this.g.setId(R.id.primary);
                    a(this.f);
                    this.d = MIntegralSDKFactory.getMIntegralSDK();
                    if (this.d.getStatus() != MIntegralSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
                        MIntegralSDKFactory.getMIntegralSDK().a(getApplication());
                        finish();
                    }
                    this.b = WallService.getFragment(this.a);
                    if (this.b != null) {
                        Bundle bundle = new Bundle();
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND)) {
                            bundle.putParcelable(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND, (Bitmap) safedk_Intent_getParcelableExtra_9406310cf6303e327ec9533ad047b4de(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND));
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO)) {
                            bundle.putParcelable(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO, (Bitmap) safedk_Intent_getParcelableExtra_9406310cf6303e327ec9533ad047b4de(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO));
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a318 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_ID, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a318);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a317 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_ID, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a317);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_MAIN_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a316 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_MAIN_BACKGROUND_ID, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_MAIN_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a316);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TAB_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a315 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_TAB_BACKGROUND_ID, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a315);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TAB_INDICATE_LINE_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a314 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_TAB_INDICATE_LINE_BACKGROUND_ID, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_INDICATE_LINE_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a314);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_BUTTON_BACKGROUND_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a313 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_BUTTON_BACKGROUND_ID, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_BUTTON_BACKGROUND_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a313);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_LOAD_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a312 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_LOAD_ID, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_LOAD_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a312);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_COLOR) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a311 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_COLOR, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_BACKGROUND_COLOR, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a311);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT)) {
                            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT);
                            if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414)) {
                                bundle.putCharSequence(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT, strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42414);
                            }
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_COLOR) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a310 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_COLOR, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_COLOR, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a310);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_SIZE) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a39 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_SIZE, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_SIZE, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a39);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_TYPEFACE) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a38 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_TYPEFACE, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TITLE_LOGO_TEXT_TYPEFACE, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a38);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_CURRENT_TAB_ID) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_CURRENT_TAB_ID, 0)) > 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_CURRENT_TAB_ID, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a37);
                        }
                        if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_COLOR) && (iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36 = safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_COLOR, 0)) >= 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_COLOR, iSafedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36);
                        }
                        if (this.a.containsKey(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_HEIGHT) && (iIntValue = ((Integer) this.a.get(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_HEIGHT)).intValue()) >= 0) {
                            bundle.putInt(MIntegralConstans.PROPERTIES_WALL_TAB_SHAPE_HEIGHT, iIntValue);
                        }
                        BaseFragment baseFragment = this.b;
                        if (baseFragment != null) {
                            baseFragment.setArguments(bundle);
                        }
                        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                        safedk_FragmentTransaction_replace_5cc3848251df802e0bbc6d472108c1f3(fragmentTransactionBeginTransaction, R.id.primary, this.b);
                        fragmentTransactionBeginTransaction.commit();
                    }
                } catch (Exception e) {
                    h.c("MTGActivity", "", e);
                }
            }
            this.e = false;
        }
    }

    protected void safedk_MTGActivity_onNewIntent_cfe70888980f732676193fc8dfc07856(Intent p0) {
        if (p0 != null) {
            String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(p0, MIntegralConstans.PROPERTIES_UNIT_ID);
            if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412) && !strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412.equals(this.h)) {
                this.e = true;
                this.mIsReport = false;
                this.f = p0;
                this.h = strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412;
            }
        }
    }

    private void a(Intent intent) {
        if (Build.VERSION.SDK_INT >= 19) {
            this.g.setFitsSystemWindows(true);
            this.g.setClipToPadding(true);
            if (intent == null) {
                intent = getIntent();
            }
            if (intent != null) {
                try {
                    Class.forName("com.mintegral.msdk.appwall.g.a");
                    this.c = new a(this);
                    if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_STATUS_COLOR)) {
                        this.c.a(getResources().getColor(safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_STATUS_COLOR, 0)));
                        this.c.a();
                    }
                    if (safedk_Intent_hasExtra_044d060ac72a6fcd2bc0705fae9d25d2(intent, MIntegralConstans.PROPERTIES_WALL_NAVIGATION_COLOR)) {
                        this.c.b(getResources().getColor(safedk_Intent_getIntExtra_97da7053a853e359d46ad61039c31a36(intent, MIntegralConstans.PROPERTIES_WALL_NAVIGATION_COLOR, 0)));
                        this.c.b();
                    }
                } catch (ClassNotFoundException e) {
                    h.d("", "SystemBarTintManager  can't find");
                }
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        try {
            if (Boolean.valueOf(BaseFragment.c()).booleanValue()) {
                return true;
            }
            return super.dispatchKeyEvent(keyEvent);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    protected void safedk_MTGActivity_onDestroy_679caf523b4b0df032e79febd73a8949() {
        try {
            b.a(this).c();
            String str = this.h;
            Intent intent = new Intent();
            safedk_Intent_setAction_93e98bf38d6b42cf221406daa2001971(intent, com.mintegral.msdk.base.controller.a.d().k() + "_" + str + "_close");
            safedk_MTGActivity_sendBroadcast_dc7386f344fbfe995fa7f963d78754d7(this, intent);
        } catch (Exception e) {
            h.d("M_SDK", "AppWall imageCache clear fail");
        }
        super.onDestroy();
    }
}
