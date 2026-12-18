package mf.org.apache.xerces.impl.validation;

import java.util.HashMap;
import java.util.Locale;
import mf.org.apache.xerces.impl.dv.ValidationContext;
import mf.org.apache.xerces.util.SymbolTable;
import mf.org.apache.xerces.xni.NamespaceContext;

/* JADX INFO: loaded from: classes2.dex */
public class ValidationState implements ValidationContext {
    private static final Object fNullValue = new Object();
    private boolean fExtraChecking = true;
    private boolean fFacetChecking = true;
    private boolean fNormalize = true;
    private boolean fNamespaces = true;
    private EntityState fEntityState = null;
    private NamespaceContext fNamespaceContext = null;
    private SymbolTable fSymbolTable = null;
    private Locale fLocale = null;
    private final HashMap fIdTable = new HashMap();
    private final HashMap fIdRefTable = new HashMap();

    public void setExtraChecking(boolean newValue) {
        this.fExtraChecking = newValue;
    }

    public void setFacetChecking(boolean newValue) {
        this.fFacetChecking = newValue;
    }

    public void setNormalizationRequired(boolean newValue) {
        this.fNormalize = newValue;
    }

    public void setUsingNamespaces(boolean newValue) {
        this.fNamespaces = newValue;
    }

    public void setEntityState(EntityState state) {
        this.fEntityState = state;
    }

    public void setNamespaceSupport(NamespaceContext namespace) {
        this.fNamespaceContext = namespace;
    }

    public void setSymbolTable(SymbolTable sTable) {
        this.fSymbolTable = sTable;
    }

    public String checkIDRefID() {
        for (String key : this.fIdRefTable.keySet()) {
            if (!this.fIdTable.containsKey(key)) {
                return key;
            }
        }
        return null;
    }

    public void reset() {
        this.fExtraChecking = true;
        this.fFacetChecking = true;
        this.fNamespaces = true;
        this.fIdTable.clear();
        this.fIdRefTable.clear();
        this.fEntityState = null;
        this.fNamespaceContext = null;
        this.fSymbolTable = null;
    }

    public void resetIDTables() {
        this.fIdTable.clear();
        this.fIdRefTable.clear();
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean needExtraChecking() {
        return this.fExtraChecking;
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean needFacetChecking() {
        return this.fFacetChecking;
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean needToNormalize() {
        return this.fNormalize;
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean useNamespaces() {
        return this.fNamespaces;
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean isEntityDeclared(String name) {
        if (this.fEntityState != null) {
            return this.fEntityState.isEntityDeclared(getSymbol(name));
        }
        return false;
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean isEntityUnparsed(String name) {
        if (this.fEntityState != null) {
            return this.fEntityState.isEntityUnparsed(getSymbol(name));
        }
        return false;
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean isIdDeclared(String name) {
        return this.fIdTable.containsKey(name);
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public void addId(String name) {
        this.fIdTable.put(name, fNullValue);
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public void addIdRef(String name) {
        this.fIdRefTable.put(name, fNullValue);
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public String getSymbol(String symbol) {
        return this.fSymbolTable != null ? this.fSymbolTable.addSymbol(symbol) : symbol.intern();
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public String getURI(String prefix) {
        if (this.fNamespaceContext != null) {
            return this.fNamespaceContext.getURI(prefix);
        }
        return null;
    }

    public void setLocale(Locale locale) {
        this.fLocale = locale;
    }

    @Override // mf.org.apache.xerces.impl.dv.ValidationContext
    public Locale getLocale() {
        return this.fLocale;
    }
}
