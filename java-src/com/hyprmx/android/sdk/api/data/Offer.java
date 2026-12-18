package com.hyprmx.android.sdk.api.data;

import com.hyprmx.android.sdk.ApiHelperImpl;
import com.hyprmx.android.sdk.utility.HyprMXProperties;
import com.hyprmx.android.sdk.utility.Utils;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Offer implements Serializable {
    private static final String FIELD_ALLOWED_ORIENTATION = "allowed_orientation";
    private static final String FIELD_CANCELLATION_DIALOG = "cancellation_dialog";
    private static final String FIELD_CATALOG_FRAME_URL = "catalog_frame_url";
    private static final String FIELD_DESCRIPTION = "description";
    private static final String FIELD_ID = "id";
    private static final String FIELD_OFFER_INITIATION_TIMEOUT = "offer_initiation_timeout_in_seconds";
    private static final String FIELD_PRELOAD_MRAID_PAGE_READY_TIMEOUT = "preloaded_mraid_page_ready_timeout";
    private static final String FIELD_PRELOAD_PLAYER_URL = "preload_player_url";
    private static final String FIELD_RELAY_PROMISE_TOKEN = "relay_promise_token";
    private static final String FIELD_REWARD_ID = "reward_id";
    private static final String FIELD_REWARD_QUANTITY = "reward_quantity";
    private static final String FIELD_REWARD_TEXT = "reward_text";
    private static final String FIELD_REWARD_TOKEN = "reward_token";
    private static final String FIELD_SHOW_CLOSE_BUTTON = "show_close_button";
    private static final String FIELD_SKIP_PROSCENIUM = "skip_proscenium";
    private static final String FIELD_SKIP_THANK_YOU_SCREEN = "skip_thank_you_screen";
    private static final String FIELD_TITLE = "title";
    private static final String FIELD_TYPE = "type";
    private static final String FIELD_WEBVIEW_TIMEOUT = "webview_timeout";
    public final String allowedOrientation;
    public CancellationDialog cancellationDialog;
    public final String catalogFrameUrl;
    public final String description;
    public final String id;
    public final int offerInitiationTimeout;
    public final int preloadMraidPageReadyTimeout;
    public String preloadPlayerUrl;
    public final boolean relayPromiseToken;
    final String rewardId;
    final int rewardQuantity;
    final String rewardText;
    final String rewardToken;
    public final boolean showCloseButton;
    public final boolean skipProscenium;
    public final boolean skipThankYouScreen;
    final String title;
    private String transactionId;
    public final String type;
    public int webviewTimeout;

    public static Offer fromJson(String jsonString) throws JSONException {
        JSONObject jSONObject = new JSONObject(jsonString);
        String strOptString = Utils.optString(jSONObject, "id");
        String strOptString2 = Utils.optString(jSONObject, "title");
        String strOptString3 = Utils.optString(jSONObject, "description");
        String strOptString4 = Utils.optString(jSONObject, "type");
        String validatedUrlString = Utils.getValidatedUrlString(jSONObject, FIELD_CATALOG_FRAME_URL, HyprMXProperties.getBaseUrl() + ApiHelperImpl.PLAYER, DependencyHolder.getInstance().getApiHelper());
        String strOptString5 = Utils.optString(jSONObject, "reward_id");
        String strOptString6 = Utils.optString(jSONObject, FIELD_REWARD_TEXT);
        String strOptString7 = Utils.optString(jSONObject, "reward_token");
        int iOptInt = jSONObject.optInt(FIELD_REWARD_QUANTITY);
        boolean zOptBoolean = jSONObject.optBoolean(FIELD_SHOW_CLOSE_BUTTON);
        int iOptInt2 = jSONObject.optInt(FIELD_OFFER_INITIATION_TIMEOUT, 8);
        return new Offer(strOptString, strOptString2, strOptString3, strOptString4, validatedUrlString, strOptString5, strOptString6, strOptString7, iOptInt, zOptBoolean, iOptInt2, jSONObject.optBoolean(FIELD_SKIP_PROSCENIUM), jSONObject.optBoolean(FIELD_SKIP_THANK_YOU_SCREEN), Utils.optString(jSONObject, FIELD_ALLOWED_ORIENTATION), jSONObject.optInt(FIELD_WEBVIEW_TIMEOUT, 1200), jSONObject.optBoolean(FIELD_RELAY_PROMISE_TOKEN), Utils.getValidatedUrlString(jSONObject, FIELD_PRELOAD_PLAYER_URL, null, DependencyHolder.getInstance().getApiHelper()), jSONObject.optInt(FIELD_PRELOAD_MRAID_PAGE_READY_TIMEOUT, iOptInt2), CancellationDialog.fromJson(Utils.optString(jSONObject, FIELD_CANCELLATION_DIALOG)));
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class CancellationDialog implements Serializable {
        private static final String FIELD_CONTINUE = "continue";
        private static final String FIELD_EXIT = "exit";
        private static final String FIELD_MESSAGE = "message";
        public final String continueText;
        public final String exitText;
        public final String messageText;

        public static CancellationDialog fromJson(String jsonString) throws JSONException {
            if (jsonString == null) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(jsonString);
            return new CancellationDialog(Utils.optString(jSONObject, "message"), Utils.optString(jSONObject, "exit"), Utils.optString(jSONObject, FIELD_CONTINUE));
        }

        public CancellationDialog(String messageText, String exitText, String continueText) {
            this.messageText = messageText;
            this.exitText = exitText;
            this.continueText = continueText;
        }
    }

    Offer(String id, String title, String description, String type, String catalogFrameUrl, String rewardId, String rewardText, String rewardToken, int rewardQuantity, boolean showCloseButton, int offerInitiationTimeout, boolean skipProscenium, boolean skipThankYouScreen, String allowedOrientation, boolean relayPromiseToken, int preloadMraidPageReadyTimeout, CancellationDialog cancellationDialog) {
        this.webviewTimeout = 1200;
        this.id = id;
        this.title = title;
        this.description = description;
        this.type = type;
        this.catalogFrameUrl = catalogFrameUrl;
        this.rewardId = rewardId;
        this.rewardText = rewardText;
        this.rewardToken = rewardToken;
        this.rewardQuantity = rewardQuantity;
        this.showCloseButton = showCloseButton;
        this.offerInitiationTimeout = offerInitiationTimeout;
        this.skipProscenium = skipProscenium;
        this.skipThankYouScreen = skipThankYouScreen;
        this.allowedOrientation = allowedOrientation;
        this.relayPromiseToken = relayPromiseToken;
        this.preloadMraidPageReadyTimeout = preloadMraidPageReadyTimeout;
        this.cancellationDialog = cancellationDialog;
    }

    Offer(String id, String title, String description, String type, String catalogFrameUrl, String rewardId, String rewardText, String rewardToken, int rewardQuantity, boolean showCloseButton, int offerInitiationTimeout, boolean skipProscenium, boolean skipThankYouScreen, String allowedOrientation, int webviewTimeout, boolean relayPromiseToken, String preloadPlayerUrl, int preloadMraidPageReadyTimeout, CancellationDialog cancellationDialog) {
        this(id, title, description, type, catalogFrameUrl, rewardId, rewardText, rewardToken, rewardQuantity, showCloseButton, offerInitiationTimeout, skipProscenium, skipThankYouScreen, allowedOrientation, relayPromiseToken, preloadMraidPageReadyTimeout, cancellationDialog);
        this.webviewTimeout = webviewTimeout;
        this.preloadPlayerUrl = preloadPlayerUrl;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public String getTitle() {
        return this.title;
    }

    public String getRewardId() {
        return this.rewardId;
    }

    public String getRewardText() {
        return this.rewardText;
    }

    public String getRewardToken() {
        return this.rewardToken;
    }

    public int getRewardQuantity() {
        return this.rewardQuantity;
    }

    @Deprecated
    public static JSONObject toJson(Offer offer) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", offer.id);
        jSONObject.put("title", offer.title);
        jSONObject.put("description", offer.description);
        jSONObject.put("type", offer.type);
        jSONObject.put(FIELD_CATALOG_FRAME_URL, offer.catalogFrameUrl);
        jSONObject.put("reward_id", offer.rewardId);
        jSONObject.put(FIELD_REWARD_TEXT, offer.rewardText);
        jSONObject.put(FIELD_REWARD_QUANTITY, offer.rewardQuantity);
        jSONObject.put("reward_token", offer.rewardToken);
        jSONObject.put(FIELD_SHOW_CLOSE_BUTTON, offer.showCloseButton);
        jSONObject.put(FIELD_OFFER_INITIATION_TIMEOUT, offer.offerInitiationTimeout);
        jSONObject.put(FIELD_PRELOAD_MRAID_PAGE_READY_TIMEOUT, offer.preloadMraidPageReadyTimeout);
        jSONObject.put(FIELD_SKIP_PROSCENIUM, offer.skipProscenium);
        jSONObject.put(FIELD_SKIP_THANK_YOU_SCREEN, offer.skipThankYouScreen);
        jSONObject.put(FIELD_WEBVIEW_TIMEOUT, offer.webviewTimeout);
        jSONObject.put(FIELD_RELAY_PROMISE_TOKEN, offer.relayPromiseToken);
        jSONObject.put(FIELD_PRELOAD_PLAYER_URL, offer.preloadPlayerUrl);
        return jSONObject;
    }
}
