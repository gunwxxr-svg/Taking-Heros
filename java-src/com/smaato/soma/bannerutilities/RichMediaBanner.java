package com.smaato.soma.bannerutilities;

import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.BannerHtmlUtils;
import com.smaato.soma.debug.Debugger;
import com.smaato.soma.internal.ReceivedBanner;
import com.smaato.soma.test.DummyConnector;

/* JADX INFO: loaded from: classes4.dex */
public class RichMediaBanner extends AbstractBannerPackage {
    @Override // com.smaato.soma.bannerutilities.AbstractBannerPackage
    protected final String createPage(ReceivedBannerInterface richMediaBanner, int width, int height, boolean isFullScreen) {
        String mediaData;
        String centerStyle;
        Debugger.methodStart(new Object() { // from class: com.smaato.soma.bannerutilities.RichMediaBanner.1
        });
        ReceivedBanner banner = DummyConnector.getInstance().getNextBanner();
        if (banner != null && banner.getRichMediaData() != null) {
            mediaData = banner.getRichMediaData();
        } else {
            mediaData = richMediaBanner.getRichMediaData();
        }
        if (mediaData.contains("style=")) {
            centerStyle = "";
        } else {
            centerStyle = BannerHtmlUtils.getCenterContentCSS();
        }
        return "<!DOCTYPE html><html lang='en' style='height:100%;'>  <head>    <meta name='viewport' content='width=device-width,height=device-height,initial-scale=1.0'/>    <script src='http://soma-assets.smaato.net/js/ormma_bridge.js' type='text/javascript'></script>    <script src='https://soma-assets.smaato.net/js/ormma2.min.js' type='text/javascript'></script>  </head>  <body style='margin: 0; padding: 0; min-height:100%; " + centerStyle + "'>    <div id='smaato-ad-container'>" + mediaData + getExtensionScriptsString(richMediaBanner) + "    </div>  </body></html>";
    }
}
