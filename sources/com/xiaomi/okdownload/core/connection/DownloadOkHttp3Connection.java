package com.xiaomi.okdownload.core.connection;

import Hg.g;
import androidx.annotation.NonNull;
import com.xiaomi.okdownload.core.connection.a;
import ie.C2774c;
import java.io.IOException;
import java.io.InputStream;
import java.net.ProtocolException;
import java.util.List;
import java.util.Map;
import me.C2976a;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes6.dex */
public class DownloadOkHttp3Connection implements com.xiaomi.okdownload.core.connection.a, a.InterfaceC0280a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final OkHttpClient f19582a;

    @NonNull
    public final Request.Builder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Request f19583c;
    public Response d;

    public static class a implements a.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile OkHttpClient f19584a;
        public final C0279a b = new C0279a();

        /* JADX INFO: renamed from: com.xiaomi.okdownload.core.connection.DownloadOkHttp3Connection$a$a, reason: collision with other inner class name */
        public class C0279a implements EventListener.Factory {
            @Override // okhttp3.EventListener.Factory
            @NonNull
            public final EventListener create(@NonNull Call call) {
                return new C2976a(new g());
            }
        }

        @Override // com.xiaomi.okdownload.core.connection.a.b
        public final com.xiaomi.okdownload.core.connection.a a(String str) throws IOException {
            if (this.f19584a == null) {
                synchronized (a.class) {
                    try {
                        if (this.f19584a == null) {
                            this.f19584a = new OkHttpClient.Builder().eventListenerFactory(this.b).build();
                        }
                    } finally {
                    }
                }
            }
            return new DownloadOkHttp3Connection(this.f19584a, str);
        }
    }

    public DownloadOkHttp3Connection(@NonNull OkHttpClient okHttpClient, @NonNull String str) {
        Request.Builder builderUrl = new Request.Builder().url(str);
        this.f19582a = okHttpClient;
        this.b = builderUrl;
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final String a() {
        Response responsePriorResponse = this.d.priorResponse();
        if (responsePriorResponse != null && this.d.isSuccessful() && C2774c.a(responsePriorResponse.code())) {
            return this.d.request().url().getUrl();
        }
        return null;
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final boolean b() throws ProtocolException {
        this.b.method("HEAD", null);
        return true;
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final Map<String, List<String>> c() {
        Request request = this.f19583c;
        return request != null ? request.headers().toMultimap() : this.b.build().headers().toMultimap();
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final Map<String, List<String>> d() {
        Response response = this.d;
        if (response == null) {
            return null;
        }
        return response.headers().toMultimap();
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final void e(String str, String str2) {
        this.b.addHeader(str, str2);
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final a.InterfaceC0280a execute() throws IOException {
        Request requestBuild = this.b.build();
        this.f19583c = requestBuild;
        this.d = this.f19582a.newCall(requestBuild).execute();
        return this;
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final String f(String str) {
        Response response = this.d;
        if (response == null) {
            return null;
        }
        return response.header(str);
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final InputStream g() throws IOException {
        Response response = this.d;
        if (response == null) {
            throw new IOException("Please invoke execute first!");
        }
        ResponseBody responseBodyBody = response.body();
        if (responseBodyBody != null) {
            return responseBodyBody.byteStream();
        }
        throw new IOException("no body found on response!");
    }

    @Override // com.xiaomi.okdownload.core.connection.a.InterfaceC0280a
    public final int getResponseCode() throws IOException {
        Response response = this.d;
        if (response != null) {
            return response.code();
        }
        throw new IOException("Please invoke execute first!");
    }

    @Override // com.xiaomi.okdownload.core.connection.a
    public final void release() {
        this.f19583c = null;
        Response response = this.d;
        if (response != null) {
            response.close();
        }
        this.d = null;
    }
}
