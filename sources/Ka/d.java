package Ka;

import A.C0589l2;
import A.N;
import Ka.b;
import La.c;
import Ma.b;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.AudioTimestamp;
import android.media.MediaFormat;
import android.opengl.EGLContext;
import android.util.Size;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public final class d extends b {
    @Override // Ka.b
    public final void a(P9.o oVar, int i10, String str) {
        StringBuilder sbI = N.i("checkNeedUpdateWatermark watermarkType = ", str, ",mLastSnapWatermarkType = ");
        sbI.append(this.f4281j);
        Log.d("CircularMediaRecorderV2", sbI.toString(), new Object[0]);
        La.d dVar = this.b;
        if (oVar != null && oVar.f7788r.f7829a) {
            if (this.f4277f != i10) {
                ((La.e) dVar).p();
                this.f4278g = true;
            }
            if ((System.currentTimeMillis() - this.f4279h) * 1000 > 3040000 - (C3594c.f29867m ? 2100000L : 1500000L)) {
                this.f4278g = true;
            }
        }
        if (this.f4281j.equalsIgnoreCase(str)) {
            return;
        }
        ((La.e) dVar).p();
        this.f4278g = true;
    }

    @Override // Ka.b
    public final La.a c(LinkedBlockingQueue linkedBlockingQueue) {
        MediaFormat mediaFormatB = b.b(44100);
        boolean z4 = C3594c.f29867m;
        long j10 = z4 ? 2100000L : 3040000L;
        long j11 = z4 ? 2100000L : 1500000L;
        La.b bVar = new La.b(mediaFormatB, j10, j11, linkedBlockingQueue);
        new AudioTimestamp();
        Log.d("CircularAudioEncoderV2", "CircularAudioEncoderV2 captureDuration = " + j10 + ",preCaptureDuration = " + j11, new Object[0]);
        return bVar;
    }

    @Override // Ka.b
    public final La.d d(Size size, String str, EGLContext eGLContext, boolean z4, @Nullable Ge.a aVar, @Nullable Ge.a aVar2, LinkedBlockingQueue linkedBlockingQueue, b.C0075b c0075b, ArrayBlockingQueue arrayBlockingQueue) {
        MediaFormat mediaFormatE = e(size, str, aVar, aVar2);
        boolean z7 = C3594c.f29867m;
        long j10 = z7 ? 2100000L : 3040000L;
        long j11 = z7 ? 2100000L : 1500000L;
        La.e eVar = new La.e(mediaFormatE, eGLContext, j10, j11, linkedBlockingQueue, arrayBlockingQueue);
        eVar.f4922N = 10L;
        eVar.f4923O = true;
        eVar.f4924P = true;
        eVar.f4925Q = -1L;
        eVar.f4926R = Boolean.TRUE;
        eVar.f4927S = null;
        StringBuilder sbC = C0589l2.c(j10, "CircularVideoEncoderV2 captureDuration = ", ",preCaptureDuration = ");
        sbC.append(j11);
        sbC.append(", sharedOes = ");
        sbC.append(z4);
        Log.d("CircularVideoEncoderV2", sbC.toString(), new Object[0]);
        eVar.f4920K = c0075b;
        return eVar;
    }

    @Override // Ka.b
    public final MediaFormat e(Size size, String str, Ge.a aVar, Ge.a aVar2) {
        MediaFormat mediaFormatE = super.e(size, str, aVar, aVar2);
        mediaFormatE.setInteger("color-format", 2130708361);
        mediaFormatE.setFloat("i-frame-interval", 0.3f);
        mediaFormatE.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, 16000000);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.Z() != null) {
            c3593b.e.Z().forEach(new c(mediaFormatE, 0));
        }
        Log.d("CircularMediaRecorderV2", "createVideoFormat " + mediaFormatE, new Object[0]);
        return mediaFormatE;
    }

    @Override // Ka.b
    public final b.a f(c.d dVar, c.d dVar2, int i10, P9.o oVar, o oVar2, a aVar) {
        if (i10 == -1) {
            i10 = this.e;
        }
        return new b.a(dVar, dVar2, i10, oVar, oVar2, true, aVar);
    }

    @Override // Ka.b
    public final void g(c.d dVar, c.d dVar2) {
        Log.d("CircularMediaRecorderV2", "fixSnapshot E video =  " + dVar + ",audio = " + dVar2, new Object[0]);
        dVar2.d = dVar.d;
        Log.d("CircularMediaRecorderV2", "fixSnapshot X video =  " + dVar + ",audio = " + dVar2, new Object[0]);
    }

    @Override // Ka.b
    @JacocoForceIgnore
    public final boolean h() {
        boolean z4 = this.f4275a;
        La.d dVar = this.b;
        return z4 ? (this.f4276c == null || dVar == null) ? false : true : dVar != null;
    }

    @Override // Ka.b
    public final void i(int i10, Rect rect, Size size) {
        super.i(i10, rect, size);
        La.d dVar = this.b;
        if (dVar != null) {
            dVar.E(size);
        }
    }

    @Override // Ka.b
    public final void j(Bitmap bitmap, Size size, Rect rect, ArrayList arrayList, int i10, int i11) throws Throwable {
        super.j(bitmap, size, rect, arrayList, i10, i11);
        La.d dVar = this.b;
        if (dVar != null) {
            dVar.E(size);
        }
    }

    @Override // Ka.b
    public final boolean l(int i10, o oVar, P9.o oVar2, int i11, boolean z4, String str) {
        ((La.e) this.b).I(true);
        return super.l(i10, oVar, oVar2, i11, z4, str);
    }
}
