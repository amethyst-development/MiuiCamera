package c0;

import A.W;
import F3.f;
import P5.C0996g;
import P5.C0998h;
import Wb.g;
import android.hardware.camera2.CameraCharacteristics;
import android.text.TextUtils;
import android.util.SparseBooleanArray;
import b0.C1297f0;
import b0.W0;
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
import f0.d0;
import f0.q0;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: c0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1409a extends com.android.camera.data.data.c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11601a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11602c;
    public final SparseBooleanArray d;
    public final SparseBooleanArray e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11603f;

    public C1409a(W0 w02) {
        super(w02);
        this.d = new SparseBooleanArray(2);
        this.e = new SparseBooleanArray(2);
        this.f11603f = false;
        this.f11601a = "pref_hdr10plus_video_mode_key";
    }

    public static int[] h(int i10) {
        int[] iArr = {0, 0};
        String componentValue = ((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(i10);
        if (TextUtils.isEmpty(componentValue)) {
            return iArr;
        }
        int iIndexOf = componentValue.indexOf(ab.b);
        if (iIndexOf > 0) {
            iArr[0] = Integer.parseInt(componentValue.substring(0, iIndexOf));
            iArr[1] = Integer.parseInt(componentValue.substring(iIndexOf + 1));
        } else {
            iArr[0] = Integer.parseInt(componentValue);
            iArr[1] = 30;
        }
        return iArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean l(int i10) {
        if (!v.x(i10) && !o.k0(i10) && !o.X(i10) && !v.O(i10) && !v.r(i10) && !v.I(i10) && !v.P(i10)) {
            int[] iArrH = h(i10);
            boolean z4 = iArrH[0] == 6 && iArrH[1] == 60;
            if (j.c0(i10)) {
                boolean z7 = C3593b.f29847h;
                if (!C3593b.C0436b.f29857a.e.X1() && !z4) {
                    if (!((d0) Z.a.i().v(d0.class)).i(i10) && !h.p0(i10, null) && !h.e1() && !j.H() && !v.w()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        int i11 = tVar2.b;
        C0996g c0996gO = tVar2.f12822c;
        boolean z4 = false;
        Log.d(this.TAG, "reInit E", new Object[0]);
        this.b = false;
        if (!isSupportMode(i10)) {
            synchronized (this) {
                this.d.clear();
                this.e.clear();
                this.f11602c = false;
            }
            return;
        }
        boolean z7 = c0996gO.e == f.T().d();
        this.b = z7;
        if (z7 && i11 == 0) {
            float fFloatValue = ((Float) Z.a.i().t(q0.class).map(new A2.a(this, 2)).orElse(Float.valueOf(1.0f))).floatValue();
            c0996gO = fFloatValue < 1.0f ? f.T().W() : (!f.T().f2680a.G() || fFloatValue <= g.e()) ? (!f.T().f2680a.y() || fFloatValue <= g.d()) ? f.T().Y() : f.T().V() : f.T().X();
        }
        C0996g c0996gS = i11 == 1 ? f.T().S() : f.T().Y();
        if (C3593b.C0436b.f29857a.e.R6() && h.A0(i10)) {
            f fVarT = f.T();
            synchronized (fVarT) {
                c0996gO = fVarT.O(fVarT.h());
            }
        }
        int[] iArrH = h(i10);
        boolean zO = o(iArrH, c0996gO, 1);
        boolean zO2 = o(iArrH, c0996gO, 2);
        boolean zL = l(i10);
        if (q(iArrH, c0996gS, 1) && q(iArrH, c0996gS, 2)) {
            z4 = true;
        }
        synchronized (this) {
            try {
                this.d.clear();
                this.e.clear();
                this.f11602c = zL;
                this.f11603f = z4;
                this.d.put(1, j(1, c0996gS));
                this.d.put(2, j(2, c0996gS));
                if (j(1, c0996gS)) {
                    this.e.put(1, zO);
                }
                if (j(2, c0996gS)) {
                    this.e.put(2, zO2);
                }
                Log.d(this.TAG, "reInit X, isFeatureMutexEnable %b, isQualityMutexEnable %b, isSATCameraId %b, isVideoHdrModeSupported mSupportedArray %s mIsTagMutexEnableArray %s", Boolean.valueOf(this.f11602c), Boolean.valueOf(this.f11603f), Boolean.valueOf(this.b), this.d.toString(), this.e.toString());
            } finally {
            }
        }
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getDefaultValue() not supported"));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getDisplayTitleString() not supported"));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<d> getItems() {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getItems() not supported"));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getKey() not supported"));
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigHDR10";
    }

    public final boolean i() {
        return (!this.mParentDataItem.g(this.f11601a, false) || this.f11603f || this.f11602c) ? false : true;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 162 || i10 == 180;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean isSwitchOn(int i10) {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#isSwitchOn() not supported"));
    }

    public final boolean j(int i10, C0996g c0996g) {
        return (c0996g != null && c0996g.D0(i10)) || p(i10, c0996g);
    }

    public final synchronized boolean k(int i10) {
        if (!n(i10)) {
            return false;
        }
        if (this.f11603f) {
            return false;
        }
        if (this.f11602c) {
            return false;
        }
        if (this.e.get(i10)) {
            return false;
        }
        return this.mParentDataItem.g(this.f11601a, false);
    }

    public final synchronized boolean m(int i10) {
        if (this.f11603f) {
            return true;
        }
        if (this.f11602c) {
            return true;
        }
        return this.e.get(i10);
    }

    public final synchronized boolean n(int i10) {
        return this.d.get(i10);
    }

    public final boolean o(int[] iArr, C0996g c0996g, int i10) {
        int i11;
        int i12;
        if (c0996g == null) {
            Log.w(this.TAG, "isTagMutex return true, due to Capabilities is null", new Object[0]);
            return true;
        }
        if (!c0996g.B0(C2215h.f21033f4.b())) {
            if (p(i10, c0996g)) {
                return false;
            }
            Log.d(this.TAG, "isTagMutex %s, current id not support, id %s", i10 != 1 ? i10 != 2 ? "unknown" : "hdr10+" : "hdr10", Integer.valueOf(c0996g.e));
            return true;
        }
        if (iArr.length != 2 || (i11 = iArr[0]) == 0 || (i12 = iArr[1]) == 0) {
            return true;
        }
        return !C0998h.F0(i10, i11, i12, c0996g);
    }

    @Deprecated
    public final boolean p(int i10, C0996g c0996g) {
        if (c0996g != null) {
            J<CameraCharacteristics.Key<Integer>> j10 = C2215h.e4;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) K.g(c0996g.d, j10, 57005);
                return num != null && num.intValue() == i10;
            }
        }
        Log.d(this.TAG, "isVideoHDR10Supported: false, because TAG undefined", new Object[0]);
        return false;
    }

    public final boolean q(int[] iArr, C0996g c0996g, int i10) {
        int i11;
        int i12;
        if (c0996g == null) {
            Log.w(this.TAG, "isVideoQualityMutex return true, due to Capabilities is null", new Object[0]);
            return true;
        }
        if (!c0996g.B0(C2215h.f21033f4.b()) || iArr.length != 2 || (i11 = iArr[0]) == 0 || (i12 = iArr[1]) == 0) {
            return true;
        }
        return !C0998h.F0(i10, i11, i12, c0996g);
    }

    public final void r(boolean z4) {
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.m(this.f11601a, z4);
        aVar.b();
    }

    public final void s(int i10) {
        if (this.mParentDataItem.g(this.f11601a, false)) {
            this.f11602c = l(i10);
            Log.d(this.TAG, "updateImplicitHook , isFeatureMutexEnable: " + this.f11602c, new Object[0]);
        }
    }
}
