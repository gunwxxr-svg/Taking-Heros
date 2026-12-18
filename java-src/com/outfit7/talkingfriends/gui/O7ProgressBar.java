package com.outfit7.talkingfriends.gui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.outfit7.talkingfriends.R;

/* JADX INFO: loaded from: classes4.dex */
public class O7ProgressBar extends LinearLayout {
    private static final int START_AT_THE_MIDDLE_CONST_FALSE = 1;
    private static final int START_AT_THE_MIDDLE_CONST_TRUE = 2;
    private ProgressBar indeterminateProgressBar;
    private long lastUpdateTime;
    private double percentage;
    private Bitmap progressBarBitmap;
    private ImageView progressBarImage;
    private Bitmap progressBarMaskBitmap;
    private Bitmap progressBarTopLayerBitmap;
    private TextView progressText;
    private int rIdProgressBar;
    private int rIdProgressBarMask;
    private int rIdProgressBarTopLayer;
    private Resources resources;
    private boolean startAtTheMiddle;
    private int updateEveryMs;

    public O7ProgressBar(Context context) {
        super(context);
        this.percentage = 0.0d;
        this.startAtTheMiddle = false;
        this.updateEveryMs = -1;
    }

    public O7ProgressBar(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.percentage = 0.0d;
        this.startAtTheMiddle = false;
        this.updateEveryMs = -1;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.progressText = (TextView) findViewById(R.id.o7ProgressBarText);
        this.progressBarImage = (ImageView) findViewById(R.id.o7ProgressBarImage);
        this.indeterminateProgressBar = (ProgressBar) findViewById(R.id.o7ProgressBarIndeterminateProgressBar);
        if (isInEditMode()) {
            setPercentage(50.0d);
        }
    }

    public void init(Resources resources, int rIdProgressBarTopLayer, int rIdProgressBar, int rIdProgressBarMask) {
        this.resources = resources;
        this.rIdProgressBarTopLayer = rIdProgressBarTopLayer;
        this.rIdProgressBar = rIdProgressBar;
        this.rIdProgressBarMask = rIdProgressBarMask;
        showProgressBar();
        updateProgress();
    }

    public void updateProgress() {
        if (this.progressBarTopLayerBitmap == null) {
            this.progressBarTopLayerBitmap = BitmapFactory.decodeResource(this.resources, this.rIdProgressBarTopLayer);
            if (this.progressBarTopLayerBitmap == null) {
                return;
            }
        }
        if (this.progressBarBitmap == null) {
            this.progressBarBitmap = BitmapFactory.decodeResource(this.resources, this.rIdProgressBar);
            if (this.progressBarBitmap == null) {
                return;
            }
        }
        if (this.progressBarMaskBitmap == null) {
            this.progressBarMaskBitmap = BitmapFactory.decodeResource(this.resources, this.rIdProgressBarMask);
            if (this.progressBarMaskBitmap == null) {
                return;
            }
        }
        Bitmap mainBitmap = Bitmap.createBitmap(this.progressBarTopLayerBitmap.getWidth(), this.progressBarTopLayerBitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(mainBitmap);
        canvas.drawBitmap(this.progressBarBitmap, (float) (((double) (this.progressBarBitmap.getWidth() - canvas.getWidth())) * ((this.percentage / 100.0d) - 1.0d)), 0.0f, (Paint) null);
        Paint paint = new Paint(1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        canvas.drawBitmap(this.progressBarMaskBitmap, 0.0f, 0.0f, paint);
        canvas.drawBitmap(this.progressBarTopLayerBitmap, 0.0f, 0.0f, (Paint) null);
        this.progressBarImage.setImageBitmap(mainBitmap);
    }

    public void showView() {
        updateProgress();
        setVisibility(0);
    }

    public void hideView() {
        setVisibility(8);
        this.progressBarImage.setImageDrawable(null);
        this.progressBarTopLayerBitmap = null;
        this.progressBarBitmap = null;
        this.progressBarMaskBitmap = null;
    }

    public void showProgressBar() {
        this.progressBarImage.setVisibility(0);
        this.indeterminateProgressBar.setVisibility(8);
    }

    public void showIndeterminateProgressBar() {
        this.progressBarImage.setVisibility(8);
        this.indeterminateProgressBar.setVisibility(0);
    }

    public void setProgressText(String text) {
        this.progressText.setText(text);
    }

    public void setProgressText(int rID) {
        this.progressText.setText(rID);
    }

    public void setProgressTextSizeInDp(int dp) {
        this.progressText.setTextSize(1, dp);
    }

    public void setPercentage(double percents) {
        if (this.percentage != percents) {
            long time = System.currentTimeMillis();
            if (time - this.lastUpdateTime >= this.updateEveryMs) {
                this.lastUpdateTime = time;
                this.percentage = percents;
                updateProgress();
            }
        }
    }

    public double getPercentage() {
        return this.percentage;
    }

    public int getUpdateEveryMs() {
        return this.updateEveryMs;
    }

    public void setUpdateEveryMs(int updateEveryMs) {
        this.updateEveryMs = updateEveryMs;
    }

    public TextView getProgressText() {
        return this.progressText;
    }
}
