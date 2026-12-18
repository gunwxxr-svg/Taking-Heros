package mf.org.apache.xerces.impl.dv.xs;

import mf.org.apache.xerces.impl.dv.DatatypeException;
import mf.org.apache.xerces.impl.dv.InvalidDatatypeFacetException;
import mf.org.apache.xerces.impl.dv.InvalidDatatypeValueException;
import mf.org.apache.xerces.impl.dv.ValidatedInfo;
import mf.org.apache.xerces.impl.dv.ValidationContext;
import mf.org.apache.xerces.impl.dv.XSFacets;
import mf.org.apache.xerces.impl.dv.XSSimpleType;
import mf.org.apache.xerces.xs.StringList;
import mf.org.apache.xerces.xs.XSNamespaceItem;
import mf.org.apache.xerces.xs.XSObject;
import mf.org.apache.xerces.xs.XSObjectList;
import mf.org.apache.xerces.xs.XSSimpleTypeDefinition;
import mf.org.apache.xerces.xs.XSTypeDefinition;

/* JADX INFO: loaded from: classes2.dex */
public class XSSimpleTypeDelegate implements XSSimpleType {
    protected final XSSimpleType type;

    public XSSimpleTypeDelegate(XSSimpleType type) {
        if (type == null) {
            throw new NullPointerException();
        }
        this.type = type;
    }

    public XSSimpleType getWrappedXSSimpleType() {
        return this.type;
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public XSObjectList getAnnotations() {
        return this.type.getAnnotations();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public boolean getBounded() {
        return this.type.getBounded();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public short getBuiltInKind() {
        return this.type.getBuiltInKind();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public short getDefinedFacets() {
        return this.type.getDefinedFacets();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public XSObjectList getFacets() {
        return this.type.getFacets();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public XSObject getFacet(int facetType) {
        return this.type.getFacet(facetType);
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public boolean getFinite() {
        return this.type.getFinite();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public short getFixedFacets() {
        return this.type.getFixedFacets();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public XSSimpleTypeDefinition getItemType() {
        return this.type.getItemType();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public StringList getLexicalEnumeration() {
        return this.type.getLexicalEnumeration();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public String getLexicalFacetValue(short facetName) {
        return this.type.getLexicalFacetValue(facetName);
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public StringList getLexicalPattern() {
        return this.type.getLexicalPattern();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public XSObjectList getMemberTypes() {
        return this.type.getMemberTypes();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public XSObjectList getMultiValueFacets() {
        return this.type.getMultiValueFacets();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public boolean getNumeric() {
        return this.type.getNumeric();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public short getOrdered() {
        return this.type.getOrdered();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public XSSimpleTypeDefinition getPrimitiveType() {
        return this.type.getPrimitiveType();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public short getVariety() {
        return this.type.getVariety();
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public boolean isDefinedFacet(short facetName) {
        return this.type.isDefinedFacet(facetName);
    }

    @Override // mf.org.apache.xerces.xs.XSSimpleTypeDefinition
    public boolean isFixedFacet(short facetName) {
        return this.type.isFixedFacet(facetName);
    }

    @Override // mf.org.apache.xerces.xs.XSTypeDefinition
    public boolean derivedFrom(String namespace, String name, short derivationMethod) {
        return this.type.derivedFrom(namespace, name, derivationMethod);
    }

    @Override // mf.org.apache.xerces.xs.XSTypeDefinition
    public boolean derivedFromType(XSTypeDefinition ancestorType, short derivationMethod) {
        return this.type.derivedFromType(ancestorType, derivationMethod);
    }

    @Override // mf.org.apache.xerces.xs.XSTypeDefinition
    public boolean getAnonymous() {
        return this.type.getAnonymous();
    }

    @Override // mf.org.apache.xerces.xs.XSTypeDefinition
    public XSTypeDefinition getBaseType() {
        return this.type.getBaseType();
    }

    @Override // mf.org.apache.xerces.xs.XSTypeDefinition
    public short getFinal() {
        return this.type.getFinal();
    }

    @Override // mf.org.apache.xerces.xs.XSTypeDefinition
    public short getTypeCategory() {
        return this.type.getTypeCategory();
    }

    @Override // mf.org.apache.xerces.xs.XSTypeDefinition
    public boolean isFinal(short restriction) {
        return this.type.isFinal(restriction);
    }

    @Override // mf.org.apache.xerces.xs.XSObject
    public String getName() {
        return this.type.getName();
    }

    @Override // mf.org.apache.xerces.xs.XSObject
    public String getNamespace() {
        return this.type.getNamespace();
    }

    @Override // mf.org.apache.xerces.xs.XSObject
    public XSNamespaceItem getNamespaceItem() {
        return this.type.getNamespaceItem();
    }

    @Override // mf.org.apache.xerces.xs.XSObject
    public short getType() {
        return this.type.getType();
    }

    @Override // mf.org.apache.xerces.impl.dv.XSSimpleType
    public void applyFacets(XSFacets facets, short presentFacet, short fixedFacet, ValidationContext context) throws InvalidDatatypeFacetException {
        this.type.applyFacets(facets, presentFacet, fixedFacet, context);
    }

    @Override // mf.org.apache.xerces.impl.dv.XSSimpleType
    public short getPrimitiveKind() {
        return this.type.getPrimitiveKind();
    }

    @Override // mf.org.apache.xerces.impl.dv.XSSimpleType
    public short getWhitespace() throws DatatypeException {
        return this.type.getWhitespace();
    }

    @Override // mf.org.apache.xerces.impl.dv.XSSimpleType
    public boolean isEqual(Object value1, Object value2) {
        return this.type.isEqual(value1, value2);
    }

    @Override // mf.org.apache.xerces.impl.dv.XSSimpleType
    public boolean isIDType() {
        return this.type.isIDType();
    }

    @Override // mf.org.apache.xerces.impl.dv.XSSimpleType
    public void validate(ValidationContext context, ValidatedInfo validatedInfo) throws InvalidDatatypeValueException {
        this.type.validate(context, validatedInfo);
    }

    @Override // mf.org.apache.xerces.impl.dv.XSSimpleType
    public Object validate(String content, ValidationContext context, ValidatedInfo validatedInfo) throws InvalidDatatypeValueException {
        return this.type.validate(content, context, validatedInfo);
    }

    @Override // mf.org.apache.xerces.impl.dv.XSSimpleType
    public Object validate(Object content, ValidationContext context, ValidatedInfo validatedInfo) throws InvalidDatatypeValueException {
        return this.type.validate(content, context, validatedInfo);
    }

    public String toString() {
        return this.type.toString();
    }
}
