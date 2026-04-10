package m;

import java.io.InputStream;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: m.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class CallableC2937i implements Callable<q<C2932d>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InputStream f23926a;
    public final /* synthetic */ String b;

    public CallableC2937i(InputStream inputStream, String str) {
        this.f23926a = inputStream;
        this.b = str;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final q<C2932d> call() throws Exception {
        return C2933e.b(this.f23926a, this.b);
    }
}
