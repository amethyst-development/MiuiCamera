package f0;

import P5.C0996g;
import P5.C0998h;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import d6.C2215h;
import f0.w0;
import java.util.ArrayList;
import java.util.List;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: renamed from: f0.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2318u extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21974a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f21975c;
    public float d;
    public float[] e;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        w0.a aVar2 = aVar;
        int i10 = aVar2.f12821a;
        this.mCurrentMode = i10;
        C0996g c0996g = aVar2.f12822c;
        boolean zB0 = i10 == 162 ? c0996g.B0(C2215h.f21003Z3.b()) : false;
        this.f21974a = zB0;
        if (!zB0) {
            this.b = false;
            return;
        }
        int i11 = aVar2.d;
        boolean z4 = i11 == 0 || i11 == 8;
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        boolean zC = Wb.f.c("camera.feature.closeFocusInnerBack", false);
        int i12 = aVar2.b;
        boolean zContains = (i12 == 1 || C3290b.Z() || Q1.e.c().d()) ? C0998h.P3(c0996g).contains(Integer.valueOf(i12)) : C0998h.P3(c0996g).contains(Integer.valueOf(i12)) && zC;
        Log.d(this.TAG, A.O.b("isCloseFocusEnable: closeFocusEnable = ", zContains), new Object[0]);
        this.b = zContains && z4;
        if (c0996g.f7110G6 == null) {
            c0996g.f7110G6 = new float[0];
            Float[] fArrR = c0996g.r();
            if (fArrR.length > 2) {
                int i13 = 0;
                while (true) {
                    if (i13 >= fArrR.length) {
                        break;
                    }
                    if (fArrR[i13].intValue() == i12) {
                        c0996g.f7110G6 = new float[]{fArrR[i13 + 1].floatValue(), fArrR[i13 + 2].floatValue()};
                        break;
                    }
                    i13 += 3;
                }
            }
        }
        float[] fArr = c0996g.f7110G6;
        if (fArr == null || fArr.length <= 1) {
            return;
        }
        this.d = fArr[0];
        this.f21975c = fArr[1];
        this.e = fArr;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_close_focus_preferred_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return new ArrayList();
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 == 162) {
            return "pref_video_close_foucs_key";
        }
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigCloseFocus";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (i10 != 162) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3593b.G() ? (C3290b.Z() || Q1.e.c().d()) && com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10)) : com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        if (i10 == 162) {
            setComponentValue(i10, z4 ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
        }
    }
}
