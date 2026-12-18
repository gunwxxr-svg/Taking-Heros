package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import com.outfit7.talkingfriends.activity.CancelableActivity;

/* JADX INFO: loaded from: classes4.dex */
public class O7RotatedEditText extends EditText implements O7Button {
    private static final String TAG = O7RotatedEditText.class.getName();
    private CancelableActivity photo;

    public O7RotatedEditText(Context context) {
        this(context, null);
    }

    public O7RotatedEditText(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public boolean dispatchKeyEventPreIme(KeyEvent event) {
        if (event.getKeyCode() != 4) {
            return false;
        }
        this.photo.cancel();
        return true;
    }

    @Override // com.outfit7.talkingfriends.gui.O7Button
    public void setPhoto(CancelableActivity photo) {
        this.photo = photo;
    }
}
