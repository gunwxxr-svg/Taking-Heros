package com.mopub.common;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.mopub.common.event.BaseEvent;
import com.mopub.common.logging.MoPubLog;
import com.mopub.common.util.Intents;
import com.mopub.exceptions.IntentNotResolvableException;
import com.mopub.exceptions.UrlParseException;
import com.mopub.network.TrackingRequest;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.net.URISyntaxException;
import java.util.List;
import o7.org.nexage.sourcekit.mraid.MRAIDNativeFeature;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes4.dex */
public abstract class UrlAction {
    private static final /* synthetic */ UrlAction[] $VALUES = null;
    public static final UrlAction FOLLOW_DEEP_LINK = null;
    public static final UrlAction FOLLOW_DEEP_LINK_WITH_FALLBACK = null;
    public static final UrlAction HANDLE_MOPUB_SCHEME = null;
    public static final UrlAction HANDLE_PHONE_SCHEME = null;
    public static final UrlAction HANDLE_SHARE_TWEET = null;
    public static final UrlAction IGNORE_ABOUT_SCHEME = null;
    public static final UrlAction NOOP = null;
    public static final UrlAction OPEN_APP_MARKET = null;
    public static final UrlAction OPEN_IN_APP_BROWSER = null;
    public static final UrlAction OPEN_NATIVE_BROWSER = null;
    private final boolean mRequiresUserInteraction;

    static {
        Logger.d("MoPub|SafeDK: Execution> Lcom/mopub/common/UrlAction;-><clinit>()V");
        StartTimeStats startTimeStats = StartTimeStats.getInstance();
        startTimeStats.startMeasure("com.mopub", "Lcom/mopub/common/UrlAction;-><clinit>()V");
        safedk_UrlAction_clinit_81fdad2bdd471b900838afd22d59f90b();
        startTimeStats.stopMeasure("Lcom/mopub/common/UrlAction;-><clinit>()V");
    }

    protected abstract void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String str) throws IntentNotResolvableException;

    public abstract boolean shouldTryHandlingUrl(@NonNull Uri uri);

    public static UrlAction valueOf(String name) {
        return (UrlAction) Enum.valueOf(UrlAction.class, name);
    }

    public static UrlAction[] values() {
        return (UrlAction[]) $VALUES.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void safedk_UrlAction_clinit_81fdad2bdd471b900838afd22d59f90b() {
        HANDLE_MOPUB_SCHEME = new UrlAction("HANDLE_MOPUB_SCHEME", 0, 0 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.1
            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                return "mopub".equalsIgnoreCase(uri.getScheme());
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
                String host = uri.getHost();
                UrlHandler.MoPubSchemeListener moPubSchemeListener = urlHandler.getMoPubSchemeListener();
                if ("finishLoad".equalsIgnoreCase(host)) {
                    moPubSchemeListener.onFinishLoad();
                } else if ("close".equalsIgnoreCase(host)) {
                    moPubSchemeListener.onClose();
                } else {
                    if ("failLoad".equalsIgnoreCase(host)) {
                        moPubSchemeListener.onFailLoad();
                        return;
                    }
                    throw new IntentNotResolvableException("Could not handle MoPub Scheme url: " + uri);
                }
            }
        };
        IGNORE_ABOUT_SCHEME = new UrlAction("IGNORE_ABOUT_SCHEME", 1, 0 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.2
            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                return "about".equalsIgnoreCase(uri.getScheme());
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
                MoPubLog.d("Link to about page ignored.");
            }
        };
        HANDLE_PHONE_SCHEME = new UrlAction("HANDLE_PHONE_SCHEME", 2, 1 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.3
            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                String scheme = uri.getScheme();
                return MRAIDNativeFeature.TEL.equalsIgnoreCase(scheme) || "voicemail".equalsIgnoreCase(scheme) || MRAIDNativeFeature.SMS.equalsIgnoreCase(scheme) || "mailto".equalsIgnoreCase(scheme) || "geo".equalsIgnoreCase(scheme) || "google.streetview".equalsIgnoreCase(scheme);
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
                String errorMessage = "Could not handle intent with URI: " + uri + "\n\tIs this intent supported on your phone?";
                Intents.launchActionViewIntent(context, uri, errorMessage);
            }
        };
        OPEN_NATIVE_BROWSER = new UrlAction("OPEN_NATIVE_BROWSER", 3, 1 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.4
            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                String scheme = uri.getScheme();
                if (Constants.HTTP.equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme)) {
                    return MoPub.getBrowserAgent() == MoPub.BrowserAgent.NATIVE;
                }
                return "mopubnativebrowser".equalsIgnoreCase(scheme);
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
                String errorMessage = "Unable to load mopub native browser url: " + uri;
                try {
                    Intent intent = Intents.intentForNativeBrowserScheme(uri);
                    Intents.launchIntentForUserClick(context, intent, errorMessage);
                } catch (UrlParseException e) {
                    throw new IntentNotResolvableException(errorMessage + "\n\t" + e.getMessage());
                }
            }
        };
        OPEN_APP_MARKET = new UrlAction("OPEN_APP_MARKET", 4, 1 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.5
            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                String scheme = uri.getScheme();
                String host = uri.getHost();
                return "play.google.com".equalsIgnoreCase(host) || "market.android.com".equalsIgnoreCase(host) || "market".equalsIgnoreCase(scheme) || uri.toString().toLowerCase().startsWith("play.google.com/") || uri.toString().toLowerCase().startsWith("market.android.com/");
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
                Intents.launchApplicationUrl(context, uri);
            }
        };
        OPEN_IN_APP_BROWSER = new UrlAction("OPEN_IN_APP_BROWSER", 5, 1 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.6
            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                String scheme = uri.getScheme();
                return Constants.HTTP.equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme);
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
                if (!urlHandler.shouldSkipShowMoPubBrowser()) {
                    Intents.showMoPubBrowserForUrl(context, uri, creativeId);
                }
            }
        };
        HANDLE_SHARE_TWEET = new UrlAction("HANDLE_SHARE_TWEET", 6, 1 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.7
            public static Intent safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(Intent p0, CharSequence p1) {
                Logger.d("SafeDK-Special|SafeDK: Call> Landroid/content/Intent;->createChooser(Landroid/content/Intent;Ljava/lang/CharSequence;)Landroid/content/Intent;");
                return p0 == null ? (Intent) DexBridge.generateEmptyObject("Landroid/content/Intent;") : Intent.createChooser(p0, p1);
            }

            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                Preconditions.checkNotNull(uri);
                return "mopubshare".equalsIgnoreCase(uri.getScheme()) && "tweet".equalsIgnoreCase(uri.getHost());
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
                Preconditions.checkNotNull(context);
                Preconditions.checkNotNull(uri);
                String errorMessage = "Could not handle share tweet intent with URI " + uri;
                try {
                    Intent shareTweetIntent = Intents.intentForShareTweet(uri);
                    Intent chooserIntent = safedk_Intent_createChooser_117098a68c6c24b1391dfc307f665afb(shareTweetIntent, "Share via");
                    Intents.launchIntentForUserClick(context, chooserIntent, errorMessage);
                } catch (UrlParseException e) {
                    throw new IntentNotResolvableException(errorMessage + "\n\t" + e.getMessage());
                }
            }
        };
        FOLLOW_DEEP_LINK_WITH_FALLBACK = new UrlAction("FOLLOW_DEEP_LINK_WITH_FALLBACK", 7, 1 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.8
            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                return "deeplink+".equalsIgnoreCase(uri.getScheme());
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
                if (!"navigate".equalsIgnoreCase(uri.getHost())) {
                    throw new IntentNotResolvableException("Deeplink+ URL did not have 'navigate' as the host.");
                }
                try {
                    String primaryUrl = uri.getQueryParameter("primaryUrl");
                    List<String> primaryTrackingUrls = uri.getQueryParameters("primaryTrackingUrl");
                    String fallbackUrl = uri.getQueryParameter("fallbackUrl");
                    List<String> fallbackTrackingUrls = uri.getQueryParameters("fallbackTrackingUrl");
                    if (primaryUrl == null) {
                        throw new IntentNotResolvableException("Deeplink+ did not have 'primaryUrl' query param.");
                    }
                    Uri primaryUri = Uri.parse(primaryUrl);
                    if (shouldTryHandlingUrl(primaryUri)) {
                        throw new IntentNotResolvableException("Deeplink+ had another Deeplink+ as the 'primaryUrl'.");
                    }
                    try {
                        Intents.launchApplicationUrl(context, primaryUri);
                        TrackingRequest.makeTrackingHttpRequest(primaryTrackingUrls, context, BaseEvent.Name.CLICK_REQUEST);
                    } catch (IntentNotResolvableException e) {
                        if (fallbackUrl == null) {
                            throw new IntentNotResolvableException("Unable to handle 'primaryUrl' for Deeplink+ and 'fallbackUrl' was missing.");
                        }
                        if (shouldTryHandlingUrl(Uri.parse(fallbackUrl))) {
                            throw new IntentNotResolvableException("Deeplink+ URL had another Deeplink+ URL as the 'fallbackUrl'.");
                        }
                        urlHandler.handleUrl(context, fallbackUrl, true, fallbackTrackingUrls);
                    }
                } catch (UnsupportedOperationException e2) {
                    throw new IntentNotResolvableException("Deeplink+ URL was not a hierarchical URI.");
                }
            }
        };
        FOLLOW_DEEP_LINK = new UrlAction("FOLLOW_DEEP_LINK", 8, 1 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.9
            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                String scheme = uri.getScheme();
                return !TextUtils.isEmpty(scheme);
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
                if (Constants.INTENT_SCHEME.equalsIgnoreCase(uri.getScheme())) {
                    try {
                        Intent intent = Intent.parseUri(uri.toString(), 1);
                        Intents.launchApplicationIntent(context, intent);
                        return;
                    } catch (URISyntaxException e) {
                        throw new IntentNotResolvableException("Intent uri had invalid syntax: " + uri.toString());
                    }
                }
                Intents.launchApplicationUrl(context, uri);
            }
        };
        NOOP = new UrlAction("NOOP", 9, 0 == true ? 1 : 0) { // from class: com.mopub.common.UrlAction.10
            @Override // com.mopub.common.UrlAction
            public boolean shouldTryHandlingUrl(@NonNull Uri uri) {
                return false;
            }

            @Override // com.mopub.common.UrlAction
            protected void performAction(@NonNull Context context, @NonNull Uri uri, @NonNull UrlHandler urlHandler, @Nullable String creativeId) throws IntentNotResolvableException {
            }
        };
        $VALUES = new UrlAction[]{HANDLE_MOPUB_SCHEME, IGNORE_ABOUT_SCHEME, HANDLE_PHONE_SCHEME, OPEN_NATIVE_BROWSER, OPEN_APP_MARKET, OPEN_IN_APP_BROWSER, HANDLE_SHARE_TWEET, FOLLOW_DEEP_LINK_WITH_FALLBACK, FOLLOW_DEEP_LINK, NOOP};
    }

    public void handleUrl(UrlHandler urlHandler, @NonNull Context context, @NonNull Uri destinationUri, boolean fromUserInteraction, @Nullable String creativeId) throws IntentNotResolvableException {
        MoPubLog.d("Ad event URL: " + destinationUri);
        if (this.mRequiresUserInteraction && !fromUserInteraction) {
            throw new IntentNotResolvableException("Attempted to handle action without user interaction.");
        }
        performAction(context, destinationUri, urlHandler, creativeId);
    }

    private UrlAction(String str, int i, boolean requiresUserInteraction) {
        super(str, i);
        this.mRequiresUserInteraction = requiresUserInteraction;
    }
}
