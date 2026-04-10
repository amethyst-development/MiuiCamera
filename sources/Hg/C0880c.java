package Hg;

import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1452i;

/* JADX INFO: renamed from: Hg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C0880c<T> extends Ig.f<T> {
    public final AbstractC1452i d;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.p<? super Gg.v<? super T>, ? super af.e<? super We.s>, ? extends java.lang.Object> */
    /* JADX WARN: Multi-variable type inference failed */
    public C0880c(lf.p<? super Gg.v<? super T>, ? super InterfaceC1188e<? super We.s>, ? extends Object> pVar, InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        super(interfaceC1191h, i10, aVar);
        this.d = (AbstractC1452i) pVar;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [cf.i, lf.p] */
    @Override // Ig.f
    public Object b(Gg.v<? super T> vVar, InterfaceC1188e<? super We.s> interfaceC1188e) {
        Object objMo1invoke = this.d.mo1invoke(vVar, interfaceC1188e);
        return objMo1invoke == EnumC1371a.f11494a ? objMo1invoke : We.s.f9920a;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [cf.i, lf.p] */
    @Override // Ig.f
    public Ig.f<T> c(InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        return new C0880c(this.d, interfaceC1191h, i10, aVar);
    }

    @Override // Ig.f
    public final String toString() {
        return "block[" + this.d + "] -> " + super.toString();
    }
}
