package tv.superawesome.sagdprisminorsdk.minor.network;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public interface NetworkInterface {
    JSONObject getBody();

    String getEndpoint();

    JSONObject getHeader();

    HTTPMethod getMethod();

    JSONObject getQuery();

    void success(int i, String str, boolean z);
}
