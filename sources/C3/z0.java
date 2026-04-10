package C3;

import P5.C0998h;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import e6.j;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class z0 extends B3.j<B3.i> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public B3.c<Boolean> f1650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public B3.c<Boolean> f1651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public B3.c<byte[]> f1652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public B3.c<byte[]> f1653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Rect f1654k = new Rect();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f1656m;

    @Override // B3.d
    public final void a() {
        B3.c<Boolean> cVar = this.f1650g;
        boolean z4 = cVar.f1066c;
        Rect rect = this.f1654k;
        if (z4) {
            Boolean bool = cVar.f1065a;
            if (bool == null || !bool.booleanValue()) {
                rect.set(0, 0, 0, 0);
            } else {
                B3.c<byte[]> cVar2 = this.f1653j;
                if (cVar2.f1066c) {
                    j.a aVarA = e6.j.a(cVar2.f1065a);
                    if (aVarA == null) {
                        Log.w("ZoomMap", "getZoomMapRIO, tag not define", new Object[0]);
                        aVarA = new j.a(0, 0, 0, 0);
                    }
                    int iA = C3294f.A(aVarA.f21622c);
                    int iA2 = C3294f.A(aVarA.d);
                    int iA3 = C3294f.A(aVarA.f21621a);
                    int iA4 = C3294f.A(aVarA.b);
                    rect.set(iA3, iA4, iA2 + iA3, iA + iA4);
                } else {
                    rect = null;
                }
            }
        } else {
            j.a aVarA2 = e6.j.a(this.f1652i.f1065a);
            if (aVarA2 == null) {
                Log.w("ZoomMap", "getZoomMapRIO, tag not define", new Object[0]);
                aVarA2 = new j.a(0, 0, 0, 0);
            }
            int i10 = aVarA2.f21621a;
            int i11 = aVarA2.d + i10;
            int i12 = aVarA2.b;
            rect.set(i10, i12, i11, aVarA2.f21622c + i12);
        }
        B3.c<Boolean> cVar3 = this.f1651h;
        this.f1067a.onAsdChanged(new D3.a(cVar3.f1066c ? cVar3.f1065a : null, rect, this.f1655l));
    }

    @Override // B3.d
    @JacocoForceIgnore
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "ZoomMap";
    }

    @Override // B3.d
    public final boolean g() {
        this.f1656m = C0998h.d(this.b);
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.d
    public final void j(CaptureResult captureResult) {
        float fE;
        Rect rect = this.f1656m;
        CaptureRequest request = captureResult.getRequest();
        float f10 = Wb.g.f9889a;
        try {
            fE = ((Float) request.get(CaptureRequest.CONTROL_ZOOM_RATIO)).floatValue();
        } catch (IllegalArgumentException unused) {
            Log.w("ZoomUtil", "getZoomRatio by capture request error", new Object[0]);
            fE = 0.0f;
        }
        if (fE <= 0.0f) {
            fE = Xb.H.e(rect, (Rect) request.get(CaptureRequest.SCALER_CROP_REGION));
        }
        this.f1655l = fE;
    }

    @Override // B3.j
    public final void q() {
        this.f1650g = m(d6.I.f20807j1.a());
        this.f1652i = m(d6.I.f20799h1.a());
        this.f1653j = m(d6.I.f20803i1.a());
        this.f1651h = m(d6.I.f20811k1.a());
    }

    @Override // B3.j
    public final void s() {
    }
}
