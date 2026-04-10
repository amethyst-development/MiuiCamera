package Ka;

import A.C0589l2;
import A.C0644w3;
import A.N;
import A.ThreadFactoryC0575i3;
import A.W;
import A.X;
import Ge.a;
import La.c;
import Ma.b;
import Na.a;
import Na.a.RunnableC0078a;
import Oa.c;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.CamcorderProfile;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.opengl.EGLContext;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Size;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.faceunity.toolbox.media.FUMediaConstants;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.MimeTypes;
import hf.C2712j;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.poi.openxml4j.opc.ContentTypes;
import rc.C3240f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final boolean f4274k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f4275a;
    public final La.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final La.a f4276c;
    public final Na.a d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b.C0075b f4280i;
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f4277f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4278g = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f4281j = "";

    public static final class a extends a.b {
        public final c.d b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final c.d f4282c;
        public final o d;
        public final Ka.a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f4283f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final P9.o f4284g;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f4286i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public File f4287j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public File f4288k = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final ThreadPoolExecutor f4285h = new ThreadPoolExecutor(2, 2, 0, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC0575i3("LiveShot", 5));

        public a(c.d dVar, c.d dVar2, int i10, P9.o oVar, o oVar2, boolean z4, Ka.a aVar) {
            this.b = dVar;
            this.f4282c = dVar2;
            this.f4283f = i10;
            this.f4284g = oVar;
            this.d = oVar2;
            this.e = aVar;
            this.f4286i = z4;
        }

        @JacocoForceIgnore
        public static void f(MediaMuxer mediaMuxer) {
            if (mediaMuxer != null) {
                try {
                    mediaMuxer.release();
                } catch (Exception unused) {
                    Log.d("CircularMediaRecorder", "Failed to release the media muxer: " + mediaMuxer, new Object[0]);
                }
            }
        }

        @JacocoForceIgnore
        public final void b() {
            StringBuilder sb2 = new StringBuilder("Saving request is cancelled, task: ");
            P9.o oVar = this.f4284g;
            sb2.append(Objects.hashCode(oVar));
            Log.d("CircularMediaRecorder", sb2.toString(), new Object[0]);
            o oVar2 = this.d;
            if (oVar2 != null) {
                oVar2.a(oVar);
            }
            this.f4285h.shutdown();
        }

        @JacocoForceIgnore
        public final void c(Exception exc) {
            Log.e("CircularMediaRecorder", W.d(exc, "Failed to save the videoclip as an mp4 file: "), new Object[0]);
            o oVar = this.d;
            if (oVar != null) {
                l4.j jVar = oVar.f4307a;
                if (jVar != null) {
                    Log.i("ImageSaver", "onVideoClipSavingException: video = 0, timestamp = -1", new Object[0]);
                    jVar.r(this.f4284g, "empty", -1L);
                }
                oVar.b.run();
            }
            this.f4285h.shutdown();
            try {
                File file = this.f4287j;
                kotlin.jvm.internal.l.f(file, "<this>");
                C2712j.I(file);
                File file2 = this.f4288k;
                kotlin.jvm.internal.l.f(file2, "<this>");
                C2712j.I(file2);
            } catch (Exception e) {
                Log.e("CircularMediaRecorder", "delete mp4OutputFile ", e);
            }
        }

        public final long d(c.d dVar) {
            long jMax = Math.max(dVar.e - dVar.d, 3000000L) * 2;
            StringBuilder sbC = C0589l2.c(jMax, "SnapshotRequest:getWaitingTimeUs: ", ", task: ");
            sbC.append(Objects.hashCode(this.f4284g));
            Log.d("CircularMediaRecorder", sbC.toString(), new Object[0]);
            return jMax;
        }

        public final void e(File file, boolean z4) {
            o oVar = this.d;
            if (oVar != null) {
                P9.o oVar2 = this.f4284g;
                if (!z4) {
                    oVar.a(oVar2);
                    return;
                }
                String path = file.getPath();
                c.d dVar = this.f4282c;
                long j10 = dVar == null ? -1L : dVar.f4892g;
                l4.j jVar = oVar.f4307a;
                if (jVar != null) {
                    jVar.r(oVar2, path, j10);
                }
                oVar.b.run();
            }
        }

        @Override // java.lang.Runnable
        @SuppressLint({"ExecutorSubmit"})
        public final void run() throws Throwable {
            Exception exc;
            TimeoutException timeoutException;
            InterruptedException interruptedException;
            Throwable th2;
            P9.o oVar;
            MediaMuxer mediaMuxer;
            int iAddTrack;
            int iAddTrack2;
            v9.f fVar;
            if (a()) {
                b();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            MediaMuxer mediaMuxer2 = null;
            try {
                try {
                    oVar = this.f4284g;
                    this.f4287j = File.createTempFile("microvideo_temp_" + this.f4284g.hashCode(), FUMediaConstants.VIDEO_FORMAT_MP4);
                    String strD = oVar.d();
                    if (TextUtils.isEmpty(strD)) {
                        String str = oVar.f7786q;
                        strD = str.substring(str.lastIndexOf("/") + 1);
                    }
                    Log.i("CircularMediaRecorder", "SnapshotRequest:jpegFile.getName() =  " + strD, new Object[0]);
                    String strReplace = this.f4287j.getAbsolutePath().replace(this.f4287j.getName(), "microvideo_" + strD.replace(ContentTypes.EXTENSION_JPG_1, "") + "mp4");
                    StringBuilder sb2 = new StringBuilder("SnapshotRequest:newFilepath =  ");
                    sb2.append(strReplace);
                    Log.i("CircularMediaRecorder", sb2.toString(), new Object[0]);
                    this.f4288k = new File(strReplace);
                    mediaMuxer = new MediaMuxer(this.f4287j.getPath(), 0);
                } catch (Throwable th3) {
                    th2 = th3;
                }
                try {
                    try {
                        Log.i("CircularMediaRecorder", "mediaMuxer mOrientationHint  = " + this.f4283f, new Object[0]);
                        mediaMuxer.setOrientationHint(this.f4283f);
                        c.d dVar = this.f4282c;
                        if (dVar != null) {
                            MediaFormat mediaFormat = dVar.f4890c;
                            if (mediaFormat == null || mediaFormat.getByteBuffer("csd-0") == null) {
                                Log.e("CircularMediaRecorder", "video format or csd0 is null,waiting 1000 Ms", new Object[0]);
                                try {
                                    synchronized (this.f4282c) {
                                        this.f4282c.wait(1000L);
                                    }
                                } catch (InterruptedException unused) {
                                }
                            }
                            iAddTrack = mediaMuxer.addTrack(this.f4282c.f4890c);
                        } else {
                            iAddTrack = -1;
                        }
                        c.d dVar2 = this.b;
                        if (dVar2 != null) {
                            if (dVar2.f4890c == null) {
                                try {
                                    synchronized (dVar2) {
                                        this.b.wait(1000L);
                                    }
                                } catch (InterruptedException unused2) {
                                }
                            }
                            iAddTrack2 = mediaMuxer.addTrack(this.b.f4890c);
                        } else {
                            iAddTrack2 = -1;
                        }
                        Log.i("CircularMediaRecorder", "SnapshotRequest: start muxer, task: " + Objects.hashCode(this.f4284g), new Object[0]);
                        mediaMuxer.start();
                        ArrayList<Future> arrayList = new ArrayList(2);
                        c.a aVar = new c.a();
                        c.a aVar2 = new c.a();
                        if (this.f4282c != null && iAddTrack != -1) {
                            arrayList.add(this.f4285h.submit(this.f4286i ? new Oa.e(mediaMuxer, this.f4282c, iAddTrack, aVar, aVar2) : new Oa.d(mediaMuxer, this.f4282c, iAddTrack, aVar)));
                        }
                        if (this.b != null && iAddTrack2 != -1) {
                            arrayList.add(this.f4285h.submit(this.f4286i ? new Oa.b(mediaMuxer, this.b, iAddTrack2, aVar, aVar2) : new Oa.a(mediaMuxer, this.b, iAddTrack2, aVar)));
                        }
                        Log.d("CircularMediaRecorder", "SnapshotRequest: waiting, task: " + Objects.hashCode(this.f4284g), new Object[0]);
                        boolean z4 = true;
                        for (Future future : arrayList) {
                            Long l8 = (Long) future.get(d(this.f4282c), TimeUnit.MICROSECONDS);
                            Log.d("CircularMediaRecorder", "SnapshotRequest: waiting, task: " + future + ", result = " + l8, new Object[0]);
                            z4 &= l8 != null && l8.longValue() > 0;
                        }
                        P9.p pVar = oVar.f7788r;
                        if (pVar != null && (fVar = pVar.f7815M) != null) {
                            fVar.d(this.f4282c.b());
                        }
                        Log.i("CircularMediaRecorder", "SnapshotRequest: stop muxer, isDurationLongEnough: " + z4 + ", task: " + Objects.hashCode(this.f4284g), new Object[0]);
                        mediaMuxer.stop();
                        boolean zRenameTo = this.f4287j.renameTo(this.f4288k);
                        e(this.f4288k, z4);
                        Log.i("CircularMediaRecorder", "SnapshotRequest: stop muxer succ >>> renameResult = " + zRenameTo + ", " + (System.currentTimeMillis() - jCurrentTimeMillis) + "Ms,mp4OutputFile = " + this.f4288k.getAbsolutePath(), new Object[0]);
                        f(mediaMuxer);
                    } catch (InterruptedException e) {
                        interruptedException = e;
                        mediaMuxer2 = mediaMuxer;
                        c(interruptedException);
                        Thread.currentThread().interrupt();
                        f(mediaMuxer2);
                    }
                } catch (TimeoutException e2) {
                    timeoutException = e2;
                    mediaMuxer2 = mediaMuxer;
                    Ka.a aVar3 = this.e;
                    if (aVar3 != null) {
                        aVar3.apply(0);
                    }
                    c(timeoutException);
                    f(mediaMuxer2);
                } catch (Exception e4) {
                    exc = e4;
                    mediaMuxer2 = mediaMuxer;
                    c(exc);
                    f(mediaMuxer2);
                } catch (Throwable th4) {
                    th2 = th4;
                    mediaMuxer2 = mediaMuxer;
                    f(mediaMuxer2);
                    this.f4285h.shutdown();
                    throw th2;
                }
            } catch (InterruptedException e7) {
                interruptedException = e7;
            } catch (TimeoutException e10) {
                timeoutException = e10;
            } catch (Exception e11) {
                exc = e11;
            }
            this.f4285h.shutdown();
        }
    }

    static {
        boolean zIsLoggable = android.util.Log.isLoggable("CIRCULAR_MEDIA_RECORDER", 3);
        f4274k = zIsLoggable;
        if (zIsLoggable) {
            CamcorderProfile camcorderProfile = CamcorderProfile.get(6);
            StringBuilder sbJ = N.j("QUALITY_1080P_PROFILE", "    audioBitRate: " + camcorderProfile.audioBitRate, new Object[0], "   audioChannels: ");
            sbJ.append(camcorderProfile.audioChannels);
            StringBuilder sbJ2 = N.j("QUALITY_1080P_PROFILE", sbJ.toString(), new Object[0], " audioSampleRate: ");
            sbJ2.append(camcorderProfile.audioSampleRate);
            StringBuilder sbJ3 = N.j("QUALITY_1080P_PROFILE", sbJ2.toString(), new Object[0], "      audioCodec: ");
            sbJ3.append(camcorderProfile.audioCodec);
            StringBuilder sbJ4 = N.j("QUALITY_1080P_PROFILE", sbJ3.toString(), new Object[0], " videoFrameWidth: ");
            sbJ4.append(camcorderProfile.videoFrameWidth);
            StringBuilder sbJ5 = N.j("QUALITY_1080P_PROFILE", sbJ4.toString(), new Object[0], "videoFrameHeight: ");
            sbJ5.append(camcorderProfile.videoFrameHeight);
            StringBuilder sbJ6 = N.j("QUALITY_1080P_PROFILE", sbJ5.toString(), new Object[0], "    videoBitRate: ");
            sbJ6.append(camcorderProfile.videoBitRate);
            StringBuilder sbJ7 = N.j("QUALITY_1080P_PROFILE", sbJ6.toString(), new Object[0], "  videoFrameRate: ");
            sbJ7.append(camcorderProfile.videoFrameRate);
            StringBuilder sbJ8 = N.j("QUALITY_1080P_PROFILE", sbJ7.toString(), new Object[0], "      videoCodec: ");
            sbJ8.append(camcorderProfile.videoCodec);
            StringBuilder sbJ9 = N.j("QUALITY_1080P_PROFILE", sbJ8.toString(), new Object[0], "        duration: ");
            sbJ9.append(camcorderProfile.duration);
            Log.d("QUALITY_1080P_PROFILE", sbJ9.toString(), new Object[0]);
        }
    }

    public b(Size size, String str, EGLContext eGLContext, boolean z4, @Nullable Ge.a aVar, @Nullable Ge.a aVar2, LinkedBlockingQueue linkedBlockingQueue, ArrayBlockingQueue arrayBlockingQueue) {
        Log.d("CircularMediaRecorder", C0644w3.j("CircularMediaRecorder videoSize ", size), new Object[0]);
        Log.d("CircularMediaRecorder", "ColorSpaceTransform: " + aVar + " -> " + aVar2, new Object[0]);
        b.C0075b c0075b = new b.C0075b();
        this.f4280i = c0075b;
        c0075b.f7956f = aVar;
        c0075b.f7957g = aVar2;
        this.b = d(size, str, eGLContext, z4, aVar, aVar2, linkedBlockingQueue, c0075b, arrayBlockingQueue);
        this.f4275a = true;
        this.f4276c = c(linkedBlockingQueue);
        this.d = new Na.a(Executors.newSingleThreadExecutor(new ThreadFactoryC0575i3("SnapshotRequestScheduler", 5)));
    }

    public static MediaFormat b(int i10) {
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, i10, 1);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, 64000);
        mediaFormatCreateAudioFormat.setInteger("channel-count", 1);
        mediaFormatCreateAudioFormat.setInteger("pcm-encoding", 2);
        return mediaFormatCreateAudioFormat;
    }

    public void a(P9.o oVar, int i10, String str) {
    }

    @JacocoForceIgnore
    public La.a c(LinkedBlockingQueue linkedBlockingQueue) {
        boolean z4 = C3593b.f29847h;
        return new La.a(b(C3593b.C0436b.f29857a.e.Z1() ? AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND : 44100), 2100000L, C3594c.f29867m ? 2100000L : 1000000L, linkedBlockingQueue);
    }

    @JacocoForceIgnore
    public La.d d(Size size, String str, EGLContext eGLContext, boolean z4, @Nullable Ge.a aVar, @Nullable Ge.a aVar2, LinkedBlockingQueue linkedBlockingQueue, b.C0075b c0075b, ArrayBlockingQueue arrayBlockingQueue) {
        return new La.d(e(size, str, aVar, aVar2), eGLContext, 2100000L, C3594c.f29867m ? 2100000L : 1000000L, linkedBlockingQueue, arrayBlockingQueue);
    }

    @JacocoForceIgnore
    public MediaFormat e(Size size, String str, Ge.a aVar, Ge.a aVar2) {
        MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, size.getWidth(), size.getHeight());
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        a.c cVar = Ge.a.b;
        if (aVar == cVar) {
            if (aVar2 == Ge.a.f3097a) {
                mediaFormatCreateVideoFormat.setInteger("color-standard", 4);
            } else if (aVar2 == cVar) {
                mediaFormatCreateVideoFormat.setInteger("color-standard", 10);
                mediaFormatCreateVideoFormat.setInteger("color-transfer", 2);
                mediaFormatCreateVideoFormat.setInteger("color-range", 2);
            }
        }
        mediaFormatCreateVideoFormat.setInteger("frame-rate", 30);
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.Z1()) {
            mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, 16000000);
            mediaFormatCreateVideoFormat.setFloat("i-frame-interval", 0.3f);
        } else {
            mediaFormatCreateVideoFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, 35000000);
            mediaFormatCreateVideoFormat.setFloat("i-frame-interval", 0.1f);
        }
        return mediaFormatCreateVideoFormat;
    }

    @JacocoForceIgnore
    public a f(c.d dVar, c.d dVar2, int i10, P9.o oVar, o oVar2, Ka.a aVar) {
        if (i10 == -1) {
            i10 = this.e;
        }
        return new a(dVar, dVar2, i10, oVar, oVar2, false, aVar);
    }

    public void g(c.d dVar, c.d dVar2) {
    }

    @JacocoForceIgnore
    public boolean h() {
        boolean z4 = this.f4275a;
        La.d dVar = this.b;
        if (!z4) {
            return dVar != null && dVar.m();
        }
        La.a aVar = this.f4276c;
        return aVar != null && dVar != null && aVar.m() && dVar.m();
    }

    public void i(int i10, Rect rect, Size size) {
        Log.w("CircularMediaRecorder", "onPreviewShotNoWatermark size = " + size + ", rect = " + rect, new Object[0]);
        b.C0075b c0075b = this.f4280i;
        c0075b.f5233n = null;
        c0075b.f5238s = null;
        c0075b.f5234o = false;
        c0075b.f5235p = false;
        c0075b.f5236q = size;
        c0075b.f5237r = rect;
        c0075b.f5239t = false;
        c0075b.f5240u = i10;
        c0075b.f5241v = 0;
        this.f4278g = false;
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x008b */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:18:0x008d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [Ma.b$b] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public void j(Bitmap bitmap, Size size, Rect rect, ArrayList arrayList, int i10, int i11) throws Throwable {
        ?? r02;
        ?? r22;
        BufferedOutputStream bufferedOutputStream;
        if (bitmap != null) {
            Log.w("CircularMediaRecorder", "onPreviewShotWatermarkArried watermark wxh =  " + bitmap.getWidth() + " x " + bitmap.getHeight() + ",size = " + size + ", rect = " + rect + ",hasCvWatermark = true,wmOrientation = " + i11, new Object[0]);
            if (f4274k) {
                r02 = "MIGLDump";
                r22 = "saveRgbToSdcard: ";
                ?? r42 = 0;
                BufferedOutputStream bufferedOutputStream2 = null;
                try {
                    try {
                        bufferedOutputStream = new BufferedOutputStream(Files.newOutputStream(Paths.get(C3240f.c(bitmap.getWidth(), bitmap.getHeight(), "watermark-livep3", FUMediaConstants.IMAGE_FORMAT_PNG), new String[0]), new OpenOption[0]));
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException e) {
                    e = e;
                }
                try {
                    r42 = 100;
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException e2) {
                        StringBuilder sb2 = new StringBuilder("saveRgbToSdcard: ");
                        Log.e("MIGLDump", X.h(e2, sb2), new Object[0]);
                        r42 = sb2;
                    }
                } catch (IOException e4) {
                    e = e4;
                    bufferedOutputStream2 = bufferedOutputStream;
                    Log.e("MIGLDump", "saveRgbToSdcard: " + e.getMessage(), new Object[0]);
                    r42 = bufferedOutputStream2;
                    if (bufferedOutputStream2 != null) {
                        try {
                            bufferedOutputStream2.close();
                            r42 = bufferedOutputStream2;
                        } catch (IOException e7) {
                            StringBuilder sb3 = new StringBuilder("saveRgbToSdcard: ");
                            Log.e("MIGLDump", X.h(e7, sb3), new Object[0]);
                            r42 = sb3;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r42 = bufferedOutputStream;
                    if (r42 != 0) {
                        try {
                            r42.close();
                        } catch (IOException e10) {
                            Log.e((String) r02, X.h(e10, new StringBuilder((String) r22)), new Object[0]);
                        }
                    }
                    throw th;
                }
            }
            r02 = this.f4280i;
            r02.f5233n = bitmap;
            r02.f5234o = true;
            r22 = (arrayList == null || arrayList.isEmpty()) ? 0 : 1;
            r02.f5235p = r22;
            r02.f5236q = size;
            r02.f5237r = rect;
            r02.f5238s = arrayList;
            r02.f5239t = true;
            r02.f5240u = i10;
            r02.f5241v = i11;
            this.f4278g = false;
        }
    }

    public final void k() {
        Log.d("CircularMediaRecorder", "release(): E", new Object[0]);
        this.d.f5730a.shutdown();
        La.d dVar = this.b;
        if (dVar != null) {
            dVar.r();
        }
        La.a aVar = this.f4276c;
        if (aVar != null) {
            aVar.r();
        }
        this.f4281j = "";
        Log.d("CircularMediaRecorder", "release(): X", new Object[0]);
    }

    @JacocoForceIgnore
    public boolean l(int i10, o oVar, P9.o oVar2, int i11, boolean z4, String str) {
        P9.p pVar;
        La.d dVar = this.b;
        if (dVar != null && oVar2 != null && (pVar = oVar2.f7788r) != null && pVar.f7829a && dVar.l()) {
            this.b.f4868l = null;
        }
        boolean z7 = C3593b.f29847h;
        long j10 = 0;
        if ((C3593b.C0436b.f29857a.w0() || C3593b.x0()) && oVar2 != null) {
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() / 1000;
            long j11 = oVar2.e / 1000;
            if (j11 <= 0 || (!C3593b.x0() && C3594c.f29867m)) {
                j10 = jElapsedRealtimeNanos;
            } else {
                Log.d("CircularMediaRecorder", "snapshot use hal timestamp", new Object[0]);
                j10 = j11;
            }
        }
        La.d dVar2 = this.b;
        c.d dVarS = dVar2 == null ? null : dVar2.s(i11, z4, j10);
        La.a aVar = this.f4276c;
        c.d dVarS2 = aVar == null ? null : aVar.s(i11, z4, j10);
        if (dVarS == null || dVarS2 == null) {
            Log.e("CircularMediaRecorder", "snapshot null,snapshotVideo = " + dVarS + ",snapshotAudio = " + dVarS2, new Object[0]);
            return false;
        }
        g(dVarS, dVarS2);
        Ka.a aVar2 = new Ka.a(this);
        int i12 = i10;
        if (i12 == -1) {
            i12 = this.e;
        }
        a aVarF = f(dVarS2, dVarS, i12, oVar2, oVar, aVar2);
        Na.a aVar3 = this.d;
        synchronized (aVar3.b) {
            a.RunnableC0078a runnableC0078a = aVar3.new RunnableC0078a(aVarF);
            aVar3.b.add(runnableC0078a);
            aVar3.f5730a.execute(runnableC0078a);
        }
        this.f4279h = System.currentTimeMillis();
        this.f4277f = aVarF.f4283f;
        this.f4281j = str;
        return true;
    }

    public final void m() {
        Log.d("CircularMediaRecorder", "start(): E", new Object[0]);
        La.d dVar = this.b;
        if (dVar != null) {
            Log.i(dVar.f4860a, TtmlNode.START, new Object[0]);
            dVar.f4865i.a(dVar.f4866j.obtainMessage(0));
        }
        La.a aVar = this.f4276c;
        if (aVar != null) {
            Log.i(aVar.f4860a, TtmlNode.START, new Object[0]);
            aVar.f4865i.a(aVar.f4866j.obtainMessage(0));
        }
        Log.d("CircularMediaRecorder", "start(): X", new Object[0]);
    }

    public final void n(boolean z4) {
        Log.d("CircularMediaRecorder", "stop(): E", new Object[0]);
        if (!(this instanceof d)) {
            this.d.a();
        }
        La.d dVar = this.b;
        if (dVar != null) {
            dVar.u(z4);
        }
        La.a aVar = this.f4276c;
        if (aVar != null) {
            aVar.u(z4);
        }
        this.f4281j = "";
        Log.d("CircularMediaRecorder", "stop(): X", new Object[0]);
    }
}
