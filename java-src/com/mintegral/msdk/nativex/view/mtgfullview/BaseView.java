package com.mintegral.msdk.nativex.view.mtgfullview;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.mintegral.msdk.base.utils.q;
import com.safedk.android.SafeDK;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class BaseView extends RelativeLayout {
    protected RelativeLayout a;
    protected RelativeLayout b;
    protected RelativeLayout c;
    protected ImageView d;
    protected TextView e;
    protected ProgressBar f;
    protected FrameLayout g;
    protected LinearLayout h;
    protected RelativeLayout i;
    public int style$161ffeb8;

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseView(Context context) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;-><init>(Landroid/content/Context;)V");
    }

    public RelativeLayout getMintegralFullClose() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullClose()Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullClose()Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayoutSafedk_BaseView_getMintegralFullClose_940fa1a2ca4c499b812df4edec6cdc9e = safedk_BaseView_getMintegralFullClose_940fa1a2ca4c499b812df4edec6cdc9e();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullClose()Landroid/widget/RelativeLayout;");
        return relativeLayoutSafedk_BaseView_getMintegralFullClose_940fa1a2ca4c499b812df4edec6cdc9e;
    }

    public ImageView getMintegralFullIvClose() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullIvClose()Landroid/widget/ImageView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new ImageView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullIvClose()Landroid/widget/ImageView;");
        ImageView imageViewSafedk_BaseView_getMintegralFullIvClose_cd2acdd0fb31873e778a1e1ba4cd9944 = safedk_BaseView_getMintegralFullIvClose_cd2acdd0fb31873e778a1e1ba4cd9944();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullIvClose()Landroid/widget/ImageView;");
        return imageViewSafedk_BaseView_getMintegralFullIvClose_cd2acdd0fb31873e778a1e1ba4cd9944;
    }

    public ProgressBar getMintegralFullPb() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullPb()Landroid/widget/ProgressBar;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new ProgressBar(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullPb()Landroid/widget/ProgressBar;");
        ProgressBar progressBarSafedk_BaseView_getMintegralFullPb_cdc7c4fbaefcfc2af4a74480715e87f5 = safedk_BaseView_getMintegralFullPb_cdc7c4fbaefcfc2af4a74480715e87f5();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullPb()Landroid/widget/ProgressBar;");
        return progressBarSafedk_BaseView_getMintegralFullPb_cdc7c4fbaefcfc2af4a74480715e87f5;
    }

    public RelativeLayout getMintegralFullPlayContainer() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullPlayContainer()Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullPlayContainer()Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayoutSafedk_BaseView_getMintegralFullPlayContainer_058e1867aa008761d4c2703ede839c32 = safedk_BaseView_getMintegralFullPlayContainer_058e1867aa008761d4c2703ede839c32();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullPlayContainer()Landroid/widget/RelativeLayout;");
        return relativeLayoutSafedk_BaseView_getMintegralFullPlayContainer_058e1867aa008761d4c2703ede839c32;
    }

    public RelativeLayout getMintegralFullPlayerParent() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullPlayerParent()Landroid/widget/RelativeLayout;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new RelativeLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullPlayerParent()Landroid/widget/RelativeLayout;");
        RelativeLayout relativeLayoutSafedk_BaseView_getMintegralFullPlayerParent_55a85584bb58f6e9e1174a5746addfb6 = safedk_BaseView_getMintegralFullPlayerParent_55a85584bb58f6e9e1174a5746addfb6();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullPlayerParent()Landroid/widget/RelativeLayout;");
        return relativeLayoutSafedk_BaseView_getMintegralFullPlayerParent_55a85584bb58f6e9e1174a5746addfb6;
    }

    public TextView getMintegralFullTvInstall() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullTvInstall()Landroid/widget/TextView;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new TextView(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullTvInstall()Landroid/widget/TextView;");
        TextView textViewSafedk_BaseView_getMintegralFullTvInstall_c8901384d4de2dd7625b4711ad143139 = safedk_BaseView_getMintegralFullTvInstall_c8901384d4de2dd7625b4711ad143139();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getMintegralFullTvInstall()Landroid/widget/TextView;");
        return textViewSafedk_BaseView_getMintegralFullTvInstall_c8901384d4de2dd7625b4711ad143139;
    }

    public int getStytle$21377bb9() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getStytle$21377bb9()I");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return 0;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getStytle$21377bb9()I");
        int iSafedk_BaseView_getStytle$21377bb9_20f00c5f1f49c64fb91bf012eac8974b = safedk_BaseView_getStytle$21377bb9_20f00c5f1f49c64fb91bf012eac8974b();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getStytle$21377bb9()I");
        return iSafedk_BaseView_getStytle$21377bb9_20f00c5f1f49c64fb91bf012eac8974b;
    }

    public FrameLayout getmAnimationContent() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getmAnimationContent()Landroid/widget/FrameLayout;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new FrameLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getmAnimationContent()Landroid/widget/FrameLayout;");
        FrameLayout frameLayoutSafedk_BaseView_getmAnimationContent_f76cb8e72eedddea64801fc6bb7633dd = safedk_BaseView_getmAnimationContent_f76cb8e72eedddea64801fc6bb7633dd();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getmAnimationContent()Landroid/widget/FrameLayout;");
        return frameLayoutSafedk_BaseView_getmAnimationContent_f76cb8e72eedddea64801fc6bb7633dd;
    }

    public LinearLayout getmAnimationPlayer() {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getmAnimationPlayer()Landroid/widget/LinearLayout;");
        if (!DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            return new LinearLayout(SafeDK.getInstance().getApplicationContext());
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getmAnimationPlayer()Landroid/widget/LinearLayout;");
        LinearLayout linearLayoutSafedk_BaseView_getmAnimationPlayer_6cbf56f3f3f600db6d49b97df634664b = safedk_BaseView_getmAnimationPlayer_6cbf56f3f3f600db6d49b97df634664b();
        startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->getmAnimationPlayer()Landroid/widget/LinearLayout;");
        return linearLayoutSafedk_BaseView_getmAnimationPlayer_6cbf56f3f3f600db6d49b97df634664b;
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void setStytle$64568c2d(int i) {
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->setStytle$64568c2d(I)V");
        if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->setStytle$64568c2d(I)V");
            safedk_BaseView_setStytle$64568c2d_d0a50db73abe4c83cffb02feb9498f9f(i);
            startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;->setStytle$64568c2d(I)V");
        }
    }

    public FrameLayout safedk_BaseView_getmAnimationContent_f76cb8e72eedddea64801fc6bb7633dd() {
        return this.g;
    }

    public LinearLayout safedk_BaseView_getmAnimationPlayer_6cbf56f3f3f600db6d49b97df634664b() {
        return this.h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private BaseView(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.mintegral.msdk|Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        View viewInflate = LayoutInflater.from(getContext()).inflate(q.a(getContext(), "mintegral_nativex_fullbasescreen", TtmlNode.TAG_LAYOUT), this);
        this.i = (RelativeLayout) viewInflate;
        if (viewInflate != null) {
            this.a = (RelativeLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_full_rl_playcontainer", "id"));
            this.b = (RelativeLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_full_player_parent", "id"));
            this.c = (RelativeLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_full_rl_close", "id"));
            this.d = (ImageView) viewInflate.findViewById(q.a(getContext(), "mintegral_full_iv_close", "id"));
            this.e = (TextView) viewInflate.findViewById(q.a(getContext(), "mintegral_full_tv_install", "id"));
            this.f = (ProgressBar) viewInflate.findViewById(q.a(getContext(), "mintegral_full_pb_loading", "id"));
            this.g = (FrameLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_full_animation_content", "id"));
            this.h = (LinearLayout) viewInflate.findViewById(q.a(getContext(), "mintegral_full_animation_player", "id"));
            viewInflate.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    public RelativeLayout safedk_BaseView_getMintegralFullPlayContainer_058e1867aa008761d4c2703ede839c32() {
        return this.a;
    }

    public RelativeLayout safedk_BaseView_getMintegralFullPlayerParent_55a85584bb58f6e9e1174a5746addfb6() {
        return this.b;
    }

    public RelativeLayout safedk_BaseView_getMintegralFullClose_940fa1a2ca4c499b812df4edec6cdc9e() {
        return this.c;
    }

    public ImageView safedk_BaseView_getMintegralFullIvClose_cd2acdd0fb31873e778a1e1ba4cd9944() {
        return this.d;
    }

    public TextView safedk_BaseView_getMintegralFullTvInstall_c8901384d4de2dd7625b4711ad143139() {
        return this.e;
    }

    public ProgressBar safedk_BaseView_getMintegralFullPb_cdc7c4fbaefcfc2af4a74480715e87f5() {
        return this.f;
    }

    public int safedk_BaseView_getStytle$21377bb9_20f00c5f1f49c64fb91bf012eac8974b() {
        return this.style$161ffeb8;
    }

    public void safedk_BaseView_setStytle$64568c2d_d0a50db73abe4c83cffb02feb9498f9f(int p0) {
        this.style$161ffeb8 = p0;
    }

    /* JADX WARN: $VALUES field not found */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a {
        public static final int a = 0;
        public static final int b = 0;
        private static final /* synthetic */ int[] c = null;

        static {
            Logger.d("Mintegral|SafeDK: Execution> Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView$a;-><clinit>()V");
            if (DexBridge.isSDKEnabled("com.mintegral.msdk")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("com.mintegral.msdk", "Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView$a;-><clinit>()V");
                safedk_BaseView$a_clinit_e1fa88a857a43da87587d2485eecaabf();
                startTimeStats.stopMeasure("Lcom/mintegral/msdk/nativex/view/mtgfullview/BaseView$a;-><clinit>()V");
            }
        }

        public static int[] a() {
            return (int[]) c.clone();
        }

        static void safedk_BaseView$a_clinit_e1fa88a857a43da87587d2485eecaabf() {
            a = 1;
            b = 2;
            c = new int[]{a, b};
        }
    }
}
