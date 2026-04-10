package Hg;

import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements InterfaceC0883f<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lf.p f3611a;
    public final /* synthetic */ InterfaceC0883f b;

    @InterfaceC1448e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$6$$inlined$collectWhile$1", f = "Limit.kt", l = {131, 132}, m = "emit")
    public static final class a extends AbstractC1446c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public r f3612a;
        public /* synthetic */ Object b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3613c;
        public Object e;

        public a(InterfaceC1188e interfaceC1188e) {
            super(interfaceC1188e);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.f3613c |= Integer.MIN_VALUE;
            return r.this.emit(null, this);
        }
    }

    public r(lf.p pVar, InterfaceC0883f interfaceC0883f) {
        this.f3611a = pVar;
        this.b = interfaceC0883f;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // Hg.InterfaceC0883f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC1188e<? super We.s> interfaceC1188e) {
        a aVar;
        if (interfaceC1188e instanceof a) {
            aVar = (a) interfaceC1188e;
            int i10 = aVar.f3613c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f3613c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC1188e);
            }
        }
        Object objMo1invoke = aVar.b;
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i11 = aVar.f3613c;
        boolean z4 = true;
        if (i11 == 0) {
            We.l.b(objMo1invoke);
            aVar.f3612a = this;
            aVar.e = obj;
            aVar.f3613c = 1;
            objMo1invoke = this.f3611a.mo1invoke(obj, aVar);
            if (objMo1invoke == enumC1371a) {
                return enumC1371a;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = aVar.f3612a;
                We.l.b(objMo1invoke);
                if (z4) {
                    throw new Ig.a(this);
                }
                return We.s.f9920a;
            }
            obj = aVar.e;
            this = aVar.f3612a;
            We.l.b(objMo1invoke);
        }
        if (((Boolean) objMo1invoke).booleanValue()) {
            InterfaceC0883f interfaceC0883f = this.b;
            aVar.f3612a = this;
            aVar.e = null;
            aVar.f3613c = 2;
            if (interfaceC0883f.emit(obj, aVar) == enumC1371a) {
                return enumC1371a;
            }
        } else {
            z4 = false;
        }
        if (z4) {
        }
    }
}
