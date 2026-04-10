package androidx.view;

import Eg.F;
import Gg.v;
import Hg.InterfaceC0882e;
import Hg.InterfaceC0883f;
import Hg.g;
import We.l;
import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import androidx.view.Lifecycle;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LHg/e;", "Landroidx/lifecycle/Lifecycle;", "lifecycle", "Landroidx/lifecycle/Lifecycle$State;", "minActiveState", "flowWithLifecycle", "(LHg/e;Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;)LHg/e;", "lifecycle-runtime-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FlowExtKt {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LGg/v;", "LWe/s;", "<anonymous>", "(LGg/v;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1", f = "FlowExt.kt", l = {91}, m = "invokeSuspend")
    public static final class AnonymousClass1<T> extends AbstractC1452i implements p<v<? super T>, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ Lifecycle $lifecycle;
        final /* synthetic */ Lifecycle.State $minActiveState;
        final /* synthetic */ InterfaceC0882e<T> $this_flowWithLifecycle;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
        @InterfaceC1448e(c = "androidx.lifecycle.FlowExtKt$flowWithLifecycle$1$1", f = "FlowExt.kt", l = {92}, m = "invokeSuspend")
        public static final class C01761 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
            final /* synthetic */ v<T> $$this$callbackFlow;
            final /* synthetic */ InterfaceC0882e<T> $this_flowWithLifecycle;
            int label;

            /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Hg.e<? extends T> */
            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Gg.v<? super T> */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C01761(InterfaceC0882e<? extends T> interfaceC0882e, v<? super T> vVar, InterfaceC1188e<? super C01761> interfaceC1188e) {
                super(2, interfaceC1188e);
                this.$this_flowWithLifecycle = interfaceC0882e;
                this.$$this$callbackFlow = vVar;
            }

            @Override // cf.AbstractC1444a
            public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                return new C01761(this.$this_flowWithLifecycle, this.$$this$callbackFlow, interfaceC1188e);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
                return ((C01761) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
            }

            @Override // cf.AbstractC1444a
            public final Object invokeSuspend(Object obj) {
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                int i10 = this.label;
                if (i10 == 0) {
                    l.b(obj);
                    InterfaceC0882e<T> interfaceC0882e = this.$this_flowWithLifecycle;
                    final v<T> vVar = this.$$this$callbackFlow;
                    InterfaceC0883f<? super T> interfaceC0883f = new InterfaceC0883f() { // from class: androidx.lifecycle.FlowExtKt.flowWithLifecycle.1.1.1
                        @Override // Hg.InterfaceC0883f
                        public final Object emit(T t10, InterfaceC1188e<? super s> interfaceC1188e) {
                            Object objS = vVar.s(interfaceC1188e, t10);
                            return objS == EnumC1371a.f11494a ? objS : s.f9920a;
                        }
                    };
                    this.label = 1;
                    if (interfaceC0882e.collect(interfaceC0883f, this) == enumC1371a) {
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

        /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: Hg.e<? extends T> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Lifecycle lifecycle, Lifecycle.State state, InterfaceC0882e<? extends T> interfaceC0882e, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$lifecycle = lifecycle;
            this.$minActiveState = state;
            this.$this_flowWithLifecycle = interfaceC0882e;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$lifecycle, this.$minActiveState, this.$this_flowWithLifecycle, interfaceC1188e);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo1invoke(v<? super T> vVar, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((AnonymousClass1) create(vVar, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            v vVar;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                v vVar2 = (v) this.L$0;
                Lifecycle lifecycle = this.$lifecycle;
                Lifecycle.State state = this.$minActiveState;
                C01761 c01761 = new C01761(this.$this_flowWithLifecycle, vVar2, null);
                this.L$0 = vVar2;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c01761, this) == enumC1371a) {
                    return enumC1371a;
                }
                vVar = vVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vVar = (v) this.L$0;
                l.b(obj);
            }
            vVar.z(null);
            return s.f9920a;
        }
    }

    public static final <T> InterfaceC0882e<T> flowWithLifecycle(InterfaceC0882e<? extends T> interfaceC0882e, Lifecycle lifecycle, Lifecycle.State state) {
        return g.c(new AnonymousClass1(lifecycle, state, interfaceC0882e, null));
    }

    public static /* synthetic */ InterfaceC0882e flowWithLifecycle$default(InterfaceC0882e interfaceC0882e, Lifecycle lifecycle, Lifecycle.State state, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            state = Lifecycle.State.STARTED;
        }
        return flowWithLifecycle(interfaceC0882e, lifecycle, state);
    }
}
