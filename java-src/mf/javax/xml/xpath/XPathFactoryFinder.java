package mf.javax.xml.xpath;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Properties;
import org.springframework.util.ClassUtils;

/* JADX INFO: loaded from: classes2.dex */
class XPathFactoryFinder {
    private static final Class SERVICE_CLASS;
    private static final String SERVICE_ID;
    private static Properties cacheProps;
    private static boolean debug;
    private static volatile boolean firstTime;
    private static SecuritySupport ss = new SecuritySupport();
    private final ClassLoader classLoader;

    static {
        debug = false;
        try {
            debug = ss.getSystemProperty("jaxp.debug") != null;
        } catch (Exception e) {
            debug = false;
        }
        cacheProps = new Properties();
        firstTime = true;
        SERVICE_CLASS = XPathFactory.class;
        SERVICE_ID = "META-INF/services/" + SERVICE_CLASS.getName();
    }

    private static void debugPrintln(String msg) {
        if (debug) {
            System.err.println("JAXP: " + msg);
        }
    }

    public XPathFactoryFinder(ClassLoader loader) {
        this.classLoader = loader;
        if (debug) {
            debugDisplayClassLoader();
        }
    }

    private void debugDisplayClassLoader() {
        try {
            if (this.classLoader == ss.getContextClassLoader()) {
                debugPrintln("using thread context class loader (" + this.classLoader + ") for search");
                return;
            }
        } catch (Throwable th) {
        }
        if (this.classLoader == ClassLoader.getSystemClassLoader()) {
            debugPrintln("using system class loader (" + this.classLoader + ") for search");
        } else {
            debugPrintln("using class loader (" + this.classLoader + ") for search");
        }
    }

    public XPathFactory newFactory(String uri) {
        if (uri == null) {
            throw new NullPointerException();
        }
        XPathFactory f = _newFactory(uri);
        if (f != null) {
            debugPrintln("factory '" + f.getClass().getName() + "' was found for " + uri);
        } else {
            debugPrintln("unable to find a factory for " + uri);
        }
        return f;
    }

    private XPathFactory _newFactory(String uri) {
        XPathFactory xpathFactory;
        String propertyName = String.valueOf(SERVICE_CLASS.getName()) + ":" + uri;
        try {
            debugPrintln("Looking up system property '" + propertyName + "'");
            String r = ss.getSystemProperty(propertyName);
            if (r != null) {
                debugPrintln("The value is '" + r + "'");
                XPathFactory xpathFactory2 = createInstance(r, true);
                if (xpathFactory2 != null) {
                    return xpathFactory2;
                }
            } else {
                debugPrintln("The property is undefined.");
            }
        } catch (Throwable t) {
            if (debug) {
                debugPrintln("failed to look up system property '" + propertyName + "'");
                t.printStackTrace();
            }
        }
        String javah = ss.getSystemProperty("java.home");
        String configFile = String.valueOf(javah) + File.separator + "lib" + File.separator + "jaxp.properties";
        try {
            if (firstTime) {
                synchronized (cacheProps) {
                    if (firstTime) {
                        File f = new File(configFile);
                        firstTime = false;
                        if (ss.doesFileExist(f)) {
                            debugPrintln("Read properties file " + f);
                            cacheProps.load(ss.getFileInputStream(f));
                        }
                    }
                }
            }
            String factoryClassName = cacheProps.getProperty(propertyName);
            debugPrintln("found " + factoryClassName + " in $java.home/jaxp.properties");
            if (factoryClassName != null && (xpathFactory = createInstance(factoryClassName, true)) != null) {
                return xpathFactory;
            }
        } catch (Exception ex) {
            if (debug) {
                ex.printStackTrace();
            }
        }
        Iterator sitr = createServiceFileIterator();
        while (sitr.hasNext()) {
            URL resource = (URL) sitr.next();
            debugPrintln("looking into " + resource);
            try {
                XPathFactory xpathFactory3 = loadFromService(uri, resource.toExternalForm(), ss.getURLInputStream(resource));
                if (xpathFactory3 != null) {
                    return xpathFactory3;
                }
            } catch (IOException e) {
                if (debug) {
                    debugPrintln("failed to read " + resource);
                    e.printStackTrace();
                }
            }
        }
        if (uri.equals("http://java.sun.com/jaxp/xpath/dom")) {
            debugPrintln("attempting to use the platform default W3C DOM XPath lib");
            return createInstance("com.sun.org.apache.xpath.internal.jaxp.XPathFactoryImpl", true);
        }
        debugPrintln("all things were tried, but none was found. bailing out.");
        return null;
    }

    private Class createClass(String className) {
        Class<?> cls;
        try {
            if (this.classLoader != null) {
                cls = this.classLoader.loadClass(className);
            } else {
                cls = Class.forName(className);
            }
            return cls;
        } catch (Throwable t) {
            if (debug) {
                t.printStackTrace();
            }
            return null;
        }
    }

    XPathFactory createInstance(String className) {
        return createInstance(className, false);
    }

    XPathFactory createInstance(String className, boolean useServicesMechanism) {
        XPathFactory xPathFactory = null;
        debugPrintln("createInstance(" + className + ")");
        Class clazz = createClass(className);
        if (clazz == null) {
            debugPrintln("failed to getClass(" + className + ")");
            return null;
        }
        debugPrintln("loaded " + className + " from " + which(clazz));
        if (!useServicesMechanism) {
            try {
                xPathFactory = (XPathFactory) newInstanceNoServiceLoader(clazz);
            } catch (ClassCastException classCastException) {
                debugPrintln("could not instantiate " + clazz.getName());
                if (debug) {
                    classCastException.printStackTrace();
                }
                return null;
            } catch (IllegalAccessException illegalAccessException) {
                debugPrintln("could not instantiate " + clazz.getName());
                if (debug) {
                    illegalAccessException.printStackTrace();
                }
                return null;
            } catch (InstantiationException instantiationException) {
                debugPrintln("could not instantiate " + clazz.getName());
                if (debug) {
                    instantiationException.printStackTrace();
                }
                return null;
            }
        }
        if (xPathFactory == null) {
            xPathFactory = (XPathFactory) clazz.newInstance();
        }
        return xPathFactory;
    }

    private static Object newInstanceNoServiceLoader(Class<?> providerClass) {
        if (System.getSecurityManager() == null) {
            return null;
        }
        try {
            Method creationMethod = providerClass.getDeclaredMethod("newXPathFactoryNoServiceLoader", new Class[0]);
            return creationMethod.invoke(null, null);
        } catch (NoSuchMethodException e) {
            return null;
        } catch (Exception e2) {
            return null;
        }
    }

    private XPathFactory loadFromService(String objectModel, String inputName, InputStream in) throws IOException {
        Class clazz;
        XPathFactory xPathFactory = null;
        Class<?>[] clsArr = {"".getClass()};
        Object[] objectModelObjectArray = {objectModel};
        debugPrintln("Reading " + inputName);
        BufferedReader configFile = new BufferedReader(new InputStreamReader(in));
        while (true) {
            String line = configFile.readLine();
            if (line != null) {
                int comment = line.indexOf("#");
                switch (comment) {
                    case -1:
                        break;
                    case 0:
                        line = "";
                        break;
                    default:
                        line = line.substring(0, comment);
                        break;
                }
                String line2 = line.trim();
                if (line2.length() != 0 && (clazz = createClass(line2)) != null) {
                    try {
                        xPathFactory = (XPathFactory) clazz.newInstance();
                        try {
                            Method isObjectModelSupported = clazz.getMethod("isObjectModelSupported", clsArr);
                            Boolean supported = (Boolean) isObjectModelSupported.invoke(xPathFactory, objectModelObjectArray);
                            if (supported.booleanValue()) {
                            }
                        } catch (IllegalAccessException e) {
                        } catch (NoSuchMethodException e2) {
                        } catch (InvocationTargetException e3) {
                        }
                        xPathFactory = null;
                    } catch (ClassCastException e4) {
                        xPathFactory = null;
                    } catch (IllegalAccessException e5) {
                        xPathFactory = null;
                    } catch (InstantiationException e6) {
                        xPathFactory = null;
                    }
                }
            }
        }
        configFile.close();
        return xPathFactory;
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static abstract class SingleIterator implements Iterator {
        private boolean seen;

        protected abstract Object value();

        private SingleIterator() {
            this.seen = false;
        }

        /* synthetic */ SingleIterator(SingleIterator singleIterator) {
            this();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.seen;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.seen) {
                throw new NoSuchElementException();
            }
            this.seen = true;
            return value();
        }
    }

    private XPathFactory loadFromProperty(String keyName, String resourceName, InputStream in) throws IOException {
        debugPrintln("Reading " + resourceName);
        Properties props = new Properties();
        props.load(in);
        in.close();
        String factoryClassName = props.getProperty(keyName);
        if (factoryClassName != null) {
            debugPrintln("found " + keyName + " = " + factoryClassName);
            return createInstance(factoryClassName, true);
        }
        debugPrintln(String.valueOf(keyName) + " is not in the property file");
        return null;
    }

    private Iterator createServiceFileIterator() {
        if (this.classLoader == null) {
            return new SingleIterator() { // from class: mf.javax.xml.xpath.XPathFactoryFinder.1
                @Override // mf.javax.xml.xpath.XPathFactoryFinder.SingleIterator
                protected Object value() {
                    ClassLoader classLoader = XPathFactoryFinder.class.getClassLoader();
                    return XPathFactoryFinder.ss.getResourceAsURL(classLoader, XPathFactoryFinder.SERVICE_ID);
                }
            };
        }
        try {
            final Enumeration e = ss.getResources(this.classLoader, SERVICE_ID);
            if (!e.hasMoreElements()) {
                debugPrintln("no " + SERVICE_ID + " file was found");
            }
            return new Iterator() { // from class: mf.javax.xml.xpath.XPathFactoryFinder.2
                @Override // java.util.Iterator
                public void remove() {
                    throw new UnsupportedOperationException();
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return e.hasMoreElements();
                }

                @Override // java.util.Iterator
                public Object next() {
                    return e.nextElement();
                }
            };
        } catch (IOException e2) {
            debugPrintln("failed to enumerate resources " + SERVICE_ID);
            if (debug) {
                e2.printStackTrace();
            }
            return new ArrayList().iterator();
        }
    }

    private static String which(Class clazz) {
        return which(clazz.getName(), clazz.getClassLoader());
    }

    private static String which(String classname, ClassLoader loader) {
        String classnameAsResource = String.valueOf(classname.replace('.', '/')) + ClassUtils.CLASS_FILE_SUFFIX;
        if (loader == null) {
            loader = ClassLoader.getSystemClassLoader();
        }
        URL it = ss.getResourceAsURL(loader, classnameAsResource);
        if (it != null) {
            return it.toString();
        }
        return null;
    }
}
