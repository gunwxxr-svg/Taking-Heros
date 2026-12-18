package mf.org.apache.xerces.jaxp.validation;

import java.util.HashMap;
import mf.javax.xml.validation.Schema;
import mf.javax.xml.validation.Validator;
import mf.javax.xml.validation.ValidatorHandler;

/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractXMLSchema extends Schema implements XSGrammarPoolContainer {
    private final HashMap fFeatures = new HashMap();

    @Override // mf.javax.xml.validation.Schema
    public final Validator newValidator() {
        return new ValidatorImpl(this);
    }

    @Override // mf.javax.xml.validation.Schema
    public final ValidatorHandler newValidatorHandler() {
        return new ValidatorHandlerImpl(this);
    }

    @Override // mf.org.apache.xerces.jaxp.validation.XSGrammarPoolContainer
    public final Boolean getFeature(String featureId) {
        return (Boolean) this.fFeatures.get(featureId);
    }

    final void setFeature(String featureId, boolean state) {
        this.fFeatures.put(featureId, state ? Boolean.TRUE : Boolean.FALSE);
    }
}
