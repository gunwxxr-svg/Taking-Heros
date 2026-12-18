package com.mintegral.msdk.mtgjscommon.authority.activity;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import com.facebook.ads.AudienceNetworkActivity;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.MIntegralConstans;
import com.mintegral.msdk.base.controller.authoritycontroller.AuthorityInfoBean;
import com.mintegral.msdk.base.controller.authoritycontroller.a;
import com.mintegral.msdk.base.utils.q;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.MintegralNetworkBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MTGAuthorityCustomView extends RelativeLayout {
    public CheckBox checkBox;
    public Button okButton;
    public WebView webViewContent;

    /* JADX WARN: Illegal instructions before constructor call */
    public MTGAuthorityCustomView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;-><init>(Landroid/content/Context;)V");
    }

    public String authorityInfoToJsonString(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;->authorityInfoToJsonString(I)Ljava/lang/String;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (String) DexBridge.generateEmptyObject("Ljava/lang/String;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;->authorityInfoToJsonString(I)Ljava/lang/String;");
        String strSafedk_MTGAuthorityCustomView_authorityInfoToJsonString_b90b3b1aecfd850c68ab57c35606ca6d = safedk_MTGAuthorityCustomView_authorityInfoToJsonString_b90b3b1aecfd850c68ab57c35606ca6d(i);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;->authorityInfoToJsonString(I)Ljava/lang/String;");
        return strSafedk_MTGAuthorityCustomView_authorityInfoToJsonString_b90b3b1aecfd850c68ab57c35606ca6d;
    }

    public boolean isSwitch(AuthorityInfoBean authorityInfoBean) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;->isSwitch(Lcom/mintegral/msdk/base/controller/authoritycontroller/AuthorityInfoBean;)Z");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;->isSwitch(Lcom/mintegral/msdk/base/controller/authoritycontroller/AuthorityInfoBean;)Z");
        boolean zSafedk_MTGAuthorityCustomView_isSwitch_8942d739ab618a801e1632e4c93b9eb4 = safedk_MTGAuthorityCustomView_isSwitch_8942d739ab618a801e1632e4c93b9eb4(authorityInfoBean);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;->isSwitch(Lcom/mintegral/msdk/base/controller/authoritycontroller/AuthorityInfoBean;)Z");
        return zSafedk_MTGAuthorityCustomView_isSwitch_8942d739ab618a801e1632e4c93b9eb4;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MTGAuthorityCustomView(final Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/mtgjscommon/authority/activity/MTGAuthorityCustomView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(q.a(getContext(), "mintegral_jscommon_authoritylayout", TtmlNode.TAG_LAYOUT), this);
        if (viewInflate != null) {
            this.webViewContent = (WebView) viewInflate.findViewById(q.a(getContext(), "mintegral_jscommon_webcontent", "id"));
            this.checkBox = (CheckBox) viewInflate.findViewById(q.a(getContext(), "mintegral_jscommon_checkBox", "id"));
            this.okButton = (Button) viewInflate.findViewById(q.a(getContext(), "mintegral_jscommon_okbutton", "id"));
            this.webViewContent.getSettings().setJavaScriptEnabled(true);
            this.webViewContent.getSettings().setDefaultTextEncodingName(AudienceNetworkActivity.WEBVIEW_ENCODING);
            MintegralNetworkBridge.webviewLoadUrl(this.webViewContent, MIntegralConstans.AUTHORITY_DEFAULTLOCAL_INFO_URL);
            viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            this.okButton.setOnClickListener(new View.OnClickListener() { // from class: com.mintegral.msdk.mtgjscommon.authority.activity.MTGAuthorityCustomView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.a().b(MTGAuthorityCustomView.this.authorityInfoToJsonString(MTGAuthorityCustomView.this.checkBox.isChecked() ? 1 : 0));
                    if (p1 instanceof Activity) {
                        ((Activity) p1).finish();
                    }
                }
            });
            this.checkBox.setChecked(isSwitch(a.a().b()));
        }
    }

    public boolean safedk_MTGAuthorityCustomView_isSwitch_8942d739ab618a801e1632e4c93b9eb4(AuthorityInfoBean p0) {
        int authDeviceIdStatus = p0.getAuthDeviceIdStatus();
        int authAndroidIdStatus = p0.getAuthAndroidIdStatus();
        int authGpsStatus = p0.getAuthGpsStatus();
        int authImeiAndMacStatus = p0.getAuthImeiAndMacStatus();
        int authGenDataStatus = p0.getAuthGenDataStatus();
        return authAndroidIdStatus == 1 || p0.getAuthAppDownloadStatus() == 1 || p0.getAuthAppListStatus() == 1 || p0.getAuthAppProgressStatus() == 1 || authDeviceIdStatus == 1 || authGenDataStatus == 1 || authGpsStatus == 1 || authImeiAndMacStatus == 1;
    }

    public String safedk_MTGAuthorityCustomView_authorityInfoToJsonString_b90b3b1aecfd850c68ab57c35606ca6d(int p0) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MIntegralConstans.AUTHORITY_GENERAL_DATA, String.valueOf(p0));
            jSONObject.put(MIntegralConstans.AUTHORITY_DEVICE_ID, String.valueOf(p0));
            jSONObject.put(MIntegralConstans.AUTHORITY_GPS, String.valueOf(p0));
            jSONObject.put(MIntegralConstans.AUTHORITYIMEIMAC, String.valueOf(p0));
            jSONObject.put(MIntegralConstans.AUTHORITY_ANDROID_ID, String.valueOf(p0));
            jSONObject.put(MIntegralConstans.AUTHORITY_APPLIST, String.valueOf(p0));
            jSONObject.put(MIntegralConstans.AUTHORITY_APP_DOWNLOAD, String.valueOf(p0));
            jSONObject.put(MIntegralConstans.AUTHORITY_APP_PROGRESS, String.valueOf(p0));
            return jSONObject.toString();
        } catch (JSONException e) {
            e.printStackTrace();
            return "";
        }
    }
}
