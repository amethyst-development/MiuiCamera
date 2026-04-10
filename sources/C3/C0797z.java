package C3;

import A.C0535a3;
import A.J2;
import P5.C0998h;
import S3.g;
import V3.InterfaceC1087o0;
import V3.InterfaceC1103x;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Optional;

/* JADX INFO: renamed from: C3.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0797z extends B3.j<BaseModule> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public B3.c<Integer> f1640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public B3.c<Float[]> f1641h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Rect f1646m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f1647n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1648o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1642i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f1643j = new RectF();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Matrix f1644k = new Matrix();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Matrix f1645l = new Matrix();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final HashMap<Integer, V.g> f1649p = new HashMap<>();

    @Override // B3.d
    public final void a() {
    }

    @Override // B3.d
    public final void b() {
        BaseModule baseModule;
        HashMap<Integer, V.g> map;
        BaseModule baseModule2 = this.f1067a;
        Optional optionalD = g.a.f8386a.d(InterfaceC1103x.class);
        if (optionalD.isPresent() && this.f1640g.f1065a != null) {
            ((InterfaceC1103x) optionalD.get()).enableResetTouchAf(this.f1640g.f1065a.intValue() == 0 && this.f1642i != 0);
            this.f1642i = this.f1640g.f1065a.intValue();
        }
        Rect rect = new Rect();
        Float[] fArr = this.f1641h.f1065a;
        if (fArr != null) {
            Float[] fArr2 = fArr;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int i10 = 0;
            boolean z4 = false;
            boolean z7 = false;
            while (true) {
                int length = fArr2.length;
                map = this.f1649p;
                if (i10 >= length) {
                    break;
                }
                int i11 = i10 + 1;
                Rect rect2 = new Rect(Math.round(fArr2[i10].floatValue()), Math.round(fArr2[i11].floatValue()), Math.round(fArr2[i10 + 2].floatValue() + fArr2[i10].floatValue()), Math.round(fArr2[i10 + 3].floatValue() + fArr2[i11].floatValue()));
                if (rect2.width() > 0 && rect2.height() > 0) {
                    int i12 = i10 + 4;
                    if (Math.round(fArr2[i12].floatValue()) != 4) {
                        Rect rect3 = new Rect();
                        Matrix matrix = this.f1644k;
                        matrix.reset();
                        Matrix matrix2 = this.f1645l;
                        matrix2.reset();
                        int cameraDisplayOrientation = baseModule2.getCameraDisplayOrientation();
                        BaseModule baseModule3 = baseModule2;
                        J2 j2B = baseModule2.getModuleCallback().B();
                        Optional optional = optionalD;
                        int i13 = j2B.f78t;
                        int i14 = j2B.f77s;
                        boolean z10 = z4;
                        boolean z11 = z7;
                        Xb.H.c(matrix, this.f1646m, this.f1647n);
                        C0535a3.z(matrix2, this.f1648o, cameraDisplayOrientation, i14, i13, i14 / 2, i13 / 2, this.f1646m.width(), this.f1646m.height());
                        RectF rectF = this.f1643j;
                        rectF.set(rect2);
                        matrix.mapRect(rectF);
                        matrix2.mapRect(rectF);
                        rect3.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                        int iRound = Math.round(fArr2[i12].floatValue());
                        int i15 = i10 + 5;
                        int iRound2 = Math.round(fArr2[i15].floatValue());
                        int i16 = i10 + 6;
                        V.g gVar = new V.g(rect3, iRound, iRound2, Math.round(fArr2[i16].floatValue()));
                        Log.d("CinematicFocusMultipleASD", "rect:" + rect3 + " trackMode:" + Math.round(fArr2[i12].floatValue()) + " id:" + Math.round(fArr2[i15].floatValue()) + " focusPart:" + Math.round(fArr2[i16].floatValue()), new Object[0]);
                        V.g gVar2 = map.get(Integer.valueOf(Math.round(fArr2[i15].floatValue())));
                        if (gVar2 == null) {
                            gVar2 = new V.g(null, 0, Math.round(fArr2[i15].floatValue()), 0);
                        }
                        gVar.f8854g = gVar2.d;
                        gVar.f8853f = gVar2.f8852c;
                        gVar.e = gVar2.b;
                        arrayList.add(gVar);
                        arrayList2.add(Integer.valueOf(iRound2));
                        if (iRound == 1 || iRound == 2) {
                            z7 = z11;
                            z10 = true;
                        } else if (iRound == 3) {
                            rect.set(rect3);
                            z7 = true;
                        } else {
                            z7 = z11;
                        }
                        map.put(Integer.valueOf(Math.round(fArr2[i15].floatValue())), gVar);
                        i10 += 8;
                        baseModule2 = baseModule3;
                        optionalD = optional;
                        z4 = z10;
                    }
                }
                BaseModule baseModule4 = baseModule2;
                Optional optional2 = optionalD;
                boolean z12 = z4;
                boolean z13 = z7;
                int i17 = i10 + 5;
                if (Math.round(fArr2[i17].floatValue()) > 0) {
                    arrayList2.add(Integer.valueOf(Math.round(fArr2[i17].floatValue())));
                }
                i10 += 8;
                baseModule2 = baseModule4;
                optionalD = optional2;
                z4 = z12;
                z7 = z13;
            }
            baseModule = baseModule2;
            Optional optional3 = optionalD;
            boolean z14 = z4;
            boolean z15 = z7;
            if (arrayList2.isEmpty() && map.size() > 0) {
                map.clear();
            }
            InterfaceC1087o0.impl().ifPresent(new C0796y(arrayList, z14, z15, 0));
            if (optional3.isPresent()) {
                ((InterfaceC1103x) optional3.get()).setFocusType(z15 ? "manual" : TtmlNode.TEXT_EMPHASIS_AUTO);
                ((InterfaceC1103x) optional3.get()).setAlgoStatus(arrayList2.isEmpty() ? "off" : "on");
            }
        } else {
            baseModule = baseModule2;
        }
        if (baseModule.isRecording() && com.android.camera.data.data.o.A(baseModule.getModuleIndex())) {
            baseModule.setTrackRect(rect, !rect.isEmpty() ? 1 : 0);
        }
    }

    @Override // B3.d
    public final boolean c() {
        return com.android.camera.data.data.v.A();
    }

    @Override // B3.d
    public final int d() {
        return 0;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "CinematicFocusMultipleASD";
    }

    @Override // B3.d
    public final boolean g() {
        this.f1646m = C0998h.d(this.b);
        this.f1648o = Z.a.f().K();
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.d
    public final void j(CaptureResult captureResult) {
        Integer num = (Integer) d6.K.j(captureResult, d5.l.b, 57005);
        if (num == null || num.intValue() != 1) {
            this.f1647n = Wb.g.h(this.f1646m, captureResult);
        } else {
            this.f1647n = Xb.H.e(this.f1646m, (Rect) captureResult.getRequest().get(CaptureRequest.SCALER_CROP_REGION));
        }
    }

    @Override // B3.j
    public final void q() {
        this.f1640g = m(d5.l.f20677f.a());
        this.f1641h = m(d5.l.f20678g.a());
    }

    @Override // B3.j
    public final void s() {
    }
}
