package c0;

import A.W;
import F3.f;
import P5.C0996g;
import P5.C0998h;
import android.text.TextUtils;
import b0.C1297f0;
import com.android.camera.data.data.d;
import com.android.camera.data.data.j;
import com.android.camera.data.data.k;
import com.android.camera.data.data.o;
import com.android.camera.data.data.t;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import d6.C2215h;
import java.util.List;

/* JADX INFO: renamed from: c0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1410b extends com.android.camera.data.data.c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11604a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11605c;
    public boolean d;
    public boolean e;

    public static int[] g(int i10) {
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

    public static boolean j(int i10) {
        return v.x(i10) || o.k0(i10) || o.X(i10) || v.O(i10) || v.r(i10) || v.I(i10) || v.P(i10) || j.G(i10);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        t tVar2 = tVar;
        Log.d(this.TAG, "reInit E", new Object[0]);
        int i10 = tVar2.f12821a;
        int i11 = tVar2.b;
        C0996g c0996g = tVar2.f12822c;
        this.f11604a = false;
        if (!isSupportMode(i10)) {
            synchronized (this) {
                this.d = false;
                this.e = false;
                this.b = false;
                this.f11605c = false;
            }
            return;
        }
        C0996g c0996gO = i11 == 1 ? f.T().O(f.T().m()) : f.T().O(f.T().x());
        if (i11 == 0) {
            boolean z4 = c0996g.e == f.T().d();
            this.f11604a = z4;
            if (z4) {
                c0996g = c0996gO;
            }
        }
        synchronized (this) {
            try {
                this.d = false;
                this.e = false;
                this.b = false;
                this.f11605c = false;
                if (C0998h.G3(c0996gO)) {
                    int[] iArrG = g(i10);
                    this.d = true;
                    this.e = k(iArrG, c0996g);
                    this.b = j(i10);
                    this.f11605c = k(iArrG, c0996gO);
                }
            } finally {
            }
        }
        Log.d(this.TAG, "reInit X, isVideoHdr10ProModeSupported mSupported %b mIsTagMutexEnable %b mIsFeatureMutexEnable %b mIsQualityMutexEnable %b", Boolean.valueOf(this.d), Boolean.valueOf(this.e), Boolean.valueOf(this.b), Boolean.valueOf(this.f11605c));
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
        return "ComponentConfigHDR10PRO";
    }

    public final boolean h() {
        return (!this.mParentDataItem.g("pref_hlg_video_mode_key", false) || this.f11605c || this.b) ? false : true;
    }

    public final synchronized boolean i() {
        if (!this.d) {
            return false;
        }
        if (this.b) {
            return false;
        }
        if (this.f11605c) {
            return false;
        }
        if (this.e) {
            return false;
        }
        return this.mParentDataItem.g("pref_hlg_video_mode_key", false);
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 162 || i10 == 164 || i10 == 180;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean isSwitchOn(int i10) {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#isSwitchOn() not supported"));
    }

    public final boolean k(int[] iArr, C0996g c0996g) {
        int i10;
        int i11;
        if (c0996g == null) {
            Log.w(this.TAG, "isVideoQualityMutex return true, due to Capabilities is null", new Object[0]);
            return true;
        }
        if (!c0996g.B0(C2215h.f21033f4.b()) || iArr.length != 2 || (i10 = iArr[0]) == 0 || (i11 = iArr[1]) == 0) {
            return true;
        }
        return !C0998h.F0(3, i10, i11, c0996g);
    }

    public final void l(boolean z4) {
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.m("pref_hlg_video_mode_key", z4);
        aVar.b();
    }

    public final void m(int i10) {
        if (this.mParentDataItem.g("pref_hlg_video_mode_key", false)) {
            this.b = j(i10);
        }
    }
}
