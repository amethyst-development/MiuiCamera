package org.apache.poi.util;

import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public class CloseIgnoringInputStream extends FilterInputStream {
    public CloseIgnoringInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
