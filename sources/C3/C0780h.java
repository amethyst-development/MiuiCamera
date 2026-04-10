package C3;

import P5.C0998h;
import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.Face;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.Camera2Module;
import w7.C3593b;

/* JADX INFO: renamed from: C3.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0780h extends B3.j<Camera2Module> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f1480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f1481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Face[] f1482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Byte f1483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1484k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1485l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1486m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1487n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f1488o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f1489p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1490q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1491r;

    @Override // B3.d
    public final void a() {
        Rect rect;
        int i10;
        Face[] faceArr;
        if (this.f1481h == null || (rect = this.f1480g) == null) {
            return;
        }
        float fWidth = rect.width() / this.f1481h.width();
        if (this.f1491r || (faceArr = this.f1482i) == null || faceArr.length <= 0) {
            i10 = Integer.MIN_VALUE;
        } else {
            i10 = Integer.MIN_VALUE;
            for (Face face : faceArr) {
                if (face.getBounds().width() > 300.0f / fWidth) {
                    LogC.v("AiSceneMultipleASD", "parseAiSceneResult: AI_SCENE_MODE_HUMAN  face.length = " + this.f1482i.length + ";face.width = " + face.getBounds().width() + ";hdrMode = " + this.f1483j, new Object[0]);
                    i10 = 25;
                }
            }
        }
        int i11 = this.f1485l;
        if (i11 != i10) {
            this.f1485l = i10;
            this.f1486m = 0;
        } else {
            int i12 = this.f1486m;
            if (i12 < 20) {
                int i13 = i12 + 1;
                this.f1486m = i13;
                if (20 == i13 && i11 != 0) {
                    this.f1485l = 0;
                    if (i10 == Integer.MIN_VALUE || this.f1484k == 38) {
                        if (this.f1484k == 35) {
                            Log.w("AiSceneMultipleASD", "detected moon mode on unsupported device, set scene negative", new Object[0]);
                            this.f1484k = 0;
                        }
                        int i14 = this.f1484k;
                        if (i14 < 0) {
                            i14 = 0;
                        }
                        this.f1487n = i14;
                    } else {
                        this.f1487n = i10;
                    }
                }
            }
        }
        if (((Camera2Module) this.f1067a).getModuleIndex() == 186) {
            int i15 = this.f1487n;
            if (i15 == 10 || i15 == 35) {
                this.f1487n = 0;
            }
        }
    }

    @Override // B3.d
    public final void b() {
        boolean zG = com.android.camera.data.data.h.g(((Camera2Module) this.f1067a).getModuleIndex());
        if (o() || this.f1490q != zG) {
            this.f1490q = zG;
            Log.d("AiSceneMultipleASD", "is scene open: " + this.f1490q + ", current detect scene: " + this.f1489p, new Object[0]);
            ((Camera2Module) this.f1067a).getAiSceneManager().b(this.f1489p, false);
        }
    }

    @Override // B3.d
    public final boolean c() {
        if (!((Camera2Module) this.f1067a).getAiSceneManager().f28944c) {
            this.f1485l = 0;
            this.f1487n = 0;
            this.f1489p = 0;
            return false;
        }
        if (!((Camera2Module) this.f1067a).isRepeatingRequestInProgress()) {
            return !((Camera2Module) this.f1067a).isDoingAction();
        }
        this.f1485l = 0;
        this.f1487n = 0;
        this.f1489p = 0;
        return false;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "AiSceneMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.M2() && !c3593b.e.b3()) {
            return false;
        }
        this.f1480g = C0998h.d(this.b);
        this.f1491r = Z.a.f().K();
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final boolean o() {
        int i10 = this.f1487n;
        int i11 = this.f1489p;
        if (i11 != i10 && i11 == 38) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.u0() && Z.a.f().O()) {
                if (System.currentTimeMillis() - this.f1488o <= com.google.android.exoplayer2.C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS) {
                    return false;
                }
                this.f1489p = i10;
                this.f1488o = System.currentTimeMillis();
                return true;
            }
        }
        if (this.f1489p == i10 || System.currentTimeMillis() - this.f1488o <= 300) {
            return false;
        }
        this.f1489p = i10;
        this.f1488o = System.currentTimeMillis();
        return true;
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.SCALER_CROP_REGION);
        n(CaptureResult.STATISTICS_FACES);
        n(d6.I.f20744Q.a());
        n(d6.I.f20741P.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1481h = (Rect) r(0, null);
        this.f1482i = (Face[]) r(1, null);
        this.f1483j = (Byte) r(2, null);
        this.f1484k = ((Integer) r(3, 0)).intValue();
    }
}
