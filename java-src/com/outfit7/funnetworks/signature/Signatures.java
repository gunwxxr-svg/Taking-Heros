package com.outfit7.funnetworks.signature;

/* JADX INFO: loaded from: classes3.dex */
public class Signatures {
    private String eventSignatureMagic;
    private String exceptionSignatureMagic;
    private String iapSignatureMagic;
    private String playerIdSignatureMagic;
    private String pushSignatureMagic;
    private String signatureMagic;

    String getSignatureMagic() {
        return this.signatureMagic;
    }

    String getIapSignatureMagic() {
        return this.iapSignatureMagic;
    }

    String getEventSignatureMagic() {
        return this.eventSignatureMagic;
    }

    String getPushSignatureMagic() {
        return this.pushSignatureMagic;
    }

    String getPlayerIdSignatureMagic() {
        return this.playerIdSignatureMagic;
    }

    String getExceptionSignatureMagic() {
        return this.exceptionSignatureMagic;
    }
}
