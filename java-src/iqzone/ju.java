package iqzone;

import android.content.ContentResolver;
import android.content.Context;
import com.applovin.sdk.AppLovinEventTypes;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: ContentStreamRequestHandler.java */
/* JADX INFO: loaded from: classes4.dex */
class ju extends kn {
    final Context a;

    ju(Context context) {
        this.a = context;
    }

    @Override // iqzone.kn
    public boolean a(kl data) {
        return AppLovinEventTypes.USER_VIEWED_CONTENT.equals(data.d.getScheme());
    }

    @Override // iqzone.kn
    public kn.a a(kl request, int networkPolicy) throws IOException {
        return new kn.a(b(request), ki.d.b);
    }

    InputStream b(kl request) throws FileNotFoundException {
        ContentResolver contentResolver = this.a.getContentResolver();
        return contentResolver.openInputStream(request.d);
    }
}
