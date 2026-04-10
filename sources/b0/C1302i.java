package b0;

import P5.C0996g;
import P5.C0998h;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s0.C3290b;

/* JADX INFO: renamed from: b0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1302i extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11289a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11290c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11291f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f11292g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11293h;

    public static ArrayList g() {
        ArrayList arrayList = new ArrayList();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
        int i10 = O9.c.ic_video_cclock_menu;
        dVar.f12793c = i10;
        int i11 = O9.f.cclock_format;
        dVar.f12799k = i11;
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        dVarB.f12793c = i10;
        dVarB.f12799k = i11;
        arrayList.add(dVarB);
        return arrayList;
    }

    public static boolean i(int i10) {
        return com.android.camera.data.data.h.p0(i10, null) || com.android.camera.data.data.h.A0(i10) || com.android.camera.data.data.v.P(i10) || com.android.camera.data.data.v.Q(i10) || com.android.camera.data.data.v.O(i10) || com.android.camera.data.data.v.C(i10) || com.android.camera.data.data.o.X(i10) || com.android.camera.data.data.j.c0(i10);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        C0996g c0996g = tVar2.f12822c;
        this.f11291f = i10;
        this.b = false;
        this.f11290c = false;
        this.d = false;
        if (isSupportMode(i10)) {
            this.b = C0998h.s3(c0996g) && 10 == C0998h.i0(c0996g) && 1 != Z.a.f().z() && !C3290b.Z();
            if (c0996g.f7377r6 == null) {
                c0996g.f7377r6 = c0996g.G0(C2215h.f21117u2);
            }
            this.f11292g = c0996g.f7377r6;
            this.f11293h = false;
            if (this.b && isSupportMode(this.f11291f)) {
                this.f11290c = i(i10);
                this.d = j();
                this.e = c0996g.e == F3.f.T().d() || F3.f.c0(c0996g.e);
            }
            Log.d(this.TAG, "reInit:mIsFeatureMutexEnable is %b, mIsQualityMutexEnable is %b, mIsCameraEnable is %b", Boolean.valueOf(this.f11290c), Boolean.valueOf(this.d), Boolean.valueOf(this.e));
            this.mItems = Collections.unmodifiableList(g());
        }
    }

    @Override // com.android.camera.data.data.c
    public final int getCurrentMode() {
        return this.f11291f;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.cclock_format;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null || this.mItems.isEmpty()) {
            this.mItems = Collections.unmodifiableList(g());
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_video_cclock";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigCclock";
    }

    public final int h() {
        String componentValue = ((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(this.f11291f);
        int i10 = (componentValue.equals("3001,24") || componentValue.equals("3001")) ? 2 : componentValue.equals("8,60") ? 1 : componentValue.equals("8,120") ? 8 : 0;
        return (((f0.T) Z.a.i().v(f0.Y.class)).isSwitchOn(this.f11291f) || com.android.camera.data.data.v.n(this.f11291f).equals("pro") || k()) ? i10 : i10 | 4;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        if (i10 == 162 && com.android.camera.data.data.v.T()) {
            return false;
        }
        return i10 == 162 || i10 == 180 || i10 == 227;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return this.b && isSupportMode(i10) && getComponentValue(this.f11291f).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
    }

    @JacocoForceIgnore
    public final boolean j() {
        C1297f0 c1297f0 = (C1297f0) Z.a.a().v(C1297f0.class);
        String strL = c1297f0.e.f11288a.l(this.f11291f);
        String strK = c1297f0.f11284f.f11287a.k(this.f11291f);
        ArrayList arrayList = this.f11292g;
        if (arrayList != null && !arrayList.isEmpty()) {
            return !this.f11292g.contains(Integer.valueOf(b1.f(strL, strK)));
        }
        if ("3001".equals(strL)) {
            return true;
        }
        return "8".equals(strL) && (strK.equals("60") || strK.equals("120"));
    }

    public final boolean k() {
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null) {
            return false;
        }
        int iX = F3.f.T().x();
        int iF = F3.f.T().F();
        int i10 = F3.f.T().i();
        int i11 = c0996gP.e;
        return i11 == iX || ((i11 == iF || i11 == i10) && this.f11289a == 2);
    }

    public final void l(boolean z4) {
        setComponentValue(this.f11291f, z4 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
    }

    @Override // com.android.camera.data.data.c
    public final void reset(int i10) {
        setComponentValue(i10, SessionDescription.SUPPORTED_SDP_VERSION);
    }

    @Override // com.android.camera.data.data.c
    public final void resetComponentValue(int i10) {
        setComponentValue(i10, SessionDescription.SUPPORTED_SDP_VERSION);
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        if (this.b && isSupportMode(i10)) {
            setComponentValue(i10, z4 ? IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE : SessionDescription.SUPPORTED_SDP_VERSION);
        }
    }
}
