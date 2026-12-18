package com.outfit7.ads.events;

import com.outfit7.ads.events.enums.O7EventParamType;
import com.outfit7.ads.interfaces.O7LoadStatus;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class O7EventParams {
    private Map<O7EventParamType, String> mEventParams = new LinkedHashMap();

    public O7EventParams addParam(O7EventParamType paramType, String value) {
        this.mEventParams.put(paramType, value);
        return this;
    }

    public O7EventParams addParam(O7EventParamType paramType, O7LoadStatus value) {
        return addParam(paramType, value.toString());
    }

    private void addIfNotNull(List<String> input, O7EventParamType paramType) {
        if (this.mEventParams.containsKey(paramType)) {
            input.add(paramType.toString());
            input.add(this.mEventParams.get(paramType));
        }
    }

    public String[] getParamsArray() {
        List<String> events = new ArrayList<>();
        for (O7EventParamType paramType : this.mEventParams.keySet()) {
            addIfNotNull(events, paramType);
        }
        return (String[]) events.toArray(new String[0]);
    }
}
