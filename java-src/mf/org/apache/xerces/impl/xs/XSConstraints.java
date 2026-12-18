package mf.org.apache.xerces.impl.xs;

import java.util.Collections;
import java.util.Comparator;
import java.util.Vector;
import mf.org.apache.xerces.impl.XMLErrorReporter;
import mf.org.apache.xerces.impl.dv.InvalidDatatypeValueException;
import mf.org.apache.xerces.impl.dv.ValidatedInfo;
import mf.org.apache.xerces.impl.dv.ValidationContext;
import mf.org.apache.xerces.impl.dv.XSSimpleType;
import mf.org.apache.xerces.impl.xs.models.CMBuilder;
import mf.org.apache.xerces.impl.xs.models.XSCMValidator;
import mf.org.apache.xerces.impl.xs.util.SimpleLocator;
import mf.org.apache.xerces.impl.xs.util.XSObjectListImpl;
import mf.org.apache.xerces.util.SymbolHash;
import mf.org.apache.xerces.xni.XMLLocator;
import mf.org.apache.xerces.xs.XSObjectList;
import mf.org.apache.xerces.xs.XSTypeDefinition;

/* JADX INFO: loaded from: classes2.dex */
public class XSConstraints {
    static final int OCCURRENCE_UNKNOWN = -2;
    static final XSSimpleType STRING_TYPE = (XSSimpleType) SchemaGrammar.SG_SchemaNS.getGlobalTypeDecl(SchemaSymbols.ATTVAL_STRING);
    private static XSParticleDecl fEmptyParticle = null;
    private static final Comparator ELEMENT_PARTICLE_COMPARATOR = new Comparator() { // from class: mf.org.apache.xerces.impl.xs.XSConstraints.1
        @Override // java.util.Comparator
        public int compare(Object o1, Object o2) {
            XSParticleDecl pDecl1 = (XSParticleDecl) o1;
            XSParticleDecl pDecl2 = (XSParticleDecl) o2;
            XSElementDecl decl1 = (XSElementDecl) pDecl1.fValue;
            XSElementDecl decl2 = (XSElementDecl) pDecl2.fValue;
            String namespace1 = decl1.getNamespace();
            String namespace2 = decl2.getNamespace();
            String name1 = decl1.getName();
            String name2 = decl2.getName();
            boolean sameNamespace = namespace1 == namespace2;
            int namespaceComparison = 0;
            if (!sameNamespace) {
                if (namespace1 != null) {
                    if (namespace2 != null) {
                        namespaceComparison = namespace1.compareTo(namespace2);
                    } else {
                        namespaceComparison = 1;
                    }
                } else {
                    namespaceComparison = -1;
                }
            }
            if (namespaceComparison != 0) {
                return namespaceComparison;
            }
            int namespaceComparison2 = name1.compareTo(name2);
            return namespaceComparison2;
        }
    };

    public static XSParticleDecl getEmptySequence() {
        if (fEmptyParticle == null) {
            XSModelGroupImpl group = new XSModelGroupImpl();
            group.fCompositor = (short) 102;
            group.fParticleCount = 0;
            group.fParticles = null;
            group.fAnnotations = XSObjectListImpl.EMPTY_LIST;
            XSParticleDecl particle = new XSParticleDecl();
            particle.fType = (short) 3;
            particle.fValue = group;
            particle.fAnnotations = XSObjectListImpl.EMPTY_LIST;
            fEmptyParticle = particle;
        }
        return fEmptyParticle;
    }

    public static boolean checkTypeDerivationOk(XSTypeDefinition derived, XSTypeDefinition base, short block) {
        if (derived == SchemaGrammar.fAnyType) {
            return derived == base;
        }
        if (derived == SchemaGrammar.fAnySimpleType) {
            return base == SchemaGrammar.fAnyType || base == SchemaGrammar.fAnySimpleType;
        }
        if (derived.getTypeCategory() == 16) {
            if (base.getTypeCategory() == 15) {
                if (base != SchemaGrammar.fAnyType) {
                    return false;
                }
                base = SchemaGrammar.fAnySimpleType;
            }
            return checkSimpleDerivation((XSSimpleType) derived, (XSSimpleType) base, block);
        }
        return checkComplexDerivation((XSComplexTypeDecl) derived, base, block);
    }

    public static boolean checkSimpleDerivationOk(XSSimpleType derived, XSTypeDefinition base, short block) {
        if (derived == SchemaGrammar.fAnySimpleType) {
            return base == SchemaGrammar.fAnyType || base == SchemaGrammar.fAnySimpleType;
        }
        if (base.getTypeCategory() == 15) {
            if (base != SchemaGrammar.fAnyType) {
                return false;
            }
            base = SchemaGrammar.fAnySimpleType;
        }
        return checkSimpleDerivation(derived, (XSSimpleType) base, block);
    }

    public static boolean checkComplexDerivationOk(XSComplexTypeDecl derived, XSTypeDefinition base, short block) {
        if (derived == SchemaGrammar.fAnyType) {
            return derived == base;
        }
        return checkComplexDerivation(derived, base, block);
    }

    private static boolean checkSimpleDerivation(XSSimpleType derived, XSSimpleType base, short block) {
        if (derived == base) {
            return true;
        }
        if ((block & 2) != 0 || (derived.getBaseType().getFinal() & 2) != 0) {
            return false;
        }
        XSSimpleType directBase = (XSSimpleType) derived.getBaseType();
        if (directBase == base) {
            return true;
        }
        if (directBase != SchemaGrammar.fAnySimpleType && checkSimpleDerivation(directBase, base, block)) {
            return true;
        }
        if ((derived.getVariety() == 2 || derived.getVariety() == 3) && base == SchemaGrammar.fAnySimpleType) {
            return true;
        }
        if (base.getVariety() == 3) {
            XSObjectList subUnionMemberDV = base.getMemberTypes();
            int subUnionSize = subUnionMemberDV.getLength();
            for (int i = 0; i < subUnionSize; i++) {
                if (checkSimpleDerivation(derived, (XSSimpleType) subUnionMemberDV.item(i), block)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean checkComplexDerivation(XSComplexTypeDecl derived, XSTypeDefinition base, short block) {
        if (derived == base) {
            return true;
        }
        if ((derived.fDerivedBy & block) != 0) {
            return false;
        }
        XSTypeDefinition directBase = derived.fBaseType;
        if (directBase == base) {
            return true;
        }
        if (directBase == SchemaGrammar.fAnyType || directBase == SchemaGrammar.fAnySimpleType) {
            return false;
        }
        if (directBase.getTypeCategory() == 15) {
            return checkComplexDerivation((XSComplexTypeDecl) directBase, base, block);
        }
        if (directBase.getTypeCategory() != 16) {
            return false;
        }
        if (base.getTypeCategory() == 15) {
            if (base != SchemaGrammar.fAnyType) {
                return false;
            }
            base = SchemaGrammar.fAnySimpleType;
        }
        return checkSimpleDerivation((XSSimpleType) directBase, (XSSimpleType) base, block);
    }

    public static Object ElementDefaultValidImmediate(XSTypeDefinition type, String value, ValidationContext context, ValidatedInfo vinfo) {
        XSSimpleType dv = null;
        if (type.getTypeCategory() == 16) {
            dv = (XSSimpleType) type;
        } else {
            XSComplexTypeDecl ctype = (XSComplexTypeDecl) type;
            if (ctype.fContentType == 1) {
                dv = ctype.fXSSimpleType;
            } else {
                if (ctype.fContentType != 3) {
                    return null;
                }
                if (!((XSParticleDecl) ctype.getParticle()).emptiable()) {
                    return null;
                }
            }
        }
        if (dv == null) {
            dv = STRING_TYPE;
        }
        try {
            Object actualValue = dv.validate(value, context, vinfo);
            if (vinfo != null) {
                Object actualValue2 = dv.validate(vinfo.stringValue(), context, vinfo);
                return actualValue2;
            }
            return actualValue;
        } catch (InvalidDatatypeValueException e) {
            return null;
        }
    }

    static void reportSchemaError(XMLErrorReporter errorReporter, SimpleLocator loc, String key, Object[] args) {
        if (loc != null) {
            errorReporter.reportError((XMLLocator) loc, XSMessageFormatter.SCHEMA_DOMAIN, key, args, (short) 1);
        } else {
            errorReporter.reportError(XSMessageFormatter.SCHEMA_DOMAIN, key, args, (short) 1);
        }
    }

    public static void fullSchemaChecking(XSGrammarBucket grammarBucket, SubstitutionGroupHandler SGHandler, CMBuilder cmBuilder, XMLErrorReporter errorReporter) {
        SchemaGrammar[] grammars = grammarBucket.getGrammars();
        for (int i = grammars.length - 1; i >= 0; i--) {
            SGHandler.addSubstitutionGroup(grammars[i].getSubstitutionGroups());
        }
        XSParticleDecl fakeDerived = new XSParticleDecl();
        XSParticleDecl fakeBase = new XSParticleDecl();
        fakeDerived.fType = (short) 3;
        fakeBase.fType = (short) 3;
        for (int g = grammars.length - 1; g >= 0; g--) {
            XSGroupDecl[] redefinedGroups = grammars[g].getRedefinedGroupDecls();
            SimpleLocator[] rgLocators = grammars[g].getRGLocators();
            int i2 = 0;
            while (i2 < redefinedGroups.length) {
                int i3 = i2 + 1;
                XSGroupDecl derivedGrp = redefinedGroups[i2];
                XSModelGroupImpl derivedMG = derivedGrp.fModelGroup;
                i2 = i3 + 1;
                XSGroupDecl baseGrp = redefinedGroups[i3];
                XSModelGroupImpl baseMG = baseGrp.fModelGroup;
                fakeDerived.fValue = derivedMG;
                fakeBase.fValue = baseMG;
                if (baseMG == null) {
                    if (derivedMG != null) {
                        reportSchemaError(errorReporter, rgLocators[(i2 / 2) - 1], "src-redefine.6.2.2", new Object[]{derivedGrp.fName, "rcase-Recurse.2"});
                    }
                } else if (derivedMG == null) {
                    if (!fakeBase.emptiable()) {
                        reportSchemaError(errorReporter, rgLocators[(i2 / 2) - 1], "src-redefine.6.2.2", new Object[]{derivedGrp.fName, "rcase-Recurse.2"});
                    }
                } else {
                    try {
                        particleValidRestriction(fakeDerived, SGHandler, fakeBase, SGHandler);
                    } catch (XMLSchemaException e) {
                        String key = e.getKey();
                        reportSchemaError(errorReporter, rgLocators[(i2 / 2) - 1], key, e.getArgs());
                        reportSchemaError(errorReporter, rgLocators[(i2 / 2) - 1], "src-redefine.6.2.2", new Object[]{derivedGrp.fName, key});
                    }
                }
            }
        }
        SymbolHash elemTable = new SymbolHash();
        for (int i4 = grammars.length - 1; i4 >= 0; i4--) {
            int keepType = 0;
            boolean fullChecked = grammars[i4].fFullChecked;
            XSComplexTypeDecl[] types = grammars[i4].getUncheckedComplexTypeDecls();
            SimpleLocator[] ctLocators = grammars[i4].getUncheckedCTLocators();
            for (int j = 0; j < types.length; j++) {
                if (!fullChecked && types[j].fParticle != null) {
                    elemTable.clear();
                    try {
                        checkElementDeclsConsistent(types[j], types[j].fParticle, elemTable, SGHandler);
                    } catch (XMLSchemaException e2) {
                        reportSchemaError(errorReporter, ctLocators[j], e2.getKey(), e2.getArgs());
                    }
                }
                if (types[j].fBaseType != null && types[j].fBaseType != SchemaGrammar.fAnyType && types[j].fDerivedBy == 2 && (types[j].fBaseType instanceof XSComplexTypeDecl)) {
                    XSParticleDecl derivedParticle = types[j].fParticle;
                    XSParticleDecl baseParticle = ((XSComplexTypeDecl) types[j].fBaseType).fParticle;
                    if (derivedParticle == null) {
                        if (baseParticle != null && !baseParticle.emptiable()) {
                            reportSchemaError(errorReporter, ctLocators[j], "derivation-ok-restriction.5.3.2", new Object[]{types[j].fName, types[j].fBaseType.getName()});
                        }
                    } else if (baseParticle != null) {
                        try {
                            particleValidRestriction(types[j].fParticle, SGHandler, ((XSComplexTypeDecl) types[j].fBaseType).fParticle, SGHandler);
                        } catch (XMLSchemaException e3) {
                            reportSchemaError(errorReporter, ctLocators[j], e3.getKey(), e3.getArgs());
                            reportSchemaError(errorReporter, ctLocators[j], "derivation-ok-restriction.5.4.2", new Object[]{types[j].fName});
                        }
                    } else {
                        reportSchemaError(errorReporter, ctLocators[j], "derivation-ok-restriction.5.4.2", new Object[]{types[j].fName});
                    }
                }
                XSCMValidator cm = types[j].getContentModel(cmBuilder, true);
                boolean further = false;
                if (cm != null) {
                    try {
                        further = cm.checkUniqueParticleAttribution(SGHandler);
                    } catch (XMLSchemaException e4) {
                        reportSchemaError(errorReporter, ctLocators[j], e4.getKey(), e4.getArgs());
                    }
                }
                if (!fullChecked && further) {
                    types[keepType] = types[j];
                    keepType++;
                }
            }
            if (!fullChecked) {
                grammars[i4].setUncheckedTypeNum(keepType);
                grammars[i4].fFullChecked = true;
            }
        }
    }

    public static void checkElementDeclsConsistent(XSComplexTypeDecl type, XSParticleDecl particle, SymbolHash elemDeclHash, SubstitutionGroupHandler sgHandler) throws XMLSchemaException {
        int pType = particle.fType;
        if (pType != 2) {
            if (pType == 1) {
                XSElementDecl elem = (XSElementDecl) particle.fValue;
                findElemInTable(type, elem, elemDeclHash);
                if (elem.fScope == 1) {
                    XSElementDecl[] subGroup = sgHandler.getSubstitutionGroup(elem);
                    for (XSElementDecl xSElementDecl : subGroup) {
                        findElemInTable(type, xSElementDecl, elemDeclHash);
                    }
                    return;
                }
                return;
            }
            XSModelGroupImpl group = (XSModelGroupImpl) particle.fValue;
            for (int i = 0; i < group.fParticleCount; i++) {
                checkElementDeclsConsistent(type, group.fParticles[i], elemDeclHash, sgHandler);
            }
        }
    }

    public static void findElemInTable(XSComplexTypeDecl type, XSElementDecl elem, SymbolHash elemDeclHash) throws XMLSchemaException {
        String name = String.valueOf(elem.fName) + "," + elem.fTargetNamespace;
        XSElementDecl existingElem = (XSElementDecl) elemDeclHash.get(name);
        if (existingElem == null) {
            elemDeclHash.put(name, elem);
        } else if (elem != existingElem && elem.fType != existingElem.fType) {
            throw new XMLSchemaException("cos-element-consistent", new Object[]{type.fName, elem.fName});
        }
    }

    private static boolean particleValidRestriction(XSParticleDecl dParticle, SubstitutionGroupHandler dSGHandler, XSParticleDecl bParticle, SubstitutionGroupHandler bSGHandler) throws XMLSchemaException {
        return particleValidRestriction(dParticle, dSGHandler, bParticle, bSGHandler, true);
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0383  */
    private static boolean particleValidRestriction(XSParticleDecl dParticle, SubstitutionGroupHandler dSGHandler, XSParticleDecl bParticle, SubstitutionGroupHandler bSGHandler, boolean checkWCOccurrence) throws XMLSchemaException {
        int dMaxEffectiveTotalRange;
        int dMinEffectiveTotalRange;
        Vector dChildren;
        Vector dChildren2 = null;
        Vector bChildren = null;
        boolean bExpansionHappened = false;
        if (dParticle.isEmpty() && !bParticle.emptiable()) {
            throw new XMLSchemaException("cos-particle-restrict.a", null);
        }
        if (!dParticle.isEmpty() && bParticle.isEmpty()) {
            throw new XMLSchemaException("cos-particle-restrict.b", null);
        }
        short dType = dParticle.fType;
        if (dType == 3) {
            dType = ((XSModelGroupImpl) dParticle.fValue).fCompositor;
            XSParticleDecl dtmp = getNonUnaryGroup(dParticle);
            if (dtmp != dParticle) {
                dParticle = dtmp;
                dType = dParticle.fType;
                if (dType == 3) {
                    dType = ((XSModelGroupImpl) dParticle.fValue).fCompositor;
                }
            }
            dChildren2 = removePointlessChildren(dParticle);
        }
        int dMinOccurs = dParticle.fMinOccurs;
        int dMaxOccurs = dParticle.fMaxOccurs;
        if (dSGHandler == null || dType != 1) {
            dMaxEffectiveTotalRange = -2;
            dMinEffectiveTotalRange = -2;
            dChildren = dChildren2;
        } else {
            XSElementDecl dElement = (XSElementDecl) dParticle.fValue;
            if (dElement.fScope != 1) {
                dMaxEffectiveTotalRange = -2;
                dMinEffectiveTotalRange = -2;
                dChildren = dChildren2;
            } else {
                XSElementDecl[] subGroup = dSGHandler.getSubstitutionGroup(dElement);
                if (subGroup.length <= 0) {
                    dMaxEffectiveTotalRange = -2;
                    dMinEffectiveTotalRange = -2;
                    dChildren = dChildren2;
                } else {
                    dType = 101;
                    Vector dChildren3 = new Vector(subGroup.length + 1);
                    for (XSElementDecl xSElementDecl : subGroup) {
                        addElementToParticleVector(dChildren3, xSElementDecl);
                    }
                    addElementToParticleVector(dChildren3, dElement);
                    Collections.sort(dChildren3, ELEMENT_PARTICLE_COMPARATOR);
                    dSGHandler = null;
                    dMaxEffectiveTotalRange = dMaxOccurs;
                    dMinEffectiveTotalRange = dMinOccurs;
                    dChildren = dChildren3;
                }
            }
        }
        short bType = bParticle.fType;
        if (bType == 3) {
            bType = ((XSModelGroupImpl) bParticle.fValue).fCompositor;
            XSParticleDecl btmp = getNonUnaryGroup(bParticle);
            if (btmp != bParticle) {
                bParticle = btmp;
                bType = bParticle.fType;
                if (bType == 3) {
                    bType = ((XSModelGroupImpl) bParticle.fValue).fCompositor;
                }
            }
            bChildren = removePointlessChildren(bParticle);
        }
        int bMinOccurs = bParticle.fMinOccurs;
        int bMaxOccurs = bParticle.fMaxOccurs;
        if (bSGHandler != null && bType == 1) {
            XSElementDecl bElement = (XSElementDecl) bParticle.fValue;
            if (bElement.fScope == 1) {
                XSElementDecl[] bsubGroup = bSGHandler.getSubstitutionGroup(bElement);
                if (bsubGroup.length > 0) {
                    bType = 101;
                    bChildren = new Vector(bsubGroup.length + 1);
                    for (XSElementDecl xSElementDecl2 : bsubGroup) {
                        addElementToParticleVector(bChildren, xSElementDecl2);
                    }
                    addElementToParticleVector(bChildren, bElement);
                    Collections.sort(bChildren, ELEMENT_PARTICLE_COMPARATOR);
                    bSGHandler = null;
                    bExpansionHappened = true;
                }
            }
        }
        switch (dType) {
            case 1:
                switch (bType) {
                    case 1:
                        checkNameAndTypeOK((XSElementDecl) dParticle.fValue, dMinOccurs, dMaxOccurs, (XSElementDecl) bParticle.fValue, bMinOccurs, bMaxOccurs);
                        return bExpansionHappened;
                    case 2:
                        checkNSCompat((XSElementDecl) dParticle.fValue, dMinOccurs, dMaxOccurs, (XSWildcardDecl) bParticle.fValue, bMinOccurs, bMaxOccurs, checkWCOccurrence);
                        return bExpansionHappened;
                    case 101:
                        Vector dChildren4 = new Vector();
                        dChildren4.addElement(dParticle);
                        checkRecurseLax(dChildren4, 1, 1, dSGHandler, bChildren, bMinOccurs, bMaxOccurs, bSGHandler);
                        return bExpansionHappened;
                    case 102:
                    case 103:
                        Vector dChildren5 = new Vector();
                        dChildren5.addElement(dParticle);
                        checkRecurse(dChildren5, 1, 1, dSGHandler, bChildren, bMinOccurs, bMaxOccurs, bSGHandler);
                        return bExpansionHappened;
                    default:
                        throw new XMLSchemaException("Internal-Error", new Object[]{"in particleValidRestriction"});
                }
            case 2:
                switch (bType) {
                    case 1:
                    case 101:
                    case 102:
                    case 103:
                        throw new XMLSchemaException("cos-particle-restrict.2", new Object[]{"any:choice,sequence,all,elt"});
                    case 2:
                        checkNSSubset((XSWildcardDecl) dParticle.fValue, dMinOccurs, dMaxOccurs, (XSWildcardDecl) bParticle.fValue, bMinOccurs, bMaxOccurs);
                        return bExpansionHappened;
                    default:
                        throw new XMLSchemaException("Internal-Error", new Object[]{"in particleValidRestriction"});
                }
            case 101:
                switch (bType) {
                    case 1:
                    case 102:
                    case 103:
                        throw new XMLSchemaException("cos-particle-restrict.2", new Object[]{"choice:all,sequence,elt"});
                    case 2:
                        checkNSRecurseCheckCardinality(dChildren, dMinEffectiveTotalRange == -2 ? dParticle.minEffectiveTotalRange() : dMinEffectiveTotalRange, dMaxEffectiveTotalRange == -2 ? dParticle.maxEffectiveTotalRange() : dMaxEffectiveTotalRange, dSGHandler, bParticle, bMinOccurs, bMaxOccurs, checkWCOccurrence);
                        return bExpansionHappened;
                    case 101:
                        checkRecurseLax(dChildren, dMinOccurs, dMaxOccurs, dSGHandler, bChildren, bMinOccurs, bMaxOccurs, bSGHandler);
                        return bExpansionHappened;
                    default:
                        throw new XMLSchemaException("Internal-Error", new Object[]{"in particleValidRestriction"});
                }
            case 102:
                switch (bType) {
                    case 1:
                        throw new XMLSchemaException("cos-particle-restrict.2", new Object[]{"seq:elt"});
                    case 2:
                        checkNSRecurseCheckCardinality(dChildren, dMinEffectiveTotalRange == -2 ? dParticle.minEffectiveTotalRange() : dMinEffectiveTotalRange, dMaxEffectiveTotalRange == -2 ? dParticle.maxEffectiveTotalRange() : dMaxEffectiveTotalRange, dSGHandler, bParticle, bMinOccurs, bMaxOccurs, checkWCOccurrence);
                        return bExpansionHappened;
                    case 101:
                        int min1 = dMinOccurs * dChildren.size();
                        int max1 = dMaxOccurs == -1 ? dMaxOccurs : dMaxOccurs * dChildren.size();
                        checkMapAndSum(dChildren, min1, max1, dSGHandler, bChildren, bMinOccurs, bMaxOccurs, bSGHandler);
                        return bExpansionHappened;
                    case 102:
                        checkRecurse(dChildren, dMinOccurs, dMaxOccurs, dSGHandler, bChildren, bMinOccurs, bMaxOccurs, bSGHandler);
                        return bExpansionHappened;
                    case 103:
                        checkRecurseUnordered(dChildren, dMinOccurs, dMaxOccurs, dSGHandler, bChildren, bMinOccurs, bMaxOccurs, bSGHandler);
                        return bExpansionHappened;
                    default:
                        throw new XMLSchemaException("Internal-Error", new Object[]{"in particleValidRestriction"});
                }
            case 103:
                switch (bType) {
                    case 1:
                    case 101:
                    case 102:
                        throw new XMLSchemaException("cos-particle-restrict.2", new Object[]{"all:choice,sequence,elt"});
                    case 2:
                        checkNSRecurseCheckCardinality(dChildren, dMinEffectiveTotalRange == -2 ? dParticle.minEffectiveTotalRange() : dMinEffectiveTotalRange, dMaxEffectiveTotalRange == -2 ? dParticle.maxEffectiveTotalRange() : dMaxEffectiveTotalRange, dSGHandler, bParticle, bMinOccurs, bMaxOccurs, checkWCOccurrence);
                        return bExpansionHappened;
                    case 103:
                        checkRecurse(dChildren, dMinOccurs, dMaxOccurs, dSGHandler, bChildren, bMinOccurs, bMaxOccurs, bSGHandler);
                        return bExpansionHappened;
                    default:
                        throw new XMLSchemaException("Internal-Error", new Object[]{"in particleValidRestriction"});
                }
            default:
                return bExpansionHappened;
        }
    }

    private static void addElementToParticleVector(Vector v, XSElementDecl d) {
        XSParticleDecl p = new XSParticleDecl();
        p.fValue = d;
        p.fType = (short) 1;
        v.addElement(p);
    }

    private static XSParticleDecl getNonUnaryGroup(XSParticleDecl p) {
        if (p.fType != 1 && p.fType != 2 && p.fMinOccurs == 1 && p.fMaxOccurs == 1 && p.fValue != null && ((XSModelGroupImpl) p.fValue).fParticleCount == 1) {
            return getNonUnaryGroup(((XSModelGroupImpl) p.fValue).fParticles[0]);
        }
        return p;
    }

    private static Vector removePointlessChildren(XSParticleDecl p) {
        if (p.fType == 1 || p.fType == 2) {
            return null;
        }
        Vector children = new Vector();
        XSModelGroupImpl group = (XSModelGroupImpl) p.fValue;
        for (int i = 0; i < group.fParticleCount; i++) {
            gatherChildren(group.fCompositor, group.fParticles[i], children);
        }
        return children;
    }

    private static void gatherChildren(int parentType, XSParticleDecl p, Vector children) {
        int min = p.fMinOccurs;
        int max = p.fMaxOccurs;
        int type = p.fType;
        if (type == 3) {
            type = ((XSModelGroupImpl) p.fValue).fCompositor;
        }
        if (type == 1 || type == 2) {
            children.addElement(p);
            return;
        }
        if (min != 1 || max != 1) {
            children.addElement(p);
            return;
        }
        if (parentType == type) {
            XSModelGroupImpl group = (XSModelGroupImpl) p.fValue;
            for (int i = 0; i < group.fParticleCount; i++) {
                gatherChildren(type, group.fParticles[i], children);
            }
            return;
        }
        if (!p.isEmpty()) {
            children.addElement(p);
        }
    }

    private static void checkNameAndTypeOK(XSElementDecl dElement, int dMin, int dMax, XSElementDecl bElement, int bMin, int bMax) throws XMLSchemaException {
        if (dElement.fName != bElement.fName || dElement.fTargetNamespace != bElement.fTargetNamespace) {
            throw new XMLSchemaException("rcase-NameAndTypeOK.1", new Object[]{dElement.fName, dElement.fTargetNamespace, bElement.fName, bElement.fTargetNamespace});
        }
        if (!bElement.getNillable() && dElement.getNillable()) {
            throw new XMLSchemaException("rcase-NameAndTypeOK.2", new Object[]{dElement.fName});
        }
        if (!checkOccurrenceRange(dMin, dMax, bMin, bMax)) {
            Object[] objArr = new Object[5];
            objArr[0] = dElement.fName;
            objArr[1] = Integer.toString(dMin);
            objArr[2] = dMax == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(dMax);
            objArr[3] = Integer.toString(bMin);
            objArr[4] = bMax == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(bMax);
            throw new XMLSchemaException("rcase-NameAndTypeOK.3", objArr);
        }
        if (bElement.getConstraintType() == 2) {
            if (dElement.getConstraintType() != 2) {
                throw new XMLSchemaException("rcase-NameAndTypeOK.4.a", new Object[]{dElement.fName, bElement.fDefault.stringValue()});
            }
            boolean isSimple = false;
            if (dElement.fType.getTypeCategory() == 16 || ((XSComplexTypeDecl) dElement.fType).fContentType == 1) {
                isSimple = true;
            }
            if ((!isSimple && !bElement.fDefault.normalizedValue.equals(dElement.fDefault.normalizedValue)) || (isSimple && !bElement.fDefault.actualValue.equals(dElement.fDefault.actualValue))) {
                throw new XMLSchemaException("rcase-NameAndTypeOK.4.b", new Object[]{dElement.fName, dElement.fDefault.stringValue(), bElement.fDefault.stringValue()});
            }
        }
        checkIDConstraintRestriction(dElement, bElement);
        int blockSet1 = dElement.fBlock;
        int blockSet2 = bElement.fBlock;
        if ((blockSet1 & blockSet2) != blockSet2 || (blockSet1 == 0 && blockSet2 != 0)) {
            throw new XMLSchemaException("rcase-NameAndTypeOK.6", new Object[]{dElement.fName});
        }
        if (!checkTypeDerivationOk(dElement.fType, bElement.fType, (short) 25)) {
            throw new XMLSchemaException("rcase-NameAndTypeOK.7", new Object[]{dElement.fName, dElement.fType.getName(), bElement.fType.getName()});
        }
    }

    private static void checkIDConstraintRestriction(XSElementDecl derivedElemDecl, XSElementDecl baseElemDecl) throws XMLSchemaException {
    }

    private static boolean checkOccurrenceRange(int min1, int max1, int min2, int max2) {
        return min1 >= min2 && (max2 == -1 || (max1 != -1 && max1 <= max2));
    }

    private static void checkNSCompat(XSElementDecl elem, int min1, int max1, XSWildcardDecl wildcard, int min2, int max2, boolean checkWCOccurrence) throws XMLSchemaException {
        if (checkWCOccurrence && !checkOccurrenceRange(min1, max1, min2, max2)) {
            Object[] objArr = new Object[5];
            objArr[0] = elem.fName;
            objArr[1] = Integer.toString(min1);
            objArr[2] = max1 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max1);
            objArr[3] = Integer.toString(min2);
            objArr[4] = max2 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max2);
            throw new XMLSchemaException("rcase-NSCompat.2", objArr);
        }
        if (!wildcard.allowNamespace(elem.fTargetNamespace)) {
            throw new XMLSchemaException("rcase-NSCompat.1", new Object[]{elem.fName, elem.fTargetNamespace});
        }
    }

    private static void checkNSSubset(XSWildcardDecl dWildcard, int min1, int max1, XSWildcardDecl bWildcard, int min2, int max2) throws XMLSchemaException {
        if (!checkOccurrenceRange(min1, max1, min2, max2)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(min1);
            objArr[1] = max1 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max1);
            objArr[2] = Integer.toString(min2);
            objArr[3] = max2 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max2);
            throw new XMLSchemaException("rcase-NSSubset.2", objArr);
        }
        if (!dWildcard.isSubsetOf(bWildcard)) {
            throw new XMLSchemaException("rcase-NSSubset.1", null);
        }
        if (dWildcard.weakerProcessContents(bWildcard)) {
            throw new XMLSchemaException("rcase-NSSubset.3", new Object[]{dWildcard.getProcessContentsAsString(), bWildcard.getProcessContentsAsString()});
        }
    }

    private static void checkNSRecurseCheckCardinality(Vector children, int min1, int max1, SubstitutionGroupHandler dSGHandler, XSParticleDecl wildcard, int min2, int max2, boolean checkWCOccurrence) throws XMLSchemaException {
        if (checkWCOccurrence && !checkOccurrenceRange(min1, max1, min2, max2)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(min1);
            objArr[1] = max1 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max1);
            objArr[2] = Integer.toString(min2);
            objArr[3] = max2 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max2);
            throw new XMLSchemaException("rcase-NSRecurseCheckCardinality.2", objArr);
        }
        int count = children.size();
        for (int i = 0; i < count; i++) {
            try {
                XSParticleDecl particle1 = (XSParticleDecl) children.elementAt(i);
                particleValidRestriction(particle1, dSGHandler, wildcard, null, false);
            } catch (XMLSchemaException e) {
                throw new XMLSchemaException("rcase-NSRecurseCheckCardinality.1", null);
            }
        }
    }

    private static void checkRecurse(Vector dChildren, int min1, int max1, SubstitutionGroupHandler dSGHandler, Vector bChildren, int min2, int max2, SubstitutionGroupHandler bSGHandler) throws XMLSchemaException {
        if (!checkOccurrenceRange(min1, max1, min2, max2)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(min1);
            objArr[1] = max1 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max1);
            objArr[2] = Integer.toString(min2);
            objArr[3] = max2 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max2);
            throw new XMLSchemaException("rcase-Recurse.1", objArr);
        }
        int count1 = dChildren.size();
        int count2 = bChildren.size();
        int current = 0;
        for (int i = 0; i < count1; i++) {
            XSParticleDecl particle1 = (XSParticleDecl) dChildren.elementAt(i);
            int j = current;
            while (true) {
                if (j < count2) {
                    XSParticleDecl particle2 = (XSParticleDecl) bChildren.elementAt(j);
                    current++;
                    try {
                        particleValidRestriction(particle1, dSGHandler, particle2, bSGHandler);
                        break;
                    } catch (XMLSchemaException e) {
                        if (particle2.emptiable()) {
                            j++;
                        } else {
                            throw new XMLSchemaException("rcase-Recurse.2", null);
                        }
                    }
                } else {
                    throw new XMLSchemaException("rcase-Recurse.2", null);
                }
            }
        }
        for (int j2 = current; j2 < count2; j2++) {
            if (!((XSParticleDecl) bChildren.elementAt(j2)).emptiable()) {
                throw new XMLSchemaException("rcase-Recurse.2", null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x007f A[Catch: XMLSchemaException -> 0x0088, TryCatch #0 {XMLSchemaException -> 0x0088, blocks: (B:24:0x0074, B:26:0x007f, B:27:0x0087, B:30:0x008c), top: B:39:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0063 A[SYNTHETIC] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private static void checkRecurseUnordered(java.util.Vector r16, int r17, int r18, mf.org.apache.xerces.impl.xs.SubstitutionGroupHandler r19, java.util.Vector r20, int r21, int r22, mf.org.apache.xerces.impl.xs.SubstitutionGroupHandler r23) throws mf.org.apache.xerces.impl.xs.XMLSchemaException {
        /*
            r0 = r17
            r1 = r18
            r2 = r21
            r3 = r22
            boolean r11 = checkOccurrenceRange(r0, r1, r2, r3)
            if (r11 != 0) goto L47
            mf.org.apache.xerces.impl.xs.XMLSchemaException r12 = new mf.org.apache.xerces.impl.xs.XMLSchemaException
            java.lang.String r13 = "rcase-RecurseUnordered.1"
            r11 = 4
            java.lang.Object[] r14 = new java.lang.Object[r11]
            r11 = 0
            java.lang.String r15 = java.lang.Integer.toString(r17)
            r14[r11] = r15
            r15 = 1
            r11 = -1
            r0 = r18
            if (r0 != r11) goto L3d
            java.lang.String r11 = "unbounded"
        L25:
            r14[r15] = r11
            r11 = 2
            java.lang.String r15 = java.lang.Integer.toString(r21)
            r14[r11] = r15
            r15 = 3
            r11 = -1
            r0 = r22
            if (r0 != r11) goto L42
            java.lang.String r11 = "unbounded"
        L37:
            r14[r15] = r11
            r12.<init>(r13, r14)
            throw r12
        L3d:
            java.lang.String r11 = java.lang.Integer.toString(r18)
            goto L25
        L42:
            java.lang.String r11 = java.lang.Integer.toString(r22)
            goto L37
        L47:
            int r4 = r16.size()
            int r5 = r20.size()
            boolean[] r6 = new boolean[r5]
            r7 = 0
        L52:
            if (r7 < r4) goto L58
            r8 = 0
        L55:
            if (r8 < r5) goto L92
            return
        L58:
            r0 = r16
            java.lang.Object r9 = r0.elementAt(r7)
            mf.org.apache.xerces.impl.xs.XSParticleDecl r9 = (mf.org.apache.xerces.impl.xs.XSParticleDecl) r9
            r8 = 0
        L61:
            if (r8 < r5) goto L6c
            mf.org.apache.xerces.impl.xs.XMLSchemaException r11 = new mf.org.apache.xerces.impl.xs.XMLSchemaException
            java.lang.String r12 = "rcase-RecurseUnordered.2"
            r13 = 0
            r11.<init>(r12, r13)
            throw r11
        L6c:
            r0 = r20
            java.lang.Object r10 = r0.elementAt(r8)
            mf.org.apache.xerces.impl.xs.XSParticleDecl r10 = (mf.org.apache.xerces.impl.xs.XSParticleDecl) r10
            r0 = r19
            r1 = r23
            particleValidRestriction(r9, r0, r10, r1)     // Catch: mf.org.apache.xerces.impl.xs.XMLSchemaException -> L88
            boolean r11 = r6[r8]     // Catch: mf.org.apache.xerces.impl.xs.XMLSchemaException -> L88
            if (r11 == 0) goto L8c
            mf.org.apache.xerces.impl.xs.XMLSchemaException r11 = new mf.org.apache.xerces.impl.xs.XMLSchemaException     // Catch: mf.org.apache.xerces.impl.xs.XMLSchemaException -> L88
            java.lang.String r12 = "rcase-RecurseUnordered.2"
            r13 = 0
            r11.<init>(r12, r13)     // Catch: mf.org.apache.xerces.impl.xs.XMLSchemaException -> L88
            throw r11     // Catch: mf.org.apache.xerces.impl.xs.XMLSchemaException -> L88
        L88:
            r11 = move-exception
            int r8 = r8 + 1
            goto L61
        L8c:
            r11 = 1
            r6[r8] = r11     // Catch: mf.org.apache.xerces.impl.xs.XMLSchemaException -> L88
            int r7 = r7 + 1
            goto L52
        L92:
            r0 = r20
            java.lang.Object r10 = r0.elementAt(r8)
            mf.org.apache.xerces.impl.xs.XSParticleDecl r10 = (mf.org.apache.xerces.impl.xs.XSParticleDecl) r10
            boolean r11 = r6[r8]
            if (r11 != 0) goto Lad
            boolean r11 = r10.emptiable()
            if (r11 != 0) goto Lad
            mf.org.apache.xerces.impl.xs.XMLSchemaException r11 = new mf.org.apache.xerces.impl.xs.XMLSchemaException
            java.lang.String r12 = "rcase-RecurseUnordered.2"
            r13 = 0
            r11.<init>(r12, r13)
            throw r11
        Lad:
            int r8 = r8 + 1
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: mf.org.apache.xerces.impl.xs.XSConstraints.checkRecurseUnordered(java.util.Vector, int, int, mf.org.apache.xerces.impl.xs.SubstitutionGroupHandler, java.util.Vector, int, int, mf.org.apache.xerces.impl.xs.SubstitutionGroupHandler):void");
    }

    private static void checkRecurseLax(Vector dChildren, int min1, int max1, SubstitutionGroupHandler dSGHandler, Vector bChildren, int min2, int max2, SubstitutionGroupHandler bSGHandler) throws XMLSchemaException {
        XSParticleDecl particle2;
        if (!checkOccurrenceRange(min1, max1, min2, max2)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(min1);
            objArr[1] = max1 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max1);
            objArr[2] = Integer.toString(min2);
            objArr[3] = max2 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max2);
            throw new XMLSchemaException("rcase-RecurseLax.1", objArr);
        }
        int count1 = dChildren.size();
        int count2 = bChildren.size();
        int current = 0;
        for (int i = 0; i < count1; i++) {
            XSParticleDecl particle1 = (XSParticleDecl) dChildren.elementAt(i);
            int j = current;
            while (true) {
                if (j < count2) {
                    particle2 = (XSParticleDecl) bChildren.elementAt(j);
                    current++;
                    try {
                    } catch (XMLSchemaException e) {
                        j++;
                    }
                } else {
                    throw new XMLSchemaException("rcase-RecurseLax.2", null);
                }
            }
            if (particleValidRestriction(particle1, dSGHandler, particle2, bSGHandler)) {
                current--;
            }
        }
    }

    private static void checkMapAndSum(Vector dChildren, int min1, int max1, SubstitutionGroupHandler dSGHandler, Vector bChildren, int min2, int max2, SubstitutionGroupHandler bSGHandler) throws XMLSchemaException {
        if (!checkOccurrenceRange(min1, max1, min2, max2)) {
            Object[] objArr = new Object[4];
            objArr[0] = Integer.toString(min1);
            objArr[1] = max1 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max1);
            objArr[2] = Integer.toString(min2);
            objArr[3] = max2 == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max2);
            throw new XMLSchemaException("rcase-MapAndSum.2", objArr);
        }
        int count1 = dChildren.size();
        int count2 = bChildren.size();
        for (int i = 0; i < count1; i++) {
            XSParticleDecl particle1 = (XSParticleDecl) dChildren.elementAt(i);
            int j = 0;
            while (true) {
                if (j < count2) {
                    XSParticleDecl particle2 = (XSParticleDecl) bChildren.elementAt(j);
                    try {
                        particleValidRestriction(particle1, dSGHandler, particle2, bSGHandler);
                        break;
                    } catch (XMLSchemaException e) {
                        j++;
                    }
                } else {
                    throw new XMLSchemaException("rcase-MapAndSum.1", null);
                }
            }
        }
    }

    public static boolean overlapUPA(XSElementDecl element1, XSElementDecl element2, SubstitutionGroupHandler sgHandler) {
        if (element1.fName == element2.fName && element1.fTargetNamespace == element2.fTargetNamespace) {
            return true;
        }
        XSElementDecl[] subGroup = sgHandler.getSubstitutionGroup(element1);
        for (int i = subGroup.length - 1; i >= 0; i--) {
            if (subGroup[i].fName == element2.fName && subGroup[i].fTargetNamespace == element2.fTargetNamespace) {
                return true;
            }
        }
        XSElementDecl[] subGroup2 = sgHandler.getSubstitutionGroup(element2);
        for (int i2 = subGroup2.length - 1; i2 >= 0; i2--) {
            if (subGroup2[i2].fName == element1.fName && subGroup2[i2].fTargetNamespace == element1.fTargetNamespace) {
                return true;
            }
        }
        return false;
    }

    public static boolean overlapUPA(XSElementDecl element, XSWildcardDecl wildcard, SubstitutionGroupHandler sgHandler) {
        if (wildcard.allowNamespace(element.fTargetNamespace)) {
            return true;
        }
        XSElementDecl[] subGroup = sgHandler.getSubstitutionGroup(element);
        for (int i = subGroup.length - 1; i >= 0; i--) {
            if (wildcard.allowNamespace(subGroup[i].fTargetNamespace)) {
                return true;
            }
        }
        return false;
    }

    public static boolean overlapUPA(XSWildcardDecl wildcard1, XSWildcardDecl wildcard2) {
        XSWildcardDecl intersect = wildcard1.performIntersectionWith(wildcard2, wildcard1.fProcessContents);
        return (intersect != null && intersect.fType == 3 && intersect.fNamespaceList.length == 0) ? false : true;
    }

    public static boolean overlapUPA(Object decl1, Object decl2, SubstitutionGroupHandler sgHandler) {
        if (decl1 instanceof XSElementDecl) {
            if (decl2 instanceof XSElementDecl) {
                return overlapUPA((XSElementDecl) decl1, (XSElementDecl) decl2, sgHandler);
            }
            return overlapUPA((XSElementDecl) decl1, (XSWildcardDecl) decl2, sgHandler);
        }
        if (decl2 instanceof XSElementDecl) {
            return overlapUPA((XSElementDecl) decl2, (XSWildcardDecl) decl1, sgHandler);
        }
        return overlapUPA((XSWildcardDecl) decl1, (XSWildcardDecl) decl2);
    }
}
