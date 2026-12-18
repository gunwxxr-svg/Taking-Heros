package mf.javax.xml.stream.events;

/* JADX INFO: loaded from: classes2.dex */
public interface Characters extends XMLEvent {
    String getData();

    boolean isCData();

    boolean isIgnorableWhiteSpace();

    boolean isWhiteSpace();
}
