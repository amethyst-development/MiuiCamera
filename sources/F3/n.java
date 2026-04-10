package F3;

import A.W1;
import A.b4;
import A3.B;
import A3.C0671c2;
import P5.C0996g;
import P5.C0998h;
import V3.InterfaceC1065d0;
import Xb.C1116f;
import Z.a;
import a0.C1155a;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.exifinterface.media.ExifInterface;
import b0.A0;
import b0.C1284B;
import b0.C1291c0;
import b0.C1302i;
import b0.C1305j0;
import b0.C1329w;
import b0.D;
import b0.F0;
import b0.J;
import b0.U;
import b0.V;
import b0.W0;
import c0.C1409a;
import c0.C1410b;
import c0.C1411c;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.android.camera2.compat.theme.custom.cv.widget.MiuiWidgetUtil;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.T;
import f0.Y;
import f0.d0;
import f0.s0;
import f0.u0;
import f0.v0;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import j0.C2784a;
import j6.C2797b;
import java.util.Objects;
import k0.C2825a;
import o5.C3090f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements CompletableOnSubscribe {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2696a;
    public final C3090f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Intent f2697c;
    public final int d;
    public final int e;

    public n(Context context, int i10, int i11, C3090f c3090f, Intent intent) {
        this.f2696a = context;
        this.d = i10;
        this.e = i11;
        this.b = c3090f;
        this.f2697c = intent;
    }

    public static void a(C1409a c1409a, C1410b c1410b, C1411c c1411c, C1302i c1302i, int i10) {
        c1409a.s(i10);
        c1410b.m(i10);
        if (c1411c.isSwitchOn(c1411c.b)) {
            c1411c.f11607c = C1411c.k(i10);
        }
        if (c1302i.getComponentValue(c1302i.f11291f).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            c1302i.f11290c = C1302i.i(i10);
            c1302i.d = c1302i.j();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    @Override // io.reactivex.CompletableOnSubscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void subscribe(CompletableEmitter completableEmitter) throws Exception {
        Intent intent;
        e0.q qVar;
        int i10;
        int i11;
        SimpleArrayMap simpleArrayMap;
        Log.d("PreDataSetup", "reInit ,  resetType = " + this.e, new Object[0]);
        L3.l.g().m("switch_prefix_data_setup");
        int i12 = this.d;
        int iZ = Z.a.f().z();
        int i13 = Z.a.f().f21573r;
        int i14 = this.e;
        C3090f c3090f = this.b;
        Intent intent2 = this.f2697c;
        e0.q qVarF = Z.a.f();
        W0 w0A = Z.a.a();
        s0 s0VarI = Z.a.i();
        C1155a c1155a = (C1155a) a.C0155a.f10402a.f10400a.f22313a;
        C1409a c1409a = (C1409a) w0A.v(C1409a.class);
        C1410b c1410b = (C1410b) w0A.v(C1410b.class);
        C1411c c1411c = (C1411c) w0A.v(C1411c.class);
        C1302i c1302i = (C1302i) w0A.v(C1302i.class);
        if (i12 != 185 && i12 != 210 && i12 != 213) {
            W1.c.f9761a = null;
        }
        if (i14 == 4 || i14 == 32) {
            intent = intent2;
            if (c3090f != null) {
                c3090f.D(null);
            }
            Z.a.g().z();
            s0VarI.z();
            SparseArray<SimpleArrayMap> sparseArray = c1155a.f10662a;
            if (sparseArray != null) {
                sparseArray.clear();
            }
        } else {
            int i15 = s0VarI.f21939I;
            if (i15 <= 0) {
                intent = intent2;
            } else {
                if (c1155a.f10662a == null) {
                    c1155a.f10662a = new SparseArray<>();
                }
                if (c1155a.f10662a.get(i15) == null) {
                    synchronized (s0VarI.f8514a) {
                        simpleArrayMap = new SimpleArrayMap();
                        intent = intent2;
                        simpleArrayMap.putAll(s0VarI.b);
                    }
                    c1155a.f10662a.put(i15, simpleArrayMap);
                }
            }
        }
        int iC = qVarF.C(i12, e0.p.r(i12), qVarF.z(), com.android.camera.data.data.h.o0());
        int iR = e0.p.r(iC & 255);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.S0();
        int iA = c1155a.a(iC, iR, s0VarI);
        c1155a.b(iA, iC, s0VarI);
        if (iA > 0) {
            qVar = qVarF;
            c1155a.c(iA, w0A, iC, new com.android.camera.data.data.c[]{(com.android.camera.data.data.c) w0A.v(C1284B.class), (com.android.camera.data.data.c) w0A.v(J.class)});
        } else {
            qVar = qVarF;
        }
        a(c1409a, c1410b, c1411c, c1302i, i12);
        String str = Z.a.i().f21945l;
        if (!TextUtils.isEmpty(str)) {
            if (String.valueOf(41020).equals(str)) {
                c3593b.z();
            }
            Z.a.i().f21945l = null;
        }
        C0996g c0996gO = f.T().O(C2825a.b(iZ, i12, true));
        u0 u0Var = (u0) s0VarI.v(u0.class);
        if (c0996gO == null || (i14 & 256) == 256) {
            int iF = C1116f.f(intent);
            v0 v0VarB = v0.b(i12);
            v0VarB.e = C0671c2.l(i12, iF);
            v0VarB.d = C0671c2.o(i12);
            C0671c2.q(i12);
            u0Var.c(v0VarB);
        } else {
            if (this.f2697c.getStringExtra("android.intent.extra.CAMERA_LENS_MODE") != null || this.f2697c.getStringExtra("android.intent.extra.CAMERA_CV_TYPE") != null || this.f2697c.getStringExtra("android.intent.extra.CAMERA_CC_LOCK") != null || this.f2697c.getStringExtra("android.intent.extra.CAMERA_MASTER_FILTER_MODE") != null || this.f2697c.getStringExtra("android.intent.extra.CAMERA_PRO_STYLE_MODE") != null) {
                MiuiWidgetUtil.setWidgetIntentInfo(intent);
            }
            ((C2784a.C0314a) Z.a.h()).d(i12, iZ, c0996gO, i13, this.e, C3593b.J());
            U u10 = (U) w0A.v(U.class);
            Log.d("PreDataSetup", "[VideoSwitch] reInitData: configRatio = " + u10.getComponentValue(i12), new Object[0]);
            if (u10.getComponentValue(i12).equals("2.39x1")) {
                v.m0(i12, true);
            } else if (u10.f11228c) {
                v.m0(i12, false);
            }
            a(c1409a, c1410b, c1411c, c1302i, i12);
            V v2 = (V) w0A.v(V.class);
            if (v2 != null && i12 == 167 && com.android.camera.data.data.j.X() && ((C0998h.h1(c0996gO) && v2.isSwitchOn(i12)) || (C0998h.C3(c0996gO) && v2.l(i12)))) {
                v2.setComponentValue(160, "JPEG");
            }
            if (i12 != 167) {
                if (i12 == 163) {
                    c3593b.z();
                }
            } else if (com.android.camera.data.data.j.X() || (com.android.camera.data.data.j.Q(i12) && (c0996gO.e0() & 4) == 0)) {
                ((C1329w) w0A.v(C1329w.class)).k(i12, true);
            } else {
                ((C1329w) w0A.v(C1329w.class)).k(i12, false);
            }
            if (i12 == 167) {
                D d = (D) w0A.v(D.class);
                d.E(i12);
                if (c3593b.e.h7()) {
                    String persistValue = d.getPersistValue(i12);
                    boolean z7 = persistValue.equals(ExifInterface.GPS_MEASUREMENT_3D) || persistValue.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                    if ((!((F0) Z.a.a().v(F0.class)).e || !((A0) Z.a.a().v(A0.class)).e) && z7) {
                        d.setComponentValue(i12, SessionDescription.SUPPORTED_SDP_VERSION);
                    }
                }
            }
            if (L.m(i12) && v.v(i12)) {
                D d10 = (D) w0A.v(D.class);
                Objects.requireNonNull(d10);
                d10.B(i12, v.v(i12));
            }
            InterfaceC1065d0.impl().ifPresent(new W1(this, 3));
            int i16 = this.d;
            if (i16 == 162 ? com.android.camera.data.data.j.c0(i16) : false) {
                d0 d0Var = (d0) Z.a.i().v(d0.class);
                if (d0Var != null) {
                    com.android.camera.data.data.j.A0(this.d, false);
                    d0Var.N(this.d, false);
                }
                if (com.android.camera.data.data.h.A0(this.d) && ((b0.L) Z.a.a().v(b0.L.class)).isSwitchOn(this.d)) {
                    ((T) Z.a.i().v(Y.class)).h(i12);
                }
                Z.a.a().t(C1305j0.class).ifPresent(new B(this, 3));
                if (com.android.camera.data.data.o.m0(this.d)) {
                    com.android.camera.data.data.o.B0(this.d, !((C1291c0) Z.a.a().v(C1291c0.class)).g());
                }
                v0 v0VarB2 = v0.b(i12);
                v0VarB2.e = C0671c2.l(i12, C1116f.f(intent));
                v0VarB2.d = C0671c2.o(i12);
                C0671c2.q(i12);
                u0Var.c(v0VarB2);
                c3593b.e.getClass();
                Z.a.i().m("pref_camera_super_night_mode", false);
                e0.q qVar2 = qVar;
                if (!(C2797b.f22994j ? C2797b.f22974R : true)) {
                    switch (qVar2.f21577v) {
                        case 1:
                            String str2 = Z.a.i().f21943j;
                            if (!TextUtils.isEmpty(str2)) {
                                i10 = 0;
                                b4.e(this.f2696a, this.f2696a.getString(R.string.exb, str2), false);
                            } else {
                                i10 = 0;
                            }
                            break;
                        case 2:
                            b4.c(this.f2696a, R.string.exc, false);
                            i10 = 0;
                            break;
                        case 3:
                            i11 = 0;
                            b4.c(this.f2696a, R.string.exd, false);
                            i10 = i11;
                            break;
                        case 4:
                            i11 = 0;
                            b4.c(this.f2696a, R.string.exa, false);
                            i10 = i11;
                            break;
                        case 5:
                            i11 = 0;
                            b4.c(this.f2696a, R.string.exa, false);
                            i10 = i11;
                            break;
                        case 6:
                            i11 = 0;
                            b4.c(this.f2696a, R.string.ex7, false);
                            i10 = i11;
                            break;
                        case 7:
                            i11 = 0;
                            b4.c(this.f2696a, R.string.exa, false);
                            i10 = i11;
                            break;
                    }
                    qVar2.f21577v = i10;
                }
            } else {
                int i17 = this.d;
                if (i17 == 162 ? com.android.camera.data.data.h.A0(i17) : false) {
                }
                if (com.android.camera.data.data.h.A0(this.d)) {
                    ((T) Z.a.i().v(Y.class)).h(i12);
                }
                Z.a.a().t(C1305j0.class).ifPresent(new B(this, 3));
                if (com.android.camera.data.data.o.m0(this.d)) {
                }
                v0 v0VarB22 = v0.b(i12);
                v0VarB22.e = C0671c2.l(i12, C1116f.f(intent));
                v0VarB22.d = C0671c2.o(i12);
                C0671c2.q(i12);
                u0Var.c(v0VarB22);
                c3593b.e.getClass();
                Z.a.i().m("pref_camera_super_night_mode", false);
                e0.q qVar22 = qVar;
                if (!(C2797b.f22994j ? C2797b.f22974R : true)) {
                }
            }
        }
        completableEmitter.onComplete();
        L3.l.g().c("switch_prefix_data_setup");
    }
}
