package xg;

import Bf.InterfaceC0767u;
import ag.C1199f;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1199f f30163a;
    public final Cg.g b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Collection<C1199f> f30164c;
    public final lf.l<InterfaceC0767u, String> d;
    public final f[] e;

    public k() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: lf.l<? super Bf.u, java.lang.String> */
    /* JADX WARN: Multi-variable type inference failed */
    public k(C1199f c1199f, Cg.g gVar, Collection<C1199f> collection, lf.l<? super InterfaceC0767u, String> lVar, f... fVarArr) {
        this.f30163a = c1199f;
        this.b = gVar;
        this.f30164c = collection;
        this.d = lVar;
        this.e = fVarArr;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r2v0 ag.f), (r3v0 xg.f[]), (wrap:xg.h:0x0000: SGET  A[WRAPPED] (LINE:7) xg.h.a xg.h) A[MD:(ag.f, xg.f[], lf.l<? super Bf.u, java.lang.String>):void (m)] (LINE:7) call: xg.k.<init>(ag.f, xg.f[], lf.l):void type: THIS */
    public /* synthetic */ k(C1199f c1199f, f[] fVarArr) {
        this(c1199f, fVarArr, h.f30160a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(C1199f name, f[] fVarArr, lf.l<? super InterfaceC0767u, String> additionalChecks) {
        this(name, null, null, additionalChecks, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(additionalChecks, "additionalChecks");
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r2v0 java.util.Set), (r3v0 xg.f[]), (wrap:xg.j:0x0000: SGET  A[WRAPPED] (LINE:9) xg.j.a xg.j) A[MD:(java.util.Collection<ag.f>, xg.f[], lf.l<? super Bf.u, java.lang.String>):void (m)] (LINE:9) call: xg.k.<init>(java.util.Collection, xg.f[], lf.l):void type: THIS */
    public /* synthetic */ k(Set set, f[] fVarArr) {
        this(set, fVarArr, j.f30162a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public k(Collection<C1199f> nameList, f[] fVarArr, lf.l<? super InterfaceC0767u, String> additionalChecks) {
        this(null, null, nameList, additionalChecks, (f[]) Arrays.copyOf(fVarArr, fVarArr.length));
        kotlin.jvm.internal.l.f(nameList, "nameList");
        kotlin.jvm.internal.l.f(additionalChecks, "additionalChecks");
    }
}
