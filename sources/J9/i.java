package J9;

import Eg.C0843k;
import Eg.J;
import We.s;
import java.io.IOException;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Response;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0843k f4052a;

    public i(C0843k c0843k) {
        this.f4052a = c0843k;
    }

    @Override // okhttp3.Callback
    public final void onFailure(Call call, IOException e) {
        kotlin.jvm.internal.l.f(call, "call");
        kotlin.jvm.internal.l.f(e, "e");
        this.f4052a.resumeWith(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // okhttp3.Callback
    public final void onResponse(Call call, Response response) {
        kotlin.jvm.internal.l.f(call, "call");
        kotlin.jvm.internal.l.f(response, "response");
        C0843k c0843k = this.f4052a;
        try {
            try {
                String strHeader$default = Response.header$default(response, "Date", null, 2, null);
                if (strHeader$default != null) {
                    c0843k.resumeWith(Long.valueOf(((Instant) DateTimeFormatter.RFC_1123_DATE_TIME.parse(strHeader$default, new h())).toEpochMilli()));
                } else {
                    c0843k.resumeWith(Long.valueOf(System.currentTimeMillis()));
                }
            } catch (Exception unused) {
                c0843k.resumeWith(Long.valueOf(System.currentTimeMillis()));
            }
            s sVar = s.f9920a;
            J.b(response, null);
        } finally {
        }
    }
}
