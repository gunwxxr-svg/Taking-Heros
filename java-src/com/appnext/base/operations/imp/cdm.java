package com.appnext.base.operations.imp;

import android.os.Build;
import android.os.Bundle;
import com.appnext.base.a.a;
import com.appnext.base.a.b.b;
import com.appnext.base.a.b.c;
import com.appnext.base.b.d;
import com.appnext.base.b.i;
import com.appnext.base.b.k;
import com.appnext.base.b.l;
import com.appnext.base.operations.e;
import com.appnext.core.g;
import java.net.HttpRetryException;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class cdm extends e {
    private final String TAG;
    private final String gW;

    public cdm(c cVar, Bundle bundle) {
        super(cVar, bundle);
        this.TAG = "cdm";
        this.gW = "[ { \"status\": \"on\", \"sample\":\"1\", \"sample_type\":\"hour\", \"cycle\":\"1\", \"cycle_type\":\"interval\", \"exact\":\"false\", \"key\":\"cdm\" } ]";
        i.cE().init(d.getContext());
    }

    @Override // com.appnext.base.operations.a
    public boolean hasPermission() {
        return true;
    }

    @Override // com.appnext.base.operations.a
    protected List<b> getData() {
        String strA;
        if (!k.q(d.getContext())) {
            try {
                strA = g.a("http://cdn.appnext.com/tools/services/4.6.9/config.json?packageId=" + d.getContext().getPackageName() + "&dosv=" + Build.VERSION.SDK_INT + "&lvid=4.6.9", (HashMap<String, String>) null);
            } catch (HttpRetryException e) {
                int iResponseCode = e.responseCode();
                if (iResponseCode == 400 || iResponseCode == 401 || iResponseCode == 402 || iResponseCode == 403 || iResponseCode == 404 || iResponseCode == 405 || iResponseCode == 500 || iResponseCode == 501 || iResponseCode == 503) {
                    com.appnext.base.b.a(e);
                }
                strA = "[ { \"status\": \"on\", \"sample\":\"1\", \"sample_type\":\"hour\", \"cycle\":\"1\", \"cycle_type\":\"interval\", \"exact\":\"false\", \"key\":\"cdm\" } ]";
            } catch (Throwable th) {
                l.n("cdm", th.toString());
                strA = "[ { \"status\": \"on\", \"sample\":\"1\", \"sample_type\":\"hour\", \"cycle\":\"1\", \"cycle_type\":\"interval\", \"exact\":\"false\", \"key\":\"cdm\" } ]";
            }
            try {
                List<c> listBm = a.aM().aR().bm();
                if (listBm != null) {
                    com.appnext.base.a.aI().a(listBm);
                }
                ak(strA);
                com.appnext.base.a.aI().aJ();
            } catch (Throwable th2) {
                com.appnext.base.b.a(th2);
            }
        }
        return null;
    }

    @Override // com.appnext.base.operations.a
    protected boolean bz() {
        return false;
    }

    private void ak(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String strOptString = jSONObject.optString("key");
                l.k(" *** new *** ", strOptString);
                jSONObject.put(com.appnext.base.b.c.jG, strOptString);
            }
            a.aM().aR().delete();
            a.aM().aR().b(jSONArray);
        } catch (Throwable th) {
            l.n("cdm", th.getMessage());
        }
    }
}
