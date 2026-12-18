package tv.superawesome.lib.saevents;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SAViewableModule {
    private static final int DELAY = 1000;
    private static final short MAX_DISPLAY_TICKS = 1;
    private static final short MAX_VIDEO_TICKS = 2;
    private short ticks = 0;
    private short check_tick = 0;
    private Handler handler = null;
    private Runnable runnable = null;

    /* JADX INFO: loaded from: classes2.dex */
    public interface Listener {
        void saDidFindViewOnScreen(boolean z);
    }

    static /* synthetic */ short access$008(SAViewableModule x0) {
        short s = x0.ticks;
        x0.ticks = (short) (s + 1);
        return s;
    }

    static /* synthetic */ short access$108(SAViewableModule x0) {
        short s = x0.check_tick;
        x0.check_tick = (short) (s + 1);
        return s;
    }

    public void checkViewableStatusForView(final ViewGroup child, final int maxTicks, final Listener listener) {
        if (child == null) {
            if (listener != null) {
                listener.saDidFindViewOnScreen(false);
            }
        } else {
            if (this.handler == null) {
                this.handler = new Handler();
            }
            this.runnable = new Runnable() { // from class: tv.superawesome.lib.saevents.SAViewableModule.1
                @Override // java.lang.Runnable
                public void run() {
                    Object parent;
                    if (SAViewableModule.this.ticks >= maxTicks) {
                        if (SAViewableModule.this.check_tick == maxTicks) {
                            if (listener != null) {
                                listener.saDidFindViewOnScreen(true);
                                return;
                            }
                            return;
                        } else {
                            if (listener != null) {
                                listener.saDidFindViewOnScreen(false);
                                return;
                            }
                            return;
                        }
                    }
                    SAViewableModule.access$008(SAViewableModule.this);
                    if (child != null && (parent = child.getParent()) != null && (parent instanceof View)) {
                        View parent2 = (View) parent;
                        int[] childPos = {0, 0};
                        Rect childRect = new Rect(0, 0, 0, 0);
                        try {
                            child.getLocationInWindow(childPos);
                            int childX = childPos[0];
                            int childY = childPos[1];
                            int childW = child.getWidth();
                            int childH = child.getHeight();
                            Rect childRect2 = new Rect(childX, childY, childW, childH);
                            childRect = childRect2;
                        } catch (Exception e) {
                        }
                        int[] parentPos = {0, 0};
                        Rect parentRect = new Rect(0, 0, 0, 0);
                        try {
                            parent2.getLocationInWindow(parentPos);
                            int parentX = parentPos[0];
                            int parentY = parentPos[1];
                            int parentW = parent2.getWidth();
                            int parentH = parent2.getHeight();
                            Rect parentRect2 = new Rect(parentX, parentY, parentW, parentH);
                            parentRect = parentRect2;
                        } catch (Exception e2) {
                        }
                        Activity context = (Activity) child.getContext();
                        Rect screenRect = new Rect(0, 0, 0, 0);
                        try {
                            SAUtils.SASize screenSize = SAUtils.getRealScreenSize(context, false);
                            int screenW = screenSize.width;
                            int screenH = screenSize.height;
                            Rect screenRect2 = new Rect(0, 0, screenW, screenH);
                            screenRect = screenRect2;
                        } catch (Exception e3) {
                        }
                        if (SAUtils.isTargetRectInFrameRect(childRect, parentRect) && SAUtils.isTargetRectInFrameRect(childRect, screenRect)) {
                            SAViewableModule.access$108(SAViewableModule.this);
                        }
                        Log.d("SuperAwesome", "Viewability count " + ((int) SAViewableModule.this.ticks) + "/" + maxTicks);
                        SAViewableModule.this.handler.postDelayed(SAViewableModule.this.runnable, 1000L);
                    }
                }
            };
            this.handler.postDelayed(this.runnable, 1000L);
        }
    }

    void checkViewableStatusForDisplay(ViewGroup layout, Listener listener) {
        checkViewableStatusForView(layout, 1, listener);
    }

    boolean isChildInRect(ViewGroup child) {
        try {
            Object parent = child.getParent();
            if (parent != null && (parent instanceof View)) {
                View parent2 = (View) parent;
                int[] childPos = {0, 0};
                Rect childRect = new Rect(0, 0, 0, 0);
                try {
                    child.getLocationInWindow(childPos);
                    int childX = childPos[0];
                    int childY = childPos[1];
                    int childW = child.getWidth();
                    int childH = child.getHeight();
                    Rect childRect2 = new Rect(childX, childY, childW, childH);
                    childRect = childRect2;
                } catch (Exception e) {
                }
                int[] parentPos = {0, 0};
                Rect parentRect = new Rect(0, 0, 0, 0);
                try {
                    parent2.getLocationInWindow(parentPos);
                    int parentX = parentPos[0];
                    int parentY = parentPos[1];
                    int parentW = parent2.getWidth();
                    int parentH = parent2.getHeight();
                    Rect parentRect2 = new Rect(parentX, parentY, parentW, parentH);
                    parentRect = parentRect2;
                } catch (Exception e2) {
                }
                Activity context = (Activity) child.getContext();
                Rect screenRect = new Rect(0, 0, 0, 0);
                try {
                    SAUtils.SASize screenSize = SAUtils.getRealScreenSize(context, false);
                    int screenW = screenSize.width;
                    int screenH = screenSize.height;
                    Rect screenRect2 = new Rect(0, 0, screenW, screenH);
                    screenRect = screenRect2;
                } catch (Exception e3) {
                }
                return SAUtils.isTargetRectInFrameRect(childRect, parentRect) && SAUtils.isTargetRectInFrameRect(childRect, screenRect);
            }
            return false;
        } catch (Exception e4) {
            Log.e("SuperAwesome", "Viewability error: " + e4.getMessage());
            return false;
        }
    }

    public void checkViewableStatusForVideo(ViewGroup layout, Listener listener) {
        checkViewableStatusForView(layout, 2, listener);
    }
}
