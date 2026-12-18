package com.outfit7.funnetworks.ui.dialog;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.outfit7.funnetworks.R;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
public class O7PushDialogView extends O7AlertDialogView {
    private TextView pushTextReward;

    public O7PushDialogView(Context context) {
        super(context);
    }

    public O7PushDialogView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public O7PushDialogView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView, android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.pushTextReward = (TextView) findViewById(R.id.o7DialogPushTextReward);
        if (isInEditMode()) {
            this.title.setText(R.string.dialog_push_subscribe_title);
            this.message.setText(R.string.dialog_push_subscribe_text);
            this.pushTextReward.setText("+2");
            this.buttonPositive.setVisibility(8);
            this.buttonNegative.setVisibility(8);
            this.buttonNeutral.setVisibility(0);
            this.buttonClose.setVisibility(0);
        } else {
            this.pushTextReward.setVisibility(8);
        }
        if (this.customFont != null) {
            this.pushTextReward.setTypeface(this.customFont);
        }
    }

    @Override // com.outfit7.funnetworks.ui.dialog.O7AlertDialogView
    public void setTitle(CharSequence title) {
        this.title.setText(title);
        if (title != null) {
            this.title.setVisibility(0);
        } else {
            this.title.setVisibility(8);
        }
    }

    public void setPushRewardAmountAndIcon(int amount, int iconID) {
        this.pushTextReward.setText("+" + amount + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        this.pushTextReward.setCompoundDrawablesWithIntrinsicBounds(0, 0, iconID, 0);
        this.pushTextReward.setVisibility(0);
    }

    public boolean setPushRewardTextColor(String colorRGB) {
        return super.setTextViewColor(this.pushTextReward, colorRGB);
    }
}
