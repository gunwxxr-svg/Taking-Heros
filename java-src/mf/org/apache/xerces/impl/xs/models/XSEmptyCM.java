package mf.org.apache.xerces.impl.xs.models;

import java.util.Vector;
import mf.org.apache.xerces.impl.xs.SubstitutionGroupHandler;
import mf.org.apache.xerces.impl.xs.XMLSchemaException;
import mf.org.apache.xerces.xni.QName;

/* JADX INFO: loaded from: classes3.dex */
public class XSEmptyCM implements XSCMValidator {
    private static final Vector EMPTY = new Vector(0);
    private static final short STATE_START = 0;

    @Override // mf.org.apache.xerces.impl.xs.models.XSCMValidator
    public int[] startContentModel() {
        return new int[1];
    }

    @Override // mf.org.apache.xerces.impl.xs.models.XSCMValidator
    public Object oneTransition(QName elementName, int[] currentState, SubstitutionGroupHandler subGroupHandler) {
        if (currentState[0] < 0) {
            currentState[0] = -2;
        } else {
            currentState[0] = -1;
        }
        return null;
    }

    @Override // mf.org.apache.xerces.impl.xs.models.XSCMValidator
    public boolean endContentModel(int[] currentState) {
        int state = currentState[0];
        return state >= 0;
    }

    @Override // mf.org.apache.xerces.impl.xs.models.XSCMValidator
    public boolean checkUniqueParticleAttribution(SubstitutionGroupHandler subGroupHandler) throws XMLSchemaException {
        return false;
    }

    @Override // mf.org.apache.xerces.impl.xs.models.XSCMValidator
    public Vector whatCanGoHere(int[] state) {
        return EMPTY;
    }

    @Override // mf.org.apache.xerces.impl.xs.models.XSCMValidator
    public int[] occurenceInfo(int[] state) {
        return null;
    }

    @Override // mf.org.apache.xerces.impl.xs.models.XSCMValidator
    public String getTermName(int termId) {
        return null;
    }

    @Override // mf.org.apache.xerces.impl.xs.models.XSCMValidator
    public boolean isCompactedForUPA() {
        return false;
    }
}
