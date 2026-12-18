package mf.org.apache.xerces.impl.xs;

import com.safedk.android.internal.special.SpecialsBridge;
import java.util.Hashtable;
import java.util.Vector;
import mf.org.apache.xerces.xni.QName;
import mf.org.apache.xerces.xs.XSObjectList;
import mf.org.apache.xerces.xs.XSSimpleTypeDefinition;
import mf.org.apache.xerces.xs.XSTypeDefinition;

/* JADX INFO: loaded from: classes3.dex */
public class SubstitutionGroupHandler {
    private static final XSElementDecl[] EMPTY_GROUP = new XSElementDecl[0];
    private static final OneSubGroup[] EMPTY_VECTOR = new OneSubGroup[0];
    private final XSElementDeclHelper fXSElementDeclHelper;
    Hashtable fSubGroupsB = new Hashtable();
    Hashtable fSubGroups = new Hashtable();

    public SubstitutionGroupHandler(XSElementDeclHelper elementDeclHelper) {
        this.fXSElementDeclHelper = elementDeclHelper;
    }

    public XSElementDecl getMatchingElemDecl(QName element, XSElementDecl exemplar) {
        XSElementDecl eDecl;
        if (element.localpart != exemplar.fName || element.uri != exemplar.fTargetNamespace) {
            if (exemplar.fScope == 1 && (exemplar.fBlock & 4) == 0 && (eDecl = this.fXSElementDeclHelper.getGlobalElementDecl(element)) != null && substitutionGroupOK(eDecl, exemplar, exemplar.fBlock)) {
                return eDecl;
            }
            return null;
        }
        return exemplar;
    }

    protected boolean substitutionGroupOK(XSElementDecl element, XSElementDecl exemplar, short blockingConstraint) {
        if (element == exemplar) {
            return true;
        }
        if ((blockingConstraint & 4) != 0) {
            return false;
        }
        XSElementDecl subGroup = element.fSubGroup;
        while (subGroup != null && subGroup != exemplar) {
            subGroup = subGroup.fSubGroup;
        }
        if (subGroup != null) {
            return typeDerivationOK(element.fType, exemplar.fType, blockingConstraint);
        }
        return false;
    }

    private boolean typeDerivationOK(XSTypeDefinition derived, XSTypeDefinition base, short blockingConstraint) {
        short devMethod = 0;
        short blockConstraint = blockingConstraint;
        XSTypeDefinition type = derived;
        while (type != base && type != SchemaGrammar.fAnyType) {
            if (type.getTypeCategory() == 15) {
                devMethod = (short) (((XSComplexTypeDecl) type).fDerivedBy | devMethod);
            } else {
                devMethod = (short) (devMethod | 2);
            }
            type = type.getBaseType();
            if (type == null) {
                type = SchemaGrammar.fAnyType;
            }
            if (type.getTypeCategory() == 15) {
                blockConstraint = (short) (((XSComplexTypeDecl) type).fBlock | blockConstraint);
            }
        }
        if (type == base) {
            return (devMethod & blockConstraint) == 0;
        }
        if (base.getTypeCategory() == 16) {
            XSSimpleTypeDefinition st = (XSSimpleTypeDefinition) base;
            if (st.getVariety() == 3) {
                XSObjectList memberTypes = st.getMemberTypes();
                int length = memberTypes.getLength();
                for (int i = 0; i < length; i++) {
                    if (typeDerivationOK(derived, (XSTypeDefinition) memberTypes.item(i), blockingConstraint)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean inSubstitutionGroup(XSElementDecl element, XSElementDecl exemplar) {
        return substitutionGroupOK(element, exemplar, exemplar.fBlock);
    }

    public void reset() {
        this.fSubGroupsB.clear();
        this.fSubGroups.clear();
    }

    public void addSubstitutionGroup(XSElementDecl[] elements) {
        for (int i = elements.length - 1; i >= 0; i--) {
            XSElementDecl element = elements[i];
            XSElementDecl subHead = element.fSubGroup;
            Vector subGroup = (Vector) SpecialsBridge.hashtableGet(this.fSubGroupsB, subHead);
            if (subGroup == null) {
                subGroup = new Vector();
                SpecialsBridge.hashtablePut(this.fSubGroupsB, subHead, subGroup);
            }
            subGroup.addElement(element);
        }
    }

    public XSElementDecl[] getSubstitutionGroup(XSElementDecl element) {
        int rlen;
        Object subGroup = SpecialsBridge.hashtableGet(this.fSubGroups, element);
        if (subGroup != null) {
            return (XSElementDecl[]) subGroup;
        }
        if ((element.fBlock & 4) != 0) {
            SpecialsBridge.hashtablePut(this.fSubGroups, element, EMPTY_GROUP);
            return EMPTY_GROUP;
        }
        OneSubGroup[] groupB = getSubGroupB(element, new OneSubGroup());
        int len = groupB.length;
        XSElementDecl[] ret = new XSElementDecl[len];
        int i = 0;
        int rlen2 = 0;
        while (i < len) {
            if ((element.fBlock & groupB[i].dMethod) == 0) {
                rlen = rlen2 + 1;
                ret[rlen2] = groupB[i].sub;
            } else {
                rlen = rlen2;
            }
            i++;
            rlen2 = rlen;
        }
        if (rlen2 < len) {
            XSElementDecl[] ret1 = new XSElementDecl[rlen2];
            System.arraycopy(ret, 0, ret1, 0, rlen2);
            ret = ret1;
        }
        SpecialsBridge.hashtablePut(this.fSubGroups, element, ret);
        return ret;
    }

    private OneSubGroup[] getSubGroupB(XSElementDecl element, OneSubGroup methods) {
        Object subGroup = SpecialsBridge.hashtableGet(this.fSubGroupsB, element);
        if (subGroup == null) {
            SpecialsBridge.hashtablePut(this.fSubGroupsB, element, EMPTY_VECTOR);
            return EMPTY_VECTOR;
        }
        if (subGroup instanceof OneSubGroup[]) {
            return (OneSubGroup[]) subGroup;
        }
        Vector group = (Vector) subGroup;
        Vector newGroup = new Vector();
        for (int i = group.size() - 1; i >= 0; i--) {
            XSElementDecl sub = (XSElementDecl) group.elementAt(i);
            if (getDBMethods(sub.fType, element.fType, methods)) {
                short dMethod = methods.dMethod;
                short bMethod = methods.bMethod;
                newGroup.addElement(new OneSubGroup(sub, methods.dMethod, methods.bMethod));
                OneSubGroup[] group1 = getSubGroupB(sub, methods);
                for (int j = group1.length - 1; j >= 0; j--) {
                    short dSubMethod = (short) (group1[j].dMethod | dMethod);
                    short bSubMethod = (short) (group1[j].bMethod | bMethod);
                    if ((dSubMethod & bSubMethod) == 0) {
                        newGroup.addElement(new OneSubGroup(group1[j].sub, dSubMethod, bSubMethod));
                    }
                }
            }
        }
        OneSubGroup[] ret = new OneSubGroup[newGroup.size()];
        for (int i2 = newGroup.size() - 1; i2 >= 0; i2--) {
            ret[i2] = (OneSubGroup) newGroup.elementAt(i2);
        }
        SpecialsBridge.hashtablePut(this.fSubGroupsB, element, ret);
        return ret;
    }

    private boolean getDBMethods(XSTypeDefinition typed, XSTypeDefinition typeb, OneSubGroup methods) {
        short dMethod = 0;
        short bMethod = 0;
        while (typed != typeb && typed != SchemaGrammar.fAnyType) {
            if (typed.getTypeCategory() == 15) {
                dMethod = (short) (((XSComplexTypeDecl) typed).fDerivedBy | dMethod);
            } else {
                dMethod = (short) (dMethod | 2);
            }
            typed = typed.getBaseType();
            if (typed == null) {
                typed = SchemaGrammar.fAnyType;
            }
            if (typed.getTypeCategory() == 15) {
                bMethod = (short) (((XSComplexTypeDecl) typed).fBlock | bMethod);
            }
        }
        if (typed != typeb || (dMethod & bMethod) != 0) {
            return false;
        }
        methods.dMethod = dMethod;
        methods.bMethod = bMethod;
        return true;
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class OneSubGroup {
        short bMethod;
        short dMethod;
        XSElementDecl sub;

        OneSubGroup() {
        }

        OneSubGroup(XSElementDecl sub, short dMethod, short bMethod) {
            this.sub = sub;
            this.dMethod = dMethod;
            this.bMethod = bMethod;
        }
    }
}
