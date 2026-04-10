package pf;

import java.util.Random;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: pf.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3158b extends AbstractC3157a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f27481c = new a();

    /* JADX INFO: renamed from: pf.b$a */
    public static final class a extends ThreadLocal<Random> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.lang.ThreadLocal
        public final Random initialValue() {
            return new Random();
        }
    }

    @Override // pf.AbstractC3157a
    public final Random e() {
        Random random = this.f27481c.get();
        l.e(random, "get(...)");
        return random;
    }
}
