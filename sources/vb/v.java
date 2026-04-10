package vb;

import A.N;
import A.S;
import A.W;
import android.annotation.SuppressLint;
import android.media.AudioParaManger;
import android.media.MediaRecorder;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import com.android.camera.log.Log;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Iterator;
import vb.p;
import w7.C3594c;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MediaRecorder f29368a = new MediaRecorder();

    @SuppressLint({"DiscouragedPrivateApi"})
    public static void r(MediaRecorder mediaRecorder, String str) {
        try {
            Method declaredMethod = mediaRecorder.getClass().getDeclaredMethod("setParameter", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(mediaRecorder, str);
            Log.d("CED_MiMediaRecorder", "setParameterExtra(" + str + ") successful!", new Object[0]);
        } catch (Exception e) {
            Log.e("CED_MiMediaRecorder", S.h(e, N.i("setParameterExtra(", str, ") failed:")), new Object[0]);
        }
    }

    @Override // vb.p
    public final void b(final p.b bVar) {
        this.f29368a.setOnInfoListener(new MediaRecorder.OnInfoListener() { // from class: vb.u
            @Override // android.media.MediaRecorder.OnInfoListener
            public final void onInfo(MediaRecorder mediaRecorder, int i10, int i11) {
                this.f29367a.getClass();
                p.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(i10);
                }
            }
        });
    }

    @Override // vb.p
    public final void d(Surface surface) {
        this.f29368a.setInputSurface(surface);
    }

    @Override // vb.p
    public final void e(File file) throws IOException {
        this.f29368a.setNextOutputFile(file);
    }

    @Override // vb.p
    public final void f(long j10) throws IllegalArgumentException {
        this.f29368a.setMaxFileSize(j10);
    }

    @Override // vb.p
    public final AudioParaManger.TuneListener g() {
        return null;
    }

    @Override // vb.p
    public final void i(int i10) throws IllegalStateException {
    }

    @Override // vb.p
    public final void j(q qVar) {
        Pair<Integer, Integer> pair;
        Object obj;
        Object obj2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MediaRecorder mediaRecorder = this.f29368a;
        if (qVar == null) {
            Log.e("CED_MiMediaRecorder", "setupMediaRecorder: null parameter", new Object[0]);
        } else if (mediaRecorder == null) {
            Log.e("CED_MiMediaRecorder", "setupMediaRecorder: null MediaRecorder", new Object[0]);
        } else {
            int i10 = qVar.f29342f;
            if (i10 != -1) {
                mediaRecorder.setAudioSource(i10);
            }
            mediaRecorder.setVideoSource(2);
            mediaRecorder.setOutputFormat(qVar.f29348l);
            mediaRecorder.setVideoEncoder(qVar.f29343g);
            Size size = qVar.f29347k;
            mediaRecorder.setVideoSize(size.getWidth(), size.getHeight());
            int i11 = qVar.f29346j;
            if (i11 != -1) {
                mediaRecorder.setVideoFrameRate(i11);
            }
            Pair<Integer, Integer> pair2 = qVar.f29345i;
            if (pair2 != null && (obj2 = pair2.first) != null && pair2.second != null) {
                mediaRecorder.setVideoEncodingProfileLevel(((Integer) obj2).intValue(), ((Integer) pair2.second).intValue());
            }
            int i12 = qVar.f29344h;
            if (i12 != -1) {
                mediaRecorder.setVideoEncodingBitRate(i12);
            }
            if (qVar.f29340a) {
                int i13 = qVar.b;
                if (i13 != -1) {
                    mediaRecorder.setAudioChannels(i13);
                }
                int i14 = qVar.f29341c;
                if (i14 != -1) {
                    mediaRecorder.setAudioEncoder(i14);
                }
                int i15 = qVar.d;
                if (i15 != -1) {
                    mediaRecorder.setAudioEncodingBitRate(i15);
                }
                int i16 = qVar.e;
                if (i16 != -1) {
                    mediaRecorder.setAudioSamplingRate(i16);
                }
            }
            double d = qVar.f29349m;
            if (d != -1) {
                mediaRecorder.setCaptureRate(d);
            }
            int i17 = qVar.f29351o;
            if (i17 != -1) {
                mediaRecorder.setMaxDuration(i17);
            }
            long j10 = qVar.f29352p;
            if (j10 != -1) {
                mediaRecorder.setMaxFileSize(j10);
            }
            int i18 = qVar.f29353q;
            if (i18 != -1) {
                mediaRecorder.setOrientationHint(i18);
            }
            Pair<Float, Float> pair3 = qVar.f29350n;
            if (pair3 != null && (obj = pair3.first) != null && pair3.second != null) {
                mediaRecorder.setLocation(((Float) obj).floatValue(), ((Float) pair3.second).floatValue());
            }
            Iterator it = qVar.f29354r.iterator();
            while (it.hasNext()) {
                r(mediaRecorder, (String) it.next());
            }
            if (C3594c.f29863i && qVar.f29355s && (pair = qVar.f29345i) != null && (((Integer) pair.first).intValue() == 4096 || ((Integer) qVar.f29345i.first).intValue() == 2)) {
                r(mediaRecorder, "hdr-on=1");
            }
        }
        Log.d("CED_MiMediaRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("setMediaRecorderParameter >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void m(final p.a aVar) {
        this.f29368a.setOnErrorListener(new MediaRecorder.OnErrorListener() { // from class: vb.t
            @Override // android.media.MediaRecorder.OnErrorListener
            public final void onError(MediaRecorder mediaRecorder, int i10, int i11) {
                this.f29366a.getClass();
                p.a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.onError(i10, i11);
                }
            }
        });
    }

    @Override // vb.p
    public final void n(FileDescriptor fileDescriptor) throws IllegalStateException {
        this.f29368a.setOutputFile(fileDescriptor);
    }

    @Override // vb.p
    public final void o() {
    }

    @Override // vb.p
    public final void pause() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29368a.pause();
        Log.d("CED_MiMediaRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("pause >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void prepare() throws IllegalStateException, IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29368a.prepare();
        Log.d("CED_MiMediaRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("prepare >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void q(String str) throws IllegalStateException {
        this.f29368a.setOutputFile(str);
    }

    @Override // vb.p
    public final void release() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29368a.release();
        Log.d("CED_MiMediaRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("release >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void reset() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29368a.reset();
        Log.d("CED_MiMediaRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("reset >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void resume() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29368a.resume();
        Log.d("CED_MiMediaRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("resume >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void start() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29368a.start();
        Log.d("CED_MiMediaRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("start >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void stop() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29368a.stop();
        Log.d("CED_MiMediaRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder(" stop -------------End >>>>>>>>>>>>>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }
}
