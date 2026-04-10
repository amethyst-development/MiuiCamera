package W4;

import A.C0542c0;
import Ch.j;
import Ib.f;
import Ib.g;
import android.text.TextUtils;
import b0.C1317p0;
import b0.C1320r0;
import b0.C1329w;
import b0.C1330w0;
import b0.K0;
import b0.L0;
import b0.P0;
import b0.R0;
import b0.T0;
import b0.V;
import c5.C1426a;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import com.android.camera.data.data.v;
import com.android.camera.effect.EffectController;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import e0.q;
import f0.O;
import g0.C2618a;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9798a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u4.a.a():void, u4.a.b.create():java.util.List<Ib.f<? extends java.lang.Object>>] */
    public /* synthetic */ b(int i10) {
        this.f9798a = i10;
    }

    public static String d(String str) {
        String strL = Z.a.j().l(str, "");
        C2618a c2618a = (C2618a) Z.a.j().v(C2618a.class);
        if (TextUtils.isEmpty(strL) || TextUtils.equals(strL, "Default")) {
            return "none";
        }
        if (c2618a == null || !c2618a.f22194a) {
            return "custom";
        }
        l.c(strL);
        return strL;
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f9798a) {
            case 0:
                return "M_manual_";
            default:
                return "M_movie_";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        switch (this.f9798a) {
            case 0:
                a aVar = (a) obj;
                l.f(params, "params");
                params.a(Long.valueOf(aVar.f9797a), "attr_time_stamp");
                V v2 = (V) Z.a.a().v(V.class);
                l.c(v2);
                String componentValue = v2.getComponentValue(167);
                params.a(String.valueOf("RAW".equals(componentValue)), "attr_raw");
                params.a(String.valueOf("Ultra RAW".equals(componentValue)), "attr_ultra_raw");
                C1329w c1329w = (C1329w) Z.a.a().v(C1329w.class);
                l.c(c1329w);
                params.a(SessionDescription.SUPPORTED_SDP_VERSION.equals(c1329w.getComponentValue(167)) ? "vivid" : "classic", "attr_color_type");
                params.a(Eg.V.c(h.I0(aVar.b)), "attr_histogram");
                int iL = EffectController.q().l();
                params.a(C1426a.c(iL), "attr_filter");
                params.a(C1426a.d(h.w(iL, false)), "attr_value_filter");
                params.a(String.valueOf(o.K()), "attr_gradient");
                params.a(String.valueOf(o.E()), "attr_center_mark");
                if (Z.a.i().f21934D) {
                    String componentValue2 = ((R0) C0542c0.g(R0.class)).getComponentValue(160);
                    String componentValue3 = ((C1317p0) C0542c0.g(C1317p0.class)).getComponentValue(160);
                    String componentValue4 = ((C1320r0) C0542c0.g(C1320r0.class)).getComponentValue(160);
                    String componentValue5 = ((P0) C0542c0.g(P0.class)).getComponentValue(160);
                    String componentValue6 = ((T0) C0542c0.g(T0.class)).getComponentValue(160);
                    l.c(componentValue2);
                    params.a(Eg.V.l(Integer.parseInt(componentValue2)), "attr_tone");
                    l.c(componentValue3);
                    params.a(Eg.V.l(Integer.parseInt(componentValue3)), "attr_color_warm");
                    l.c(componentValue4);
                    params.a(Eg.V.l(Integer.parseInt(componentValue4)), "attr_color_cm");
                    l.c(componentValue5);
                    params.a(Eg.V.l(Integer.parseInt(componentValue5)), "attr_detail_texture");
                    l.c(componentValue6);
                    params.a(Eg.V.l(Integer.parseInt(componentValue6)), "attr_detail_vibrance");
                    params.a(d("pref_camera_style_workspace_used_key"), "attr_custom_picturestyle_template");
                    params.a(d("pref_camera_manual_workspace_used_key"), "attr_custom_parameter_template");
                } else {
                    String valueDisplayStringNotFromResource = ((C1330w0) C0542c0.g(C1330w0.class)).getValueDisplayStringNotFromResource(160);
                    String valueDisplayStringNotFromResource2 = ((L0) C0542c0.g(L0.class)).getValueDisplayStringNotFromResource(160);
                    String valueDisplayStringNotFromResource3 = ((K0) C0542c0.g(K0.class)).getValueDisplayStringNotFromResource(160);
                    params.a(valueDisplayStringNotFromResource, "attr_contrast");
                    params.a(valueDisplayStringNotFromResource2, "attr_sharpness");
                    params.a(valueDisplayStringNotFromResource3, "attr_saturation");
                }
                params.a(C1426a.h(), "attr_ultra_pixel");
                break;
            default:
                X4.a aVar2 = (X4.a) obj;
                l.f(params, "params");
                v.B();
                v.y();
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                c3593b.A();
                q qVarF = Z.a.f();
                String strValueOf = String.valueOf(j.i(0, ((O) Z.a.i().v(O.class)).getComponentValue(qVarF.B(qVarF.f21573r))));
                strValueOf.getClass();
                params.a(!strValueOf.equals(SessionDescription.SUPPORTED_SDP_VERSION) ? !strValueOf.equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? "close" : "widescreen" : "normal", "attr_flare");
                params.a(aVar2.f10041a, "attr_focus_ai");
                c3593b.A();
                params.a(aVar2.b, "attr_focus_ai_status");
                params.a("attr_none", "attr_movie_template");
                params.a("null", "attr_ai_zoom");
                params.a("null", "attr_zoom_speed");
                params.a("null", "attr_zoom_reverse");
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f9798a) {
            case 0:
                return a.class;
            default:
                return X4.a.class;
        }
    }
}
