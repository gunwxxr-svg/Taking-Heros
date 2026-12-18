package iqzone;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;

/* JADX INFO: compiled from: RenderEngineProvider.java */
/* JADX INFO: loaded from: classes4.dex */
public class gt {
    private final int a;
    private final fj b;

    public gt(fj context, int renderEngineType) {
        this.b = context;
        this.a = renderEngineType;
    }

    public gq a(Map<String, String> properties, gi listener) throws gv {
        a(properties);
        switch (this.a) {
            case 1:
                gq returnVal = this.b.a(this.b, properties, listener);
                return returnVal;
            case 2:
                gq returnVal2 = this.b.b(this.b, properties, listener);
                return returnVal2;
            case 3:
                gq returnVal3 = this.b.c(this.b, properties, listener);
                return returnVal3;
            case 4:
                gq returnVal4 = new gu(this.b, properties, listener);
                return returnVal4;
            case 5:
                gq returnVal5 = this.b.e(this.b, properties, listener);
                return returnVal5;
            case 6:
                gq returnVal6 = this.b.b(this.b, properties, listener);
                return returnVal6;
            default:
                throw new RuntimeException("render type not useable" + this.a);
        }
    }

    private void a(Map<String, String> properties) {
        String rewardedCompletionURL = properties.get("RESPONSE_HEADER_x-rewarded-video-completion-url");
        if (rewardedCompletionURL != null && !rewardedCompletionURL.isEmpty()) {
            String rewardName = properties.get("RESPONSE_HEADER_x-rewarded-video-currency-name");
            String rewardAmount = properties.get("RESPONSE_HEADER_x-rewarded-video-currency-amount");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(rewardedCompletionURL);
            stringBuilder.append("&customer_id=");
            stringBuilder.append("&rcn=");
            if (rewardName != null) {
                try {
                    stringBuilder.append(URLEncoder.encode(rewardName, "UTF-8"));
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
            stringBuilder.append("&rca=");
            if (rewardAmount != null) {
                try {
                    stringBuilder.append(URLEncoder.encode(rewardAmount, "UTF-8"));
                } catch (UnsupportedEncodingException e2) {
                    e2.printStackTrace();
                }
            }
            stringBuilder.append("&nv=4.8.0");
            stringBuilder.append("&v=1");
            properties.put("REWARDED_VIDEO_COMPLETION_URL", stringBuilder.toString());
        }
    }
}
