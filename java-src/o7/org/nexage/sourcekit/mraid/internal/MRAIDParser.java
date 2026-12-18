package o7.org.nexage.sourcekit.mraid.internal;

import com.ironsource.sdk.constants.Constants;
import com.my.target.aa;
import com.my.target.ab;
import com.outfit7.funnetworks.util.Logger;
import com.tapjoy.TJAdUnitConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MRAIDParser {
    private static final String TAG = Logger.createTag(MRAIDParser.class);

    public Map<String, String> parseCommandUrl(String commandUrl) {
        String command;
        MRAIDLog.d(TAG, "parseCommandUrl " + commandUrl);
        String s = commandUrl.substring(8);
        Map<? extends String, ? extends String> map = new HashMap<>();
        int idx = s.indexOf(63);
        if (idx != -1) {
            command = s.substring(0, idx);
            String paramStr = s.substring(idx + 1);
            String[] paramArray = paramStr.split(Constants.RequestParameters.AMPERSAND);
            for (String param : paramArray) {
                int idx2 = param.indexOf(61);
                String key = param.substring(0, idx2);
                String val = param.substring(idx2 + 1);
                map.put(key, val);
            }
        } else {
            command = s;
        }
        if (!isValidCommand(command)) {
            MRAIDLog.w("command " + command + " is unknown");
            return null;
        }
        if (!checkParamsForCommand(command, map)) {
            MRAIDLog.w("command URL " + commandUrl + " is missing parameters");
            return null;
        }
        Map<String, String> commandMap = new HashMap<>();
        commandMap.put(TJAdUnitConstants.String.COMMAND, command);
        commandMap.putAll(map);
        return commandMap;
    }

    private boolean isValidCommand(String command) {
        String[] commands = {"close", ab.bx, "expand", "open", ab.bv, ab.br, ab.bu, ab.bs, "storePicture", ab.bp};
        return Arrays.asList(commands).contains(command);
    }

    private boolean checkParamsForCommand(String command, Map<String, String> params) {
        if (command.equals(ab.bx)) {
            return params.containsKey("eventJSON");
        }
        if (command.equals("open") || command.equals(ab.bv) || command.equals("storePicture")) {
            return params.containsKey("url");
        }
        if (command.equals(ab.bu)) {
            return params.containsKey(aa.c.bc) && params.containsKey(aa.c.bd);
        }
        if (command.equals(ab.bs)) {
            return params.containsKey("width") && params.containsKey("height") && params.containsKey("offsetX") && params.containsKey("offsetY") && params.containsKey("customClosePosition") && params.containsKey("allowOffscreen");
        }
        if (command.equals(ab.bp)) {
            return params.containsKey(ab.bp);
        }
        return true;
    }
}
