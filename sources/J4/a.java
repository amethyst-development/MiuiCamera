package J4;

import Eg.V;
import Ib.f;
import Ib.g;
import P5.C0996g;
import P5.C0998h;
import P5.M;
import P9.o;
import P9.p;
import P9.t;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.protocol.ICustomCaptureResult;
import d6.C2215h;
import d6.I;
import d6.J;
import d6.K;
import e6.C2257a;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import kotlin.jvm.internal.l;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements f<o<?>> {
    @Override // Ib.f
    public final String a() {
        return "key_picture_save";
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x03fe  */
    @Override // Ib.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, g params) {
        boolean z4;
        C2257a c2257aA;
        o oVar = (o) obj;
        l.f(params, "params");
        TotalCaptureResult totalCaptureResult = oVar.f7768h;
        if (totalCaptureResult == null) {
            ICustomCaptureResult iCustomCaptureResult = oVar.f7766g;
            totalCaptureResult = iCustomCaptureResult != null ? ICustomCaptureResult.toTotalCaptureResult(iCustomCaptureResult, oVar.f7739H) : null;
        }
        if (totalCaptureResult == null) {
            return;
        }
        Log.d("KeyPictureSaveConvert", "convert: E", new Object[0]);
        Float f10 = (Float) totalCaptureResult.get(CaptureResult.LENS_FOCAL_LENGTH);
        Float f11 = (Float) totalCaptureResult.get(CaptureResult.LENS_APERTURE);
        Integer numValueOf = (Integer) totalCaptureResult.get(CaptureResult.SENSOR_SENSITIVITY);
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_POST_RAW_SENSITIVITY_BOOST);
        if (num != null && numValueOf != null) {
            numValueOf = Integer.valueOf((num.intValue() / 100) * numValueOf.intValue());
        }
        params.a(String.valueOf(numValueOf), "attr_picture_iso");
        params.a("NA", "attr_picture_exposure_time");
        if (((Long) totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME)) != null) {
            params.a(String.valueOf(r7.longValue() / 1000000000), "attr_picture_exposure_time");
        }
        params.a(String.valueOf((Float) K.j(totalCaptureResult, I.L, 57005)), "attr_picture_lux_index");
        params.a(String.valueOf(f11), "attr_picture_f_number");
        params.a(String.valueOf(f10), "attr_picture_focal_length");
        params.a(String.valueOf(oVar.e), "attr_time_stamp");
        p pVar = oVar.f7788r;
        l.e(pVar, "getDataParameter(...)");
        boolean z7 = (pVar.f7830a0 & 1) == 1;
        float f12 = oVar.f7751U;
        params.a((f12 > 3.0f ? 1 : (f12 == 3.0f ? 0 : -1)) < 0 || (f12 > 5.0f ? 1 : (f12 == 5.0f ? 0 : -1)) >= 0 ? "none" : z7 ? "enable" : "disable", "attr_smartfusion");
        if (oVar.f7791s0 == null) {
            oVar.f7791s0 = new t(null, false, -1, "", false, false, false, false, 0, false, false, 160);
            Log.d("ParallelTaskData", "getSaveTrackInfo by create", new Object[0]);
        }
        t tVar = oVar.f7791s0;
        l.e(tVar, "getSaveTrackInfo(...)");
        int i10 = tVar.f7913i;
        if (i10 != 0) {
            boolean z10 = C3594c.f29864j;
            boolean z11 = tVar.f7911g;
            if (z10) {
                Integer num2 = (Integer) K.j(totalCaptureResult, I.f20863y1, 57005);
                if (num2 != null) {
                    params.a(num2.toString(), "attr_banding_level");
                } else {
                    params.a("none", "attr_banding_level");
                }
                Integer num3 = (Integer) K.j(totalCaptureResult, I.f20860x1, 57005);
                if (num3 != null) {
                    params.a(num3.toString(), "attr_hal_banding");
                }
                if (z11 || tVar.f7912h) {
                    Integer num4 = (Integer) K.j(totalCaptureResult, I.f20853v1, 57005);
                    Integer num5 = (Integer) K.j(totalCaptureResult, I.f20856w1, 57005);
                    Float f13 = (Float) K.j(totalCaptureResult, I.f20867z1, 57005);
                    if (num4 != null) {
                        params.a(num4.toString(), "attr_predictive_shutter_hal");
                    }
                    if (num5 != null) {
                        params.a(num5.toString(), "attr_predictive_shutter_hal_s");
                    }
                    if (f13 != null) {
                        params.a(f13.toString(), "attr_predictive_shutter_hal_gain");
                    }
                }
            }
            if (!z11 && !tVar.f7914j) {
                params.a("off", "attr_predictive_shutter");
            } else if (i10 == 4) {
                params.a("on", "attr_predictive_shutter");
            } else {
                params.a(TtmlNode.TEXT_EMPHASIS_AUTO, "attr_predictive_shutter");
            }
        }
        params.a(String.valueOf(pVar.f7862w), "attr_picture_orientation");
        Integer num6 = (Integer) K.j(totalCaptureResult, I.f20835q2, 57005);
        Integer num7 = (Integer) K.j(totalCaptureResult, I.f20831p2, 57005);
        String str = "auto-off";
        params.a((((oVar.f7751U > oVar.f7752V ? 1 : (oVar.f7751U == oVar.f7752V ? 0 : -1)) < 0) || num6 == null) ? "none" : num6.intValue() == 0 ? "off" : (num6.intValue() == 1 && num7 != null && num7.intValue() == 1) ? "auto-on" : (num6.intValue() == 1 && num7 != null && num7.intValue() == 0) ? "auto-off" : "on", "attr_sdsr");
        e6.f fVarB = e6.f.b((byte[]) K.j(totalCaptureResult, I.f20812k2, 57005));
        Integer num8 = (Integer) K.j(totalCaptureResult, I.f20839r2, 57005);
        if (num8 != null && num8.intValue() == 1) {
            params.a("depth_fusion", "attr_extended_depth");
        } else if (fVarB == null || !fVarB.a()) {
            params.a("off", "attr_extended_depth");
        } else {
            params.a("shallow_depth", "attr_extended_depth");
        }
        List<String> list = M.f6804a;
        byte[] bArr = (byte[]) K.j(totalCaptureResult, I.f20761V1, 47806);
        int i11 = -1;
        if (bArr != null) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
            if (byteBufferOrder.remaining() >= 8) {
                byteBufferOrder.getFloat();
                i11 = byteBufferOrder.getInt();
            }
        }
        params.a(String.valueOf(i11), "attr_focus_type");
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP != null && (c2257aA = M.a(totalCaptureResult, C0998h.j(c0996gP), C0998h.k(c0996gP))) != null) {
            params.a(String.valueOf(c2257aA.b), "attr_adrc");
        }
        if (C0998h.L1(c0996gP)) {
            if (!tVar.e) {
                params.a("off", "attr_wide_ldc_status");
            } else if (tVar.f7910f) {
                params.a("on", "attr_wide_ldc_status");
            } else {
                params.a("none", "attr_wide_ldc_status");
            }
        }
        if (c0996gP != null && c0996gP.B0(C2215h.e.b()) && C0998h.x2(tVar.f7916l, c0996gP)) {
            params.a(tVar.f7915k ? "on" : "off", "attr_super_clear_face_status");
        }
        Boolean bool = (Boolean) K.j(totalCaptureResult, I.f20697B, 57005);
        if (bool != null) {
            params.a(bool.booleanValue() ? "on" : "off", "attr_mfnr");
        } else {
            params.a("none", "attr_mfnr");
        }
        Integer num9 = (Integer) K.j(totalCaptureResult, I.f20772Z0, 47806);
        if (num9 != null && (num9.intValue() == 1 || num9.intValue() == 5)) {
            params.a(num9.toString(), "attr_sn_mode");
        } else if (num9 != null) {
            params.a("off", "attr_sn_mode");
        } else {
            params.a("none", "attr_sn_mode");
        }
        Float f14 = (Float) totalCaptureResult.get(CaptureResult.LENS_FOCUS_DISTANCE);
        if (f14 != null) {
            params.a(String.valueOf(1 / f14.floatValue()), "attr_focus_distance");
        }
        Boolean bool2 = (Boolean) K.j(totalCaptureResult, I.f20817m0, 47806);
        if (bool2 != null) {
            params.a(bool2.booleanValue() ? "on" : "off", "attr_sr");
        } else {
            params.a("none", "attr_sr");
        }
        Boolean bool3 = tVar.f7908a;
        if (bool3 != null) {
            params.a(V.c(bool3.booleanValue()), "attr_intelligent_bokeh");
        }
        if (tVar.b) {
            params.a(V.a(tVar.f7909c), "attr_ai_beauty_status");
            params.a(tVar.d, "attr_ai_beauty");
        }
        if (c0996gP != null) {
            J<CaptureResult.Key<byte[]>> j10 = I.f20868z2;
            if (c0996gP.B0(j10.b())) {
                boolean z12 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.u1()) {
                    byte[] bArr2 = (byte[]) K.j(totalCaptureResult, j10, 47806);
                    params.a((bArr2 == null || bArr2.length == 0) ? SessionDescription.SUPPORTED_SDP_VERSION : String.valueOf((int) bArr2[0]), "attr_dsac_quick_shot");
                }
            }
        }
        Boolean bool4 = (Boolean) K.j(totalCaptureResult, I.f20825o0, 47806);
        Boolean bool5 = (Boolean) K.j(totalCaptureResult, I.f20829p0, 47806);
        Boolean bool6 = (Boolean) K.j(totalCaptureResult, I.f20833q0, 47806);
        Boolean bool7 = (Boolean) K.j(totalCaptureResult, I.f20837r0, 47806);
        if (bool4 != null ? bool4.booleanValue() : false) {
            z4 = true;
        } else {
            if (!(bool6 != null ? bool6.booleanValue() : false)) {
                if (!(bool7 != null ? bool7.booleanValue() : false)) {
                    if (!(bool5 != null ? bool5.booleanValue() : false)) {
                        z4 = false;
                    }
                }
            }
        }
        Integer num10 = (Integer) K.j(totalCaptureResult, I.f20795g0, 57005);
        if (num10 != null && num10.intValue() == 1) {
            str = "on";
        } else if (num10 != null && num10.intValue() == 2 && z4) {
            str = "auto-on";
        } else if (num10 == null || num10.intValue() != 2 || z4) {
            str = "off";
        }
        params.a(str, "attr_hdr");
        params.a(oVar.f7735D ? "on" : "off", "attr_livephoto");
        params.a(oVar.f7753W, "attr_picture_name");
        Log.d("KeyPictureSaveConvert", "trackPictureData: X", new Object[0]);
    }

    @Override // Ib.f
    public final Class<o<?>> c() {
        return o.class;
    }
}
