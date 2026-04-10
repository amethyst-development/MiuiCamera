package androidx.view;

import Eg.D0;
import Eg.G;
import Eg.X;
import Eg.Z;
import Eg.p0;
import Lg.c;
import We.l;
import We.s;
import af.C1192i;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BE\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012(\u0010\f\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0014\u001a\u00020\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0080@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0017\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0014¢\u0006\u0004\b\u001a\u0010\u0019R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Landroidx/lifecycle/CoroutineLiveData;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/MediatorLiveData;", "Laf/h;", "context", "", "timeoutInMs", "Lkotlin/Function2;", "Landroidx/lifecycle/LiveDataScope;", "Laf/e;", "LWe/s;", "", "block", "<init>", "(Laf/h;JLlf/p;)V", "Landroidx/lifecycle/LiveData;", "source", "LEg/Z;", "emitSource$lifecycle_livedata_release", "(Landroidx/lifecycle/LiveData;Laf/e;)Ljava/lang/Object;", "emitSource", "clearSource$lifecycle_livedata_release", "(Laf/e;)Ljava/lang/Object;", "clearSource", "onActive", "()V", "onInactive", "Landroidx/lifecycle/BlockRunner;", "blockRunner", "Landroidx/lifecycle/BlockRunner;", "Landroidx/lifecycle/EmittedSource;", "emittedSource", "Landroidx/lifecycle/EmittedSource;", "lifecycle-livedata_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CoroutineLiveData<T> extends MediatorLiveData<T> {
    private BlockRunner<T> blockRunner;
    private EmittedSource emittedSource;

    /* JADX INFO: renamed from: androidx.lifecycle.CoroutineLiveData$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class AnonymousClass1 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ CoroutineLiveData<T> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(CoroutineLiveData<T> coroutineLiveData) {
            super(0);
            this.this$0 = coroutineLiveData;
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
            ((CoroutineLiveData) this.this$0).blockRunner = null;
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000c: CONSTRUCTOR 
      (wrap:af.h:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (wrap:af.h:0x0004: SGET  A[WRAPPED] (LINE:1) af.i.a af.i) : (r1v0 af.h))
      (wrap:long:?: TERNARY null = ((wrap:int:0x0006: ARITH (r5v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (5000 long) : (r2v0 long))
      (r4v0 lf.p)
     A[MD:(af.h, long, lf.p<? super androidx.lifecycle.LiveDataScope<T>, ? super af.e<? super We.s>, ? extends java.lang.Object>):void (m)] (LINE:2) call: androidx.lifecycle.CoroutineLiveData.<init>(af.h, long, lf.p):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ CoroutineLiveData(InterfaceC1191h interfaceC1191h, long j10, p pVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? C1192i.f10857a : interfaceC1191h, (i10 & 2) != 0 ? 5000L : j10, pVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object clearSource$lifecycle_livedata_release(InterfaceC1188e<? super s> interfaceC1188e) {
        CoroutineLiveData$clearSource$1 coroutineLiveData$clearSource$1;
        if (interfaceC1188e instanceof CoroutineLiveData$clearSource$1) {
            coroutineLiveData$clearSource$1 = (CoroutineLiveData$clearSource$1) interfaceC1188e;
            int i10 = coroutineLiveData$clearSource$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                coroutineLiveData$clearSource$1.label = i10 - Integer.MIN_VALUE;
            } else {
                coroutineLiveData$clearSource$1 = new CoroutineLiveData$clearSource$1(this, interfaceC1188e);
            }
        }
        Object obj = coroutineLiveData$clearSource$1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = coroutineLiveData$clearSource$1.label;
        if (i11 == 0) {
            l.b(obj);
            EmittedSource emittedSource = this.emittedSource;
            if (emittedSource != null) {
                coroutineLiveData$clearSource$1.L$0 = this;
                coroutineLiveData$clearSource$1.label = 1;
                if (emittedSource.disposeNow(coroutineLiveData$clearSource$1) == enumC1371a) {
                    return enumC1371a;
                }
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = (CoroutineLiveData) coroutineLiveData$clearSource$1.L$0;
            l.b(obj);
        }
        this.emittedSource = null;
        return s.f9920a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emitSource$lifecycle_livedata_release(LiveData<T> liveData, InterfaceC1188e<? super Z> interfaceC1188e) {
        CoroutineLiveData$emitSource$1 coroutineLiveData$emitSource$1;
        if (interfaceC1188e instanceof CoroutineLiveData$emitSource$1) {
            coroutineLiveData$emitSource$1 = (CoroutineLiveData$emitSource$1) interfaceC1188e;
            int i10 = coroutineLiveData$emitSource$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                coroutineLiveData$emitSource$1.label = i10 - Integer.MIN_VALUE;
            } else {
                coroutineLiveData$emitSource$1 = new CoroutineLiveData$emitSource$1(this, interfaceC1188e);
            }
        }
        Object objAddDisposableSource = coroutineLiveData$emitSource$1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = coroutineLiveData$emitSource$1.label;
        if (i11 == 0) {
            l.b(objAddDisposableSource);
            coroutineLiveData$emitSource$1.L$0 = this;
            coroutineLiveData$emitSource$1.L$1 = liveData;
            coroutineLiveData$emitSource$1.label = 1;
            if (clearSource$lifecycle_livedata_release(coroutineLiveData$emitSource$1) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (CoroutineLiveData) coroutineLiveData$emitSource$1.L$0;
                l.b(objAddDisposableSource);
                EmittedSource emittedSource = (EmittedSource) objAddDisposableSource;
                this.emittedSource = emittedSource;
                return emittedSource;
            }
            liveData = (LiveData) coroutineLiveData$emitSource$1.L$1;
            this = (CoroutineLiveData) coroutineLiveData$emitSource$1.L$0;
            l.b(objAddDisposableSource);
        }
        coroutineLiveData$emitSource$1.L$0 = this;
        coroutineLiveData$emitSource$1.L$1 = null;
        coroutineLiveData$emitSource$1.label = 2;
        objAddDisposableSource = CoroutineLiveDataKt.addDisposableSource(this, liveData, coroutineLiveData$emitSource$1);
        if (objAddDisposableSource == enumC1371a) {
            return enumC1371a;
        }
        EmittedSource emittedSource2 = (EmittedSource) objAddDisposableSource;
        this.emittedSource = emittedSource2;
        return emittedSource2;
    }

    @Override // androidx.view.MediatorLiveData, androidx.view.LiveData
    public void onActive() {
        super.onActive();
        BlockRunner<T> blockRunner = this.blockRunner;
        if (blockRunner != null) {
            blockRunner.maybeRun();
        }
    }

    @Override // androidx.view.MediatorLiveData, androidx.view.LiveData
    public void onInactive() {
        super.onInactive();
        BlockRunner<T> blockRunner = this.blockRunner;
        if (blockRunner != null) {
            blockRunner.cancel();
        }
    }

    public CoroutineLiveData(InterfaceC1191h context, long j10, p<? super LiveDataScope<T>, ? super InterfaceC1188e<? super s>, ? extends Object> block) {
        kotlin.jvm.internal.l.f(context, "context");
        kotlin.jvm.internal.l.f(block, "block");
        D0 d02 = new D0((p0) context.get(p0.a.f2475a));
        c cVar = X.f2441a;
        this.blockRunner = new BlockRunner<>(this, block, j10, G.a(Jg.p.f4119a.k().plus(context).plus(d02)), new AnonymousClass1(this));
    }
}
