package xb;

import A.C0644w3;
import A.O;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.AudioTimestamp;
import android.os.SystemClock;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.nio.ByteBuffer;
import wb.C3598a;

/* JADX INFO: renamed from: xb.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3633d extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f30036a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3631b f30037c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3633d(C3631b c3631b) {
        super("AudioRecordAAC");
        this.f30037c = c3631b;
        this.f30036a = 0L;
        this.b = -1L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x016e, code lost:
    
        r4 = ((r5.f29904c.get(r0 + 5) & 255) >> 5) | (((r5.f29904c.get(r0 + 3) & 3) << 11) | ((r5.f29904c.get(r0 + 4) & 255) << 3));
        r3 = r0 + r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x019c, code lost:
    
        if (r3 < r5.f29904c.limit()) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x01a2, code lost:
    
        if (r5.f29905f != false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01a4, code lost:
    
        r0 = r4 - 7;
        r8 = java.nio.ByteBuffer.allocate(r0);
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01ab, code lost:
    
        if (r10 >= r0) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01ad, code lost:
    
        r8.put(r5.f29904c.get(r7 + r10));
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01bb, code lost:
    
        r10 = r5.e + 1024;
        r5.e = r10;
        r12 = r5.d;
        r0 = r5.f29903a;
        r17 = (((r10 * 1000000) + ((long) (r0 >> 1))) / ((long) r0)) + r12;
        r0 = r5.f29906g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01d4, code lost:
    
        if (r0 == null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01d6, code lost:
    
        r16 = r8.limit();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01de, code lost:
    
        if (r0.f30033a.d != false) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01e0, code lost:
    
        r7 = new yb.C3718f(r8, r16, r17, null);
        r0 = r0.f30033a;
        r10 = r0.f30031p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01f0, code lost:
    
        if (r10 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01f2, code lost:
    
        r0 = (La.a) r10.b;
        r0.getClass();
        r7 = new android.media.MediaCodec.BufferInfo();
        r7.set(0, r16, r17, 0);
        r0.a(r8, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0209, code lost:
    
        r0 = r0.f30024i;
        r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x020e, code lost:
    
        r0.f30018a.add(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0214, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0215, code lost:
    
        com.android.camera.log.Log.w("CED_AudioInputBufferQueue", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i10, AudioTimestamp audioTimestamp, ByteBuffer byteBuffer, int i11) {
        int iLimit;
        int i12;
        String str;
        boolean z4;
        String str2 = "CAM_CED_AdtsStreamDecoder";
        if (this.b < 0) {
            Log.i("CED_MAudioRecorder", "AudioRecordAAC timestampResult = " + i10 + " ,audioTimestamp = " + audioTimestamp + ",totalReceivedFrames = " + this.f30036a + ",readLength = " + i11, new Object[0]);
            if (i10 != 0 || audioTimestamp.framePosition <= this.f30036a) {
                str = "CAM_CED_AdtsStreamDecoder";
                this.b = this.f30037c.f30029n == 0 ? System.nanoTime() / 1000 : SystemClock.elapsedRealtimeNanos() / 1000;
                int sampleRate = (int) ((1000.0f / this.f30037c.f30019a.getSampleRate()) * 1024.0f * 2.0f);
                this.b -= ((long) sampleRate) * 1000;
                Log.d("CED_MAudioRecorder", C0644w3.i("AudioRecordAAC adjust startTimeUs -= ", sampleRate), new Object[0]);
                C3598a c3598a = this.f30037c.f30028m;
                c3598a.d = this.b;
                str2 = str;
                Log.i(str2, "start startTimeUs = " + c3598a.d, new Object[0]);
            } else {
                C3631b c3631b = this.f30037c;
                Log.d("CED_MAudioRecorder", "checkAudioTimestampValid " + c3631b.e, new Object[0]);
                AudioFormat audioFormat = c3631b.e;
                if (audioFormat == null) {
                    z4 = true;
                } else {
                    z4 = audioTimestamp.framePosition < ((long) audioFormat.getSampleRate());
                    Log.d("CED_MAudioRecorder", O.b("checkAudioTimestampValid checkResult ", z4), new Object[0]);
                }
                if (z4) {
                    str = "CAM_CED_AdtsStreamDecoder";
                    this.b = (audioTimestamp.nanoTime / 1000) - ((audioTimestamp.framePosition - this.f30036a) * ((long) (1000000 / this.f30037c.f30019a.getSampleRate())));
                }
                int sampleRate2 = (int) ((1000.0f / this.f30037c.f30019a.getSampleRate()) * 1024.0f * 2.0f);
                this.b -= ((long) sampleRate2) * 1000;
                Log.d("CED_MAudioRecorder", C0644w3.i("AudioRecordAAC adjust startTimeUs -= ", sampleRate2), new Object[0]);
                C3598a c3598a2 = this.f30037c.f30028m;
                c3598a2.d = this.b;
                str2 = str;
                Log.i(str2, "start startTimeUs = " + c3598a2.d, new Object[0]);
            }
        }
        C3598a c3598a3 = this.f30037c.f30028m;
        if (c3598a3.d < 0) {
            throw new IllegalStateException("startTimeUs can not -1");
        }
        if (i11 > 0) {
            try {
                c3598a3.f29904c.clear();
                ByteBuffer byteBuffer2 = c3598a3.b;
                if (byteBuffer2 != null) {
                    byteBuffer2.rewind();
                    c3598a3.f29904c.put(c3598a3.b);
                    iLimit = c3598a3.b.limit();
                    c3598a3.b.clear();
                    c3598a3.b = null;
                } else {
                    iLimit = 0;
                }
                byteBuffer.rewind();
                byteBuffer.limit(i11);
                c3598a3.f29904c.put(byteBuffer);
                c3598a3.f29904c.limit(iLimit + i11);
                int i13 = 0;
                int i14 = 0;
                loop0: while (true) {
                    boolean z7 = true;
                    while (true) {
                        int i15 = i13 + 7;
                        if (i15 >= c3598a3.f29904c.limit() || !z7) {
                            break loop0;
                        }
                        if (4095 == (((c3598a3.f29904c.get(i13) & 255) << 4) | ((c3598a3.f29904c.get(i13 + 1) & 255) >> 4))) {
                            break;
                        }
                        Log.e(str2, "quenueAACBuffer: No syncword detected", new Object[0]);
                        z7 = false;
                    }
                    i13 = i12;
                }
                if (i14 > 0 || i13 > 0) {
                    if (c3598a3.b == null) {
                        c3598a3.b = ByteBuffer.allocate(c3598a3.f29904c.capacity());
                    }
                    c3598a3.b.clear();
                    c3598a3.b.limit(c3598a3.f29904c.limit() - i13);
                    while (i13 < c3598a3.f29904c.limit()) {
                        c3598a3.b.put(c3598a3.f29904c.get(i13));
                        i13++;
                    }
                }
            } catch (Exception e) {
                Log.w(str2, "quenueAACBuffer Err, " + byteBuffer + ab.b + c3598a3.b + ab.b + c3598a3.f29904c, e);
            }
        }
        long j10 = audioTimestamp.framePosition;
        if (j10 > this.f30036a) {
            this.f30036a = j10;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        super.run();
        Log.d("CED_MAudioRecorder", "AudioRecordAAC thread E", new Object[0]);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.f30037c.f30022g);
        C3631b.b(this.f30037c);
        this.b = -1L;
        while (this.f30037c.f30020c) {
            synchronized (this.f30037c.f30025j) {
                try {
                    C3631b c3631b = this.f30037c;
                    AudioRecord audioRecord = c3631b.f30019a;
                    if (audioRecord != null) {
                        int i10 = audioRecord.read(byteBufferAllocateDirect, c3631b.f30022g);
                        C3631b c3631b2 = this.f30037c;
                        int timestamp = c3631b2.f30019a.getTimestamp(c3631b2.f30026k, c3631b2.f30029n);
                        if (i10 > 0) {
                            a(timestamp, this.f30037c.f30026k, byteBufferAllocateDirect, i10);
                        } else {
                            C3631b.a(this.f30037c, Thread.currentThread().getName(), i10);
                            byteBufferAllocateDirect.clear();
                        }
                    }
                } finally {
                }
            }
        }
        try {
            AudioRecord audioRecord2 = this.f30037c.f30019a;
            if (audioRecord2 != null) {
                audioRecord2.stop();
            }
        } catch (IllegalStateException e) {
            Log.w("CED_MAudioRecorder", "mAudioRecord stop err", e);
        }
        Log.d("CED_MAudioRecorder", "AudioRecordAAC thread X", new Object[0]);
    }
}
