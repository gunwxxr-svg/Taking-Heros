package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;

/* JADX INFO: loaded from: classes3.dex */
public class O7EditTextExtended extends EditText {
    private OnKeyPreIme onKeyPreIme;

    public interface OnKeyPreIme {
        boolean onKeyPreIme(int i, KeyEvent keyEvent);
    }

    public O7EditTextExtended(Context context) {
        super(context);
    }

    public O7EditTextExtended(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public O7EditTextExtended(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int keyCode, KeyEvent event) {
        return this.onKeyPreIme != null ? this.onKeyPreIme.onKeyPreIme(keyCode, event) : super.onKeyPreIme(keyCode, event);
    }

    public OnKeyPreIme getOnKeyPreIme() {
        return this.onKeyPreIme;
    }

    public void setOnKeyPreIme(OnKeyPreIme onKeyPreIme) {
        this.onKeyPreIme = onKeyPreIme;
    }
}
