package com.my.target;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.annotation.VisibleForTesting;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.internal.partials.myTargetNetworkBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: compiled from: MraidWebView.java */
/* JADX INFO: loaded from: classes.dex */
public class bz extends WebView {

    @Nullable
    private a iP;
    private boolean iQ;
    private boolean iR;
    private int orientation;

    /* JADX INFO: compiled from: MraidWebView.java */
    public interface a {
        void onVisibilityChanged(boolean z);

        void q();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @SuppressLint({"SetJavaScriptEnabled"})
    public bz(@NonNull Context context) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;-><init>(Landroid/content/Context;)V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(context, startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/bz;-><init>(Landroid/content/Context;)V");
    }

    static /* synthetic */ boolean a(bz bzVar, boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;->a(Lcom/my/target/bz;Z)Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bz;->a(Lcom/my/target/bz;Z)Z");
        boolean zSafedk_bz_a_06abe9a59a870fd8bada46d82a1894a9 = safedk_bz_a_06abe9a59a870fd8bada46d82a1894a9(bzVar, z);
        startTimeStats.stopMeasure("Lcom/my/target/bz;->a(Lcom/my/target/bz;Z)Z");
        return zSafedk_bz_a_06abe9a59a870fd8bada46d82a1894a9;
    }

    private void d(int i, int i2) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;->d(II)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bz;->d(II)V");
            safedk_bz_d_6bea1e3ddb296880a1b90185d385eb1e(i, i2);
            startTimeStats.stopMeasure("Lcom/my/target/bz;->d(II)V");
        }
    }

    public boolean bd() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;->bd()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bz;->bd()Z");
        boolean zSafedk_bz_bd_0df9b438a9c52ab5eb6d23b5308c1f5a = safedk_bz_bd_0df9b438a9c52ab5eb6d23b5308c1f5a();
        startTimeStats.stopMeasure("Lcom/my/target/bz;->bd()Z");
        return zSafedk_bz_bd_0df9b438a9c52ab5eb6d23b5308c1f5a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.my.target");
        DetectTouchUtils.webViewOnTouch(this, me);
        return super.dispatchTouchEvent(me);
    }

    public boolean isVisible() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;->isVisible()Z");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            return false;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bz;->isVisible()Z");
        boolean zSafedk_bz_isVisible_a2fc18d8d5747e8c6b310d6c10e89f92 = safedk_bz_isVisible_a2fc18d8d5747e8c6b310d6c10e89f92();
        startTimeStats.stopMeasure("Lcom/my/target/bz;->isVisible()Z");
        return zSafedk_bz_isVisible_a2fc18d8d5747e8c6b310d6c10e89f92;
    }

    public void j(boolean z) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;->j(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bz;->j(Z)V");
            safedk_bz_j_2abfc260309c60a175731ef86be8b0d4(z);
            startTimeStats.stopMeasure("Lcom/my/target/bz;->j(Z)V");
        }
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;->onMeasure(II)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            setMeasuredDimension(0, 0);
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bz;->onMeasure(II)V");
            safedk_bz_onMeasure_df79482dd3953cfceab5b8eb4a5d5e28(widthMeasureSpec, heightMeasureSpec);
            startTimeStats.stopMeasure("Lcom/my/target/bz;->onMeasure(II)V");
        }
    }

    @Override // android.webkit.WebView, android.view.View
    protected void onVisibilityChanged(View changedView, int visibility) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;->onVisibilityChanged(Landroid/view/View;I)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onVisibilityChanged(changedView, visibility);
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bz;->onVisibilityChanged(Landroid/view/View;I)V");
        safedk_bz_onVisibilityChanged_34576f87238ba24e471db64f5c4eeb4f(changedView, visibility);
        startTimeStats.stopMeasure("Lcom/my/target/bz;->onVisibilityChanged(Landroid/view/View;I)V");
    }

    @VisibleForTesting
    public void setClicked(boolean clicked) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;->setClicked(Z)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bz;->setClicked(Z)V");
            safedk_bz_setClicked_9cb102cba521ac87651418824652ac56(clicked);
            startTimeStats.stopMeasure("Lcom/my/target/bz;->setClicked(Z)V");
        }
    }

    public void setVisibilityChangedListener(@Nullable a listener) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;->setVisibilityChangedListener(Lcom/my/target/bz$a;)V");
        if (DexBridge.isSDKEnabled("com.my.target")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/bz;->setVisibilityChangedListener(Lcom/my/target/bz$a;)V");
            safedk_bz_setVisibilityChangedListener_7caeea90b9d7bfab8544097f880b807c(listener);
            startTimeStats.stopMeasure("Lcom/my/target/bz;->setVisibilityChangedListener(Lcom/my/target/bz$a;)V");
        }
    }

    static boolean safedk_bz_a_06abe9a59a870fd8bada46d82a1894a9(bz p0, boolean p1) {
        p0.iR = p1;
        return p1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private bz(Context p1, StartTimeStats p2) {
        super(p1);
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/bz;-><init>(Landroid/content/Context;)V");
        if (!DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/bz;-><init>(Landroid/content/Context;)V")) {
            return;
        }
        super(p1);
        this.iQ = getVisibility() == 0;
        getSettings().setJavaScriptEnabled(true);
        getSettings().setDomStorageEnabled(true);
        getSettings().setAppCacheEnabled(true);
        getSettings().setAppCachePath(getContext().getCacheDir().getAbsolutePath());
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT >= 16) {
            getSettings().setAllowFileAccessFromFileURLs(false);
            getSettings().setAllowUniversalAccessFromFileURLs(false);
        }
        final b bVar = new b(getContext(), this);
        bVar.a(new b.a() { // from class: com.my.target.bz.1
            @Override // com.my.target.bz.b.a
            public void ba() {
                bz.a(bz.this, true);
            }
        });
        setOnTouchListener(new View.OnTouchListener() { // from class: com.my.target.bz.2
            @Override // android.view.View.OnTouchListener
            @SuppressLint({"ClickableViewAccessibility"})
            public boolean onTouch(View v, MotionEvent event) {
                bVar.a(event);
                return event.getAction() == 2;
            }
        });
    }

    public boolean safedk_bz_bd_0df9b438a9c52ab5eb6d23b5308c1f5a() {
        return this.iR;
    }

    public void safedk_bz_j_2abfc260309c60a175731ef86be8b0d4(boolean p0) {
        g.a("MraidWebView: pause, finishing " + p0);
        if (p0) {
            stopLoading();
            myTargetNetworkBridge.webviewLoadUrl(this, "");
        }
        onPause();
    }

    public void safedk_bz_setVisibilityChangedListener_7caeea90b9d7bfab8544097f880b807c(a p0) {
        this.iP = p0;
    }

    public boolean safedk_bz_isVisible_a2fc18d8d5747e8c6b310d6c10e89f92() {
        return this.iQ;
    }

    @VisibleForTesting
    public void safedk_bz_setClicked_9cb102cba521ac87651418824652ac56(boolean p0) {
        this.iR = p0;
    }

    protected void safedk_bz_onMeasure_df79482dd3953cfceab5b8eb4a5d5e28(int p0, int p1) {
        d(View.MeasureSpec.getSize(p0), View.MeasureSpec.getSize(p1));
        super.onMeasure(p0, p1);
    }

    protected void safedk_bz_onVisibilityChanged_34576f87238ba24e471db64f5c4eeb4f(View p0, int p1) {
        super.onVisibilityChanged(p0, p1);
        boolean z = p1 == 0;
        if (z != this.iQ) {
            this.iQ = z;
            if (this.iP != null) {
                this.iP.onVisibilityChanged(this.iQ);
            }
        }
    }

    private void safedk_bz_d_6bea1e3ddb296880a1b90185d385eb1e(int p0, int p1) {
        int i;
        if (p0 / p1 > 1.0f) {
            i = 2;
        } else {
            i = 1;
        }
        if (i != this.orientation) {
            this.orientation = i;
            if (this.iP != null) {
                this.iP.q();
            }
        }
    }

    /* JADX INFO: compiled from: MraidWebView.java */
    /* JADX INFO: loaded from: classes3.dex */
    private static class b extends GestureDetector {

        @Nullable
        private a iU;

        @NonNull
        private final View ih;

        /* JADX INFO: compiled from: MraidWebView.java */
        /* JADX INFO: loaded from: classes2.dex */
        public interface a {
            void ba();
        }

        public b(@NonNull Context context, @NonNull View view) {
            this(context, view, new GestureDetector.SimpleOnGestureListener());
        }

        private b(@NonNull Context context, @NonNull View view, @NonNull GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
            super(context, simpleOnGestureListener);
            this.ih = view;
            setIsLongpressEnabled(false);
        }

        public void a(@NonNull MotionEvent motionEvent) {
            switch (motionEvent.getAction()) {
                case 0:
                    onTouchEvent(motionEvent);
                    break;
                case 1:
                    if (this.iU != null) {
                        g.a("Gestures: user clicked");
                        this.iU.ba();
                    } else {
                        g.a("View's onUserClick() is not registered.");
                    }
                    break;
                case 2:
                    if (a(motionEvent, this.ih)) {
                        onTouchEvent(motionEvent);
                    }
                    break;
            }
        }

        public void a(@Nullable a aVar) {
            this.iU = aVar;
        }

        private boolean a(@Nullable MotionEvent motionEvent, @Nullable View view) {
            if (motionEvent == null || view == null) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            return x >= 0.0f && x <= ((float) view.getWidth()) && y >= 0.0f && y <= ((float) view.getHeight());
        }
    }
}
