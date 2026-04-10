package b0;

import A.C0594m2;
import P5.C0996g;
import P5.C0998h;
import androidx.annotation.StringRes;
import androidx.core.math.MathUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.firebase.crashlytics.internal.common.IdManager;
import f0.C2308j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: b0.m0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1311m0 extends C2308j {

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f11301s0;

    public C1311m0(W0 w02) {
        super(null);
        this.mParentDataItem = w02;
    }

    public static void J(ArrayList arrayList) {
        String str = X.a.b;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = str;
        dVar.f12802n = "AUTO";
        arrayList.add(dVar);
    }

    @Override // f0.C2308j
    public final void A(int i10) {
        int i11 = this.f21870k0;
        if (i11 == 1) {
            this.f21863h = C0594m2.g(new StringBuilder(), "", this.f21869k);
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                this.f21863h = IdManager.DEFAULT_VERSION_NAME;
                return;
            } else if (i10 == 164 || i10 == 167 || i10 == 180) {
                this.f21863h = "-1.0";
                return;
            } else {
                this.f21863h = C0594m2.g(new StringBuilder(), "", this.f21875n);
                return;
            }
        }
        if (i10 != 164 && i10 != 167 && i10 != 180) {
            this.f21863h = C0594m2.g(new StringBuilder(), "", this.f21871l);
            return;
        }
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (!d02.f11192h) {
            this.f21863h = "-1.0";
            return;
        }
        if (d02.j() || d02.k()) {
            this.f21863h = "-1.0";
        } else if (d02.i()) {
            this.f21863h = C0594m2.g(new StringBuilder(), "", this.f21871l);
        } else {
            this.f21863h = "-1.0";
        }
    }

    @Override // f0.C2308j
    public final void B() {
        this.f21857d0 = C0998h.u1(F3.f.T().O(F3.f.T().x()));
    }

    @Override // f0.C2308j
    public final boolean D() {
        if (this.mCurrentMode == 169) {
            return !this.f21877o && super.D();
        }
        if (!this.f21860f0) {
            return super.D();
        }
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (d02.f11192h) {
            if (this.f21877o || !E() || d02.k()) {
                return false;
            }
        } else if (this.f21877o || !E()) {
            return false;
        }
        return true;
    }

    @Override // f0.C2308j
    public final boolean E() {
        e0.q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (iB == 167 || iB == 180 || iB == 164) {
            return ((C1336z0) Z.a.a().v(C1336z0.class)).getComponentValue(iB).equals("wide");
        }
        if (iB == 169) {
            return super.E();
        }
        return false;
    }

    @Override // f0.C2308j
    public final boolean F(float f10) {
        return this.mCurrentMode == 169 ? super.F(f10) : E();
    }

    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;)V */
    @Override // f0.C2308j, com.android.camera.data.data.p
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public final void c(com.android.camera.data.data.t tVar) {
        super.c(tVar);
        this.f11301s0 = !D();
    }

    @Override // f0.C2308j
    public final void I(int i10, String str) {
        boolean z4 = false;
        this.f21876n0 = E() && "-1.0".equals(str);
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (d02.f11192h) {
            this.f21876n0 = (this.f21876n0 && d02.j()) || d02.k();
        }
        Float f10 = this.f21880p0;
        if (f10 == null || Float.compare(f10.floatValue(), 0.0f) == 0 || Float.compare(this.f21880p0.floatValue(), -1.0f) == 0) {
            this.f21880p0 = Float.valueOf(v());
        }
        if (!this.f21876n0 && G(str)) {
            z4 = true;
        }
        this.f21878o0 = z4;
    }

    @Override // f0.C2308j, com.android.camera.data.data.r
    public final String b(int i10) {
        return "F" + u(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
    
        if (r5 <= r4[r4.length - 1]) goto L41;
     */
    @Override // f0.C2308j, com.android.camera.data.data.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean checkValueValid(int i10, String str) {
        if (!this.f21872l0) {
            Log.d("ComponentManuallyAperture", "unsupported Variable aperture", new Object[0]);
            return true;
        }
        if (this.mItems == null || this.mItems.size() == 0) {
            return false;
        }
        if (!C()) {
            float f10 = Float.parseFloat(str);
            if (f10 != -1.0f) {
                float[] fArr = this.f21855c;
                if (f10 >= fArr[0]) {
                }
            }
            return true;
        }
        Iterator<com.android.camera.data.data.d> it = this.mItems.iterator();
        while (it.hasNext()) {
            if (str.equals(it.next().f12804p)) {
                return true;
            }
        }
        if ((i10 == 163 || i10 == 186 || (i10 == 167 && !com.android.camera.data.data.j.X())) && str.equals(X.a.b)) {
            return true;
        }
        if (C2308j.f21847r0) {
            Log.d("ComponentManuallyAperture", "checkValueValid: invalid value!", new Object[0]);
        }
        return false;
    }

    @Override // f0.C2308j, com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.f11301s0;
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentNextValue(int i10, boolean z4) {
        int i11;
        float f10 = Float.parseFloat(getComponentValue(i10));
        ArrayList arrayList = this.f21882q0;
        if (arrayList.contains(Float.valueOf(f10))) {
            int iIndexOf = arrayList.indexOf(Float.valueOf(f10));
            i11 = z4 ? iIndexOf + 1 : iIndexOf - 1;
        } else {
            int i12 = 0;
            while (true) {
                if (i12 >= arrayList.size() - 1) {
                    i12 = -1;
                    break;
                }
                if (((Float) arrayList.get(i12)).floatValue() < f10 && ((Float) arrayList.get(i12 + 1)).floatValue() > f10) {
                    break;
                }
                i12++;
            }
            if (z4) {
                i12++;
            }
            i11 = i12;
        }
        int iClamp = MathUtils.clamp(i11, -1, arrayList.size() - 1);
        return iClamp == -1 ? "-1.0" : String.valueOf(arrayList.get(iClamp));
    }

    @Override // f0.C2308j, com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.parameter_aperture_title;
    }

    @Override // com.android.camera.data.data.c
    @StringRes
    @JacocoForceIgnore
    public final int getDefaultValueDisplayString(int i10) {
        return O9.f.pref_camera_aperture_entry_auto_abbr;
    }

    @Override // f0.C2308j, com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_aperture_title_abbr;
    }

    @Override // f0.C2308j, com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 == 164) {
            D0 d02 = (D0) Z.a.a().v(D0.class);
            return (d02.f11192h && !d02.j() && d02.i()) ? "pref_cinemaster_camera_pro_video_aperture_priority_aperture_key" : "pref_cinemaster_camera_pro_video_aperture_key";
        }
        if (i10 == 167) {
            if (C()) {
                return com.android.camera.data.data.j.X() ? "pref_camera_pro_ultrapixelon_aperture_key" : "pref_camera_pro_aperture_key";
            }
            D0 d03 = (D0) Z.a.a().v(D0.class);
            return (d03.f11192h && !d03.j() && d03.i()) ? "pref_camera_pro_aperture_priority_aperture_key" : "pref_camera_pro_aperture_key";
        }
        if (i10 == 169) {
            return "pref_fastmotion_camera_pro_video_aperture_key";
        }
        if (i10 != 180) {
            return "pref_camera_aperture_retain_key";
        }
        D0 d04 = (D0) Z.a.a().v(D0.class);
        return (d04.f11192h && !d04.j() && d04.i()) ? "pref_camera_pro_video_aperture_priority_aperture_key" : "pref_camera_pro_video_aperture_key";
    }

    @Override // f0.C2308j, com.android.camera.data.data.c
    public final String getValueDisplayStringNotFromResource(int i10) {
        return b(i10);
    }

    @Override // f0.C2308j
    public final void j(ArrayList arrayList) {
        for (float f10 : this.f21855c) {
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = f10 + "";
            dVar.f12802n = C2308j.q(f10);
            arrayList.add(dVar);
        }
    }

    @Override // f0.C2308j
    public final void k(ArrayList arrayList) {
        for (float f10 : this.f21855c) {
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = f10 + "";
            dVar.f12802n = C2308j.q(f10);
            arrayList.add(dVar);
        }
    }

    @Override // f0.C2308j
    public final boolean l() {
        int i10 = this.f21870k0;
        if (i10 != 2 && i10 != 3) {
            return super.l();
        }
        float[] fArr = this.f21855c;
        if (fArr == null || fArr.length <= 1) {
            return false;
        }
        this.f21871l = fArr[0];
        return true;
    }

    @Override // f0.C2308j
    public final List<com.android.camera.data.data.d> n(int i10) {
        ArrayList arrayList = new ArrayList();
        int i11 = this.f21865i;
        if (i11 != 0) {
            if (i11 == 1) {
                J(arrayList);
                j(arrayList);
            } else if (i11 == 2) {
                j(arrayList);
            } else if (i11 == 3) {
                k(arrayList);
            } else if (i11 == 4) {
                J(arrayList);
                k(arrayList);
            }
        } else if (C2308j.f21847r0) {
            Log.d("ComponentManuallyAperture", androidx.concurrent.futures.a.e(i10, " is not support adjust Aperture"), new Object[0]);
        }
        return arrayList;
    }

    @Override // f0.C2308j, com.android.camera.data.data.c
    public final void reset(int i10) {
        if (((D0) Z.a.a().v(D0.class)).l()) {
            z(i10);
            y(i10);
            T9.a aVar = this.mParentDataItem;
            aVar.f();
            if (i10 == 164) {
                aVar.q("pref_cinemaster_camera_pro_video_aperture_key", X.a.b);
                aVar.q("pref_cinemaster_camera_pro_video_aperture_priority_aperture_key", "1.42");
                aVar.b();
            } else if (i10 == 167) {
                aVar.q("pref_camera_pro_aperture_key", X.a.b);
                aVar.q("pref_camera_pro_aperture_priority_aperture_key", "1.42");
                aVar.b();
            } else if (i10 != 180) {
                super.reset(i10);
            } else {
                aVar.q("pref_camera_pro_video_aperture_key", X.a.b);
                aVar.q("pref_camera_pro_video_aperture_priority_aperture_key", "1.42");
                aVar.b();
            }
        } else {
            super.reset(i10);
        }
        I(i10, getDefaultValue(i10));
    }

    @Override // f0.C2308j, com.android.camera.data.data.c
    public final void resetComponentValue(int i10) {
        setComponentValue(i10, getDefaultValue(i10));
    }

    @Override // com.android.camera.data.data.c
    public final void setComponentValue(int i10, String str) {
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (d02.f11192h && d02.k()) {
            str = X.a.b;
        }
        super.setComponentValue(i10, str);
    }

    @Override // f0.C2308j
    public final float u(int i10) {
        Float f10;
        if (this.f21876n0 && (f10 = this.f21880p0) != null) {
            return f10.floatValue();
        }
        float fU = super.u(i10);
        Float fValueOf = Float.valueOf(fU);
        if (Float.compare(fU, 0.0f) == 0) {
            fValueOf = Float.valueOf(v());
        } else if (Float.compare(fU, -1.0f) == 0) {
            fValueOf = s();
        }
        return fValueOf.floatValue();
    }

    @Override // f0.C2308j
    public final void x(C0996g c0996g) {
        int i10 = this.f21870k0;
        if (i10 == 2 || i10 == 3) {
            this.f21855c = C0998h.e(c0996g);
        } else {
            super.x(c0996g);
        }
    }

    @Override // f0.C2308j
    public final void z(int i10) {
        int i11 = this.f21870k0;
        int i12 = 0;
        if (i11 == 1) {
            if (i10 != 164) {
                if (i10 == 167) {
                    byte[] bArr = this.d;
                    int length = bArr.length;
                    while (true) {
                        if (i12 >= length) {
                            break;
                        }
                        if (bArr[i12] != 0) {
                            i12++;
                        } else if (!com.android.camera.data.data.j.X()) {
                            this.f21865i = 1;
                            return;
                        }
                    }
                    this.f21865i = 2;
                    return;
                }
                if (i10 != 169 && i10 != 180) {
                    this.f21865i = 0;
                    return;
                }
            }
            this.f21865i = 2;
            return;
        }
        int i13 = 3;
        if (i11 == 2 || i11 == 3) {
            if (i10 != 164 && i10 != 167) {
                if (i10 == 169) {
                    this.f21865i = 3;
                    return;
                } else if (i10 != 180) {
                    this.f21865i = 0;
                    return;
                }
            }
            D0 d02 = (D0) Z.a.a().v(D0.class);
            if (d02.f11192h) {
                if (d02.i()) {
                    this.f21865i = 3;
                    return;
                } else {
                    this.f21865i = 4;
                    return;
                }
            }
            byte[] bArr2 = this.d;
            int length2 = bArr2.length;
            while (true) {
                if (i12 >= length2) {
                    break;
                }
                if (bArr2[i12] == 0) {
                    i13 = 4;
                    break;
                }
                i12++;
            }
            this.f21865i = i13;
        }
    }
}
