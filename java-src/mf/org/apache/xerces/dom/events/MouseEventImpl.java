package mf.org.apache.xerces.dom.events;

import mf.org.w3c.dom.events.EventTarget;
import mf.org.w3c.dom.events.MouseEvent;
import mf.org.w3c.dom.views.AbstractView;

/* JADX INFO: loaded from: classes3.dex */
public class MouseEventImpl extends UIEventImpl implements MouseEvent {
    private boolean fAltKey;
    private short fButton;
    private int fClientX;
    private int fClientY;
    private boolean fCtrlKey;
    private boolean fMetaKey;
    private EventTarget fRelatedTarget;
    private int fScreenX;
    private int fScreenY;
    private boolean fShiftKey;

    @Override // mf.org.w3c.dom.events.MouseEvent
    public int getScreenX() {
        return this.fScreenX;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public int getScreenY() {
        return this.fScreenY;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public int getClientX() {
        return this.fClientX;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public int getClientY() {
        return this.fClientY;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public boolean getCtrlKey() {
        return this.fCtrlKey;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public boolean getAltKey() {
        return this.fAltKey;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public boolean getShiftKey() {
        return this.fShiftKey;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public boolean getMetaKey() {
        return this.fMetaKey;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public short getButton() {
        return this.fButton;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public EventTarget getRelatedTarget() {
        return this.fRelatedTarget;
    }

    @Override // mf.org.w3c.dom.events.MouseEvent
    public void initMouseEvent(String typeArg, boolean canBubbleArg, boolean cancelableArg, AbstractView viewArg, int detailArg, int screenXArg, int screenYArg, int clientXArg, int clientYArg, boolean ctrlKeyArg, boolean altKeyArg, boolean shiftKeyArg, boolean metaKeyArg, short buttonArg, EventTarget relatedTargetArg) {
        this.fScreenX = screenXArg;
        this.fScreenY = screenYArg;
        this.fClientX = clientXArg;
        this.fClientY = clientYArg;
        this.fCtrlKey = ctrlKeyArg;
        this.fAltKey = altKeyArg;
        this.fShiftKey = shiftKeyArg;
        this.fMetaKey = metaKeyArg;
        this.fButton = buttonArg;
        this.fRelatedTarget = relatedTargetArg;
        super.initUIEvent(typeArg, canBubbleArg, cancelableArg, viewArg, detailArg);
    }
}
