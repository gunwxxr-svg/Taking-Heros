package iqzone;

import android.content.Context;
import android.media.ExifInterface;
import android.net.Uri;
import java.io.IOException;

/* JADX INFO: compiled from: FileRequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
class jz extends ju {
    jz(Context context) {
        super(context);
    }

    @Override // iqzone.ju, iqzone.kn
    public boolean a(kl data) {
        return "file".equals(data.d.getScheme());
    }

    @Override // iqzone.ju, iqzone.kn
    public kn.a a(kl request, int networkPolicy) throws IOException {
        return new kn.a(null, b(request), ki.d.b, a(request.d));
    }

    static int a(Uri uri) throws IOException {
        ExifInterface exifInterface = new ExifInterface(uri.getPath());
        int orientation = exifInterface.getAttributeInt("Orientation", 1);
        switch (orientation) {
            case 3:
                return 180;
            case 4:
            case 5:
            case 7:
            default:
                return 0;
            case 6:
                return 90;
            case 8:
                return 270;
        }
    }
}
