package com.outfit7.talkingfriends.addon;

/* JADX INFO: loaded from: classes3.dex */
public class AddOnChangeEvent {
    private final AddOn addOn;
    private final AddOn.State previousState;

    public AddOnChangeEvent(AddOn addOn, AddOn.State previousState) {
        this.addOn = addOn;
        this.previousState = previousState;
    }

    public AddOn getAddOn() {
        return this.addOn;
    }

    public AddOn.State getPreviousState() {
        return this.previousState;
    }
}
