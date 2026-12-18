package com.outfit7.funnetworks.grid;

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.outfit7.funnetworks.R;
import com.outfit7.funnetworks.ui.AbstractSoftViewHelper;
import com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener;
import com.outfit7.funnetworks.util.ActionUtils;
import com.outfit7.funnetworks.util.Logger;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import com.tapjoy.TJAdUnitConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GridSoftViewHelper extends AbstractSoftViewHelper {
    private static final String TAG = GridSoftViewHelper.class.getSimpleName();
    private int closeButton;
    private int includeID;
    private String loadUrl;
    protected Activity main;
    private boolean passParams;
    private boolean rotated;
    private String urlToOpen;

    protected abstract void hideImpl();

    public GridSoftViewHelper(Activity main, Object newsReportingClient, int includeID) {
        this.rotated = false;
        this.loadUrl = null;
        this.passParams = true;
        this.closeButton = R.drawable.close_news;
        this.main = main;
        this.includeID = includeID;
    }

    public GridSoftViewHelper(Activity main, int includeID) {
        this(main, null, includeID);
    }

    public void init() {
    }

    public void showInstruction() {
    }

    public void setUrlToOpen(String url) {
        this.urlToOpen = url;
    }

    public String getUrlToOpen() {
        return this.urlToOpen;
    }

    public void openUrl() {
        openUrl(getUrlToOpen());
    }

    public boolean openUrl(String url) {
        ActionUtils.openByUri(this.main, Uri.parse(url));
        return true;
    }

    public GridSoftViewHelper setRows(int rows) {
        return this;
    }

    public GridSoftViewHelper setCols(int cols) {
        return this;
    }

    public GridSoftViewHelper setBgnd(int... bgs) {
        return this;
    }

    public void setLoadUrl(String loadUrl) {
        setLoadUrl(loadUrl, true);
    }

    public void setLoadUrl(String loadUrl, boolean passParams) {
        this.loadUrl = loadUrl;
        this.passParams = passParams;
    }

    public void setCloseButton(int closeButton) {
        this.closeButton = closeButton;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void showInternal() {
        String str;
        if (this.loadUrl != null) {
            ViewGroup gridTopLevel = getDialog() == null ? (ViewGroup) this.main.findViewById(this.includeID) : (ViewGroup) getDialog().findViewById(this.includeID);
            if (gridTopLevel.getChildCount() <= 0) {
                gridTopLevel.setOnTouchListener(new View.OnTouchListener() { // from class: com.outfit7.funnetworks.grid.GridSoftViewHelper.1
                    @Override // android.view.View.OnTouchListener
                    public boolean onTouch(View v, MotionEvent event) {
                        return true;
                    }
                });
                if (this.main.getResources().getConfiguration().orientation == 2 && this.main.getString(R.string.scaleFactor).equals("1.0")) {
                    this.rotated = true;
                    this.main.setRequestedOrientation(1);
                }
                if (getDialog() == null) {
                    this.main.getLayoutInflater().inflate(R.layout.grid_html, gridTopLevel);
                } else {
                    getDialog().getLayoutInflater().inflate(R.layout.grid_html, gridTopLevel);
                }
                WebView gridWebView = (WebView) gridTopLevel.findViewById(R.id.gridWebView);
                gridWebView.setWebViewClient(new O7WebViewClient());
                if (Build.VERSION.SDK_INT >= 11) {
                    gridWebView.setLayerType(1, null);
                }
                gridWebView.getSettings().setJavaScriptEnabled(true);
                String startAt = "";
                SharedPreferences settings = this.main.getSharedPreferences("prefs", 0);
                if (settings.contains(TJAdUnitConstants.String.BUTTONS)) {
                    startAt = "&startAt=" + (settings.getInt("gridPage", 0) + 1);
                }
                gridWebView.addJavascriptInterface(new JSInterface(), "O7");
                StringBuilder sbAppend = new StringBuilder().append(this.passParams ? setupURL(this.loadUrl) : this.loadUrl);
                if (this.passParams) {
                    str = ((this.main.getResources().getConfiguration().orientation != 2 || this.rotated) ? "" : "&landscape=true") + "&requestTs=" + System.currentTimeMillis() + startAt;
                } else {
                    str = "";
                }
                gridWebView.loadUrl(sbAppend.append(str).toString());
                ((ImageView) gridTopLevel.findViewById(R.id.closeGridHtml)).setImageResource(this.closeButton);
                gridTopLevel.findViewById(R.id.closeGridHtml).setOnTouchListener(new ButtonOnActionTouchListener() { // from class: com.outfit7.funnetworks.grid.GridSoftViewHelper.2
                    @Override // com.outfit7.funnetworks.ui.event.ButtonOnActionTouchListener, com.outfit7.funnetworks.ui.event.OnActionTouchListener
                    public void onRelease(View v, MotionEvent event) {
                        super.onRelease(v, event);
                        GridSoftViewHelper.this.hideImpl();
                        GridSoftViewHelper.this.logEvent("GridClose", new Object[0]);
                    }
                });
                gridTopLevel.setVisibility(0);
                notifyGridShown();
            }
        }
    }

    public String setupURL(String url) {
        GridResponse gridResponse = null;
        try {
            gridResponse = (GridResponse) Util.JSONToObj(this.main, GridManager.FILE_JSON_RESPONSE, GridResponse.class);
        } catch (IOException e) {
        }
        if (gridResponse == null) {
            gridResponse = new GridResponse();
        }
        Logger.debug("==080==", "gridResponse = %s", (Object) gridResponse);
        String newsContainerSha1 = gridResponse.newsContainerSha1;
        if (url.contains("/index.html") && newsContainerSha1 != null) {
            File htmlDownloadFolder = new File(Util.getExternalFilesDir(this.main), "html/download");
            htmlDownloadFolder.mkdirs();
            File htmlFolder = new File(Util.getExternalFilesDir(this.main), "html/extract");
            htmlFolder.mkdirs();
            String zip = newsContainerSha1 + ".zip";
            File zippedIndex = new File(htmlDownloadFolder, zip);
            if (!zippedIndex.exists()) {
                return url;
            }
            try {
                MessageDigest md = MessageDigest.getInstance(AndroidUtilsLight.DIGEST_ALGORITHM_SHA1);
                ZipInputStream zis = new ZipInputStream(new FileInputStream(zippedIndex));
                for (ZipEntry ze = zis.getNextEntry(); ze != null; ze = zis.getNextEntry()) {
                    String fileName = Util.sanitizeZipEntryName(ze.getName());
                    boolean calcHash = "index.html".equals(fileName);
                    File newFile = new File(htmlFolder, fileName);
                    new File(newFile.getParent()).mkdirs();
                    FileOutputStream fos = new FileOutputStream(newFile);
                    try {
                        byte[] buffer = new byte[16384];
                        while (true) {
                            int len = zis.read(buffer);
                            if (len <= 0) {
                                break;
                            }
                            fos.write(buffer, 0, len);
                            if (calcHash) {
                                md.update(buffer, 0, len);
                            }
                        }
                        if (calcHash) {
                            String hash = Util.convToHex(md.digest());
                            Logger.debug("==080==", "hash = %s", (Object) hash);
                            Logger.debug("==080==", "sha1 = %s", (Object) newsContainerSha1);
                            if (!hash.equalsIgnoreCase(newsContainerSha1)) {
                                fos.close();
                                break;
                            }
                        }
                        fos.close();
                    } catch (Throwable th) {
                        fos.close();
                        throw th;
                    }
                }
                zis.closeEntry();
                zis.close();
                url = "file://" + new File(htmlFolder, "index.html") + url.substring(url.indexOf(63));
            } catch (Exception e2) {
                Logger.error("==080==", "", (Throwable) e2);
            }
            return url;
        }
        return url;
    }

    public boolean isRotated() {
        return this.rotated;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void hideInternal() {
        if (this.rotated) {
            this.rotated = false;
            if (Build.VERSION.SDK_INT >= 9) {
                this.main.setRequestedOrientation(6);
            } else {
                this.main.setRequestedOrientation(0);
            }
        }
        ViewGroup gridTopLevel = getDialog() == null ? (ViewGroup) this.main.findViewById(this.includeID) : (ViewGroup) getDialog().findViewById(this.includeID);
        gridTopLevel.setVisibility(8);
        if (gridTopLevel.getChildCount() > 0) {
            gridTopLevel.removeAllViews();
        }
        logEvent("GridClose", new Object[0]);
        GridManager.showFreeGridAtStartup(this.main, true);
        notifyGridHidden();
    }

    /* JADX INFO: loaded from: classes.dex */
    public class JSInterface {
        int gridPage;
        SharedPreferences settings;
        boolean stop = false;

        public JSInterface() {
            this.settings = GridSoftViewHelper.this.main.getSharedPreferences("prefs", 0);
            this.gridPage = this.settings.getInt("gridPage", 1);
        }

        @JavascriptInterface
        public void imp(String url) {
            Logger.debug(GridSoftViewHelper.TAG, "imp(): %s", (Object) url);
            try {
                Uri uri = Uri.parse(url);
                String page = uri.getQueryParameter("page");
                if (page != null) {
                    int newPage = Integer.parseInt(page);
                    Logger.debug("imp(): gridPage = %s, newPage = %s, stop = %s", Integer.valueOf(this.gridPage), Integer.valueOf(newPage), Boolean.valueOf(this.stop));
                    if (!this.stop) {
                        if (newPage >= this.gridPage) {
                            this.gridPage = newPage;
                            this.settings.edit().putInt("gridPage", newPage).apply();
                        } else {
                            this.stop = true;
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @JavascriptInterface
        public void preload(String url) {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private class O7WebViewClient extends WebViewClient {
        private boolean jsInitCalled;

        private O7WebViewClient() {
            this.jsInitCalled = false;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            if (url.startsWith("o7urlhttp://")) {
                url = url.replace("o7urlhttp://", "http://");
            }
            if (GridSoftViewHelper.this.main.getSharedPreferences("prefs", 0).getBoolean("gridCloseAfterClick", true)) {
                GridSoftViewHelper.this.hideImpl();
            }
            GridSoftViewHelper.this.openUrl(url);
            return true;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            if (!this.jsInitCalled) {
                this.jsInitCalled = true;
                try {
                    view.loadUrl("javascript:Init();");
                } catch (Exception e) {
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
        }
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean canShowInternal() {
        return this.loadUrl != null;
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected void cancelInternal() {
    }

    @Override // com.outfit7.funnetworks.ui.AbstractSoftViewHelper
    protected boolean onBackPressedInternal() {
        hideImpl();
        return true;
    }

    protected void notifyGridShown() {
    }

    protected void notifyGridHidden() {
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class GridResponse implements NonObfuscatable {
        public String newsContainerSha1;

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("newsContainerSha1 = " + this.newsContainerSha1);
            return sb.toString();
        }
    }
}
