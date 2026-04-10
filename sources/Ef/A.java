package Ef;

import A3.C0671c2;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class A extends Lambda implements InterfaceC2906a<List<? extends Bf.E>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f2246a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(C c6) {
        super(0);
        this.f2246a = c6;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final List<? extends Bf.E> invoke() {
        C c6 = this.f2246a;
        I i10 = c6.f2249c;
        i10.z0();
        return C0671c2.t((C0812o) i10.f2264k.getValue(), c6.d);
    }
}
