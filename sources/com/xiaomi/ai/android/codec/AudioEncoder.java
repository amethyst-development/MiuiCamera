package com.xiaomi.ai.android.codec;

import Nf.j;
import Z8.e;
import k9.C2841a;

/* JADX INFO: loaded from: classes4.dex */
public class AudioEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f18192a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f18193c;
    public byte[] d;

    private native void native_delete(long j10);

    private native int native_encode(long j10, byte[] bArr, byte[] bArr2, boolean z4);

    private native int native_init(long j10);

    private native long native_new();

    private native int native_setEncoderMode(long j10, int i10);

    private native int native_setOpusBitrate(long j10, int i10);

    public final int a(byte[] bArr, boolean z4) {
        if (this.b.equals("BV32_FLOAT")) {
            this.d = new byte[(((bArr.length - 1) / 160) + 1) * 20];
        }
        return native_encode(this.f18193c, bArr, this.d, z4);
    }

    public final boolean b() {
        long j10;
        c();
        j jVar = this.f18192a.b;
        String strD = jVar.d("asr.codec", "PCM");
        this.b = strD;
        if ("PCM".equals(strD)) {
            C2841a.d("AudioEncoder", "init: no need encode pcm");
            return false;
        }
        long jNative_new = native_new();
        this.f18193c = jNative_new;
        if (jNative_new == 0) {
            C2841a.d("AudioEncoder", "init: failed to new native instance");
            return false;
        }
        if (this.b.equals("BV32_FLOAT")) {
            native_setEncoderMode(this.f18193c, 1);
        } else if (this.b.equals("OPUS")) {
            native_setEncoderMode(this.f18193c, 2);
            int i10 = 32000;
            if (32000 == jVar.b("asr.opus.bitrate", 32000)) {
                j10 = this.f18193c;
            } else {
                j10 = this.f18193c;
                i10 = 64000;
            }
            native_setOpusBitrate(j10, i10);
            this.d = new byte[4096];
        }
        native_init(this.f18193c);
        return true;
    }

    public final void c() {
        long j10 = this.f18193c;
        if (j10 != 0) {
            native_delete(j10);
            this.f18193c = 0L;
        }
    }

    public final void finalize() throws Throwable {
        super.finalize();
        long j10 = this.f18193c;
        if (j10 != 0) {
            native_delete(j10);
            this.f18193c = 0L;
        }
    }
}
