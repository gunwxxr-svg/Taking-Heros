package com.outfit7.talkingfriends.push;

import com.outfit7.funnetworks.push.PushRegistrationObserver;
import com.outfit7.funnetworks.repackaged.com.google.common.base.Preconditions;
import com.outfit7.talkingfriends.event.CommonEvents;
import com.outfit7.talkingfriends.event.EventBus;

/* JADX INFO: loaded from: classes2.dex */
public class EventFiringPushRegistrationObserver implements PushRegistrationObserver {
    private final EventBus eventBus;

    public EventFiringPushRegistrationObserver(EventBus eventBus) {
        this.eventBus = eventBus;
        Preconditions.checkNotNull(eventBus, "eventBus must not be null");
    }

    @Override // com.outfit7.funnetworks.push.PushRegistrationObserver
    public void onRegistered(String registrationId) {
        this.eventBus.postEvent(CommonEvents.PUSH_REGISTRATION, true);
    }

    @Override // com.outfit7.funnetworks.push.PushRegistrationObserver
    public void onUnregistered() {
        this.eventBus.postEvent(CommonEvents.PUSH_REGISTRATION, false);
    }

    @Override // com.outfit7.funnetworks.push.PushRegistrationObserver
    public void onError(String errorId) {
    }
}
