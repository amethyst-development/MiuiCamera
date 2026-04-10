package Z8;

import a9.C1169a;
import android.media.MediaPlayer;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.exoplayer2.audio.AacUtil;
import f9.C2509r5;
import fc.C2588a;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10521a;
    public final e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1169a f10522c;

    public g(e eVar) {
        this.b = eVar;
        this.f10521a = eVar.b.b("asr.vad_type", 0) == 1;
        this.f10522c = new C1169a(eVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(g9.f fVar) {
        String str;
        String strConcat;
        C1169a.c cVar;
        C1169a c1169a;
        String strA = ((g9.i) fVar.b).a();
        strA.getClass();
        String str2 = null;
        if (!strA.equals("SpeechSynthesizer.Speak")) {
            if (strA.equals("SpeechSynthesizer.FinishSpeakStream") && (c1169a = this.f10522c) != null) {
                c1169a.a(null, true);
                return;
            }
            return;
        }
        C2509r5 c2509r5 = (C2509r5) fVar.f22227c;
        String strA2 = c2509r5.f22136a.b() ? c2509r5.f22136a.a() : null;
        if (this.b.b.a("tts.enable_internal_player", true) || TextUtils.isEmpty(strA2)) {
            C2588a<String> c2588aD = fVar.d();
            if (c2588aD == null) {
                str = "InstructionManager";
                strConcat = "startAudioPlayer: dialogId is null," + fVar;
            } else {
                if (!c2588aD.b()) {
                    return;
                }
                String strA3 = c2588aD.a();
                ((g9.g) ((g9.i) fVar.b)).getClass();
                C2588a<?> c2588a = C2588a.b;
                if (c2588a != null && c2588a.b()) {
                    str2 = (String) c2588a.a();
                }
                f fVar2 = this.b.d;
                if (strA3 != null) {
                    if (!fVar2.f10519a.containsKey(strA3)) {
                    }
                    int iIntValue = !c2509r5.b.b() ? c2509r5.b.a().intValue() : AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
                    if (strA2 != null) {
                        C1169a c1169a2 = this.f10522c;
                        if (c1169a2 == null || iIntValue != c1169a2.f10792a) {
                            this.f10522c = new C1169a(this.b, iIntValue, strA3);
                        } else {
                            c1169a2.f10792a = iIntValue;
                        }
                        C1169a c1169a3 = this.f10522c;
                        c1169a3.getClass();
                        C2841a.b("MediaPlayerImpl", "prepare");
                        Handler handler = c1169a3.f10803o;
                        if (handler != null) {
                            handler.removeMessages(1);
                            c1169a3.f10803o.obtainMessage(3).sendToTarget();
                            return;
                        }
                        return;
                    }
                    if (this.b.b.a("tts.enable_internal_player", true)) {
                        if (this.f10522c == null) {
                            this.f10522c = new C1169a(this.b, iIntValue, strA3);
                        }
                        C1169a c1169a4 = this.f10522c;
                        synchronized (c1169a4) {
                            C2841a.b("MediaPlayerImpl", "prepare url=".concat(strA2));
                            c1169a4.f();
                            MediaPlayer mediaPlayer = new MediaPlayer();
                            c1169a4.f10800l = mediaPlayer;
                            mediaPlayer.setAudioStreamType(3);
                            try {
                                c1169a4.f10800l.setDataSource(strA2);
                                c1169a4.f10800l.prepare();
                                cVar = C1169a.c.b;
                                c1169a4.f10801m = cVar;
                            } catch (Exception e) {
                                C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e));
                                c1169a4.f();
                            }
                        }
                        C1169a c1169a5 = this.f10522c;
                        synchronized (c1169a5) {
                            try {
                                C2841a.b("MediaPlayerImpl", "play");
                                if (c1169a5.f10801m == cVar) {
                                    MediaPlayer mediaPlayer2 = c1169a5.f10800l;
                                    if (mediaPlayer2 != null) {
                                        mediaPlayer2.start();
                                    } else {
                                        C2841a.d("MediaPlayerImpl", "play: not prepared yet");
                                        this.f10522c.b();
                                        str = "InstructionManager";
                                        strConcat = "startAudioPlayer: failed to start url player, ".concat(strA2);
                                    }
                                }
                                return;
                            } finally {
                            }
                        }
                    }
                    return;
                }
                fVar2.getClass();
                f fVar3 = this.b.d;
                if (str2 == null) {
                    fVar3.getClass();
                    return;
                }
                if (!fVar3.f10519a.containsKey(str2)) {
                    return;
                }
                if (!c2509r5.b.b()) {
                }
                if (strA2 != null) {
                }
            }
            C2841a.d(str, strConcat);
        }
    }
}
