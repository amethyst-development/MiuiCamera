package org.apache.xmlbeans;

import java.io.InputStream;

/* JADX INFO: loaded from: classes7.dex */
public interface ResourceLoader {
    void close();

    InputStream getResourceAsStream(String str);
}
