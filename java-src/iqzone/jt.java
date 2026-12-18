package iqzone;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.content.UriMatcher;
import android.net.Uri;
import android.os.Build;
import android.provider.ContactsContract;
import com.applovin.sdk.AppLovinEventTypes;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContactsPhotoRequestHandler.java */
/* JADX INFO: loaded from: classes4.dex */
class jt extends kn {
    private static final UriMatcher a = null;
    private final Context b;

    static {
        Logger.d("IQzone|SafeDK: Execution> Liqzone/jt;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/jt;-><clinit>()V");
            safedk_jt_clinit_54b738d3a580ff261b59873beeab44ec();
            startTimeStats.stopMeasure("Liqzone/jt;-><clinit>()V");
        }
    }

    static void safedk_jt_clinit_54b738d3a580ff261b59873beeab44ec() {
        a = new UriMatcher(-1);
        a.addURI("com.android.contacts", "contacts/lookup/*/#", 1);
        a.addURI("com.android.contacts", "contacts/lookup/*", 1);
        a.addURI("com.android.contacts", "contacts/#/photo", 2);
        a.addURI("com.android.contacts", "contacts/#", 3);
        a.addURI("com.android.contacts", "display_photo/#", 4);
    }

    jt(Context context) {
        this.b = context;
    }

    @Override // iqzone.kn
    public boolean a(kl data) {
        Uri uri = data.d;
        return AppLovinEventTypes.USER_VIEWED_CONTENT.equals(uri.getScheme()) && ContactsContract.Contacts.CONTENT_URI.getHost().equals(uri.getHost()) && a.match(data.d) != -1;
    }

    @Override // iqzone.kn
    public kn.a a(kl request, int networkPolicy) throws IOException {
        InputStream is = b(request);
        if (is != null) {
            return new kn.a(is, ki.d.b);
        }
        return null;
    }

    private InputStream b(kl data) throws IOException {
        ContentResolver contentResolver = this.b.getContentResolver();
        Uri uri = data.d;
        switch (a.match(uri)) {
            case 1:
                uri = ContactsContract.Contacts.lookupContact(contentResolver, uri);
                if (uri == null) {
                    return null;
                }
                break;
            case 2:
            case 4:
                return contentResolver.openInputStream(uri);
            case 3:
                break;
            default:
                throw new IllegalStateException("Invalid uri: " + uri);
        }
        if (Build.VERSION.SDK_INT < 14) {
            return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri);
        }
        return a.a(contentResolver, uri);
    }

    /* JADX INFO: compiled from: ContactsPhotoRequestHandler.java */
    /* JADX INFO: loaded from: classes2.dex */
    @TargetApi(14)
    static class a {
        static InputStream a(ContentResolver contentResolver, Uri uri) {
            return ContactsContract.Contacts.openContactPhotoInputStream(contentResolver, uri, true);
        }
    }
}
