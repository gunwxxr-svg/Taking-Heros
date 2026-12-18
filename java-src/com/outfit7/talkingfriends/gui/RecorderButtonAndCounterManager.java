package com.outfit7.talkingfriends.gui;

import android.app.Activity;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.talkingfriends.R;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.talkingfriends.event.EventBus;
import com.outfit7.talkingfriends.event.EventListener;
import com.outfit7.util.Util;

/* JADX INFO: loaded from: classes3.dex */
public class RecorderButtonAndCounterManager implements EventListener {
    private final Context activity;
    private int counterSlideAnimationId;
    private final TextView counterText;
    private final ViewGroup counterView;
    private final ImageView recorderButton;
    private Drawable recorderDrawable1;
    private Drawable recorderDrawable2;
    private Drawable recorderStillDrawable;
    private int startAnimationAtFrameNumber;
    private int recorderUpdateN = 0;
    private int recorderTrayImageRID = R.drawable.record_tray;

    public static RecorderButtonAndCounterManager createInstance(Activity activity, EventBus eventBus, int recorderButtonId, int counterViewId, int counterTextId, int recordableStillDrawableId, int recorderDrawable1Id, int recorderDrawable2Id, int counterSlideAnimationId) {
        return new RecorderButtonAndCounterManager(activity, eventBus, recorderButtonId, counterViewId, counterTextId, recordableStillDrawableId, recorderDrawable1Id, recorderDrawable2Id, counterSlideAnimationId);
    }

    public RecorderButtonAndCounterManager(Activity activity, EventBus eventBus, int recorderButtonId, int counterViewId, int counterTextId, int recordableStillDrawableId, int recorderDrawable1Id, int recorderDrawable2Id, int counterSlideAnimationId) {
        this.counterSlideAnimationId = R.anim.recorder_counter_slide_down;
        this.startAnimationAtFrameNumber = 9;
        this.activity = activity;
        Preconditions.checkNotNull(activity);
        this.recorderButton = (ImageView) activity.findViewById(recorderButtonId);
        Preconditions.checkNotNull(this.recorderButton);
        this.counterView = (ViewGroup) activity.findViewById(counterViewId);
        Preconditions.checkNotNull(this.counterView);
        this.counterText = (TextView) activity.findViewById(counterTextId);
        Preconditions.checkNotNull(this.counterText);
        this.recorderStillDrawable = activity.getResources().getDrawable(recordableStillDrawableId);
        Preconditions.checkNotNull(this.recorderStillDrawable);
        this.recorderDrawable1 = activity.getResources().getDrawable(recorderDrawable1Id);
        Preconditions.checkNotNull(this.recorderDrawable1);
        this.recorderDrawable2 = activity.getResources().getDrawable(recorderDrawable2Id);
        Preconditions.checkNotNull(this.recorderDrawable2);
        this.counterSlideAnimationId = counterSlideAnimationId;
        eventBus.addListener(-100, this);
        if (TalkingFriendsApplication.isInDebugMode()) {
            this.startAnimationAtFrameNumber = 42;
        }
        Typeface extraBoldTypeface = Util.getFont(activity.getString(R.string.info_web_screen_extra_bold_typeface), activity.getAssets());
        if (extraBoldTypeface != null) {
            this.counterText.setTypeface(extraBoldTypeface);
        }
    }

    public void changeRecDrawables(int recordableStillDrawableId, int recorderDrawable1Id, int recorderDrawable2Id) {
        this.recorderButton.setImageResource(recordableStillDrawableId);
        this.recorderStillDrawable = this.activity.getResources().getDrawable(recordableStillDrawableId);
        Preconditions.checkNotNull(this.recorderStillDrawable);
        this.recorderDrawable1 = this.activity.getResources().getDrawable(recorderDrawable1Id);
        Preconditions.checkNotNull(this.recorderDrawable1);
        this.recorderDrawable2 = this.activity.getResources().getDrawable(recorderDrawable2Id);
        Preconditions.checkNotNull(this.recorderDrawable2);
    }

    @Override // com.outfit7.talkingfriends.event.EventListener
    public void onEvent(int eventId, Object eventData) {
        int frameN;
        boolean valid;
        Preconditions.checkArgument(eventId == -100, "Unknown eventId=%s", eventId);
        String msg = (String) eventData;
        try {
            frameN = Integer.parseInt(msg);
            valid = true;
        } catch (NumberFormatException e) {
            frameN = Integer.MAX_VALUE;
            valid = false;
        }
        if (!valid) {
            this.recorderUpdateN = 0;
            this.recorderButton.setImageDrawable(this.recorderStillDrawable);
            this.counterView.clearAnimation();
            this.counterView.setVisibility(8);
            this.counterText.setText((CharSequence) null);
            return;
        }
        this.recorderUpdateN++;
        boolean halfSec = this.recorderUpdateN % 5 == 0;
        if (halfSec) {
            Drawable d = this.recorderButton.getDrawable() == this.recorderDrawable2 ? this.recorderDrawable1 : this.recorderDrawable2;
            this.recorderButton.setImageDrawable(d);
        }
        if (frameN <= getStartAnimationAtFrameNumber() && this.counterView.getVisibility() != 0) {
            Animation anim = AnimationUtils.loadAnimation(this.activity, this.counterSlideAnimationId);
            anim.setAnimationListener(new Animation.AnimationListener() { // from class: com.outfit7.talkingfriends.gui.RecorderButtonAndCounterManager.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    RecorderButtonAndCounterManager.this.counterText.setVisibility(0);
                }
            });
            this.counterText.setVisibility(8);
            this.counterView.setAnimation(anim);
            this.counterView.setVisibility(0);
        }
        if (frameN < getStartAnimationAtFrameNumber()) {
            this.counterText.setText("" + (frameN + 1));
        }
    }

    public int getCounterSlideAnimationId() {
        return this.counterSlideAnimationId;
    }

    public void setCounterSlideAnimationId(int counterSlideAnimationId) {
        this.counterSlideAnimationId = counterSlideAnimationId;
    }

    public int getStartAnimationAtFrameNumber() {
        return this.startAnimationAtFrameNumber;
    }

    public void setStartAnimationAtFrameNumber(int startAnimationAtFrameNumber) {
        this.startAnimationAtFrameNumber = startAnimationAtFrameNumber;
    }

    public int getRecorderTrayImageRID() {
        return this.recorderTrayImageRID;
    }

    public void setRecorderTrayImageRID(int recorderTrayImageRID) {
        this.recorderTrayImageRID = recorderTrayImageRID;
        this.counterView.setBackgroundResource(recorderTrayImageRID);
    }
}
