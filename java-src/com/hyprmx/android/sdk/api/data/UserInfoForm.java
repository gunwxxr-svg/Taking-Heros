package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.api.data.prequal.Footer;
import com.hyprmx.android.sdk.utility.Utils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class UserInfoForm {
    private static final String FIELD_BACKGROUND_ALPHA = "background_alpha";
    private static final String FIELD_BACKGROUND_COLOR = "background_color";
    private static final String FIELD_BACKGROUND_IMAGE = "background_image";
    private static final String FIELD_FOOTER_IMAGE = "footer_image";
    private static final String FIELD_SUBMIT_BUTTON_IMAGE = "submit_button_image";
    private static final String FIELD_TITLE = "title";
    private static final String FIELD_TITLE_BACKGROUND_IMAGE = "title_background_image";
    private static final String FIELD_TITLE_COLOR = "title_color";
    private static final String FIELD_TITLE_SIZE = "title_size";
    private static final String FIELD_TITLE_TRANSITION_IMAGE = "title_transition_image";
    public final float background_alpha;
    public final String background_color;
    public final List<ImageWrapper> background_image;
    public final Footer footer;
    public final List<ImageWrapper> footer_image;
    public final List<ImageWrapper> submit_button_image;
    public final String title;
    public final List<ImageWrapper> title_background_image;
    public final String title_color;
    public final int title_size;
    public final List<ImageWrapper> title_transition_image;

    public static UserInfoForm fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        String strOptString = Utils.optString(jSONObject, "title");
        String strOptString2 = Utils.optString(jSONObject, FIELD_TITLE_COLOR);
        int iOptInt = jSONObject.optInt(FIELD_TITLE_SIZE);
        return new UserInfoForm(strOptString, strOptString2, Utils.optString(jSONObject, FIELD_BACKGROUND_COLOR), iOptInt, (float) jSONObject.optDouble(FIELD_BACKGROUND_ALPHA), ImageWrapper.fromJsonArray(jSONObject.optJSONArray(FIELD_BACKGROUND_IMAGE)), ImageWrapper.fromJsonArray(jSONObject.optJSONArray(FIELD_SUBMIT_BUTTON_IMAGE)), ImageWrapper.fromJsonArray(jSONObject.optJSONArray(FIELD_FOOTER_IMAGE)), ImageWrapper.fromJsonArray(jSONObject.optJSONArray(FIELD_TITLE_BACKGROUND_IMAGE)), ImageWrapper.fromJsonArray(jSONObject.optJSONArray(FIELD_TITLE_TRANSITION_IMAGE)), Footer.fromJson(jSONObject.optJSONObject(Footer.FIELD_FOOTER)));
    }

    public UserInfoForm(String title, String titleColor, String backgroundColor, int titleSize, float backgroundAlpha, List<ImageWrapper> backgroundImages, List<ImageWrapper> submitButtonImages, List<ImageWrapper> footerImages, List<ImageWrapper> titleBackgroundImages, List<ImageWrapper> titleTransitionImages, Footer footer) {
        this.title = title;
        this.title_color = titleColor;
        this.background_color = backgroundColor;
        this.title_size = titleSize;
        this.background_alpha = backgroundAlpha;
        this.background_image = backgroundImages;
        this.submit_button_image = submitButtonImages;
        this.footer_image = footerImages;
        this.title_background_image = titleBackgroundImages;
        this.title_transition_image = titleTransitionImages;
        this.footer = footer;
    }
}
