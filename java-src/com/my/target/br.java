package com.my.target;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: AdDialog.java */
/* JADX INFO: loaded from: classes4.dex */
public class br extends Dialog {

    @NonNull
    private final a hM;

    /* JADX INFO: compiled from: AdDialog.java */
    public interface a {
        void a(@NonNull br brVar, @NonNull FrameLayout frameLayout);

        void aU();

        void i(boolean z);
    }

    @NonNull
    public static br a(@NonNull a aVar, @NonNull Context context) {
        return new br(aVar, context);
    }

    private br(@NonNull a aVar, @NonNull Context context) {
        super(context);
        this.hM = aVar;
    }

    public void aT() {
        Window window = getWindow();
        if (window != null) {
            window.setFlags(1024, 1024);
        }
    }

    public void setDimAmount(float dimAmount) {
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = dimAmount;
            window.setAttributes(attributes);
            window.addFlags(2);
        }
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.hM.aU();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        requestWindowFeature(1);
        FrameLayout frameLayout = new FrameLayout(getContext());
        setContentView(frameLayout);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -1);
        }
        this.hM.a(this, frameLayout);
        super.onCreate(savedInstanceState);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        this.hM.i(hasFocus);
        super.onWindowFocusChanged(hasFocus);
    }
}
