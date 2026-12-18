package com.smaato.soma.internal.utilities;

import com.smaato.soma.ReceivedBannerInterface;
import com.smaato.soma.exception.ParserException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public interface ParserInterface {
    ReceivedBannerInterface doParsing(InputStream inputStream, String str) throws ParserException;
}
