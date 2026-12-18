package mf.javax.xml.validation;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Schema {
    public abstract Validator newValidator();

    public abstract ValidatorHandler newValidatorHandler();

    protected Schema() {
    }
}
