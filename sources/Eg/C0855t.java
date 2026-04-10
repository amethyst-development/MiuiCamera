package Eg;

import af.InterfaceC1191h;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: Eg.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0855t<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R f2478a;
    public final InterfaceC0837h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lf.q<Throwable, R, InterfaceC1191h, We.s> f2479c;
    public final Object d;
    public final Throwable e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.q<? super java.lang.Throwable, ? super R, ? super af.h, We.s> */
    /* JADX WARN: Multi-variable type inference failed */
    public C0855t(R r10, InterfaceC0837h interfaceC0837h, lf.q<? super Throwable, ? super R, ? super InterfaceC1191h, We.s> qVar, Object obj, Throwable th2) {
        this.f2478a = r10;
        this.b = interfaceC0837h;
        this.f2479c = qVar;
        this.d = obj;
        this.e = th2;
    }

    public static C0855t a(C0855t c0855t, InterfaceC0837h interfaceC0837h, CancellationException cancellationException, int i10) {
        R r10 = c0855t.f2478a;
        if ((i10 & 2) != 0) {
            interfaceC0837h = c0855t.b;
        }
        InterfaceC0837h interfaceC0837h2 = interfaceC0837h;
        lf.q<Throwable, R, InterfaceC1191h, We.s> qVar = c0855t.f2479c;
        Object obj = c0855t.d;
        Throwable th2 = cancellationException;
        if ((i10 & 16) != 0) {
            th2 = c0855t.e;
        }
        c0855t.getClass();
        return new C0855t(r10, interfaceC0837h2, qVar, obj, th2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0855t)) {
            return false;
        }
        C0855t c0855t = (C0855t) obj;
        return kotlin.jvm.internal.l.a(this.f2478a, c0855t.f2478a) && kotlin.jvm.internal.l.a(this.b, c0855t.b) && kotlin.jvm.internal.l.a(this.f2479c, c0855t.f2479c) && kotlin.jvm.internal.l.a(this.d, c0855t.d) && kotlin.jvm.internal.l.a(this.e, c0855t.e);
    }

    public final int hashCode() {
        R r10 = this.f2478a;
        int iHashCode = (r10 == null ? 0 : r10.hashCode()) * 31;
        InterfaceC0837h interfaceC0837h = this.b;
        int iHashCode2 = (iHashCode + (interfaceC0837h == null ? 0 : interfaceC0837h.hashCode())) * 31;
        lf.q<Throwable, R, InterfaceC1191h, We.s> qVar = this.f2479c;
        int iHashCode3 = (iHashCode2 + (qVar == null ? 0 : qVar.hashCode())) * 31;
        Object obj = this.d;
        int iHashCode4 = (iHashCode3 + (obj == null ? 0 : obj.hashCode())) * 31;
        Throwable th2 = this.e;
        return iHashCode4 + (th2 != null ? th2.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f2478a + ", cancelHandler=" + this.b + ", onCancellation=" + this.f2479c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0019: CONSTRUCTOR 
      (r9v0 java.lang.Object)
      (wrap:Eg.h:?: TERNARY null = ((wrap:int:0x0000: ARITH (r13v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null Eg.h) : (r10v0 Eg.h))
      (wrap:lf.q<? super java.lang.Throwable, ? super java.lang.Object, ? super af.h, We.s>:?: CAST (lf.q<? super java.lang.Throwable, ? super java.lang.Object, ? super af.h, We.s>) (wrap:lf.q:?: TERNARY null = ((wrap:int:0x0008: ARITH (r13v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (null lf.q) : (r11v0 lf.q)))
      (wrap:java.lang.Object:?: CAST (java.lang.Object) (null java.lang.Object))
      (wrap:java.util.concurrent.CancellationException:?: TERNARY null = ((wrap:int:0x000f: ARITH (r13v0 int) & (16 int) A[WRAPPED]) != (0 int)) ? (null java.util.concurrent.CancellationException) : (r12v0 java.util.concurrent.CancellationException))
     A[MD:(R, Eg.h, lf.q<? super java.lang.Throwable, ? super R, ? super af.h, We.s>, java.lang.Object, java.lang.Throwable):void (m)] (LINE:7) call: Eg.t.<init>(java.lang.Object, Eg.h, lf.q, java.lang.Object, java.lang.Throwable):void type: THIS */
    public /* synthetic */ C0855t(Object obj, InterfaceC0837h interfaceC0837h, lf.q qVar, CancellationException cancellationException, int i10) {
        this(obj, (i10 & 2) != 0 ? null : interfaceC0837h, (lf.q<? super Throwable, ? super Object, ? super InterfaceC1191h, We.s>) ((i10 & 4) != 0 ? null : qVar), (Object) null, (i10 & 16) != 0 ? null : cancellationException);
    }
}
