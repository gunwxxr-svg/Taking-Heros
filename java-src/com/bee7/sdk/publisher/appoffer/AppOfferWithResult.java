package com.bee7.sdk.publisher.appoffer;

import android.util.Pair;
import com.bee7.sdk.common.NonObfuscatable;
import com.bee7.sdk.publisher.GameWallConfiguration;
import com.bee7.sdk.publisher.Publisher;

/* JADX INFO: loaded from: classes4.dex */
public interface AppOfferWithResult extends NonObfuscatable {
    AppOffer getAppOffer();

    Publisher.AppOfferStartOrigin getClickOrigin();

    Pair<Integer, Integer> getGameWallPosition();

    GameWallConfiguration.LayoutType getLayoutType();

    GameWallConfiguration.UnitType getUnitType();

    Boolean isVideoOffered();

    void setAppOffer(AppOffer appOffer);

    void setClickOrigin(Publisher.AppOfferStartOrigin appOfferStartOrigin);

    void setGameWallPosition(Pair<Integer, Integer> pair);

    void setLayoutType(GameWallConfiguration.LayoutType layoutType);

    void setUnitType(GameWallConfiguration.UnitType unitType);

    void setVideoOffered(Boolean bool);
}
