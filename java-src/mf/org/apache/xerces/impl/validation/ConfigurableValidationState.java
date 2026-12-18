package mf.org.apache.xerces.impl.validation;

/* JADX INFO: loaded from: classes2.dex */
public final class ConfigurableValidationState extends ValidationState {
    private boolean fIdIdrefChecking = true;
    private boolean fUnparsedEntityChecking = true;

    public void setIdIdrefChecking(boolean setting) {
        this.fIdIdrefChecking = setting;
    }

    public void setUnparsedEntityChecking(boolean setting) {
        this.fUnparsedEntityChecking = setting;
    }

    @Override // mf.org.apache.xerces.impl.validation.ValidationState
    public String checkIDRefID() {
        if (this.fIdIdrefChecking) {
            return super.checkIDRefID();
        }
        return null;
    }

    @Override // mf.org.apache.xerces.impl.validation.ValidationState, mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean isIdDeclared(String name) {
        if (this.fIdIdrefChecking) {
            return super.isIdDeclared(name);
        }
        return false;
    }

    @Override // mf.org.apache.xerces.impl.validation.ValidationState, mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean isEntityDeclared(String name) {
        if (this.fUnparsedEntityChecking) {
            return super.isEntityDeclared(name);
        }
        return true;
    }

    @Override // mf.org.apache.xerces.impl.validation.ValidationState, mf.org.apache.xerces.impl.dv.ValidationContext
    public boolean isEntityUnparsed(String name) {
        if (this.fUnparsedEntityChecking) {
            return super.isEntityUnparsed(name);
        }
        return true;
    }

    @Override // mf.org.apache.xerces.impl.validation.ValidationState, mf.org.apache.xerces.impl.dv.ValidationContext
    public void addId(String name) {
        if (this.fIdIdrefChecking) {
            super.addId(name);
        }
    }

    @Override // mf.org.apache.xerces.impl.validation.ValidationState, mf.org.apache.xerces.impl.dv.ValidationContext
    public void addIdRef(String name) {
        if (this.fIdIdrefChecking) {
            super.addIdRef(name);
        }
    }
}
