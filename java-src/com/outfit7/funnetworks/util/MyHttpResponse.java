package com.outfit7.funnetworks.util;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class MyHttpResponse {
    private int contentLength;
    private InputStream error;
    private String headerContentEncoding;
    private Map<String, List<String>> headerFieldList;
    private String headerLocation;
    private InputStream response;
    private int responseCode;
    private String responseMessage;
    private String statusLine;
    private HttpURLConnection urlConnection;

    public HttpURLConnection getUrlConnection() {
        return this.urlConnection;
    }

    public void setUrlConnection(HttpURLConnection urlConnection) {
        this.urlConnection = urlConnection;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public void setResponseCode(int responseCode) {
        this.responseCode = responseCode;
    }

    public String getHeaderContentEncoding() {
        return this.headerContentEncoding;
    }

    public void setHeaderContentEncoding(String headerContentEncoding) {
        this.headerContentEncoding = headerContentEncoding;
    }

    public String getHeaderLocation() {
        return this.headerLocation;
    }

    public void setHeaderLocation(String headerLocation) {
        this.headerLocation = headerLocation;
    }

    public String getResponseMessage() {
        return this.responseMessage;
    }

    public void setResponseMessage(String responseMessage) {
        this.responseMessage = responseMessage;
    }

    public InputStream getResponse() {
        return this.response;
    }

    public Map<String, List<String>> getHeaderFieldList() {
        return this.headerFieldList;
    }

    public void setHeaderFieldList(Map<String, List<String>> headerFieldList) {
        this.headerFieldList = headerFieldList;
    }

    public String getStatusLine() {
        return this.statusLine;
    }

    public void setStatusLine(String statusLine) {
        this.statusLine = statusLine;
    }

    public void setResponse(InputStream response) {
        this.response = response;
    }

    public InputStream getError() {
        return this.error;
    }

    public void setError(InputStream error) {
        this.error = error;
    }

    public int getContentLength() {
        return this.contentLength;
    }

    public void setContentLength(int contentLength) {
        this.contentLength = contentLength;
    }

    public void closeConnection() {
        if (this.urlConnection != null) {
            this.urlConnection.disconnect();
            this.urlConnection = null;
        }
    }
}
