package vg;

import Bf.InterfaceC0755h;
import Bf.Y;
import Bf.Z;
import kotlin.jvm.internal.Lambda;
import lf.l;
import rg.q0;

/* JADX INFO: renamed from: vg.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3557b extends Lambda implements l<q0, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3557b f29612a = new C3557b(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(q0 q0Var) {
        q0 it = q0Var;
        kotlin.jvm.internal.l.f(it, "it");
        InterfaceC0755h interfaceC0755hC = it.D0().c();
        boolean z4 = false;
        if (interfaceC0755hC != null && ((interfaceC0755hC instanceof Y) || (interfaceC0755hC instanceof Z))) {
            z4 = true;
        }
        return Boolean.valueOf(z4);
    }
}
