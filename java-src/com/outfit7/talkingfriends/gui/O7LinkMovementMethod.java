package com.outfit7.talkingfriends.gui;

import android.net.Uri;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.widget.TextView;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.talkingfriends.TalkingFriendsApplication;

/* JADX INFO: loaded from: classes2.dex */
public class O7LinkMovementMethod extends LinkMovementMethod {
    private static O7LinkMovementMethod sInstance;

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        int action = event.getAction();
        if (action == 1 || action == 0) {
            int x = (int) event.getX();
            int y = (int) event.getY();
            int x2 = x - widget.getTotalPaddingLeft();
            int y2 = y - widget.getTotalPaddingTop();
            int x3 = x2 + widget.getScrollX();
            int y3 = y2 + widget.getScrollY();
            Layout layout = widget.getLayout();
            int line = layout.getLineForVertical(y3);
            int off = layout.getOffsetForHorizontal(line, x3);
            URLSpan[] link = (URLSpan[]) buffer.getSpans(off, off, URLSpan.class);
            if (link.length != 0) {
                if (action == 1) {
                    String url = link[0].getURL();
                    if (url.equals("http://outfit7.com/")) {
                        url = "http://outfit7.com/copyright";
                    }
                    ActionUtils.openByUri(TalkingFriendsApplication.getMainActivity(), Uri.parse(url.replace("http://outfit7.com/", "o7talkingapp://info/")));
                    return true;
                }
                if (action != 0) {
                    return true;
                }
                Selection.setSelection(buffer, buffer.getSpanStart(link[0]), buffer.getSpanEnd(link[0]));
                return true;
            }
            Selection.removeSelection(buffer);
        }
        return super.onTouchEvent(widget, buffer, event);
    }

    public static MovementMethod getInstance() {
        if (sInstance == null) {
            sInstance = new O7LinkMovementMethod();
        }
        return sInstance;
    }
}
