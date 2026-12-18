package com.bee7.sdk.adunit;

import com.bee7.sdk.common.NonObfuscatable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractVideoPlayer implements NonObfuscatable {
    public static final String PREF_COM_PLAYER = "bee7PlayerConf";
    public static final String PREF_PLAYER_MUTE_CONF_KEY = "pref_player_mute_conf_key";

    protected abstract void preparePlayer();

    protected abstract void releasePlayer();
}
