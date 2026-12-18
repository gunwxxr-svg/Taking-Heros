package org.springframework.core.io;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public interface WritableResource extends Resource {
    OutputStream getOutputStream() throws IOException;

    boolean isWritable();
}
