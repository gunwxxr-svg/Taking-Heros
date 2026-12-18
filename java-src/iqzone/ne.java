package iqzone;

import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: compiled from: DataUtils.java */
/* JADX INFO: loaded from: classes4.dex */
public class ne {
    private static final Logger a = null;

    static {
        com.safedk.android.utils.Logger.d("IQzone|SafeDK: Execution> Liqzone/ne;-><clinit>()V");
        if (DexBridge.isSDKEnabled("com.IQzone")) {
            StartTimeStats startTimeStats = StartTimeStats.getInstance();
            startTimeStats.startMeasure("com.IQzone", "Liqzone/ne;-><clinit>()V");
            safedk_ne_clinit_0225ec167ab961d27b6f7884a62b3e07();
            startTimeStats.stopMeasure("Liqzone/ne;-><clinit>()V");
        }
    }

    static void safedk_ne_clinit_0225ec167ab961d27b6f7884a62b3e07() {
        a = LoggerFactory.getLogger(ne.class);
    }

    private ne() {
    }

    public static byte[] a(Object object) throws IOException {
        if (object == null) {
            throw new NullPointerException("<DataUtils><1>, object cannot be null");
        }
        ByteArrayOutputStream returnVal = new ByteArrayOutputStream();
        ObjectOutputStream objectsOut = new ObjectOutputStream(returnVal);
        objectsOut.writeObject(object);
        objectsOut.flush();
        objectsOut.close();
        return returnVal.toByteArray();
    }

    public static <T> T a(byte[] bArr) throws IOException, ClassNotFoundException {
        if (bArr == null) {
            throw new NullPointerException("<DataUtils><2>, bytes cannot be null");
        }
        return (T) new ObjectInputStream(new ByteArrayInputStream(bArr)).readObject();
    }
}
