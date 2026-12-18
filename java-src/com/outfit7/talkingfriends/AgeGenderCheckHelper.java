package com.outfit7.talkingfriends;

import android.content.Context;
import com.outfit7.funnetworks.grid.GridManager;
import com.outfit7.funnetworks.util.NonObfuscatable;
import com.outfit7.funnetworks.util.Util;
import java.io.IOException;
import org.codehaus.jackson.annotate.JsonProperty;

/* JADX INFO: loaded from: classes.dex */
public class AgeGenderCheckHelper implements NonObfuscatable {

    @JsonProperty(GridManager.FB_USER_DATA)
    public uD uD = new uD();

    public static class uD implements NonObfuscatable {

        @JsonProperty(GridManager.FB_USER_DATA_AGE_GATE_YEAR_OF_BIRTH)
        public String aGBY = null;

        @JsonProperty(GridManager.FB_USER_DATA_AGE_GATE_GENDER)
        public String aGG = null;
    }

    public static boolean canPassAge(Context context) {
        try {
            AgeGenderCheckHelper grid = (AgeGenderCheckHelper) Util.JSONToObj(context, GridManager.FILE_JSON_RESPONSE, AgeGenderCheckHelper.class);
            if (grid != null && grid.uD != null && grid.uD.aGBY != null) {
                return true;
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static boolean canPassGender(Context context) {
        try {
            AgeGenderCheckHelper grid = (AgeGenderCheckHelper) Util.JSONToObj(context, GridManager.FILE_JSON_RESPONSE, AgeGenderCheckHelper.class);
            if (grid != null && grid.uD != null && grid.uD.aGG != null) {
                return true;
            }
            return false;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
