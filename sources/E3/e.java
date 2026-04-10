package E3;

import androidx.annotation.NonNull;
import b0.C1293d0;
import com.android.camera.effect.EffectController;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import e0.q;
import ea.C2265a;
import f0.C2300b;
import f0.s0;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends a<J, J> {
    @Override // io.reactivex.functions.Function
    public final Object apply(@NonNull Object obj) throws Exception {
        i iVar = (i) obj;
        L3.l.g().m("A4:switch_module_setup");
        Log.d("FunctionModuleSetup", "apply: module isPresent = " + iVar.b(), new Object[0]);
        if (!iVar.b()) {
            return iVar;
        }
        if (((J) iVar.get()).getModuleState().isDeparted()) {
            return new l(225, (J) iVar.get());
        }
        EffectController effectControllerQ = EffectController.q();
        effectControllerQ.f12940i = false;
        effectControllerQ.f12941j = false;
        effectControllerQ.f12942k = false;
        effectControllerQ.f12937f = P0.d.f6464V;
        effectControllerQ.f12938g = P0.d.f6465W;
        effectControllerQ.f12939h = P0.d.f6466Y;
        effectControllerQ.f12943l = SessionDescription.SUPPORTED_SDP_VERSION;
        effectControllerQ.E(EffectController.f12928H);
        q qVarF = Z.a.f();
        s0 s0VarI = Z.a.i();
        int iZ = qVarF.z();
        int i10 = this.f2130a;
        if (i10 == 162) {
            s0VarI.m("pref_video_speed_fast_key", false);
        } else if (i10 == 163) {
            s0VarI.m("pref_camera_square_mode_key", true);
        } else if (i10 == 167) {
            s0VarI.m("pref_camera_manual_mode_key", true);
        } else if (i10 == 169) {
            s0VarI.m("pref_video_speed_fast_key", true);
        } else if (i10 != 171) {
            if (i10 == 175) {
                ((C1293d0) Z.a.a().v(C1293d0.class)).E(iZ, F3.f.T().P());
            } else if (i10 == 205) {
                ((C2300b) s0VarI.v(C2300b.class)).l(true);
            }
        } else if (iZ == 0) {
            s0VarI.m("pref_camera_portrait_mode_key", true);
        } else {
            s0VarI.m("pref_camera_portrait_mode_key", false);
        }
        if (((J) iVar.get()).getModuleState().isDeparted()) {
            return new l(225, (J) iVar.get());
        }
        try {
            ((J) iVar.get()).init();
            L3.l.g().c("A4:switch_module_setup");
            return iVar;
        } catch (C2265a | IllegalArgumentException | IllegalStateException e) {
            Log.w("FunctionModuleSetup", "Module init error: " + e.getMessage(), new Object[0]);
            ((J) iVar.get()).setDeparted();
            return new l(237, null);
        }
    }
}
