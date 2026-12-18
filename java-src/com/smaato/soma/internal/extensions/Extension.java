package com.smaato.soma.internal.extensions;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class Extension {
    private Map<String, String> conf;
    private String name;
    private String script;

    public Extension(String name, String script, Map<String, String> conf) {
        this.name = name;
        this.script = script;
        this.conf = conf;
    }

    public String getName() {
        return this.name;
    }

    public String getScript() {
        return this.script;
    }

    public Map<String, String> getConf() {
        return this.conf;
    }
}
