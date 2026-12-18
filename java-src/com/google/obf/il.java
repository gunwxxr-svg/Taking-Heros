package com.google.obf;

import android.content.Context;
import android.net.Uri;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: compiled from: IMASDK */
/* JADX INFO: loaded from: classes2.dex */
public class il {
    private static final String[] e = {"/aclk", "/pcs/click"};
    private String a = "googleads.g.doubleclick.net";
    private String b = "/pagead/ads";
    private String c = "ad.doubleclick.net";
    private String[] d = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
    private ih f;

    public il(ih ihVar) {
        this.f = ihVar;
    }

    public boolean a(Uri uri) {
        if (uri == null) {
            throw new NullPointerException();
        }
        try {
            return uri.getHost().equals(this.c);
        } catch (NullPointerException e2) {
            return false;
        }
    }

    public boolean b(Uri uri) {
        if (uri == null) {
            throw new NullPointerException();
        }
        try {
            String host = uri.getHost();
            for (String str : this.d) {
                if (host.endsWith(str)) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException e2) {
            return false;
        }
    }

    public ih a() {
        return this.f;
    }

    public Uri a(Uri uri, Context context) throws im {
        return a(uri, context, null, false);
    }

    private Uri a(Uri uri, String str, String str2) throws UnsupportedOperationException {
        String string = uri.toString();
        int iIndexOf = string.indexOf("&adurl");
        if (iIndexOf == -1) {
            iIndexOf = string.indexOf("?adurl");
        }
        if (iIndexOf != -1) {
            return Uri.parse(string.substring(0, iIndexOf + 1) + str + Constants.RequestParameters.EQUAL + str2 + Constants.RequestParameters.AMPERSAND + string.substring(iIndexOf + 1));
        }
        return uri.buildUpon().appendQueryParameter(str, str2).build();
    }

    private Uri b(Uri uri, String str, String str2) {
        String string = uri.toString();
        int iIndexOf = string.indexOf(";adurl");
        if (iIndexOf != -1) {
            return Uri.parse(string.substring(0, iIndexOf + 1) + str + Constants.RequestParameters.EQUAL + str2 + ";" + string.substring(iIndexOf + 1));
        }
        String encodedPath = uri.getEncodedPath();
        int iIndexOf2 = string.indexOf(encodedPath);
        return Uri.parse(string.substring(0, encodedPath.length() + iIndexOf2) + ";" + str + Constants.RequestParameters.EQUAL + str2 + ";" + string.substring(encodedPath.length() + iIndexOf2));
    }

    private Uri a(Uri uri, Context context, String str, boolean z) throws im {
        String strA;
        try {
            boolean zA = a(uri);
            if (zA) {
                if (uri.toString().contains("dc_ms=")) {
                    throw new im("Parameter already exists: dc_ms");
                }
            } else if (uri.getQueryParameter("ms") != null) {
                throw new im("Query parameter already exists: ms");
            }
            if (z) {
                strA = this.f.a(context, str);
            } else {
                strA = this.f.a(context);
            }
            if (zA) {
                return b(uri, "dc_ms", strA);
            }
            return a(uri, "ms", strA);
        } catch (UnsupportedOperationException e2) {
            throw new im("Provided Uri is not in a valid state");
        }
    }
}
