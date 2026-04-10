package vj;

import java.io.IOException;
import java.lang.reflect.Array;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends q<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f29703a;

    public p(q qVar) {
        this.f29703a = qVar;
    }

    @Override // vj.q
    public final void a(s sVar, @Nullable Object obj) throws IOException {
        if (obj == null) {
            return;
        }
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f29703a.a(sVar, Array.get(obj, i10));
        }
    }
}
