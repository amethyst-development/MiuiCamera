package vb;

import A.W;
import android.media.AudioParaManger;
import android.media.AudioRecord;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.view.Surface;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Date;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;
import vb.p;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f29364a;

    @Override // vb.p
    public final void a(com.android.camera.module.video.v vVar) throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29364a.e(vVar);
        Log.d("CED_MiCinematicRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("stop >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void b(p.b bVar) {
        this.f29364a.b = new sd.a(this, bVar);
    }

    @Override // vb.p
    public final void d(Surface surface) {
        k kVar = this.f29364a.f29315f;
        if (kVar != null) {
            kVar.f29266C = surface;
        }
    }

    @Override // vb.p
    public final void e(File file) {
        k kVar = this.f29364a.f29315f;
        if (kVar != null) {
            Log.d(kVar.f29289f, Mf.f.e(file, new StringBuilder("setNextOutputFile filePath = ")), new Object[0]);
            kVar.f29309z = file;
        }
    }

    @Override // vb.p
    public final void f(long j10) throws IllegalArgumentException {
        k kVar = this.f29364a.f29315f;
        if (kVar != null) {
            kVar.p(j10);
        }
    }

    @Override // vb.p
    public final AudioParaManger.TuneListener g() {
        return this.f29364a.f29327r;
    }

    @Override // vb.p
    public final void h() {
        this.f29364a.f29332w = false;
    }

    @Override // vb.p
    public final void i(int i10) throws IllegalStateException {
    }

    @Override // vb.p
    public final void j(q qVar) {
        this.f29364a.b(qVar);
    }

    @Override // vb.p
    public final String k() {
        return this.f29364a.f29330u;
    }

    @Override // vb.p
    public final void m(p.a aVar) {
        this.f29364a.f29252a = new com.android.camera.module.video.k(6, this, aVar);
    }

    @Override // vb.p
    public final void n(FileDescriptor fileDescriptor) throws IllegalStateException {
        k kVar = this.f29364a.f29315f;
        if (kVar != null) {
            kVar.f29308y = fileDescriptor;
            kVar.f29307x = null;
        }
    }

    @Override // vb.p
    public final void o() {
        k kVar = this.f29364a.f29315f;
        if (kVar != null) {
            AudioRecord audioRecord = kVar.f29290g.f30019a;
        }
    }

    @Override // vb.p
    public final void pause() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29364a.f29315f.i(0L, null);
        Log.d("CED_MiCinematicRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("pause >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void prepare() throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        n nVar = this.f29364a;
        nVar.getClass();
        nVar.f29326q = new o(nVar);
        Log.d("CED_CinemaMp4Recorder", "initVideo()", new Object[0]);
        if (nVar.f29332w) {
            String strF = w.f(nVar.e.f29343g);
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(strF, nVar.e.f29347k.getWidth(), nVar.e.f29347k.getHeight());
            nVar.f29318i = new yb.h("VideoCodecEncoder-Depth");
            mediaFormatCreateVideoFormat.setInteger("color-format", 2135033992);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", nVar.e.f29346j);
            mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, nVar.e.f29344h);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            mediaFormatCreateVideoFormat.setInteger("vendor.xiaomi-ext-depth-encoding-mode.value", 2);
            yb.h hVar = nVar.f29318i;
            hVar.f30376r = nVar.f29326q;
            hVar.o(mediaFormatCreateVideoFormat);
            MediaFormat mediaFormatCreateVideoFormat2 = MediaFormat.createVideoFormat(strF, nVar.e.f29347k.getWidth(), nVar.e.f29347k.getHeight());
            nVar.f29319j = new yb.h("VideoCodecEncoder-Sharp");
            mediaFormatCreateVideoFormat2.setInteger("color-format", 2135033992);
            mediaFormatCreateVideoFormat2.setInteger("frame-rate", nVar.e.f29346j);
            mediaFormatCreateVideoFormat2.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, nVar.e.f29344h);
            mediaFormatCreateVideoFormat2.setInteger("i-frame-interval", 1);
            yb.h hVar2 = nVar.f29319j;
            hVar2.f30376r = nVar.f29326q;
            hVar2.o(mediaFormatCreateVideoFormat2);
        }
        k kVar = nVar.f29315f;
        if (kVar != null) {
            kVar.j();
        }
        if (nVar.f29332w) {
            File file = new File(nVar.f29329t);
            if (!file.exists()) {
                file.mkdir();
            }
            for (String str : file.list()) {
                try {
                    Files.deleteIfExists(Paths.get(str, new String[0]));
                } catch (IOException e) {
                    Log.w("CED_CinemaMp4Recorder", "deleteOldDepthFile err", e);
                }
            }
            nVar.f29330u = nVar.f29329t + "/.cinematic_depth" + nVar.f29331v.format(new Date()) + FUMediaConstants.VIDEO_FORMAT_MP4;
            nVar.f29316g = new MediaMuxer(nVar.f29330u, nVar.e.f29348l);
            StringBuilder sb2 = new StringBuilder("prepare()  mPathDepth = ");
            sb2.append(nVar.f29330u);
            Log.d("CED_CinemaMp4Recorder", sb2.toString(), new Object[0]);
            nVar.f29316g.setOrientationHint(nVar.e.f29353q);
            MediaFormat mediaFormat = new MediaFormat();
            mediaFormat.setString(IMediaFormat.KEY_MIME, "application/x-cust");
            mediaFormat.setInteger("vendor.xiaomi-ext-track-type-mode.value", 5);
            nVar.f29322m = nVar.f29316g.addTrack(mediaFormat);
            Log.d("CED_CinemaMp4Recorder", " mediaMuxer.addTrack   videoTimedMetaTackID = " + nVar.f29322m, new Object[0]);
            q qVar = nVar.e;
            if (qVar.f29340a && qVar.f29358v) {
                MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_RAW, qVar.e, 4);
                mediaFormatCreateAudioFormat.setInteger("vendor.xiaomi-ext-track-type-mode.value", 6);
                Log.d("CED_CinemaMp4Recorder", " mediaMuxer.addTrack   audioMediaFormat4CH = " + mediaFormatCreateAudioFormat, new Object[0]);
                nVar.f29323n = nVar.f29316g.addTrack(mediaFormatCreateAudioFormat);
                Log.d("CED_CinemaMp4Recorder", " mediaMuxer.addTrack   audio4ChTackID = " + nVar.f29323n, new Object[0]);
                MediaFormat mediaFormat2 = new MediaFormat();
                mediaFormat2.setString(IMediaFormat.KEY_MIME, "application/x-cust-audio");
                mediaFormat2.setInteger("vendor.xiaomi-ext-track-type-mode.value", 7);
                nVar.f29324o = nVar.f29316g.addTrack(mediaFormat2);
                Log.d("CED_CinemaMp4Recorder", " mediaMuxer.addTrack   audio4ChTimedMetaTackID = " + nVar.f29324o, new Object[0]);
            }
        }
        Log.d("CED_MiCinematicRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("prepare >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void q(String str) throws IllegalStateException {
        k kVar = this.f29364a.f29315f;
        if (kVar != null) {
            kVar.f29307x = str;
            kVar.f29308y = null;
        }
    }

    @Override // vb.p
    public final void release() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        n nVar = this.f29364a;
        nVar.getClass();
        Log.d("CED_CinemaMp4Recorder", " release ", new Object[0]);
        k kVar = nVar.f29315f;
        if (kVar != null) {
            kVar.l();
        }
        nVar.f29315f = null;
        MediaMuxer mediaMuxer = nVar.f29316g;
        if (mediaMuxer != null) {
            mediaMuxer.release();
        }
        nVar.f29316g = null;
        yb.h hVar = nVar.f29318i;
        if (hVar != null) {
            hVar.j();
        }
        nVar.f29318i = null;
        yb.h hVar2 = nVar.f29319j;
        if (hVar2 != null) {
            hVar2.j();
        }
        nVar.f29319j = null;
        Log.d("CED_MiCinematicRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("release >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void reset() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29364a.d();
        Log.d("CED_MiCinematicRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("reset >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void resume() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29364a.f29315f.o();
        Log.d("CED_MiCinematicRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("resume >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void start() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        n nVar = this.f29364a;
        nVar.getClass();
        nVar.f29333x = w.d();
        nVar.f29325p = true;
        nVar.f29334y = false;
        Log.d("CED_CinemaMp4Recorder", " mediaMuxer start " + nVar.f29333x, new Object[0]);
        k kVar = nVar.f29315f;
        if (kVar != null) {
            kVar.q();
        }
        if (nVar.f29332w) {
            nVar.f29318i.l();
            nVar.f29319j.l();
        }
        Log.d("CED_MiCinematicRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("start >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }

    @Override // vb.p
    public final void stop() throws IllegalStateException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f29364a.e(null);
        Log.d("CED_MiCinematicRecorder", W.a(jCurrentTimeMillis, "Ms", new StringBuilder("stop >>>>>>>>>>>>>>>>>> ")), new Object[0]);
    }
}
