package La;

import A.B2;
import A.C0589l2;
import A.C0644w3;
import A.M;
import A.N;
import A.P;
import Ka.t;
import Na.c;
import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import tv.danmaku.ijk.media.player.misc.IMediaFormat;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c extends MediaCodec.Callback {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final boolean f4859x = Log.isLoggable("CIRCULAR_MEDIA_ENCODER", 3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4860a;
    public final MediaFormat b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4861c;
    public final long d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f4862f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MediaCodec.BufferInfo f4863g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Na.b f4864h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Na.c f4865i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f4866j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MediaCodec f4867k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MediaFormat f4868l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final a f4869m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f4870n;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile long f4872p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LinkedBlockingQueue f4873q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile boolean f4874r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f4875s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final HandlerThread f4876t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final e f4877u;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile boolean f4871o = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f4878v = -1;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f4879w = -1;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4880a;
        public final byte[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f4881c;
        public final long[] d;
        public final int[] e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f4882f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Ka.e[] f4883g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f4884h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f4885i;

        public a(MediaFormat mediaFormat, long j10) {
            double integer;
            float f10;
            c.c("The desired MediaFormat must not be null", mediaFormat == null);
            String string = mediaFormat.getString(IMediaFormat.KEY_MIME);
            c.c("The desired mimeType is not specified", string == null);
            if (string.contains("video")) {
                this.f4880a = "CyclicBuffer_V";
                integer = mediaFormat.getInteger("frame-rate");
                f10 = 1.0f;
            } else {
                this.f4880a = "CyclicBuffer_A";
                integer = ((double) mediaFormat.getInteger("sample-rate")) / 1024.0d;
                f10 = 2.0f;
            }
            int integer2 = mediaFormat.getInteger(IjkMediaMeta.IJKM_KEY_BITRATE);
            int i10 = (int) (((((long) integer2) * j10) / RtspMediaSource.DEFAULT_TIMEOUT_MS) * f10);
            this.b = new byte[i10];
            int i11 = (int) ((((double) i10) / ((((double) integer2) / integer) / 8.0d)) + 1.0d);
            int i12 = i11 * 2;
            this.f4881c = new int[i12];
            this.d = new long[i12];
            this.e = new int[i12];
            this.f4882f = new int[i12];
            this.f4883g = new Ka.e[i12];
            c.d(this.f4880a, "DesiredSpan = " + j10 + ", dataBufferSize = " + i10 + ", metaBufferCount = " + i12 + ", estimatedPacketCount = " + i11);
        }

        public final void a() {
            Arrays.fill(this.b, (byte) 0);
            Arrays.fill(this.f4881c, 0);
            Arrays.fill(this.d, 0L);
            Arrays.fill(this.e, 0);
            Arrays.fill(this.f4882f, 0);
            Arrays.fill(this.f4883g, (Object) null);
            this.f4884h = 0;
            this.f4885i = 0;
        }

        public final ByteBuffer b(int i10, MediaCodec.BufferInfo bufferInfo) {
            byte[] bArr = this.b;
            int length = bArr.length;
            int[] iArr = this.e;
            int i11 = iArr[i10];
            int i12 = this.f4882f[i10];
            bufferInfo.flags = this.f4881c[i10];
            bufferInfo.offset = i11;
            bufferInfo.presentationTimeUs = this.d[i10];
            bufferInfo.size = i12;
            if (i11 + i12 <= length) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i12);
                byteBufferAllocateDirect.put(bArr, i11, i12);
                bufferInfo.offset = 0;
                return byteBufferAllocateDirect;
            }
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i12);
            int i13 = length - i11;
            byteBufferAllocateDirect2.put(bArr, iArr[i10], i13);
            byteBufferAllocateDirect2.put(bArr, 0, i12 - i13);
            bufferInfo.offset = 0;
            return byteBufferAllocateDirect2;
        }

        public final int c() {
            if (this.f4884h == this.f4885i) {
                return 0;
            }
            int length = this.b.length;
            int[] iArr = this.e;
            int length2 = ((r0 + r3) - 1) % iArr.length;
            return ((iArr[length2] + this.f4882f[length2]) + 1) % length;
        }
    }

    public class b extends Handler {
        public b(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        @JacocoForceIgnore
        public final void handleMessage(Message message) {
            c cVar = c.this;
            com.android.camera.log.Log.w(cVar.f4860a, "handleMessage " + message, new Object[0]);
            int i10 = message.what;
            if (i10 == 0) {
                cVar.g();
                Object obj = message.obj;
                if (obj != null) {
                    Message messageObtainMessage = ((Handler) obj).obtainMessage();
                    messageObtainMessage.obj = new Object();
                    messageObtainMessage.sendToTarget();
                    return;
                }
                return;
            }
            if (i10 == 1) {
                cVar.h();
                Object obj2 = message.obj;
                if (obj2 != null) {
                    Message messageObtainMessage2 = ((Handler) obj2).obtainMessage();
                    messageObtainMessage2.obj = new Object();
                    messageObtainMessage2.sendToTarget();
                    return;
                }
                return;
            }
            if (i10 != 2) {
                cVar.k(message);
                return;
            }
            cVar.f();
            Object obj3 = message.obj;
            if (obj3 != null) {
                Message messageObtainMessage3 = ((Handler) obj3).obtainMessage();
                messageObtainMessage3.obj = new Object();
                messageObtainMessage3.sendToTarget();
            }
        }
    }

    /* JADX INFO: renamed from: La.c$c, reason: collision with other inner class name */
    public static final class C0068c {
        public static final C0068c d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f4887a;
        public final MediaCodec.BufferInfo b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Ka.e f4888c;

        static {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            bufferInfo.set(0, 0, 0L, 4);
            d = new C0068c(ByteBuffer.allocate(0), bufferInfo, null);
        }

        public C0068c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, Ka.e eVar) {
            this.f4887a = byteBuffer;
            MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
            bufferInfo2.set(bufferInfo.offset, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
            this.b = bufferInfo2;
            this.f4888c = eVar;
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4889a;
        public final boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public MediaFormat f4890c;
        public long d;
        public long e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f4891f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f4892g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f4893h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f4894i = -1;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f4895j = -1;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public long f4896k = -1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public long f4897l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f4898m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final int f4899n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f4900o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public volatile LinkedBlockingQueue f4901p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final long f4902q;

        public d(long j10, long j11, long j12, long j13, int i10, MediaFormat mediaFormat, boolean z4, boolean z7) {
            this.f4889a = "Snapshot";
            this.f4889a = "Snapshot@" + hashCode();
            this.d = j10;
            this.e = j11;
            this.f4891f = j12;
            if (!z7) {
                this.f4902q = j13;
            }
            this.f4890c = mediaFormat;
            this.f4899n = i10;
            this.f4901p = new LinkedBlockingQueue();
            this.f4897l = -1L;
            this.f4898m = false;
            this.b = z4;
            this.f4900o = z7;
            if (z7) {
                this.e = j12;
            }
        }

        public final boolean a() {
            return this.f4898m || this.f4897l >= this.e;
        }

        public final String b() {
            StringBuilder sb2 = new StringBuilder();
            if (this.f4894i >= 0) {
                sb2.append("headShakeI:" + this.f4894i + " ");
            }
            if (this.f4895j >= 0) {
                sb2.append("tailShakeI:" + this.f4895j + " ");
            }
            sb2.append("head:" + this.d + " ");
            sb2.append("time:" + this.f4891f + " ");
            sb2.append("tail:" + this.e + " ");
            sb2.append("filterId:" + this.f4899n + " ");
            sb2.append("onlyPreDuration:" + this.f4900o + " ");
            sb2.append(" offset:" + this.f4893h + " ");
            sb2.append("tailOffset:" + this.f4896k + " ");
            return sb2.toString();
        }

        @JacocoForceIgnore
        public final void c(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo, Ka.e eVar) throws InterruptedException {
            if (a()) {
                return;
            }
            this.f4901p.put(new C0068c(byteBuffer, bufferInfo, eVar));
            if ((bufferInfo.flags & 2) == 0) {
                this.f4897l = bufferInfo.presentationTimeUs;
            }
            if (a()) {
                MediaFormat mediaFormat = this.f4890c;
                String str = mediaFormat != null ? mediaFormat.getString(IMediaFormat.KEY_MIME, "").split("/")[0] : null;
                String str2 = this.f4889a;
                StringBuilder sbI = N.i("mimeType = ", str, ": max range has reached: ");
                sbI.append(this.d);
                sbI.append(":");
                sbI.append(this.e);
                sbI.append(":");
                sbI.append(this.f4897l);
                com.android.camera.log.Log.i(str2, sbI.toString(), new Object[0]);
                d();
            }
        }

        public final void d() throws InterruptedException {
            com.android.camera.log.Log.d(this.f4889a, "putEos " + toString(), new Object[0]);
            this.f4901p.put(C0068c.d);
            this.f4898m = true;
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f4889a);
            sb2.append(this.b ? " video" : " audio");
            sb2.append("[");
            sb2.append(this.d);
            sb2.append(", ");
            sb2.append(this.f4891f);
            sb2.append(", ");
            return M.e(this.e, "]", sb2);
        }
    }

    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Code restructure failed: missing block: B:38:0x0100, code lost:
        
            r13.i(r0);
            r6 = r13.f4862f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x0105, code lost:
        
            monitor-enter(r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0106, code lost:
        
            com.android.camera.log.Log.e(r13.f4860a, "Snapshot.put: removed from queue", new java.lang.Object[0]);
            r13.f4862f.remove(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x011a, code lost:
        
            if (r13.f4862f.isEmpty() == false) goto L45;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x011c, code lost:
        
            r13.p();
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0120, code lost:
        
            r13 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0122, code lost:
        
            monitor-exit(r6);
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x0126, code lost:
        
            throw r13;
         */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0127  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0100 A[EDGE_INSN: B:69:0x0100->B:38:0x0100 BREAK  A[LOOP:1: B:22:0x004c->B:76:?], SYNTHETIC] */
        @Override // android.os.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void handleMessage(Message message) {
            if (message.what != 0) {
                return;
            }
            c cVar = c.this;
            cVar.getClass();
            ArrayList<d> arrayList = new ArrayList();
            synchronized (cVar.f4862f) {
                arrayList.addAll(cVar.f4862f);
            }
            for (d dVar : arrayList) {
                a aVar = cVar.f4869m;
                int length = aVar.f4885i;
                if (length == aVar.f4884h) {
                    length = -1;
                }
                if (length < 0) {
                    com.android.camera.log.Log.w(cVar.f4860a, "Unable to get the first index", new Object[0]);
                } else {
                    boolean z4 = dVar.f4897l == -1;
                    while (true) {
                        long j10 = cVar.f4869m.d[length];
                        boolean z7 = (1 & j10) != 0;
                        if (z4) {
                            try {
                                if (j10 >= dVar.d) {
                                    c.d(cVar.f4860a, "Snapshot.put oldcache E " + dVar.d + ":" + dVar.e + ":" + j10 + ":" + z7);
                                    c.d(cVar.f4860a, "Snapshot.put oldcache X");
                                    a aVar2 = cVar.f4869m;
                                    dVar.c(aVar2.b(length, cVar.f4863g), cVar.f4863g, aVar2.f4883g[length]);
                                }
                            } catch (InterruptedException unused) {
                                com.android.camera.log.Log.e(cVar.f4860a, "Snapshot.put: meet interrupted exception", new Object[0]);
                            }
                            if (!dVar.a()) {
                                break;
                            }
                            a aVar3 = cVar.f4869m;
                            length = (length + 1) % aVar3.e.length;
                            if (length == aVar3.f4884h) {
                                length = -1;
                            }
                            if (length < 0 || dVar.a()) {
                                break;
                            }
                        } else {
                            if (j10 > dVar.f4897l) {
                                c.d(cVar.f4860a, "Snapshot.put incoming E " + dVar.d + ":" + dVar.e + ":" + j10 + ":" + z7);
                                c.d(cVar.f4860a, "Snapshot.put incoming X");
                                a aVar22 = cVar.f4869m;
                                dVar.c(aVar22.b(length, cVar.f4863g), cVar.f4863g, aVar22.f4883g[length]);
                            }
                            if (!dVar.a()) {
                            }
                        }
                    }
                }
            }
        }
    }

    public c(MediaFormat mediaFormat, long j10, long j11, LinkedBlockingQueue linkedBlockingQueue) {
        this.f4860a = "CircularMediaEncoder";
        c("The desired MediaFormat must not be null", mediaFormat == null);
        c("The preCaptureDurationUs must not be greater than captureDurationUs", j11 > j10);
        c("Both captureDurationUs and preCaptureDurationUs must be positive integers", j10 <= 0 || j11 <= 0);
        String string = mediaFormat.getString(IMediaFormat.KEY_MIME);
        c("The desired mimeType is not specified", string == null);
        if (t.f4357a == null) {
            t.f4357a = new MediaCodecList(0);
        }
        MediaCodecInfo[] codecInfos = t.f4357a.getCodecInfos();
        boolean zIsFormatSupported = false;
        for (int i10 = 0; i10 < codecInfos.length && !zIsFormatSupported; i10++) {
            String[] supportedTypes = codecInfos[i10].getSupportedTypes();
            for (int i11 = 0; i11 < supportedTypes.length && !zIsFormatSupported; i11++) {
                if (supportedTypes[i11].equals(string)) {
                    zIsFormatSupported = codecInfos[i10].getCapabilitiesForType(string).isFormatSupported(mediaFormat);
                }
            }
        }
        com.android.camera.log.Log.d("MediaCodecCapability", "isFormatSupported(): format = " + mediaFormat + ", mimeType = " + string + ", supported = " + zIsFormatSupported, new Object[0]);
        if (!zIsFormatSupported) {
            com.android.camera.log.Log.w(this.f4860a, "The desired MediaFormat is not supported", new Object[0]);
        }
        this.f4873q = linkedBlockingQueue;
        this.b = mediaFormat;
        this.d = j10;
        this.e = j10 - j11;
        long j12 = j10 * 2;
        this.f4861c = j12;
        this.f4869m = new a(mediaFormat, TimeUnit.MICROSECONDS.toMillis(j12));
        this.f4863g = new MediaCodec.BufferInfo();
        this.f4862f = new ArrayList();
        boolean zContains = string.contains("video");
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f4860a);
        sb2.append(zContains ? "_V" : "_A");
        this.f4860a = sb2.toString();
        Na.b bVar = new Na.b(zContains ? "VideoEncodingThread" : "AudioEncodingThread");
        this.f4864h = bVar;
        bVar.a();
        this.f4866j = new b(bVar.d);
        this.f4865i = new Na.c();
        HandlerThread handlerThread = new HandlerThread("snapshot_list");
        this.f4876t = handlerThread;
        handlerThread.start();
        this.f4877u = new e(handlerThread.getLooper());
        this.f4870n = false;
    }

    @JacocoForceIgnore
    public static void c(String str, boolean z4) {
        if (z4) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void d(String str, String str2) {
        if (f4859x) {
            com.android.camera.log.Log.d(str, str2, new Object[0]);
        }
    }

    public static void e(String str, String str2) {
        if (f4859x) {
            com.android.camera.log.Log.v(str, str2);
        }
    }

    public final void a(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        byte[] bArr;
        int[] iArr;
        int i10;
        e(this.f4860a, "CyclicBuffer.add E " + bufferInfo.presentationTimeUs);
        Ka.e eVarQ = q();
        a aVar = this.f4869m;
        int i11 = bufferInfo.flags;
        long j10 = bufferInfo.presentationTimeUs;
        aVar.getClass();
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        StringBuilder sbG = Mf.f.g(iLimit, "Add size=", " flags=0x");
        sbG.append(Integer.toHexString(i11));
        sbG.append(" pts=");
        sbG.append(j10);
        String string = sbG.toString();
        String str = aVar.f4880a;
        e(str, string);
        while (true) {
            bArr = aVar.b;
            int length = bArr.length;
            iArr = aVar.e;
            int length2 = iArr.length;
            if (iLimit > length) {
                throw new RuntimeException(B2.e(iLimit, length, "Enormous packet: ", " vs. buffer "));
            }
            int i12 = aVar.f4884h;
            int i13 = aVar.f4885i;
            if (i12 == i13) {
                break;
            }
            if ((i12 + 1) % length2 != i13) {
                int iC = aVar.c();
                int i14 = iArr[aVar.f4885i];
                int i15 = ((i14 + length) - iC) % length;
                if (iLimit <= i15) {
                    StringBuilder sbB = C0589l2.b(iLimit, i15, "Okay: size=", " free=", " metaFree=");
                    sbB.append((((aVar.f4885i + length2) - aVar.f4884h) % length2) - 1);
                    e(str, sbB.toString());
                    break;
                }
                e(str, C0644w3.k(C0589l2.b(i14, iC, "Ran out of data (tailStart=", " headStart=", " req="), iLimit, " free=", i15, ")"));
            } else {
                e(str, "Ran out of metadata (head=" + aVar.f4884h + " tail=" + aVar.f4885i + ")");
            }
            e(str, "Cached buffer removed from tail");
            c("Can't removeTail() in empty buffer", aVar.f4884h == aVar.f4885i);
            aVar.f4885i = (aVar.f4885i + 1) % iArr.length;
        }
        int length3 = bArr.length;
        int length4 = iArr.length;
        int iC2 = aVar.c();
        int i16 = aVar.f4884h;
        aVar.f4881c[i16] = i11;
        aVar.d[i16] = j10;
        iArr[i16] = iC2;
        aVar.f4882f[i16] = iLimit;
        aVar.f4883g[i16] = eVarQ;
        if (iC2 + iLimit < length3) {
            byteBuffer.get(bArr, iC2, iLimit);
            i10 = 0;
        } else {
            int i17 = length3 - iC2;
            e(str, "Split, firstsize=" + i17 + " size=" + iLimit);
            byteBuffer.get(bArr, iC2, i17);
            int i18 = iLimit - i17;
            i10 = 0;
            byteBuffer.get(bArr, 0, i18);
        }
        aVar.f4884h = (aVar.f4884h + 1) % length4;
        int i19 = i10;
        this.f4872p = bufferInfo.presentationTimeUs;
        e(this.f4860a, "CyclicBuffer.add X " + bufferInfo.presentationTimeUs);
        this.f4877u.removeCallbacksAndMessages(null);
        HandlerThread handlerThread = this.f4876t;
        if (handlerThread == null || !handlerThread.isAlive()) {
            return;
        }
        Message messageObtainMessage = this.f4877u.obtainMessage();
        messageObtainMessage.what = i19;
        this.f4877u.sendMessage(messageObtainMessage);
    }

    public final void b(long j10) {
        String str = this.f4860a;
        com.android.camera.log.Log.w(str, "addEosBufferToCyclicBuffer E ", new Object[0]);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(0);
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        bufferInfo.set(0, 0, j10, 4);
        a(byteBufferAllocateDirect, bufferInfo);
        com.android.camera.log.Log.w(str, "addEosBufferToCyclicBuffer X " + bufferInfo.presentationTimeUs, new Object[0]);
    }

    public void f() {
        String str = this.f4860a;
        com.android.camera.log.Log.i(str, "releaseCodec E", new Object[0]);
        MediaCodec mediaCodec = this.f4867k;
        if (mediaCodec != null) {
            mediaCodec.release();
            this.f4867k = null;
        }
        com.android.camera.log.Log.i(str, "releaseCodec X", new Object[0]);
        Na.b bVar = this.f4864h;
        if (bVar != null) {
            try {
                bVar.a();
                bVar.d.quitSafely();
                bVar.f5734c.shutdown();
            } catch (InterruptedException e2) {
                com.android.camera.log.Log.e(this.f4860a, "Failed to stop encoding thread: ", e2);
            }
        }
        HandlerThread handlerThread = this.f4876t;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    public abstract void g();

    public abstract void h();

    public void i(d dVar) {
    }

    @JacocoForceIgnore
    public long j(long j10) {
        return j10;
    }

    @JacocoForceIgnore
    public void k(Message message) {
        com.android.camera.log.Log.w(this.f4860a, "Unknown message " + message.what, new Object[0]);
    }

    public boolean l() {
        return false;
    }

    @JacocoForceIgnore
    public final boolean m() {
        com.android.camera.log.Log.i(this.f4860a, "isPrepared: " + this.f4874r, new Object[0]);
        return this.f4874r;
    }

    public final boolean n() {
        MediaFormat mediaFormat = this.b;
        return mediaFormat != null && mediaFormat.getString(IMediaFormat.KEY_MIME).contains("video");
    }

    public final void o() {
        com.android.camera.log.Log.i(this.f4860a, "moduleSwitched E", new Object[0]);
        synchronized (this) {
            this.f4875s = true;
            notifyAll();
        }
        com.android.camera.log.Log.i(this.f4860a, "moduleSwitched x", new Object[0]);
    }

    @Override // android.media.MediaCodec.Callback
    @JacocoForceIgnore
    @SuppressLint({"PrintStackTrace"})
    public final void onError(MediaCodec mediaCodec, MediaCodec.CodecException codecException) {
        com.android.camera.log.Log.e(this.f4860a, "MediaCodec Exception occurred: ", codecException);
    }

    @Override // android.media.MediaCodec.Callback
    @JacocoForceIgnore
    public void onInputBufferAvailable(MediaCodec mediaCodec, int i10) {
    }

    @Override // android.media.MediaCodec.Callback
    public final void onOutputBufferAvailable(MediaCodec mediaCodec, int i10, MediaCodec.BufferInfo bufferInfo) {
        try {
            this.f4878v = bufferInfo.presentationTimeUs;
            ByteBuffer outputBuffer = mediaCodec.getOutputBuffer(i10);
            if (outputBuffer == null || bufferInfo.size == 0 || !this.f4870n) {
                mediaCodec.releaseOutputBuffer(i10, false);
            } else {
                outputBuffer.position(bufferInfo.offset);
                outputBuffer.limit(bufferInfo.offset + bufferInfo.size);
                bufferInfo.presentationTimeUs = j(bufferInfo.presentationTimeUs);
                a(outputBuffer, bufferInfo);
                mediaCodec.releaseOutputBuffer(i10, false);
            }
        } catch (IllegalStateException unused) {
            com.android.camera.log.Log.w(this.f4860a, "onOutputBufferAvailable err", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0035 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.media.MediaCodec.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onOutputFormatChanged(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        MediaCodec mediaCodec2;
        com.android.camera.log.Log.e(this.f4860a, "MediaCodec Output Format Changed E : " + mediaFormat, new Object[0]);
        synchronized (this) {
            this.f4874r = true;
            try {
                mediaCodec2 = this.f4867k;
            } catch (IllegalStateException e2) {
                com.android.camera.log.Log.e(this.f4860a, "onOutputFormatChanged getOutputFormat Err", e2);
            }
            if (mediaCodec2 != null) {
                this.f4868l = mediaCodec2.getOutputFormat();
                notifyAll();
                synchronized (this.f4862f) {
                    this.f4862f.forEach(new E3.b(this, 2));
                }
            } else {
                notifyAll();
                synchronized (this.f4862f) {
                }
            }
        }
        com.android.camera.log.Log.e(this.f4860a, "MediaCodec Output Format Changed X ", new Object[0]);
    }

    public void p() {
    }

    public Ka.e q() {
        LinkedBlockingQueue linkedBlockingQueue = this.f4873q;
        if (linkedBlockingQueue != null) {
            return (Ka.e) linkedBlockingQueue.poll();
        }
        return null;
    }

    public final void r() {
        com.android.camera.log.Log.i(this.f4860a, "release", new Object[0]);
        this.f4866j.sendEmptyMessage(2);
        Na.c cVar = this.f4865i;
        synchronized (cVar.b) {
            try {
                for (c.a aVar : cVar.f5736a) {
                    synchronized (aVar.f5737a) {
                        aVar.f5738c = true;
                        aVar.f5737a.notifyAll();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoForceIgnore
    public d s(int i10, boolean z4, long j10) {
        long jElapsedRealtimeNanos;
        if (!this.f4870n) {
            com.android.camera.log.Log.e(this.f4860a, "MediaCodec has not been started yet", new Object[0]);
            return null;
        }
        long j11 = 0;
        if (j10 == 0) {
            jElapsedRealtimeNanos = this.f4872p <= 0 ? SystemClock.elapsedRealtimeNanos() / 1000 : this.f4872p;
        } else {
            jElapsedRealtimeNanos = j10;
        }
        long j12 = jElapsedRealtimeNanos + this.e;
        d dVar = new d(Math.max(0L, j12 - this.d), j12, jElapsedRealtimeNanos, this.d, i10, this.f4868l, n(), z4);
        com.android.camera.log.Log.i(this.f4860a, "snapshot " + dVar, new Object[0]);
        String str = this.f4860a;
        StringBuilder sb2 = new StringBuilder("CyBuffer[");
        a aVar = this.f4869m;
        int i11 = aVar.f4885i;
        int i12 = aVar.f4884h;
        if ((i11 == i12 ? -1 : i11) >= 0) {
            if (i11 == i12) {
                i11 = -1;
            }
            j11 = aVar.d[i11];
        }
        com.android.camera.log.Log.i(str, M.e(j11, "]", sb2), new Object[0]);
        synchronized (this.f4862f) {
            this.f4862f.add(dVar);
        }
        return dVar;
    }

    public void t() {
        try {
            MediaCodec mediaCodec = this.f4867k;
            if (mediaCodec != null) {
                mediaCodec.start();
            }
        } catch (IllegalStateException e2) {
            com.android.camera.log.Log.w(this.f4860a, "startMediaCodec err", e2);
        }
    }

    @JacocoForceIgnore
    public void u(boolean z4) {
        int i10;
        String str = this.f4860a;
        StringBuilder sbH = P.h("stop(", ") : E ", z4);
        sbH.append(this.f4875s);
        com.android.camera.log.Log.i(str, sbH.toString(), new Object[0]);
        synchronized (this) {
            i10 = 10;
            while (i10 > 0 && z4) {
                if (this.f4875s) {
                    break;
                }
                i10--;
                com.android.camera.log.Log.d(this.f4860a, "waiting for MediaCodec getting stable before stop: E", new Object[0]);
                try {
                    wait(200L);
                } catch (InterruptedException unused) {
                }
                com.android.camera.log.Log.i(this.f4860a, "waiting for MediaCodec getting stable before stop: X", new Object[0]);
            }
        }
        if (i10 == 0) {
            com.android.camera.log.Log.i(this.f4860a, "waiting for MediaCodec getting stable before stop has timed out", new Object[0]);
        }
        if (z4) {
            com.android.camera.log.Log.d(this.f4860a, "stop encoding", new Object[0]);
            this.f4866j.sendEmptyMessage(1);
        } else {
            com.android.camera.log.Log.d(this.f4860a, "stop encoding and wait", new Object[0]);
            this.f4865i.a(this.f4866j.obtainMessage(1));
        }
        com.android.camera.log.Log.i(this.f4860a, "stop(): X", new Object[0]);
    }

    public void v() {
        MediaCodec mediaCodec = this.f4867k;
        if (mediaCodec != null) {
            try {
                mediaCodec.flush();
                this.f4867k.stop();
                this.f4867k.reset();
            } catch (Exception e2) {
                com.android.camera.log.Log.w(this.f4860a, "stopMediaCodec: ", e2);
            }
        }
    }
}
