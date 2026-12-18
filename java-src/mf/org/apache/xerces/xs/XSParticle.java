package mf.org.apache.xerces.xs;

/* JADX INFO: loaded from: classes.dex */
public interface XSParticle extends XSObject {
    XSObjectList getAnnotations();

    int getMaxOccurs();

    boolean getMaxOccursUnbounded();

    int getMinOccurs();

    XSTerm getTerm();
}
