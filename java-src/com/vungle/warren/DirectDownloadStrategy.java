package com.vungle.warren;

/* JADX INFO: loaded from: classes5.dex */
public class DirectDownloadStrategy implements DownloadStrategy {
    private PublisherDirectDownload directDownload;

    public DirectDownloadStrategy(PublisherDirectDownload directDownload) {
        this.directDownload = directDownload;
    }

    @Override // com.vungle.warren.DownloadStrategy
    public void isApplicationAvailable(String marketId, final DownloadStrategy.VerificationCallback downloadVerificationResult) {
        DirectDownloadAdapter directDownloadAdapter = new DirectDownloadAdapter(this.directDownload, marketId);
        directDownloadAdapter.getSdkDownloadClient().setAppMarketValidation(new SDKDownloadClient.ValidationCheck() { // from class: com.vungle.warren.DirectDownloadStrategy.1
            @Override // com.vungle.warren.SDKDownloadClient.ValidationCheck
            public void validateAppPresenceInMarket(boolean isAppInMarket) {
                downloadVerificationResult.onResult(isAppInMarket);
            }
        });
        directDownloadAdapter.getSdkDownloadClient().sendValidation(marketId);
    }
}
