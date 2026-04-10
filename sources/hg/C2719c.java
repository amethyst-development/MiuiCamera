package hg;

import Ag.b;
import Bf.InterfaceC0749b;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: renamed from: hg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2719c extends b.AbstractC0003b<InterfaceC0749b, InterfaceC0749b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C<InterfaceC0749b> f22508a;
    public final /* synthetic */ Lambda b;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.l<? super Bf.b, java.lang.Boolean> */
    /* JADX WARN: Multi-variable type inference failed */
    public C2719c(C<InterfaceC0749b> c6, l<? super InterfaceC0749b, Boolean> lVar) {
        this.f22508a = c6;
        this.b = (Lambda) lVar;
    }

    @Override // Ag.b.d
    public final Object a() {
        return this.f22508a.f23410a;
    }

    @Override // Ag.b.d
    public final boolean b(Object obj) {
        InterfaceC0749b current = (InterfaceC0749b) obj;
        kotlin.jvm.internal.l.f(current, "current");
        return this.f22508a.f23410a == null;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.internal.n, lf.l] */
    /* JADX WARN: Type inference failed for: r3v1, types: [Bf.b, T, java.lang.Object] */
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
    @Override // Ag.b.AbstractC0003b, Ag.b.d
    public final void c(Object obj) {
        ?? current = (InterfaceC0749b) obj;
        kotlin.jvm.internal.l.f(current, "current");
        C<InterfaceC0749b> c6 = this.f22508a;
        if (c6.f23410a == null && ((Boolean) this.b.invoke(current)).booleanValue()) {
            c6.f23410a = current;
        }
    }
}
