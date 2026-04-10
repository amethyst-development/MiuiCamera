package Ig;

import Gg.v;
import Hg.InterfaceC0883f;
import af.InterfaceC1188e;
import bf.EnumC1371a;

/* JADX INFO: loaded from: classes6.dex */
public final class r<T> implements InterfaceC0883f<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f3780a;

    public r(v vVar) {
        this.f3780a = vVar;
    }

    @Override // Hg.InterfaceC0883f
    public final Object emit(T t10, InterfaceC1188e<? super We.s> interfaceC1188e) {
        Object objS = this.f3780a.s(interfaceC1188e, t10);
        return objS == EnumC1371a.f11494a ? objS : We.s.f9920a;
    }
}
