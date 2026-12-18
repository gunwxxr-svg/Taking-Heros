package com.hyprmx.android.sdk.utility;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* JADX INFO: loaded from: classes3.dex */
public class QueryStringPair {
    public final String field;
    public final String value;

    public QueryStringPair(String field, String value) {
        this.field = field;
        this.value = value;
    }

    public String getURLEncodedValueWithEncoding() {
        String strEncode;
        try {
            if (this.value == null || this.value.equals("null")) {
                strEncode = URLEncoder.encode(this.field, "UTF-8");
            } else {
                strEncode = String.format("%s=%s", URLEncoder.encode(this.field, "UTF-8"), URLEncoder.encode(this.value, "UTF-8"));
            }
            return strEncode;
        } catch (UnsupportedEncodingException e) {
            Utils.assertThisShouldNeverBeCalled(e.getMessage());
            return null;
        }
    }
}
