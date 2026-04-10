package A4;

import Cg.m;
import Ib.g;
import Tc.v;
import c5.C1426a;
import com.android.camera.module.L;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.mimoji.common.bean.MimojiBgItem;
import com.xiaomi.mimoji.common.bean.MimojiItem;
import com.xiaomi.mimoji.common.bean.MimojiTimbreItem;
import e0.q;
import h0.AbstractC2668c;
import kotlin.jvm.internal.l;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Ib.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f851a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.Z():void, A3.Q0.ac(java.lang.String, boolean):void, A3.Q0.m(int, int):void, N5.I.X(int):void, T4.a.b(java.lang.String):void, com.android.camera.fragment.diraudio.FragmentAudioGain.onManuallyDataChanged(java.lang.String, int):void, com.android.camera.fragment.modeselector.FragmentZoomView.L4():void, com.android.camera.module.VideoBase.trackVideoRecorded(Hb.a):void, com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule.b.onPictureTaken(byte[], android.hardware.camera2.CaptureResult):void, s3.d.O0(int, com.android.camera.module.video.q):void, u4.a.a():void] */
    public /* synthetic */ a(int i10) {
        this.f851a = i10;
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f851a) {
            case 0:
                return TtmlNode.COMBINE_ALL;
            case 1:
                return "key_common";
            default:
                return "key_mimoji_normal_save";
        }
    }

    @Override // Ib.a
    public final void d(g params) {
        String strJ;
        int i10 = this.f851a;
        l.f(params, "params");
        switch (i10) {
            case 0:
                String str = params.f3743c;
                if (str != null && (m.P(str, "key_", false) || str.equals("M_capture_"))) {
                    if (Z.a.f().N()) {
                        strJ = "M_idphoto";
                    } else {
                        q qVarF = Z.a.f();
                        strJ = C1426a.j(qVarF.B(qVarF.f21573r));
                    }
                    params.f3742a.putIfAbsent("attr_module_name", strJ);
                }
                boolean zK = Z.a.f().K();
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.getClass();
                if (!C3593b.G() || C3299k.a()) {
                    if (C3294f.t()) {
                        params.f3742a.putIfAbsent("attr_sensor_id", "fold");
                    } else if (C3294f.w()) {
                        params.f3742a.putIfAbsent("attr_sensor_id", "second_screen");
                    } else {
                        params.f3742a.putIfAbsent("attr_sensor_id", zK ? "front" : "back");
                    }
                } else if (C3299k.b()) {
                    params.f3742a.putIfAbsent("attr_sensor_id", "unfold_selfie");
                } else if (C3594c.d()) {
                    params.f3742a.putIfAbsent("attr_sensor_id", zK ? "unfold_front" : "unfold");
                } else if (C3594c.c()) {
                    params.f3742a.putIfAbsent("attr_sensor_id", zK ? "front" : "back");
                }
                params.f3742a.putIfAbsent("attr_test_model", C3594c.g() ? SessionDescription.SUPPORTED_SDP_VERSION : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
                break;
            case 1:
                params.a("click", "attr_trigger_mode");
                params.f3742a.putIfAbsent("attr_value", C1426a.j(L.f15593a));
                break;
            default:
                AbstractC2668c abstractC2668cA = Z.a.d().a(v.class);
                l.e(abstractC2668cA, "get(...)");
                v vVar = (v) abstractC2668cA;
                MimojiItem mimojiItemA = vVar.a(3);
                MimojiTimbreItem mimojiTimbreItem = mimojiItemA instanceof MimojiTimbreItem ? (MimojiTimbreItem) mimojiItemA : null;
                params.a(mimojiTimbreItem != null ? Integer.valueOf(mimojiTimbreItem.f19368a) : "null", "attr_mimoji_change_timbre");
                MimojiItem mimojiItemA2 = vVar.a(2);
                MimojiBgItem mimojiBgItem = mimojiItemA2 instanceof MimojiBgItem ? (MimojiBgItem) mimojiItemA2 : null;
                params.a(mimojiBgItem != null ? Integer.valueOf(mimojiBgItem.d) : "null", "attr_mimoji_change_background");
                break;
        }
    }
}
