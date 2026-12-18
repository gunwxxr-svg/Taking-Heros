package org.springframework.core;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes3.dex */
public interface ParameterNameDiscoverer {
    String[] getParameterNames(Constructor<?> constructor);

    String[] getParameterNames(Method method);
}
