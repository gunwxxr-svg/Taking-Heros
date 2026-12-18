package com.bee7.sdk.common.event;

import com.bee7.sdk.common.util.Assert;
import com.ironsource.sdk.constants.Constants;

/* JADX INFO: loaded from: classes5.dex */
public class TrackingEvent {
    private String adunitId;
    private String advertiserId;
    private String advertisingId;
    private String appId;
    private String appVersion;
    private long campaignId;
    private String data;
    private String dm;
    private String groupId;
    private int lo;
    private int lu;
    private String lv;
    private int lx;
    private int ly;
    private int network;
    private String osv;
    private String parameter1;
    private String parameter2;
    private long parameter3;
    private long parameter4;
    private String parameter5;
    private String parameter6;
    private String platform;
    private String pt;
    private String publisherId;
    private String reportingId;
    private boolean rooted;
    private Long sequenceNumber;
    private String servingId;
    private long timestamp;
    private String type;

    public TrackingEvent() {
    }

    public TrackingEvent(int network, boolean rooted, long timestamp, String groupId, String type, String platform, String advertisingId, String publisherId, String advertiserId, String parameter5, String data, String reportingId, String appId, String appVersion, String lv, String osv, String dm, String parameter1, String parameter2, long parameter3, long parameter4, String parameter6, String servingId, long campaignId, int lo, int lu, int lx, int ly, String adunitId, String pt) {
        Assert.hasText(type, "type must not be empty");
        this.network = network;
        this.rooted = rooted;
        this.timestamp = timestamp;
        this.groupId = groupId;
        this.type = type;
        this.platform = platform;
        this.advertisingId = advertisingId;
        this.publisherId = publisherId;
        this.advertiserId = advertiserId;
        this.parameter5 = parameter5;
        this.data = data;
        this.reportingId = reportingId;
        this.appId = appId;
        this.appVersion = appVersion;
        this.lv = lv;
        this.osv = osv;
        this.dm = dm;
        this.parameter1 = parameter1;
        this.parameter2 = parameter2;
        this.parameter3 = parameter3;
        this.parameter4 = parameter4;
        this.parameter6 = parameter6;
        this.servingId = servingId;
        this.campaignId = campaignId;
        this.lo = lo;
        this.lu = lu;
        this.lx = lx;
        this.ly = ly;
        this.adunitId = adunitId;
        this.pt = pt;
    }

    public Long getSequenceNumber() {
        return this.sequenceNumber;
    }

    public void setSequenceNumber(Long sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public int getNetwork() {
        return this.network;
    }

    public void setNetwork(int network) {
        this.network = network;
    }

    public boolean isRooted() {
        return this.rooted;
    }

    public void setRooted(boolean rooted) {
        this.rooted = rooted;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPlatform() {
        return this.platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public String getAdvertisingId() {
        return this.advertisingId;
    }

    public void setAdvertisingId(String advertisingId) {
        this.advertisingId = advertisingId;
    }

    public String getPublisherId() {
        return this.publisherId;
    }

    public void setPublisherId(String publisherId) {
        this.publisherId = publisherId;
    }

    public String getAdvertiserId() {
        return this.advertiserId;
    }

    public void setAdvertiserId(String advertiserId) {
        this.advertiserId = advertiserId;
    }

    public String getParameter5() {
        return this.parameter5;
    }

    public void setParameter5(String parameter5) {
        this.parameter5 = parameter5;
    }

    public String getData() {
        return this.data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getReportingId() {
        return this.reportingId;
    }

    public void setReportingId(String reportingId) {
        this.reportingId = reportingId;
    }

    public String getAppId() {
        return this.appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    public String getLv() {
        return this.lv;
    }

    public void setLv(String lv) {
        this.lv = lv;
    }

    public String getOsv() {
        return this.osv;
    }

    public void setOsv(String osv) {
        this.osv = osv;
    }

    public String getDm() {
        return this.dm;
    }

    public void setDm(String dm) {
        this.dm = dm;
    }

    public String getParameter1() {
        return this.parameter1;
    }

    public void setParameter1(String parameter1) {
        this.parameter1 = parameter1;
    }

    public String getParameter2() {
        return this.parameter2;
    }

    public void setParameter2(String parameter2) {
        this.parameter2 = parameter2;
    }

    public long getParameter3() {
        return this.parameter3;
    }

    public void setParameter3(long parameter3) {
        this.parameter3 = parameter3;
    }

    public long getParameter4() {
        return this.parameter4;
    }

    public void setParameter4(long parameter4) {
        this.parameter4 = parameter4;
    }

    public String getParameter6() {
        return this.parameter6;
    }

    public void setParameter6(String parameter6) {
        this.parameter6 = parameter6;
    }

    public String getServingId() {
        return this.servingId;
    }

    public void setServingId(String servingId) {
        this.servingId = servingId;
    }

    public long getCampaignId() {
        return this.campaignId;
    }

    public void setCampaignId(long campaignId) {
        this.campaignId = campaignId;
    }

    public int getLo() {
        return this.lo;
    }

    public void setLo(int lo) {
        this.lo = lo;
    }

    public int getLu() {
        return this.lu;
    }

    public void setLu(int lu) {
        this.lu = lu;
    }

    public int getLx() {
        return this.lx;
    }

    public void setLx(int lx) {
        this.lx = lx;
    }

    public int getLy() {
        return this.ly;
    }

    public void setLy(int ly) {
        this.ly = ly;
    }

    public String getAdunitId() {
        return this.adunitId;
    }

    public void setAdunitId(String adunitId) {
        this.adunitId = adunitId;
    }

    public String getPt() {
        return this.pt;
    }

    public void setPt(String pt) {
        this.pt = pt;
    }

    public String toString() {
        return "TrackingEvent [sequenceNumber=" + this.sequenceNumber + ", network=" + this.network + ", rooted=" + this.rooted + ", timestamp=" + this.timestamp + ", groupId=" + this.groupId + ", type=" + this.type + ", platform=" + this.platform + ", advertisingId=" + this.advertisingId + ", publisherId=" + this.publisherId + ", advertiserId=" + this.advertiserId + ", parameter5=" + this.parameter5 + ", data=" + this.data + ", reportingId=" + this.reportingId + ", appId=" + this.appId + ", appVersion=" + this.appVersion + ", lv=" + this.lv + ", osv=" + this.osv + ", dm=" + this.dm + ", parameter1=" + this.parameter1 + ", parameter2=" + this.parameter2 + ", parameter3=" + this.parameter3 + ", parameter4=" + this.parameter4 + ", parameter6=" + this.parameter6 + ", servingId=" + this.servingId + ", campaignId=" + this.campaignId + ", lo=" + this.lo + ", lu=" + this.lu + ", lx=" + this.lx + ", ly=" + this.ly + ", adunitId=" + this.adunitId + ", pt=" + this.pt + Constants.RequestParameters.RIGHT_BRACKETS;
    }
}
