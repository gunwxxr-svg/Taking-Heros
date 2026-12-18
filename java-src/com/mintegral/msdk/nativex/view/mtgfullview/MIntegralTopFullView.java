package com.mintegral.msdk.nativex.view.mtgfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.base.utils.q;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class MIntegralTopFullView extends BaseView {
    public static final String INTERFACE_RESULT = null;
    protected ImageView j;
    protected TextView k;
    protected TextView l;
    protected StarLevelLayoutView m;

    static {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;-><clinit>()V");
            safedk_MIntegralTopFullView_clinit_5054e13cda6f0d125c41313bf59ad483();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;-><clinit>()V");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MIntegralTopFullView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;-><init>(Landroid/content/Context;)V");
    }

    public TextView getMintegralFullViewDisplayDscription() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getMintegralFullViewDisplayDscription()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getMintegralFullViewDisplayDscription()Landroid/widget/TextView;");
        TextView textViewSafedk_MIntegralTopFullView_getMintegralFullViewDisplayDscription_1da034141068f7bcb8c11baabec8a29a = safedk_MIntegralTopFullView_getMintegralFullViewDisplayDscription_1da034141068f7bcb8c11baabec8a29a();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getMintegralFullViewDisplayDscription()Landroid/widget/TextView;");
        return textViewSafedk_MIntegralTopFullView_getMintegralFullViewDisplayDscription_1da034141068f7bcb8c11baabec8a29a;
    }

    public ImageView getMintegralFullViewDisplayIcon() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getMintegralFullViewDisplayIcon()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getMintegralFullViewDisplayIcon()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_MIntegralTopFullView_getMintegralFullViewDisplayIcon_d9befb1ac1b14d840bdebf93191d8e23 = safedk_MIntegralTopFullView_getMintegralFullViewDisplayIcon_d9befb1ac1b14d840bdebf93191d8e23();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getMintegralFullViewDisplayIcon()Landroid/widget/ImageView;");
        return imageViewSafedk_MIntegralTopFullView_getMintegralFullViewDisplayIcon_d9befb1ac1b14d840bdebf93191d8e23;
    }

    public TextView getMintegralFullViewDisplayTitle() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getMintegralFullViewDisplayTitle()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getMintegralFullViewDisplayTitle()Landroid/widget/TextView;");
        TextView textViewSafedk_MIntegralTopFullView_getMintegralFullViewDisplayTitle_c4bf34edac2b3d5f6100be5dd8be6936 = safedk_MIntegralTopFullView_getMintegralFullViewDisplayTitle_c4bf34edac2b3d5f6100be5dd8be6936();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getMintegralFullViewDisplayTitle()Landroid/widget/TextView;");
        return textViewSafedk_MIntegralTopFullView_getMintegralFullViewDisplayTitle_c4bf34edac2b3d5f6100be5dd8be6936;
    }

    public StarLevelLayoutView getStarLevelLayoutView() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getStarLevelLayoutView()Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return (StarLevelLayoutView) DexBridge.generateEmptyObject("Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;");
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getStarLevelLayoutView()Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;");
        StarLevelLayoutView starLevelLayoutViewSafedk_MIntegralTopFullView_getStarLevelLayoutView_b85713268977fa4f5887bba6f9d4c0b4 = safedk_MIntegralTopFullView_getStarLevelLayoutView_b85713268977fa4f5887bba6f9d4c0b4();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->getStarLevelLayoutView()Lcom/mintegral/msdk/nativex/view/mtgfullview/StarLevelLayoutView;");
        return starLevelLayoutViewSafedk_MIntegralTopFullView_getStarLevelLayoutView_b85713268977fa4f5887bba6f9d4c0b4;
    }

    @Override // com.mintegral.msdk.nativex.view.mtgfullview.BaseView, android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void updateLayoutParams() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->updateLayoutParams()V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->updateLayoutParams()V");
            safedk_MIntegralTopFullView_updateLayoutParams_8af6a36f0e3f04f3920af5263e9305ee();
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;->updateLayoutParams()V");
        }
    }

    static void safedk_MIntegralTopFullView_clinit_5054e13cda6f0d125c41313bf59ad483() {
        INTERFACE_RESULT = MIntegralTopFullView.class.getName() + "WithResault";
    }

    public ImageView safedk_MIntegralTopFullView_getMintegralFullViewDisplayIcon_d9befb1ac1b14d840bdebf93191d8e23() {
        return this.j;
    }

    public TextView safedk_MIntegralTopFullView_getMintegralFullViewDisplayTitle_c4bf34edac2b3d5f6100be5dd8be6936() {
        return this.k;
    }

    public TextView safedk_MIntegralTopFullView_getMintegralFullViewDisplayDscription_1da034141068f7bcb8c11baabec8a29a() {
        return this.l;
    }

    public StarLevelLayoutView safedk_MIntegralTopFullView_getStarLevelLayoutView_b85713268977fa4f5887bba6f9d4c0b4() {
        return this.m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private MIntegralTopFullView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/mtgfullview/MIntegralTopFullView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(q.a(getContext(), "mintegral_nativex_fullscreen_top", TtmlNode.TAG_LAYOUT), this.i);
        if (viewInflate != null) {
            this.j = (ImageView) viewInflate.findViewById(q.a(getContext(), "mintegral_full_tv_display_icon", "id"));
            this.k = (TextView) viewInflate.findViewById(q.a(getContext(), "mintegral_full_tv_display_title", "id"));
            this.l = (TextView) viewInflate.findViewById(q.a(getContext(), "mintegral_full_tv_display_description", "id"));
            this.m = (StarLevelLayoutView) viewInflate.findViewById(q.a(getContext(), "mintegral_full_tv_feeds_star", "id"));
            this.l.setTextColor(-7829368);
            viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            updateLayoutParams();
        }
    }

    public void safedk_MIntegralTopFullView_updateLayoutParams_8af6a36f0e3f04f3920af5263e9305ee() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        this.a.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(10);
        this.b.setLayoutParams(layoutParams2);
    }
}
