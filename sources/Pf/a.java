package Pf;

import Bf.Z;
import java.util.Set;
import kotlin.jvm.internal.l;
import rg.J;
import rg.n0;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f7935a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f7936c;
    public final boolean d;
    public final Set<Z> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J f7937f;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x001a: CONSTRUCTOR 
      (r8v0 rg.n0)
      (wrap:Pf.b:0x0000: SGET  A[WRAPPED] (LINE:1) Pf.b.a Pf.b)
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x0002: ARITH (r12v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? false : (r9v0 boolean))
      (wrap:boolean:?: TERNARY null = ((wrap:int:0x000a: ARITH (r12v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? false : (r10v0 boolean))
      (wrap:java.util.Set:?: TERNARY null = ((wrap:int:0x0011: ARITH (r12v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.util.Set) : (r11v0 java.util.Set))
      (null rg.J)
     A[MD:(rg.n0, Pf.b, boolean, boolean, java.util.Set<? extends Bf.Z>, rg.J):void (m)] (LINE:2) call: Pf.a.<init>(rg.n0, Pf.b, boolean, boolean, java.util.Set, rg.J):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ a(n0 n0Var, boolean z4, boolean z7, Set set, int i10) {
        this(n0Var, b.f7938a, (i10 & 4) != 0 ? false : z4, (i10 & 8) != 0 ? false : z7, (i10 & 16) != 0 ? null : set, null);
    }

    public static a a(a aVar, b bVar, boolean z4, Set set, J j10, int i10) {
        n0 howThisTypeIsUsed = aVar.f7935a;
        if ((i10 & 2) != 0) {
            bVar = aVar.b;
        }
        b flexibility = bVar;
        if ((i10 & 4) != 0) {
            z4 = aVar.f7936c;
        }
        boolean z7 = z4;
        boolean z10 = aVar.d;
        if ((i10 & 16) != 0) {
            set = aVar.e;
        }
        Set set2 = set;
        if ((i10 & 32) != 0) {
            j10 = aVar.f7937f;
        }
        aVar.getClass();
        l.f(howThisTypeIsUsed, "howThisTypeIsUsed");
        l.f(flexibility, "flexibility");
        return new a(howThisTypeIsUsed, flexibility, z7, z10, set2, j10);
    }

    public final Set<Z> b() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(aVar.f7937f, this.f7937f) && aVar.f7935a == this.f7935a && aVar.b == this.b && aVar.f7936c == this.f7936c && aVar.d == this.d;
    }

    public final int hashCode() {
        J j10 = this.f7937f;
        int iHashCode = j10 != null ? j10.hashCode() : 0;
        int iHashCode2 = this.f7935a.hashCode() + (iHashCode * 31) + iHashCode;
        int iHashCode3 = this.b.hashCode() + (iHashCode2 * 31) + iHashCode2;
        int i10 = (iHashCode3 * 31) + (this.f7936c ? 1 : 0) + iHashCode3;
        return (i10 * 31) + (this.d ? 1 : 0) + i10;
    }

    public final String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f7935a + ", flexibility=" + this.b + ", isRaw=" + this.f7936c + ", isForAnnotationParameter=" + this.d + ", visitedTypeParameters=" + this.e + ", defaultType=" + this.f7937f + ')';
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.util.Set<? extends Bf.Z> */
    /* JADX WARN: Multi-variable type inference failed */
    public a(n0 howThisTypeIsUsed, b flexibility, boolean z4, boolean z7, Set<? extends Z> set, J j10) {
        l.f(flexibility, "flexibility");
        l.f(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f7935a = howThisTypeIsUsed;
        this.b = flexibility;
        this.f7936c = z4;
        this.d = z7;
        this.e = set;
        this.f7937f = j10;
    }
}
