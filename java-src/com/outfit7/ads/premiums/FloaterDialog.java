package com.outfit7.ads.premiums;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.outfit7.ads.premiums.listeners.DialogCallback;
import com.outfit7.funnetworks.util.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class FloaterDialog extends Dialog {
    private DialogCallback dialogCallback;
    private FloaterFrameLayout fl;
    private Activity main;

    FloaterDialog(Context ctx, int theme, DialogCallback dialogCallback) {
        super(ctx, theme == 0 ? R.style.Theme.Translucent.NoTitleBar.Fullscreen : theme);
        this.dialogCallback = dialogCallback;
        this.main = (Activity) ctx;
        this.fl = new FloaterFrameLayout(getContext());
        setContentView(this.fl, new ViewGroup.LayoutParams(-1, -1));
        setCancelable(false);
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.outfit7.ads.premiums.FloaterDialog.1
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
                return keyCode == 84 && event.getRepeatCount() == 0;
            }
        });
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getWindow().setFlags(16777216, 16777216);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    void addView(View v) {
        FloaterFrameLayout floaterFrameLayout = this.fl;
        if (v != null) {
            floaterFrameLayout.addView(v);
        }
    }

    void removeView(View v) {
        this.fl.removeView(v);
    }

    @Override // android.app.Dialog
    public void show() {
        getWindow().setFlags(8, 8);
        getWindow().getDecorView().setSystemUiVisibility(this.main.getWindow().getDecorView().getSystemUiVisibility());
        super.show();
        getWindow().clearFlags(8);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        close();
    }

    void close() {
        this.dialogCallback.close(this.fl);
    }

    /* JADX INFO: loaded from: classes2.dex */
    private class FloaterFrameLayout extends FrameLayout {
        FloaterFrameLayout(Context ctx) {
            super(ctx);
        }

        @Override // android.view.ViewGroup
        public void addView(View v) {
            if (v != null) {
                super.addView(v);
            }
            Logger.debug("==1190==", "addView = %s", (Object) v);
        }

        @Override // android.view.ViewGroup, android.view.ViewManager
        public void removeView(View v) {
            super.removeView(v);
            Logger.debug("==1190==", "removeView = %s", (Object) v);
            FloaterDialog.this.dismiss();
            FloaterDialog.this.dialogCallback.removeDialogReference();
        }
    }
}
