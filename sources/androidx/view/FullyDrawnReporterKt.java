package androidx.view;

import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import kotlin.Metadata;
import lf.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u001a2\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u001c\u0010\u0005\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001H\u0086H¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/activity/FullyDrawnReporter;", "Lkotlin/Function1;", "Laf/e;", "LWe/s;", "", "reporter", "reportWhenComplete", "(Landroidx/activity/FullyDrawnReporter;Llf/l;Laf/e;)Ljava/lang/Object;", "activity_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class FullyDrawnReporterKt {

    /* JADX INFO: renamed from: androidx.activity.FullyDrawnReporterKt$reportWhenComplete$1, reason: invalid class name */
    @InterfaceC1448e(c = "androidx.activity.FullyDrawnReporterKt", f = "FullyDrawnReporter.kt", l = {185}, m = "reportWhenComplete")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 176)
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
            return FullyDrawnReporterKt.reportWhenComplete(null, null, this);
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x001f */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: androidx.activity.FullyDrawnReporter */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: androidx.activity.FullyDrawnReporter */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v4, types: [We.s, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object reportWhenComplete(FullyDrawnReporter fullyDrawnReporter, l<? super InterfaceC1188e<? super s>, ? extends Object> lVar, InterfaceC1188e<? super s> interfaceC1188e) {
        AnonymousClass1 anonymousClass1;
        FullyDrawnReporter fullyDrawnReporter2;
        if (interfaceC1188e instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) interfaceC1188e;
            int i10 = anonymousClass1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i10 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(interfaceC1188e);
            }
        }
        Object obj = anonymousClass1.result;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = anonymousClass1.label;
        try {
            if (i11 == 0) {
                We.l.b(obj);
                fullyDrawnReporter.addReporter();
                if (fullyDrawnReporter.isFullyDrawnReported()) {
                    return s.f9920a;
                }
                anonymousClass1.L$0 = fullyDrawnReporter;
                anonymousClass1.label = 1;
                fullyDrawnReporter2 = fullyDrawnReporter;
                if (lVar.invoke(anonymousClass1) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                FullyDrawnReporter fullyDrawnReporter3 = (FullyDrawnReporter) anonymousClass1.L$0;
                We.l.b(obj);
                fullyDrawnReporter2 = fullyDrawnReporter3;
            }
            fullyDrawnReporter2.removeReporter();
            fullyDrawnReporter = s.f9920a;
            return fullyDrawnReporter;
        } catch (Throwable th2) {
            fullyDrawnReporter.removeReporter();
            throw th2;
        }
    }

    private static final Object reportWhenComplete$$forInline(FullyDrawnReporter fullyDrawnReporter, l<? super InterfaceC1188e<? super s>, ? extends Object> lVar, InterfaceC1188e<? super s> interfaceC1188e) {
        fullyDrawnReporter.addReporter();
        if (fullyDrawnReporter.isFullyDrawnReported()) {
            return s.f9920a;
        }
        try {
            lVar.invoke(interfaceC1188e);
            fullyDrawnReporter.removeReporter();
            return s.f9920a;
        } catch (Throwable th2) {
            fullyDrawnReporter.removeReporter();
            throw th2;
        }
    }
}
