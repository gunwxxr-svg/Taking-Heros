package com.my.target.common;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;

/* JADX INFO: loaded from: classes4.dex */
public class MyTargetActivity extends Activity {

    @Nullable
    public static ActivityEngine activityEngine;

    @Nullable
    private ActivityEngine engine;

    @Nullable
    private FrameLayout rootLayout;

    /* JADX INFO: loaded from: classes3.dex */
    public interface ActivityEngine {
        boolean onActivityBackPressed();

        void onActivityCreate(@NonNull MyTargetActivity myTargetActivity, @NonNull Intent intent, @NonNull FrameLayout frameLayout);

        void onActivityDestroy();

        boolean onActivityOptionsItemSelected(MenuItem menuItem);

        void onActivityPause();

        void onActivityResume();

        void onActivityStart();

        void onActivityStop();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MyTargetActivity() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/common/MyTargetActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Lcom/my/target/common/MyTargetActivity;-><init>()V");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("com.my.target");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/common/MyTargetActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.my.target", "Lcom/my/target/common/MyTargetActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_MyTargetActivity_onCreate_731c965b10e7244b64c54458ead7d7aa(savedInstanceState);
            startTimeStats.stopMeasure("Lcom/my/target/common/MyTargetActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/common/MyTargetActivity;->onDestroy()V");
        if (!DexBridge.isSDKEnabled("com.my.target")) {
            super.onDestroy();
            return;
        }
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.my.target", "Lcom/my/target/common/MyTargetActivity;->onDestroy()V");
        safedk_MyTargetActivity_onDestroy_64dc8578c3d3f2000e48e85137f1c8c9();
        startTimeStats.stopMeasure("Lcom/my/target/common/MyTargetActivity;->onDestroy()V");
    }

    private MyTargetActivity(StartTimeStats p1) {
        Logger.d("myTarget|SafeDK: Execution> Lcom/my/target/common/MyTargetActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("com.my.target|Lcom/my/target/common/MyTargetActivity;-><init>()V")) {
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        if (this.engine == null || this.engine.onActivityBackPressed()) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (this.engine == null || !this.engine.onActivityOptionsItemSelected(item)) {
            return super.onOptionsItemSelected(item);
        }
        return true;
    }

    protected void safedk_MyTargetActivity_onCreate_731c965b10e7244b64c54458ead7d7aa(Bundle p0) {
        super.onCreate(p0);
        Intent intent = getIntent();
        this.engine = activityEngine;
        activityEngine = null;
        if (this.engine != null && intent != null) {
            this.rootLayout = new FrameLayout(this);
            this.engine.onActivityCreate(this, intent, this.rootLayout);
            setContentView(this.rootLayout);
            return;
        }
        finish();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        if (this.engine != null) {
            this.engine.onActivityStart();
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.engine != null) {
            this.engine.onActivityResume();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        if (this.engine != null) {
            this.engine.onActivityPause();
        }
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.engine != null) {
            this.engine.onActivityStop();
        }
    }

    protected void safedk_MyTargetActivity_onDestroy_64dc8578c3d3f2000e48e85137f1c8c9() {
        super.onDestroy();
        if (this.engine != null) {
            this.engine.onActivityDestroy();
        }
    }
}
