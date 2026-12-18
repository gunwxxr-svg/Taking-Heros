package tv.superawesome.lib.sanetwork.request;

import com.ironsource.sdk.constants.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SANetworkUtils {
    boolean isJSONEmpty(JSONObject dict) {
        return dict == null || dict.length() == 0 || dict.toString().equals("{}");
    }

    String formGetQueryFromDict(JSONObject dict) {
        String queryString = "";
        if (isJSONEmpty(dict)) {
            return "";
        }
        ArrayList<String> queryArray = new ArrayList<>();
        Iterator<String> keys = dict.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            Object valObj = dict.opt(key);
            String val = valObj != null ? valObj.toString().replace("\"", "") : "";
            queryArray.add(key + Constants.RequestParameters.EQUAL + val + Constants.RequestParameters.AMPERSAND);
        }
        for (String queryObj : queryArray) {
            queryString = queryString + queryObj;
        }
        return queryString.length() > 1 ? queryString.substring(0, queryString.length() - 1) : queryString;
    }
}
