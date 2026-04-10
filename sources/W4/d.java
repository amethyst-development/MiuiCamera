package W4;

import A.C0542c0;
import A.W;
import A3.H2;
import Eg.V;
import Ib.f;
import Ib.g;
import P5.C0998h;
import b0.A0;
import b0.C1293d0;
import b0.K;
import c5.C1426a;
import com.android.camera.data.data.h;
import com.android.camera.data.data.j;
import com.android.camera.data.data.o;
import com.android.camera.effect.EffectController;
import com.android.camera.module.video.D;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import e0.q;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements f<c> {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9801a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f9802c;

        public a(String str, String str2, String str3) {
            this.f9801a = str;
            this.b = str2;
            this.f9802c = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.a(this.f9801a, aVar.f9801a) && l.a(this.b, aVar.b) && l.a(this.f9802c, aVar.f9802c);
        }

        public final int hashCode() {
            return this.f9802c.hashCode() + H2.b(this.f9801a.hashCode() * 31, 31, this.b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("GlobalParam(whiteBalance=");
            sb2.append(this.f9801a);
            sb2.append(", exposureTime=");
            sb2.append(this.b);
            sb2.append(", iso=");
            return W.h(sb2, this.f9802c, ")");
        }
    }

    @Override // Ib.f
    public final String a() {
        return "M_manual_";
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012c  */
    @Override // Ib.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, g params) {
        a aVar;
        String str;
        c cVar = (c) obj;
        l.f(params, "params");
        params.a(cVar.f9800c, "attr_ev");
        int iK = j.k();
        String str2 = C1426a.f11683a;
        params.a((-1 == iK || 1000 == iK) ? TtmlNode.TEXT_EMPHASIS_AUTO : V.d((1000 - iK) / 10), "attr_focus_position");
        int i10 = cVar.f9799a;
        if (167 == i10) {
            String strL = Z.a.a().l("pref_camera_whitebalance_key_new", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            l.e(strL, "getString(...)");
            String strL2 = Z.a.a().l("pref_qc_camera_exposuretime_key", SessionDescription.SUPPORTED_SDP_VERSION);
            l.e(strL2, "getString(...)");
            String strL3 = Z.a.a().l("pref_qc_camera_iso_key", SessionDescription.SUPPORTED_SDP_VERSION);
            l.e(strL3, "getString(...)");
            aVar = new a(strL, strL2, strL3);
        } else if (D.l().booleanValue()) {
            String strL4 = Z.a.f().l("pref_qc_pro_video_whitebalance_k_value_key", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            l.e(strL4, "getString(...)");
            A0 a02 = (A0) Z.a.a().v(A0.class);
            if (a02 != null) {
                q qVarF = Z.a.f();
                String componentValue = a02.getComponentValue(qVarF.B(qVarF.f21573r));
                if (componentValue == null) {
                    componentValue = SessionDescription.SUPPORTED_SDP_VERSION;
                }
                String strL5 = Z.a.a().l("pref_qc_pro_video_camera_iso_key", SessionDescription.SUPPORTED_SDP_VERSION);
                l.e(strL5, "getString(...)");
                aVar = new a(strL4, componentValue, strL5);
            }
        } else {
            aVar = new a(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE, SessionDescription.SUPPORTED_SDP_VERSION, SessionDescription.SUPPORTED_SDP_VERSION);
        }
        params.a(C1426a.a(aVar.f9801a), "attr_awb");
        params.a(C1426a.b(aVar.b), "attr_et");
        params.a(C1426a.i(aVar.f9802c), "attr_iso");
        int iA = F3.f.T().A();
        int i11 = cVar.b;
        if (i11 != iA) {
            str = i11 == F3.f.T().j() ? "tele" : i11 == F3.f.T().s() ? "ultratele" : i11 == F3.f.T().x() ? "wide" : i11 == F3.f.T().m() ? "front" : (i11 == F3.f.T().h() && C3593b.C0436b.f29857a.e.R6()) ? "macro" : null;
        }
        if (str != null) {
            params.a(str, "attr_lens");
        }
        params.a(V.c(EffectController.q().f12940i), "attr_focus_peak");
        params.a(V.c(EffectController.q().f12941j), "attr_exposure_feedback");
        String strN = o.n();
        String str3 = "off";
        if (l.a(strN, "off")) {
            strN = "false";
        }
        params.a(strN, "attr_reference_line");
        params.a(V.c(o.K()), "attr_gradient");
        params.a(V.c(o.E()), "attr_center_mark");
        params.a(Wb.g.n(h.J(i10)), "attr_zoom_ratio");
        K k10 = (K) Z.a.a().v(K.class);
        l.c(k10);
        int i12 = Ch.j.i(-1, k10.getComponentValue(i10));
        params.a(i12 == 0 ? "average_photometry" : 1 == i12 ? "center_weight" : 2 == i12 ? "center_photometry" : "unspecified", "attr_auto_exposure");
        String strM = C1426a.m(i11, i10);
        if (strM != null) {
            params.a(strM, "attr_sat_device");
        }
        if (cVar.d) {
            boolean zX = j.X();
            int iR = C0998h.R(F3.f.T().P());
            boolean zV = ((C1293d0) C0542c0.g(C1293d0.class)).v();
            if (iR == 1) {
                if (zX) {
                    str3 = "48M_ON";
                }
            } else if (iR == 2) {
                if (zX) {
                    str3 = "64M_ON";
                }
            } else if (zV) {
                str3 = "108M_ON";
            }
            params.a(str3, "attr_supreme_pixel_value");
        }
    }

    @Override // Ib.f
    public final Class<c> c() {
        return c.class;
    }
}
