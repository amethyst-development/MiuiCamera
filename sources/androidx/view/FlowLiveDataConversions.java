package androidx.view;

import Eg.C0833f;
import Eg.C0842j0;
import Eg.F;
import Eg.X;
import Fg.g;
import Gg.a;
import Gg.t;
import Gg.v;
import Hg.InterfaceC0882e;
import Hg.InterfaceC0883f;
import Hg.z;
import Ig.k;
import Lg.c;
import We.l;
import We.s;
import af.C1192i;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import androidx.annotation.RequiresApi;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.xiaomi.camera.utils.lifecycle.FreshLiveData;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\r¨\u0006\u000e"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LHg/e;", "Laf/h;", "context", "", "timeoutInMs", "Landroidx/lifecycle/LiveData;", "asLiveData", "(LHg/e;Laf/h;J)Landroidx/lifecycle/LiveData;", "asFlow", "(Landroidx/lifecycle/LiveData;)LHg/e;", "Ljava/time/Duration;", "timeout", "(LHg/e;Ljava/time/Duration;Laf/h;)Landroidx/lifecycle/LiveData;", "lifecycle-livedata_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FlowLiveDataConversions {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LGg/v;", "LWe/s;", "<anonymous>", "(LGg/v;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1", f = "FlowLiveData.kt", l = {112, 116}, m = "invokeSuspend")
    public static final class AnonymousClass1<T> extends AbstractC1452i implements p<v<? super T>, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ LiveData<T> $this_asFlow;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
        @InterfaceC1448e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$1", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend")
        public static final class C01781 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
            final /* synthetic */ Observer<T> $observer;
            final /* synthetic */ LiveData<T> $this_asFlow;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01781(LiveData<T> liveData, Observer<T> observer, InterfaceC1188e<? super C01781> interfaceC1188e) {
                super(2, interfaceC1188e);
                this.$this_asFlow = liveData;
                this.$observer = observer;
            }

            @Override // cf.AbstractC1444a
            public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                return new C01781(this.$this_asFlow, this.$observer, interfaceC1188e);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
                return ((C01781) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
            }

            /* JADX WARN: Type inference incomplete: some casts might be missing */
            @Override // cf.AbstractC1444a
            public final Object invokeSuspend(Object obj) {
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
                this.$this_asFlow.observeForever((Observer<? super T>) this.$observer);
                return s.f9920a;
            }
        }

        /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2, reason: invalid class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        public static final class AnonymousClass2 extends Lambda implements InterfaceC2906a<s> {
            final /* synthetic */ Observer<T> $observer;
            final /* synthetic */ LiveData<T> $this_asFlow;

            /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1, reason: invalid class name and collision with other inner class name */
            @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LEg/F;", "LWe/s;", "<anonymous>", "(LEg/F;)V"}, k = 3, mv = {1, 8, 0})
            @InterfaceC1448e(c = "androidx.lifecycle.FlowLiveDataConversions$asFlow$1$2$1", f = "FlowLiveData.kt", l = {}, m = "invokeSuspend")
            public static final class C01791 extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {
                final /* synthetic */ Observer<T> $observer;
                final /* synthetic */ LiveData<T> $this_asFlow;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C01791(LiveData<T> liveData, Observer<T> observer, InterfaceC1188e<? super C01791> interfaceC1188e) {
                    super(2, interfaceC1188e);
                    this.$this_asFlow = liveData;
                    this.$observer = observer;
                }

                @Override // cf.AbstractC1444a
                public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                    return new C01791(this.$this_asFlow, this.$observer, interfaceC1188e);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
                @Override // lf.p
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
                    return ((C01791) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // cf.AbstractC1444a
                public final Object invokeSuspend(Object obj) {
                    EnumC1371a enumC1371a = EnumC1371a.f11494a;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                    this.$this_asFlow.removeObserver((Observer<? super T>) this.$observer);
                    return s.f9920a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(LiveData<T> liveData, Observer<T> observer) {
                super(0);
                this.$this_asFlow = liveData;
                this.$observer = observer;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.InterfaceC2906a
            public /* bridge */ /* synthetic */ s invoke() {
                invoke2();
                return s.f9920a;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C0842j0 c0842j0 = C0842j0.f2466a;
                c cVar = X.f2441a;
                C0833f.b(c0842j0, Jg.p.f4119a.k(), new C01791(this.$this_asFlow, this.$observer, null), 2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(LiveData<T> liveData, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$this_asFlow = liveData;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_asFlow, interfaceC1188e);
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
            Observer observer;
            v vVar;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                final v vVar2 = (v) this.L$0;
                observer = new Observer() { // from class: androidx.lifecycle.a
                    @Override // androidx.view.Observer
                    public final void onChanged(Object obj2) {
                        vVar2.j(obj2);
                    }
                };
                c cVar = X.f2441a;
                g gVarK = Jg.p.f4119a.k();
                C01781 c01781 = new C01781(this.$this_asFlow, observer, null);
                this.L$0 = vVar2;
                this.L$1 = observer;
                this.label = 1;
                if (C0833f.e(c01781, gVarK, this) == enumC1371a) {
                    return enumC1371a;
                }
                vVar = vVar2;
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                    return s.f9920a;
                }
                observer = (Observer) this.L$1;
                vVar = (v) this.L$0;
                l.b(obj);
            }
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_asFlow, observer);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (t.a(vVar, anonymousClass2, this) == enumC1371a) {
                return enumC1371a;
            }
            return s.f9920a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: androidx.lifecycle.FlowLiveDataConversions$asLiveData$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/LiveDataScope;", "LWe/s;", "<anonymous>", "(Landroidx/lifecycle/LiveDataScope;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.lifecycle.FlowLiveDataConversions$asLiveData$1", f = "FlowLiveData.kt", l = {81}, m = "invokeSuspend")
    public static final class C12591<T> extends AbstractC1452i implements p<LiveDataScope<T>, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ InterfaceC0882e<T> $this_asLiveData;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: Hg.e<? extends T> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C12591(InterfaceC0882e<? extends T> interfaceC0882e, InterfaceC1188e<? super C12591> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$this_asLiveData = interfaceC0882e;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            C12591 c12591 = new C12591(this.$this_asLiveData, interfaceC1188e);
            c12591.L$0 = obj;
            return c12591;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo1invoke(LiveDataScope<T> liveDataScope, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((C12591) create(liveDataScope, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                final LiveDataScope liveDataScope = (LiveDataScope) this.L$0;
                InterfaceC0882e<T> interfaceC0882e = this.$this_asLiveData;
                InterfaceC0883f<? super T> interfaceC0883f = new InterfaceC0883f() { // from class: androidx.lifecycle.FlowLiveDataConversions.asLiveData.1.1
                    @Override // Hg.InterfaceC0883f
                    public final Object emit(T t10, InterfaceC1188e<? super s> interfaceC1188e) {
                        Object objEmit = liveDataScope.emit(t10, interfaceC1188e);
                        return objEmit == EnumC1371a.f11494a ? objEmit : s.f9920a;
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

    public static final <T> InterfaceC0882e<T> asFlow(LiveData<T> liveData) {
        kotlin.jvm.internal.l.f(liveData, "<this>");
        return k.a.a(Hg.g.c(new AnonymousClass1(liveData, null)), null, 0, a.b, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final <T> LiveData<T> asLiveData(InterfaceC0882e<? extends T> interfaceC0882e) {
        kotlin.jvm.internal.l.f(interfaceC0882e, "<this>");
        return asLiveData$default(interfaceC0882e, (InterfaceC1191h) null, 0L, 3, (Object) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ LiveData asLiveData$default(InterfaceC0882e interfaceC0882e, InterfaceC1191h interfaceC1191h, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC1191h = C1192i.f10857a;
        }
        if ((i10 & 2) != 0) {
            j10 = 5000;
        }
        return asLiveData(interfaceC0882e, interfaceC1191h, j10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final <T> LiveData<T> asLiveData(InterfaceC0882e<? extends T> interfaceC0882e, InterfaceC1191h context) {
        kotlin.jvm.internal.l.f(interfaceC0882e, "<this>");
        kotlin.jvm.internal.l.f(context, "context");
        return asLiveData$default(interfaceC0882e, context, 0L, 2, (Object) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: com.xiaomi.camera.utils.lifecycle.FreshLiveData */
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> LiveData<T> asLiveData(InterfaceC0882e<? extends T> interfaceC0882e, InterfaceC1191h context, long j10) {
        kotlin.jvm.internal.l.f(interfaceC0882e, "<this>");
        kotlin.jvm.internal.l.f(context, "context");
        FreshLiveData freshLiveData = (LiveData<T>) CoroutineLiveDataKt.liveData(context, j10, new C12591(interfaceC0882e, null));
        if (interfaceC0882e instanceof z) {
            if (ArchTaskExecutor.getInstance().isMainThread()) {
                freshLiveData.setValue(((z) interfaceC0882e).getValue());
            } else {
                freshLiveData.postValue(((z) interfaceC0882e).getValue());
            }
        }
        return freshLiveData;
    }

    public static /* synthetic */ LiveData asLiveData$default(InterfaceC0882e interfaceC0882e, Duration duration, InterfaceC1191h interfaceC1191h, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            interfaceC1191h = C1192i.f10857a;
        }
        return asLiveData(interfaceC0882e, duration, interfaceC1191h);
    }

    @RequiresApi(26)
    public static final <T> LiveData<T> asLiveData(InterfaceC0882e<? extends T> interfaceC0882e, Duration timeout, InterfaceC1191h context) {
        kotlin.jvm.internal.l.f(interfaceC0882e, "<this>");
        kotlin.jvm.internal.l.f(timeout, "timeout");
        kotlin.jvm.internal.l.f(context, "context");
        return asLiveData(interfaceC0882e, context, C1257Api26Impl.INSTANCE.toMillis(timeout));
    }
}
