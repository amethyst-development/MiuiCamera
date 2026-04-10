package com.xiaomi.okdownload.core.connection;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface a {

    /* JADX INFO: renamed from: com.xiaomi.okdownload.core.connection.a$a, reason: collision with other inner class name */
    public interface InterfaceC0280a {
        String a();

        @Nullable
        Map<String, List<String>> d();

        @Nullable
        String f(String str);

        InputStream g() throws IOException;

        int getResponseCode() throws IOException;
    }

    public interface b {
        a a(String str) throws IOException;
    }

    boolean b() throws ProtocolException;

    Map<String, List<String>> c();

    void e(String str, String str2);

    InterfaceC0280a execute() throws IOException;

    void release();
}
