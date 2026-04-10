package Yb;

import Ui.j;
import android.view.View;
import android.view.animation.Interpolator;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10298a;
    public final Interpolator b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f10299c;
    public final View[] d;

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0010: CONSTRUCTOR 
      (wrap:long:0x0006: TERNARY null = ((wrap:int:0x0000: ARITH (r11v0 int) & (1 int) A[WRAPPED]) != (0 int)) ? (300 long) : (r7v0 long))
      (wrap:Ui.j:?: TERNARY null = ((wrap:int:0x0007: ARITH (r11v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null Ui.j) : (r9v0 Ui.j))
      (wrap:Yb.b:?: CAST (Yb.b) (null Yb.b))
      (r10v0 android.view.View[])
     A[MD:(long, android.view.animation.Interpolator, Yb.b, android.view.View[]):void VARARG (m), VARARG_CALL] (LINE:1) call: Yb.a.<init>(long, android.view.animation.Interpolator, Yb.b, android.view.View[]):void type: THIS */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ a(long j10, j jVar, View[] viewArr, int i10) {
        this((i10 & 1) != 0 ? 300L : j10, (i10 & 2) != 0 ? null : jVar, (b) null, viewArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public a(long j10, Interpolator interpolator, b bVar, View... views) {
        l.f(views, "views");
        this.f10298a = j10;
        this.b = interpolator;
        this.f10299c = bVar;
        this.d = views;
    }
}
