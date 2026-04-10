package Eg;

import Jg.C0899f;
import af.AbstractC1184a;
import af.AbstractC1185b;
import af.InterfaceC1188e;
import af.InterfaceC1189f;
import af.InterfaceC1191h;
import androidx.exifinterface.media.ExifInterface;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b&\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000e\u0010\u0010J#\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u0012H\u0017¢\u0006\u0004\b\u0017\u0010\u0016J'\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019\"\u0004\b\u0000\u0010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u00142\n\u0010\u001a\u001a\u0006\u0012\u0002\b\u00030\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ\u0018\u0010 \u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u0000H\u0087\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#¨\u0006&"}, d2 = {"LEg/C;", "Laf/a;", "Laf/f;", "<init>", "()V", "Laf/h;", "context", "", "isDispatchNeeded", "(Laf/h;)Z", "", "parallelism", "", "name", "limitedParallelism", "(ILjava/lang/String;)LEg/C;", "(I)LEg/C;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "LWe/s;", "dispatch", "(Laf/h;Ljava/lang/Runnable;)V", "dispatchYield", ExifInterface.GPS_DIRECTION_TRUE, "Laf/e;", "continuation", "interceptContinuation", "(Laf/e;)Laf/e;", "releaseInterceptedContinuation", "(Laf/e;)V", "other", "plus", "(LEg/C;)LEg/C;", "toString", "()Ljava/lang/String;", "Key", "a", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class C extends AbstractC1184a implements InterfaceC1189f {

    /* JADX INFO: renamed from: Key, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(InterfaceC1189f.a.f10856a, new B(0));

    /* JADX INFO: renamed from: Eg.C$a, reason: from kotlin metadata */
    public static final class Companion extends AbstractC1185b<InterfaceC1189f, C> {
    }

    public C() {
        super(InterfaceC1189f.a.f10856a);
    }

    public static /* synthetic */ C limitedParallelism$default(C c6, int i10, String str, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i11 & 2) != 0) {
            str = null;
        }
        return c6.limitedParallelism(i10, str);
    }

    public abstract void dispatch(InterfaceC1191h context, Runnable block);

    public void dispatchYield(InterfaceC1191h context, Runnable block) {
        dispatch(context, block);
    }

    /* JADX DEBUG: Type inference failed for r4v2. Raw type applied. Possible types: lf.l<af.h$a, E extends B>, lf.l */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // af.AbstractC1184a, af.InterfaceC1191h
    public <E extends InterfaceC1191h.a> E get(InterfaceC1191h.b<E> key) {
        ?? r32;
        kotlin.jvm.internal.l.f(key, "key");
        if (key instanceof AbstractC1185b) {
            AbstractC1185b abstractC1185b = (AbstractC1185b) key;
            InterfaceC1191h.b<?> key2 = getKey();
            kotlin.jvm.internal.l.f(key2, "key");
            if (key2 != abstractC1185b && abstractC1185b.b != key2) {
                return null;
            }
            InterfaceC1191h.a aVar = (InterfaceC1191h.a) abstractC1185b.f10854a.invoke(this);
            r32 = aVar;
            if (aVar == null) {
                return null;
            }
        } else {
            this = this;
            if (InterfaceC1189f.a.f10856a != key) {
                r32 = 0;
            }
        }
        return (E) r32;
    }

    @Override // af.InterfaceC1189f
    public final <T> InterfaceC1188e<T> interceptContinuation(InterfaceC1188e<? super T> continuation) {
        return new C0899f(this, continuation);
    }

    public boolean isDispatchNeeded(InterfaceC1191h context) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C limitedParallelism(int parallelism, String name) {
        Jg.i.d(parallelism);
        return new Jg.h(this, parallelism, name);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to Eg.C for r3v1 'this'  java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    @Override // af.AbstractC1184a, af.InterfaceC1191h
    public af.InterfaceC1191h minusKey(af.InterfaceC1191h.b<?> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.f(r4, r0)
            boolean r1 = r4 instanceof af.AbstractC1185b
            af.i r2 = af.C1192i.f10857a
            if (r1 == 0) goto L26
            af.b r4 = (af.AbstractC1185b) r4
            af.h$b r1 = r3.getKey()
            kotlin.jvm.internal.l.f(r1, r0)
            if (r1 == r4) goto L1a
            af.h$b<?> r0 = r4.b
            if (r0 != r1) goto L2b
        L1a:
            lf.l<af.h$a, E extends B> r4 = r4.f10854a
            java.lang.Object r4 = r4.invoke(r3)
            af.h$a r4 = (af.InterfaceC1191h.a) r4
            if (r4 == 0) goto L2b
        L24:
            r3 = r2
            goto L2b
        L26:
            af.f$a r0 = af.InterfaceC1189f.a.f10856a
            if (r0 != r4) goto L2b
            goto L24
        L2b:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Eg.C.minusKey(af.h$b):af.h");
    }

    public final C plus(C other) {
        return other;
    }

    @Override // af.InterfaceC1189f
    public final void releaseInterceptedContinuation(InterfaceC1188e<?> continuation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        kotlin.jvm.internal.l.d(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        C0899f c0899f = (C0899f) continuation;
        do {
            atomicReferenceFieldUpdater = C0899f.f4100h;
        } while (atomicReferenceFieldUpdater.get(c0899f) == Jg.g.b);
        Object obj = atomicReferenceFieldUpdater.get(c0899f);
        C0843k c0843k = obj instanceof C0843k ? (C0843k) obj : null;
        if (c0843k != null) {
            c0843k.m();
        }
    }

    public String toString() {
        return getClass().getSimpleName() + '@' + J.c(this);
    }

    public /* synthetic */ C limitedParallelism(int parallelism) {
        return limitedParallelism(parallelism, null);
    }
}
