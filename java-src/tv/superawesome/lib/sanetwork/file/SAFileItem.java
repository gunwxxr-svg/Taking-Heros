package tv.superawesome.lib.sanetwork.file;

import java.net.URI;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class SAFileItem {
    private static final String SA_KEY_PREFIX = "sasdkkey_";
    private String fileName;
    private String filePath;
    private String key;
    private URL url;

    public SAFileItem() {
        this.url = null;
        this.key = null;
        this.fileName = null;
        this.filePath = null;
    }

    public SAFileItem(String url) {
        this.url = null;
        this.key = null;
        this.fileName = null;
        this.filePath = null;
        try {
            this.url = new URL(url);
            this.fileName = fileNameOf(url);
            this.filePath = this.fileName;
            this.key = getKeyForDiskName(this.fileName);
        } catch (Exception e) {
        }
    }

    public boolean isValid() {
        return (this.url == null || this.fileName == null || this.filePath == null || this.key == null) ? false : true;
    }

    private String getKeyForDiskName(String diskName) {
        return "sasdkkey__" + diskName;
    }

    private String fileNameOf(String url) {
        try {
            URI uri = new URI(url);
            String[] segments = uri.getPath().split("/");
            return segments[segments.length - 1];
        } catch (Exception e) {
            return null;
        }
    }

    public URL getUrl() {
        return this.url;
    }

    public String getKey() {
        return this.key;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getFilePath() {
        return this.filePath;
    }
}
