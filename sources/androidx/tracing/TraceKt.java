package androidx.tracing;

import af.InterfaceC1188e;
import androidx.exifinterface.media.ExifInterface;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a1\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\b\u0004\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001aI\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\b2\u001e\b\u0004\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\nH\u0086Hø\u0001\u0001¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b\u009920\u0001\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", "label", "Lkotlin/Function0;", "block", "trace", "(Ljava/lang/String;Llf/a;)Ljava/lang/Object;", "methodName", "", "cookie", "Lkotlin/Function1;", "Laf/e;", "", "traceAsync", "(Ljava/lang/String;ILlf/l;Laf/e;)Ljava/lang/Object;", "tracing-ktx_release"}, k = 2, mv = {1, 4, 0})
public final class TraceKt {

    /* JADX INFO: renamed from: androidx.tracing.TraceKt$traceAsync$1, reason: invalid class name */
    @InterfaceC1448e(c = "androidx.tracing.TraceKt", f = "Trace.kt", l = {49}, m = "traceAsync")
    @Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\n\u001a\u0004\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u001e\b\u0004\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0086H¢\u0006\u0004\b\n\u0010\u000b"}, d2 = {ExifInterface.GPS_DIRECTION_TRUE, "", "methodName", "", "cookie", "Lkotlin/Function1;", "Laf/e;", "", "block", "continuation", "traceAsync", "(Ljava/lang/String;ILlf/l;Laf/e;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 0})
    public static final class AnonymousClass1 extends AbstractC1446c {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1188e interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TraceKt.traceAsync(null, 0, null, this);
        }
    }

    public static final <T> T trace(String label, InterfaceC2906a<? extends T> block) {
        l.f(label, "label");
        l.f(block, "block");
        try {
            Trace.beginSection(label);
            return block.invoke();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object traceAsync(String str, int i10, lf.l<? super InterfaceC1188e<? super T>, ? extends Object> lVar, InterfaceC1188e<? super T> interfaceC1188e) {
        AnonymousClass1 anonymousClass1;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i11 = anonymousClass1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i11 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
            }
        }
        Object objInvoke = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i12 = anonymousClass1.label;
        try {
            if (i12 == 0) {
                We.l.b(objInvoke);
                Trace.beginAsyncSection(str, i10);
                anonymousClass1.L$0 = str;
                anonymousClass1.I$0 = i10;
                anonymousClass1.L$1 = lVar;
                anonymousClass1.label = 1;
                objInvoke = lVar.invoke(anonymousClass1);
                if (objInvoke == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = anonymousClass1.I$0;
                str = (String) anonymousClass1.L$0;
                We.l.b(objInvoke);
            }
            return objInvoke;
        } finally {
            Trace.endAsyncSection(str, i10);
        }
    }

    private static final Object traceAsync$$forInline(String str, int i10, lf.l lVar, InterfaceC1188e interfaceC1188e) {
        try {
            Trace.beginAsyncSection(str, i10);
            return lVar.invoke(interfaceC1188e);
        } finally {
            Trace.endAsyncSection(str, i10);
        }
    }
}
