package b0;

import A.C0542c0;
import P5.C0996g;
import P5.C0998h;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import d6.C2215h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.IntPredicate;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class D0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean f11187p = Wb.f.c("camera.feature.variableaperture", false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11188a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f11189c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f11191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f11194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte f11195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte f11196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte f11197m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f11198n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11199o;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        byte[] bArr;
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        if (isSupportMode(i10)) {
            int i11 = tVar2.b;
            C0996g c0996g = tVar2.f12822c;
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.e.getClass();
            this.f11189c = new int[0];
            this.d = c3593b.e.A();
            this.e = i10;
            this.f11190f = i11;
            this.f11191g = c0996g.e;
            boolean z7 = f11187p;
            if (z7) {
                Log.d("ManuallyExposureMode", "reInit mCameraId = " + this.f11190f + " mActualCameraId = " + this.f11191g, new Object[0]);
            }
            this.f11192h = C0998h.M1(F3.f.T().O(F3.f.T().x())) && this.d > 1;
            if (c0996g.f7095F == null) {
                byte[] bArr2 = (byte[]) d6.K.g(c0996g.d, C2215h.f21123v3, 47806);
                c0996g.f7095F = bArr2;
                if (bArr2 == null || bArr2.length < 3) {
                    Log.d("CameraCapabilities", "com.xiaomi.lens.info.AVAILABLE_EXPOSURE_MODES invalid ,used default value ", new Object[0]);
                    c0996g.f7095F = X.a.f9945h;
                }
            }
            this.f11194j = c0996g.f7095F;
            final int i12 = this.e;
            this.f11193i = this.f11192h && Z.a.f().I() && Arrays.stream(this.f11189c).anyMatch(new IntPredicate() { // from class: b0.C0
                @Override // java.util.function.IntPredicate
                public final boolean test(int i13) {
                    return i13 == i12;
                }
            });
            if (this.d == 2 && (bArr = this.f11194j) != null && bArr.length >= 3) {
                byte b = bArr[0];
                if (b == 0) {
                    b = 0;
                }
                this.f11195k = b;
                byte b4 = bArr[1];
                if (b4 == 0) {
                    b4 = 1;
                }
                this.f11196l = b4;
                byte b10 = bArr[2];
                if (b10 == 0) {
                    b10 = 2;
                }
                this.f11197m = b10;
                if (z7) {
                    Log.d("ManuallyExposureMode", " reInit initExposureModesParam = " + Arrays.toString(this.f11194j), new Object[0]);
                }
                ArrayList arrayList = new ArrayList();
                if (this.d == 2) {
                    byte[] bArr3 = this.f11194j;
                    if (bArr3 != null && bArr3.length >= 3) {
                        String strK = C0542c0.k(new StringBuilder(), "", this.f11195k);
                        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                        dVar.f12793c = -1;
                        dVar.d = -1;
                        dVar.e = -1;
                        dVar.f12794f = -1;
                        dVar.f12797i = -1;
                        dVar.f12798j = -1;
                        dVar.f12799k = -1;
                        dVar.f12814z = 0;
                        dVar.f12804p = strK;
                        dVar.f12802n = "M";
                        arrayList.add(dVar);
                        String strK2 = C0542c0.k(new StringBuilder(), "", this.f11196l);
                        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                        dVar2.f12793c = -1;
                        dVar2.d = -1;
                        dVar2.e = -1;
                        dVar2.f12794f = -1;
                        dVar2.f12797i = -1;
                        dVar2.f12798j = -1;
                        dVar2.f12799k = -1;
                        dVar2.f12814z = 0;
                        dVar2.f12804p = strK2;
                        dVar2.f12802n = ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
                        arrayList.add(dVar2);
                        String strK3 = C0542c0.k(new StringBuilder(), "", this.f11197m);
                        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                        dVar3.f12793c = -1;
                        dVar3.d = -1;
                        dVar3.e = -1;
                        dVar3.f12794f = -1;
                        dVar3.f12797i = -1;
                        dVar3.f12798j = -1;
                        dVar3.f12799k = -1;
                        dVar3.f12814z = 0;
                        dVar3.f12804p = strK3;
                        dVar3.f12802n = ExifInterface.LATITUDE_SOUTH;
                        arrayList.add(dVar3);
                    } else if (z7) {
                        Log.d("ManuallyExposureMode", androidx.concurrent.futures.a.e(i10, " is not support adjust exposeMode"), new Object[0]);
                    }
                }
                this.mItems = Collections.unmodifiableList(arrayList);
                this.b = C0542c0.k(new StringBuilder(), "", this.f11195k);
            }
            this.mIsDisplayStringFromResourceId = false;
            m(i10);
            this.f11188a = !l();
            m(i10);
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.f11188a;
    }

    public final int g(int i10, boolean z4) {
        int i11;
        int i12 = O9.c.ic_exposure_mode_manual_auto;
        int i13 = Integer.parseInt(getComponentValue(i10));
        if (this.f11188a) {
            if (this.f11195k != i13) {
                return this.f11196l == i13 ? O9.c.ic_exposure_mode_aperture_priority_disable : this.f11197m == i13 ? O9.c.ic_exposure_mode_shutter_priority_disable : i12;
            }
            i11 = (((C1311m0) Z.a.a().v(C1311m0.class)).f21876n0 && ((A0) Z.a.a().v(A0.class)).e && ((F0) Z.a.a().v(F0.class)).e) ? O9.c.ic_exposure_mode_manual_auto_disable : O9.c.ic_exposure_mode_manual_disable;
        } else if (this.f11196l == i13) {
            i11 = z4 ? O9.c.ic_exposure_mode_aperture_priority_red : O9.c.ic_exposure_mode_aperture_priority;
        } else if (this.f11197m == i13) {
            i11 = z4 ? O9.c.ic_exposure_mode_shutter_priority_red : O9.c.ic_exposure_mode_shutter_priority;
        } else {
            if (this.f11195k != i13) {
                return i12;
            }
            if (((C1311m0) Z.a.a().v(C1311m0.class)).f21876n0 && ((A0) Z.a.a().v(A0.class)).e && ((F0) Z.a.a().v(F0.class)).e) {
                return z4 ? O9.c.ic_exposure_mode_manual_auto_red : i12;
            }
            i11 = z4 ? O9.c.ic_exposure_mode_manual_red : O9.c.ic_exposure_mode_manual;
        }
        return i11;
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.exposure_mode_adjust_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        if (TextUtils.isEmpty(this.b)) {
            this.b = C0542c0.k(new StringBuilder(), "", this.f11195k);
        }
        return this.b;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_exposure_mode_title_abbr;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            Log.e("ManuallyExposureMode", "List is empty!", new Object[0]);
        }
        return this.mItems == null ? Collections.emptyList() : this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 != 164 ? i10 != 167 ? i10 != 169 ? i10 != 180 ? "pref_camera_exposure_mode_retain_key" : "pref_camera_pro_video_exposure_mode_key" : "pref_fastmotion_camera_pro_video_exposure_mode_key" : !com.android.camera.data.data.j.X() ? "pref_camera_pro_exposure_mode_key" : "pref_camera_pro_ultrapixelon_exposure_mode_key" : "pref_cinemaster_camera_pro_video_exposure_mode_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyExposureMode";
    }

    public final String h(int i10) {
        return this.f11196l == i10 ? Global.getContext().getString(O9.f.exposure_mode_aperture_priority) : this.f11197m == i10 ? Global.getContext().getString(O9.f.exposure_mode_shutter_priority) : Global.getContext().getString(O9.f.exposure_mode_manual);
    }

    public final boolean i() {
        return this.f11192h && this.f11198n == 1;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 164 || i10 == 167 || i10 == 169 || i10 == 180;
    }

    public final boolean j() {
        return this.f11198n == 0;
    }

    public final boolean k() {
        return this.f11192h && this.f11198n == 2;
    }

    public final boolean l() {
        if (this.f11193i) {
            C1336z0 c1336z0 = (C1336z0) Z.a.a().v(C1336z0.class);
            e0.q qVarF = Z.a.f();
            if (c1336z0.getComponentValue(qVarF.B(qVarF.f21573r)).equals("wide") && ((this.e != 167 || !((V) Z.a.a().v(V.class)).l(this.e)) && (this.e == 167 || !this.f11199o))) {
                return true;
            }
        }
        return false;
    }

    public final void m(int i10) {
        String componentValue = getComponentValue(i10);
        if (componentValue.equals(((int) this.f11195k) + "")) {
            this.f11198n = 0;
            return;
        }
        if (componentValue.equals(((int) this.f11196l) + "")) {
            this.f11198n = 1;
            return;
        }
        if (componentValue.equals(((int) this.f11197m) + "")) {
            this.f11198n = 2;
        } else {
            this.f11198n = 0;
        }
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void reset(int i10) {
        setComponentValue(i10, getDefaultValue(i10));
    }
}
