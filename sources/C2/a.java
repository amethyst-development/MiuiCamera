package C2;

import A.C0542c0;
import A.C0589l2;
import A.C0644w3;
import A.W;
import android.media.AudioRecord;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f1302a;
    public AudioRecord b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public WeakReference<InterfaceC0013a> f1303c;
    public WeakReference<InterfaceC0013a> d;
    public volatile boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f1304f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f1305g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1306h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1307i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1308j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1309k;

    /* JADX INFO: renamed from: C2.a$a, reason: collision with other inner class name */
    public interface InterfaceC0013a {
        void a();

        void b();

        void c(int i10, byte[] bArr);

        void onError();
    }

    public final void a(int i10, int i11) {
        if (this.b != null) {
            Log.d("PcmRecorder", "[initRecord] recoder release first", new Object[0]);
            c();
        }
        int i12 = (i11 * i10) / 1000;
        int i13 = (i12 * 64) / 8;
        int minBufferSize = AudioRecord.getMinBufferSize(i10, 2, 2);
        if (i13 < minBufferSize) {
            i13 = minBufferSize;
        }
        this.b = new AudioRecord(this.f1309k, i10, 2, 2, i13);
        this.f1302a = new byte[(i12 * 16) / 8];
        StringBuilder sbB = C0589l2.b(i10, 2, "\nSampleRate:", "\nChannel:", "\nFormat:2\nFramePeriod:");
        androidx.concurrent.futures.a.h(sbB, i12, "\nBufferSize:", i13, "\nMinBufferSize:");
        sbB.append(minBufferSize);
        sbB.append("\nActualBufferSize:");
        Log.d("PcmRecorder", C0542c0.k(sbB, "\n", this.f1302a.length), new Object[0]);
        if (this.b.getState() != 1) {
            Log.d("PcmRecorder", "create AudioRecord error", new Object[0]);
        }
    }

    public final int b() {
        int i10;
        AudioRecord audioRecord = this.b;
        if (audioRecord == null || this.f1303c == null) {
            return 0;
        }
        byte[] bArr = this.f1302a;
        int i11 = audioRecord.read(bArr, 0, bArr.length);
        if (i11 > 0) {
            byte[] bArr2 = this.f1302a;
            if (bArr2 != null && i11 > 2) {
                int i12 = i11 / 2;
                long j10 = 0;
                int i13 = 0;
                long j11 = 0;
                while (true) {
                    i10 = (i12 * 2) - 1;
                    if (i13 >= i10) {
                        break;
                    }
                    j11 += (long) ((bArr2[i13 + 1] * 256) + bArr2[i13]);
                    i13 += 2;
                }
                long j12 = i12;
                long j13 = j11 / j12;
                for (int i14 = 0; i14 < i10; i14 += 2) {
                    long j14 = (int) (((long) ((bArr2[i14 + 1] * 256) + bArr2[i14])) - j13);
                    j10 += (j14 * j14) >> 9;
                }
                long j15 = j10 / j12;
                if (j15 >= 329 && j15 >= 421 && j15 >= 543 && j15 >= 694 && j15 >= 895 && j15 >= 1146 && j15 >= 1476 && j15 >= 1890 && j15 >= 2433 && j15 >= 3118 && j15 >= 4011 && j15 >= 5142 && j15 >= 6612 && j15 >= 8478 && j15 >= 10900 && j15 >= 13982 && j15 >= 17968 && j15 >= 23054 && j15 >= 29620 && j15 >= 38014 && j15 >= 48828 && j15 >= 62654) {
                    int i15 = (j15 > 80491L ? 1 : (j15 == 80491L ? 0 : -1));
                }
            }
            InterfaceC0013a interfaceC0013a = this.f1303c.get();
            if (interfaceC0013a != null) {
                interfaceC0013a.c(i11, this.f1302a);
            }
        } else if (i11 < 0) {
            Log.e("PcmRecorder", C0644w3.i("Record read data error: ", i11), new Object[0]);
        }
        return i11;
    }

    @JacocoForceIgnore
    public final synchronized void c() {
        try {
            if (this.b != null) {
                Log.d("PcmRecorder", "release: ", new Object[0]);
                this.b.release();
                this.b = null;
            }
            WeakReference<InterfaceC0013a> weakReference = this.d;
            if (weakReference != null) {
                InterfaceC0013a interfaceC0013a = weakReference.get();
                if (interfaceC0013a != null) {
                    interfaceC0013a.a();
                }
                this.d = null;
            }
            Log.d("PcmRecorder", "release record over", new Object[0]);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void finalize() throws Throwable {
        Log.d("PcmRecorder", "[finalize] release recoder", new Object[0]);
        c();
        super.finalize();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        InterfaceC0013a interfaceC0013a;
        InterfaceC0013a interfaceC0013a2;
        long j10;
        double dSqrt;
        int i10 = 0;
        int i11 = 0;
        while (!this.e) {
            try {
                try {
                    a(this.f1306h, this.f1307i);
                    break;
                } catch (Exception unused) {
                    i11++;
                    if (i11 < 10) {
                        Thread.sleep(40L);
                    }
                }
            } catch (Exception e) {
                Log.e("PcmRecorder", W.d(e, "run: "), new Object[0]);
                WeakReference<InterfaceC0013a> weakReference = this.f1303c;
                if (weakReference != null && (interfaceC0013a = weakReference.get()) != null) {
                    interfaceC0013a.onError();
                }
            }
        }
        int i12 = 0;
        while (true) {
            if (this.e) {
                break;
            }
            try {
                this.b.startRecording();
                if (this.b.getRecordingState() == 3) {
                    break;
                }
                Log.e("PcmRecorder", "recorder state is not recoding", new Object[0]);
                break;
            } catch (Exception unused2) {
                i12++;
                if (i12 >= 10) {
                    Log.e("PcmRecorder", "recoder start failed", new Object[0]);
                    break;
                }
                Thread.sleep(40L);
            }
        }
        Log.d("PcmRecorder", "recoder start success ", new Object[0]);
        WeakReference<InterfaceC0013a> weakReference2 = this.f1303c;
        if (weakReference2 == null || (interfaceC0013a2 = weakReference2.get()) == null) {
            return;
        }
        interfaceC0013a2.b();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z4 = true;
        while (!this.e) {
            int iB = b();
            if (z4) {
                this.f1304f += (double) iB;
                double d = this.f1305g;
                byte[] bArr = this.f1302a;
                if (bArr.length > 0) {
                    int length = bArr.length;
                    double d10 = 0.0d;
                    for (int i13 = i10; i13 < length; i13++) {
                        d10 += (double) bArr[i13];
                    }
                    double length2 = d10 / ((double) bArr.length);
                    int length3 = bArr.length;
                    int i14 = 0;
                    double dPow = 0.0d;
                    while (i14 < length3) {
                        dPow += Math.pow(((double) bArr[i14]) - length2, 2.0d);
                        i14++;
                        jCurrentTimeMillis = jCurrentTimeMillis;
                        length2 = length2;
                    }
                    j10 = jCurrentTimeMillis;
                    dSqrt = Math.sqrt(dPow / ((double) (bArr.length - 1)));
                } else {
                    j10 = jCurrentTimeMillis;
                    dSqrt = 0.0d;
                }
                this.f1305g = d + dSqrt;
                if (System.currentTimeMillis() - j10 >= 1000) {
                    if (this.f1304f != 0.0d && this.f1305g != 0.0d) {
                        z4 = false;
                    }
                    Log.e("PcmRecorder", "cannot get record permission, get invalid audio data.", new Object[0]);
                    break;
                }
            } else {
                j10 = jCurrentTimeMillis;
            }
            if (this.f1302a.length > iB) {
                Log.d("PcmRecorder", "current record read size is less than buffer size: " + iB, new Object[0]);
                Thread.sleep((long) this.f1308j);
            }
            jCurrentTimeMillis = j10;
            i10 = 0;
        }
        c();
    }
}
