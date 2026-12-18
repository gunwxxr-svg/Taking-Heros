package com.smaato.soma.internal;

import android.content.Context;
import com.smaato.soma.ActivityIntentHandler;
import com.smaato.soma.AdType;
import com.smaato.soma.ErrorCode;
import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.BannerStatus;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.extensions.Extension;
import com.smaato.soma.internal.nativead.BannerNativeAd;
import com.smaato.soma.internal.vast.VASTAd;
import com.smaato.soma.mediation.CSMAdFormat;
import com.smaato.soma.mediation.MediationNetworkInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class ReceivedBanner implements ReceivedBannerInterface {
    public static final String TAG = "SOMA_Banner";
    private String mAdText;
    private AdType mAdType;
    private List<String> mBeacons;
    private String mClickUrl;
    private List<Extension> mExtensions;
    private String mImageUrl;
    private String mMediaFile;
    private String mPassbackUrl;
    private String mRichMediaData;
    private String mSci;
    private String mSessionId;
    private BannerNativeAd nativeAd;
    private TreeMap<Integer, MediationNetworkInfo> networkInfoMap;
    private VASTAd vastAd;
    private boolean mHasBeenClicked = false;
    private BannerStatus mStatus = BannerStatus.ERROR;
    private CSMAdFormat mCSMAdFormat = CSMAdFormat.UNDEFINED;
    private boolean isMediationSuccess = false;
    private ErrorCode mErrorCode = ErrorCode.NO_ERROR;
    private String mErrorMessage = "";

    @Override // com.smaato.soma.ReceivedBannerInterface
    public String getPassbackUrl() {
        return this.mPassbackUrl;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public void setPassbackUrl(String mPassbackUrl) {
        this.mPassbackUrl = mPassbackUrl;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public boolean isMediationSuccess() {
        return this.isMediationSuccess;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public void setIsMediationSuccess(boolean isMediationSuccess) {
        this.isMediationSuccess = isMediationSuccess;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public CSMAdFormat getCSMAdFormat() {
        return this.mCSMAdFormat;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public void setCSMAdFormat(CSMAdFormat mCSMAdFormat) {
        this.mCSMAdFormat = mCSMAdFormat;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final String getSessionId() {
        return this.mSessionId;
    }

    public final void setSessionId(String sessionId) {
        this.mSessionId = sessionId;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final BannerStatus getStatus() {
        return this.mStatus;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final void setStatus(BannerStatus status) {
        this.mStatus = status;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final AdType getAdType() {
        return this.mAdType;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final void setAdType(AdType adType) {
        this.mAdType = adType;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final String getRichMediaData() {
        return this.mRichMediaData;
    }

    public final void setRichMediaData(String richMediaData) {
        this.mRichMediaData = richMediaData;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final String getClickUrl() {
        return this.mClickUrl;
    }

    public final void setClickUrl(String clickUrl) {
        this.mClickUrl = clickUrl;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final List<String> getBeacons() {
        return this.mBeacons;
    }

    public final void setBeacons(List<String> beacons) {
        this.mBeacons = beacons;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final String getAdText() {
        return this.mAdText;
    }

    public final void setAdText(String adText) {
        this.mAdText = adText;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public String getSci() {
        return this.mSci;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public void setSci(String mSci) {
        this.mSci = mSci;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final String getImageUrl() {
        return this.mImageUrl;
    }

    public final void setImageUrl(String imageUrl) {
        this.mImageUrl = imageUrl;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final ErrorCode getErrorCode() {
        return this.mErrorCode;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final void setErrorCode(ErrorCode errorCode) {
        this.mErrorCode = errorCode;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final String getErrorMessage() {
        return this.mErrorMessage;
    }

    public final void setErrorMessage(String errorMessage) {
        this.mErrorMessage = errorMessage;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public final void openLandingPage(Context context) {
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.internal.ReceivedBanner.1
        });
        if (!this.mHasBeenClicked && getClickUrl() != null && getClickUrl().length() > 0) {
            this.mHasBeenClicked = true;
            ActivityIntentHandler.openBrowserApp(getClickUrl(), context);
        }
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public List<Extension> getExtensions() {
        return this.mExtensions;
    }

    public void addExtension(Extension extension) {
        if (this.mExtensions == null) {
            this.mExtensions = new ArrayList();
        }
        this.mExtensions.add(extension);
    }

    public void setExtensions(List<Extension> extensions) {
        this.mExtensions = extensions;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public VASTAd getVastAd() {
        return this.vastAd;
    }

    public void setVastAd(VASTAd vastAd) {
        this.vastAd = vastAd;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public BannerNativeAd getNativeAd() {
        return this.nativeAd;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public void setNativeAd(BannerNativeAd nativeAd) {
        this.nativeAd = nativeAd;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public void setNetworkInfoMap(TreeMap<Integer, MediationNetworkInfo> networkInfoMap) {
        this.networkInfoMap = networkInfoMap;
    }

    @Override // com.smaato.soma.ReceivedBannerInterface
    public TreeMap<Integer, MediationNetworkInfo> getMediationNetworkInfo() {
        return this.networkInfoMap;
    }
}
