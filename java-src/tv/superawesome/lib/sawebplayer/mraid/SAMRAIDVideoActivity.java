package tv.superawesome.lib.sawebplayer.mraid;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.RelativeLayout;
import android.widget.VideoView;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import tv.superawesome.lib.sautils.SAImageUtils;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes.dex */
public class SAMRAIDVideoActivity extends Activity {
    /* JADX WARN: Illegal instructions before constructor call */
    public SAMRAIDVideoActivity() {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDVideoActivity;-><init>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        this(startTimeStats);
        startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDVideoActivity;-><init>()V");
    }

    public static Bundle safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(Intent p0) {
        Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->getExtras()Landroid/os/Bundle;");
        return p0 == null ? (Bundle) DexBridge.generateEmptyObject("Landroid/os/Bundle;") : p0.getExtras();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent me) {
        DexBridge.isSDKEnabled("tv.superawesome");
        DetectTouchUtils.activityOnTouch(me);
        return super.dispatchTouchEvent(me);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDVideoActivity;->onCreate(Landroid/os/Bundle;)V");
        if (!DexBridge.isSDKEnabled("tv.superawesome")) {
            super.onCreate(savedInstanceState);
            finish();
        } else {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDVideoActivity;->onCreate(Landroid/os/Bundle;)V");
            safedk_SAMRAIDVideoActivity_onCreate_96ba25b46ed18aa4f2980c3f052fd388(savedInstanceState);
            startTimeStats.stopMeasure("Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDVideoActivity;->onCreate(Landroid/os/Bundle;)V");
        }
    }

    private SAMRAIDVideoActivity(StartTimeStats p1) {
        Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDVideoActivity;-><init>()V");
        if (DexBridge.startMeasureIfSDKEnabled("tv.superawesome|Ltv/superawesome/lib/sawebplayer/mraid/SAMRAIDVideoActivity;-><init>()V")) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:6:0x009c  */
    protected void safedk_SAMRAIDVideoActivity_onCreate_96ba25b46ed18aa4f2980c3f052fd388(Bundle p0) {
        super.onCreate(p0);
        Bundle bundle = safedk_Intent_getExtras_71b94737049c49fdd48f793f08b4a57f(getIntent());
        String link = bundle.getString("link_url");
        Log.d("SuperAwesome-X", link);
        VideoView videoView = new VideoView(this);
        videoView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        MediaController mediaController = new MediaController(this);
        mediaController.setAnchorView(videoView);
        Uri video = Uri.parse(link);
        videoView.setMediaController(mediaController);
        videoView.setVideoURI(video);
        videoView.start();
        float fp = SAUtils.getScaleFactor(this);
        ImageButton closeButton = new ImageButton(this);
        closeButton.setImageBitmap(SAImageUtils.createCloseButtonBitmap());
        closeButton.setBackgroundColor(0);
        closeButton.setPadding(0, 0, 0, 0);
        closeButton.setScaleType(ImageView.ScaleType.FIT_XY);
        RelativeLayout.LayoutParams buttonLayout = new RelativeLayout.LayoutParams((int) (30.0f * fp), (int) (30.0f * fp));
        buttonLayout.addRule(11);
        buttonLayout.addRule(10);
        closeButton.setLayoutParams(buttonLayout);
        closeButton.setOnClickListener(new View.OnClickListener() { // from class: tv.superawesome.lib.sawebplayer.mraid.SAMRAIDVideoActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                SAMRAIDVideoActivity.super.onBackPressed();
            }
        });
        RelativeLayout parent = new RelativeLayout(this);
        parent.setId(SAUtils.randomNumberBetween(1000000, 1500000));
        parent.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (videoView != null) {
            parent.addView(videoView);
            if (closeButton != null) {
                parent.addView(closeButton);
            }
        } else {
            parent.addView(closeButton);
        }
        setContentView(parent);
    }
}
