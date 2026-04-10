package androidx.work;

import Ae.b;
import Eg.C0843k;
import We.l;
import We.s;
import af.InterfaceC1188e;
import androidx.work.Operation;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086Hø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"Landroidx/work/Operation;", "Landroidx/work/Operation$State$SUCCESS;", "await", "(Landroidx/work/Operation;Laf/e;)Ljava/lang/Object;", "work-runtime-ktx_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class OperationKt {

    /* JADX INFO: renamed from: androidx.work.OperationKt$await$1, reason: invalid class name */
    @InterfaceC1448e(c = "androidx.work.OperationKt", f = "Operation.kt", l = {39}, m = "await")
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 176)
    public static final class AnonymousClass1 extends AbstractC1446c {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OperationKt.await(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object await(Operation operation, InterfaceC1188e<? super Operation.State.SUCCESS> interfaceC1188e) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Object obj;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
            }
        }
        Object objQ = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = anonymousClass1.label;
        if (i11 == 0) {
            l.b(objQ);
            ListenableFuture<Operation.State.SUCCESS> result = operation.getResult();
            kotlin.jvm.internal.l.e(result, "result");
            if (result.isDone()) {
                try {
                    obj = result.get();
                    kotlin.jvm.internal.l.e(obj, "result.await()");
                    return obj;
                } catch (ExecutionException e) {
                    Throwable cause = e.getCause();
                    if (cause == null) {
                        throw e;
                    }
                    throw cause;
                }
            }
            anonymousClass1.L$0 = result;
            anonymousClass1.label = 1;
            C0843k c0843k = new C0843k(1, b.m(anonymousClass1));
            c0843k.s();
            result.addListener(new ListenableFutureKt$await$2$1(c0843k, result), DirectExecutor.INSTANCE);
            c0843k.u(new ListenableFutureKt$await$2$2(result));
            objQ = c0843k.q();
            if (objQ == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l.b(objQ);
        }
        obj = objQ;
        kotlin.jvm.internal.l.e(obj, "result.await()");
        return obj;
    }

    private static final Object await$$forInline(Operation operation, InterfaceC1188e<? super Operation.State.SUCCESS> interfaceC1188e) throws Throwable {
        Object objQ;
        ListenableFuture<Operation.State.SUCCESS> result = operation.getResult();
        kotlin.jvm.internal.l.e(result, "result");
        if (result.isDone()) {
            try {
                objQ = result.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw e;
            }
        } else {
            C0843k c0843k = new C0843k(1, b.m(interfaceC1188e));
            c0843k.s();
            result.addListener(new ListenableFutureKt$await$2$1(c0843k, result), DirectExecutor.INSTANCE);
            c0843k.u(new ListenableFutureKt$await$2$2(result));
            s sVar = s.f9920a;
            objQ = c0843k.q();
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
        }
        kotlin.jvm.internal.l.e(objQ, "result.await()");
        return objQ;
    }
}
