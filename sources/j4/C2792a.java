package j4;

import A.N2;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: renamed from: j4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2792a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f22939a;
    public static Boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f22940c;
    public static Boolean d;
    public static Boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Boolean f22941f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f22942g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile AudioManager f22943h;

    public static AudioManager a() {
        if (f22943h == null) {
            f22943h = (AudioManager) Global.getApplication().getSystemService(AudioManager.class);
        }
        return f22943h;
    }

    public static boolean b() {
        AudioManager audioManagerA = a();
        return audioManagerA.isBluetoothScoAvailableOffCall() && audioManagerA.isBluetoothScoOn();
    }

    public static boolean c() {
        if (b == null) {
            b = Boolean.valueOf("audio_camera_gain_support=true".equals(a().getParameters("audio_camera_gain_support")));
        }
        return b.booleanValue();
    }

    public static boolean d() {
        if (f22939a == null) {
            f22939a = Boolean.valueOf("audio_camera_loopback_support=true".equals(a().getParameters("audio_camera_loopback_support")));
        }
        return f22939a.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportWnsSupport", type = 0)
    public static boolean e() {
        if (f22942g == null) {
            f22942g = Boolean.valueOf("audio_camera_wns_support=true".equals(a().getParameters("audio_camera_wns_support")));
        }
        Log.d("AudioManagerProxy", "isSupportWnsSupport: " + f22942g, new Object[0]);
        return f22942g.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean f(AudioDeviceInfo audioDeviceInfo) {
        LogC.v("AudioManagerProxy", "isWiredAudioHeadset.type: " + audioDeviceInfo.getType(), new Object[0]);
        int type = audioDeviceInfo.getType();
        if (type == 3 || type == 11 || type == 22) {
            return true;
        }
        if (type != 26) {
            return false;
        }
        if (e == null) {
            e = Boolean.valueOf("audio_enable_camera_leamic_support=true".equals(a().getParameters("audio_enable_camera_leamic_support")));
        }
        Log.d("AudioManagerProxy", "isSupportBleMic: " + e, new Object[0]);
        return e.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean g() {
        if (f22941f == null) {
            f22941f = Boolean.valueOf(j());
        }
        return f22941f.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportAudioMapMove", type = 0)
    public static void h(boolean z4) {
        AudioManager audioManagerA = a();
        if (audioManagerA != null) {
            audioManagerA.setParameters(z4 ? "pro_video_preview=on" : "pro_video_preview=off");
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportGain", type = 0)
    public static void i(String str) {
        AudioManager audioManagerA = a();
        Log.d("AudioManagerProxy", N2.g("setAudioGainValue: ", str), new Object[0]);
        audioManagerA.setParameters("misound_audio_camera_gain=" + str);
    }

    @JacocoIgnore(ignore = false, key = "isSupportAiAudioNew", type = 0)
    public static boolean j() {
        PackageManager packageManager = Global.getApplication().getPackageManager();
        AudioManager audioManagerA = a();
        if (packageManager.hasSystemFeature("android.hardware.audio.output")) {
            for (AudioDeviceInfo audioDeviceInfo : audioManagerA.getDevices(1)) {
                if (f(audioDeviceInfo)) {
                    f22941f = Boolean.TRUE;
                    return true;
                }
            }
        }
        f22941f = Boolean.FALSE;
        return false;
    }
}
