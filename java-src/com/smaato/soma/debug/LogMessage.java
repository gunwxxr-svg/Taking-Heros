package com.smaato.soma.debug;

/* JADX INFO: loaded from: classes3.dex */
public class LogMessage {
    private DebugCategory category;
    private Throwable exception;
    private int level;
    private String msg;
    private String tag;

    public LogMessage(String tag, String msg, int level, DebugCategory category) {
        this.tag = tag;
        this.msg = msg;
        this.level = level;
        this.category = category;
    }

    public LogMessage(String tag, String msg, int level, DebugCategory category, Throwable exception) {
        this.tag = tag;
        this.msg = msg;
        this.level = level;
        this.category = category;
        this.exception = exception;
    }

    public final String getTag() {
        return this.tag;
    }

    public final void setTag(String tag) {
        this.tag = tag;
    }

    public final String getMsg() {
        return this.msg;
    }

    public final void setMsg(String msg) {
        this.msg = msg;
    }

    public final int getLevel() {
        return this.level;
    }

    public final void setLevel(int level) {
        this.level = level;
    }

    public final DebugCategory getCategory() {
        return this.category;
    }

    public final void setCategory(DebugCategory category) {
        this.category = category;
    }

    public Throwable getException() {
        return this.exception;
    }

    public void setException(Throwable exception) {
        this.exception = exception;
    }
}
