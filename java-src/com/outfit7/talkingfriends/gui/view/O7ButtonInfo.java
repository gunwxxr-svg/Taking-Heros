package com.outfit7.talkingfriends.gui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.outfit7.talkingfriends.R;

/* JADX INFO: loaded from: classes2.dex */
public class O7ButtonInfo extends ImageView {
    public O7ButtonInfo(Context context) {
        super(context);
    }

    public O7ButtonInfo(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public O7ButtonInfo(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    public void addPlaceholderPaddingImage() {
        setBackgroundResource(R.drawable.grid_icon_placeholder);
    }

    public void removePlaceholderPaddingImage() {
        setBackgroundResource(0);
    }

    public void usePlaceholderPaddingImage(boolean use) {
        if (use) {
            addPlaceholderPaddingImage();
        } else {
            removePlaceholderPaddingImage();
        }
    }
}
