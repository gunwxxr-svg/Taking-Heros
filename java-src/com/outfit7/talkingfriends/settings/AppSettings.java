package com.outfit7.talkingfriends.settings;

import com.outfit7.talkingfriends.MainProxy;
import com.outfit7.talkingfriends.billing.PurchaseManager;
import com.outfit7.talkingfriends.billing.impl.PurchaseManagerImpl;

/* JADX INFO: loaded from: classes4.dex */
public class AppSettings extends BaseSettings {
    @Override // com.outfit7.talkingfriends.settings.BaseSettings
    public boolean allowPush() {
        return true;
    }

    @Override // com.outfit7.talkingfriends.settings.BaseSettings
    public PurchaseManager getPurchaseManager(MainProxy main) {
        return new PurchaseManagerImpl(main, main.getEventBus());
    }
}
