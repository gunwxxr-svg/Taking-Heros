package org.codehaus.jackson.map.deser.std;

import java.io.IOException;
import mf.org.apache.xerces.impl.xs.SchemaSymbols;
import org.codehaus.jackson.JsonParser;
import org.codehaus.jackson.JsonToken;
import org.codehaus.jackson.map.DeserializationContext;
import org.codehaus.jackson.map.annotate.JacksonStdImpl;

/* JADX INFO: loaded from: classes.dex */
@JacksonStdImpl
public class ClassDeserializer extends StdScalarDeserializer<Class<?>> {
    public ClassDeserializer() {
        super((Class<?>) Class.class);
    }

    @Override // org.codehaus.jackson.map.JsonDeserializer
    public Class<?> deserialize(JsonParser jp, DeserializationContext ctxt) throws IOException {
        JsonToken curr = jp.getCurrentToken();
        if (curr == JsonToken.VALUE_STRING) {
            String className = jp.getText();
            if (className.indexOf(46) < 0) {
                if (SchemaSymbols.ATTVAL_INT.equals(className)) {
                    return Integer.TYPE;
                }
                if (SchemaSymbols.ATTVAL_LONG.equals(className)) {
                    return Long.TYPE;
                }
                if (SchemaSymbols.ATTVAL_FLOAT.equals(className)) {
                    return Float.TYPE;
                }
                if (SchemaSymbols.ATTVAL_DOUBLE.equals(className)) {
                    return Double.TYPE;
                }
                if (SchemaSymbols.ATTVAL_BOOLEAN.equals(className)) {
                    return Boolean.TYPE;
                }
                if (SchemaSymbols.ATTVAL_BYTE.equals(className)) {
                    return Byte.TYPE;
                }
                if ("char".equals(className)) {
                    return Character.TYPE;
                }
                if (SchemaSymbols.ATTVAL_SHORT.equals(className)) {
                    return Short.TYPE;
                }
                if ("void".equals(className)) {
                    return Void.TYPE;
                }
            }
            try {
                return Class.forName(jp.getText());
            } catch (ClassNotFoundException e) {
                throw ctxt.instantiationException(this._valueClass, e);
            }
        }
        throw ctxt.mappingException(this._valueClass, curr);
    }
}
