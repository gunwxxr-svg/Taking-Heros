package org.codehaus.jackson.map.deser.impl;

import java.io.IOException;
import org.codehaus.jackson.map.deser.SettableAnyProperty;
import org.codehaus.jackson.map.deser.SettableBeanProperty;

/* JADX INFO: loaded from: classes3.dex */
public abstract class PropertyValue {
    public final PropertyValue next;
    public final Object value;

    public abstract void assign(Object obj) throws IOException;

    protected PropertyValue(PropertyValue next, Object value) {
        this.next = next;
        this.value = value;
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class Regular extends PropertyValue {
        final SettableBeanProperty _property;

        public Regular(PropertyValue next, Object value, SettableBeanProperty prop) {
            super(next, value);
            this._property = prop;
        }

        @Override // org.codehaus.jackson.map.deser.impl.PropertyValue
        public void assign(Object bean) throws IOException {
            this._property.set(bean, this.value);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class Any extends PropertyValue {
        final SettableAnyProperty _property;
        final String _propertyName;

        public Any(PropertyValue next, Object value, SettableAnyProperty prop, String propName) {
            super(next, value);
            this._property = prop;
            this._propertyName = propName;
        }

        @Override // org.codehaus.jackson.map.deser.impl.PropertyValue
        public void assign(Object bean) throws Exception {
            this._property.set(bean, this._propertyName, this.value);
        }
    }

    static final class Map extends PropertyValue {
        final Object _key;

        public Map(PropertyValue next, Object value, Object key) {
            super(next, value);
            this._key = key;
        }

        @Override // org.codehaus.jackson.map.deser.impl.PropertyValue
        public void assign(Object bean) throws IOException {
            ((java.util.Map) bean).put(this._key, this.value);
        }
    }
}
