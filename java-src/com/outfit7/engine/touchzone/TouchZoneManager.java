package com.outfit7.engine.touchzone;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.ui.event.DefaultOnActionTouchListener;
import com.outfit7.gamelogic.StateManager;
import com.outfit7.talkingfriends.TalkingFriendsApplication;
import com.outfit7.util.Bounds;
import java.util.ArrayList;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class TouchZoneManager {
    private final StateManager stateManager;
    private DefaultTouchZoneListener tzListener;
    private final ViewGroup viewGroup;
    private final ArrayList<TouchZone> touchZones = new ArrayList<>();
    private final LinkedList<View> buttonViews = new LinkedList<>();
    private int debugBackgroundColor = -2130706433;

    public TouchZoneManager(StateManager stateManager, ViewGroup viewGroup) {
        Preconditions.checkNotNull(stateManager);
        Preconditions.checkNotNull(viewGroup);
        this.stateManager = stateManager;
        this.viewGroup = viewGroup;
        DefaultTouchZoneListener defaultTouchZoneListener = new DefaultTouchZoneListener(this.touchZones);
        this.tzListener = defaultTouchZoneListener;
        viewGroup.setOnTouchListener(defaultTouchZoneListener);
    }

    public void setUseMultiTouchButtons(boolean useMultiTouchButtons) {
        this.tzListener.setUseMultiTouchButtons(useMultiTouchButtons);
    }

    public void addTouchZone(TouchZone touchZone, Bounds bounds) {
        ViewGroup viewGroup = this.viewGroup;
        if (touchZone != null) {
            viewGroup.addView(touchZone);
        }
        this.touchZones.add(touchZone);
        touchZone.setGeom(bounds);
    }

    public void removeTouchZone(TouchZone touchZone) {
        this.viewGroup.removeView(touchZone);
        this.touchZones.remove(touchZone);
    }

    public void removeAllTouchZones() {
        for (TouchZone tz : this.touchZones) {
            removeTouchZone(tz);
        }
    }

    public void addClickZone(TouchZone touchZone, int clickAction) {
        addClickZone(touchZone, clickAction, -4);
    }

    public void addClickZone(TouchZone touchZone, final int clickAction, final int releaseAction) {
        ClickGesture clickGesture = new ClickGesture(touchZone);
        ClickGestureListener clickGestureListener = new ClickGestureListener() { // from class: com.outfit7.engine.touchzone.TouchZoneManager.1
            @Override // com.outfit7.engine.touchzone.ClickGestureListener
            public void click() {
                TouchZoneManager.this.stateManager.fireAction(clickAction);
            }

            @Override // com.outfit7.engine.touchzone.ClickGestureListener
            public void release() {
                if (releaseAction != -4) {
                    TouchZoneManager.this.stateManager.fireAction(releaseAction);
                }
            }
        };
        clickGesture.setListener(clickGestureListener);
        touchZone.newGesture(clickGesture);
    }

    public void addHorizontalOnlySlideZone(TouchZone touchZone, int leftAction, int rightAction) {
        addHorizontalAndVerticalSlideZone(touchZone, new int[]{leftAction, rightAction}, (int[]) null);
    }

    public void addHorizontalOnlySlideZone(TouchZone touchZone, int leftAction, int rightAction, boolean onlyTriggerOnDirectionChange) {
        addHorizontalAndVerticalSlideZone(touchZone, new int[]{leftAction, rightAction}, null, onlyTriggerOnDirectionChange);
    }

    public void addVerticalOnlySlideZone(TouchZone touchZone, int upAction, int downAction) {
        addHorizontalAndVerticalSlideZone(touchZone, (int[]) null, new int[]{upAction, downAction});
    }

    public void addVerticalOnlySlideZone(TouchZone touchZone, int upAction, int downAction, boolean onlyTriggerOnDirectionChange) {
        addHorizontalAndVerticalSlideZone(touchZone, null, new int[]{upAction, downAction}, onlyTriggerOnDirectionChange);
    }

    public void addHorizontalAndVerticalSlideZone(TouchZone touchZone, int allAction) {
        addHorizontalAndVerticalSlideZone(touchZone, new int[]{allAction, allAction}, new int[]{allAction, allAction}, true);
    }

    public void addHorizontalAndVerticalSlideZone(TouchZone touchZone, int allAction, boolean onlyTriggerOnDirectionChange) {
        addHorizontalAndVerticalSlideZone(touchZone, new int[]{allAction, allAction}, new int[]{allAction, allAction}, onlyTriggerOnDirectionChange);
    }

    public void addHorizontalAndVerticalSlideZone(TouchZone touchZone, int leftAction, int rightAction, int upAction, int downAction) {
        addHorizontalAndVerticalSlideZone(touchZone, new int[]{leftAction, rightAction}, new int[]{upAction, downAction}, true);
    }

    public void addHorizontalAndVerticalSlideZone(TouchZone touchZone, int leftAction, int rightAction, int upAction, int downAction, boolean onlyTriggerOnDirectionChange) {
        addHorizontalAndVerticalSlideZone(touchZone, new int[]{leftAction, rightAction}, new int[]{upAction, downAction}, onlyTriggerOnDirectionChange);
    }

    public void addHorizontalAndVerticalSlideZone(TouchZone touchZone, int[] horizontalAction, int[] verticalAction) {
        addHorizontalAndVerticalSlideZone(touchZone, horizontalAction, verticalAction, true);
    }

    public void addHorizontalAndVerticalSlideZone(TouchZone touchZone, final int[] horizontalAction, final int[] verticalAction, boolean onlyTriggerOnDirectionChange) {
        SlideGesture slideGesture = new SlideGesture(touchZone, onlyTriggerOnDirectionChange);
        if (horizontalAction != null && horizontalAction.length >= 2) {
            SlideGestureListener slideGestureListenerX = new SlideGestureListener() { // from class: com.outfit7.engine.touchzone.TouchZoneManager.2
                @Override // com.outfit7.engine.touchzone.SlideGestureListener
                public void slide(int direction) {
                    if (direction < 0) {
                        TouchZoneManager.this.stateManager.fireAction(horizontalAction[0]);
                    } else if (direction > 0) {
                        TouchZoneManager.this.stateManager.fireAction(horizontalAction[1]);
                    } else if (horizontalAction.length == 3) {
                        TouchZoneManager.this.stateManager.fireAction(horizontalAction[2]);
                    }
                }
            };
            slideGesture.setListenerX(slideGestureListenerX);
        }
        if (verticalAction != null && verticalAction.length >= 2) {
            SlideGestureListener slideGestureListenerY = new SlideGestureListener() { // from class: com.outfit7.engine.touchzone.TouchZoneManager.3
                @Override // com.outfit7.engine.touchzone.SlideGestureListener
                public void slide(int direction) {
                    if (direction < 0) {
                        TouchZoneManager.this.stateManager.fireAction(verticalAction[1]);
                    } else if (direction > 0) {
                        TouchZoneManager.this.stateManager.fireAction(verticalAction[0]);
                    } else if (verticalAction.length == 3) {
                        TouchZoneManager.this.stateManager.fireAction(verticalAction[2]);
                    }
                }
            };
            slideGesture.setListenerY(slideGestureListenerY);
        }
        touchZone.newGesture(slideGesture);
    }

    public void addTrackZone(TouchZone touchZone, TrackGestureListener listener) {
        TrackGesture trackGesture = new TrackGesture(touchZone);
        trackGesture.setListener(listener);
        touchZone.newGesture(trackGesture);
    }

    public void setTouchZonesVisible(boolean visible) {
        for (TouchZone tz : this.touchZones) {
            tz.setVisibility(visible ? 0 : 8);
        }
    }

    public void setDebugBackgroundToAllTouchZones() {
        for (TouchZone tz : this.touchZones) {
            if (TalkingFriendsApplication.isInDebugMode()) {
                tz.setBackgroundColor(this.debugBackgroundColor);
            } else {
                tz.setBackgroundColor(0);
            }
        }
    }

    public void addButtonZone(int viewId, int onPressAction) {
        addButtonZone(viewId, onPressAction, -4, -4);
    }

    public void addButtonZone(int viewId, int onPressAction, int onReleaseAction) {
        addButtonZone(viewId, onPressAction, onReleaseAction, -4);
    }

    public void addButtonZone(int viewId, final int onPressAction, final int onReleaseAction, final int onCancelAction) {
        ButtonOnActionTouchListener buttonListener = new ButtonOnActionTouchListener() { // from class: com.outfit7.engine.touchzone.TouchZoneManager.4
            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onPress(View v, MotionEvent event) {
                super.onPress(v, event);
                if (onPressAction != -4) {
                    TouchZoneManager.this.stateManager.fireAction(onPressAction);
                }
            }

            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onRelease(View v, MotionEvent event) {
                super.onRelease(v, event);
                if (onReleaseAction != -4) {
                    TouchZoneManager.this.stateManager.fireAction(onReleaseAction);
                }
            }

            @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
            public void onCancel(View v, MotionEvent event) {
                super.onCancel(v, event);
                if (onCancelAction != -4) {
                    TouchZoneManager.this.stateManager.fireAction(onCancelAction);
                } else if (onPressAction != -4) {
                    TouchZoneManager.this.stateManager.cancelAction(onPressAction);
                }
            }
        };
        addButtonZone(viewId, buttonListener);
    }

    public void addButtonZone(int viewId, DefaultOnActionTouchListener buttonListener) {
        View view = TalkingFriendsApplication.getMainActivity().findViewById(viewId);
        view.setOnTouchListener(buttonListener);
        this.buttonViews.add(view);
        this.tzListener.setButtons(new LinkedList(this.buttonViews));
    }

    public void removeButtonZone(int viewId) {
        View view = TalkingFriendsApplication.getMainActivity().findViewById(viewId);
        view.setOnTouchListener(null);
        this.buttonViews.remove(view);
        this.tzListener.setButtons(new LinkedList(this.buttonViews));
    }

    public void removeAllButtonZones() {
        for (View view : this.buttonViews) {
            removeButtonZone(view.getId());
        }
        this.tzListener.setButtons(new LinkedList(this.buttonViews));
    }

    public void setButtonsVisible(boolean visible) {
        for (View buttonView : this.buttonViews) {
            buttonView.setVisibility(visible ? 0 : 8);
        }
    }

    public void setDebugBackgroundToAllButtons() {
        for (View view : this.buttonViews) {
            if (TalkingFriendsApplication.isInDebugMode()) {
                view.setBackgroundColor(this.debugBackgroundColor);
            } else {
                view.setBackgroundColor(0);
            }
        }
    }

    public int getDebugBackgroundColor() {
        return this.debugBackgroundColor;
    }

    public void setDebugBackgroundColor(int debugBackgroundColor) {
        this.debugBackgroundColor = debugBackgroundColor;
    }

    public StateManager getStateManager() {
        return this.stateManager;
    }

    public ViewGroup getViewGroup() {
        return this.viewGroup;
    }

    public void layoutTouchZones() {
        for (TouchZone tz : this.touchZones) {
            tz.layout();
        }
    }
}
