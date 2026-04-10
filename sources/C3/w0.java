package C3;

import A.B2;
import A.C0535a3;
import A.C0591m;
import A.InterfaceC0545c3;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1087o0;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.Face;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b0.C1291c0;
import b0.E0;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.android.camera.module.BaseModule;

/* JADX INFO: loaded from: classes2.dex */
public final class w0 extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public d5.m f1610g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f1611h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1612i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public B3.c<Face[]> f1613j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public B3.c<Rect> f1614k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public B3.c<Integer> f1615l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public B3.c<Integer> f1616m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public B3.c<int[]> f1617n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1618o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public C0996g f1619p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1620q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f1624u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public E0 f1625v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final InterfaceC0545c3 f1626w;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final RectF f1621r = new RectF();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Matrix f1622s = new Matrix();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Matrix f1623t = new Matrix();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f1627x = 0;

    public w0(boolean z4, InterfaceC0545c3 interfaceC0545c3) {
        this.f1620q = z4;
        this.f1626w = interfaceC0545c3;
    }

    @Override // B3.d
    public final void a() {
        d5.m mVar;
        int i10;
        Face[] faceArr;
        BaseModule baseModule = this.f1067a;
        if (baseModule.getModuleState().isDeparted()) {
            mVar = d5.m.f20682f;
        } else {
            int i11 = this.f1624u;
            if (((i11 == 167 || i11 == 180) && !this.f1625v.a()) || com.android.camera.data.data.o.P(this.f1624u, baseModule.isRecording())) {
                mVar = d5.m.f20682f;
            } else {
                Rect rect = this.f1614k.f1065a;
                if ((rect == null && this.f1617n.f1065a == null) || this.f1615l.f1065a == null || this.f1616m == null) {
                    Log.w("FunctionTrackFocus", "parseTrackResult mResultRoi %s mEyePos %s mTrackMode %s", rect, this.f1615l.f1065a, this.f1616m);
                    mVar = d5.m.f20682f;
                } else {
                    Rect rectT = t(baseModule, rect);
                    int[] iArr = this.f1617n.f1065a;
                    if (iArr != null && iArr.length >= 9) {
                        int i12 = iArr[0];
                        int i13 = iArr[1];
                        Rect rectT2 = t(baseModule, new Rect(i12, i13, iArr[2] + i12, iArr[3] + i13));
                        iArr[0] = rectT2.left;
                        iArr[1] = rectT2.top;
                        iArr[2] = rectT2.right;
                        iArr[3] = rectT2.bottom;
                    }
                    int iIntValue = this.f1615l.f1065a.intValue();
                    int iIntValue2 = this.f1616m.f1065a.intValue();
                    float f10 = this.f1612i;
                    if (!this.f1618o) {
                        iArr = null;
                    }
                    d5.m mVar2 = new d5.m(rectT, iIntValue, iIntValue2, f10, iArr);
                    if (iIntValue2 == 1 || (faceArr = this.f1613j.f1065a) == null || faceArr.length <= 0 || C0998h.V3(this.f1619p)) {
                        f0.j0 j0Var = (f0.j0) Z.a.i().v(f0.j0.class);
                        if (j0Var != null && j0Var.f21890a && com.android.camera.data.data.h.M0()) {
                            mVar = d5.m.f20682f;
                        } else {
                            if (baseModule.isRecording() && this.f1620q && (((i10 = this.f1624u) == 162 || i10 == 180) && com.android.camera.data.data.o.k0(i10) && com.android.camera.data.data.o.A(this.f1624u))) {
                                LogC.v("FunctionTrackFocus", B2.f(rectT, "getTrackResult rect = "), new Object[0]);
                                baseModule.setTrackRect(rectT, this.f1616m.f1065a.intValue());
                            }
                            LogC.v("FunctionTrackFocus", "parseTrackResult result " + mVar2, new Object[0]);
                            mVar = mVar2;
                        }
                    } else {
                        LogC.v("FunctionTrackFocus", "parseTrackResult FACE first", new Object[0]);
                        d5.m mVar3 = d5.m.f20682f;
                        baseModule.setTrackRect(mVar3.f20683a, 2);
                        mVar = mVar3;
                    }
                }
            }
        }
        this.f1610g = mVar;
        BaseModule baseModule2 = this.f1067a;
        if (baseModule2.getModuleState().isDeparted() || !baseModule2.getModuleState().i()) {
            return;
        }
        V3.J.impl().filter(new v0(this, 0)).ifPresent(new C0591m(this, 4));
    }

    @Override // B3.d
    public final void b() {
        InterfaceC1087o0.impl().ifPresent(new u0(0, this, this.f1067a, this.f1610g));
    }

    @Override // B3.d
    public final boolean c() {
        return !this.f1067a.isSendFaceViewRect();
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "FunctionTrackFocus";
    }

    @Override // B3.d
    public final boolean g() {
        this.f1624u = this.f1067a.getModuleIndex();
        this.f1611h = C0998h.d(this.b);
        int i10 = this.f1624u;
        this.f1618o = i10 == 163 || i10 == 167;
        this.f1619p = this.b;
        this.f1625v = (E0) Z.a.a().v(E0.class);
        return !((C1291c0) Z.a.a().v(C1291c0.class)).g() && com.android.camera.data.data.o.k0(this.f1067a.getModuleIndex());
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.d
    public final void j(CaptureResult captureResult) {
        this.f1627x = captureResult.getSequenceId();
        Integer num = (Integer) d6.K.j(captureResult, d5.l.b, 57005);
        if (num == null || num.intValue() != 1) {
            this.f1612i = Wb.g.h(this.f1611h, captureResult);
        } else {
            this.f1612i = Xb.H.e(this.f1611h, (Rect) captureResult.getRequest().get(CaptureRequest.SCALER_CROP_REGION));
        }
    }

    @Override // B3.d
    public final boolean l() {
        return true;
    }

    @Override // B3.j
    public final void q() {
        this.f1613j = m(CaptureResult.STATISTICS_FACES);
        this.f1614k = m(d5.l.f20675a.a());
        this.f1615l = m(d5.l.e.a());
        this.f1616m = m(d5.l.f20679h.a());
        this.f1617n = m(d5.l.f20681j.a());
    }

    @Override // B3.j
    public final void s() {
    }

    @Nullable
    public final Rect t(BaseModule baseModule, Rect rect) {
        InterfaceC0545c3 interfaceC0545c3;
        Rect rect2 = new Rect();
        if (rect == null || (interfaceC0545c3 = this.f1626w) == null) {
            return rect2;
        }
        Matrix matrix = this.f1622s;
        matrix.reset();
        Matrix matrix2 = this.f1623t;
        matrix2.reset();
        int iA = interfaceC0545c3.a();
        int iB = interfaceC0545c3.b();
        int cameraDisplayOrientation = baseModule.getCameraDisplayOrientation();
        Xb.H.c(matrix, this.f1611h, this.f1612i);
        C0535a3.z(matrix2, false, cameraDisplayOrientation, iB, iA, iB / 2, iA / 2, this.f1611h.width(), this.f1611h.height());
        if (rect.left == 0 && rect.top == 0 && rect.right == 0 && rect.bottom == 0) {
            rect2.set(rect);
        } else {
            RectF rectF = this.f1621r;
            rectF.set(rect);
            matrix.mapRect(rectF);
            matrix2.mapRect(rectF);
            rect2.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        }
        return rect2;
    }
}
