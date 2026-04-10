package Fg;

import Eg.C0843k;
import Eg.I0;
import Eg.X;
import Eg.Z;
import Eg.p0;
import Eg.x0;
import Jg.p;
import af.InterfaceC1191h;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f2954a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2955c;
    public final f d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public f(Handler handler, String str, boolean z4) {
        this.f2954a = handler;
        this.b = str;
        this.f2955c = z4;
        this.d = z4 ? this : new f(handler, str, true);
    }

    @Override // Eg.C
    public final void dispatch(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        if (this.f2954a.post(runnable)) {
            return;
        }
        n(interfaceC1191h, runnable);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.f2954a == this.f2954a && fVar.f2955c == this.f2955c) {
                return true;
            }
        }
        return false;
    }

    @Override // Eg.O
    public final void h(long j10, C0843k c0843k) {
        e eVar = new e(c0843k, this);
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f2954a.postDelayed(eVar, j10)) {
            c0843k.u(new d(0, this, eVar));
        } else {
            n(c0843k.e, eVar);
        }
    }

    public final int hashCode() {
        return (this.f2955c ? 1231 : 1237) ^ System.identityHashCode(this.f2954a);
    }

    @Override // Eg.C
    public final boolean isDispatchNeeded(InterfaceC1191h interfaceC1191h) {
        return (this.f2955c && l.a(Looper.myLooper(), this.f2954a.getLooper())) ? false : true;
    }

    @Override // Fg.g, Eg.O
    public final Z j(long j10, final I0 i02, InterfaceC1191h interfaceC1191h) {
        if (j10 > 4611686018427387903L) {
            j10 = 4611686018427387903L;
        }
        if (this.f2954a.postDelayed(i02, j10)) {
            return new Z() { // from class: Fg.c
                @Override // Eg.Z
                public final void dispose() {
                    this.f2950a.f2954a.removeCallbacks(i02);
                }
            };
        }
        n(interfaceC1191h, i02);
        return x0.f2492a;
    }

    @Override // Fg.g
    public final g k() {
        return this.d;
    }

    public final void n(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        p0 p0Var = (p0) interfaceC1191h.get(p0.a.f2475a);
        if (p0Var != null) {
            p0Var.a(cancellationException);
        }
        Lg.c cVar = X.f2441a;
        Lg.b.f5006a.dispatch(interfaceC1191h, runnable);
    }

    @Override // Fg.g, Eg.C
    public final String toString() {
        g gVarK;
        String str;
        Lg.c cVar = X.f2441a;
        g gVar = p.f4119a;
        if (this == gVar) {
            str = "Dispatchers.Main";
        } else {
            try {
                gVarK = gVar.k();
            } catch (UnsupportedOperationException unused) {
                gVarK = null;
            }
            str = this == gVarK ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.b;
        if (string == null) {
            string = this.f2954a.toString();
        }
        return this.f2955c ? androidx.concurrent.futures.a.g(string, ".immediate") : string;
    }

    public f(Handler handler) {
        this(handler, null, false);
    }
}
