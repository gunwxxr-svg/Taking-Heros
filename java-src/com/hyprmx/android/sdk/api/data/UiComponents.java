package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.utility.Utils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class UiComponents {
    private static final String FIELD_NO_OFFER = "no_offer";
    private static final String FIELD_USER_INFO_FORM = "user_info_form";
    private static final String FIELD_WEB_LOADING_SCREEN = "web_loading_screen";
    public final NoOffer noOffer;
    public final UserInfoForm userInfoForm;
    public final WebLoadingScreen webLoadingScreen;

    public static UiComponents fromJson(String jsonString) throws JSONException {
        if (jsonString == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(jsonString);
        return new UiComponents(NoOffer.fromJson(jSONObject.optJSONObject(FIELD_NO_OFFER).toString()), UserInfoForm.fromJson(jSONObject.optJSONObject(FIELD_USER_INFO_FORM).toString()), WebLoadingScreen.fromJson(jSONObject.optJSONObject(FIELD_WEB_LOADING_SCREEN).toString()));
    }

    UiComponents(NoOffer noOffer, UserInfoForm userInfo, WebLoadingScreen webLoadingScreen) {
        this.userInfoForm = userInfo;
        this.noOffer = noOffer;
        this.webLoadingScreen = webLoadingScreen;
    }

    public static final class WebLoadingScreen {
        private static final String FIELD_BACKGROUND_COLOR = "background_color";
        private static final String FIELD_IMAGE = "image";
        public final String webLoadingBackgroundColorString;
        public final List<ImageWrapper> webLoadingScreenImage;

        public static WebLoadingScreen fromJson(String jsonString) throws JSONException {
            JSONObject jSONObject = new JSONObject(jsonString);
            return new WebLoadingScreen(Utils.optString(jSONObject, FIELD_BACKGROUND_COLOR), ImageWrapper.fromJsonArray(jSONObject.optJSONArray("image")));
        }

        WebLoadingScreen(String backgroundColor, List<ImageWrapper> webLoadingScreenImages) {
            this.webLoadingBackgroundColorString = backgroundColor;
            this.webLoadingScreenImage = webLoadingScreenImages;
        }
    }
}
