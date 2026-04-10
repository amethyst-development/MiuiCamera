package C3;

import P5.C0996g;
import P5.C0998h;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.VideoBase;
import e6.i;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class T extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f1398k = Wb.f.c("MI_ALGO_ASD_SCENE", false);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SparseArray<g4.b> f1399g = new SparseArray<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public i.a[] f1400h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public i.a[] f1401i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public i.a[] f1402j;

    @JacocoForceIgnore
    public static void t(String str) {
        if (!f1398k || TextUtils.isEmpty(str)) {
            return;
        }
        Log.d("MI_ALGO_ASD_SCENE", str, new Object[0]);
    }

    public static boolean u(BaseModule baseModule, C0996g c0996g) {
        WeakReference weakReference = new WeakReference(baseModule);
        if (C0998h.S2(c0996g) || com.android.camera.data.data.h.f0(baseModule.getModuleIndex()) || weakReference.get() == null) {
            return false;
        }
        com.android.camera.module.J j10 = (com.android.camera.module.J) weakReference.get();
        if (!(j10 instanceof VideoBase)) {
            return false;
        }
        VideoBase videoBase = (VideoBase) j10;
        return videoBase.mUserRecordSetting.g(videoBase.getActualCameraId());
    }

    @Override // B3.d
    public void a() {
        v(0, this.f1067a, this.f1400h);
        v(1, this.f1067a, this.f1401i);
        v(2, this.f1067a, this.f1402j);
    }

    @Override // B3.d
    @JacocoForceIgnore
    public void b() {
    }

    @Override // B3.d
    public boolean c() {
        if (this.f1067a.getCameraManager().D() == 3) {
            return false;
        }
        return !this.f1067a.isRecording() || u(this.f1067a, this.b);
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "MI_ALGO_ASD_SCENE";
    }

    @Override // B3.d
    public boolean g() {
        if (this.f1067a.getModuleIndex() != 163 && this.f1067a.getModuleIndex() != 205 && this.f1067a.getModuleIndex() != 187 && !u(this.f1067a, this.b)) {
            t("no capture mode!");
            return false;
        }
        float fY = C0998h.y(this.b);
        t("mi algo asd version:" + fY);
        return fY >= 2.0f;
    }

    @Override // B3.d
    public boolean h() {
        return this instanceof S;
    }

    @Override // B3.j
    public void q() {
        n(d6.I.f20848u0.a());
        n(d6.I.f20852v0.a());
        n(d6.I.f20855w0.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1400h = e6.i.b((byte[]) r(0, null));
        this.f1401i = e6.i.b((byte[]) r(1, null));
        this.f1402j = e6.i.b((byte[]) r(2, null));
    }

    public final void v(int i10, BaseModule baseModule, i.a[] aVarArr) {
        if (aVarArr == null) {
            return;
        }
        SparseArray<g4.b> sparseArray = this.f1399g;
        g4.b eVar = sparseArray.get(i10);
        if (i10 != 1) {
            if (i10 == 2 && eVar == null) {
                eVar = new g4.f(new WeakReference(baseModule));
            }
        } else if (eVar == null) {
            new WeakReference(baseModule);
            eVar = new g4.e();
        }
        if (eVar != null) {
            sparseArray.put(i10, eVar);
            eVar.a(aVarArr);
        }
    }
}
