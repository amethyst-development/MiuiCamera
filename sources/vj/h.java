package vj;

import java.util.Objects;
import okhttp3.Response;

/* JADX INFO: loaded from: classes8.dex */
public class h extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29683a;

    public h(u<?> uVar) {
        Objects.requireNonNull(uVar, "response == null");
        StringBuilder sb2 = new StringBuilder("HTTP ");
        Response response = uVar.f29770a;
        sb2.append(response.code());
        sb2.append(" ");
        sb2.append(response.message());
        super(sb2.toString());
        this.f29683a = response.code();
        response.message();
    }
}
