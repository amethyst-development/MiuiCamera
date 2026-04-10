package androidx.view;

import Eg.C0833f;
import Eg.F;
import Eg.p0;
import We.l;
import We.s;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\n\u001a\u00020\t2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\f\u001a\u00020\t2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000bJ3\u0010\r\u001a\u00020\t2\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u000e8 X \u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/lifecycle/LifecycleCoroutineScope;", "LEg/F;", "<init>", "()V", "Lkotlin/Function2;", "Laf/e;", "LWe/s;", "", "block", "LEg/p0;", "launchWhenCreated", "(Llf/p;)LEg/p0;", "launchWhenStarted", "launchWhenResumed", "Landroidx/lifecycle/Lifecycle;", "getLifecycle$lifecycle_common", "()Landroidx/lifecycle/Lifecycle;", "lifecycle", "lifecycle-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LifecycleCoroutineScope implements F {

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenCreated$1", f = "Lifecycle.kt", l = {362}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ p<F, InterfaceC1188e<? super s>, Object> $block;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.p<? super Eg.F, ? super af.e<? super We.s>, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$block = pVar;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return LifecycleCoroutineScope.this.new AnonymousClass1(this.$block, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((AnonymousClass1) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                p<F, InterfaceC1188e<? super s>, Object> pVar = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenCreated(lifecycle$lifecycle_common, pVar, this) == enumC1371a) {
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

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenResumed$1", f = "Lifecycle.kt", l = {400}, m = "invokeSuspend")
    public static final class C12601 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ p<F, InterfaceC1188e<? super s>, Object> $block;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.p<? super Eg.F, ? super af.e<? super We.s>, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C12601(p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super C12601> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$block = pVar;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return LifecycleCoroutineScope.this.new C12601(this.$block, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((C12601) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                p<F, InterfaceC1188e<? super s>, Object> pVar = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenResumed(lifecycle$lifecycle_common, pVar, this) == enumC1371a) {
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

    /* JADX INFO: renamed from: androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.lifecycle.LifecycleCoroutineScope$launchWhenStarted$1", f = "Lifecycle.kt", l = {381}, m = "invokeSuspend")
    public static final class C12611 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ p<F, InterfaceC1188e<? super s>, Object> $block;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: lf.p<? super Eg.F, ? super af.e<? super We.s>, ? extends java.lang.Object> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C12611(p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> pVar, InterfaceC1188e<? super C12611> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$block = pVar;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return LifecycleCoroutineScope.this.new C12611(this.$block, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((C12611) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                Lifecycle lifecycle$lifecycle_common = LifecycleCoroutineScope.this.getLifecycle$lifecycle_common();
                p<F, InterfaceC1188e<? super s>, Object> pVar = this.$block;
                this.label = 1;
                if (PausingDispatcherKt.whenStarted(lifecycle$lifecycle_common, pVar, this) == enumC1371a) {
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

    @Override // Eg.F
    public abstract /* synthetic */ InterfaceC1191h getCoroutineContext();

    public abstract Lifecycle getLifecycle$lifecycle_common();

    public final p0 launchWhenCreated(p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> block) {
        kotlin.jvm.internal.l.f(block, "block");
        return C0833f.b(this, null, new AnonymousClass1(block, null), 3);
    }

    public final p0 launchWhenResumed(p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> block) {
        kotlin.jvm.internal.l.f(block, "block");
        return C0833f.b(this, null, new C12601(block, null), 3);
    }

    public final p0 launchWhenStarted(p<? super F, ? super InterfaceC1188e<? super s>, ? extends Object> block) {
        kotlin.jvm.internal.l.f(block, "block");
        return C0833f.b(this, null, new C12611(block, null), 3);
    }
}
