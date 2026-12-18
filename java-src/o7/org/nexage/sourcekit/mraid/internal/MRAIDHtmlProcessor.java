package o7.org.nexage.sourcekit.mraid.internal;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes5.dex */
public class MRAIDHtmlProcessor {
    private static final Pattern REMOVE_MRAD_JS_PATTERN = Pattern.compile("<script\\s+[^>]*\\bsrc\\s*=\\s*([\\\"\\'])mraid\\.js\\1[^>]*>\\s*</script>\\n*", 2);
    private static final Pattern HTML_TAG_PATTERN = Pattern.compile("<html[^>]*>", 2);
    private static final Pattern HEAD_TAG_PATTERN = Pattern.compile("<head[^>]*>", 2);

    public static String processRawHtml(String rawHtml) {
        StringBuffer processedHtml = new StringBuffer(rawHtml);
        Matcher matcher = REMOVE_MRAD_JS_PATTERN.matcher(processedHtml);
        if (matcher.find()) {
            processedHtml.delete(matcher.start(), matcher.end());
        }
        boolean hasHtmlTag = rawHtml.indexOf("<html") != -1;
        boolean hasHeadTag = rawHtml.indexOf("<head") != -1;
        boolean hasBodyTag = rawHtml.indexOf("<body") != -1;
        if ((!hasHtmlTag && (hasHeadTag || hasBodyTag)) || (hasHtmlTag && !hasBodyTag)) {
            return null;
        }
        String ls = System.getProperty("line.separator");
        if (!hasHtmlTag) {
            processedHtml.insert(0, "<html>" + ls + "<head>" + ls + "</head>" + ls + "<body><div align='center'>" + ls);
            processedHtml.append("</div></body>" + ls + "</html>");
        } else if (!hasHeadTag) {
            Matcher matcher2 = HTML_TAG_PATTERN.matcher(processedHtml);
            for (int idx = 0; matcher2.find(idx); idx = matcher2.end()) {
                processedHtml.insert(matcher2.end(), ls + "<head>" + ls + "</head>");
            }
        }
        String styleTag = "<style>" + ls + "body { margin:0; padding:0;}" + ls + "*:not(input) { -webkit-touch-callout:none; -webkit-user-select:none; -webkit-text-size-adjust:none; }" + ls + "</style>";
        Matcher matcher3 = HEAD_TAG_PATTERN.matcher(processedHtml);
        for (int idx2 = 0; matcher3.find(idx2); idx2 = matcher3.end()) {
            processedHtml.insert(matcher3.end(), ls + "<meta name='viewport' content='width=device-width, initial-scale=1.0, minimum-scale=1.0, maximum-scale=1.0, user-scalable=no' />" + ls + styleTag);
        }
        return processedHtml.toString();
    }
}
