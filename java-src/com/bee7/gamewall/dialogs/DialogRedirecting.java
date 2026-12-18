package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bee7.gamewall.GameWallImpl;
import com.bee7.gamewall.R;
import com.bee7.gamewall.assets.AssetsManager;
import com.bee7.gamewall.assets.AssetsManagerSetBitmapTask;
import com.bee7.gamewall.assets.UnscaledBitmapLoader;
import com.bee7.sdk.common.util.Utils;
import com.bee7.sdk.publisher.appoffer.AppOffer;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class DialogRedirecting extends Bee7Dialog {
    private static final String TAG = null;
    private Handler handler;
    private ImageView iconAdvertiser;
    private ImageView iconPublisher;
    private ImageView iconVirtualCurrency;
    private int numOfSeconds;
    private ImageView redirectArrow;
    private LinearLayout redirectLinerLayout;
    private LinearLayout redirectLinerLayout2;
    private LinearLayout redirectLinerLayout3temp;
    private TextView redirectText;
    private LinearLayout redirectingLayout;
    private TextView textCountDown;
    private TextView textPart1;
    private TextView textPart2;
    private TextView textPart3;
    private TextView textPart4;
    private TextView textPart5;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/DialogRedirecting;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/DialogRedirecting;-><clinit>()V");
            safedk_DialogRedirecting_clinit_6fa9df20bf6a7095135dcc18bb21099c();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/DialogRedirecting;-><clinit>()V");
        }
    }

    static /* synthetic */ int access$010(DialogRedirecting x0) {
        int i = x0.numOfSeconds;
        x0.numOfSeconds = i - 1;
        return i;
    }

    static void safedk_DialogRedirecting_clinit_6fa9df20bf6a7095135dcc18bb21099c() {
        TAG = DialogRedirecting.class.getName();
    }

    public DialogRedirecting(Context context, AppOffer appOffer, boolean tutorialEnabled, int timeout) {
        super(context, false);
        this.handler = new Handler();
        init(context, appOffer, tutorialEnabled, timeout);
    }

    public DialogRedirecting(Context context, AppOffer appOffer, boolean tutorialEnabled, int timeout, boolean immersiveMode) {
        super(context, immersiveMode);
        this.handler = new Handler();
        init(context, appOffer, tutorialEnabled, timeout);
    }

    private void init(Context context, AppOffer appOffer, boolean tutorialEnabled, int timeout) {
        if (tutorialEnabled) {
            this.numOfSeconds = timeout / 1000;
            setContentView(R.layout.gamewall_dialog_redirect);
            this.textCountDown = (TextView) findViewById(R.id.bee7_dialog_redirect_text_countdown);
            this.iconAdvertiser = (ImageView) findViewById(R.id.bee7_dialog_redirect_icon_advertiser);
            this.iconVirtualCurrency = (ImageView) findViewById(R.id.bee7_dialog_redirect_icon_virtualcurrency);
            this.iconPublisher = (ImageView) findViewById(R.id.bee7_dialog_redirect_icon_publisher);
            this.textPart1 = (TextView) findViewById(R.id.bee7_dialog_redirect_part1);
            this.textPart2 = (TextView) findViewById(R.id.bee7_dialog_redirect_part2);
            this.textPart3 = (TextView) findViewById(R.id.bee7_dialog_redirect_part3);
            this.textPart4 = (TextView) findViewById(R.id.bee7_dialog_redirect_part4);
            this.textPart5 = (TextView) findViewById(R.id.bee7_dialog_redirect_part5);
            this.redirectLinerLayout = (LinearLayout) findViewById(R.id.bee7_dialog_redirect_layout);
            this.redirectLinerLayout2 = (LinearLayout) findViewById(R.id.bee7_dialog_redirect_layout2);
            this.redirectLinerLayout3temp = (LinearLayout) findViewById(R.id.bee7_dialog_redirect_layout3);
            this.redirectArrow = (ImageView) findViewById(R.id.bee7_dialog_redirect_arrow);
            this.redirectingLayout = (LinearLayout) findViewById(R.id.bee7_dialog_redirecting_redirecting_layout);
            this.redirectText = (TextView) findViewById(R.id.bee7_dialog_redirect_text);
            if (TextUtils.isEmpty(getContext().getResources().getString(R.string.bee7_dialog_redirecting_part1))) {
                this.textPart1.setVisibility(8);
            }
            if (TextUtils.isEmpty(getContext().getResources().getString(R.string.bee7_dialog_redirecting_part2))) {
                this.textPart2.setVisibility(8);
            }
            try {
                String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
                if (Utils.hasText(fontFile)) {
                    Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                    this.textCountDown.setTypeface(typeface);
                    this.textPart1.setTypeface(typeface);
                    this.textPart2.setTypeface(typeface);
                    this.textPart3.setTypeface(typeface);
                    this.textPart3.setTypeface(typeface);
                    this.textPart4.setTypeface(typeface);
                    this.textPart5.setTypeface(typeface);
                    this.redirectText.setTypeface(typeface);
                }
            } catch (Exception ex) {
                com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
            }
            setAppOfferIcon(appOffer);
            try {
                this.iconPublisher.setImageDrawable(getContext().getPackageManager().getApplicationIcon(getContext().getApplicationInfo()));
            } catch (Exception e) {
            }
            this.iconVirtualCurrency.setImageDrawable(getContext().getResources().getDrawable(R.drawable.bee7_icon_reward));
            startProgressUpdateReporting();
            return;
        }
        setContentView(R.layout.gamewall_dialog_redirect_spinner);
    }

    private void startProgressUpdateReporting() {
        this.handler.postDelayed(new Runnable() { // from class: com.bee7.gamewall.dialogs.DialogRedirecting.1
            @Override // java.lang.Runnable
            public void run() {
                if (DialogRedirecting.this.numOfSeconds <= 0) {
                    DialogRedirecting.this.textCountDown.setVisibility(4);
                    DialogRedirecting.this.redirectLinerLayout.setVisibility(4);
                    DialogRedirecting.this.redirectLinerLayout2.setVisibility(4);
                    if (DialogRedirecting.this.redirectLinerLayout3temp != null) {
                        DialogRedirecting.this.redirectLinerLayout3temp.setVisibility(4);
                    }
                    DialogRedirecting.this.redirectArrow.setVisibility(4);
                    DialogRedirecting.this.redirectingLayout.setVisibility(0);
                    ImageView anim = (ImageView) DialogRedirecting.this.findViewById(R.id.bee7_dialog_redirect_img_redirecting);
                    final AnimationDrawable myAnimationDrawable = (AnimationDrawable) anim.getDrawable();
                    anim.post(new Runnable() { // from class: com.bee7.gamewall.dialogs.DialogRedirecting.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            myAnimationDrawable.start();
                        }
                    });
                    DialogRedirecting.this.stopProgressUpdateReporting();
                    return;
                }
                DialogRedirecting.this.textCountDown.setText(String.valueOf(DialogRedirecting.this.numOfSeconds));
                DialogRedirecting.access$010(DialogRedirecting.this);
                DialogRedirecting.this.handler.postDelayed(this, 1000L);
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopProgressUpdateReporting() {
        this.handler.removeCallbacksAndMessages(null);
    }

    protected void setAppOfferIcon(AppOffer appOffer) {
        if (appOffer != null) {
            AppOffer.IconUrlSize iconUrlSize = GameWallImpl.getAppOfIconUrlSize(getContext().getResources());
            UnscaledBitmapLoader.ScreenDPI screenDPI = UnscaledBitmapLoader.ScreenDPI.parseDensity(getContext().getResources().getString(R.string.bee7_gamewallSourceIconDPI));
            AssetsManagerSetBitmapTask task = new AssetsManagerSetBitmapTask(appOffer.getIconUrl(iconUrlSize), getContext()) { // from class: com.bee7.gamewall.dialogs.DialogRedirecting.2
                @Override // com.bee7.gamewall.assets.AssetsManagerSetBitmapTask
                public void bitmapLoadedPost(Bitmap bitmap) {
                    if (DialogRedirecting.this.iconAdvertiser != null) {
                        DialogRedirecting.this.iconAdvertiser.setImageBitmap(bitmap);
                    } else {
                        com.bee7.sdk.common.util.Logger.debug("DialogRedirecting", "icon == null", new Object[0]);
                    }
                }
            };
            task.setParams(appOffer);
            task.setSourceImageDPI(screenDPI);
            AssetsManager.getInstance().runIconTask(task);
        }
    }
}
