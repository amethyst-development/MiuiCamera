package androidx.work;

import Ae.b;
import Eg.C0843k;
import We.s;
import af.InterfaceC1188e;
import androidx.annotation.RestrictTo;
import bf.EnumC1371a;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087Hø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0004"}, d2 = {"R", "Lcom/google/common/util/concurrent/ListenableFuture;", "await", "(Lcom/google/common/util/concurrent/ListenableFuture;Laf/e;)Ljava/lang/Object;", "work-runtime-ktx_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ListenableFutureKt {
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final <R> Object await(ListenableFuture<R> listenableFuture, InterfaceC1188e<? super R> interfaceC1188e) throws Throwable {
        if (listenableFuture.isDone()) {
            try {
                return listenableFuture.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        }
        C0843k c0843k = new C0843k(1, b.m(interfaceC1188e));
        c0843k.s();
        listenableFuture.addListener(new ListenableFutureKt$await$2$1(c0843k, listenableFuture), DirectExecutor.INSTANCE);
        c0843k.u(new ListenableFutureKt$await$2$2(listenableFuture));
        Object objQ = c0843k.q();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objQ;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    private static final <R> Object await$$forInline(ListenableFuture<R> listenableFuture, InterfaceC1188e<? super R> interfaceC1188e) throws Throwable {
        if (listenableFuture.isDone()) {
            try {
                return listenableFuture.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw e;
            }
        }
        C0843k c0843k = new C0843k(1, b.m(interfaceC1188e));
        c0843k.s();
        listenableFuture.addListener(new ListenableFutureKt$await$2$1(c0843k, listenableFuture), DirectExecutor.INSTANCE);
        c0843k.u(new ListenableFutureKt$await$2$2(listenableFuture));
        s sVar = s.f9920a;
        Object objQ = c0843k.q();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objQ;
    }
}
