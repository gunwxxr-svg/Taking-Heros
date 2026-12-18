package com.vungle.warren.model;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.Log;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.mintegral.msdk.interstitial.view.MTGInterstitialActivity;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import com.tapjoy.TJAdUnitConstants;
import com.vungle.warren.persistence.Memorable;
import com.vungle.warren.persistence.MemoryUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class Report implements Memorable {
    private long adDuration;
    private final long adStartTime;
    private final String adToken;
    private final String adType;
    private final String advertisementID;
    private final String appId;
    private final String campaign;
    private final ArrayList<String> clickedThrough;
    private final ArrayList<String> errors;
    private final boolean incentivized;
    private final int ordinal;
    private final String placementId;
    private final String templateId;
    private final int ttDownload;
    private final String url;
    private final ArrayList<UserAction> userActions;
    private final String userID;
    private int videoViewed;
    private boolean wasCTAClicked;

    public Report(byte[] bArr) {
        if (bArr.length == 0) {
            throw new IllegalArgumentException("Cannot create Report from empty array");
        }
        this.advertisementID = "";
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.placementId = MemoryUtils.extractString(byteBufferWrap);
        this.adToken = MemoryUtils.extractString(byteBufferWrap);
        this.appId = MemoryUtils.extractString(byteBufferWrap);
        this.incentivized = byteBufferWrap.get() == 1;
        this.adStartTime = byteBufferWrap.getLong();
        this.url = MemoryUtils.extractString(byteBufferWrap);
        this.adDuration = byteBufferWrap.getLong();
        this.ttDownload = byteBufferWrap.getInt();
        this.campaign = MemoryUtils.extractString(byteBufferWrap);
        this.videoViewed = byteBufferWrap.getInt();
        this.adType = MemoryUtils.extractString(byteBufferWrap);
        this.templateId = MemoryUtils.extractString(byteBufferWrap);
        this.wasCTAClicked = byteBufferWrap.get() == 1;
        this.clickedThrough = new ArrayList<>(Arrays.asList(MemoryUtils.extractStringArray(byteBufferWrap)));
        this.errors = new ArrayList<>(Arrays.asList(MemoryUtils.extractStringArray(byteBufferWrap)));
        int i = byteBufferWrap.getInt();
        this.userActions = new ArrayList<>(i);
        for (int i2 = 0; i2 < i; i2++) {
            try {
                this.userActions.add((UserAction) MemoryUtils.extractMemorable(byteBufferWrap, UserAction.class));
            } catch (IllegalAccessException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            } catch (InstantiationException e2) {
                e2.printStackTrace();
                throw new RuntimeException(e2);
            } catch (NoSuchMethodException e3) {
                e3.printStackTrace();
                throw new RuntimeException(e3);
            } catch (InvocationTargetException e4) {
                e4.printStackTrace();
                throw new RuntimeException(e4);
            }
        }
        this.userID = MemoryUtils.extractString(byteBufferWrap);
        this.ordinal = byteBufferWrap.getInt();
    }

    public Report(@NonNull Advertisement advertisement, @NonNull Placement placement, long startTime) {
        this(advertisement, placement, startTime, null);
    }

    public Report(@NonNull Advertisement advertisement, @NonNull Placement placement, long startTime, @Nullable String userID) {
        this.placementId = placement.getId();
        this.adToken = advertisement.getAdToken();
        this.advertisementID = advertisement.getId();
        this.appId = advertisement.getAppID();
        this.incentivized = placement.isIncentivized();
        this.adStartTime = startTime;
        this.url = advertisement.getUrl();
        this.ttDownload = -1;
        this.campaign = advertisement.getCampaign();
        switch (advertisement.getAdType()) {
            case 0:
                this.adType = "vungle_local";
                break;
            case 1:
                this.adType = "vungle_mraid";
                break;
            default:
                throw new IllegalArgumentException("Unknown ad type, cannot process!");
        }
        this.templateId = advertisement.getTemplateId();
        this.clickedThrough = new ArrayList<>();
        this.errors = new ArrayList<>();
        this.userActions = new ArrayList<>();
        if (userID == null) {
            this.userID = "";
        } else {
            this.userID = userID;
        }
        this.ordinal = advertisement.getAdConfig().getOrdinal();
    }

    public void recordAction(String action, String value, long timestamp) {
        this.userActions.add(new UserAction(action, value, timestamp));
        this.clickedThrough.add(action);
        if (action.equals("download")) {
            this.wasCTAClicked = true;
        }
    }

    public void recordError(String description) {
        this.errors.add(description);
    }

    public void recordProgress(int viewed) {
        this.videoViewed = viewed;
    }

    public void setAdDuration(int duration) {
        this.adDuration = duration;
    }

    public String getPlacementId() {
        return this.placementId;
    }

    public String getAdvertisementID() {
        return this.advertisementID;
    }

    public boolean isCTAClicked() {
        return this.wasCTAClicked;
    }

    public String getUserID() {
        return this.userID;
    }

    public JsonObject toReportBody() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("placement_reference_id", this.placementId);
        jsonObject.addProperty("ad_token", this.adToken);
        jsonObject.addProperty("app_id", this.appId);
        jsonObject.addProperty("incentivized", Integer.valueOf(this.incentivized ? 1 : 0));
        jsonObject.addProperty("adStartTime", Long.valueOf(this.adStartTime));
        jsonObject.addProperty("url", this.url);
        jsonObject.addProperty("adDuration", Long.valueOf(this.adDuration));
        jsonObject.addProperty("ttDownload", Integer.valueOf(this.ttDownload));
        jsonObject.addProperty(MTGInterstitialActivity.INTENT_CAMAPIGN, this.campaign);
        jsonObject.addProperty(BrandSafetyEvent.b, this.adType);
        jsonObject.addProperty("templateId", this.templateId);
        JsonArray jsonArray = new JsonArray();
        JsonObject playsObject = new JsonObject();
        playsObject.addProperty("startTime", Long.valueOf(this.adStartTime));
        if (this.videoViewed > 0) {
            playsObject.addProperty("videoViewed", Integer.valueOf(this.videoViewed));
            playsObject.addProperty(TJAdUnitConstants.String.VIDEO_LENGTH, Long.valueOf(this.adDuration));
        }
        JsonArray userActionJson = new JsonArray();
        for (UserAction action : this.userActions) {
            userActionJson.add(action.toJson());
        }
        playsObject.add("userActions", userActionJson);
        jsonArray.add(playsObject);
        jsonObject.add("plays", jsonArray);
        JsonArray errorsJson = new JsonArray();
        for (String s : this.errors) {
            errorsJson.add(s);
        }
        jsonObject.add("errors", errorsJson);
        JsonArray clicked = new JsonArray();
        for (String s2 : this.clickedThrough) {
            clicked.add(s2);
        }
        jsonObject.add("clickedThrough", clicked);
        if (this.incentivized && !TextUtils.isEmpty(this.userID)) {
            jsonObject.addProperty("user", this.userID);
        }
        if (this.ordinal > 0) {
            jsonObject.addProperty("ordinal_view", Integer.valueOf(this.ordinal));
        }
        return jsonObject;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Report)) {
            return false;
        }
        Report wrap = (Report) obj;
        if (wrap.placementId.equals(this.placementId) && wrap.adToken.equals(this.adToken) && wrap.appId.equals(this.appId) && wrap.incentivized == this.incentivized && wrap.adStartTime == this.adStartTime && wrap.url.equals(this.url) && wrap.adDuration == this.adDuration && wrap.ttDownload == this.ttDownload && wrap.campaign.equals(this.campaign) && wrap.adType.equals(this.adType) && wrap.templateId.equals(this.templateId) && wrap.wasCTAClicked == this.wasCTAClicked && wrap.userID.equals(this.userID) && wrap.clickedThrough.size() == this.clickedThrough.size()) {
            for (int x = 0; x < this.clickedThrough.size(); x++) {
                if (!wrap.clickedThrough.get(x).equals(this.clickedThrough.get(x))) {
                    return false;
                }
            }
            if (wrap.errors.size() != this.errors.size()) {
                return false;
            }
            for (int x2 = 0; x2 < this.errors.size(); x2++) {
                if (!wrap.errors.get(x2).equals(this.errors.get(x2))) {
                    return false;
                }
            }
            if (wrap.userActions.size() != this.userActions.size()) {
                return false;
            }
            for (int x3 = 0; x3 < this.userActions.size(); x3++) {
                if (!wrap.userActions.get(x3).equals(this.userActions.get(x3))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return super.hashCode();
    }

    @Override // com.vungle.warren.persistence.Memorable
    public byte[] toByteArray() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            MemoryUtils.writeString(this.placementId, out);
            MemoryUtils.writeString(this.adToken, out);
            MemoryUtils.writeString(this.appId, out);
            out.write(this.incentivized ? 1 : 0);
            out.write(MemoryUtils.toBytes(this.adStartTime));
            MemoryUtils.writeString(this.url, out);
            out.write(MemoryUtils.toBytes(this.adDuration));
            out.write(MemoryUtils.toBytes(this.ttDownload));
            MemoryUtils.writeString(this.campaign, out);
            out.write(MemoryUtils.toBytes(this.videoViewed));
            MemoryUtils.writeString(this.adType, out);
            MemoryUtils.writeString(this.templateId, out);
            out.write(this.wasCTAClicked ? 1 : 0);
            MemoryUtils.writeStringArray((String[]) this.clickedThrough.toArray(new String[this.clickedThrough.size()]), out);
            MemoryUtils.writeStringArray((String[]) this.errors.toArray(new String[this.errors.size()]), out);
            out.write(MemoryUtils.toBytes(this.userActions.size()));
            for (UserAction action : this.userActions) {
                MemoryUtils.writeMemorable(action, out);
            }
            MemoryUtils.writeString(this.userID, out);
            out.write(MemoryUtils.toBytes(this.ordinal));
            return out.toByteArray();
        } catch (IOException e) {
            Log.e("Report.java", "Failed to write " + this + " to a byte array");
            return new byte[0];
        }
    }

    @Override // com.vungle.warren.persistence.Memorable
    @NonNull
    public String getId() {
        return this.placementId + "_" + this.adStartTime;
    }

    public long getAdStartTime() {
        return this.adStartTime;
    }

    public static Report restore(int oldVersion, int newVersion, byte[] data) {
        if (data == null || data.length <= 0) {
            return null;
        }
        return new Report(Arrays.copyOfRange(data, 1, data.length));
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class UserAction implements Memorable {
        private final String action;
        private final long timestamp;
        private final String value;

        public UserAction(byte[] array) {
            ByteBuffer buffy = ByteBuffer.wrap(array);
            this.action = MemoryUtils.extractString(buffy);
            this.value = MemoryUtils.extractString(buffy);
            this.timestamp = buffy.getLong();
        }

        public UserAction(String action, String value, long timestamp) {
            this.action = action;
            this.value = value;
            this.timestamp = timestamp;
        }

        @Override // com.vungle.warren.persistence.Memorable
        public byte[] toByteArray() {
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            try {
                MemoryUtils.writeString(this.action, out);
                MemoryUtils.writeString(this.value, out);
                out.write(MemoryUtils.toBytes(this.timestamp));
                return out.toByteArray();
            } catch (IOException e) {
                Log.e("Report.java", "Failed to write " + this + " to a byte array");
                return new byte[0];
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof UserAction)) {
                return false;
            }
            UserAction wrap = (UserAction) obj;
            return wrap.action.equals(this.action) && wrap.value.equals(this.value) && wrap.timestamp == this.timestamp;
        }

        @Override // com.vungle.warren.persistence.Memorable
        @NonNull
        public String getId() {
            return "" + this.timestamp;
        }

        public JsonObject toJson() {
            JsonObject ret = new JsonObject();
            ret.addProperty("action", this.action);
            if (!this.value.isEmpty()) {
                ret.addProperty("value", this.value);
            }
            ret.addProperty("timestamp_millis", Long.valueOf(this.timestamp));
            return ret;
        }
    }
}
