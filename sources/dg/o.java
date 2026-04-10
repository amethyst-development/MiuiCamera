package dg;

import Bf.C0764q;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements lf.l<InterfaceC0749b, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0752e f21538a;

    public o(InterfaceC0752e interfaceC0752e) {
        this.f21538a = interfaceC0752e;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    @Override // lf.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean invoke(InterfaceC0749b interfaceC0749b) {
        boolean z4;
        InterfaceC0749b interfaceC0749b2 = interfaceC0749b;
        if (C0764q.e(interfaceC0749b2.getVisibility())) {
            z4 = false;
        } else {
            InterfaceC0752e interfaceC0752e = this.f21538a;
            if (interfaceC0752e == null) {
                C0764q.a(3);
                throw null;
            }
            if (C0764q.c(C0764q.f1237m, interfaceC0749b2, interfaceC0752e) == null) {
                z4 = true;
            }
        }
        return Boolean.valueOf(z4);
    }
}
