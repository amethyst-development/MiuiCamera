package androidx.datastore.core;

import Hg.F;
import Hg.InterfaceC0882e;
import Hg.InterfaceC0883f;
import Hg.j;
import Hg.k;
import Hg.o;
import We.h;
import We.l;
import We.s;
import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.p;
import lf.q;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LHg/f;", "LWe/s;", "<anonymous>", "(LHg/f;)V"}, k = 3, mv = {1, 8, 0})
@InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$data$1", f = "DataStoreImpl.kt", l = {72, 74, 100}, m = "invokeSuspend")
public final class DataStoreImpl$data$1<T> extends AbstractC1452i implements p<InterfaceC0883f<? super T>, InterfaceC1188e<? super s>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ DataStoreImpl<T> this$0;

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LHg/f;", "Landroidx/datastore/core/State;", "LWe/s;", "<anonymous>", "(LHg/f;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$data$1$1", f = "DataStoreImpl.kt", l = {102}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends AbstractC1452i implements p<InterfaceC0883f<? super State<T>>, InterfaceC1188e<? super s>, Object> {
        int label;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.this$0 = dataStoreImpl;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new AnonymousClass1(this.this$0, interfaceC1188e);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo1invoke(InterfaceC0883f<? super State<T>> interfaceC0883f, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((AnonymousClass1) create(interfaceC0883f, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                DataStoreImpl<T> dataStoreImpl = this.this$0;
                this.label = 1;
                if (dataStoreImpl.incrementCollector(this) == enumC1371a) {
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

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it", "Landroidx/datastore/core/State;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$data$1$2", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends AbstractC1452i implements p<State<T>, InterfaceC1188e<? super Boolean>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass2(InterfaceC1188e<? super AnonymousClass2> interfaceC1188e) {
            super(2, interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(interfaceC1188e);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo1invoke(State<T> state, InterfaceC1188e<? super Boolean> interfaceC1188e) {
            return ((AnonymousClass2) create(state, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            return Boolean.valueOf(!(((State) this.L$0) instanceof Final));
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$3, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\u008a@"}, d2 = {"<anonymous>", "", ExifInterface.GPS_DIRECTION_TRUE, "it", "Landroidx/datastore/core/State;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$data$1$3", f = "DataStoreImpl.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends AbstractC1452i implements p<State<T>, InterfaceC1188e<? super Boolean>, Object> {
        final /* synthetic */ State<T> $startState;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(State<T> state, InterfaceC1188e<? super AnonymousClass3> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$startState = state;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$startState, interfaceC1188e);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Object mo1invoke(State<T> state, InterfaceC1188e<? super Boolean> interfaceC1188e) {
            return ((AnonymousClass3) create(state, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(obj);
            State state = (State) this.L$0;
            return Boolean.valueOf((state instanceof Data) && state.getVersion() <= this.$startState.getVersion());
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$5, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LHg/f;", "", "it", "LWe/s;", "<anonymous>", "(LHg/f;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$data$1$5", f = "DataStoreImpl.kt", l = {116}, m = "invokeSuspend")
    public static final class AnonymousClass5 extends AbstractC1452i implements q<InterfaceC0883f<? super T>, Throwable, InterfaceC1188e<? super s>, Object> {
        int label;
        final /* synthetic */ DataStoreImpl<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super AnonymousClass5> interfaceC1188e) {
            super(3, interfaceC1188e);
            this.this$0 = dataStoreImpl;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.q
        public final Object invoke(InterfaceC0883f<? super T> interfaceC0883f, Throwable th2, InterfaceC1188e<? super s> interfaceC1188e) {
            return new AnonymousClass5(this.this$0, interfaceC1188e).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            if (i10 == 0) {
                l.b(obj);
                DataStoreImpl<T> dataStoreImpl = this.this$0;
                this.label = 1;
                if (dataStoreImpl.decrementCollector(this) == enumC1371a) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataStoreImpl$data$1(DataStoreImpl<T> dataStoreImpl, InterfaceC1188e<? super DataStoreImpl$data$1> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.this$0 = dataStoreImpl;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        DataStoreImpl$data$1 dataStoreImpl$data$1 = new DataStoreImpl$data$1(this.this$0, interfaceC1188e);
        dataStoreImpl$data$1.L$0 = obj;
        return dataStoreImpl$data$1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
    public final Object mo1invoke(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1188e<? super s> interfaceC1188e) {
        return ((DataStoreImpl$data$1) create(interfaceC0883f, interfaceC1188e)).invokeSuspend(s.f9920a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cb  */
    @Override // cf.AbstractC1444a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        InterfaceC0883f<? super Object> interfaceC0883f;
        State state;
        InterfaceC0883f<? super Object> interfaceC0883f2;
        State state2;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.label;
        if (i10 == 0) {
            l.b(obj);
            InterfaceC0883f<? super Object> interfaceC0883f3 = (InterfaceC0883f) this.L$0;
            DataStoreImpl<T> dataStoreImpl = this.this$0;
            this.L$0 = interfaceC0883f3;
            this.label = 1;
            Object state3 = dataStoreImpl.readState(false, this);
            if (state3 == enumC1371a) {
                return enumC1371a;
            }
            interfaceC0883f = interfaceC0883f3;
            obj = state3;
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                    return s.f9920a;
                }
                state2 = (State) this.L$1;
                interfaceC0883f2 = (InterfaceC0883f) this.L$0;
                l.b(obj);
                state = state2;
                interfaceC0883f = interfaceC0883f2;
                final o oVar = new o(new Hg.q(new k(new AnonymousClass1(this.this$0, null), ((DataStoreImpl) this.this$0).inMemoryCache.getFlow()), new AnonymousClass2(null)), new AnonymousClass3(state, null));
                j jVar = new j(new InterfaceC0882e<T>() { // from class: androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1

                    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "LWe/s;", "emit", "(Ljava/lang/Object;Laf/e;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                    public static final class AnonymousClass2<T> implements InterfaceC0883f {
                        final /* synthetic */ InterfaceC0883f $this_unsafeFlow;

                        /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                        @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", l = {223}, m = "emit")
                        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                        public static final class AnonymousClass1 extends AbstractC1446c {
                            Object L$0;
                            int label;
                            /* synthetic */ Object result;

                            public AnonymousClass1(InterfaceC1188e interfaceC1188e) {
                                super(interfaceC1188e);
                            }

                            @Override // cf.AbstractC1444a
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(InterfaceC0883f interfaceC0883f) {
                            this.$this_unsafeFlow = interfaceC0883f;
                        }

                        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: Hg.f */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                        @Override // Hg.InterfaceC0883f
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object emit(Object obj, InterfaceC1188e interfaceC1188e) throws Throwable {
                            AnonymousClass1 anonymousClass1;
                            if (interfaceC1188e instanceof AnonymousClass1) {
                                anonymousClass1 = (AnonymousClass1) interfaceC1188e;
                                int i10 = anonymousClass1.label;
                                if ((i10 & Integer.MIN_VALUE) != 0) {
                                    anonymousClass1.label = i10 - Integer.MIN_VALUE;
                                } else {
                                    anonymousClass1 = new AnonymousClass1(interfaceC1188e);
                                }
                            }
                            Object obj2 = anonymousClass1.result;
                            EnumC1371a enumC1371a = EnumC1371a.f11494a;
                            int i11 = anonymousClass1.label;
                            if (i11 == 0) {
                                l.b(obj2);
                                InterfaceC0883f interfaceC0883f = this.$this_unsafeFlow;
                                State state = (State) obj;
                                if (state instanceof ReadException) {
                                    throw ((ReadException) state).getReadException();
                                }
                                if (!(state instanceof Data)) {
                                    if (state instanceof Final ? true : state instanceof UnInitialized) {
                                        throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                    }
                                    throw new h();
                                }
                                Object value = ((Data) state).getValue();
                                anonymousClass1.label = 1;
                                if (interfaceC0883f.emit(value, anonymousClass1) == enumC1371a) {
                                    return enumC1371a;
                                }
                            } else {
                                if (i11 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                l.b(obj2);
                            }
                            return s.f9920a;
                        }
                    }

                    @Override // Hg.InterfaceC0882e
                    public Object collect(InterfaceC0883f interfaceC0883f4, InterfaceC1188e interfaceC1188e) {
                        Object objCollect = oVar.collect(new AnonymousClass2(interfaceC0883f4), interfaceC1188e);
                        return objCollect == EnumC1371a.f11494a ? objCollect : s.f9920a;
                    }
                }, new AnonymousClass5(this.this$0, null));
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                if (interfaceC0883f instanceof F) {
                    throw ((F) interfaceC0883f).f3572a;
                }
                Object objCollect = jVar.collect(interfaceC0883f, this);
                if (objCollect != enumC1371a) {
                    objCollect = s.f9920a;
                }
                if (objCollect == enumC1371a) {
                    return enumC1371a;
                }
                return s.f9920a;
            }
            interfaceC0883f = (InterfaceC0883f) this.L$0;
            l.b(obj);
        }
        state = (State) obj;
        if (state instanceof Data) {
            Object value = ((Data) state).getValue();
            this.L$0 = interfaceC0883f;
            this.L$1 = state;
            this.label = 2;
            if (interfaceC0883f.emit(value, this) == enumC1371a) {
                return enumC1371a;
            }
            interfaceC0883f2 = interfaceC0883f;
            state2 = state;
            state = state2;
            interfaceC0883f = interfaceC0883f2;
            final InterfaceC0882e oVar2 = new o(new Hg.q(new k(new AnonymousClass1(this.this$0, null), ((DataStoreImpl) this.this$0).inMemoryCache.getFlow()), new AnonymousClass2(null)), new AnonymousClass3(state, null));
            j jVar2 = new j(new InterfaceC0882e<T>() { // from class: androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1

                /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "LWe/s;", "emit", "(Ljava/lang/Object;Laf/e;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                public static final class AnonymousClass2<T> implements InterfaceC0883f {
                    final /* synthetic */ InterfaceC0883f $this_unsafeFlow;

                    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", l = {223}, m = "emit")
                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                    public static final class AnonymousClass1 extends AbstractC1446c {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(InterfaceC1188e interfaceC1188e) {
                            super(interfaceC1188e);
                        }

                        @Override // cf.AbstractC1444a
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC0883f interfaceC0883f) {
                        this.$this_unsafeFlow = interfaceC0883f;
                    }

                    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: Hg.f */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // Hg.InterfaceC0883f
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, InterfaceC1188e interfaceC1188e) throws Throwable {
                        AnonymousClass1 anonymousClass1;
                        if (interfaceC1188e instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
                            int i10 = anonymousClass1.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i10 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        EnumC1371a enumC1371a = EnumC1371a.f11494a;
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            l.b(obj2);
                            InterfaceC0883f interfaceC0883f = this.$this_unsafeFlow;
                            State state = (State) obj;
                            if (state instanceof ReadException) {
                                throw ((ReadException) state).getReadException();
                            }
                            if (!(state instanceof Data)) {
                                if (state instanceof Final ? true : state instanceof UnInitialized) {
                                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                }
                                throw new h();
                            }
                            Object value = ((Data) state).getValue();
                            anonymousClass1.label = 1;
                            if (interfaceC0883f.emit(value, anonymousClass1) == enumC1371a) {
                                return enumC1371a;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            l.b(obj2);
                        }
                        return s.f9920a;
                    }
                }

                @Override // Hg.InterfaceC0882e
                public Object collect(InterfaceC0883f interfaceC0883f4, InterfaceC1188e interfaceC1188e) {
                    Object objCollect2 = oVar2.collect(new AnonymousClass2(interfaceC0883f4), interfaceC1188e);
                    return objCollect2 == EnumC1371a.f11494a ? objCollect2 : s.f9920a;
                }
            }, new AnonymousClass5(this.this$0, null));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
            if (interfaceC0883f instanceof F) {
            }
        } else {
            if (state instanceof UnInitialized) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            if (state instanceof ReadException) {
                throw ((ReadException) state).getReadException();
            }
            if (state instanceof Final) {
                return s.f9920a;
            }
            final InterfaceC0882e oVar22 = new o(new Hg.q(new k(new AnonymousClass1(this.this$0, null), ((DataStoreImpl) this.this$0).inMemoryCache.getFlow()), new AnonymousClass2(null)), new AnonymousClass3(state, null));
            j jVar22 = new j(new InterfaceC0882e<T>() { // from class: androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1

                /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "R", "value", "LWe/s;", "emit", "(Ljava/lang/Object;Laf/e;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                public static final class AnonymousClass2<T> implements InterfaceC0883f {
                    final /* synthetic */ InterfaceC0883f $this_unsafeFlow;

                    /* JADX INFO: renamed from: androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
                    @InterfaceC1448e(c = "androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2", f = "DataStoreImpl.kt", l = {223}, m = "emit")
                    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                    public static final class AnonymousClass1 extends AbstractC1446c {
                        Object L$0;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(InterfaceC1188e interfaceC1188e) {
                            super(interfaceC1188e);
                        }

                        @Override // cf.AbstractC1444a
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(InterfaceC0883f interfaceC0883f) {
                        this.$this_unsafeFlow = interfaceC0883f;
                    }

                    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: Hg.f */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // Hg.InterfaceC0883f
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, InterfaceC1188e interfaceC1188e) throws Throwable {
                        AnonymousClass1 anonymousClass1;
                        if (interfaceC1188e instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
                            int i10 = anonymousClass1.label;
                            if ((i10 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i10 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        EnumC1371a enumC1371a = EnumC1371a.f11494a;
                        int i11 = anonymousClass1.label;
                        if (i11 == 0) {
                            l.b(obj2);
                            InterfaceC0883f interfaceC0883f = this.$this_unsafeFlow;
                            State state = (State) obj;
                            if (state instanceof ReadException) {
                                throw ((ReadException) state).getReadException();
                            }
                            if (!(state instanceof Data)) {
                                if (state instanceof Final ? true : state instanceof UnInitialized) {
                                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                                }
                                throw new h();
                            }
                            Object value = ((Data) state).getValue();
                            anonymousClass1.label = 1;
                            if (interfaceC0883f.emit(value, anonymousClass1) == enumC1371a) {
                                return enumC1371a;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            l.b(obj2);
                        }
                        return s.f9920a;
                    }
                }

                @Override // Hg.InterfaceC0882e
                public Object collect(InterfaceC0883f interfaceC0883f4, InterfaceC1188e interfaceC1188e) {
                    Object objCollect2 = oVar22.collect(new AnonymousClass2(interfaceC0883f4), interfaceC1188e);
                    return objCollect2 == EnumC1371a.f11494a ? objCollect2 : s.f9920a;
                }
            }, new AnonymousClass5(this.this$0, null));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 3;
            if (interfaceC0883f instanceof F) {
            }
        }
    }
}
