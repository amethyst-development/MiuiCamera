package D;

import A.C0644w3;
import A.O;
import X9.b;
import Y9.d;
import android.media.AudioManager;
import android.media.AudioParaManger;
import android.os.SystemProperties;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final boolean b = SystemProperties.getBoolean("ro.vendor.audio.unite.record.type", false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0017a f1834c = new C0017a(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioParaManger f1835a;

    /* JADX INFO: renamed from: D.a$a, reason: collision with other inner class name */
    public class C0017a extends A5.a {
        @Override // A5.a
        public final Object c() {
            int i10;
            String str = (String) d.b().a("", "ai_audio_device_name");
            int iIntValue = ((Integer) d.b().a(-1, "ai_audio_version")).intValue();
            if (iIntValue == -1 || !TextUtils.equals(str, C3594c.f29858a)) {
                if (TextUtils.equals("audio_camera_zoom_support=true", ((AudioManager) Global.getApplication().getSystemService("audio")).getParameters("audio_camera_zoom_support"))) {
                    Class<?> cls = null;
                    try {
                        try {
                            Class<?> cls2 = Class.forName("android.media.AudioParaManger");
                            try {
                                cls2.getDeclaredMethod("creatOzoEffect", Integer.TYPE);
                                cls2.getDeclaredMethod("releaseOzoEffect", null);
                                cls2.getDeclaredMethod("createOzo", AudioParaManger.EventListener.class);
                                cls2.getDeclaredMethod("setUserMode", Boolean.TYPE);
                                cls2.getDeclaredMethod("setUserGain", Double.TYPE);
                                i10 = 3;
                            } catch (NoSuchMethodException unused) {
                                cls = cls2;
                                Log.d("AiAudioParameterManager", "isSupportAiAudioNew: methods for Version 3.0 not found", new Object[0]);
                                try {
                                    Class cls3 = Integer.TYPE;
                                    cls.getDeclaredMethod("setFocusRegion", cls3, cls3, cls3, cls3);
                                    cls.getDeclaredMethod("setViewRegion", cls3, cls3, cls3, cls3);
                                    cls.getDeclaredMethod("setSensorAngleRange", cls3);
                                    i10 = 2;
                                } catch (NoSuchMethodException unused2) {
                                    Log.d("AiAudioParameterManager", "isSupportAiAudioNew: methods for Version 2.0 not found", new Object[0]);
                                    i10 = 1;
                                }
                            }
                        } catch (ClassNotFoundException unused3) {
                            Log.d("AiAudioParameterManager", "isSupportAiAudioNew: class AudioParaManger not found", new Object[0]);
                            iIntValue = 0;
                        }
                    } catch (NoSuchMethodException unused4) {
                    }
                    iIntValue = i10;
                    b.a aVar = (b.a) d.b().edit();
                    aVar.a(Integer.valueOf(iIntValue), "ai_audio_version");
                    aVar.a(C3594c.f29858a, "ai_audio_device_name");
                    aVar.apply();
                } else {
                    Log.d("AiAudioParameterManager", "isSupportAiAudioNew: parameter not supported", new Object[0]);
                }
                iIntValue = 0;
                b.a aVar2 = (b.a) d.b().edit();
                aVar2.a(Integer.valueOf(iIntValue), "ai_audio_version");
                aVar2.a(C3594c.f29858a, "ai_audio_device_name");
                aVar2.apply();
            }
            Log.d("AiAudioParameterManager", C0644w3.i("isSupportAiAudioNew: version=", iIntValue), new Object[0]);
            return Integer.valueOf(iIntValue);
        }
    }

    public static boolean b() {
        return ((Integer) f1834c.d()).intValue() != 0;
    }

    public final boolean a(boolean z4, int i10, int i11, int i12, double d, double d10, double d11, boolean z7) {
        int i13;
        String str;
        boolean zInit = false;
        Log.d("AiAudioParameterManager", "init（） AiAudioParamManager isStartRecorder = " + z4 + ",recType=" + i10 + ",wnd_ns=" + z7, new Object[0]);
        AudioParaManger audioParaManger = this.f1835a;
        if (audioParaManger == null) {
            i13 = 0;
            str = "AiAudioParameterManager";
        } else if (z4) {
            i13 = 0;
            str = "AiAudioParameterManager";
            zInit = audioParaManger.init(i10, i11, i12, d, 0.0d, 0.0d, d10, d11, z7);
        } else {
            i13 = 0;
            str = "AiAudioParameterManager";
            zInit = audioParaManger.init(1, 1, 1, 2.0d, 0.0d, 0.0d, 60.0d, 100.0d, false);
        }
        Log.d(str, O.b("init AiAudioParamManager = ", zInit), new Object[i13]);
        return zInit;
    }
}
