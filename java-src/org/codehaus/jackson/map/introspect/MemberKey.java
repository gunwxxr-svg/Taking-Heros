package org.codehaus.jackson.map.introspect;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class MemberKey {
    static final Class<?>[] NO_CLASSES = null;
    final Class<?>[] _argTypes;
    final String _name;

    static {
        Logger.d("FasterXMLJackson|SafeDK: Execution> Lorg/codehaus/jackson/map/introspect/MemberKey;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.fasterxml.jackson")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.fasterxml.jackson", "Lorg/codehaus/jackson/map/introspect/MemberKey;-><clinit>()V");
            safedk_MemberKey_clinit_f5699833f54b2fb89f6633f926280fef();
            startTimeStats.stopMeasure("Lorg/codehaus/jackson/map/introspect/MemberKey;-><clinit>()V");
        }
    }

    static void safedk_MemberKey_clinit_f5699833f54b2fb89f6633f926280fef() {
        NO_CLASSES = new Class[0];
    }

    public MemberKey(Method m) {
        this(m.getName(), m.getParameterTypes());
    }

    public MemberKey(Constructor<?> ctor) {
        this("", ctor.getParameterTypes());
    }

    public MemberKey(String name, Class<?>[] argTypes) {
        this._name = name;
        this._argTypes = argTypes == null ? NO_CLASSES : argTypes;
    }

    public String toString() {
        return this._name + "(" + this._argTypes.length + "-args)";
    }

    public int hashCode() {
        return this._name.hashCode() + this._argTypes.length;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o != null && o.getClass() == getClass()) {
            MemberKey other = (MemberKey) o;
            if (!this._name.equals(other._name)) {
                return false;
            }
            Class<?>[] otherArgs = other._argTypes;
            int len = this._argTypes.length;
            if (otherArgs.length != len) {
                return false;
            }
            for (int i = 0; i < len; i++) {
                Class<?> type1 = otherArgs[i];
                Class<?> type2 = this._argTypes[i];
                if (type1 != type2 && !type1.isAssignableFrom(type2) && !type2.isAssignableFrom(type1)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
