package com.xiaomi.okdownload.core.connection;

import A.C0644w3;
import K2.j;
import com.xiaomi.okdownload.core.connection.a;
import ie.C2774c;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements com.xiaomi.okdownload.core.connection.a, a.InterfaceC0280a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public URLConnection f19585a;
    public URL b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0281b f19586c;

    public static class a implements a.b {
        @Override // com.xiaomi.okdownload.core.connection.a.b
        public final com.xiaomi.okdownload.core.connection.a a(String str) throws IOException {
            URL url = new URL(str);
            C0281b c0281b = new C0281b();
            b bVar = new b();
            bVar.b = url;
            bVar.f19586c = c0281b;
            Objects.toString(url);
            URLConnection uRLConnectionOpenConnection = bVar.b.openConnection();
            bVar.f19585a = uRLConnectionOpenConnection;
            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnectionOpenConnection).setInstanceFollowRedirects(false);
            }
            return bVar;
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.okdownload.core.connection.b$b, reason: collision with other inner class name */
    public static final class C0281b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f19587a;
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final String a() {
        return this.f19586c.f19587a;
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final boolean b() throws ProtocolException {
        URLConnection uRLConnection = this.f19585a;
        if (!(uRLConnection instanceof HttpURLConnection)) {
            return false;
        }
        ((HttpURLConnection) uRLConnection).setRequestMethod("HEAD");
        return true;
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final Map<String, List<String>> c() {
        return this.f19585a.getRequestProperties();
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final Map<String, List<String>> d() {
        return this.f19585a.getHeaderFields();
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final void e(String str, String str2) {
        this.f19585a.addRequestProperty(str, str2);
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final a.InterfaceC0280a execute() throws IOException {
        Map<String, List<String>> requestProperties = this.f19585a.getRequestProperties();
        this.f19585a.connect();
        C0281b c0281b = this.f19586c;
        int responseCode = getResponseCode();
        int i10 = 0;
        while (C2774c.a(responseCode)) {
            release();
            i10++;
            if (i10 > 10) {
                throw new ProtocolException(C0644w3.i("Too many redirect requests: ", i10));
            }
            String headerField = this.f19585a.getHeaderField("Location");
            if (headerField == null) {
                throw new ProtocolException(j.g(responseCode, "Response code is ", " but can't find Location field"));
            }
            c0281b.f19587a = headerField;
            URL url = new URL(c0281b.f19587a);
            this.b = url;
            Objects.toString(url);
            URLConnection uRLConnectionOpenConnection = this.b.openConnection();
            this.f19585a = uRLConnectionOpenConnection;
            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                ((HttpURLConnection) uRLConnectionOpenConnection).setInstanceFollowRedirects(false);
            }
            for (Map.Entry<String, List<String>> entry : requestProperties.entrySet()) {
                String key = entry.getKey();
                Iterator<String> it = entry.getValue().iterator();
                while (it.hasNext()) {
                    e(key, it.next());
                }
            }
            this.f19585a.connect();
            responseCode = getResponseCode();
        }
        return this;
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final String f(String str) {
        return this.f19585a.getHeaderField(str);
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final InputStream g() throws IOException {
        return this.f19585a.getInputStream();
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final int getResponseCode() throws IOException {
        URLConnection uRLConnection = this.f19585a;
        if (uRLConnection instanceof HttpURLConnection) {
            return ((HttpURLConnection) uRLConnection).getResponseCode();
        }
        return 0;
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final void release() {
        try {
            InputStream inputStream = this.f19585a.getInputStream();
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
    }
}
