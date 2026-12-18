package tv.superawesome.lib.sasession.capper;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.safedk.android.internal.partials.SuperAwesomeThreadBridge;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import tv.superawesome.lib.sautils.SAUtils;

/* JADX INFO: loaded from: classes4.dex */
public class SACapper implements ISACapper {
    private static final String GOOGLE_ADVERTISING_CLASS = "com.google.android.gms.ads.identifier.AdvertisingIdClient";
    private static final String GOOGLE_ADVERTISING_ID_CLASS = "com.google.android.gms.ads.identifier.AdvertisingIdClient$Info";
    private static final String GOOGLE_ADVERTISING_ID_METHOD = "getId";
    private static final String GOOGLE_ADVERTISING_INFO_METHOD = "getAdvertisingIdInfo";
    private static final String GOOGLE_ADVERTISING_TRACKING_METHOD = "isLimitAdTrackingEnabled";
    private static final String SUPER_AWESOME_FIRST_PART_DAU = "SUPER_AWESOME_FIRST_PART_DAU";
    private Context context;
    private Executor executor;

    public SACapper(Context context) {
        this(context, Executors.newSingleThreadExecutor());
    }

    public SACapper(Context context, Executor executor) {
        this.executor = null;
        this.context = null;
        this.context = context;
        this.executor = executor;
    }

    @Override // tv.superawesome.lib.sasession.capper.ISACapper
    public void getDauID(final SACapperInterface listener) {
        if (!SAUtils.isClassAvailable(GOOGLE_ADVERTISING_CLASS) || this.context == null) {
            sendBackMessage(listener, 0);
        } else {
            SuperAwesomeThreadBridge.executorExecute(this.executor, new Runnable() { // from class: tv.superawesome.lib.sasession.capper.SACapper.1
                @Override // java.lang.Runnable
                public void run() {
                    String thirdPartOfDau;
                    try {
                        Class<?> advertisingIdClass = Class.forName(SACapper.GOOGLE_ADVERTISING_CLASS);
                        Method getAdvertisingIdInfo = advertisingIdClass.getMethod(SACapper.GOOGLE_ADVERTISING_INFO_METHOD, Context.class);
                        Object adInfo = getAdvertisingIdInfo.invoke(advertisingIdClass, SACapper.this.context);
                        Class<?> advertisingIdInfoClass = Class.forName(SACapper.GOOGLE_ADVERTISING_ID_CLASS);
                        Method isLimitAdTrackingEnabled = advertisingIdInfoClass.getMethod("isLimitAdTrackingEnabled", new Class[0]);
                        Method getId = advertisingIdInfoClass.getMethod(SACapper.GOOGLE_ADVERTISING_ID_METHOD, new Class[0]);
                        Boolean isEnabled = (Boolean) isLimitAdTrackingEnabled.invoke(adInfo, new Object[0]);
                        String firstPartOfDAU = !isEnabled.booleanValue() ? (String) getId.invoke(adInfo, new Object[0]) : "";
                        if (firstPartOfDAU == null || firstPartOfDAU.isEmpty()) {
                            SACapper.this.sendBackMessage(listener, 0);
                            return;
                        }
                        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(SACapper.this.context);
                        String secondPartOfDAU = preferences.getString(SACapper.SUPER_AWESOME_FIRST_PART_DAU, null);
                        if (secondPartOfDAU == null || secondPartOfDAU.isEmpty()) {
                            secondPartOfDAU = SAUtils.generateUniqueKey();
                            preferences.edit().putString(SACapper.SUPER_AWESOME_FIRST_PART_DAU, secondPartOfDAU).apply();
                        }
                        if (SACapper.this.context != null) {
                            thirdPartOfDau = SACapper.this.context.getPackageName();
                        } else {
                            thirdPartOfDau = "unknown";
                        }
                        int hash1 = Math.abs(firstPartOfDAU.hashCode());
                        int hash2 = Math.abs(secondPartOfDAU.hashCode());
                        int hash3 = Math.abs(thirdPartOfDau.hashCode());
                        int dauID = Math.abs((hash1 ^ hash2) ^ hash3);
                        SACapper.this.sendBackMessage(listener, dauID);
                    } catch (Exception e) {
                        SACapper.this.sendBackMessage(listener, 0);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBackMessage(SACapperInterface listener, int dauId) {
        if (listener != null) {
            listener.didFindDAUID(dauId);
        }
    }
}
