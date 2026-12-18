package tv.superawesome.sagdprisminorsdk.minor.requests;

import android.content.Context;
import com.ironsource.sdk.constants.Constants;
import org.json.JSONObject;
import tv.superawesome.lib.sajsonparser.SAJsonParser;
import tv.superawesome.sagdprisminorsdk.minor.models.GetIsMinorModel;
import tv.superawesome.sagdprisminorsdk.minor.network.HTTPMethod;
import tv.superawesome.sagdprisminorsdk.minor.network.Service;
import tv.superawesome.sagdprisminorsdk.minor.network.ServiceResponseInterface;
import tv.superawesome.sagdprisminorsdk.minor.process.GetIsMinorInterface;

/* JADX INFO: loaded from: classes4.dex */
public class GetIsMinorRequest extends Service {
    private String bundleId;
    private String dateOfBirth;
    private GetIsMinorInterface listener;

    public GetIsMinorRequest(String bundleId, String dateOfBirth) {
        this.listener = null;
        this.bundleId = bundleId;
        this.dateOfBirth = dateOfBirth;
    }

    public GetIsMinorRequest() {
        this.listener = null;
        this.listener = new GetIsMinorInterface() { // from class: tv.superawesome.sagdprisminorsdk.minor.requests.GetIsMinorRequest.1
            @Override // tv.superawesome.sagdprisminorsdk.minor.process.GetIsMinorInterface
            public void getIsMinorData(GetIsMinorModel isMinorModel) {
            }
        };
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.Service, tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public String getEndpoint() {
        return "v1/countries/child-age";
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.Service, tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public JSONObject getQuery() {
        return SAJsonParser.newObject(Constants.RequestParameters.PACKAGE_NAME, this.bundleId, "dob", this.dateOfBirth);
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.Service, tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public JSONObject getHeader() {
        return SAJsonParser.newObject(new Object[0]);
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.Service, tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public HTTPMethod getMethod() {
        return HTTPMethod.GET;
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.Service, tv.superawesome.sagdprisminorsdk.minor.network.NetworkInterface
    public void success(int status, String payload, boolean success) {
        if (!success) {
            this.listener.getIsMinorData(null);
        } else if (status == 200 && payload != null) {
            GetIsMinorModel isMinorModel = new GetIsMinorModel(payload);
            this.listener.getIsMinorData(isMinorModel);
        } else {
            this.listener.getIsMinorData(null);
        }
    }

    @Override // tv.superawesome.sagdprisminorsdk.minor.network.Service
    public void execute(Context context, String dateOfBirth, String bundleId, ServiceResponseInterface listener) {
        this.bundleId = bundleId;
        this.dateOfBirth = dateOfBirth;
        this.listener = listener != null ? (GetIsMinorInterface) listener : this.listener;
        super.execute(context, dateOfBirth, bundleId, this.listener);
    }
}
