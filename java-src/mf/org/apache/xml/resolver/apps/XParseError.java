package mf.org.apache.xml.resolver.apps;

import java.net.MalformedURLException;
import java.net.URL;
import mf.org.apache.xml.resolver.helpers.FileURL;
import org.xml.sax.ErrorHandler;
import org.xml.sax.SAXParseException;

/* JADX INFO: loaded from: classes4.dex */
public class XParseError implements ErrorHandler {
    private String baseURI;
    private boolean showErrors;
    private boolean showWarnings;
    private int maxMessages = 10;
    private int fatalCount = 0;
    private int errorCount = 0;
    private int warningCount = 0;

    public XParseError(boolean errors, boolean warnings) {
        this.showErrors = true;
        this.showWarnings = false;
        this.baseURI = "";
        this.showErrors = errors;
        this.showWarnings = warnings;
        try {
            URL url = FileURL.makeURL("basename");
            this.baseURI = url.toString();
        } catch (MalformedURLException e) {
        }
    }

    public int getErrorCount() {
        return this.errorCount;
    }

    public int getFatalCount() {
        return this.fatalCount;
    }

    public int getWarningCount() {
        return this.warningCount;
    }

    public int getMaxMessages() {
        return this.maxMessages;
    }

    public void setMaxMessages(int max) {
        this.maxMessages = max;
    }

    @Override // org.xml.sax.ErrorHandler
    public void error(SAXParseException exception) {
        this.errorCount++;
        if (this.showErrors && this.errorCount + this.warningCount < this.maxMessages) {
            message("Error", exception);
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void fatalError(SAXParseException exception) {
        this.errorCount++;
        this.fatalCount++;
        if (this.showErrors && this.errorCount + this.warningCount < this.maxMessages) {
            message("Fatal error", exception);
        }
    }

    @Override // org.xml.sax.ErrorHandler
    public void warning(SAXParseException exception) {
        this.warningCount++;
        if (this.showWarnings && this.errorCount + this.warningCount < this.maxMessages) {
            message("Warning", exception);
        }
    }

    private void message(String type, SAXParseException exception) {
        String filename = exception.getSystemId();
        if (filename.startsWith(this.baseURI)) {
            filename = filename.substring(this.baseURI.length());
        }
        System.out.print(String.valueOf(type) + ":" + filename + ":" + exception.getLineNumber());
        if (exception.getColumnNumber() > 0) {
            System.out.print(":" + exception.getColumnNumber());
        }
        System.out.println(":" + exception.getMessage());
    }
}
