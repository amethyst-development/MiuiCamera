package u3;

import android.media.AudioRecord;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Process;
import android.os.SystemClock;
import android.view.Surface;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.concurrent.LinkedBlockingQueue;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import u3.e;

/* JADX INFO: renamed from: u3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3408d extends e {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public b f28694r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f28695s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f28696t;

    /* JADX INFO: renamed from: u3.d$a */
    public class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final short[] f28697a = new short[0];
        public final LinkedBlockingQueue b = new LinkedBlockingQueue();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f28698c;

        public a() {
        }

        public final void a() throws InterruptedException {
            C3405a c3405a = (C3405a) this.b.take();
            short[] sArr = c3405a.f28679a;
            if (sArr == this.f28697a) {
                return;
            }
            int length = sArr.length * 2;
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length);
            ShortBuffer shortBufferAsShortBuffer = byteBufferAllocateDirect.order(ByteOrder.nativeOrder()).asShortBuffer();
            short[] sArr2 = c3405a.f28679a;
            shortBufferAsShortBuffer.put(sArr2, 0, sArr2.length);
            byteBufferAllocateDirect.rewind();
            synchronized (C3408d.this.f28696t) {
                try {
                    C3408d c3408d = C3408d.this;
                    if (!c3408d.f28702f) {
                        c3408d.b(byteBufferAllocateDirect, length, c3405a.b);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C3408d.this.c();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        @JacocoForceIgnore
        public final void run() {
            String str = C3408d.this.f28700a;
            Log.d(str, "audioEffectThread>>>", new Object[0]);
            while (true) {
                if (this.f28698c && this.b.isEmpty()) {
                    Log.d(str, "audioEffectThread<<<", new Object[0]);
                    return;
                }
                try {
                    a();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: u3.d$b */
    public class b extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AudioRecord f28699a;

        public b(AudioRecord audioRecord) {
            this.f28699a = audioRecord;
        }

        /* JADX DEBUG: Incorrect finally slice size: {[IGET, IGET, IGET, INVOKE, IGET, INVOKE, IGET, IGET, CONST_STR, NEW_ARRAY, INVOKE, IGET, INVOKE, IGET, INVOKE, IGET, IGET, CONST_STR, NEW_ARRAY, INVOKE, IGET, INVOKE, IPUT, INVOKE, ARITH, IGET, CONSTRUCTOR, IGET, INVOKE, IGET, INVOKE, IGET, IGET, CONST_STR, NEW_ARRAY, INVOKE, IF] complete}, expected: {[IGET, IGET, IGET, INVOKE, IGET, INVOKE, IGET, INVOKE, IGET, INVOKE, IGET, INVOKE, IPUT, INVOKE, ARITH, IGET, CONSTRUCTOR, IGET, INVOKE, IGET, INVOKE, IF] complete} */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x0033, code lost:
        
            r5 = new short[1024];
            r3 = r9.f28699a.read(r5, 0, 1024);
            r6 = new u3.C3405a(r5, android.os.SystemClock.uptimeMillis() * 1000);
            r5 = r9.b.f28695s;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
        
            if (r5 == null) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        
            if (r3 <= 0) goto L59;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x004d, code lost:
        
            r5.b.put(r6);
         */
        /* JADX WARN: Finally extract failed */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            Process.setThreadPriority(-19);
            try {
                if (C3408d.this.f28704h) {
                    Log.d(C3408d.this.f28700a, "audioThread>>>", new Object[0]);
                    while (true) {
                        try {
                            synchronized (C3408d.this.b) {
                                if (C3408d.this.f28706j) {
                                    break;
                                }
                            }
                        } finally {
                            this.f28699a.stop();
                        }
                    }
                }
                a aVar = C3408d.this.f28695s;
                if (aVar != null) {
                    aVar.f28698c = true;
                    try {
                        aVar.b.put(new C3405a(aVar.f28697a, SystemClock.uptimeMillis() * 1000));
                    } catch (InterruptedException unused) {
                    }
                }
                this.f28699a.release();
                Log.d(C3408d.this.f28700a, "audioThread<<<", new Object[0]);
            } catch (Throwable th2) {
                a aVar2 = C3408d.this.f28695s;
                if (aVar2 != null) {
                    aVar2.f28698c = true;
                    try {
                        aVar2.b.put(new C3405a(aVar2.f28697a, SystemClock.uptimeMillis() * 1000));
                    } catch (InterruptedException unused2) {
                    }
                }
                this.f28699a.release();
                throw th2;
            }
        }
    }

    public C3408d(f fVar, e.a aVar) {
        super(fVar, aVar);
        this.f28694r = null;
        this.f28695s = null;
        this.f28696t = new Object();
    }

    @Override // u3.e
    public final String d() {
        return "MediaAudioEncoder";
    }

    @Override // u3.e
    public final void f() {
        this.f28694r = null;
        synchronized (this.f28696t) {
            super.f();
        }
        a aVar = this.f28695s;
        if (aVar != null) {
            C3408d c3408d = C3408d.this;
            Log.d(c3408d.f28700a, "AudioEffectThread release E", new Object[0]);
            try {
                LinkedBlockingQueue linkedBlockingQueue = aVar.b;
                if (linkedBlockingQueue != null) {
                    linkedBlockingQueue.clear();
                }
            } catch (UnsupportedOperationException unused) {
                Log.e(c3408d.f28700a, "AudioEffectThread release  Err", new Object[0]);
            }
            Log.d(c3408d.f28700a, "AudioEffectThread release X", new Object[0]);
        }
        this.f28695s = null;
    }

    @Override // u3.e
    @JacocoForceIgnore
    public final boolean h(long j10, boolean z4) {
        super.h(j10, z4);
        boolean z7 = true;
        if (this.f28694r == null) {
            int minBufferSize = AudioRecord.getMinBufferSize(44100, 16, 2);
            int i10 = 25600 < minBufferSize ? ((minBufferSize / 1024) + 1) * 2048 : 25600;
            AudioRecord audioRecord = z4 ? new AudioRecord(5, 44100, 16, 2, i10) : new AudioRecord(1, 44100, 16, 2, i10);
            int state = audioRecord.getState();
            String str = this.f28700a;
            if (state == 0) {
                Log.e(str, "failed to initialize AudioRecord", new Object[0]);
                return false;
            }
            try {
                audioRecord.startRecording();
                if (3 != audioRecord.getRecordingState()) {
                    z7 = false;
                }
                if (z7) {
                    a aVar = new a();
                    this.f28695s = aVar;
                    aVar.start();
                    b bVar = new b(audioRecord);
                    this.f28694r = bVar;
                    bVar.start();
                }
            } catch (IllegalStateException e) {
                Log.e(str, e.getMessage(), e);
                z7 = false;
            }
            if (!z7) {
                audioRecord.stop();
                audioRecord.release();
            }
        }
        return z7;
    }

    public final void j() throws IOException {
        MediaCodecInfo codecInfoAt;
        String str = this.f28700a;
        Log.v(str, "prepare>>>");
        this.f28709m = -1;
        this.f28708l = false;
        this.f28707k = false;
        int codecCount = MediaCodecList.getCodecCount();
        int i10 = 0;
        loop0: while (true) {
            if (i10 >= codecCount) {
                codecInfoAt = null;
                break;
            }
            codecInfoAt = MediaCodecList.getCodecInfoAt(i10);
            if (codecInfoAt.isEncoder()) {
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equalsIgnoreCase(MimeTypes.AUDIO_AAC)) {
                        break loop0;
                    }
                }
            }
            i10++;
        }
        if (codecInfoAt == null) {
            Log.e(str, "no appropriate codec for audio/mp4a-latm", new Object[0]);
            return;
        }
        Log.d(str, "selected codec: " + codecInfoAt.getName(), new Object[0]);
        MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat(MimeTypes.AUDIO_AAC, 44100, 1);
        mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
        mediaFormatCreateAudioFormat.setInteger("channel-mask", 16);
        mediaFormatCreateAudioFormat.setInteger(IjkMediaMeta.IJKM_KEY_BITRATE, 64000);
        mediaFormatCreateAudioFormat.setInteger("channel-count", 1);
        Log.d(str, "format: " + mediaFormatCreateAudioFormat, new Object[0]);
        MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(MimeTypes.AUDIO_AAC);
        this.f28710n = mediaCodecCreateEncoderByType;
        mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
        this.f28710n.start();
        e.a aVar = this.f28713q;
        if (aVar != null) {
            aVar.getClass();
        }
        Log.v(str, "prepare<<<");
    }
}
