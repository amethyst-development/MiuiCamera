package f0;

import A.C0542c0;
import A.C0644w3;
import P5.C0996g;
import P5.C0998h;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import f0.w0;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class e0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21827a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Boolean f21828c;
    public float[] d;
    public float[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f21829f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f21830g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f21831h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Float f21832i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f21833j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f21834k;

    public static int j(int i10, int i11) {
        boolean z4 = C3593b.f29847h;
        SparseArray<Integer[]> sparseArrayD6 = C3593b.C0436b.f29857a.e.d6();
        if (sparseArrayD6.size() == 0) {
            return 0;
        }
        Integer[] numArr = sparseArrayD6.get(i10);
        if ((i10 == 175 && Z.a.i().B()) || numArr == null) {
            return 0;
        }
        for (Integer num : numArr) {
            int iIntValue = num.intValue();
            if ((iIntValue & i11) == i11) {
                return iIntValue & 7;
            }
        }
        return 0;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(w0.a aVar) {
        boolean z4;
        C0996g c0996gO;
        boolean z7 = true;
        w0.a aVar2 = aVar;
        this.mCapabilities = aVar2.f12822c;
        this.b = aVar2.b == 1;
        this.mCurrentMode = aVar2.f12821a;
        this.f21833j = false;
        int i10 = 8;
        if (!C3290b.Z() || this.b) {
            this.d = C0998h.n0(this.mCapabilities);
        } else {
            float[] fArrN0 = C0998h.n0(F3.f.T().U());
            this.d = fArrN0;
            if (fArrN0.length == 0) {
                int i11 = this.mCurrentMode;
                if (this.b) {
                    i10 = 16;
                } else if (C3290b.Z()) {
                    i10 = 32;
                }
                this.f21827a = j(i11, i10);
                l();
                return;
            }
        }
        if (this.f21828c == null) {
            boolean z10 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.z3()) {
                if (C0998h.n0(F3.f.T().S()).length == 0) {
                    F3.f fVarT = F3.f.T();
                    synchronized (fVarT) {
                        c0996gO = fVarT.O(fVarT.J());
                    }
                    if (C0998h.n0(c0996gO).length != 0) {
                    }
                    this.f21828c = Boolean.valueOf(z4);
                }
                z4 = true;
                this.f21828c = Boolean.valueOf(z4);
            } else {
                z4 = false;
                this.f21828c = Boolean.valueOf(z4);
            }
        }
        if (this.b) {
            boolean z11 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.z3() && this.d.length == 0 && this.mCurrentMode == 163) {
                this.f21827a = 1;
                l();
                return;
            }
        }
        if (!this.f21828c.booleanValue() || this.d.length == 0) {
            this.f21827a = 0;
            StringBuilder sb2 = new StringBuilder("reInit: mIsFrontCamera: ");
            sb2.append(this.b);
            sb2.append(", mFOVType: not support, map: ");
            Log.d("ComponentSmartFov", A.O.d(sb2, this.d), new Object[0]);
            l();
            return;
        }
        int i12 = this.mCurrentMode;
        if (this.b) {
            i10 = 16;
        } else if (C3290b.Z()) {
            i10 = 32;
        }
        this.f21827a = j(i12, i10);
        StringBuilder sb3 = new StringBuilder("reInit: mIsFrontCamera: ");
        sb3.append(this.b);
        sb3.append(", mFOVType: ");
        sb3.append(this.f21827a);
        sb3.append(", map: ");
        Log.d("ComponentSmartFov", A.O.d(sb3, this.d), new Object[0]);
        int i13 = this.f21827a;
        if (i13 == 0) {
            l();
            return;
        }
        float[] fArrN02 = this.d;
        int length = fArrN02.length;
        this.f21830g = fArrN02[length - 1];
        if (this.b && i13 == 1 && F3.f.T().f2680a.a()) {
            if (!F3.f.T().f2680a.n(C0998h.i(this.mCapabilities))) {
                this.f21833j = true;
                this.f21834k = Wb.g.a();
                fArrN02 = C0998h.n0(F3.f.T().R());
                length = fArrN02.length;
            }
        }
        int i14 = (length / 2) - 1;
        this.e = new float[i14];
        this.f21829f = new float[i14];
        for (int i15 = 1; i15 < length - 1; i15 += 2) {
            this.e[(i15 - 1) / 2] = fArrN02[i15];
            this.f21829f[i15 / 2] = fArrN02[i15 + 1];
        }
        if (!C3290b.Z() && !this.b) {
            z7 = false;
        }
        this.f21831h = z7;
    }

    public final boolean g() {
        return (this.b || C3290b.Z()) ? (k() && this.f21827a == 3) ? Z.a.f().g("pref_camera_smart_fov_key", true) && !com.android.camera.data.data.v.C(this.mCurrentMode) : (this.f21827a & 1) != 0 : this.f21827a == 1;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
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
        return C0644w3.i("pref_select_zoom_ratio_by_user_key_", i10);
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentSmartFov";
    }

    public final float h(float f10, int i10) {
        float[] fArr = this.d;
        float f11 = fArr[i10 + 1];
        float f12 = fArr[i10 + 2];
        float f13 = fArr[i10 + 3];
        float f14 = fArr[i10];
        return C0542c0.d(f12, f14, (f10 - (((f11 * f12) - (f13 * f14)) / (f12 - f14))) / (f13 - f11), 0.001f);
    }

    public final float i(float f10, int i10) {
        float[] fArr = this.d;
        float f11 = fArr[i10 + 3];
        float f12 = fArr[i10 + 1];
        float f13 = (f11 - f12) * f10;
        float f14 = fArr[i10 + 2];
        float f15 = fArr[i10];
        return (((f12 * f14) - (f11 * f15)) / (f14 - f15)) + (f13 / (f14 - f15));
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (this.f21827a != 0) {
            return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
        }
        return false;
    }

    public final boolean k() {
        Boolean bool = this.f21828c;
        return bool != null && bool.booleanValue() && this.b;
    }

    public final void l() {
        this.d = null;
        if (this.e != null) {
            this.e = null;
            this.f21829f = null;
            this.f21830g = 2.0f;
        }
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        if (this.f21827a != 0) {
            setComponentValue(i10, z4 ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
        }
    }
}
