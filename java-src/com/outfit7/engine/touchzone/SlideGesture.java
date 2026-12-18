package com.outfit7.engine.touchzone;

import java.util.LinkedList;

/* JADX INFO: loaded from: classes4.dex */
public class SlideGesture extends Gesture {
    public static final int DIR_DOWN = 4;
    public static final int DIR_LEFT = 1;
    public static final int DIR_NONE = 0;
    public static final int DIR_RIGHT = 2;
    public static final int DIR_UP = 3;
    private static final int TICKLE_DELTA_MILLIS = 200;
    private static final int XSLIDE = 20;
    private static final int YSLIDE = 20;
    private int currentDirection;
    private LinkedList<SlideGestureEvent> events;
    private long lastTickleMillis;
    protected SlideGestureListener listenerX;
    protected SlideGestureListener listenerY;
    private boolean onlyTriggerOnDirectionChange;
    private int previousDirection;
    protected SlideGestureTickleListener tickleListener;

    public SlideGesture(TouchZone tz) {
        this(tz, true);
    }

    public SlideGesture(TouchZone tz, boolean onlyTriggerOnDirectionChange) {
        super(tz);
        this.events = new LinkedList<>();
        this.onlyTriggerOnDirectionChange = true;
        this.onlyTriggerOnDirectionChange = onlyTriggerOnDirectionChange;
    }

    private void addEvent(SlideGestureEvent event) {
        if (this.tickleListener == null) {
            event.execute();
            return;
        }
        if (this.events.size() != 0) {
            SlideGestureEvent head = this.events.getFirst();
            if (!event.equals(head)) {
                if (!event.getSig().equals("")) {
                    this.events.clear();
                    this.lastTickleMillis = event.getEventTime();
                    this.tickleListener.tickle();
                    return;
                }
                return;
            }
            if (event.getEventTime() - head.getEventTime() > 400) {
                this.events.removeFirst();
            }
        }
        this.events.add(event);
        engageTimeout();
    }

    private void engageTimeout() {
        this.tz.postDelayed(new Runnable() { // from class: com.outfit7.engine.touchzone.SlideGesture.1
            @Override // java.lang.Runnable
            public void run() {
                long now = System.currentTimeMillis();
                SlideGesture.this.processQueue(now);
            }
        }, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processQueue(long tm) {
        if (this.events.size() != 0) {
            SlideGestureEvent event = this.events.getFirst();
            if (tm - event.getEventTime() >= 200) {
                this.events.clear();
                if (event.getEventTime() - this.lastTickleMillis > 200) {
                    event.execute();
                }
            }
        }
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void processEvent(int pid, int action, int x, int y) {
        if (this.nEvents[pid] == 0) {
            this.sx[pid] = x;
            this.sy[pid] = y;
        }
        if (action != 1) {
            int dx = x - this.sx[pid];
            int dy = y - this.sy[pid];
            if (Math.abs(dx) > Math.abs(dy)) {
                if (dx > 20) {
                    this.currentDirection = 2;
                    if (triggerEvent(2)) {
                        addEvent(new SlideGestureEvent("x+1") { // from class: com.outfit7.engine.touchzone.SlideGesture.2
                            @Override // com.outfit7.engine.touchzone.SlideGestureEvent
                            public void execute() {
                                if (SlideGesture.this.listenerX != null) {
                                    SlideGesture.this.listenerX.slide(1);
                                }
                            }
                        });
                        this.tz.cancelEvent(pid);
                        this.sx[pid] = x;
                        this.sy[pid] = y;
                    }
                } else if (dx < -20) {
                    this.currentDirection = 1;
                    if (triggerEvent(1)) {
                        addEvent(new SlideGestureEvent("x-1") { // from class: com.outfit7.engine.touchzone.SlideGesture.3
                            @Override // com.outfit7.engine.touchzone.SlideGestureEvent
                            public void execute() {
                                if (SlideGesture.this.listenerX != null) {
                                    SlideGesture.this.listenerX.slide(-1);
                                }
                            }
                        });
                        this.tz.cancelEvent(pid);
                        this.sx[pid] = x;
                        this.sy[pid] = y;
                    }
                }
            } else if (dy > 20) {
                this.currentDirection = 3;
                if (triggerEvent(3)) {
                    addEvent(new SlideGestureEvent("y+1") { // from class: com.outfit7.engine.touchzone.SlideGesture.4
                        @Override // com.outfit7.engine.touchzone.SlideGestureEvent
                        public void execute() {
                            if (SlideGesture.this.listenerY != null) {
                                SlideGesture.this.listenerY.slide(1);
                            }
                        }
                    });
                    this.tz.cancelEvent(pid);
                    this.sx[pid] = x;
                    this.sy[pid] = y;
                }
            } else if (dy < -20) {
                this.currentDirection = 4;
                if (triggerEvent(4)) {
                    addEvent(new SlideGestureEvent("y-1") { // from class: com.outfit7.engine.touchzone.SlideGesture.5
                        @Override // com.outfit7.engine.touchzone.SlideGestureEvent
                        public void execute() {
                            if (SlideGesture.this.listenerY != null) {
                                SlideGesture.this.listenerY.slide(-1);
                            }
                        }
                    });
                    this.tz.cancelEvent(pid);
                    this.sx[pid] = x;
                    this.sy[pid] = y;
                }
            }
        } else {
            this.currentDirection = 0;
            addEvent(new SlideGestureEvent("") { // from class: com.outfit7.engine.touchzone.SlideGesture.6
                @Override // com.outfit7.engine.touchzone.SlideGestureEvent
                public void execute() {
                    if (SlideGesture.this.listenerX != null) {
                        SlideGesture.this.listenerX.slide(0);
                    }
                    if (SlideGesture.this.listenerX != SlideGesture.this.listenerY && SlideGesture.this.listenerY != null) {
                        SlideGesture.this.listenerY.slide(0);
                    }
                }
            });
        }
        super.processEvent(pid, action, x, y);
        this.previousDirection = this.currentDirection;
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void startDispatching(int pid) {
        super.startDispatching(pid);
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void cancelEvent(int pid, int action, int x, int y) {
        super.cancelEvent(pid, action, x, y);
        resetState();
        if (this.listenerX != null) {
            this.listenerX.slide(0);
        }
        if (this.listenerX != this.listenerY && this.listenerY != null) {
            this.listenerY.slide(0);
        }
    }

    @Override // com.outfit7.engine.touchzone.Gesture
    protected void cancelEvent(int pid) {
        super.cancelEvent(pid);
    }

    private void resetState() {
        if (this.listenerX != null) {
            this.listenerX.slide(0);
        }
        if (this.listenerX != this.listenerY && this.listenerY != null) {
            this.listenerY.slide(0);
        }
        this.previousDirection = 0;
        this.currentDirection = 0;
    }

    private boolean triggerEvent(int direction) {
        return (this.onlyTriggerOnDirectionChange && direction == this.previousDirection) ? false : true;
    }

    public SlideGesture setListenerX(SlideGestureListener listener) {
        this.listenerX = listener;
        return this;
    }

    public SlideGesture setListenerY(SlideGestureListener listener) {
        this.listenerY = listener;
        return this;
    }

    public SlideGesture setTickleListener(SlideGestureTickleListener listener) {
        this.tickleListener = listener;
        return this;
    }

    public boolean isOnlyTriggerOnDirectionChange() {
        return this.onlyTriggerOnDirectionChange;
    }

    public void setOnlyTriggerOnDirectionChange(boolean onlyTriggerOnDirectionChange) {
        this.onlyTriggerOnDirectionChange = onlyTriggerOnDirectionChange;
    }

    public int getPreviousDirection() {
        return this.previousDirection;
    }

    public int getCurrentDirection() {
        return this.currentDirection;
    }
}
