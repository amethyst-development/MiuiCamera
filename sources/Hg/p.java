package Hg;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
public final class p<T> implements InterfaceC0883f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.z f3604a;
    public final /* synthetic */ InterfaceC0883f<T> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ lf.p<T, InterfaceC1188e<? super Boolean>, Object> f3605c;

    @InterfaceC1448e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {33, 34, 36}, m = "emit")
    public static final class a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p f3606a;
        public Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f3607c;
        public final /* synthetic */ p<T> d;
        public int e;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Hg.p<? super T> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(p<? super T> pVar, InterfaceC1188e<? super a> interfaceC1188e) {
            super(interfaceC1188e);
            this.d = pVar;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.f3607c = obj;
            this.e |= Integer.MIN_VALUE;
            return this.d.emit(null, this);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Hg.f<? super T> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.p<? super T, ? super af.e<? super java.lang.Boolean>, ? extends java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    public p(kotlin.jvm.internal.z zVar, InterfaceC0883f<? super T> interfaceC0883f, lf.p<? super T, ? super InterfaceC1188e<? super Boolean>, ? extends Object> pVar) {
        this.f3604a = zVar;
        this.b = interfaceC0883f;
        this.f3605c = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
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
    @Override // Hg.InterfaceC0883f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        a aVar;
        if (interfaceC1188e instanceof a) {
            aVar = (a) interfaceC1188e;
            int i10 = aVar.e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, interfaceC1188e);
            }
        }
        Object objMo1invoke = aVar.f3607c;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = aVar.e;
        if (i11 == 0) {
            We.l.b(objMo1invoke);
            if (this.f3604a.f23421a) {
                aVar.e = 1;
                if (this.b.emit(t10, aVar) == enumC1371a) {
                    return enumC1371a;
                }
                return We.s.f9920a;
            }
            aVar.f3606a = this;
            aVar.b = t10;
            aVar.e = 2;
            objMo1invoke = this.f3605c.mo1invoke(t10, aVar);
            if (objMo1invoke == enumC1371a) {
                return enumC1371a;
            }
            if (!((Boolean) objMo1invoke).booleanValue()) {
            }
        } else {
            if (i11 == 1) {
                We.l.b(objMo1invoke);
                return We.s.f9920a;
            }
            if (i11 == 2) {
                t10 = (T) aVar.b;
                this = aVar.f3606a;
                We.l.b(objMo1invoke);
                if (!((Boolean) objMo1invoke).booleanValue()) {
                    return We.s.f9920a;
                }
                this.f3604a.f23421a = true;
                aVar.f3606a = null;
                aVar.b = null;
                aVar.e = 3;
                if (this.b.emit(t10, aVar) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                We.l.b(objMo1invoke);
            }
        }
        return We.s.f9920a;
    }
}
