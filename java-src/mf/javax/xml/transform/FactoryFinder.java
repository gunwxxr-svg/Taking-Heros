package mf.javax.xml.transform;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.Properties;

/* JADX INFO: loaded from: classes4.dex */
class FactoryFinder {
    private static boolean debug;
    static Properties cacheProps = new Properties();
    static volatile boolean firstTime = true;
    static SecuritySupport ss = new SecuritySupport();

    FactoryFinder() {
    }

    static {
        debug = false;
        try {
            String val = ss.getSystemProperty("jaxp.debug");
            debug = (val == null || "false".equals(val)) ? false : true;
        } catch (SecurityException e) {
            debug = false;
        }
    }

    private static void dPrint(String msg) {
        if (debug) {
            System.err.println("JAXP: " + msg);
        }
    }

    private static Class getProviderClass(String className, ClassLoader cl, boolean doFallback, boolean useBSClsLoader) throws ClassNotFoundException {
        try {
            if (cl == null) {
                if (useBSClsLoader) {
                    return Class.forName(className, true, FactoryFinder.class.getClassLoader());
                }
                ClassLoader cl2 = ss.getContextClassLoader();
                if (cl2 == null) {
                    throw new ClassNotFoundException();
                }
                return cl2.loadClass(className);
            }
            return cl.loadClass(className);
        } catch (ClassNotFoundException e1) {
            if (doFallback) {
                return Class.forName(className, true, FactoryFinder.class.getClassLoader());
            }
            throw e1;
        }
    }

    static Object newInstance(String className, ClassLoader cl, boolean doFallback) throws ConfigurationError {
        return newInstance(className, cl, doFallback, false, false);
    }

    static Object newInstance(String className, ClassLoader cl, boolean doFallback, boolean useBSClsLoader, boolean useServicesMechanism) throws ConfigurationError {
        try {
            Class providerClass = getProviderClass(className, cl, doFallback, useBSClsLoader);
            Object instance = null;
            if (!useServicesMechanism) {
                instance = newInstanceNoServiceLoader(providerClass);
            }
            if (instance == null) {
                instance = providerClass.newInstance();
            }
            if (debug) {
                dPrint("created new instance of " + providerClass + " using ClassLoader: " + cl);
            }
            return instance;
        } catch (ClassNotFoundException x) {
            throw new ConfigurationError("Provider " + className + " not found", x);
        } catch (Exception x2) {
            throw new ConfigurationError("Provider " + className + " could not be instantiated: " + x2, x2);
        }
    }

    private static Object newInstanceNoServiceLoader(Class<?> providerClass) {
        if (System.getSecurityManager() == null) {
            return null;
        }
        try {
            Method creationMethod = providerClass.getDeclaredMethod("newTransformerFactoryNoServiceLoader", new Class[0]);
            return creationMethod.invoke(null, null);
        } catch (NoSuchMethodException e) {
            return null;
        } catch (Exception e2) {
            return null;
        }
    }

    static Object find(String factoryId, String fallbackClassName) throws ConfigurationError {
        dPrint("find factoryId =" + factoryId);
        try {
            String systemProp = ss.getSystemProperty(factoryId);
            if (systemProp != null) {
                dPrint("found system property, value=" + systemProp);
                return newInstance(systemProp, null, true, false, true);
            }
        } catch (SecurityException se) {
            if (debug) {
                se.printStackTrace();
            }
        }
        try {
            if (firstTime) {
                synchronized (cacheProps) {
                    if (firstTime) {
                        String configFile = String.valueOf(ss.getSystemProperty("java.home")) + File.separator + "lib" + File.separator + "jaxp.properties";
                        File f = new File(configFile);
                        firstTime = false;
                        if (ss.doesFileExist(f)) {
                            dPrint("Read properties file " + f);
                            cacheProps.load(ss.getFileInputStream(f));
                        }
                    }
                }
            }
            String factoryClassName = cacheProps.getProperty(factoryId);
            if (factoryClassName != null) {
                dPrint("found in $java.home/jaxp.properties, value=" + factoryClassName);
                return newInstance(factoryClassName, null, true, false, true);
            }
        } catch (Exception ex) {
            if (debug) {
                ex.printStackTrace();
            }
        }
        Object provider = findJarServiceProvider(factoryId);
        if (provider == null) {
            if (fallbackClassName == null) {
                throw new ConfigurationError("Provider for " + factoryId + " cannot be found", null);
            }
            dPrint("loaded from fallback value: " + fallbackClassName);
            return newInstance(fallbackClassName, null, true, false, true);
        }
        return provider;
    }

    private static Object findJarServiceProvider(String factoryId) throws ConfigurationError {
        InputStream is;
        BufferedReader rd;
        String serviceId = "META-INF/services/" + factoryId;
        ClassLoader cl = ss.getContextClassLoader();
        boolean useBSClsLoader = false;
        if (cl != null) {
            is = ss.getResourceAsStream(cl, serviceId);
            if (is == null) {
                cl = FactoryFinder.class.getClassLoader();
                is = ss.getResourceAsStream(cl, serviceId);
                useBSClsLoader = true;
            }
        } else {
            cl = FactoryFinder.class.getClassLoader();
            is = ss.getResourceAsStream(cl, serviceId);
            useBSClsLoader = true;
        }
        if (is == null) {
            return null;
        }
        if (debug) {
            dPrint("found jar resource=" + serviceId + " using ClassLoader: " + cl);
        }
        try {
            rd = new BufferedReader(new InputStreamReader(is, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            rd = new BufferedReader(new InputStreamReader(is));
        }
        try {
            String factoryClassName = rd.readLine();
            rd.close();
            if (factoryClassName == null || "".equals(factoryClassName)) {
                return null;
            }
            dPrint("found in resource, value=" + factoryClassName);
            return newInstance(factoryClassName, cl, false, useBSClsLoader, true);
        } catch (IOException e2) {
            return null;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    static class ConfigurationError extends Error {
        private Exception exception;

        ConfigurationError(String msg, Exception x) {
            super(msg);
            this.exception = x;
        }

        Exception getException() {
            return this.exception;
        }

        @Override // java.lang.Throwable
        public Throwable getCause() {
            return this.exception;
        }
    }
}
