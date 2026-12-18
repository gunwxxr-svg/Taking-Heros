package tv.superawesome.lib.saadloader.postprocessor;

import tv.superawesome.lib.samodelspace.saad.SAAd;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes3.dex */
public class SAProcessHTML {
    public static String formatCreativeIntoImageHTML(SAAd ad) {
        String htmlString = ad.creative.details.image != null ? "<a href='_HREF_URL_' target='_blank'><img src='_IMAGE_URL_' width='100%' height='100%' style='object-fit: contain;'/></a>_MOAT_".replace("_IMAGE_URL_", ad.creative.details.image) : "<a href='_HREF_URL_' target='_blank'><img src='_IMAGE_URL_' width='100%' height='100%' style='object-fit: contain;'/></a>_MOAT_";
        if (ad.creative.clickUrl != null) {
            return htmlString.replace("_HREF_URL_", ad.creative.clickUrl);
        }
        return htmlString.replace("<a href='_HREF_URL_' target='_blank'>", "").replace("</a>", "");
    }

    public static String formatCreativeIntoRichMediaHTML(SAAd ad, int random) {
        String richMediaURL = ad.creative.details.url + "?placement=" + ad.placementId + "&line_item=" + ad.lineItemId + "&creative=" + ad.creative.id + "&rnd=" + random;
        return "<iframe style='padding:0;border:0;' width='100%' height='100%' src='_RICH_MEDIA_URL_'></iframe>_MOAT_".replace("_RICH_MEDIA_URL_", richMediaURL);
    }

    public static String formatCreativeIntoTagHTML(SAAd ad) {
        String tagString;
        String tagString2 = ad.creative.details.tag;
        if (ad.creative.clickUrl != null) {
            tagString = tagString2.replace("[click]", ad.creative.clickUrl + "&redir=").replace("[click_enc]", SAUtils.encodeURL(ad.creative.clickUrl));
        } else {
            tagString = tagString2.replace("[click]", "").replace("[click_enc", "");
        }
        return "_TAGDATA__MOAT_".replace("_TAGDATA_", tagString.replace("[keywords]", "").replace("[timestamp]", "").replace("target=\"_blank\"", "").replace("“", "\""));
    }
}
