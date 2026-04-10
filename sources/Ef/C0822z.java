package Ef;

import A3.C0671c2;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: Ef.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0822z extends Lambda implements InterfaceC2906a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C f2423a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0822z(C c6) {
        super(0);
        this.f2423a = c6;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final Boolean invoke() {
        C c6 = this.f2423a;
        I i10 = c6.f2249c;
        i10.z0();
        return Boolean.valueOf(C0671c2.n((C0812o) i10.f2264k.getValue(), c6.d));
    }
}
