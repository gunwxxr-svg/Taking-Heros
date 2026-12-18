package mf.org.w3c.dom.svg;

import mf.org.w3c.dom.DOMException;
import mf.org.w3c.dom.events.EventTarget;
import mf.org.w3c.dom.smil.ElementTimeControl;

/* JADX INFO: loaded from: classes2.dex */
public interface SVGAnimationElement extends SVGElement, SVGTests, SVGExternalResourcesRequired, ElementTimeControl, EventTarget {
    float getCurrentTime();

    float getSimpleDuration() throws DOMException;

    float getStartTime();

    SVGElement getTargetElement();
}
