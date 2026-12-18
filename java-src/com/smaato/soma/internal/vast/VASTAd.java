package com.smaato.soma.internal.vast;

import android.net.Uri;
import com.smaato.soma.CrashReportTemplate;
import com.smaato.soma.internal.extensions.Extension;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.Vector;

/* JADX INFO: loaded from: classes2.dex */
public class VASTAd {
    private String duration;
    private CompanionAd mCompanionAd;
    private List<Extension> mExtensions;
    private String mVideoClickThrough;
    private String videoURL;
    private Map<String, Vector<String>> tackingEvents = new HashMap();
    private Vector<String> mVideoClickTracker = new Vector<>();
    private Vector<String> mImpressionTracker = new Vector<>();
    private Vector<String> mErrorUrls = new Vector<>();

    public CompanionAd getCompanionAd() {
        return this.mCompanionAd;
    }

    public void setCompanionAd(CompanionAd companionAd) {
        this.mCompanionAd = companionAd;
    }

    public void asyncLoadNewBanner() {
    }

    public Uri getVideoURL() {
        return Uri.parse(this.videoURL);
    }

    public void setVideoURL(String videoURL) {
        this.videoURL = videoURL;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDuration() {
        return this.duration;
    }

    public long getDurationInSeconds() {
        return new CrashReportTemplate<Long>() { // from class: com.smaato.soma.internal.vast.VASTAd.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.smaato.soma.CrashReportTemplate
            public Long process() throws Exception {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
                Date date = sdf.parse("1970-01-01 " + VASTAd.this.getDuration());
                return Long.valueOf(date.getTime() / 1000);
            }
        }.execute().longValue();
    }

    public void addTrackingEvent(String key, String value) {
        if (this.tackingEvents.containsKey(key)) {
            this.tackingEvents.get(key).add(value.trim());
            return;
        }
        Vector<String> v = new Vector<>();
        v.add(value.trim());
        this.tackingEvents.put(key, v);
    }

    public Vector<String> getTrackingEvent(String event) {
        return this.tackingEvents.get(event);
    }

    public String getVideoClickThrough() {
        return this.mVideoClickThrough;
    }

    public void setVideoClickThrough(String url) {
        this.mVideoClickThrough = url;
    }

    public void addVideoClickTracking(String videoClickTrackingURL) {
        this.mVideoClickTracker.add(videoClickTrackingURL);
    }

    public void addVideoClickTrackings(List<String> videoClickTrackingURLs) {
        this.mVideoClickTracker.addAll(videoClickTrackingURLs);
    }

    public Vector<String> getVideoClickTracking() {
        return this.mVideoClickTracker;
    }

    public Vector<String> getImpressionTracker() {
        return this.mImpressionTracker;
    }

    public void addImpressionTracker(String impressionTracker) {
        this.mImpressionTracker.add(impressionTracker);
    }

    public void addImpressionTrackers(List<String> impressionTrackers) {
        this.mImpressionTracker.addAll(impressionTrackers);
    }

    public List<Extension> getExtensions() {
        return this.mExtensions;
    }

    public void setExtensions(List<Extension> mExtensions) {
        this.mExtensions = mExtensions;
    }

    public Vector<String> getErrorUrls() {
        return this.mErrorUrls;
    }

    public void addErrorUrl(String errorUrl) {
        this.mErrorUrls.add(errorUrl);
    }

    public void addErrorUrls(List<String> errorUrls) {
        this.mErrorUrls.addAll(errorUrls);
    }

    public void clearErrorUrls() {
        this.mErrorUrls.clear();
    }
}
