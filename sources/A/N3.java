package A;

import android.media.AudioManager;
import b0.C1298g;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import j4.C2792a;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class N3 {
    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public static void a() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.h0();
    }

    @JacocoIgnore(ignore = false, key = "isSupportKaraoke", type = 0)
    public static boolean b(int i10) {
        if (C2792a.d()) {
            return i10 == 162 || i10 == 180 || i10 == 164 || i10 == 227 || i10 == 204;
        }
        return false;
    }

    @JacocoIgnore(ignore = false, key = "isSupportGain", type = 0)
    public static void c(int i10, boolean z4) {
        float f10;
        if ((i10 == 180 || i10 == 164) && C2792a.c()) {
            C1298g c1298g = (C1298g) Z.a.a().v(C1298g.class);
            if (!com.android.camera.data.data.h.P0(i10, Z3.a.h())) {
                z4 = true;
            }
            C3593b.C0436b.f29857a.getClass();
            if (!D.a.b() || C2792a.g()) {
                z4 = false;
            }
            if (z4) {
                c1298g.getClass();
                f10 = Float.parseFloat(SessionDescription.SUPPORTED_SDP_VERSION);
            } else {
                f10 = Float.parseFloat(c1298g.getComponentValue(i10));
            }
            float f11 = f10 + 50.0f;
            Log.d("SoundSetting", S.e(f11, "setAudioGainValue: "), new Object[0]);
            C2792a.i(String.valueOf(f11));
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportBluetoothHeadsetMic", type = 0)
    public static void d(int i10) {
        Z.a.f().g("pref_earphone_key", false);
        a();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static void e(int i10, boolean z4) {
        boolean z7 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        boolean z10 = true;
        boolean z11 = C2792a.e() || (!D.a.b() && Z.a.f().g("pref_intelligent_noise_reduction_key", false));
        if (C2792a.d == null) {
            C2792a.d = Boolean.valueOf("audio_camera_enhance_support=true".equals(C2792a.a().getParameters("audio_camera_enhance_support")));
        }
        boolean z12 = C2792a.d.booleanValue() && (i10 == 162 || i10 == 180 || i10 == 164 || i10 == 204);
        if (C2792a.f22940c == null) {
            C2792a.f22940c = Boolean.valueOf("audio_camera_ns_support=true".equals(C2792a.a().getParameters("audio_camera_ns_support")));
        }
        if (!C2792a.f22940c.booleanValue() || (i10 != 162 && i10 != 180 && i10 != 164 && i10 != 204)) {
            z10 = false;
        }
        AudioManager audioManagerA = C2792a.a();
        if (z4) {
            if (z12) {
                audioManagerA.setParameters("misound_audio_camera_enhance=".concat(z11 ? "true;" : "false;"));
            }
            if (z10) {
                audioManagerA.setParameters("misound_audio_camera_ns=".concat(z11 ? "true;" : "false;"));
                return;
            }
            return;
        }
        if (z12) {
            audioManagerA.setParameters("misound_audio_camera_enhance=false;");
        }
        if (z10) {
            audioManagerA.setParameters("misound_audio_camera_ns=false;");
        }
    }
}
