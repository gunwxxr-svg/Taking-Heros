package tv.superawesome.sagdprisminorsdk.minor.process;

import android.content.Context;
import tv.superawesome.sagdprisminorsdk.minor.models.GetIsMinorModel;
import tv.superawesome.sagdprisminorsdk.minor.requests.GetIsMinorRequest;

/* JADX INFO: loaded from: classes2.dex */
public class GetIsMinorProcess {
    private GetIsMinorRequest isMinor = new GetIsMinorRequest();

    public void getIsMinor(Context context, String dateOfBirth, String bundleId, final GetIsMinorInterface listener) {
        this.isMinor.execute(context, dateOfBirth, bundleId, new GetIsMinorInterface() { // from class: tv.superawesome.sagdprisminorsdk.minor.process.GetIsMinorProcess.1
            @Override // tv.superawesome.sagdprisminorsdk.minor.process.GetIsMinorInterface
            public void getIsMinorData(GetIsMinorModel isMinorModel) {
                listener.getIsMinorData(isMinorModel);
            }
        });
    }
}
