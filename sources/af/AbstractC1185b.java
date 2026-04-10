package af;

import af.InterfaceC1191h;
import af.InterfaceC1191h.a;
import lf.l;

/* JADX INFO: renamed from: af.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1185b<B extends InterfaceC1191h.a, E extends B> implements InterfaceC1191h.b<E> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l<InterfaceC1191h.a, E> f10854a;
    public final InterfaceC1191h.b<?> b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [af.h$b<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [lf.l<? super af.h$a, ? extends E extends B>, lf.l<af.h$a, E extends B>] */
    public AbstractC1185b(InterfaceC1191h.b<B> baseKey, l<? super InterfaceC1191h.a, ? extends E> lVar) {
        kotlin.jvm.internal.l.f(baseKey, "baseKey");
        this.f10854a = lVar;
        this.b = baseKey instanceof AbstractC1185b ? (InterfaceC1191h.b<B>) ((AbstractC1185b) baseKey).b : baseKey;
    }
}
