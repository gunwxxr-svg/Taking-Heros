package com.mintegral.msdk.activity;

import android.R;
import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.b.a;
import com.mintegral.msdk.b.b;
import com.mintegral.msdk.base.b.f;
import com.mintegral.msdk.base.b.i;
import com.mintegral.msdk.base.entity.CampaignEx;
import com.mintegral.msdk.base.utils.k;
import com.mintegral.msdk.base.webview.BrowserView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MTGCommonActivity extends Activity {
    String a;
    private CampaignEx b;

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGCommonActivity() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/activity/MTGCommonActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/activity/MTGCommonActivity;-><init>()V");
    }

    public static Serializable safedk_Intent_getSerializableExtra_960266fa42509261dadc809ebdff4a70(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;");
        return p0 == null ? (Serializable) DexBridge.generateEmptyObject("Ljava/io/Serializable;") : p0.getSerializableExtra(p1);
    }

    public static String safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(Intent p0, String p1) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;");
        return p0 == null ? (String) DexBridge.generateEmptyObject("Ljava/lang/String;") : p0.getStringExtra(p1);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.mintegral.msdk");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/activity/MTGCommonActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onCreate(bundle);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/activity/MTGCommonActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_MTGCommonActivity_onCreate_4ccbee42f536b9984f2d67df46d78481(bundle);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/activity/MTGCommonActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private MTGCommonActivity(StartTimeStats p1) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/activity/MTGCommonActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/activity/MTGCommonActivity;-><init>()V")) {
            this.a = "";
        }
    }

    public void safedk_MTGCommonActivity_onCreate_4ccbee42f536b9984f2d67df46d78481(Bundle p0) throws Throwable {
        a aVarB;
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "intent_flag");
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "intent_jsonobject");
        if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412) && strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412.equals("shortcuts") && !TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413)) {
            super.onCreate(p0);
            try {
                this.b = CampaignEx.parseShortCutsCampaign(new JSONObject(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42413));
            } catch (JSONException e) {
                e.printStackTrace();
            }
            try {
                b.a();
                a aVarB2 = b.b(com.mintegral.msdk.base.controller.a.d().k());
                if (aVarB2 == null) {
                    b.a();
                    aVarB = b.b();
                } else {
                    aVarB = aVarB2;
                }
                CampaignEx campaignExB = f.a(i.a(this)).b(this.b.getId(), aVarB.e());
                if (campaignExB != null && !TextUtils.isEmpty(this.b.getImpressionURL()) && !TextUtils.isEmpty(aVarB.e()) && campaignExB.getIsClick() == 0) {
                    com.mintegral.msdk.click.a.a((Context) this, this.b, aVarB.e(), this.b.getImpressionURL(), false, true);
                }
                this.b.setIsClick(1);
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_click", (Integer) 1);
                f.a(i.a(this)).a(this.b.getId(), contentValues);
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
                setContentView(linearLayout);
                com.mintegral.msdk.c.b.a((Context) this).a(aVarB);
                com.mintegral.msdk.c.b.a((Context) this).b(this.b, this);
                return;
            } catch (Exception e2) {
                finish();
                e2.printStackTrace();
                return;
            }
        }
        if (MIntegralConstans.APPWALL_IS_SHOW_WHEN_SCREEN_LOCK) {
            getWindow().addFlags(4718592);
        }
        if (com.mintegral.msdk.base.controller.a.d().i() == null) {
            com.mintegral.msdk.base.controller.a.d().a(getApplicationContext());
        }
        super.onCreate(p0);
        requestWindowFeature(1);
        try {
            super.onCreate(p0);
            this.a = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "url");
            BrowserView browserView = null;
            if (!TextUtils.isEmpty(this.a)) {
                String str = this.a;
                browserView = new BrowserView(this, this.b);
                browserView.loadUrl(str);
                browserView.setListener(new BrowserView.a() { // from class: com.mintegral.msdk.activity.MTGCommonActivity.1
                    @Override // com.mintegral.msdk.base.webview.BrowserView.a
                    public final void a() {
                        MTGCommonActivity.this.finish();
                    }

                    @Override // com.mintegral.msdk.base.webview.BrowserView.a
                    public final void a(String str2) {
                    }

                    @Override // com.mintegral.msdk.base.webview.BrowserView.a
                    public final boolean b(String str2) {
                        if (k.a.a(str2) && k.a.a(MTGCommonActivity.this, str2)) {
                            MTGCommonActivity.this.finish();
                            return false;
                        }
                        return false;
                    }
                });
            }
            setContentView(browserView);
            this.b = (CampaignEx) safedk_Intent_getSerializableExtra_960266fa42509261dadc809ebdff4a70(getIntent(), "mvcommon");
        } catch (Fragment.InstantiationException e3) {
            finish();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        String strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412 = safedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412(getIntent(), "intent_flag");
        if (!TextUtils.isEmpty(strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412) && strSafedk_Intent_getStringExtra_e28799f1590802680b96e7acc3c42412.equals("shortcuts")) {
            super.setTheme(R.style.Theme.Translucent.NoTitleBar);
        }
    }
}
