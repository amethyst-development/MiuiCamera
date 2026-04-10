package com.xiaomi.ai.android.vad;

import com.google.android.exoplayer2.audio.AacUtil;
import e9.InterfaceC2264a;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public class Vad implements InterfaceC2264a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f18196a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18197c;
    public boolean d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18198f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18199g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f18203k;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18200h = 600;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18201i = 200;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f18202j = 4.0f;
    public byte[] e = new byte[AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND];

    private native void native_delete(long j10);

    private native long native_new();

    private native int native_vadCheckBegin(long j10, byte[] bArr, int i10, int i11);

    private native int native_vadCheckEnd(long j10, byte[] bArr, int i10, int i11);

    private native int native_vadInit(long j10, int i10, int i11, float f10);

    private native int native_vadUnInit(long j10);

    @Override // e9.InterfaceC2264a
    public final synchronized boolean a(byte[] bArr) {
        if (!this.f18203k) {
            C2841a.d("Vad", "checkVad: mAvailable=" + this.f18203k);
            return false;
        }
        if (bArr.length > 16000) {
            this.f18199g = 0;
            return false;
        }
        int i10 = this.f18199g;
        int length = bArr.length + i10;
        if (length > 16000) {
            System.arraycopy(bArr, 0, this.e, 0, bArr.length);
            this.f18199g = bArr.length;
            return false;
        }
        System.arraycopy(bArr, 0, this.e, i10, bArr.length);
        this.f18199g = length;
        if (length <= 8000) {
            return false;
        }
        boolean zB = b(length, this.e);
        this.f18199g = 0;
        if (zB || !this.f18198f) {
            this.f18198f = zB;
            return false;
        }
        this.f18198f = false;
        return true;
    }

    public final boolean b(int i10, byte[] bArr) {
        if (i10 < 8000 || i10 > 16000) {
            throw new IllegalArgumentException("buffer length must more than 8k bytes and less than 16k bytes");
        }
        if (!this.f18203k) {
            C2841a.d("Vad", "isSpeak: mAvailable=" + this.f18203k);
            return false;
        }
        if (!this.d) {
            int i11 = this.b + 1;
            this.b = i11;
            if (!this.f18197c) {
                if (native_vadCheckBegin(this.f18196a, bArr, i10, i11 == 1 ? 0 : 1) >= 0) {
                    this.f18197c = true;
                }
            } else if (native_vadCheckEnd(this.f18196a, bArr, i10, 1) >= 0) {
                this.f18197c = false;
                this.d = true;
            }
        }
        return this.f18197c;
    }

    public final void finalize() throws Throwable {
        super.finalize();
        long j10 = this.f18196a;
        if (j10 != 0) {
            native_vadUnInit(j10);
            native_delete(this.f18196a);
            this.f18196a = 0L;
        }
    }

    @Override // e9.InterfaceC2264a
    public final boolean init() {
        release();
        long jNative_new = native_new();
        this.f18196a = jNative_new;
        if (jNative_new == 0) {
            C2841a.d("Vad", "init: failed to new native instance");
            return false;
        }
        if (native_vadInit(jNative_new, this.f18200h, this.f18201i, this.f18202j) == 0) {
            this.f18203k = true;
            return true;
        }
        C2841a.d("Vad", "init: failed to init native vad");
        release();
        return false;
    }

    @Override // e9.InterfaceC2264a
    public final void release() {
        this.d = false;
        this.f18197c = false;
        this.b = 0;
        this.f18199g = 0;
        this.f18198f = false;
        long j10 = this.f18196a;
        if (j10 != 0) {
            native_vadUnInit(j10);
            native_delete(this.f18196a);
            this.f18196a = 0L;
        }
        this.f18203k = false;
    }
}
