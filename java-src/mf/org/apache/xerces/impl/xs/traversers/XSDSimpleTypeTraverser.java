package mf.org.apache.xerces.impl.xs.traversers;

import java.util.ArrayList;
import java.util.Vector;
import mf.org.apache.xerces.impl.dv.InvalidDatatypeFacetException;
import mf.org.apache.xerces.impl.dv.XSSimpleType;
import mf.org.apache.xerces.impl.dv.xs.XSSimpleTypeDecl;
import mf.org.apache.xerces.impl.xs.SchemaGrammar;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import mf.org.apache.xerces.impl.xs.XSAnnotationImpl;
import mf.org.apache.xerces.impl.xs.util.XInt;
import mf.org.apache.xerces.impl.xs.util.XSObjectListImpl;
import mf.org.apache.xerces.util.DOMUtil;
import mf.org.apache.xerces.xni.QName;
import mf.org.apache.xerces.xs.XSObjectList;
import mf.org.apache.xerces.xs.XSTypeDefinition;
import mf.org.w3c.dom.Element;

/* JADX INFO: loaded from: classes3.dex */
class XSDSimpleTypeTraverser extends XSDAbstractTraverser {
    private boolean fIsBuiltIn;

    XSDSimpleTypeTraverser(XSDHandler handler, XSAttributeChecker gAttrCheck) {
        super(handler, gAttrCheck);
        this.fIsBuiltIn = false;
    }

    XSSimpleType traverseGlobal(Element elmNode, XSDocumentInfo schemaDoc, SchemaGrammar grammar) {
        Object[] attrValues = this.fAttrChecker.checkAttributes(elmNode, true, schemaDoc);
        String nameAtt = (String) attrValues[XSAttributeChecker.ATTIDX_NAME];
        if (nameAtt == null) {
            attrValues[XSAttributeChecker.ATTIDX_NAME] = "(no name)";
        }
        XSSimpleType type = traverseSimpleTypeDecl(elmNode, attrValues, schemaDoc, grammar);
        this.fAttrChecker.returnAttrArray(attrValues, schemaDoc);
        if (nameAtt == null) {
            reportSchemaError("s4s-att-must-appear", new Object[]{SchemaSymbols.ELT_SIMPLETYPE, SchemaSymbols.ATT_NAME}, elmNode);
            type = null;
        }
        if (type != null) {
            if (grammar.getGlobalTypeDecl(type.getName()) == null) {
                grammar.addGlobalSimpleTypeDecl(type);
            }
            String loc = this.fSchemaHandler.schemaDocument2SystemId(schemaDoc);
            XSTypeDefinition type2 = grammar.getGlobalTypeDecl(type.getName(), loc);
            if (type2 == null) {
                grammar.addGlobalSimpleTypeDecl(type, loc);
            }
            if (this.fSchemaHandler.fTolerateDuplicates) {
                if (type2 != null && (type2 instanceof XSSimpleType)) {
                    type = (XSSimpleType) type2;
                }
                this.fSchemaHandler.addGlobalTypeDecl(type);
            }
        }
        return type;
    }

    XSSimpleType traverseLocal(Element elmNode, XSDocumentInfo schemaDoc, SchemaGrammar grammar) {
        Object[] attrValues = this.fAttrChecker.checkAttributes(elmNode, false, schemaDoc);
        String name = genAnonTypeName(elmNode);
        XSSimpleType type = getSimpleType(name, elmNode, attrValues, schemaDoc, grammar);
        if (type instanceof XSSimpleTypeDecl) {
            ((XSSimpleTypeDecl) type).setAnonymous(true);
        }
        this.fAttrChecker.returnAttrArray(attrValues, schemaDoc);
        return type;
    }

    private XSSimpleType traverseSimpleTypeDecl(Element simpleTypeDecl, Object[] attrValues, XSDocumentInfo schemaDoc, SchemaGrammar grammar) {
        String name = (String) attrValues[XSAttributeChecker.ATTIDX_NAME];
        return getSimpleType(name, simpleTypeDecl, attrValues, schemaDoc, grammar);
    }

    private String genAnonTypeName(Element simpleTypeDecl) {
        StringBuffer typeName = new StringBuffer("#AnonType_");
        for (Element node = DOMUtil.getParent(simpleTypeDecl); node != null && node != DOMUtil.getRoot(DOMUtil.getDocument(node)); node = DOMUtil.getParent(node)) {
            typeName.append(node.getAttribute(SchemaSymbols.ATT_NAME));
        }
        return typeName.toString();
    }

    private XSSimpleType getSimpleType(String name, Element simpleTypeDecl, Object[] attrValues, XSDocumentInfo schemaDoc, SchemaGrammar grammar) {
        Element child;
        short refType;
        int i;
        XSSimpleType baseValidator;
        XInt finalAttr = (XInt) attrValues[XSAttributeChecker.ATTIDX_FINAL];
        int finalProperty = finalAttr == null ? schemaDoc.fFinalDefault : finalAttr.intValue();
        Element child2 = DOMUtil.getFirstChildElement(simpleTypeDecl);
        XSAnnotationImpl[] annotations = null;
        if (child2 != null && DOMUtil.getLocalName(child2).equals(SchemaSymbols.ELT_ANNOTATION)) {
            XSAnnotationImpl annotation = traverseAnnotationDecl(child2, attrValues, false, schemaDoc);
            if (annotation != null) {
                annotations = new XSAnnotationImpl[]{annotation};
            }
            child = DOMUtil.getNextSiblingElement(child2);
        } else {
            String text = DOMUtil.getSyntheticAnnotation(simpleTypeDecl);
            if (text != null) {
                annotations = new XSAnnotationImpl[]{traverseSyntheticAnnotation(simpleTypeDecl, text, attrValues, false, schemaDoc)};
                child = child2;
            } else {
                child = child2;
            }
        }
        if (child == null) {
            reportSchemaError("s4s-elt-must-match.2", new Object[]{SchemaSymbols.ELT_SIMPLETYPE, "(annotation?, (restriction | list | union))"}, simpleTypeDecl);
            return errorType(name, schemaDoc.fTargetNamespace, (short) 2);
        }
        String varietyProperty = DOMUtil.getLocalName(child);
        boolean restriction = false;
        boolean list = false;
        boolean union = false;
        if (varietyProperty.equals(SchemaSymbols.ELT_RESTRICTION)) {
            refType = 2;
            restriction = true;
        } else if (varietyProperty.equals(SchemaSymbols.ELT_LIST)) {
            refType = 16;
            list = true;
        } else if (varietyProperty.equals(SchemaSymbols.ELT_UNION)) {
            refType = 8;
            union = true;
        } else {
            reportSchemaError("s4s-elt-must-match.1", new Object[]{SchemaSymbols.ELT_SIMPLETYPE, "(annotation?, (restriction | list | union))", varietyProperty}, simpleTypeDecl);
            return errorType(name, schemaDoc.fTargetNamespace, (short) 2);
        }
        Element nextChild = DOMUtil.getNextSiblingElement(child);
        if (nextChild != null) {
            reportSchemaError("s4s-elt-must-match.1", new Object[]{SchemaSymbols.ELT_SIMPLETYPE, "(annotation?, (restriction | list | union))", DOMUtil.getLocalName(nextChild)}, nextChild);
        }
        Object[] contentAttrs = this.fAttrChecker.checkAttributes(child, false, schemaDoc);
        if (restriction) {
            i = XSAttributeChecker.ATTIDX_BASE;
        } else {
            i = XSAttributeChecker.ATTIDX_ITEMTYPE;
        }
        QName baseTypeName = (QName) contentAttrs[i];
        Vector memberTypes = (Vector) contentAttrs[XSAttributeChecker.ATTIDX_MEMBERTYPES];
        Element content = DOMUtil.getFirstChildElement(child);
        if (content != null && DOMUtil.getLocalName(content).equals(SchemaSymbols.ELT_ANNOTATION)) {
            XSAnnotationImpl annotation2 = traverseAnnotationDecl(content, contentAttrs, false, schemaDoc);
            if (annotation2 != null) {
                if (annotations == null) {
                    annotations = new XSAnnotationImpl[]{annotation2};
                } else {
                    XSAnnotationImpl[] tempArray = new XSAnnotationImpl[2];
                    tempArray[0] = annotations[0];
                    annotations = tempArray;
                    annotations[1] = annotation2;
                }
            }
            content = DOMUtil.getNextSiblingElement(content);
        } else {
            String text2 = DOMUtil.getSyntheticAnnotation(child);
            if (text2 != null) {
                XSAnnotationImpl annotation3 = traverseSyntheticAnnotation(child, text2, contentAttrs, false, schemaDoc);
                if (annotations == null) {
                    annotations = new XSAnnotationImpl[]{annotation3};
                } else {
                    XSAnnotationImpl[] tempArray2 = new XSAnnotationImpl[2];
                    tempArray2[0] = annotations[0];
                    annotations = tempArray2;
                    annotations[1] = annotation3;
                }
            }
        }
        XSSimpleType baseValidator2 = null;
        if ((restriction || list) && baseTypeName != null && (baseValidator2 = findDTValidator(child, name, baseTypeName, refType, schemaDoc)) == null && this.fIsBuiltIn) {
            this.fIsBuiltIn = false;
            return null;
        }
        XSSimpleType baseValidator3 = baseValidator2;
        ArrayList dTValidators = null;
        if (union && memberTypes != null && memberTypes.size() > 0) {
            int size = memberTypes.size();
            dTValidators = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                XSSimpleType dv = findDTValidator(child, name, (QName) memberTypes.elementAt(i2), (short) 8, schemaDoc);
                if (dv != null) {
                    if (dv.getVariety() == 3) {
                        XSObjectList dvs = dv.getMemberTypes();
                        for (int j = 0; j < dvs.getLength(); j++) {
                            dTValidators.add(dvs.item(j));
                        }
                    } else {
                        dTValidators.add(dv);
                    }
                }
            }
        }
        if (content != null && DOMUtil.getLocalName(content).equals(SchemaSymbols.ELT_SIMPLETYPE)) {
            if (restriction || list) {
                if (baseTypeName != null) {
                    reportSchemaError(list ? "src-simple-type.3.a" : "src-simple-type.2.a", null, content);
                }
                baseValidator = baseValidator3 == null ? traverseLocal(content, schemaDoc, grammar) : baseValidator3;
                content = DOMUtil.getNextSiblingElement(content);
            } else {
                if (!union) {
                    baseValidator = baseValidator3;
                    break;
                }
                if (dTValidators == null) {
                    dTValidators = new ArrayList(2);
                }
                while (true) {
                    XSSimpleType dv2 = traverseLocal(content, schemaDoc, grammar);
                    if (dv2 != null) {
                        if (dv2.getVariety() == 3) {
                            XSObjectList dvs2 = dv2.getMemberTypes();
                            for (int j2 = 0; j2 < dvs2.getLength(); j2++) {
                                dTValidators.add(dvs2.item(j2));
                            }
                        } else {
                            dTValidators.add(dv2);
                        }
                    }
                    content = DOMUtil.getNextSiblingElement(content);
                    if (content == null) {
                        baseValidator = baseValidator3;
                        break;
                    }
                    if (!DOMUtil.getLocalName(content).equals(SchemaSymbols.ELT_SIMPLETYPE)) {
                        baseValidator = baseValidator3;
                        break;
                    }
                }
            }
        } else if ((restriction || list) && baseTypeName == null) {
            reportSchemaError(list ? "src-simple-type.3.b" : "src-simple-type.2.b", null, child);
            baseValidator = baseValidator3;
        } else {
            if (union && (memberTypes == null || memberTypes.size() == 0)) {
                reportSchemaError("src-union-memberTypes-or-simpleTypes", null, child);
            }
            baseValidator = baseValidator3;
            break;
        }
        if ((restriction || list) && baseValidator == null) {
            this.fAttrChecker.returnAttrArray(contentAttrs, schemaDoc);
            return errorType(name, schemaDoc.fTargetNamespace, restriction ? (short) 2 : (short) 16);
        }
        if (union && (dTValidators == null || dTValidators.size() == 0)) {
            this.fAttrChecker.returnAttrArray(contentAttrs, schemaDoc);
            return errorType(name, schemaDoc.fTargetNamespace, (short) 8);
        }
        if (list && isListDatatype(baseValidator)) {
            reportSchemaError("cos-st-restricts.2.1", new Object[]{name, baseValidator.getName()}, child);
            this.fAttrChecker.returnAttrArray(contentAttrs, schemaDoc);
            return errorType(name, schemaDoc.fTargetNamespace, (short) 16);
        }
        XSSimpleType newDecl = null;
        if (restriction) {
            newDecl = this.fSchemaHandler.fDVFactory.createTypeRestriction(name, schemaDoc.fTargetNamespace, (short) finalProperty, baseValidator, annotations == null ? null : new XSObjectListImpl(annotations, annotations.length));
        } else if (list) {
            newDecl = this.fSchemaHandler.fDVFactory.createTypeList(name, schemaDoc.fTargetNamespace, (short) finalProperty, baseValidator, annotations == null ? null : new XSObjectListImpl(annotations, annotations.length));
        } else if (union) {
            XSSimpleType[] memberDecls = (XSSimpleType[]) dTValidators.toArray(new XSSimpleType[dTValidators.size()]);
            newDecl = this.fSchemaHandler.fDVFactory.createTypeUnion(name, schemaDoc.fTargetNamespace, (short) finalProperty, memberDecls, annotations == null ? null : new XSObjectListImpl(annotations, annotations.length));
        }
        if (restriction && content != null) {
            XSDAbstractTraverser.FacetInfo fi = traverseFacets(content, baseValidator, schemaDoc);
            content = fi.nodeAfterFacets;
            try {
                this.fValidationState.setNamespaceSupport(schemaDoc.fNamespaceSupport);
                newDecl.applyFacets(fi.facetdata, fi.fPresentFacets, fi.fFixedFacets, this.fValidationState);
            } catch (InvalidDatatypeFacetException ex) {
                reportSchemaError(ex.getKey(), ex.getArgs(), child);
                newDecl = this.fSchemaHandler.fDVFactory.createTypeRestriction(name, schemaDoc.fTargetNamespace, (short) finalProperty, baseValidator, annotations == null ? null : new XSObjectListImpl(annotations, annotations.length));
            }
        }
        if (content != null) {
            if (restriction) {
                reportSchemaError("s4s-elt-must-match.1", new Object[]{SchemaSymbols.ELT_RESTRICTION, "(annotation?, (simpleType?, (minExclusive | minInclusive | maxExclusive | maxInclusive | totalDigits | fractionDigits | length | minLength | maxLength | enumeration | whiteSpace | pattern)*))", DOMUtil.getLocalName(content)}, content);
            } else if (list) {
                reportSchemaError("s4s-elt-must-match.1", new Object[]{SchemaSymbols.ELT_LIST, "(annotation?, (simpleType?))", DOMUtil.getLocalName(content)}, content);
            } else if (union) {
                reportSchemaError("s4s-elt-must-match.1", new Object[]{SchemaSymbols.ELT_UNION, "(annotation?, (simpleType*))", DOMUtil.getLocalName(content)}, content);
            }
        }
        this.fAttrChecker.returnAttrArray(contentAttrs, schemaDoc);
        return newDecl;
    }

    private XSSimpleType findDTValidator(Element elm, String refName, QName baseTypeStr, short baseRefContext, XSDocumentInfo schemaDoc) {
        XSTypeDefinition baseType;
        if (baseTypeStr != null && (baseType = (XSTypeDefinition) this.fSchemaHandler.getGlobalDecl(schemaDoc, 7, baseTypeStr, elm)) != null) {
            if (baseType.getTypeCategory() != 16) {
                reportSchemaError("cos-st-restricts.1.1", new Object[]{baseTypeStr.rawname, refName}, elm);
                return null;
            }
            if (baseType == SchemaGrammar.fAnySimpleType && baseRefContext == 2) {
                if (checkBuiltIn(refName, schemaDoc.fTargetNamespace)) {
                    return null;
                }
                reportSchemaError("cos-st-restricts.1.1", new Object[]{baseTypeStr.rawname, refName}, elm);
                return null;
            }
            if ((baseType.getFinal() & baseRefContext) != 0) {
                if (baseRefContext == 2) {
                    reportSchemaError("st-props-correct.3", new Object[]{refName, baseTypeStr.rawname}, elm);
                } else if (baseRefContext == 16) {
                    reportSchemaError("cos-st-restricts.2.3.1.1", new Object[]{baseTypeStr.rawname, refName}, elm);
                } else if (baseRefContext == 8) {
                    reportSchemaError("cos-st-restricts.3.3.1.1", new Object[]{baseTypeStr.rawname, refName}, elm);
                }
                return null;
            }
            return (XSSimpleType) baseType;
        }
        return null;
    }

    private final boolean checkBuiltIn(String name, String namespace) {
        if (namespace != SchemaSymbols.URI_SCHEMAFORSCHEMA) {
            return false;
        }
        if (SchemaGrammar.SG_SchemaNS.getGlobalTypeDecl(name) != null) {
            this.fIsBuiltIn = true;
        }
        return this.fIsBuiltIn;
    }

    private boolean isListDatatype(XSSimpleType validator) {
        if (validator.getVariety() == 2) {
            return true;
        }
        if (validator.getVariety() == 3) {
            XSObjectList temp = validator.getMemberTypes();
            for (int i = 0; i < temp.getLength(); i++) {
                if (((XSSimpleType) temp.item(i)).getVariety() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    private XSSimpleType errorType(String name, String namespace, short refType) {
        XSSimpleType stringType = (XSSimpleType) SchemaGrammar.SG_SchemaNS.getTypeDefinition(SchemaSymbols.ATTVAL_STRING);
        switch (refType) {
            case 2:
                return this.fSchemaHandler.fDVFactory.createTypeRestriction(name, namespace, (short) 0, stringType, null);
            case 8:
                return this.fSchemaHandler.fDVFactory.createTypeUnion(name, namespace, (short) 0, new XSSimpleType[]{stringType}, null);
            case 16:
                return this.fSchemaHandler.fDVFactory.createTypeList(name, namespace, (short) 0, stringType, null);
            default:
                return null;
        }
    }
}
