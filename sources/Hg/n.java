package Hg;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
public final class n<T> implements InterfaceC0883f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0883f<T> f3600a;
    public final /* synthetic */ kotlin.jvm.internal.C<Throwable> b;

    @InterfaceC1448e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {154}, m = "emit")
    public static final class a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public n f3601a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ n<T> f3602c;
        public int d;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Hg.n<? super T> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(n<? super T> nVar, InterfaceC1188e<? super a> interfaceC1188e) {
            super(interfaceC1188e);
            this.f3602c = nVar;
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return this.f3602c.emit(null, this);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Hg.f<? super T> */
    /* JADX WARN: Multi-variable type inference failed */
    public n(InterfaceC0883f<? super T> interfaceC0883f, kotlin.jvm.internal.C<Throwable> c6) {
        this.f3600a = interfaceC0883f;
        this.b = c6;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [T, java.lang.Throwable] */
    @Override // Hg.InterfaceC0883f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(T t10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        a aVar;
        if (interfaceC1188e instanceof a) {
            aVar = (a) interfaceC1188e;
            int i10 = aVar.d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.d = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(this, interfaceC1188e);
            }
        }
        Object obj = aVar.b;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = aVar.d;
        try {
            if (i11 == 0) {
                We.l.b(obj);
                InterfaceC0883f<T> interfaceC0883f = this.f3600a;
                aVar.f3601a = this;
                aVar.d = 1;
                if (interfaceC0883f.emit(t10, aVar) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                n nVar = aVar.f3601a;
                We.l.b(obj);
            }
            this = (n<T>) We.s.f9920a;
            return this;
        } catch (Throwable 
        /*  JADX ERROR: Method code generation error
            java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
            	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
            	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
            	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:305)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:284)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:412)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:337)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:303)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
            */
        /*
            this = this;
            boolean r0 = r6 instanceof Hg.n.a
            if (r0 == 0) goto L13
            r0 = r6
            Hg.n$a r0 = (Hg.n.a) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            Hg.n$a r0 = new Hg.n$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.b
            bf.a r1 = bf.EnumC1371a.f11494a
            int r2 = r0.d
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            Hg.n r4 = r0.f3601a
            We.l.b(r6)     // Catch: java.lang.Throwable -> L29
            goto L43
        L29:
            r5 = move-exception
            goto L46
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            We.l.b(r6)
            Hg.f<T> r6 = r4.f3600a     // Catch: java.lang.Throwable -> L29
            r0.f3601a = r4     // Catch: java.lang.Throwable -> L29
            r0.d = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r4 = r6.emit(r5, r0)     // Catch: java.lang.Throwable -> L29
            if (r4 != r1) goto L43
            return r1
        L43:
            We.s r4 = We.s.f9920a
            return r4
        L46:
            kotlin.jvm.internal.C<java.lang.Throwable> r4 = r4.b
            r4.f23410a = r5
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Hg.n.emit(java.lang.Object, af.e):java.lang.Object");
    }
}
