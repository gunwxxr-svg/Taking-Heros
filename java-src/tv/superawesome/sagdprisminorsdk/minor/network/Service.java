package tv.superawesome.sagdprisminorsdk.minor.network;

import android.content.Context;
import com.safedk.android.analytics.StartTimeStats;
import com.safedk.android.internal.DexBridge;
import com.safedk.android.utils.Logger;
import org.json.JSONObject;
import tv.superawesome.lib.sanetwork.request.SANetwork;
import tv.superawesome.lib.sanetwork.request.SANetworkInterface;
import tv.superawesome.sagdprisminorsdk.minor.SAAgeCheck;

/* JADX INFO: loaded from: classes2.dex */
public class Service implements NetworkInterface {
    protected String bundleId;
    protected String dateOfBirth;
    protected String url;
    private Context context = null;
    private SANetwork network = new SANetwork();

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public String getEndpoint() {
        return null;
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public HTTPMethod getMethod() {
        return HTTPMethod.GET;
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public JSONObject getQuery() {
        return new JSONObject();
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public JSONObject getHeader() {
        return new JSONObject();
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public JSONObject getBody() {
        return new JSONObject();
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public void success(int status, String payload, boolean success) {
    }

    public void execute(Context context, String dateOfBirth, String bundleId, ServiceResponseInterface listener) {
        this.context = context;
        this.url = SAAgeCheck.sdk.getURL();
        this.bundleId = bundleId;
        this.dateOfBirth = dateOfBirth;
        switch (AnonymousClass2.$SwitchMap$tv$superawesome$sagdprisminorsdk$minor$network$HTTPMethod[getMethod().ordinal()]) {
            case 1:
                this.network.sendGET(this.url + getEndpoint(), getQuery(), getHeader(), new SANetworkInterface() { // from class: tv.superawesome.sagdprisminorsdk.minor.network.Service.1
                    @Override // tv.superawesome.lib.sanetwork.request.SANetworkInterface
                    public void saDidGetResponse(int status, String payload, boolean success) {
                        this.success(status, payload, success);
                    }
                });
                break;
        }
    }

    /* JADX INFO: renamed from: tv.superawesome.sagdprisminorsdk.minor.network.Service$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$tv$superawesome$sagdprisminorsdk$minor$network$HTTPMethod = null;

        static {
            Logger.d("SuperAwesome|SafeDK: Execution> Ltv/superawesome/sagdprisminorsdk/minor/network/Service$2;-><clinit>()V");
            if (DexBridge.isSDKEnabled("tv.superawesome")) {
                StartTimeStats startTimeStats = StartTimeStats.getInstance();
                startTimeStats.startMeasure("tv.superawesome", "Ltv/superawesome/sagdprisminorsdk/minor/network/Service$2;-><clinit>()V");
                safedk_Service$2_clinit_2a5f0bb846a0544e78b81342994906d8();
                startTimeStats.stopMeasure("Ltv/superawesome/sagdprisminorsdk/minor/network/Service$2;-><clinit>()V");
            }
        }

        static void safedk_Service$2_clinit_2a5f0bb846a0544e78b81342994906d8() {
            $SwitchMap$tv$superawesome$sagdprisminorsdk$minor$network$HTTPMethod = new int[HTTPMethod.values().length];
            try {
                $SwitchMap$tv$superawesome$sagdprisminorsdk$minor$network$HTTPMethod[HTTPMethod.GET.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
        }
    }

    public void execute(Context context, Object param, ServiceResponseInterface listener) {
        execute(context, this.bundleId, listener);
    }
}
