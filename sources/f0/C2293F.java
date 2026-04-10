package f0;

import P5.C0998h;
import androidx.annotation.NonNull;
import defpackage.C0491;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: renamed from: f0.F, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2293F extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21761a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21762c;

    public final int g() {
        e0.q qVarF = Z.a.f();
        this.mCurrentMode = qVarF.B(qVarF.f21573r);
        this.f21761a = 0;
        this.b = com.android.camera.data.data.m.a();
        if (C3290b.Z()) {
            this.f21761a = 4;
        } else if (this.mCurrentMode == 171 && com.android.camera.data.data.v.c0()) {
            this.f21761a = 64;
        } else if (Z.a.f().O()) {
            C3593b c3593b = C3593b.C0436b.f29857a;
            if (c3593b.e.Q0() != C0491.a.d) {
                int i10 = this.mCurrentMode;
                if (i10 == 227 || i10 == 180) {
                    this.f21761a = 32;
                } else {
                    boolean zX1 = C0998h.x1();
                    C0491 c0491 = c3593b.e;
                    if (zX1 || (C0998h.J1() && com.android.camera.data.data.m.a() == 3)) {
                        if (c3593b.i0() && c0491.V2()) {
                            this.f21761a |= 4;
                        } else {
                            this.f21761a |= 2;
                        }
                        if (Z.a.f().I()) {
                            if (C0998h.J1()) {
                                this.f21761a |= 16;
                            } else {
                                this.f21761a |= 8;
                            }
                        }
                    } else if (C0998h.x1() || (C0998h.J1() && com.android.camera.data.data.m.a() == 4)) {
                        if (c3593b.i0() && c0491.V2()) {
                            this.f21761a |= 4;
                        } else {
                            this.f21761a |= 2;
                        }
                        if (!Z.a.f().I()) {
                            c0491.getClass();
                        } else if (C0998h.J1()) {
                            this.f21761a |= 16;
                        } else {
                            this.f21761a |= 8;
                        }
                    } else {
                        this.f21761a = 4;
                    }
                }
            }
        }
        return this.f21761a;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "CompnentFNumberAdjust";
    }
}
