package y2;

import A.C0576j;
import A3.C0739x;
import A3.J1;
import Bg.l;
import S3.g;
import V3.D0;
import V3.c1;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import f0.C2299a;
import java.util.ArrayList;
import java.util.Arrays;
import x3.C3615a;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements b, f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f30227a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f30228c;
    public int d;
    public ArrayList e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30229f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f30230g;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f30231a;

        static {
            e eVar = new e();
            eVar.f30227a = Wb.f.c("debug_composition_enable", false);
            eVar.b = 1111111;
            eVar.e = new ArrayList();
            eVar.f30230g = 1111111;
            eVar.f30228c = new c();
            f30231a = eVar;
        }
    }

    @Override // y2.f
    public final synchronized boolean Ae() {
        Log.d("SmartCompositionManager", "updateCurrentSmartCompositonIndex CompositionList=" + Arrays.toString(this.e.toArray()), new Object[0]);
        int iB = B(this.b, this.e);
        Log.d("SmartCompositionManager", "updateCurrentSmartCompositonIndex nextCompositionIndex=" + iB, new Object[0]);
        if (iB != 1111111 && iB != this.b) {
            this.b = iB;
            ((C2299a) Z.a.i().v(C2299a.class)).b = this.b;
            f.impl().ifPresent(new C3615a(1));
            return true;
        }
        return false;
    }

    public final int B(int i10, ArrayList arrayList) {
        int iIndexOf;
        if (this.f30227a) {
            g.impl().ifPresent(new C0739x(this, 27));
        }
        if (arrayList.size() <= 0) {
            return i10;
        }
        if (arrayList.size() != 1 && (iIndexOf = arrayList.indexOf(Integer.valueOf(i10))) >= 0) {
            int i11 = iIndexOf + 1;
            int i12 = i11 <= arrayList.size() - 1 ? i11 : 0;
            int iIntValue = ((Integer) arrayList.get(i12)).intValue();
            return iIntValue == i10 ? B(i12, arrayList) : iIntValue;
        }
        return ((Integer) arrayList.get(0)).intValue();
    }

    @Override // y2.f
    public final synchronized void Je() {
        this.b = 1111111;
        this.e.clear();
        rh(false);
        ((C2299a) Z.a.i().v(C2299a.class)).b = this.b;
        if (this.f30230g != 1111111) {
            this.f30230g = 1111111;
        }
    }

    @Override // y2.b
    public final synchronized void m(ArrayList arrayList) {
        final int i10 = R.string.gm5;
        final boolean z4 = false;
        if (arrayList != null) {
            if (!arrayList.isEmpty()) {
                int iIntValue = ((Integer) arrayList.get(0)).intValue();
                int i11 = this.f30230g;
                if (iIntValue == i11) {
                    return;
                }
                if (i11 != iIntValue) {
                    this.f30230g = iIntValue;
                }
                if (iIntValue == 0 && !this.e.isEmpty()) {
                    l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: y2.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            c1.impl().ifPresent(new J1(z4, i10, 2));
                        }
                    });
                    return;
                }
                if (iIntValue == -3) {
                    i10 = R.string.gm6;
                } else if (iIntValue != -2) {
                    i10 = -1;
                    if (iIntValue == -1) {
                        i10 = R.string.gm8;
                    } else if (iIntValue == 0) {
                        i10 = R.string.gm7;
                    }
                }
                if (i10 > 0) {
                    final boolean z7 = true;
                    l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: y2.d
                        @Override // java.lang.Runnable
                        public final void run() {
                            c1.impl().ifPresent(new J1(z7, i10, 2));
                        }
                    });
                }
                G4.a.e("attr_ai_stencil", String.valueOf(iIntValue), "click", "icon");
                return;
            }
        }
        if (this.f30230g != 1111111) {
            this.f30230g = 1111111;
        }
        l.u(CameraSchedulers.sMainThreadScheduler, new Runnable() { // from class: y2.d
            @Override // java.lang.Runnable
            public final void run() {
                c1.impl().ifPresent(new J1(z4, i10, 2));
            }
        });
    }

    @Override // y2.b
    public final synchronized void n(ArrayList arrayList) {
        C2299a c2299a = (C2299a) Z.a.i().v(C2299a.class);
        if (arrayList != null && arrayList.size() > 0) {
            if (this.e.size() > 0) {
                synchronized (this) {
                    if (!this.f30229f) {
                        this.e.clear();
                        this.e.addAll(arrayList);
                    }
                }
                return;
            }
            this.e.clear();
            this.e.addAll(arrayList);
            int iB = B(this.b, this.e);
            this.b = iB;
            c2299a.b = iB;
            Log.d("SmartCompositionManager", "updateSmartCompositionFromASD firstDetectIndex=" + iB, new Object[0]);
            l.u(CameraSchedulers.sMainThreadScheduler, new Be.d(11, this, String.valueOf(iB)));
        }
    }

    @Override // y2.f
    public final void q8() {
        c cVar = this.f30228c;
        if (cVar == null || cVar.f30225c.size() <= 0 || cVar.b.size() <= 0) {
            cVar.a();
            ((C2299a) Z.a.i().v(C2299a.class)).l(cVar.b, cVar.f30225c);
        }
    }

    @Override // S3.a
    public final void registerProtocol() {
        g.a.f8386a.a(f.class, this);
    }

    @Override // y2.f
    public final synchronized void rh(boolean z4) {
        this.f30229f = z4;
        Log.d("SmartCompositionManager", "setSmartCompositionRefreshing: " + z4, new Object[0]);
    }

    @Override // y2.b
    public final boolean s() {
        return v.s(this.d) && !((Boolean) D0.impl().map(new C0576j(0)).orElse(Boolean.FALSE)).booleanValue();
    }

    @Override // S3.a
    public final void unRegisterProtocol() {
        g.a.f8386a.b(f.class, this);
    }
}
