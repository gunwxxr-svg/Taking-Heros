package com.outfit7.util;

import android.R;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.talkingfriends.MsgElt;
import com.outfit7.talkingfriends.gui.ImageScope;
import com.outfit7.talkingfriends.gui.PopupView;
import com.outfit7.talkingfriends.gui.view.recordermenu.RecorderMenuView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes4.dex */
public class NotifyMessage {
    public static final String TAG = NotifyMessage.class.getName();
    public Activity activity;
    private LinkedList<PopupView> bubbles;
    protected int customBackground;
    protected boolean dontRun;
    public long executeTime;
    public ImageScope imageScope;
    protected boolean isFree;
    public MessageQueue messageQueue;
    protected String pathToFirstFont;
    protected String pathToFont;
    protected String pathToSecondFont;
    public boolean queueOnStoppedQueue;
    protected boolean shouldHaveSmallerText;
    private int shown;
    protected boolean useCustomBackground;
    protected Lock msgLock = new ReentrantLock();
    protected Typeface typeface = null;
    protected List<MsgElt> elts = new ArrayList();

    /* JADX INFO: loaded from: classes.dex */
    public interface DisplayProvider {
        List<ViewGroup> getViewContainers();
    }

    static /* synthetic */ int access$104(NotifyMessage x0) {
        int i = x0.shown + 1;
        x0.shown = i;
        return i;
    }

    public NotifyMessage(Activity activity, boolean isFree) {
        this.isFree = isFree;
        this.activity = activity;
    }

    public NotifyMessage addMsg(MsgElt.MessageType messageType, int image, String text, Bitmap appIcon) {
        this.elts.add(new MsgElt(messageType, image, text, appIcon));
        return this;
    }

    public NotifyMessage addMsg(MsgElt.MessageType messageType, int image, String text) {
        this.elts.add(new MsgElt(messageType, image, text));
        return this;
    }

    public NotifyMessage addMsg(MsgElt.MessageType messageType, String text) {
        this.elts.add(new MsgElt(messageType, text));
        return this;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void createBubbles(final long now) {
        this.bubbles = new LinkedList<>();
        List<ViewGroup> vgs = new LinkedList<>();
        if (this.activity instanceof DisplayProvider) {
            Logger.debug("==1420==", "Using DisplayProvider");
            vgs.addAll(((DisplayProvider) this.activity).getViewContainers());
        } else {
            Logger.debug("==1420==", "Not using DisplayProvider");
            vgs.add((ViewGroup) this.activity.findViewById(R.id.content));
        }
        for (ViewGroup vg : vgs) {
            PopupView bubble = (PopupView) View.inflate(this.activity, com.outfit7.talkingfriends.R.layout.popup_notification, null);
            bubble.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.util.NotifyMessage.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v, MotionEvent event) {
                    NotifyMessage.this.removeBubble(true, now);
                    return true;
                }
            });
            ViewParent parent = bubble.getParent();
            if (parent != null) {
                ((ViewGroup) parent).removeView(bubble);
            }
            this.bubbles.add(bubble);
            for (MsgElt elt : this.elts) {
                if (elt.messageType == MsgElt.MessageType.REWARD_BUBBLE) {
                    bubble.setRewardAmount(elt.text);
                    if (elt.hasImage()) {
                        bubble.setRewardIcon(elt.image);
                    }
                    if (useCustomFont()) {
                        bubble.setCustomFont(this.pathToFont);
                    }
                    if (useCustomFonts()) {
                        bubble.setCustomFont(this.pathToFirstFont, this.pathToSecondFont);
                    }
                    if (useCustomTypeface()) {
                        bubble.setCustomTypeface(this.typeface);
                    }
                    if (this.useCustomBackground) {
                        bubble.setCustomBackground(this.customBackground);
                    }
                    if (this.isFree) {
                        bubble.showRewardView(true, elt.appIcon);
                    } else {
                        bubble.showRewardView(false, elt.appIcon);
                    }
                    if (this.shouldHaveSmallerText) {
                        bubble.setSmallerTextForUnlimited();
                    }
                }
            }
            vg.addView(bubble);
        }
    }

    public synchronized boolean exec() {
        boolean z = false;
        synchronized (this) {
            if (this.elts.size() != 0) {
                if (this.shown != 0) {
                    z = true;
                } else {
                    this.dontRun = false;
                    final long now = System.currentTimeMillis();
                    this.executeTime = now;
                    this.activity.runOnUiThread(new Runnable() { // from class: com.outfit7.util.NotifyMessage.2
                        @Override // java.lang.Runnable
                        public void run() {
                            NotifyMessage.this.msgLock.lock();
                            try {
                                if (!NotifyMessage.this.dontRun) {
                                    NotifyMessage.this.createBubbles(now);
                                    NotifyMessage.access$104(NotifyMessage.this);
                                    NotifyMessage.this.messageQueue.msgShown();
                                }
                            } finally {
                                NotifyMessage.this.msgLock.unlock();
                            }
                        }
                    });
                    this.bubbles.getLast().scheduleWhenVisible(new Runnable() { // from class: com.outfit7.util.NotifyMessage.3
                        @Override // java.lang.Runnable
                        public void run() {
                            NotifyMessage.this.removeBubble(true, now);
                        }
                    }, 10000L);
                    z = true;
                }
            }
        }
        return z;
    }

    public synchronized void removeBubble(boolean removeMsg, long tm) {
        if (tm == this.executeTime || tm == 0) {
            this.msgLock.lock();
            try {
                this.dontRun = true;
                this.msgLock.unlock();
                if (this.bubbles != null) {
                    for (PopupView bubble : this.bubbles) {
                        if (bubble.getParent() != null) {
                            ((ViewGroup) bubble.getParent()).removeView(bubble);
                        }
                    }
                    this.shown--;
                    this.messageQueue.msgHidden();
                    long now = System.currentTimeMillis();
                    if (removeMsg) {
                        this.messageQueue.removeMessage();
                    } else if (now - this.executeTime > RecorderMenuView.RINGTONE_BUTTON_MIN_PRESSED_MS) {
                        this.messageQueue.dropMessage();
                    }
                }
            } catch (Throwable th) {
                this.msgLock.unlock();
                throw th;
            }
        }
    }

    public void setCustomBackground(boolean useCustomBackground, int customBackground) {
        this.useCustomBackground = useCustomBackground;
        this.customBackground = customBackground;
    }

    public void setCustomFont(String pathToFont) {
        this.pathToFont = pathToFont;
    }

    public void setCustomFont(String pathToFirstFont, String pathToSecondFont) {
        this.pathToFirstFont = pathToFirstFont;
        this.pathToSecondFont = pathToSecondFont;
    }

    private boolean useCustomFont() {
        return this.pathToFont != null;
    }

    private boolean useCustomFonts() {
        return (this.pathToFirstFont == null || this.pathToSecondFont == null) ? false : true;
    }

    private boolean useCustomTypeface() {
        return this.typeface != null;
    }

    public void setCustomTypeface(Typeface typeface) {
        this.typeface = typeface;
    }

    public void shouldHaveSmallerText(boolean smallerText) {
        this.shouldHaveSmallerText = smallerText;
    }
}
