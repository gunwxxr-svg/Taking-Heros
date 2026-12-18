package mf.org.apache.xerces.impl.xs.traversers;

import java.util.Locale;
import java.util.Vector;
import mf.org.apache.xerces.impl.dv.InvalidDatatypeValueException;
import mf.org.apache.xerces.impl.dv.ValidatedInfo;
import mf.org.apache.xerces.impl.dv.ValidationContext;
import mf.org.apache.xerces.impl.dv.XSFacets;
import mf.org.apache.xerces.impl.dv.XSSimpleType;
import mf.org.apache.xerces.impl.validation.ValidationState;
import mf.org.apache.xerces.impl.xs.SchemaGrammar;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import mf.org.apache.xerces.impl.xs.XSAnnotationImpl;
import mf.org.apache.xerces.impl.xs.XSAttributeGroupDecl;
import mf.org.apache.xerces.impl.xs.XSAttributeUseImpl;
import mf.org.apache.xerces.impl.xs.XSComplexTypeDecl;
import mf.org.apache.xerces.impl.xs.XSElementDecl;
import mf.org.apache.xerces.impl.xs.XSParticleDecl;
import mf.org.apache.xerces.impl.xs.XSWildcardDecl;
import mf.org.apache.xerces.impl.xs.util.XInt;
import mf.org.apache.xerces.impl.xs.util.XSObjectListImpl;
import mf.org.apache.xerces.util.DOMUtil;
import mf.org.apache.xerces.util.NamespaceSupport;
import mf.org.apache.xerces.util.SymbolTable;
import mf.org.apache.xerces.xni.QName;
import mf.org.apache.xerces.xs.XSAttributeUse;
import mf.org.apache.xerces.xs.XSObjectList;
import mf.org.apache.xerces.xs.XSSimpleTypeDefinition;
import mf.org.apache.xerces.xs.XSTypeDefinition;
import mf.org.w3c.dom.Element;
import org.codehaus.jackson.util.MinimalPrettyPrinter;

/* JADX INFO: loaded from: classes4.dex */
abstract class XSDAbstractTraverser {
    protected static final int CHILD_OF_GROUP = 4;
    protected static final int GROUP_REF_WITH_ALL = 2;
    protected static final int NOT_ALL_CONTEXT = 0;
    protected static final String NO_NAME = "(no name)";
    protected static final int PROCESSING_ALL_EL = 1;
    protected static final int PROCESSING_ALL_GP = 8;
    private static final XSSimpleType fQNameDV = (XSSimpleType) SchemaGrammar.SG_SchemaNS.getGlobalTypeDecl(SchemaSymbols.ATTVAL_QNAME);
    protected XSAttributeChecker fAttrChecker;
    protected XSDHandler fSchemaHandler;
    protected SymbolTable fSymbolTable = null;
    protected boolean fValidateAnnotations = false;
    ValidationState fValidationState = new ValidationState();
    private StringBuffer fPattern = new StringBuffer();
    private final XSFacets xsFacets = new XSFacets();

    XSDAbstractTraverser(XSDHandler handler, XSAttributeChecker attrChecker) {
        this.fSchemaHandler = null;
        this.fAttrChecker = null;
        this.fSchemaHandler = handler;
        this.fAttrChecker = attrChecker;
    }

    void reset(SymbolTable symbolTable, boolean validateAnnotations, Locale locale) {
        this.fSymbolTable = symbolTable;
        this.fValidateAnnotations = validateAnnotations;
        this.fValidationState.setExtraChecking(false);
        this.fValidationState.setSymbolTable(symbolTable);
        this.fValidationState.setLocale(locale);
    }

    XSAnnotationImpl traverseAnnotationDecl(Element annotationDecl, Object[] parentAttrs, boolean isGlobal, XSDocumentInfo schemaDoc) {
        String prefix;
        String localpart;
        Object[] attrValues = this.fAttrChecker.checkAttributes(annotationDecl, isGlobal, schemaDoc);
        this.fAttrChecker.returnAttrArray(attrValues, schemaDoc);
        String contents = DOMUtil.getAnnotation(annotationDecl);
        Element child = DOMUtil.getFirstChildElement(annotationDecl);
        if (child != null) {
            do {
                String name = DOMUtil.getLocalName(child);
                if (!name.equals(SchemaSymbols.ELT_APPINFO) && !name.equals(SchemaSymbols.ELT_DOCUMENTATION)) {
                    reportSchemaError("src-annotation", new Object[]{name}, child);
                } else {
                    Object[] attrValues2 = this.fAttrChecker.checkAttributes(child, true, schemaDoc);
                    this.fAttrChecker.returnAttrArray(attrValues2, schemaDoc);
                }
                child = DOMUtil.getNextSiblingElement(child);
            } while (child != null);
        }
        if (contents == null) {
            return null;
        }
        SchemaGrammar grammar = this.fSchemaHandler.getGrammar(schemaDoc.fTargetNamespace);
        Vector annotationLocalAttrs = (Vector) parentAttrs[XSAttributeChecker.ATTIDX_NONSCHEMA];
        if (annotationLocalAttrs != null && !annotationLocalAttrs.isEmpty()) {
            StringBuffer localStrBuffer = new StringBuffer(64);
            localStrBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i = 0;
            while (i < annotationLocalAttrs.size()) {
                int i2 = i + 1;
                String rawname = (String) annotationLocalAttrs.elementAt(i);
                int colonIndex = rawname.indexOf(58);
                if (colonIndex == -1) {
                    prefix = "";
                    localpart = rawname;
                } else {
                    prefix = rawname.substring(0, colonIndex);
                    localpart = rawname.substring(colonIndex + 1);
                }
                String uri = schemaDoc.fNamespaceSupport.getURI(this.fSymbolTable.addSymbol(prefix));
                if (annotationDecl.getAttributeNS(uri, localpart).length() != 0) {
                    i = i2 + 1;
                } else {
                    localStrBuffer.append(rawname).append("=\"");
                    i = i2 + 1;
                    String value = (String) annotationLocalAttrs.elementAt(i2);
                    localStrBuffer.append(processAttValue(value)).append("\" ");
                }
            }
            StringBuffer contentBuffer = new StringBuffer(contents.length() + localStrBuffer.length());
            int annotationTokenEnd = contents.indexOf(SchemaSymbols.ELT_ANNOTATION);
            if (annotationTokenEnd == -1) {
                return null;
            }
            int annotationTokenEnd2 = annotationTokenEnd + SchemaSymbols.ELT_ANNOTATION.length();
            contentBuffer.append(contents.substring(0, annotationTokenEnd2));
            contentBuffer.append(localStrBuffer.toString());
            contentBuffer.append(contents.substring(annotationTokenEnd2, contents.length()));
            String annotation = contentBuffer.toString();
            if (this.fValidateAnnotations) {
                schemaDoc.addAnnotation(new XSAnnotationInfo(annotation, annotationDecl));
            }
            return new XSAnnotationImpl(annotation, grammar);
        }
        if (this.fValidateAnnotations) {
            schemaDoc.addAnnotation(new XSAnnotationInfo(contents, annotationDecl));
        }
        return new XSAnnotationImpl(contents, grammar);
    }

    XSAnnotationImpl traverseSyntheticAnnotation(Element annotationParent, String initialContent, Object[] parentAttrs, boolean isGlobal, XSDocumentInfo schemaDoc) {
        String prefix;
        SchemaGrammar grammar = this.fSchemaHandler.getGrammar(schemaDoc.fTargetNamespace);
        Vector annotationLocalAttrs = (Vector) parentAttrs[XSAttributeChecker.ATTIDX_NONSCHEMA];
        if (annotationLocalAttrs != null && !annotationLocalAttrs.isEmpty()) {
            StringBuffer localStrBuffer = new StringBuffer(64);
            localStrBuffer.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            int i = 0;
            while (i < annotationLocalAttrs.size()) {
                int i2 = i + 1;
                String rawname = (String) annotationLocalAttrs.elementAt(i);
                int colonIndex = rawname.indexOf(58);
                if (colonIndex == -1) {
                    prefix = "";
                } else {
                    prefix = rawname.substring(0, colonIndex);
                    rawname.substring(colonIndex + 1);
                }
                schemaDoc.fNamespaceSupport.getURI(this.fSymbolTable.addSymbol(prefix));
                localStrBuffer.append(rawname).append("=\"");
                i = i2 + 1;
                String value = (String) annotationLocalAttrs.elementAt(i2);
                localStrBuffer.append(processAttValue(value)).append("\" ");
            }
            StringBuffer contentBuffer = new StringBuffer(initialContent.length() + localStrBuffer.length());
            int annotationTokenEnd = initialContent.indexOf(SchemaSymbols.ELT_ANNOTATION);
            if (annotationTokenEnd == -1) {
                return null;
            }
            int annotationTokenEnd2 = annotationTokenEnd + SchemaSymbols.ELT_ANNOTATION.length();
            contentBuffer.append(initialContent.substring(0, annotationTokenEnd2));
            contentBuffer.append(localStrBuffer.toString());
            contentBuffer.append(initialContent.substring(annotationTokenEnd2, initialContent.length()));
            String annotation = contentBuffer.toString();
            if (this.fValidateAnnotations) {
                schemaDoc.addAnnotation(new XSAnnotationInfo(annotation, annotationParent));
            }
            return new XSAnnotationImpl(annotation, grammar);
        }
        if (this.fValidateAnnotations) {
            schemaDoc.addAnnotation(new XSAnnotationInfo(initialContent, annotationParent));
        }
        return new XSAnnotationImpl(initialContent, grammar);
    }

    /* JADX INFO: loaded from: classes3.dex */
    static final class FacetInfo {
        final short fFixedFacets;
        final short fPresentFacets;
        final XSFacets facetdata;
        final Element nodeAfterFacets;

        FacetInfo(XSFacets facets, Element nodeAfterFacets, short presentFacets, short fixedFacets) {
            this.facetdata = facets;
            this.nodeAfterFacets = nodeAfterFacets;
            this.fPresentFacets = presentFacets;
            this.fFixedFacets = fixedFacets;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0046  */
    /* JADX WARN: Code duplicated, block: B:8:0x0023  */
    FacetInfo traverseFacets(Element content, XSSimpleType baseValidator, XSDocumentInfo schemaDoc) {
        Object[] attrs;
        int currentFacet;
        short facetsPresent = 0;
        short facetsFixed = 0;
        boolean hasQName = containsQName(baseValidator);
        Vector enumData = null;
        XSObjectListImpl enumAnnotations = null;
        XSObjectListImpl patternAnnotations = null;
        Vector enumNSDecls = hasQName ? new Vector() : null;
        this.xsFacets.reset();
        while (content != null) {
            String facet = DOMUtil.getLocalName(content);
            if (facet.equals(SchemaSymbols.ELT_ENUMERATION)) {
                attrs = this.fAttrChecker.checkAttributes(content, false, schemaDoc, hasQName);
                String enumVal = (String) attrs[XSAttributeChecker.ATTIDX_VALUE];
                if (enumVal == null) {
                    reportSchemaError("s4s-att-must-appear", new Object[]{SchemaSymbols.ELT_ENUMERATION, SchemaSymbols.ATT_VALUE}, content);
                    this.fAttrChecker.returnAttrArray(attrs, schemaDoc);
                    content = DOMUtil.getNextSiblingElement(content);
                } else {
                    NamespaceSupport nsDecls = (NamespaceSupport) attrs[XSAttributeChecker.ATTIDX_ENUMNSDECLS];
                    if (baseValidator.getVariety() == 1 && baseValidator.getPrimitiveKind() == 20) {
                        schemaDoc.fValidationContext.setNamespaceSupport(nsDecls);
                        Object notation = null;
                        try {
                            QName temp = (QName) fQNameDV.validate(enumVal, (ValidationContext) schemaDoc.fValidationContext, (ValidatedInfo) null);
                            notation = this.fSchemaHandler.getGlobalDecl(schemaDoc, 6, temp, content);
                        } catch (InvalidDatatypeValueException ex) {
                            reportSchemaError(ex.getKey(), ex.getArgs(), content);
                        }
                        if (notation == null) {
                            this.fAttrChecker.returnAttrArray(attrs, schemaDoc);
                            content = DOMUtil.getNextSiblingElement(content);
                        } else {
                            schemaDoc.fValidationContext.setNamespaceSupport(schemaDoc.fNamespaceSupport);
                        }
                    }
                    if (enumData == null) {
                        enumData = new Vector();
                        enumAnnotations = new XSObjectListImpl();
                    }
                    enumData.addElement(enumVal);
                    enumAnnotations.addXSObject(null);
                    if (hasQName) {
                        enumNSDecls.addElement(nsDecls);
                    }
                    Element child = DOMUtil.getFirstChildElement(content);
                    if (child != null && DOMUtil.getLocalName(child).equals(SchemaSymbols.ELT_ANNOTATION)) {
                        enumAnnotations.addXSObject(enumAnnotations.getLength() - 1, traverseAnnotationDecl(child, attrs, false, schemaDoc));
                        child = DOMUtil.getNextSiblingElement(child);
                    } else {
                        String text = DOMUtil.getSyntheticAnnotation(content);
                        if (text != null) {
                            enumAnnotations.addXSObject(enumAnnotations.getLength() - 1, traverseSyntheticAnnotation(content, text, attrs, false, schemaDoc));
                        }
                    }
                    if (child != null) {
                        reportSchemaError("s4s-elt-must-match.1", new Object[]{"enumeration", "(annotation?)", DOMUtil.getLocalName(child)}, child);
                    }
                    this.fAttrChecker.returnAttrArray(attrs, schemaDoc);
                    content = DOMUtil.getNextSiblingElement(content);
                }
            } else if (facet.equals(SchemaSymbols.ELT_PATTERN)) {
                attrs = this.fAttrChecker.checkAttributes(content, false, schemaDoc);
                String patternVal = (String) attrs[XSAttributeChecker.ATTIDX_VALUE];
                if (patternVal == null) {
                    reportSchemaError("s4s-att-must-appear", new Object[]{SchemaSymbols.ELT_PATTERN, SchemaSymbols.ATT_VALUE}, content);
                    this.fAttrChecker.returnAttrArray(attrs, schemaDoc);
                    content = DOMUtil.getNextSiblingElement(content);
                } else {
                    if (this.fPattern.length() == 0) {
                        this.fPattern.append(patternVal);
                    } else {
                        this.fPattern.append("|");
                        this.fPattern.append(patternVal);
                    }
                    Element child2 = DOMUtil.getFirstChildElement(content);
                    if (child2 != null && DOMUtil.getLocalName(child2).equals(SchemaSymbols.ELT_ANNOTATION)) {
                        if (patternAnnotations == null) {
                            patternAnnotations = new XSObjectListImpl();
                        }
                        patternAnnotations.addXSObject(traverseAnnotationDecl(child2, attrs, false, schemaDoc));
                        child2 = DOMUtil.getNextSiblingElement(child2);
                    } else {
                        String text2 = DOMUtil.getSyntheticAnnotation(content);
                        if (text2 != null) {
                            if (patternAnnotations == null) {
                                patternAnnotations = new XSObjectListImpl();
                            }
                            patternAnnotations.addXSObject(traverseSyntheticAnnotation(content, text2, attrs, false, schemaDoc));
                        }
                    }
                    if (child2 != null) {
                        reportSchemaError("s4s-elt-must-match.1", new Object[]{"pattern", "(annotation?)", DOMUtil.getLocalName(child2)}, child2);
                    }
                    this.fAttrChecker.returnAttrArray(attrs, schemaDoc);
                    content = DOMUtil.getNextSiblingElement(content);
                }
            } else {
                if (facet.equals(SchemaSymbols.ELT_MINLENGTH)) {
                    currentFacet = 2;
                } else if (facet.equals(SchemaSymbols.ELT_MAXLENGTH)) {
                    currentFacet = 4;
                } else if (facet.equals(SchemaSymbols.ELT_MAXEXCLUSIVE)) {
                    currentFacet = 64;
                } else if (facet.equals(SchemaSymbols.ELT_MAXINCLUSIVE)) {
                    currentFacet = 32;
                } else if (facet.equals(SchemaSymbols.ELT_MINEXCLUSIVE)) {
                    currentFacet = 128;
                } else if (facet.equals(SchemaSymbols.ELT_MININCLUSIVE)) {
                    currentFacet = 256;
                } else if (facet.equals(SchemaSymbols.ELT_TOTALDIGITS)) {
                    currentFacet = 512;
                } else if (facet.equals(SchemaSymbols.ELT_FRACTIONDIGITS)) {
                    currentFacet = 1024;
                } else if (facet.equals(SchemaSymbols.ELT_WHITESPACE)) {
                    currentFacet = 16;
                } else if (facet.equals(SchemaSymbols.ELT_LENGTH)) {
                    currentFacet = 1;
                } else {
                    if (enumData != null) {
                        facetsPresent = (short) (facetsPresent | XSSimpleTypeDefinition.FACET_ENUMERATION);
                        this.xsFacets.enumeration = enumData;
                        this.xsFacets.enumNSDecls = enumNSDecls;
                        this.xsFacets.enumAnnotations = enumAnnotations;
                    }
                    if (this.fPattern.length() != 0) {
                        facetsPresent = (short) (facetsPresent | 8);
                        this.xsFacets.pattern = this.fPattern.toString();
                        this.xsFacets.patternAnnotations = patternAnnotations;
                    }
                    this.fPattern.setLength(0);
                    return new FacetInfo(this.xsFacets, content, facetsPresent, facetsFixed);
                }
                attrs = this.fAttrChecker.checkAttributes(content, false, schemaDoc);
                if ((facetsPresent & currentFacet) != 0) {
                    reportSchemaError("src-single-facet-value", new Object[]{facet}, content);
                    this.fAttrChecker.returnAttrArray(attrs, schemaDoc);
                    content = DOMUtil.getNextSiblingElement(content);
                } else if (attrs[XSAttributeChecker.ATTIDX_VALUE] == null) {
                    if (content.getAttributeNodeNS(null, "value") == null) {
                        reportSchemaError("s4s-att-must-appear", new Object[]{content.getLocalName(), SchemaSymbols.ATT_VALUE}, content);
                    }
                    this.fAttrChecker.returnAttrArray(attrs, schemaDoc);
                    content = DOMUtil.getNextSiblingElement(content);
                } else {
                    facetsPresent = (short) (facetsPresent | currentFacet);
                    if (((Boolean) attrs[XSAttributeChecker.ATTIDX_FIXED]).booleanValue()) {
                        facetsFixed = (short) (facetsFixed | currentFacet);
                    }
                    switch (currentFacet) {
                        case 1:
                            this.xsFacets.length = ((XInt) attrs[XSAttributeChecker.ATTIDX_VALUE]).intValue();
                            break;
                        case 2:
                            this.xsFacets.minLength = ((XInt) attrs[XSAttributeChecker.ATTIDX_VALUE]).intValue();
                            break;
                        case 4:
                            this.xsFacets.maxLength = ((XInt) attrs[XSAttributeChecker.ATTIDX_VALUE]).intValue();
                            break;
                        case 16:
                            this.xsFacets.whiteSpace = ((XInt) attrs[XSAttributeChecker.ATTIDX_VALUE]).shortValue();
                            break;
                        case 32:
                            this.xsFacets.maxInclusive = (String) attrs[XSAttributeChecker.ATTIDX_VALUE];
                            break;
                        case 64:
                            this.xsFacets.maxExclusive = (String) attrs[XSAttributeChecker.ATTIDX_VALUE];
                            break;
                        case 128:
                            this.xsFacets.minExclusive = (String) attrs[XSAttributeChecker.ATTIDX_VALUE];
                            break;
                        case 256:
                            this.xsFacets.minInclusive = (String) attrs[XSAttributeChecker.ATTIDX_VALUE];
                            break;
                        case 512:
                            this.xsFacets.totalDigits = ((XInt) attrs[XSAttributeChecker.ATTIDX_VALUE]).intValue();
                            break;
                        case 1024:
                            this.xsFacets.fractionDigits = ((XInt) attrs[XSAttributeChecker.ATTIDX_VALUE]).intValue();
                            break;
                    }
                    Element child3 = DOMUtil.getFirstChildElement(content);
                    XSAnnotationImpl annotation = null;
                    if (child3 != null && DOMUtil.getLocalName(child3).equals(SchemaSymbols.ELT_ANNOTATION)) {
                        annotation = traverseAnnotationDecl(child3, attrs, false, schemaDoc);
                        child3 = DOMUtil.getNextSiblingElement(child3);
                    } else {
                        String text3 = DOMUtil.getSyntheticAnnotation(content);
                        if (text3 != null) {
                            annotation = traverseSyntheticAnnotation(content, text3, attrs, false, schemaDoc);
                        }
                    }
                    switch (currentFacet) {
                        case 1:
                            this.xsFacets.lengthAnnotation = annotation;
                            break;
                        case 2:
                            this.xsFacets.minLengthAnnotation = annotation;
                            break;
                        case 4:
                            this.xsFacets.maxLengthAnnotation = annotation;
                            break;
                        case 16:
                            this.xsFacets.whiteSpaceAnnotation = annotation;
                            break;
                        case 32:
                            this.xsFacets.maxInclusiveAnnotation = annotation;
                            break;
                        case 64:
                            this.xsFacets.maxExclusiveAnnotation = annotation;
                            break;
                        case 128:
                            this.xsFacets.minExclusiveAnnotation = annotation;
                            break;
                        case 256:
                            this.xsFacets.minInclusiveAnnotation = annotation;
                            break;
                        case 512:
                            this.xsFacets.totalDigitsAnnotation = annotation;
                            break;
                        case 1024:
                            this.xsFacets.fractionDigitsAnnotation = annotation;
                            break;
                    }
                    if (child3 != null) {
                        reportSchemaError("s4s-elt-must-match.1", new Object[]{facet, "(annotation?)", DOMUtil.getLocalName(child3)}, child3);
                    }
                    this.fAttrChecker.returnAttrArray(attrs, schemaDoc);
                    content = DOMUtil.getNextSiblingElement(content);
                }
            }
        }
        if (enumData != null) {
            facetsPresent = (short) (facetsPresent | XSSimpleTypeDefinition.FACET_ENUMERATION);
            this.xsFacets.enumeration = enumData;
            this.xsFacets.enumNSDecls = enumNSDecls;
            this.xsFacets.enumAnnotations = enumAnnotations;
        }
        if (this.fPattern.length() != 0) {
            facetsPresent = (short) (facetsPresent | 8);
            this.xsFacets.pattern = this.fPattern.toString();
            this.xsFacets.patternAnnotations = patternAnnotations;
        }
        this.fPattern.setLength(0);
        return new FacetInfo(this.xsFacets, content, facetsPresent, facetsFixed);
    }

    private boolean containsQName(XSSimpleType type) {
        if (type.getVariety() == 1) {
            short primitive = type.getPrimitiveKind();
            return primitive == 18 || primitive == 20;
        }
        if (type.getVariety() == 2) {
            return containsQName((XSSimpleType) type.getItemType());
        }
        if (type.getVariety() == 3) {
            XSObjectList members = type.getMemberTypes();
            for (int i = 0; i < members.getLength(); i++) {
                if (containsQName((XSSimpleType) members.item(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    Element traverseAttrsAndAttrGrps(Element firstAttr, XSAttributeGroupDecl attrGrp, XSDocumentInfo schemaDoc, SchemaGrammar grammar, XSComplexTypeDecl enclosingCT) {
        Element child = firstAttr;
        while (child != null) {
            String childName = DOMUtil.getLocalName(child);
            if (childName.equals(SchemaSymbols.ELT_ATTRIBUTE)) {
                XSAttributeUseImpl tempAttrUse = this.fSchemaHandler.fAttributeTraverser.traverseLocal(child, schemaDoc, grammar, enclosingCT);
                if (tempAttrUse != null) {
                    if (tempAttrUse.fUse == 2) {
                        attrGrp.addAttributeUse(tempAttrUse);
                    } else {
                        XSAttributeUse otherUse = attrGrp.getAttributeUseNoProhibited(tempAttrUse.fAttrDecl.getNamespace(), tempAttrUse.fAttrDecl.getName());
                        if (otherUse == null) {
                            String idName = attrGrp.addAttributeUse(tempAttrUse);
                            if (idName != null) {
                                String code = enclosingCT == null ? "ag-props-correct.3" : "ct-props-correct.5";
                                String name = enclosingCT == null ? attrGrp.fName : enclosingCT.getName();
                                reportSchemaError(code, new Object[]{name, tempAttrUse.fAttrDecl.getName(), idName}, child);
                            }
                        } else if (otherUse != tempAttrUse) {
                            String code2 = enclosingCT == null ? "ag-props-correct.2" : "ct-props-correct.4";
                            String name2 = enclosingCT == null ? attrGrp.fName : enclosingCT.getName();
                            reportSchemaError(code2, new Object[]{name2, tempAttrUse.fAttrDecl.getName()}, child);
                        }
                    }
                }
            } else {
                if (!childName.equals(SchemaSymbols.ELT_ATTRIBUTEGROUP)) {
                    break;
                }
                XSAttributeGroupDecl tempAttrGrp = this.fSchemaHandler.fAttributeGroupTraverser.traverseLocal(child, schemaDoc, grammar);
                if (tempAttrGrp != null) {
                    XSObjectList attrUseS = tempAttrGrp.getAttributeUses();
                    int attrCount = attrUseS.getLength();
                    for (int i = 0; i < attrCount; i++) {
                        XSAttributeUseImpl oneAttrUse = (XSAttributeUseImpl) attrUseS.item(i);
                        if (oneAttrUse.fUse == 2) {
                            attrGrp.addAttributeUse(oneAttrUse);
                        } else {
                            XSAttributeUse otherUse2 = attrGrp.getAttributeUseNoProhibited(oneAttrUse.fAttrDecl.getNamespace(), oneAttrUse.fAttrDecl.getName());
                            if (otherUse2 == null) {
                                String idName2 = attrGrp.addAttributeUse(oneAttrUse);
                                if (idName2 != null) {
                                    String code3 = enclosingCT == null ? "ag-props-correct.3" : "ct-props-correct.5";
                                    String name3 = enclosingCT == null ? attrGrp.fName : enclosingCT.getName();
                                    reportSchemaError(code3, new Object[]{name3, oneAttrUse.fAttrDecl.getName(), idName2}, child);
                                }
                            } else if (oneAttrUse != otherUse2) {
                                String code4 = enclosingCT == null ? "ag-props-correct.2" : "ct-props-correct.4";
                                String name4 = enclosingCT == null ? attrGrp.fName : enclosingCT.getName();
                                reportSchemaError(code4, new Object[]{name4, oneAttrUse.fAttrDecl.getName()}, child);
                            }
                        }
                    }
                    if (tempAttrGrp.fAttributeWC != null) {
                        if (attrGrp.fAttributeWC == null) {
                            attrGrp.fAttributeWC = tempAttrGrp.fAttributeWC;
                        } else {
                            attrGrp.fAttributeWC = attrGrp.fAttributeWC.performIntersectionWith(tempAttrGrp.fAttributeWC, attrGrp.fAttributeWC.fProcessContents);
                            if (attrGrp.fAttributeWC == null) {
                                String code5 = enclosingCT == null ? "src-attribute_group.2" : "src-ct.4";
                                String name5 = enclosingCT == null ? attrGrp.fName : enclosingCT.getName();
                                reportSchemaError(code5, new Object[]{name5}, child);
                            }
                        }
                    }
                }
            }
            child = DOMUtil.getNextSiblingElement(child);
        }
        if (child != null && DOMUtil.getLocalName(child).equals(SchemaSymbols.ELT_ANYATTRIBUTE)) {
            XSWildcardDecl tempAttrWC = this.fSchemaHandler.fWildCardTraverser.traverseAnyAttribute(child, schemaDoc, grammar);
            if (attrGrp.fAttributeWC == null) {
                attrGrp.fAttributeWC = tempAttrWC;
            } else {
                attrGrp.fAttributeWC = tempAttrWC.performIntersectionWith(attrGrp.fAttributeWC, tempAttrWC.fProcessContents);
                if (attrGrp.fAttributeWC == null) {
                    String code6 = enclosingCT == null ? "src-attribute_group.2" : "src-ct.4";
                    String name6 = enclosingCT == null ? attrGrp.fName : enclosingCT.getName();
                    reportSchemaError(code6, new Object[]{name6}, child);
                }
            }
            return DOMUtil.getNextSiblingElement(child);
        }
        return child;
    }

    void reportSchemaError(String key, Object[] args, Element ele) {
        this.fSchemaHandler.reportSchemaError(key, args, ele);
    }

    void checkNotationType(String refName, XSTypeDefinition typeDecl, Element elem) {
        if (typeDecl.getTypeCategory() == 16 && ((XSSimpleType) typeDecl).getVariety() == 1 && ((XSSimpleType) typeDecl).getPrimitiveKind() == 20 && (((XSSimpleType) typeDecl).getDefinedFacets() & XSSimpleTypeDefinition.FACET_ENUMERATION) == 0) {
            reportSchemaError("enumeration-required-notation", new Object[]{typeDecl.getName(), refName, DOMUtil.getLocalName(elem)}, elem);
        }
    }

    protected XSParticleDecl checkOccurrences(XSParticleDecl particle, String particleName, Element parent, int allContextFlags, long defaultVals) {
        int min = particle.fMinOccurs;
        int max = particle.fMaxOccurs;
        boolean defaultMin = (((long) (1 << XSAttributeChecker.ATTIDX_MINOCCURS)) & defaultVals) != 0;
        boolean defaultMax = (((long) (1 << XSAttributeChecker.ATTIDX_MAXOCCURS)) & defaultVals) != 0;
        boolean processingAllEl = (allContextFlags & 1) != 0;
        boolean processingAllGP = (allContextFlags & 8) != 0;
        boolean groupRefWithAll = (allContextFlags & 2) != 0;
        boolean isGroupChild = (allContextFlags & 4) != 0;
        if (isGroupChild) {
            if (!defaultMin) {
                Object[] args = {particleName, "minOccurs"};
                reportSchemaError("s4s-att-not-allowed", args, parent);
                min = 1;
            }
            if (!defaultMax) {
                Object[] args2 = {particleName, "maxOccurs"};
                reportSchemaError("s4s-att-not-allowed", args2, parent);
                max = 1;
            }
        }
        if (min == 0 && max == 0) {
            particle.fType = (short) 0;
            return null;
        }
        if (processingAllEl) {
            if (max != 1) {
                Object[] objArr = new Object[2];
                objArr[0] = max == -1 ? SchemaSymbols.ATTVAL_UNBOUNDED : Integer.toString(max);
                objArr[1] = ((XSElementDecl) particle.fValue).getName();
                reportSchemaError("cos-all-limited.2", objArr, parent);
                max = 1;
                if (min > 1) {
                    min = 1;
                }
            }
        } else if ((processingAllGP || groupRefWithAll) && max != 1) {
            reportSchemaError("cos-all-limited.1.2", null, parent);
            if (min > 1) {
                min = 1;
            }
            max = 1;
        }
        particle.fMinOccurs = min;
        particle.fMaxOccurs = max;
        return particle;
    }

    private static String processAttValue(String original) {
        int length = original.length();
        for (int i = 0; i < length; i++) {
            char currChar = original.charAt(i);
            if (currChar == '\"' || currChar == '<' || currChar == '&' || currChar == '\t' || currChar == '\n' || currChar == '\r') {
                return escapeAttValue(original, i);
            }
        }
        return original;
    }

    private static String escapeAttValue(String original, int from) {
        int length = original.length();
        StringBuffer newVal = new StringBuffer(length);
        newVal.append(original.substring(0, from));
        for (int i = from; i < length; i++) {
            char currChar = original.charAt(i);
            if (currChar == '\"') {
                newVal.append("&quot;");
            } else if (currChar == '<') {
                newVal.append("&lt;");
            } else if (currChar == '&') {
                newVal.append("&amp;");
            } else if (currChar == '\t') {
                newVal.append("&#x9;");
            } else if (currChar == '\n') {
                newVal.append("&#xA;");
            } else if (currChar == '\r') {
                newVal.append("&#xD;");
            } else {
                newVal.append(currChar);
            }
        }
        return newVal.toString();
    }
}
