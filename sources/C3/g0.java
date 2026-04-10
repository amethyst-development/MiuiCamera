package C3;

import A.C0558f1;
import A.C0563g1;
import A.P0;
import A3.C0680f;
import P5.C0996g;
import V3.c1;
import androidx.annotation.NonNull;
import com.android.camera.features.mode.portrait.PortraitModule;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends B3.j<PortraitModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0996g f1477h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1479j;

    @JacocoIgnore(ignore = false, key = "isSupportQvgaLux", type = 2)
    public static void t(PortraitModule portraitModule, boolean z4) {
        if (z4) {
            c1.impl().ifPresent(new C0563g1(20));
            portraitModule.updatePortraitSingleBokeh(false);
        } else {
            c1.impl().ifPresent(new P0(16));
            portraitModule.updatePortraitSingleBokeh(true);
        }
    }

    @Override // B3.d
    public final void a() {
    }

    @Override // B3.d
    public final void b() {
        if (o()) {
            C0996g c0996g = this.f1477h;
            if (c0996g == null || !c0996g.B0(d6.I.f20738O.b())) {
                int i10 = this.f1476g;
                if (i10 == 0) {
                    c1.impl().ifPresent(new C0680f(13));
                    return;
                } else {
                    if (i10 == 1) {
                        c1.impl().ifPresent(new C0558f1(20));
                        return;
                    }
                    return;
                }
            }
            int i11 = this.f1479j;
            if (i11 > 0 && i11 < 2) {
                t((PortraitModule) this.f1067a, this.f1478i <= 0);
            } else {
                t((PortraitModule) this.f1067a, i11 <= 0);
                this.f1478i = this.f1479j;
            }
        }
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "QvgaMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        this.f1477h = this.b;
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.j4() && Z.a.f().I();
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(d6.I.f20735N.a());
        n(d6.I.f20738O.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1476g = ((Integer) r(0, 1)).intValue();
        this.f1479j = ((Integer) r(1, 255)).intValue();
    }
}
