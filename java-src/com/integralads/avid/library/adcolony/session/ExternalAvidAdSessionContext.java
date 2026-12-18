package com.integralads.avid.library.adcolony.session;

/* JADX INFO: loaded from: classes4.dex */
public class ExternalAvidAdSessionContext {
    private String a;
    private boolean b;

    public ExternalAvidAdSessionContext(String partnerVersion) {
        this(partnerVersion, false);
    }

    public ExternalAvidAdSessionContext(String partnerVersion, boolean isDeferred) {
        this.a = partnerVersion;
        this.b = isDeferred;
    }

    public String getPartnerVersion() {
        return this.a;
    }

    public boolean isDeferred() {
        return this.b;
    }
}
