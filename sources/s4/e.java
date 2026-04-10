package s4;

import A.C0628t2;
import A.RunnableC0648x2;
import A3.C0739x;
import V3.e1;
import V3.j1;
import com.android.camera.data.data.l;
import com.android.camera.data.data.s;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.seekbar.TimerBurstSeekBar;
import com.xiaomi.microfilm.dualcam.mode.m;
import l5.C2883c;
import p5.InterfaceC3137c;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements InterfaceC3137c, l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f28225a;
    public volatile boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile boolean f28226c;
    public String e;
    public volatile boolean d = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28227f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28228g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28229h = 3;

    public e() {
        c cVar = new c();
        this.f28225a = cVar;
        int iD = s.d();
        int iC = s.c();
        cVar.f28223a = iD;
        cVar.b = iC;
    }

    public static boolean d(int i10) {
        return (i10 == 163 || i10 == 167) && !C3290b.Z();
    }

    @Override // p5.InterfaceC3137c
    public final void G6(TimerBurstSeekBar timerBurstSeekBar, float f10, int i10, int i11) {
        int id2 = timerBurstSeekBar.getId();
        int i12 = Aa.a.csb_interval;
        c cVar = this.f28225a;
        if (id2 == i12) {
            int[] iArr = X.i.b;
            if (iArr[0] <= i10 && i10 <= iArr[1]) {
                cVar.b = i10;
                s.h(i10);
                Z.a.i().n(f10, "pref_camera_timer_burst_type_".concat("pref_camera_timer_burst_interval"));
                LogU.i("TimerBurstController", "setIntervalTimer: " + i10);
            }
            if (C0628t2.f402f.d) {
                timerBurstSeekBar.postDelayed(new RunnableC0648x2(timerBurstSeekBar, 28), 500L);
            }
        } else if (timerBurstSeekBar.getId() == Aa.a.csb_count) {
            int[] iArr2 = X.i.f9982a;
            if ((iArr2[0] <= i10 && i10 <= iArr2[1]) || 214748364 == i10) {
                int i13 = i10 * 10;
                cVar.f28223a = i13;
                s.i(i10);
                Z.a.i().n(f10, "pref_camera_timer_burst_type_".concat("pref_camera_timer_burst_total_count"));
                LogU.i("TimerBurstController", "setTotalCount: " + i13);
            }
            int i14 = this.f28229h;
            if (i14 != i10 && (i14 == 214748364 || i10 == 214748364)) {
                j1.impl().ifPresent(new C2883c(2));
            }
            this.f28229h = i10;
            if (C0628t2.f402f.d) {
                timerBurstSeekBar.postDelayed(new d(timerBurstSeekBar, 0), 500L);
            }
        }
        e1.impl().ifPresent(new m(8));
    }

    public final int a() {
        return (s.d() - this.f28225a.f28223a) + 1;
    }

    public final boolean b() {
        return this.f28226c && this.f28225a.f28223a > 0;
    }

    public final boolean c() {
        return s.d() == 2147483640;
    }

    @Override // com.android.camera.data.data.l
    public final void clear(Object obj) {
        e(false, true);
    }

    public final void e(boolean z4, boolean z7) {
        this.f28226c = z4;
        T3.a.impl().ifPresent(new C0739x(this, 25));
        Log.d("TimerBurstController", "setInTimerBurstShotting: " + z4, new Object[0]);
        this.b = false;
        if (this.f28226c) {
            return;
        }
        this.d = false;
        this.f28226c = false;
        if (z7) {
            j1.impl().ifPresent(new C2883c(2));
        }
        this.f28225a.f28223a = s.d();
        this.e = null;
        this.f28227f = -1;
        this.f28228g = -1;
    }
}
