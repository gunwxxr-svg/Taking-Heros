package o7.org.nexage.sourcekit.vast.model;

import com.mintegral.msdk.MIntegralConstans;
import com.my.target.bj;

/* JADX INFO: loaded from: classes3.dex */
public enum VAST_DOC_ELEMENTS {
    vastVersion(MIntegralConstans.NATIVE_VIDEO_VERSION),
    vasts("VASTS"),
    vastAdTagURI(bj.fF),
    vastVersionAttribute("version");

    private String value;

    VAST_DOC_ELEMENTS(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }
}
