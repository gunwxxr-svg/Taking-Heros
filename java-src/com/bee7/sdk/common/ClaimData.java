package com.bee7.sdk.common;

import com.bee7.sdk.common.util.Assert;
import com.bee7.sdk.common.util.Utils;
import com.my.target.aa;
import java.security.SignatureException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class ClaimData implements NonObfuscatable {
    public static final String URI_QUERY_FIELD = "bee7claimdata";
    private String appId;
    private boolean filterByMax;
    private boolean hidden;
    private int points;
    private String signature;
    private long timestamp;

    public ClaimData(String advertiserId, String publisherId, int points) {
        Assert.hasText(advertiserId, "advertiserId must not be empty");
        Assert.hasText(publisherId, "publisherId must not be empty");
        Assert.isTrue(points > 0, "points must be > 0");
        this.appId = advertiserId;
        this.timestamp = System.currentTimeMillis();
        this.points = points;
        this.signature = Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.SHA1, this.appId + publisherId + this.timestamp + points);
    }

    public ClaimData(String data, String publisherId) throws JSONException, SignatureException {
        JSONObject dataJ = new JSONObject(data);
        String appId = dataJ.getString("source");
        long timestamp = dataJ.getLong("timestamp");
        int points = dataJ.getInt("amount");
        String signature = dataJ.getString("signature");
        boolean hidden = dataJ.optBoolean(aa.e.bk, false);
        String s = Utils.encodeWithAlgorithm(Utils.EncodingAlgorithm.SHA1, appId + publisherId + timestamp + points);
        if (!s.equals(signature)) {
            throw new SignatureException();
        }
        this.appId = appId;
        this.timestamp = timestamp;
        this.points = points;
        this.signature = signature;
        this.hidden = hidden;
        this.filterByMax = dataJ.optBoolean("filterByMax", false);
    }

    public String getAppId() {
        return this.appId;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getPoints() {
        return this.points;
    }

    public String getSignature() {
        return this.signature;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    public boolean isFilterByMax() {
        return this.filterByMax;
    }

    public JSONObject toJson() {
        JSONObject dataJ = new JSONObject();
        try {
            dataJ.put("source", this.appId);
            dataJ.put("timestamp", this.timestamp);
            dataJ.put("amount", this.points);
            dataJ.put("signature", this.signature);
            dataJ.put(aa.e.bk, this.hidden);
            return dataJ;
        } catch (JSONException e) {
            throw new InternalError("Got impossible JSONException");
        }
    }

    public String toString() {
        try {
            return toJson().toString(4);
        } catch (JSONException e) {
            throw new InternalError("Got impossible JSONException");
        }
    }
}
