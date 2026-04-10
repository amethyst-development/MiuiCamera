package androidx.view;

import Ae.b;
import Eg.C;
import Eg.C0843k;
import Eg.X;
import Fg.g;
import Jg.p;
import Lg.c;
import We.l;
import af.C1192i;
import af.InterfaceC1188e;
import androidx.view.Lifecycle;
import bf.EnumC1371a;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a2\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\b\u0010\t\u001a*\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\n\u0010\t\u001a*\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\u000b\u0010\t\u001a2\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\u0006\u0010\r\u001a*\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\f2\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\b\u0010\u000e\u001a*\u0010\n\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\f2\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\n\u0010\u000e\u001a*\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\f2\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0086H¢\u0006\u0004\b\u000b\u0010\u000e\u001a2\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0081H¢\u0006\u0004\b\u000f\u0010\u0007\u001a@\u0010\u0014\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0081@¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"R", "Landroidx/lifecycle/Lifecycle;", "Landroidx/lifecycle/Lifecycle$State;", "state", "Lkotlin/Function0;", "block", "withStateAtLeast", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;Llf/a;Laf/e;)Ljava/lang/Object;", "withCreated", "(Landroidx/lifecycle/Lifecycle;Llf/a;Laf/e;)Ljava/lang/Object;", "withStarted", "withResumed", "Landroidx/lifecycle/LifecycleOwner;", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Lifecycle$State;Llf/a;Laf/e;)Ljava/lang/Object;", "(Landroidx/lifecycle/LifecycleOwner;Llf/a;Laf/e;)Ljava/lang/Object;", "withStateAtLeastUnchecked", "", "dispatchNeeded", "LEg/C;", "lifecycleDispatcher", "suspendWithStateAtLeastUnchecked", "(Landroidx/lifecycle/Lifecycle;Landroidx/lifecycle/Lifecycle$State;ZLEg/C;Llf/a;Laf/e;)Ljava/lang/Object;", "lifecycle-runtime-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class WithLifecycleStateKt {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: androidx.lifecycle.WithLifecycleStateKt$withStateAtLeastUnchecked$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "R", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class AnonymousClass2<R> extends Lambda implements InterfaceC2906a<R> {
        final /* synthetic */ InterfaceC2906a<R> $block;

        /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.a<? extends R> */
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(InterfaceC2906a<? extends R> interfaceC2906a) {
            super(0);
            this.$block = interfaceC2906a;
        }

        @Override // lf.InterfaceC2906a
        public final R invoke() {
            return this.$block.invoke();
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: androidx.lifecycle.Lifecycle */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v2, types: [androidx.lifecycle.LifecycleObserver, androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1] */
    public static final <R> Object suspendWithStateAtLeastUnchecked(final Lifecycle lifecycle, final Lifecycle.State state, boolean z4, C c6, final InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) throws Throwable {
        final C0843k c0843k = new C0843k(1, b.m(interfaceC1188e));
        c0843k.s();
        final ?? r72 = new LifecycleEventObserver() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1
            @Override // androidx.view.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Object objA;
                if (event != Lifecycle.Event.INSTANCE.upTo(state)) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        lifecycle.removeObserver(this);
                        c0843k.resumeWith(l.a(new LifecycleDestroyedException()));
                        return;
                    }
                    return;
                }
                lifecycle.removeObserver(this);
                InterfaceC1188e interfaceC1188e2 = c0843k;
                try {
                    objA = interfaceC2906a.invoke();
                } catch (Throwable th2) {
                    objA = l.a(th2);
                }
                interfaceC1188e2.resumeWith(objA);
            }
        };
        if (z4) {
            c6.dispatch(C1192i.f10857a, new Runnable() { // from class: androidx.lifecycle.WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$1
                @Override // java.lang.Runnable
                public final void run() {
                    lifecycle.addObserver(r72);
                }
            });
        } else {
            lifecycle.addObserver(r72);
        }
        c0843k.u(new WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2(c6, lifecycle, r72));
        Object objQ = c0843k.q();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objQ;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final <R> Object withCreated(Lifecycle lifecycle, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle.State state = Lifecycle.State.CREATED;
        c cVar = X.f2441a;
        g gVarK = p.f4119a.k();
        boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(interfaceC1188e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getState().compareTo(state) >= 0) {
                return interfaceC2906a.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, new AnonymousClass2(interfaceC2906a), interfaceC1188e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final <R> Object withCreated$$forInline(Lifecycle lifecycle, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        c cVar = X.f2441a;
        p.f4119a.getClass();
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final <R> Object withResumed(Lifecycle lifecycle, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle.State state = Lifecycle.State.RESUMED;
        c cVar = X.f2441a;
        g gVarK = p.f4119a.k();
        boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(interfaceC1188e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getState().compareTo(state) >= 0) {
                return interfaceC2906a.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, new AnonymousClass2(interfaceC2906a), interfaceC1188e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final <R> Object withResumed$$forInline(Lifecycle lifecycle, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        c cVar = X.f2441a;
        p.f4119a.getClass();
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final <R> Object withStarted(Lifecycle lifecycle, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        c cVar = X.f2441a;
        g gVarK = p.f4119a.k();
        boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(interfaceC1188e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getState().compareTo(state) >= 0) {
                return interfaceC2906a.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, new AnonymousClass2(interfaceC2906a), interfaceC1188e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final <R> Object withStarted$$forInline(Lifecycle lifecycle, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        c cVar = X.f2441a;
        p.f4119a.getClass();
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final <R> Object withStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        if (state.compareTo(Lifecycle.State.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
        }
        c cVar = X.f2441a;
        g gVarK = p.f4119a.k();
        boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(interfaceC1188e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getState().compareTo(state) >= 0) {
                return interfaceC2906a.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, new AnonymousClass2(interfaceC2906a), interfaceC1188e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final <R> Object withStateAtLeast$$forInline(Lifecycle lifecycle, Lifecycle.State state, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            c cVar = X.f2441a;
            p.f4119a.getClass();
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final <R> Object withStateAtLeastUnchecked(Lifecycle lifecycle, Lifecycle.State state, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        c cVar = X.f2441a;
        g gVarK = p.f4119a.k();
        boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(interfaceC1188e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            if (lifecycle.getState().compareTo(state) >= 0) {
                return interfaceC2906a.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, new AnonymousClass2(interfaceC2906a), interfaceC1188e);
    }

    private static final <R> Object withStateAtLeastUnchecked$$forInline(Lifecycle lifecycle, Lifecycle.State state, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        c cVar = X.f2441a;
        p.f4119a.getClass();
        throw null;
    }

    private static final <R> Object withCreated$$forInline(LifecycleOwner lifecycleOwner, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        c cVar = X.f2441a;
        p.f4119a.getClass();
        throw null;
    }

    private static final <R> Object withResumed$$forInline(LifecycleOwner lifecycleOwner, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        c cVar = X.f2441a;
        p.f4119a.getClass();
        throw null;
    }

    private static final <R> Object withStarted$$forInline(LifecycleOwner lifecycleOwner, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        c cVar = X.f2441a;
        p.f4119a.getClass();
        throw null;
    }

    private static final <R> Object withStateAtLeast$$forInline(LifecycleOwner lifecycleOwner, Lifecycle.State state, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        lifecycleOwner.getLifecycle();
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            c cVar = X.f2441a;
            p.f4119a.getClass();
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final <R> Object withCreated(LifecycleOwner lifecycleOwner, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.CREATED;
        c cVar = X.f2441a;
        g gVarK = p.f4119a.k();
        boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(interfaceC1188e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getState().compareTo(state) >= 0) {
                    return interfaceC2906a.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, new AnonymousClass2(interfaceC2906a), interfaceC1188e);
    }

    public static final <R> Object withResumed(LifecycleOwner lifecycleOwner, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        c cVar = X.f2441a;
        g gVarK = p.f4119a.k();
        boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(interfaceC1188e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getState().compareTo(state) >= 0) {
                    return interfaceC2906a.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, new AnonymousClass2(interfaceC2906a), interfaceC1188e);
    }

    public static final <R> Object withStarted(LifecycleOwner lifecycleOwner, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.STARTED;
        c cVar = X.f2441a;
        g gVarK = p.f4119a.k();
        boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(interfaceC1188e.getContext());
        if (!zIsDispatchNeeded) {
            if (lifecycle.getState() != Lifecycle.State.DESTROYED) {
                if (lifecycle.getState().compareTo(state) >= 0) {
                    return interfaceC2906a.invoke();
                }
            } else {
                throw new LifecycleDestroyedException();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, new AnonymousClass2(interfaceC2906a), interfaceC1188e);
    }

    public static final <R> Object withStateAtLeast(LifecycleOwner lifecycleOwner, Lifecycle.State state, InterfaceC2906a<? extends R> interfaceC2906a, InterfaceC1188e<? super R> interfaceC1188e) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            c cVar = X.f2441a;
            g gVarK = p.f4119a.k();
            boolean zIsDispatchNeeded = gVarK.isDispatchNeeded(interfaceC1188e.getContext());
            if (!zIsDispatchNeeded) {
                if (lifecycle.getState() != Lifecycle.State.DESTROYED) {
                    if (lifecycle.getState().compareTo(state) >= 0) {
                        return interfaceC2906a.invoke();
                    }
                } else {
                    throw new LifecycleDestroyedException();
                }
            }
            return suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, gVarK, new AnonymousClass2(interfaceC2906a), interfaceC1188e);
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }
}
