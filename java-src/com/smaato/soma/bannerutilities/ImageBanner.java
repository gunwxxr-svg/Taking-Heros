package com.smaato.soma.bannerutilities;

import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.bannerutilities.constant.BannerHtmlUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ImageBanner extends AbstractBannerPackage {
    @Override // com.smaato.soma.bannerutilities.AbstractBannerPackage
    protected final String createPage(ReceivedBannerInterface imageBanner, int width, int height, boolean isFullScreen) {
        return "<!DOCTYPE html><html lang='en' style='height:100%;'>  <head>    <meta name='viewport' content='width=device-width,height=device-height,initial-scale=1.0'/>    <script>      var clicked = false;      function isClicked() {        if(!clicked) { clicked = true; return false; }        return clicked;      }      window.onclick = function() {        if(!isClicked()) { window.location='" + imageBanner.getClickUrl() + "'; }      };    </script>  </head>  <body style='margin: 0; padding: 0; background:black; min-height:100%; " + BannerHtmlUtils.getCenterContentCSS() + "' >    <div id='smaato-ad-container'>      <img style='display: inline; height: auto; max-width: 100%;' src='" + imageBanner.getImageUrl() + "'/>" + getExtensionScriptsString(imageBanner) + "    </div>  </body></html>";
    }
}
