package com.xiaomi.ai.android.vad;

import e9.InterfaceC2264a;
import java.util.Arrays;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public class Vad2 implements InterfaceC2264a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static boolean f18204o = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f18205a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f18206c;
    public byte[] d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18207f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18208g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18209h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f18210i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18211j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18212k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f18213l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f18214m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f18215n;

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f18216a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f18217c;

        public a() {
        }
    }

    private native long createTask(long j10);

    private native int endDelay(long j10, long j11);

    private native boolean hasVoice(long j10, long j11, byte[] bArr, int i10, int[] iArr);

    private native long newVad(int i10, int i11, int i12, int i13);

    private native boolean releaseVad(long j10);

    private native int startDelay(long j10, long j11);

    private native boolean stopTask(long j10, long j11, int[] iArr);

    @Override // e9.InterfaceC2264a
    public final synchronized boolean a(byte[] bArr) {
        if (!this.f18215n) {
            C2841a.d("Vad2", "checkVad: mAvailable=" + this.f18215n);
            return false;
        }
        int length = bArr.length;
        int i10 = this.e;
        int i11 = length + i10;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(this.d, 0, bArr2, 0, i10);
        System.arraycopy(bArr, 0, bArr2, this.e, length);
        this.e = i11 % 640;
        int i12 = i11 / 640;
        for (int i13 = 0; i13 < i12; i13++) {
            System.arraycopy(bArr2, i13 * 640, this.d, 0, 640);
            boolean zB = b(this.d);
            if (!this.f18207f && zB) {
                this.f18207f = true;
            }
            if (this.f18207f && !zB) {
                this.f18207f = false;
                return true;
            }
            this.f18207f = zB;
        }
        System.arraycopy(bArr2, i12 * 640, this.d, 0, this.e);
        return false;
    }

    public final synchronized boolean b(byte[] bArr) {
        if (!this.f18215n) {
            C2841a.d("Vad2", "hasVoice: mAvailable=" + this.f18215n);
            return false;
        }
        a aVarC = c(bArr);
        if (aVarC == null) {
            return false;
        }
        if (!aVarC.f18216a) {
            return false;
        }
        int i10 = this.f18208g;
        int i11 = aVarC.b;
        if (i10 != i11) {
            this.f18210i = true;
        }
        int i12 = aVarC.f18217c;
        if (i12 > this.f18209h && this.f18210i) {
            this.f18210i = false;
        }
        this.f18208g = i11;
        this.f18209h = i12;
        return this.f18210i;
    }

    public final a c(byte[] bArr) {
        if (!this.f18215n) {
            C2841a.d("Vad2", "processTask: mAvailable=" + this.f18215n);
            return null;
        }
        if (bArr != null) {
            a aVar = new a();
            int[] iArr = this.f18206c;
            Arrays.fill(iArr, 0);
            if (hasVoice(this.f18205a, this.b, bArr, 640, this.f18206c)) {
                int i10 = iArr[0];
                aVar.f18216a = iArr[1] == 1;
                int i11 = iArr[2];
                aVar.b = iArr[3];
                aVar.f18217c = iArr[4];
                int i12 = iArr[5];
                int i13 = iArr[6];
                int i14 = iArr[7];
                return aVar;
            }
        }
        return null;
    }

    public final void d() {
        long j10 = this.f18205a;
        if (j10 != 0) {
            long j11 = this.b;
            if (j11 != 0 && stopTask(j10, j11, this.f18206c)) {
                int[] iArr = this.f18206c;
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = iArr[2];
                int i13 = iArr[3];
                int i14 = iArr[4];
                int i15 = iArr[5];
                int i16 = iArr[6];
                int i17 = iArr[7];
                this.b = 0L;
                return;
            }
        }
        this.b = 0L;
    }

    public final void finalize() throws Throwable {
        release();
        super.finalize();
    }

    @Override // e9.InterfaceC2264a
    public final boolean init() {
        if (!f18204o) {
            System.loadLibrary("vad2");
            f18204o = true;
        }
        release();
        long jNewVad = newVad(this.f18211j, this.f18212k, this.f18213l, this.f18214m);
        this.f18205a = jNewVad;
        this.b = createTask(jNewVad);
        this.f18207f = false;
        this.f18208g = -1;
        this.f18209h = 1;
        this.e = 0;
        this.f18215n = true;
        return true;
    }

    @Override // e9.InterfaceC2264a
    public final synchronized void release() {
        try {
            d();
            long j10 = this.f18205a;
            if (j10 != 0) {
                releaseVad(j10);
                this.f18207f = false;
                this.f18208g = -1;
                this.f18209h = 1;
                this.f18205a = 0L;
                this.e = 0;
            }
            this.f18215n = false;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
