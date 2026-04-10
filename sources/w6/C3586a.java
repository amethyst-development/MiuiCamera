package w6;

import A.N;
import android.annotation.TargetApi;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import w6.C3587b;

/* JADX INFO: renamed from: w6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@TargetApi(16)
public final class C3586a extends A5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Choreographer f29829c;
    public final ChoreographerFrameCallbackC0435a d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f29830f;

    /* JADX INFO: renamed from: w6.a$a, reason: collision with other inner class name */
    public class ChoreographerFrameCallbackC0435a implements Choreographer.FrameCallback {
        public ChoreographerFrameCallbackC0435a() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            double d;
            Iterator it;
            C3586a c3586a;
            C3590e c3590e;
            CopyOnWriteArraySet copyOnWriteArraySet;
            CopyOnWriteArraySet copyOnWriteArraySet2;
            long j11;
            double d10;
            C3587b.a aVar;
            C3587b.a aVar2;
            boolean z4;
            boolean z7;
            boolean z10;
            C3586a c3586a2 = C3586a.this;
            if (!c3586a2.e || ((C3590e) c3586a2.b) == null) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            C3590e c3590e2 = (C3590e) c3586a2.b;
            double d11 = jUptimeMillis - c3586a2.f29830f;
            CopyOnWriteArraySet copyOnWriteArraySet3 = c3590e2.d;
            Iterator it2 = copyOnWriteArraySet3.iterator();
            while (it2.hasNext()) {
                ((InterfaceC3591f) it2.next()).b();
            }
            CopyOnWriteArraySet copyOnWriteArraySet4 = c3590e2.b;
            Iterator it3 = copyOnWriteArraySet4.iterator();
            while (it3.hasNext()) {
                C3587b c3587b = (C3587b) it3.next();
                if (c3587b.a() && c3587b.f29836g) {
                    copyOnWriteArraySet4.remove(c3587b);
                } else {
                    double d12 = d11 / 1000.0d;
                    boolean zA = c3587b.a();
                    if (!zA || !c3587b.f29836g) {
                        if (d12 > 0.064d) {
                            d12 = 0.064d;
                        }
                        c3587b.f29838i += d12;
                        C3588c c3588c = c3587b.f29833a;
                        double d13 = c3588c.b;
                        C3587b.a aVar3 = c3587b.f29834c;
                        double d14 = d11;
                        double d15 = aVar3.f29840a;
                        double d16 = aVar3.b;
                        C3587b.a aVar4 = c3587b.e;
                        d = d14;
                        it = it3;
                        c3586a = c3586a2;
                        c3590e = c3590e2;
                        copyOnWriteArraySet = copyOnWriteArraySet3;
                        copyOnWriteArraySet2 = copyOnWriteArraySet4;
                        double d17 = aVar4.f29840a;
                        j11 = jUptimeMillis;
                        double d18 = aVar4.b;
                        double d19 = d15;
                        double d20 = d16;
                        while (true) {
                            d10 = c3587b.f29838i;
                            aVar = aVar3;
                            aVar2 = c3587b.d;
                            if (d10 < 0.001d) {
                                break;
                            }
                            double d21 = d10 - 0.001d;
                            c3587b.f29838i = d21;
                            if (d21 < 0.001d) {
                                aVar2.f29840a = d19;
                                aVar2.b = d20;
                            }
                            double d22 = c3587b.f29835f;
                            double d23 = c3588c.f29842a;
                            double d24 = ((d22 - d17) * d13) - (d23 * d20);
                            double dC = N.c(d20, 0.001d, 0.5d, d19);
                            double dC2 = N.c(d24, 0.001d, 0.5d, d20);
                            double d25 = ((d22 - dC) * d13) - (d23 * dC2);
                            double dC3 = N.c(dC2, 0.001d, 0.5d, d19);
                            double dC4 = N.c(d25, 0.001d, 0.5d, d20);
                            double d26 = ((d22 - dC3) * d13) - (d23 * dC4);
                            double d27 = (dC4 * 0.001d) + d19;
                            double d28 = (d26 * 0.001d) + d20;
                            d19 = ((((dC2 + dC4) * 2.0d) + d20 + d28) * 0.16666666666666666d * 0.001d) + d19;
                            d20 = ((((d25 + d26) * 2.0d) + d24 + (((d22 - d27) * d13) - (d23 * d28))) * 0.16666666666666666d * 0.001d) + d20;
                            d17 = d27;
                            d18 = d28;
                            aVar3 = aVar;
                        }
                        aVar4.f29840a = d17;
                        aVar4.b = d18;
                        aVar.f29840a = d19;
                        aVar.b = d20;
                        if (d10 > 0.0d) {
                            double d29 = d10 / 0.001d;
                            double d30 = 1.0d - d29;
                            aVar.f29840a = (aVar2.f29840a * d30) + (d19 * d29);
                            aVar.b = (aVar2.b * d30) + (d20 * d29);
                        }
                        if (c3587b.a()) {
                            if (d13 > 0.0d) {
                                aVar.f29840a = c3587b.f29835f;
                            } else {
                                c3587b.f29835f = aVar.f29840a;
                            }
                            if (0.0d != aVar.b) {
                                aVar.b = 0.0d;
                                c3587b.f29839j.a(c3587b.b);
                            }
                            z4 = true;
                        } else {
                            z4 = zA;
                        }
                        if (c3587b.f29836g) {
                            c3587b.f29836g = false;
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z4) {
                            c3587b.f29836g = true;
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        for (InterfaceC3589d interfaceC3589d : c3587b.f29837h) {
                            if (z7) {
                                interfaceC3589d.getClass();
                            }
                            interfaceC3589d.b(c3587b);
                            if (z10) {
                                interfaceC3589d.a(c3587b);
                            }
                        }
                    }
                    jUptimeMillis = j11;
                    c3586a2 = c3586a;
                    c3590e2 = c3590e;
                    copyOnWriteArraySet3 = copyOnWriteArraySet;
                    copyOnWriteArraySet4 = copyOnWriteArraySet2;
                    d11 = d;
                    it3 = it;
                }
                c3586a = c3586a2;
                j11 = jUptimeMillis;
                c3590e = c3590e2;
                d = d11;
                copyOnWriteArraySet = copyOnWriteArraySet3;
                copyOnWriteArraySet2 = copyOnWriteArraySet4;
                it = it3;
                jUptimeMillis = j11;
                c3586a2 = c3586a;
                c3590e2 = c3590e;
                copyOnWriteArraySet3 = copyOnWriteArraySet;
                copyOnWriteArraySet4 = copyOnWriteArraySet2;
                d11 = d;
                it3 = it;
            }
            C3586a c3586a3 = c3586a2;
            long j12 = jUptimeMillis;
            CopyOnWriteArraySet copyOnWriteArraySet5 = copyOnWriteArraySet3;
            if (copyOnWriteArraySet4.isEmpty()) {
                c3590e2.e = true;
            }
            Iterator it4 = copyOnWriteArraySet5.iterator();
            while (it4.hasNext()) {
                ((InterfaceC3591f) it4.next()).a();
            }
            if (c3590e2.e) {
                C3586a c3586a4 = c3590e2.f29844c;
                c3586a4.e = false;
                c3586a4.f29829c.removeFrameCallback(c3586a4.d);
            }
            c3586a3.f29830f = j12;
            c3586a3.f29829c.postFrameCallback(c3586a3.d);
        }
    }

    public C3586a(Choreographer choreographer) {
        super(5, false);
        this.f29829c = choreographer;
        this.d = new ChoreographerFrameCallbackC0435a();
    }
}
