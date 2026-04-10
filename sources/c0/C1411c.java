package c0;

import F3.f;
import P5.C0996g;
import P5.C0998h;
import V1.A;
import android.hardware.camera2.CameraCharacteristics;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import b0.C1297f0;
import b0.b1;
import com.android.camera.data.data.d;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.k;
import com.android.camera.data.data.o;
import com.android.camera.data.data.t;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import d6.J;
import d6.K;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: c0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1411c extends com.android.camera.data.data.c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11606a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11607c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11608f;

    public static int[] g(int i10) {
        int[] iArr = {0, 0};
        String preferComponentValue = ((C1297f0) Z.a.a().v(C1297f0.class)).getPreferComponentValue(i10);
        if (!TextUtils.isEmpty(preferComponentValue)) {
            int iIndexOf = preferComponentValue.indexOf(ab.b);
            if (iIndexOf > 0) {
                iArr[0] = Integer.parseInt(preferComponentValue.substring(0, iIndexOf));
                iArr[1] = Integer.parseInt(preferComponentValue.substring(iIndexOf + 1));
            } else {
                iArr[0] = Integer.parseInt(preferComponentValue);
                iArr[1] = 30;
            }
        }
        return iArr;
    }

    public static boolean h(int i10, String str) {
        int[] iArr;
        C0996g c0996gU = f.T().U();
        if (c0996gU == null) {
            iArr = new int[0];
        } else {
            if (c0996gU.f7091E3 == null) {
                J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21140y3;
                if (c0996gU.B0(j10.b())) {
                    int[] iArr2 = (int[]) K.g(c0996gU.d, j10, K.f20871a);
                    if (iArr2 == null || iArr2.length < 3) {
                        Log.w("CameraCapabilities", "DOLBY_CONFIG is null or length < 3", new Object[0]);
                        c0996gU.f7091E3 = new int[0];
                    } else if (iArr2.length % 3 != 0) {
                        Log.w("CameraCapabilities", " DOLBY_CONFIG.length % 3 != 0", new Object[0]);
                        c0996gU.f7091E3 = new int[0];
                    } else {
                        c0996gU.f7091E3 = iArr2;
                        Log.d("CameraCapabilities", A.g(new StringBuilder("getDolbyConfig: "), c0996gU.f7091E3), new Object[0]);
                    }
                } else {
                    c0996gU.f7091E3 = new int[0];
                }
            }
            iArr = c0996gU.f7091E3;
        }
        if (iArr.length > 0) {
            int iE = b1.e(str);
            int i11 = iE >> 8;
            int i12 = iE & 255;
            for (int i13 = 0; i13 < iArr.length; i13 += 3) {
                if (i11 == iArr[i13 + 1] && i12 == iArr[i13 + 2]) {
                    return (i10 & iArr[i13]) != 0;
                }
            }
        }
        return false;
    }

    public static boolean k(int i10) {
        if (!v.x(i10) && !o.k0(i10) && !o.X(i10) && !v.O(i10) && !h.p0(i10, null) && !h.e1() && !v.g0() && !v.r(i10) && !v.I(i10) && !v.P(i10) && !j.G(i10)) {
            C3593b.C0436b.f29857a.e.getClass();
            int[] iArrG = g(i10);
            int i11 = iArrG[0];
            boolean z4 = i11 == 6 && iArrG[1] == 60;
            boolean z7 = i11 == 8 && iArrG[1] == 60;
            if (!j.d0(i10, f.T().P()) || !Z.a.f().I() || (!z4 && !z7)) {
                return false;
            }
        }
        return true;
    }

    @JacocoForceIgnore
    public static boolean l(int[] iArr, C0996g c0996g) {
        int i10;
        int i11;
        if (c0996g == null) {
            Log.w("ComponentConfigTrueColour", "isVideoQualityMutex return true, due to Capabilities is null", new Object[0]);
            return true;
        }
        if (!c0996g.B0(C2215h.f21033f4.b()) || iArr.length != 2 || (i10 = iArr[0]) == 0 || (i11 = iArr[1]) == 0) {
            return true;
        }
        return !C0998h.F0(3, i10, i11, c0996g);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        t tVar2 = tVar;
        m(tVar2.f12821a, tVar2.b, tVar2.f12822c);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_true_colour_video_mode_title;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<d> getItems() {
        throw new UnsupportedOperationException("ComponentConfigTrueColour#getItems() not supported");
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.Q();
        return "pref_true_colour_video_mode_setting_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigTrueColour";
    }

    public final boolean i() {
        return (!getComponentValue(this.b).equals(com.android.camera.data.data.c.VALUE_ON) || this.d || this.f11607c) ? false : true;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        if (i10 != 162) {
            return i10 == 164 || i10 == 180;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.Q();
        return !v.T();
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean isSwitchOn(int i10) {
        return getComponentValue(i10).equals(com.android.camera.data.data.c.VALUE_ON);
    }

    public final synchronized boolean j() {
        if (!this.e || this.f11607c || this.d || this.f11608f) {
            return false;
        }
        return getComponentValue(this.b).equals(com.android.camera.data.data.c.VALUE_ON);
    }

    public final void m(int i10, int i11, C0996g c0996g) {
        Log.d("ComponentConfigTrueColour", "reInit E", new Object[0]);
        this.f11606a = false;
        this.b = i10;
        if (isSupportMode(i10)) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.h5()) {
                C0996g c0996gO = i11 == 1 ? f.T().O(f.T().m()) : f.T().O(f.T().x());
                if (i11 == 0) {
                    boolean z7 = C0998h.i(c0996g) == f.T().d();
                    this.f11606a = z7;
                    if (z7) {
                        c0996g = c0996gO;
                    }
                }
                synchronized (this) {
                    try {
                        this.e = false;
                        this.f11608f = false;
                        this.f11607c = false;
                        this.d = false;
                        if (C0998h.G3(c0996gO)) {
                            int[] iArrG = g(i10);
                            this.e = true;
                            this.f11608f = l(iArrG, c0996g);
                            this.f11607c = k(i10);
                            this.d = l(iArrG, c0996gO);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Log.d("ComponentConfigTrueColour", "reInit X, isVideoTrueColorModeSupported mSupported %b mIsTagMutexEnable %b mIsFeatureMutexEnable %b mIsQualityMutexEnable %b", Boolean.valueOf(this.e), Boolean.valueOf(this.f11608f), Boolean.valueOf(this.f11607c), Boolean.valueOf(this.d));
                return;
            }
        }
        synchronized (this) {
            this.e = false;
            this.f11608f = false;
            this.f11607c = false;
            this.d = false;
        }
    }

    public final void n(boolean z4) {
        setComponentValue(this.b, z4 ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
    }

    @Override // com.android.camera.data.data.c
    public final void reset(int i10) {
        setComponentValue(i10, com.android.camera.data.data.c.VALUE_OFF);
    }

    @Override // com.android.camera.data.data.c
    public final void resetComponentValue(int i10) {
        setComponentValue(i10, com.android.camera.data.data.c.VALUE_OFF);
    }
}
