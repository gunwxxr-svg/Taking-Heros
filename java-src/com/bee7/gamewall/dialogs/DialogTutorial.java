package com.bee7.gamewall.dialogs;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bee7.gamewall.R;
import com.bee7.sdk.common.util.Utils;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class DialogTutorial extends Bee7Dialog {
    private static final String TAG = null;
    private TextView buttonOk;
    private ImageView iconPublisher;
    private ImageView iconVirtualCurrency;
    private SharedPreferences sharedPreferences;
    private TextView textPart1;
    private TextView textPart2;
    private TextView textPart3;
    private TextView textPlaygames;

    static {
        Logger.d("Bee7|SafeDK: Execution> Lcom/bee7/gamewall/dialogs/DialogTutorial;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.bee7")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.bee7", "Lcom/bee7/gamewall/dialogs/DialogTutorial;-><clinit>()V");
            safedk_DialogTutorial_clinit_06d9744f51138aa4e20abeb79f85ced0();
            startTimeStats.stopMeasure("Lcom/bee7/gamewall/dialogs/DialogTutorial;-><clinit>()V");
        }
    }

    static void safedk_DialogTutorial_clinit_06d9744f51138aa4e20abeb79f85ced0() {
        TAG = DialogTutorial.class.getName();
    }

    public DialogTutorial(Context context, boolean immersiveMode) {
        super(context, immersiveMode);
        setContentView(R.layout.gamewall_dialog_tutorial);
        this.textPlaygames = (TextView) findViewById(R.id.bee7_dialog_tutorial_text_playgames);
        this.textPart1 = (TextView) findViewById(R.id.bee7_dialog_tutorial_part1);
        this.iconVirtualCurrency = (ImageView) findViewById(R.id.bee7_dialog_tutorial_icon_virtualcurrency);
        this.textPart2 = (TextView) findViewById(R.id.bee7_dialog_tutorial_part2);
        this.iconPublisher = (ImageView) findViewById(R.id.bee7_dialog_tutorial_icon_publisher);
        this.textPart3 = (TextView) findViewById(R.id.bee7_dialog_tutorial_part3);
        this.buttonOk = (TextView) findViewById(R.id.bee7_dialog_tutorial_text_button);
        this.sharedPreferences = context.getSharedPreferences("pref_dialog_conf", 0);
        try {
            String fontFile = getContext().getResources().getString(R.string.bee7_font_file);
            if (Utils.hasText(fontFile)) {
                Typeface typeface = Typeface.createFromAsset(getContext().getAssets(), "fonts/" + fontFile);
                this.textPlaygames.setTypeface(typeface);
                this.textPart1.setTypeface(typeface);
                this.textPart2.setTypeface(typeface);
                this.textPart3.setTypeface(typeface);
                this.buttonOk.setTypeface(typeface);
            }
        } catch (Exception ex) {
            com.bee7.sdk.common.util.Logger.debug(TAG, ex, "Failed to load font", new Object[0]);
        }
        try {
            this.iconPublisher.setImageDrawable(getContext().getPackageManager().getApplicationIcon(getContext().getApplicationInfo()));
        } catch (Exception e) {
        }
        this.iconVirtualCurrency.setImageDrawable(getContext().getResources().getDrawable(R.drawable.bee7_icon_reward));
        this.buttonOk.setOnClickListener(new View.OnClickListener() { // from class: com.bee7.gamewall.dialogs.DialogTutorial.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                DialogTutorial.this.sharedPreferences.edit().putBoolean("pref_dialog_1", true).apply();
                DialogTutorial.this.dismiss();
            }
        });
        float bottomPaddingHeightFrac = Float.parseFloat(getContext().getResources().getString(R.string.bee7_tutorial_frac_bottom_padding_height));
        if (bottomPaddingHeightFrac >= 0.0f) {
            RelativeLayout topLevel = (RelativeLayout) ((ViewGroup) findViewById(android.R.id.content)).getChildAt(0);
            Display display = getWindow().getWindowManager().getDefaultDisplay();
            topLevel.measure(display.getWidth(), display.getHeight());
            LinearLayout ll = (LinearLayout) topLevel.getChildAt(0);
            LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) this.buttonOk.getLayoutParams();
            lp.topMargin = (int) (ll.getMeasuredHeight() * bottomPaddingHeightFrac * 0.5f);
            lp.bottomMargin = 0;
            ll.setPadding(ll.getPaddingLeft(), ll.getPaddingTop(), ll.getPaddingRight(), (int) (ll.getMeasuredHeight() * bottomPaddingHeightFrac));
        }
    }

    @Override // com.bee7.gamewall.dialogs.Bee7Dialog, android.app.Dialog
    public void show() {
        if (!this.sharedPreferences.getBoolean("pref_dialog_1", false)) {
            super.show();
        }
    }

    public boolean isDialogAllowedToShow() {
        return !this.sharedPreferences.getBoolean("pref_dialog_1", false);
    }
}
