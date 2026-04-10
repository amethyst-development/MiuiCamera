package a9;

import A3.H2;
import Y8.f;
import android.media.AudioTrack;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import android.view.Surface;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import h9.C2693b;
import java.io.IOException;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import k9.C2841a;
import org.apache.poi.hslf.model.Shape;

/* JADX INFO: renamed from: a9.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C1169a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10792a;
    public AudioTrack b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public MediaCodec f10793c;
    public f d;
    public final Object e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f10794f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Future<?> f10795g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Future<?> f10796h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Z8.e f10797i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public d f10798j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e f10799k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MediaPlayer f10800l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c f10801m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public HandlerThread f10802n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Handler f10803o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f10804p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f10805q;

    /* JADX INFO: renamed from: a9.a$a, reason: collision with other inner class name */
    public class C0165a implements Handler.Callback {
        public C0165a() {
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            f fVar;
            d dVar;
            int i10 = message.what;
            if (i10 == 1) {
                synchronized (C1169a.this) {
                    d dVar2 = C1169a.this.f10798j;
                    dVar = dVar2 != null ? dVar2 : null;
                }
                if (dVar != null) {
                    Bundle data = message.getData();
                    dVar.b(data.getByteArray("data"), data.getBoolean("eof"));
                }
            } else if (i10 == 2) {
                C1169a.this.d();
            } else if (i10 == 3) {
                C1169a c1169a = C1169a.this;
                synchronized (c1169a) {
                    try {
                        fVar = (f) c1169a.f10797i.a(f.class);
                        c1169a.d = fVar;
                    } catch (InterruptedException unused) {
                        C2841a.b("MediaPlayerImpl", "prepareInternal: wait InterruptedException");
                    } finally {
                    }
                    if (c1169a.f10804p || fVar != null) {
                        if (!c1169a.f10805q) {
                            c1169a.d();
                        }
                        if (c1169a.f10805q) {
                            e eVar = c1169a.f10799k;
                            if (eVar != null) {
                                eVar.a();
                                c1169a.f10799k = null;
                            }
                            d dVar3 = c1169a.f10798j;
                            int i11 = 0;
                            if (dVar3 != null) {
                                C2841a.b("MediaPlayerImpl", "StreamDecodeTask exit");
                                dVar3.f10815c = false;
                                dVar3.b(null, true);
                                c1169a.f10798j = null;
                            }
                            if (c1169a.f10795g != null && c1169a.f10796h != null) {
                                while (true) {
                                    if ((c1169a.f10795g.isDone() && c1169a.f10796h.isDone()) || i11 > 100) {
                                        break;
                                    }
                                    Thread.sleep(10L);
                                    i11++;
                                }
                            }
                            e eVar2 = c1169a.new e();
                            c1169a.f10799k = eVar2;
                            c1169a.f10798j = c1169a.new d(eVar2);
                            ThreadPoolExecutor threadPoolExecutor = C2693b.f22387a;
                            c1169a.f10795g = threadPoolExecutor.submit(c1169a.f10799k);
                            c1169a.f10796h = threadPoolExecutor.submit(c1169a.f10798j);
                            C2841a.b("MediaPlayerImpl", "prepare end");
                        } else {
                            C2841a.d("MediaPlayerImpl", "prepareInternal: isInitSuccess is false");
                        }
                    } else {
                        C2841a.d("MediaPlayerImpl", "prepareInternal: SpeechSynthesizerCapability not registered");
                    }
                }
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: a9.a$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final HashMap<String, Integer> f10807a;
        public final HashMap<String, Integer> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f10808c;
        public String d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f10809f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f10810g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f10811h;

        public b() {
            HashMap<String, Integer> map = new HashMap<>();
            this.f10807a = map;
            HashMap<String, Integer> map2 = new HashMap<>();
            this.b = map2;
            map.put(a("Layer III", "MPEG2", new char[]{'0', '0', '1', '1'}, 0, 4), 128000);
            map.put(a("Layer III", "MPEG2", new char[]{'0', '1', '0', '0'}, 0, 4), Integer.valueOf(AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND));
            map.put(a("Layer III", "MPEG2", new char[]{'0', '0', '1', '0'}, 0, 4), 32000);
            map2.put(a("Layer III", "MPEG1", null, 0, 0), 1152);
            String strA = a("Layer III", "MPEG2", null, 0, 0);
            Integer numValueOf = Integer.valueOf(Shape.MASTER_DPI);
            map2.put(strA, numValueOf);
            map2.put(a("Layer III", "MPEG2.5", null, 0, 0), numValueOf);
        }

        public static String a(String str, String str2, char[] cArr, int i10, int i11) {
            StringBuilder sbI = H2.i(str, str2);
            if (cArr != null) {
                for (int i12 = i10; i12 < i10 + i11; i12++) {
                    sbI.append(cArr[i12]);
                }
            }
            return sbI.toString();
        }

        public static int e(char[] cArr) {
            char c6 = cArr[20];
            if (c6 == '0' && cArr[19] == '0') {
                char c10 = cArr[11];
                if (c10 == '0' && cArr[10] == '0') {
                    return 11025;
                }
                if (c10 == '0' && cArr[10] == '1') {
                    return 12000;
                }
                return (c10 == '1' && cArr[10] == '0') ? 8000 : -1;
            }
            if (c6 == '1' && cArr[19] == '0') {
                char c11 = cArr[11];
                if (c11 == '0' && cArr[10] == '0') {
                    return 22050;
                }
                if (c11 == '0' && cArr[10] == '1') {
                    return 24000;
                }
                if (c11 == '1' && cArr[10] == '0') {
                    return AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
                }
                return -1;
            }
            if (c6 == '1' && cArr[19] == '1') {
                char c12 = cArr[11];
                if (c12 == '0' && cArr[10] == '0') {
                    return 44100;
                }
                if (c12 == '0' && cArr[10] == '1') {
                    return OpusUtil.SAMPLE_RATE;
                }
                if (c12 == '1' && cArr[10] == '0') {
                    return 32000;
                }
            }
            return -1;
        }

        public static String f(char[] cArr) {
            char c6 = cArr[18];
            return (c6 == '0' && cArr[17] == '1') ? "Layer III" : (c6 == '1' && cArr[17] == '0') ? "Layer II" : (c6 == '1' && cArr[17] == '1') ? "Layer I" : "Layer unkown";
        }

        public static String g(char[] cArr) {
            char c6 = cArr[20];
            return (c6 == '0' && cArr[19] == '0') ? "MPEG2.5" : (c6 == '1' && cArr[19] == '0') ? "MPEG2" : (c6 == '1' && cArr[19] == '1') ? "MPEG1" : "MPEG_UNKNOW";
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x00a0 A[PHI: r9
          0x00a0: PHI (r9v17 int) = (r9v16 int), (r9v27 int) binds: [B:24:0x00bd, B:19:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean b(byte[] bArr) {
            int iFloor;
            int i10;
            StringBuilder sb2 = new StringBuilder();
            for (byte b : bArr) {
                String binaryString = Integer.toBinaryString(b | 256);
                int length = binaryString.length();
                sb2.append(binaryString.substring(length - 8, length));
            }
            char[] charArray = sb2.toString().toCharArray();
            char[] cArr = new char[charArray.length];
            for (int i11 = 0; i11 < charArray.length; i11++) {
                cArr[(charArray.length - i11) - 1] = charArray[i11];
            }
            for (int i12 = 21; i12 < 31; i12++) {
                if (cArr[i12] != '1') {
                    return false;
                }
            }
            this.f10808c = f(cArr);
            this.d = g(cArr);
            this.f10809f = d(cArr);
            this.e = e(cArr);
            this.f10810g = c(cArr);
            if (f(cArr) == "Layer I") {
                iFloor = (int) Math.floor(((c(cArr) / 8.0f) * d(cArr)) / e(cArr));
                i10 = cArr[9] == '1' ? 4 : 0;
            } else {
                iFloor = (int) Math.floor(((c(cArr) / 8.0f) * d(cArr)) / e(cArr));
                if (cArr[9] == '1') {
                    i10 = 1;
                }
            }
            int i13 = iFloor + i10;
            this.f10811h = i13;
            char c6 = cArr[7];
            return this.f10808c != "Layer unkown" && this.d != "MPEG_UNKNOW" && i13 > 0 && this.e > 0 && this.f10809f > 0 && ((c6 != '0' || cArr[6] != '0') ? (c6 != '1' || cArr[6] != '1') ? (char) 0 : (char) 1 : (char) 2) > 0 && this.f10810g > 0;
        }

        public final int c(char[] cArr) {
            Integer num = this.b.get(a(f(cArr), g(cArr), null, 0, 0));
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        public final int d(char[] cArr) {
            Integer num = this.f10807a.get(a(f(cArr), g(cArr), cArr, 12, 4));
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: a9.a$c */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10812a;
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ c[] f10813c;

        static {
            c cVar = new c("PLAYER_MODE_STREAM", 0);
            f10812a = cVar;
            c cVar2 = new c("PLAYER_MODE_URL", 1);
            b = cVar2;
            f10813c = new c[]{cVar, cVar2};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f10813c.clone();
        }
    }

    /* JADX INFO: renamed from: a9.a$d */
    public class d implements Runnable {
        public PipedOutputStream b;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final e f10816f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile boolean f10815c = true;
        public boolean d = false;
        public boolean e = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PipedInputStream f10814a = new PipedInputStream(1024);

        public d(e eVar) {
            this.f10816f = eVar;
            try {
                this.b = new PipedOutputStream(this.f10814a);
            } catch (IOException e) {
                C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e));
            }
        }

        public final int a(int i10, int i11, byte[] bArr) {
            int i12 = 0;
            while (this.f10815c && i11 > 0) {
                try {
                    int i13 = this.f10814a.read(bArr, i10, i11);
                    if (!Thread.interrupted() && this.f10815c) {
                        if (i13 <= 0) {
                            C2841a.b("MediaPlayerImpl", "readStream: read size = " + i13);
                            return i12;
                        }
                        i12 += i13;
                        i10 += i13;
                        i11 -= i13;
                    }
                    C2841a.b("MediaPlayerImpl", "readStream: interrupted or loop=" + this.f10815c);
                    return -1;
                } catch (IOException e) {
                    C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e));
                }
            }
            return i12;
        }

        public final void b(byte[] bArr, boolean z4) {
            synchronized (this) {
                try {
                    PipedOutputStream pipedOutputStream = this.b;
                    if (pipedOutputStream != null) {
                        if (bArr != null) {
                            try {
                                pipedOutputStream.write(bArr);
                            } catch (Exception e) {
                                C2841a.b("MediaPlayerImpl", "StreamDecodeTask write: " + e.getMessage());
                                return;
                            }
                        }
                        PipedOutputStream pipedOutputStream2 = this.b;
                        if (pipedOutputStream2 != null && z4) {
                            pipedOutputStream2.close();
                            this.b = null;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public final void c() {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            int iDequeueOutputBuffer = C1169a.this.f10793c.dequeueOutputBuffer(bufferInfo, WorkRequest.MIN_BACKOFF_MILLIS);
            if (iDequeueOutputBuffer >= 0) {
                ByteBuffer outputBuffer = C1169a.this.f10793c.getOutputBuffer(iDequeueOutputBuffer);
                if (outputBuffer == null) {
                    C2841a.d("MediaPlayerImpl", "pullDecodedData: byteBuffer is null");
                    return;
                }
                int i10 = bufferInfo.size;
                if (i10 > 0) {
                    byte[] bArr = new byte[i10];
                    outputBuffer.get(bArr, 0, i10);
                    try {
                        this.f10816f.b.put(bArr);
                    } catch (InterruptedException e) {
                        C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e));
                    }
                }
                outputBuffer.clear();
                C1169a.this.f10793c.releaseOutputBuffer(iDequeueOutputBuffer, false);
                if (bufferInfo.flags == 4) {
                    try {
                        this.f10816f.b.put(new byte[0]);
                    } catch (InterruptedException e2) {
                        C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e2));
                    }
                    this.f10815c = false;
                    C2841a.b("MediaPlayerImpl", "pullDecodedData: BUFFER_FLAG_END_OF_STREAM");
                }
            }
        }

        public final void d(byte[] bArr, boolean z4) {
            int length;
            while (this.f10815c) {
                int iDequeueInputBuffer = C1169a.this.f10793c.dequeueInputBuffer(WorkRequest.MIN_BACKOFF_MILLIS);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer inputBuffer = C1169a.this.f10793c.getInputBuffer(iDequeueInputBuffer);
                    if (inputBuffer != null) {
                        inputBuffer.clear();
                        if (bArr != null) {
                            inputBuffer.put(bArr);
                            length = bArr.length;
                        } else {
                            length = 0;
                        }
                        C1169a.this.f10793c.queueInputBuffer(iDequeueInputBuffer, 0, length, 0L, z4 ? 4 : 0);
                        return;
                    }
                    C2841a.d("MediaPlayerImpl", "putEncodeData: byteBuffer is null, index=" + iDequeueInputBuffer);
                }
            }
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        @Override // java.lang.Runnable
        public final void run() {
            MediaCodec mediaCodec;
            try {
                try {
                    try {
                        C2841a.b("MediaPlayerImpl", "StreamDecodeTask begin");
                        byte[] bArr = new byte[4];
                        b bVar = new b();
                        while (this.f10815c) {
                            if (!this.e) {
                                if (a(0, 4, bArr) == 4) {
                                    if (bVar.b(bArr)) {
                                        int i10 = bVar.f10811h;
                                        byte[] bArr2 = new byte[i10];
                                        System.arraycopy(bArr, 0, bArr2, 0, 4);
                                        int i11 = i10 - 4;
                                        if (a(4, i11, bArr2) == i11) {
                                            d(bArr2, false);
                                        }
                                    } else {
                                        C2841a.d("MediaPlayerImpl", "StreamDecodeTask: invalid mp3 header");
                                    }
                                }
                                this.e = true;
                            } else if (!this.d) {
                                d(null, true);
                                C2841a.b("MediaPlayerImpl", "StreamDecodeTask: put end flag");
                                this.d = true;
                            }
                            c();
                        }
                        try {
                            if (this.b != null) {
                                C2841a.b("MediaPlayerImpl", "StreamDecodeTask OutputStream close");
                                this.b.close();
                                this.b = null;
                            }
                            if (this.f10814a != null) {
                                C2841a.b("MediaPlayerImpl", "StreamDecodeTask InputStream close");
                                this.f10814a.close();
                                this.f10814a = null;
                            }
                        } catch (Exception e) {
                            C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e));
                        }
                        synchronized (C1169a.this.e) {
                            try {
                                MediaCodec mediaCodec2 = C1169a.this.f10793c;
                                if (mediaCodec2 != null) {
                                    mediaCodec2.flush();
                                }
                            } catch (IllegalStateException e2) {
                                C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e2));
                                C1169a.this.f10805q = false;
                            }
                        }
                    } catch (Throwable th2) {
                        try {
                            if (this.b != null) {
                                C2841a.b("MediaPlayerImpl", "StreamDecodeTask OutputStream close");
                                this.b.close();
                                this.b = null;
                            }
                            if (this.f10814a != null) {
                                C2841a.b("MediaPlayerImpl", "StreamDecodeTask InputStream close");
                                this.f10814a.close();
                                this.f10814a = null;
                            }
                        } catch (Exception e4) {
                            C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e4));
                        }
                        synchronized (C1169a.this.e) {
                            try {
                                mediaCodec = C1169a.this.f10793c;
                            } catch (IllegalStateException e7) {
                                C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e7));
                                C1169a.this.f10805q = false;
                            }
                            if (mediaCodec == null) {
                                throw th2;
                            }
                            mediaCodec.flush();
                            throw th2;
                        }
                    }
                } catch (Exception e10) {
                    C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e10));
                    try {
                        if (this.b != null) {
                            C2841a.b("MediaPlayerImpl", "StreamDecodeTask OutputStream close");
                            this.b.close();
                            this.b = null;
                        }
                        if (this.f10814a != null) {
                            C2841a.b("MediaPlayerImpl", "StreamDecodeTask InputStream close");
                            this.f10814a.close();
                            this.f10814a = null;
                        }
                    } catch (Exception e11) {
                        C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e11));
                    }
                    synchronized (C1169a.this.e) {
                        try {
                            MediaCodec mediaCodec3 = C1169a.this.f10793c;
                            if (mediaCodec3 != null) {
                                mediaCodec3.flush();
                            }
                        } catch (IllegalStateException e12) {
                            C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e12));
                            C1169a.this.f10805q = false;
                        }
                    }
                }
            } catch (IllegalStateException e13) {
                C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e13));
                C1169a.this.f10805q = false;
                try {
                    if (this.b != null) {
                        C2841a.b("MediaPlayerImpl", "StreamDecodeTask OutputStream close");
                        this.b.close();
                        this.b = null;
                    }
                    if (this.f10814a != null) {
                        C2841a.b("MediaPlayerImpl", "StreamDecodeTask InputStream close");
                        this.f10814a.close();
                        this.f10814a = null;
                    }
                } catch (Exception e14) {
                    C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e14));
                }
                synchronized (C1169a.this.e) {
                    try {
                        MediaCodec mediaCodec4 = C1169a.this.f10793c;
                        if (mediaCodec4 != null) {
                            mediaCodec4.flush();
                        }
                    } catch (IllegalStateException e15) {
                        C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e15));
                        C1169a.this.f10805q = false;
                    }
                }
            }
            C2841a.b("MediaPlayerImpl", "StreamDecodeTask end");
        }
    }

    /* JADX INFO: renamed from: a9.a$e */
    public class e implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f10818a = true;
        public final LinkedBlockingQueue b = new LinkedBlockingQueue();

        public e() {
            if (C1169a.this.f10804p) {
                AudioTrack audioTrack = C1169a.this.b;
                if (audioTrack == null || audioTrack.getState() == 0) {
                    C1169a.this.g();
                    return;
                }
                AudioTrack audioTrack2 = C1169a.this.b;
                if (audioTrack2 != null) {
                    try {
                        audioTrack2.play();
                    } catch (IllegalStateException e) {
                        C1169a.this.f10805q = false;
                        C2841a.d("MediaPlayerImpl", C2841a.e(e));
                    }
                }
            }
        }

        public final void a() {
            C2841a.b("MediaPlayerImpl", "StreamPlayerTask exit");
            this.f10818a = false;
            this.b.clear();
            this.b.add(new byte[0]);
        }

        /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
        @Override // java.lang.Runnable
        public final void run() {
            C1169a c1169a;
            C2841a.b("MediaPlayerImpl", "StreamPlayerTask begin");
            try {
                try {
                    C1169a c1169a2 = C1169a.this;
                    if (c1169a2.d != null) {
                        if (c1169a2.f10797i.b.a("tts.enable_play_dialog_id", false)) {
                            C1169a.this.d.getClass();
                        } else {
                            C1169a.this.d.c();
                        }
                    }
                    while (this.f10818a) {
                        byte[] bArr = (byte[]) this.b.take();
                        int length = bArr.length;
                        if (this.f10818a && bArr.length != 0) {
                            C1169a c1169a3 = C1169a.this;
                            if (c1169a3.f10804p) {
                                c1169a3.b.write(bArr, 0, bArr.length);
                            } else {
                                c1169a3.d.a();
                            }
                        }
                    }
                    c1169a = C1169a.this;
                } catch (Throwable th2) {
                    C1169a c1169a4 = C1169a.this;
                    if (c1169a4.f10804p) {
                        synchronized (c1169a4.f10794f) {
                            AudioTrack audioTrack = C1169a.this.b;
                            if (audioTrack != null && audioTrack.getState() != 0) {
                                try {
                                    C1169a.this.b.pause();
                                    C1169a.this.b.flush();
                                } catch (IllegalStateException e) {
                                    C2841a.d("MediaPlayerImpl", C2841a.e(e));
                                    C1169a.this.f10805q = false;
                                }
                            }
                        }
                    }
                    C1169a c1169a5 = C1169a.this;
                    if (c1169a5.d != null) {
                        boolean zA = c1169a5.f10797i.b.a("tts.enable_play_finish_dialog_id", false);
                        C1169a c1169a6 = C1169a.this;
                        if (zA) {
                            c1169a6.d.getClass();
                        } else {
                            c1169a6.d.b();
                        }
                    }
                    C2841a.b("MediaPlayerImpl", "StreamPlayerTask end");
                    throw th2;
                }
            } catch (Exception e2) {
                C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e2));
                C1169a c1169a7 = C1169a.this;
                if (c1169a7.f10804p) {
                    synchronized (c1169a7.f10794f) {
                        AudioTrack audioTrack2 = C1169a.this.b;
                        if (audioTrack2 != null && audioTrack2.getState() != 0) {
                            try {
                                C1169a.this.b.pause();
                                C1169a.this.b.flush();
                            } catch (IllegalStateException e4) {
                                C2841a.d("MediaPlayerImpl", C2841a.e(e4));
                                C1169a.this.f10805q = false;
                            }
                        }
                    }
                }
                C1169a c1169a8 = C1169a.this;
                if (c1169a8.d != null) {
                    boolean zA2 = c1169a8.f10797i.b.a("tts.enable_play_finish_dialog_id", false);
                    C1169a c1169a9 = C1169a.this;
                    if (zA2) {
                        c1169a9.d.getClass();
                    } else {
                        c1169a9.d.b();
                    }
                }
            }
            if (c1169a.f10804p) {
                synchronized (c1169a.f10794f) {
                    AudioTrack audioTrack3 = C1169a.this.b;
                    if (audioTrack3 != null && audioTrack3.getState() != 0) {
                        try {
                            C1169a.this.b.pause();
                            C1169a.this.b.flush();
                        } catch (IllegalStateException e7) {
                            C2841a.d("MediaPlayerImpl", C2841a.e(e7));
                            C1169a.this.f10805q = false;
                        }
                    }
                    C2841a.b("MediaPlayerImpl", "StreamPlayerTask end");
                }
            }
            C1169a c1169a10 = C1169a.this;
            if (c1169a10.d != null) {
                boolean zA3 = c1169a10.f10797i.b.a("tts.enable_play_finish_dialog_id", false);
                C1169a c1169a11 = C1169a.this;
                if (zA3) {
                    c1169a11.d.getClass();
                } else {
                    c1169a11.d.b();
                }
            }
            C2841a.b("MediaPlayerImpl", "StreamPlayerTask end");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1169a(Z8.e eVar) {
        this.f10792a = AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
        this.e = new Object();
        this.f10794f = new Object();
        this.f10801m = c.f10812a;
        this.f10797i = eVar;
        c();
    }

    public final void a(byte[] bArr, boolean z4) {
        synchronized (this) {
            try {
                if (this.f10803o != null) {
                    StringBuilder sb2 = new StringBuilder("write: length=");
                    sb2.append(bArr != null ? bArr.length : 0);
                    sb2.append(", eof=");
                    sb2.append(z4);
                    C2841a.b("MediaPlayerImpl", sb2.toString());
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("data", bArr);
                    bundle.putBoolean("eof", z4);
                    Message messageObtainMessage = this.f10803o.obtainMessage(1);
                    messageObtainMessage.setData(bundle);
                    messageObtainMessage.sendToTarget();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                Handler handler = this.f10803o;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                e eVar = this.f10799k;
                if (eVar != null) {
                    eVar.a();
                    this.f10799k = null;
                }
                d dVar = this.f10798j;
                if (dVar != null) {
                    C2841a.b("MediaPlayerImpl", "StreamDecodeTask exit");
                    dVar.f10815c = false;
                    dVar.b(null, true);
                    this.f10798j = null;
                }
                f();
                C2841a.b("MediaPlayerImpl", "interrupt end");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c() {
        C2841a.b("MediaPlayerImpl", "init: sampleRate = " + this.f10792a);
        synchronized (this) {
            e();
        }
        this.f10804p = this.f10797i.b.a("tts.enable_internal_player", true);
        HandlerThread handlerThread = new HandlerThread("MediaPlayerImplThread");
        this.f10802n = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(this.f10802n.getLooper(), new C0165a());
        this.f10803o = handler;
        handler.obtainMessage(2).sendToTarget();
    }

    public final void d() {
        String name;
        String stackTraceString;
        int i10;
        this.f10805q = g();
        if (!this.f10805q) {
            C2841a.d("MediaPlayerImpl", "initCore: isInitSuccess is false");
            return;
        }
        boolean z4 = true;
        try {
        } catch (Exception e2) {
            C2841a.d("MediaPlayerImpl", C2841a.e(e2));
        }
        loop0: for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
            for (String str : mediaCodecInfo.getSupportedTypes()) {
                if (str.equals(MimeTypes.AUDIO_MPEG)) {
                    C2841a.b("MediaPlayerImpl", "getCodecName: " + mediaCodecInfo.getName());
                    name = mediaCodecInfo.getName();
                    break loop0;
                }
                name = null;
            }
        }
        name = null;
        if (name != null) {
            try {
                this.f10793c = MediaCodec.createByCodecName(name);
            } catch (Exception e4) {
                C2841a.d("MediaPlayerImpl", Log.getStackTraceString(e4));
            }
            if (this.f10793c == null) {
                try {
                    this.f10793c = MediaCodec.createDecoderByType(MimeTypes.AUDIO_MPEG);
                    try {
                        this.f10793c.configure(MediaFormat.createAudioFormat(MimeTypes.AUDIO_MPEG, this.f10792a, 1), (Surface) null, (MediaCrypto) null, 0);
                        this.f10793c.start();
                    } catch (Exception e7) {
                        stackTraceString = "initMediaCodec:init failed:" + e7.getMessage();
                        C2841a.d("MediaPlayerImpl", stackTraceString);
                        z4 = false;
                    }
                } catch (Exception e10) {
                    stackTraceString = Log.getStackTraceString(e10);
                }
            } else {
                this.f10793c.configure(MediaFormat.createAudioFormat(MimeTypes.AUDIO_MPEG, this.f10792a, 1), (Surface) null, (MediaCrypto) null, 0);
                this.f10793c.start();
            }
            this.f10805q = z4;
        }
        stackTraceString = "initMediaCodec: no supported codec for MIME=audio/mpeg";
        C2841a.d("MediaPlayerImpl", stackTraceString);
        z4 = false;
        this.f10805q = z4;
    }

    public final void e() {
        C2841a.b("MediaPlayerImpl", "release start");
        this.f10805q = false;
        Handler handler = this.f10803o;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f10803o = null;
        }
        HandlerThread handlerThread = this.f10802n;
        if (handlerThread != null) {
            handlerThread.quit();
            C2841a.b("MediaPlayerImpl", "release HandlerThread");
            this.f10802n = null;
        }
        d dVar = this.f10798j;
        if (dVar != null) {
            C2841a.b("MediaPlayerImpl", "StreamDecodeTask exit");
            dVar.f10815c = false;
            dVar.b(null, true);
            this.f10798j = null;
            C2841a.b("MediaPlayerImpl", "release StreamDecodeTask");
        }
        e eVar = this.f10799k;
        if (eVar != null) {
            eVar.a();
            this.f10799k = null;
        }
        if (this.f10804p) {
            synchronized (this.f10794f) {
                try {
                    AudioTrack audioTrack = this.b;
                    if (audioTrack != null) {
                        audioTrack.release();
                        this.b = null;
                        C2841a.b("MediaPlayerImpl", "release AudioTrack");
                    }
                } finally {
                }
            }
        }
        try {
            synchronized (this.e) {
                try {
                    MediaCodec mediaCodec = this.f10793c;
                    if (mediaCodec != null) {
                        mediaCodec.stop();
                        this.f10793c.release();
                        this.f10793c = null;
                        C2841a.b("MediaPlayerImpl", "release MediaCodec");
                    }
                } finally {
                }
            }
        } catch (Exception e2) {
            C2841a.d("MediaPlayerImpl", C2841a.e(e2));
        }
        f();
        C2841a.b("MediaPlayerImpl", "release end");
    }

    public final void f() {
        if (this.f10800l != null) {
            C2841a.b("MediaPlayerImpl", "releaseMediaPlayer");
            this.f10800l.stop();
            this.f10800l.release();
            this.f10800l = null;
        }
    }

    public final boolean g() {
        if (!this.f10804p) {
            return true;
        }
        AudioTrack audioTrack = new AudioTrack(3, this.f10792a, 4, 2, AudioTrack.getMinBufferSize(this.f10792a, 4, 2), 1);
        this.b = audioTrack;
        int state = audioTrack.getState();
        if (state != 0) {
            this.b.play();
            return true;
        }
        C2841a.d("MediaPlayerImpl", "initAudioTrack: invalid AudioTrack state=" + state);
        this.b.release();
        this.b = null;
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C1169a(Z8.e eVar, int i10, String str) {
        this.e = new Object();
        this.f10794f = new Object();
        this.f10801m = c.f10812a;
        this.f10797i = eVar;
        this.f10792a = i10;
        c();
    }
}
