package mf.javax.xml.validation;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes2.dex */
class SecuritySupport {
    SecuritySupport() {
    }

    ClassLoader getContextClassLoader() {
        return (ClassLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: mf.javax.xml.validation.SecuritySupport.1
            @Override // java.security.PrivilegedAction
            public Object run() {
                ClassLoader cl = Thread.currentThread().getContextClassLoader();
                if (cl == null) {
                    return ClassLoader.getSystemClassLoader();
                }
                return cl;
            }
        });
    }

    String getSystemProperty(final String propName) {
        return (String) AccessController.doPrivileged(new PrivilegedAction() { // from class: mf.javax.xml.validation.SecuritySupport.2
            @Override // java.security.PrivilegedAction
            public Object run() {
                return System.getProperty(propName);
            }
        });
    }

    FileInputStream getFileInputStream(final File file) throws FileNotFoundException {
        try {
            return (FileInputStream) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: mf.javax.xml.validation.SecuritySupport.3
                @Override // java.security.PrivilegedExceptionAction
                public Object run() throws FileNotFoundException {
                    return new FileInputStream(file);
                }
            });
        } catch (PrivilegedActionException e) {
            throw ((FileNotFoundException) e.getException());
        }
    }

    InputStream getURLInputStream(final URL url) throws IOException {
        try {
            return (InputStream) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: mf.javax.xml.validation.SecuritySupport.4
                @Override // java.security.PrivilegedExceptionAction
                public Object run() throws IOException {
                    return url.openStream();
                }
            });
        } catch (PrivilegedActionException e) {
            throw ((IOException) e.getException());
        }
    }

    URL getResourceAsURL(final ClassLoader cl, final String name) {
        return (URL) AccessController.doPrivileged(new PrivilegedAction() { // from class: mf.javax.xml.validation.SecuritySupport.5
            @Override // java.security.PrivilegedAction
            public Object run() {
                if (cl == null) {
                    URL url = Object.class.getResource(name);
                    return url;
                }
                URL url2 = cl.getResource(name);
                return url2;
            }
        });
    }

    Enumeration getResources(final ClassLoader cl, final String name) throws IOException {
        try {
            return (Enumeration) AccessController.doPrivileged(new PrivilegedExceptionAction() { // from class: mf.javax.xml.validation.SecuritySupport.6
                @Override // java.security.PrivilegedExceptionAction
                public Object run() throws IOException {
                    if (cl == null) {
                        return ClassLoader.getSystemResources(name);
                    }
                    return cl.getResources(name);
                }
            });
        } catch (PrivilegedActionException e) {
            throw ((IOException) e.getException());
        }
    }

    InputStream getResourceAsStream(final ClassLoader cl, final String name) {
        return (InputStream) AccessController.doPrivileged(new PrivilegedAction() { // from class: mf.javax.xml.validation.SecuritySupport.7
            @Override // java.security.PrivilegedAction
            public Object run() {
                if (cl == null) {
                    InputStream ris = Object.class.getResourceAsStream(name);
                    return ris;
                }
                InputStream ris2 = cl.getResourceAsStream(name);
                return ris2;
            }
        });
    }

    boolean doesFileExist(final File f) {
        return ((Boolean) AccessController.doPrivileged(new PrivilegedAction() { // from class: mf.javax.xml.validation.SecuritySupport.8
            @Override // java.security.PrivilegedAction
            public Object run() {
                return new Boolean(f.exists());
            }
        })).booleanValue();
    }
}
