package com.bee7.gamewall.dialogs;

import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.view.View;
import android.widget.PopupWindow;
import com.bee7.gamewall.GameWallView;
import com.bee7.gamewall.R;
import com.bee7.gamewall.enums.BannerNotificationPosition;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes.dex */
public class Bee7PopupWindow extends PopupWindow {
    private static final String TAG = null;
    private View anchor;
    private BannerNotificationPosition bannerNotificationPosition;
    private GameWallView gameWallView;
    private PopupWindow.OnDismissListener onDismissListener;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/Bee7PopupWindow;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/Bee7PopupWindow;-><clinit>()V");
            safedk_Bee7PopupWindow_clinit_bc26686e712874b50e98193ed085b9c8();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/Bee7PopupWindow;-><clinit>()V");
        }
    }

    static void safedk_Bee7PopupWindow_clinit_bc26686e712874b50e98193ed085b9c8() {
        TAG = Bee7PopupWindow.class.getName();
    }

    public Bee7PopupWindow(View view, int matchParent, int wrapContent, boolean focusable, BannerNotificationPosition bannerNotificationPosition, GameWallView gameWallView, PopupWindow.OnDismissListener onDismissListener) {
        super(view, matchParent, wrapContent, focusable);
        setBackgroundDrawable(new ColorDrawable());
        setOutsideTouchable(false);
        setTouchable(true);
        setFocusable(false);
        this.gameWallView = gameWallView;
        this.bannerNotificationPosition = bannerNotificationPosition;
        this.onDismissListener = onDismissListener;
        setOnDismissListener(onDismissListener);
        if (bannerNotificationPosition == BannerNotificationPosition.BOTTOM_UP) {
            setAnimationStyle(R.style.bee7_banner_notification_anim_up_from_bottom);
        } else {
            setAnimationStyle(R.style.bee7_banner_notification_anim_down_from_top);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAsDropDown(View anchor) {
        this.anchor = anchor;
    }

    public void show() {
        com.bee7.sdk.common.util.Logger.debug(TAG, "banner notification show", new Object[0]);
        if (this.anchor != null && this.anchor.getWindowToken() != null) {
            if (this.bannerNotificationPosition == BannerNotificationPosition.BOTTOM_UP) {
                if (this.gameWallView != null && this.gameWallView.isShown()) {
                    View view = this.gameWallView.getAnchorView();
                    super.showAtLocation(view, 0, 0, -getContentView().getMeasuredHeight());
                } else {
                    super.showAtLocation(this.anchor, 0, 0, -getContentView().getMeasuredHeight());
                }
            } else if (this.gameWallView != null && this.gameWallView.isShown()) {
                View view2 = this.gameWallView.getAnchorView();
                super.showAtLocation(view2, 0, 0, 0);
            } else {
                super.showAtLocation(this.anchor, 0, 0, 0);
            }
            fireTouchOutsideEnabler();
            return;
        }
        com.bee7.sdk.common.util.Logger.debug(TAG, "anchor or anchor.getWindowToken() is null", new Object[0]);
        if (this.onDismissListener != null) {
            this.onDismissListener.onDismiss();
        }
    }

    private void fireTouchOutsideEnabler() {
        new Handler().postDelayed(new Runnable() { // from class: com.bee7.gamewall.dialogs.Bee7PopupWindow.1
            @Override // java.lang.Runnable
            public void run() {
                Bee7PopupWindow.this.setOutsideTouchable(true);
                Bee7PopupWindow.this.update();
            }
        }, getContentView().getContext().getResources().getInteger(R.integer.bee7_notification_banner_anim_speed));
    }
}
