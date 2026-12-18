package mf.org.apache.xerces.util;

import java.util.Locale;
import java.util.MissingResourceException;

/* JADX INFO: loaded from: classes3.dex */
public interface MessageFormatter {
    String formatMessage(Locale locale, String str, Object[] objArr) throws MissingResourceException;
}
