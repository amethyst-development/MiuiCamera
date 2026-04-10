package vb;

import A.S;
import V1.A;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaFormat;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.concurrent.Callable;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import xb.C3630a;
import xb.C3631b;
import yb.C3713a;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements Callable<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f29259a;

    public f(k kVar) {
        this.f29259a = kVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0105  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean call() throws Exception {
        int[] iArr;
        int[] iArr2;
        StringBuilder sb2 = new StringBuilder("initAudio() isEnableAudio = ");
        k kVar = this.f29259a;
        sb2.append(kVar.e.f29340a);
        sb2.append(",supportDirectAAC === ");
        sb2.append(kVar.f29281S);
        String str = kVar.f29289f;
        Log.d(str, sb2.toString(), new Object[0]);
        if (kVar.e.f29340a) {
            if (kVar.f29290g == null) {
                kVar.f29290g = new C3631b();
            }
            C3631b c3631b = kVar.f29290g;
            float f10 = kVar.e.f29339B;
            c3631b.f30030o = f10;
            Log.d("CED_MAudioRecorder", S.e(f10, "setAudioLatency "), new Object[0]);
            if (kVar.f29281S) {
                if (kVar.f29282T == null) {
                    Log.i(str, "createDirectAACHandleThread", new Object[0]);
                    kVar.f29282T = new Thread(new d(kVar, 0), "DirectAACHandle");
                }
                Log.d(str, "createDirectAACAudioFormat", new Object[0]);
                q qVar = kVar.e;
                int i10 = qVar.b;
                int iB = i10 == 1 ? 1 : 12;
                if (i10 > 1 && (iArr2 = qVar.f29360x) != null) {
                    iB = w.b(iArr2);
                }
                AudioFormat audioFormatBuild = new AudioFormat.Builder().setEncoding(10).setChannelMask(iB).setSampleRate(kVar.e.e).build();
                Log.d(str, "createDirectAACAudioFormat " + audioFormatBuild, new Object[0]);
                C3631b c3631b2 = kVar.f29290g;
                q qVar2 = kVar.e;
                c3631b2.d(audioFormatBuild, 2000, qVar2.f29342f, qVar2.d, c3631b2.f30029n);
            } else {
                q qVar3 = kVar.e;
                int i11 = qVar3.b;
                int iB2 = i11 == 1 ? 1 : 12;
                if (i11 > 1 && w.g(qVar3.f29360x) && (iArr = kVar.e.f29360x) != null) {
                    iB2 = w.b(iArr);
                }
                AudioFormat.Builder builder = new AudioFormat.Builder();
                int[] iArr3 = kVar.e.f29360x;
                Log.i("CED_RecorderUtils", A.g(new StringBuilder("getAudioConfig getPCMEncoding "), iArr3), new Object[0]);
                if (iArr3 != null) {
                    int i12 = (w.g(iArr3) && iArr3.length > 3 && iArr3[iArr3.length == 5 ? (char) 4 : (char) 5] == 3) ? 21 : 2;
                    AudioFormat.Builder sampleRate = builder.setEncoding(i12).setChannelMask(iB2).setSampleRate(kVar.e.e);
                    int[] iArr4 = kVar.e.f29360x;
                    Log.i("CED_RecorderUtils", A.g(new StringBuilder("getAudioConfig getChannelIndexMask "), iArr4), new Object[0]);
                    int i13 = -1;
                    if (iArr4 != null && iArr4.length > 5 && w.g(iArr4)) {
                        i13 = iArr4[3];
                    }
                    if (i13 > 0) {
                        sampleRate.setChannelIndexMask(i13);
                    }
                    q qVar4 = kVar.e;
                    if (qVar4.b > 1 && !w.g(qVar4.f29360x) && kVar.e.f29359w) {
                        try {
                            Log.d("CED_RecorderUtils", "getChannelIndexMask4(" + AudioFormat.class.getField("CHANNEL_INDEX_MASK_4").getInt(null) + ") successful!", new Object[0]);
                        } catch (IllegalAccessException e) {
                            Log.w("CED_RecorderUtils", "getChannelIndexMask4 err", e);
                        } catch (NoSuchFieldException e2) {
                            Log.w("CED_RecorderUtils", "getChannelIndexMask4 err", e2);
                        }
                        sampleRate.setChannelIndexMask(12);
                    }
                    AudioFormat audioFormatBuild2 = sampleRate.build();
                    Log.d(str, "createAudioFormat " + audioFormatBuild2, new Object[0]);
                    q qVar5 = kVar.e;
                    int minBufferSize = AudioRecord.getMinBufferSize(qVar5.e, qVar5.b == 1 ? 16 : 12, 2);
                    C3631b c3631b3 = kVar.f29290g;
                    q qVar6 = kVar.e;
                    c3631b3.d(audioFormatBuild2, minBufferSize, qVar6.f29342f, qVar6.d, c3631b3.f30029n);
                    q qVar7 = kVar.e;
                    int i14 = qVar7.f29341c;
                    MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(i14 != 1 ? i14 != 2 ? i14 != 4 ? i14 != 5 ? i14 != 6 ? i14 != 7 ? MimeTypes.AUDIO_AAC : MimeTypes.AUDIO_OPUS : MimeTypes.AUDIO_VORBIS : "audio/mp4a.40.39" : "audio/mp4a.40.05" : MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB, qVar7.e, kVar.f29290g.e.getChannelCount());
                    mediaFormatCreateAudioFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, kVar.e.d);
                    mediaFormatCreateAudioFormat.setInteger("max-input-size", kVar.f29290g.f30022g);
                    C3630a c3630a = kVar.f29290g.f30024i;
                    C3713a c3713a = new C3713a("Audio");
                    c3713a.f30360w = false;
                    c3713a.f30359v = c3630a;
                    kVar.f29295l = c3713a;
                    c3713a.f30376r = kVar.f29304u;
                    c3713a.f(mediaFormatCreateAudioFormat, 1);
                }
            }
        }
        return Boolean.TRUE;
    }
}
