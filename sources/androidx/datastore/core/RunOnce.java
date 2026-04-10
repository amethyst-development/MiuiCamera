package androidx.datastore.core;

import Eg.InterfaceC0853q;
import Eg.v0;
import Ng.e;
import We.l;
import We.s;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H¤@¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\u0006R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/datastore/core/RunOnce;", "", "<init>", "()V", "LWe/s;", "doRun", "(Laf/e;)Ljava/lang/Object;", "awaitComplete", "runIfNeeded", "LNg/a;", "runMutex", "LNg/a;", "LEg/q;", "didRun", "LEg/q;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class RunOnce {
    private final Ng.a runMutex = e.a();
    private final InterfaceC0853q<s> didRun = v0.a();

    /* JADX INFO: renamed from: androidx.datastore.core.RunOnce$runIfNeeded$1, reason: invalid class name */
    @InterfaceC1448e(c = "androidx.datastore.core.RunOnce", f = "DataStoreImpl.kt", l = {544, 497}, m = "runIfNeeded")
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 extends AbstractC1446c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RunOnce.this.runIfNeeded(this);
        }
    }

    public final Object awaitComplete(InterfaceC1188e<? super s> interfaceC1188e) {
        Object objL = this.didRun.l(interfaceC1188e);
        return objL == EnumC1371a.f11494a ? objL : s.f9920a;
    }

    public abstract Object doRun(InterfaceC1188e<? super s> interfaceC1188e);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object runIfNeeded(InterfaceC1188e<? super s> interfaceC1188e) throws Throwable {
        AnonymousClass1 anonymousClass1;
        Ng.a aVar;
        Throwable th2;
        Ng.a aVar2;
        RunOnce runOnce;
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
                l.b(obj);
                if (this.didRun.v()) {
                    return s.f9920a;
                }
                aVar = this.runMutex;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = aVar;
                anonymousClass1.label = 1;
                if (aVar.b(anonymousClass1) == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = (Ng.a) anonymousClass1.L$1;
                    runOnce = (RunOnce) anonymousClass1.L$0;
                    try {
                        l.b(obj);
                        InterfaceC0853q<s> interfaceC0853q = runOnce.didRun;
                        s sVar = s.f9920a;
                        interfaceC0853q.g(sVar);
                        aVar2.c(null);
                        return sVar;
                    } catch (Throwable th3) {
                        th2 = th3;
                        aVar2.c(null);
                        throw th2;
                    }
                }
                Ng.a aVar3 = (Ng.a) anonymousClass1.L$1;
                RunOnce runOnce2 = (RunOnce) anonymousClass1.L$0;
                l.b(obj);
                aVar = aVar3;
                this = runOnce2;
            }
            if (this.didRun.v()) {
                s sVar2 = s.f9920a;
                aVar.c(null);
                return sVar2;
            }
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = aVar;
            anonymousClass1.label = 2;
            if (this.doRun(anonymousClass1) == enumC1371a) {
                return enumC1371a;
            }
            runOnce = this;
            aVar2 = aVar;
            InterfaceC0853q<s> interfaceC0853q2 = runOnce.didRun;
            s sVar3 = s.f9920a;
            interfaceC0853q2.g(sVar3);
            aVar2.c(null);
            return sVar3;
        } catch (Throwable th4) {
            Ng.a aVar4 = aVar;
            th2 = th4;
            aVar2 = aVar4;
            aVar2.c(null);
            throw th2;
        }
    }
}
