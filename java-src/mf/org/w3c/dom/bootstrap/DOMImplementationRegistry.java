package mf.org.w3c.dom.bootstrap;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.StringTokenizer;
import java.util.Vector;
import mf.org.w3c.dom.DOMImplementation;
import mf.org.w3c.dom.DOMImplementationList;
import mf.org.w3c.dom.DOMImplementationSource;

/* JADX INFO: loaded from: classes4.dex */
public final class DOMImplementationRegistry {
    private static final String DEFAULT_DOM_IMPLEMENTATION_SOURCE = "mf.org.apache.xerces.dom.DOMXSImplementationSourceImpl";
    private static final int DEFAULT_LINE_LENGTH = 80;
    public static final String PROPERTY = "org.w3c.dom.DOMImplementationSourceList";
    private Vector sources;

    private DOMImplementationRegistry(Vector srcs) {
        this.sources = srcs;
    }

    public static DOMImplementationRegistry newInstance() throws IllegalAccessException, InstantiationException, ClassNotFoundException, ClassCastException {
        Class<?> cls;
        Vector sources = new Vector();
        ClassLoader classLoader = getClassLoader();
        String p = getSystemProperty(PROPERTY);
        if (p == null || p.length() == 0) {
            p = getServiceValue(classLoader);
        }
        if (p == null) {
            p = DEFAULT_DOM_IMPLEMENTATION_SOURCE;
        }
        if (p != null) {
            StringTokenizer st = new StringTokenizer(p);
            while (st.hasMoreTokens()) {
                String sourceName = st.nextToken();
                if (classLoader != null) {
                    cls = classLoader.loadClass(sourceName);
                } else {
                    cls = Class.forName(sourceName);
                }
                DOMImplementationSource source = (DOMImplementationSource) cls.newInstance();
                sources.addElement(source);
            }
        }
        return new DOMImplementationRegistry(sources);
    }

    public DOMImplementation getDOMImplementation(String features) {
        int size = this.sources.size();
        for (int i = 0; i < size; i++) {
            DOMImplementationSource source = (DOMImplementationSource) this.sources.elementAt(i);
            DOMImplementation impl = source.getDOMImplementation(features);
            if (impl != null) {
                return impl;
            }
        }
        return null;
    }

    public DOMImplementationList getDOMImplementationList(String features) {
        final Vector implementations = new Vector();
        int size = this.sources.size();
        for (int i = 0; i < size; i++) {
            DOMImplementationSource source = (DOMImplementationSource) this.sources.elementAt(i);
            DOMImplementationList impls = source.getDOMImplementationList(features);
            for (int j = 0; j < impls.getLength(); j++) {
                DOMImplementation impl = impls.item(j);
                implementations.addElement(impl);
            }
        }
        return new DOMImplementationList() { // from class: mf.org.w3c.dom.bootstrap.DOMImplementationRegistry.1
            @Override // mf.org.w3c.dom.DOMImplementationList
            public DOMImplementation item(int index) {
                if (index < 0 || index >= implementations.size()) {
                    return null;
                }
                try {
                    return (DOMImplementation) implementations.elementAt(index);
                } catch (ArrayIndexOutOfBoundsException e) {
                    return null;
                }
            }

            @Override // mf.org.w3c.dom.DOMImplementationList
            public int getLength() {
                return implementations.size();
            }
        };
    }

    public void addSource(DOMImplementationSource s) {
        if (s == null) {
            throw new NullPointerException();
        }
        if (!this.sources.contains(s)) {
            this.sources.addElement(s);
        }
    }

    private static ClassLoader getClassLoader() {
        try {
            ClassLoader contextClassLoader = getContextClassLoader();
            if (contextClassLoader != null) {
                return contextClassLoader;
            }
            return DOMImplementationRegistry.class.getClassLoader();
        } catch (Exception e) {
            return DOMImplementationRegistry.class.getClassLoader();
        }
    }

    private static String getServiceValue(ClassLoader classLoader) {
        BufferedReader rd;
        try {
            InputStream is = getResourceAsStream(classLoader, "META-INF/services/org.w3c.dom.DOMImplementationSourceList");
            if (is != null) {
                try {
                    rd = new BufferedReader(new InputStreamReader(is, "UTF-8"), 80);
                } catch (UnsupportedEncodingException e) {
                    rd = new BufferedReader(new InputStreamReader(is), 80);
                }
                try {
                    String serviceValue = rd.readLine();
                    rd.close();
                    if (serviceValue != null && serviceValue.length() > 0) {
                        return serviceValue;
                    }
                } catch (Throwable th) {
                    rd.close();
                    throw th;
                }
            }
            return null;
        } catch (Exception e2) {
            return null;
        }
    }

    private static boolean isJRE11() {
        try {
            Class.forName("java.security.AccessController");
            return false;
        } catch (Exception e) {
            return true;
        }
    }

    private static ClassLoader getContextClassLoader() {
        if (isJRE11()) {
            return null;
        }
        return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: mf.org.w3c.dom.bootstrap.DOMImplementationRegistry.2
            @Override // java.security.PrivilegedAction
            public Object run() {
                try {
                    ClassLoader classLoader = Thread.currentThread().getContextClassLoader();
                    return classLoader;
                } catch (SecurityException e) {
                    return null;
                }
            }
        });
    }

    private static String getSystemProperty(final String name) {
        if (isJRE11()) {
            return System.getProperty(name);
        }
        return (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: mf.org.w3c.dom.bootstrap.DOMImplementationRegistry.3
            @Override // java.security.PrivilegedAction
            public Object run() {
                return System.getProperty(name);
            }
        });
    }

    private static InputStream getResourceAsStream(final ClassLoader classLoader, final String name) {
        if (isJRE11()) {
            if (classLoader == null) {
                return ClassLoader.getSystemResourceAsStream(name);
            }
            return classLoader.getResourceAsStream(name);
        }
        return (InputStream) AccessController.doPrivileged(new PrivilegedAction() { // from class: mf.org.w3c.dom.bootstrap.DOMImplementationRegistry.4
            @Override // java.security.PrivilegedAction
            public Object run() {
                if (classLoader == null) {
                    InputStream ris = ClassLoader.getSystemResourceAsStream(name);
                    return ris;
                }
                InputStream ris2 = classLoader.getResourceAsStream(name);
                return ris2;
            }
        });
    }
}
