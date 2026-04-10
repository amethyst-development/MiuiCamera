package androidx.view;

import Ae.b;
import Eg.C0833f;
import Eg.C0843k;
import Eg.F;
import Eg.G;
import Eg.X;
import Eg.p0;
import Fg.g;
import Lg.c;
import Ng.a;
import Ng.d;
import Ng.e;
import We.l;
import We.s;
import af.InterfaceC1188e;
import androidx.view.Lifecycle;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import kotlin.jvm.internal.C;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a@\u0010\t\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@¢\u0006\u0004\b\t\u0010\n\u001a@\u0010\t\u001a\u00020\u0006*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u00012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003H\u0086@¢\u0006\u0004\b\t\u0010\f¨\u0006\r"}, d2 = {"Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle$State;", "state", "Lkotlin/Function2;", "LEg/F;", "Laf/e;", "LWe/s;", "", "block", "repeatOnLifecycle", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Llf/p;Laf/e;)Ljava/lang/Object;", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Llf/p;Laf/e;)Ljava/lang/Object;", "lifecycle-runtime-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class RepeatOnLifecycleKt {

    /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3", f = "RepeatOnLifecycle.kt", l = {84}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ p<F, InterfaceC1188e<? super s>, Object> $block;
        final /* synthetic */ Lifecycle.State $state;
        final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
        @InterfaceC1448e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1", f = "RepeatOnLifecycle.kt", l = {166}, m = "invokeSuspend")
        public static final class AnonymousClass1 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
            final /* synthetic */ F $$this$coroutineScope;
            final /* synthetic */ p<F, InterfaceC1188e<? super s>, Object> $block;
            final /* synthetic */ Lifecycle.State $state;
            final /* synthetic */ Lifecycle $this_repeatOnLifecycle;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: lf.p<? super Eg.F, ? super af.e<? super We.s>, ? extends java.lang.Object> */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, F f10, p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
                super(2, interfaceC1188e);
                this.$this_repeatOnLifecycle = lifecycle;
                this.$state = state;
                this.$$this$coroutineScope = f10;
                this.$block = pVar;
            }

            @Override // cf.AbstractC1444a
            public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                return new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, interfaceC1188e);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
                return ((AnonymousClass1) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
            }

            /* JADX DEBUG: Multi-variable search result rejected for r13v0, resolved type: androidx.lifecycle.Lifecycle */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:23:0x009c  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
            /* JADX WARN: Type inference failed for: r15v0, types: [T, androidx.lifecycle.LifecycleObserver, androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1] */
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
            @Override // cf.AbstractC1444a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) throws Throwable {
                C c6;
                C c10;
                p0 p0Var;
                LifecycleEventObserver lifecycleEventObserver;
                p0 p0Var2;
                LifecycleEventObserver lifecycleEventObserver2;
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                int i10 = this.label;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c10 = (C) this.L$1;
                    c6 = (C) this.L$0;
                    try {
                        l.b(obj);
                        p0Var2 = (p0) c6.f23410a;
                        if (p0Var2 != null) {
                            p0Var2.a(null);
                        }
                        lifecycleEventObserver2 = (LifecycleEventObserver) c10.f23410a;
                        if (lifecycleEventObserver2 != null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver2);
                        }
                        return s.f9920a;
                    } catch (Throwable th2) {
                        th = th2;
                        p0Var = (p0) c6.f23410a;
                        if (p0Var != null) {
                            p0Var.a(null);
                        }
                        lifecycleEventObserver = (LifecycleEventObserver) c10.f23410a;
                        if (lifecycleEventObserver != null) {
                            this.$this_repeatOnLifecycle.removeObserver(lifecycleEventObserver);
                        }
                        throw th;
                    }
                }
                l.b(obj);
                if (this.$this_repeatOnLifecycle.getState() == Lifecycle.State.DESTROYED) {
                    return s.f9920a;
                }
                final C c11 = new C();
                C c12 = new C();
                try {
                    Lifecycle.State state = this.$state;
                    Lifecycle lifecycle = this.$this_repeatOnLifecycle;
                    final F f10 = this.$$this$coroutineScope;
                    final p<F, InterfaceC1188e<? super s>, Object> pVar = this.$block;
                    this.L$0 = c11;
                    this.L$1 = c12;
                    this.L$2 = state;
                    this.L$3 = lifecycle;
                    this.L$4 = f10;
                    this.L$5 = pVar;
                    this.label = 1;
                    final C0843k c0843k = new C0843k(1, b.m(this));
                    c0843k.s();
                    Lifecycle.Event.Companion companion = Lifecycle.Event.INSTANCE;
                    final Lifecycle.Event eventUpTo = companion.upTo(state);
                    final Lifecycle.Event eventDownFrom = companion.downFrom(state);
                    final d dVarA = e.a();
                    ?? r15 = new LifecycleEventObserver() { // from class: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1

                        /* JADX INFO: renamed from: androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1, reason: invalid class name */
                        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
                        @InterfaceC1448e(c = "androidx.lifecycle.RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1", f = "RepeatOnLifecycle.kt", l = {171, 110}, m = "invokeSuspend")
                        public static final class AnonymousClass1 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
                            final /* synthetic */ p<F, InterfaceC1188e<? super s>, Object> $block;
                            final /* synthetic */ a $mutex;
                            Object L$0;
                            Object L$1;
                            int label;

                            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.p<? super Eg.F, ? super af.e<? super We.s>, ? extends java.lang.Object> */
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            public AnonymousClass1(a aVar, p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
                                super(2, interfaceC1188e);
                                this.$mutex = aVar;
                                this.$block = pVar;
                            }

                            @Override // cf.AbstractC1444a
                            public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                                return new AnonymousClass1(this.$mutex, this.$block, interfaceC1188e);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
                            @Override // lf.p
                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                            public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
                                return ((AnonymousClass1) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
                            }

                            @Override // cf.AbstractC1444a
                            public final Object invokeSuspend(Object obj) throws Throwable {
                                a aVar;
                                p<F, InterfaceC1188e<? super s>, Object> pVar;
                                Throwable th2;
                                a aVar2;
                                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                                int i10 = this.label;
                                try {
                                    if (i10 == 0) {
                                        l.b(obj);
                                        aVar = this.$mutex;
                                        pVar = this.$block;
                                        this.L$0 = aVar;
                                        this.L$1 = pVar;
                                        this.label = 1;
                                        if (aVar.b(this) == enumC1371a) {
                                            return enumC1371a;
                                        }
                                    } else {
                                        if (i10 != 1) {
                                            if (i10 != 2) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            aVar2 = (a) this.L$0;
                                            try {
                                                l.b(obj);
                                                s sVar = s.f9920a;
                                                aVar2.c(null);
                                                return s.f9920a;
                                            } catch (Throwable th3) {
                                                th2 = th3;
                                                aVar2.c(null);
                                                throw th2;
                                            }
                                        }
                                        pVar = (p) this.L$1;
                                        a aVar3 = (a) this.L$0;
                                        l.b(obj);
                                        aVar = aVar3;
                                    }
                                    RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1 = new RepeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1(pVar, null);
                                    this.L$0 = aVar;
                                    this.L$1 = null;
                                    this.label = 2;
                                    if (G.b(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$1, this) == enumC1371a) {
                                        return enumC1371a;
                                    }
                                    aVar2 = aVar;
                                    s sVar2 = s.f9920a;
                                    aVar2.c(null);
                                    return s.f9920a;
                                } catch (Throwable th4) {
                                    a aVar4 = aVar;
                                    th2 = th4;
                                    aVar2 = aVar4;
                                    aVar2.c(null);
                                    throw th2;
                                }
                            }
                        }

                        /* JADX WARN: Type inference failed for: r3v4, types: [Eg.C0, T] */
                        @Override // androidx.view.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == eventUpTo) {
                                c11.f23410a = C0833f.b(f10, null, new AnonymousClass1(dVarA, pVar, null), 3);
                                return;
                            }
                            if (event == eventDownFrom) {
                                p0 p0Var3 = c11.f23410a;
                                if (p0Var3 != null) {
                                    p0Var3.a(null);
                                }
                                c11.f23410a = null;
                            }
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                c0843k.resumeWith(s.f9920a);
                            }
                        }
                    };
                    c12.f23410a = r15;
                    lifecycle.addObserver(r15);
                    if (c0843k.q() == enumC1371a) {
                        return enumC1371a;
                    }
                    c6 = c11;
                    c10 = c12;
                    p0Var2 = (p0) c6.f23410a;
                    if (p0Var2 != null) {
                    }
                    lifecycleEventObserver2 = (LifecycleEventObserver) c10.f23410a;
                    if (lifecycleEventObserver2 != null) {
                    }
                    return s.f9920a;
                } catch (Throwable th3) {
                    th = th3;
                    c6 = c11;
                    c10 = c12;
                    p0Var = (p0) c6.f23410a;
                    if (p0Var != null) {
                    }
                    lifecycleEventObserver = (LifecycleEventObserver) c10.f23410a;
                    if (lifecycleEventObserver != null) {
                    }
                    throw th;
                }
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.p<? super Eg.F, ? super af.e<? super We.s>, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass3(Lifecycle lifecycle, Lifecycle.State state, p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super AnonymousClass3> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$this_repeatOnLifecycle = lifecycle;
            this.$state = state;
            this.$block = pVar;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$this_repeatOnLifecycle, this.$state, this.$block, interfaceC1188e);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((AnonymousClass3) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                F f10 = (F) this.L$0;
                c cVar = X.f2441a;
                g gVarK = Jg.p.f4119a.k();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_repeatOnLifecycle, this.$state, f10, this.$block, null);
                this.label = 1;
                if (C0833f.e(anonymousClass1, gVarK, this) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            return s.f9920a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object repeatOnLifecycle(Lifecycle lifecycle, Lifecycle.State state, p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super s> interfaceC1188e) throws Throwable {
        if (state == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
            return s.f9920a;
        }
        Object objB = G.b(new AnonymousClass3(lifecycle, state, pVar, null), interfaceC1188e);
        return objB == EnumC1371a.f11494a ? objB : s.f9920a;
    }

    public static final Object repeatOnLifecycle(LifecycleOwner lifecycleOwner, Lifecycle.State state, p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super s> interfaceC1188e) throws Throwable {
        Object objRepeatOnLifecycle = repeatOnLifecycle(lifecycleOwner.getLifecycle(), state, pVar, interfaceC1188e);
        return objRepeatOnLifecycle == EnumC1371a.f11494a ? objRepeatOnLifecycle : s.f9920a;
    }
}
