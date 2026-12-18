package org.springframework.core.io;

import com.safedk.android.internal.partials.SpringFrameworkFilesBridge;
import com.safedk.android.internal.partials.SpringFrameworkNetworkBridge;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import org.springframework.util.ResourceUtils;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractFileResolvingResource extends AbstractResource {
    @Override // org.springframework.core.io.AbstractResource, org.springframework.core.io.Resource
    public File getFile() throws IOException {
        URL url = getURL();
        return ResourceUtils.getFile(url, getDescription());
    }

    @Override // org.springframework.core.io.AbstractResource
    protected File getFileForLastModifiedCheck() throws IOException {
        URL url = getURL();
        if (!ResourceUtils.isJarURL(url)) {
            return getFile();
        }
        URL actualUrl = ResourceUtils.extractJarFileURL(url);
        return ResourceUtils.getFile(actualUrl, "Jar URL");
    }

    protected File getFile(URI uri) throws IOException {
        return ResourceUtils.getFile(uri, getDescription());
    }

    @Override // org.springframework.core.io.AbstractResource, org.springframework.core.io.Resource
    public boolean exists() {
        try {
            URL url = getURL();
            if (ResourceUtils.isFileURL(url)) {
                return SpringFrameworkFilesBridge.fileExists(getFile());
            }
            URLConnection con = SpringFrameworkNetworkBridge.urlOpenConnection(url);
            con.setUseCaches(false);
            HttpURLConnection httpCon = con instanceof HttpURLConnection ? (HttpURLConnection) con : null;
            if (httpCon != null) {
                httpCon.setRequestMethod("HEAD");
                int code = SpringFrameworkNetworkBridge.httpUrlConnectionGetResponseCode(httpCon);
                if (code == 200) {
                    return true;
                }
                if (code == 404) {
                    return false;
                }
            }
            if (con.getContentLength() >= 0) {
                return true;
            }
            if (httpCon != null) {
                SpringFrameworkNetworkBridge.httpUrlConnectionDisconnect(httpCon);
                return false;
            }
            InputStream is = getInputStream();
            is.close();
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    @Override // org.springframework.core.io.AbstractResource, org.springframework.core.io.Resource
    public boolean isReadable() {
        try {
            URL url = getURL();
            if (!ResourceUtils.isFileURL(url)) {
                return true;
            }
            File file = getFile();
            return SpringFrameworkFilesBridge.fileCanRead(file) && !file.isDirectory();
        } catch (IOException e) {
            return false;
        }
    }

    @Override // org.springframework.core.io.AbstractResource, org.springframework.core.io.Resource
    public long contentLength() throws IOException {
        URL url = getURL();
        if (ResourceUtils.isFileURL(url)) {
            return super.contentLength();
        }
        URLConnection con = SpringFrameworkNetworkBridge.urlOpenConnection(url);
        con.setUseCaches(false);
        if (con instanceof HttpURLConnection) {
            ((HttpURLConnection) con).setRequestMethod("HEAD");
        }
        return con.getContentLength();
    }

    @Override // org.springframework.core.io.AbstractResource, org.springframework.core.io.Resource
    public long lastModified() throws IOException {
        URL url = getURL();
        if (ResourceUtils.isFileURL(url) || ResourceUtils.isJarURL(url)) {
            return super.lastModified();
        }
        URLConnection con = SpringFrameworkNetworkBridge.urlOpenConnection(url);
        con.setUseCaches(false);
        if (con instanceof HttpURLConnection) {
            ((HttpURLConnection) con).setRequestMethod("HEAD");
        }
        return con.getLastModified();
    }
}
