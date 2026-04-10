package w;

import java.io.IOException;
import x.AbstractC3610b;

/* JADX INFO: loaded from: classes.dex */
public final class o implements H<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f29805a = new o();

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // w.H
    public final Integer a(AbstractC3610b abstractC3610b, float f10) throws IOException {
        return Integer.valueOf(Math.round(p.d(abstractC3610b) * f10));
    }
}
