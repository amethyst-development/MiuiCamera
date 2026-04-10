package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class SipHashFunction extends AbstractHashFunction implements Serializable {
    static final HashFunction SIP_HASH_24 = new SipHashFunction(2, 4, 506097522914230528L, 1084818905618843912L);
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17936c;
    private final int d;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private final long f17937k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private final long f17938k1;

    public static final class SipHasher extends AbstractStreamingHasher {
        private static final int CHUNK_SIZE = 8;
        private long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f17939c;
        private final int d;
        private long finalM;

        /* JADX INFO: renamed from: v0, reason: collision with root package name */
        private long f17940v0;

        /* JADX INFO: renamed from: v1, reason: collision with root package name */
        private long f17941v1;
        private long v2;

        /* JADX INFO: renamed from: v3, reason: collision with root package name */
        private long f17942v3;

        public SipHasher(int i10, int i11, long j10, long j11) {
            super(8);
            this.b = 0L;
            this.finalM = 0L;
            this.f17939c = i10;
            this.d = i11;
            this.f17940v0 = 8317987319222330741L ^ j10;
            this.f17941v1 = 7237128888997146477L ^ j11;
            this.v2 = 7816392313619706465L ^ j10;
            this.f17942v3 = 8387220255154660723L ^ j11;
        }

        private void processM(long j10) {
            this.f17942v3 ^= j10;
            sipRound(this.f17939c);
            this.f17940v0 = j10 ^ this.f17940v0;
        }

        private void sipRound(int i10) {
            for (int i11 = 0; i11 < i10; i11++) {
                long j10 = this.f17940v0;
                long j11 = this.f17941v1;
                this.f17940v0 = j10 + j11;
                this.v2 += this.f17942v3;
                this.f17941v1 = Long.rotateLeft(j11, 13);
                long jRotateLeft = Long.rotateLeft(this.f17942v3, 16);
                long j12 = this.f17941v1;
                long j13 = this.f17940v0;
                this.f17941v1 = j12 ^ j13;
                this.f17942v3 = jRotateLeft ^ this.v2;
                long jRotateLeft2 = Long.rotateLeft(j13, 32);
                long j14 = this.v2;
                long j15 = this.f17941v1;
                this.v2 = j14 + j15;
                this.f17940v0 = jRotateLeft2 + this.f17942v3;
                this.f17941v1 = Long.rotateLeft(j15, 17);
                long jRotateLeft3 = Long.rotateLeft(this.f17942v3, 21);
                long j16 = this.f17941v1;
                long j17 = this.v2;
                this.f17941v1 = j16 ^ j17;
                this.f17942v3 = jRotateLeft3 ^ this.f17940v0;
                this.v2 = Long.rotateLeft(j17, 32);
            }
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public HashCode makeHash() {
            long j10 = this.finalM ^ (this.b << 56);
            this.finalM = j10;
            processM(j10);
            this.v2 ^= 255;
            sipRound(this.d);
            return HashCode.fromLong(((this.f17940v0 ^ this.f17941v1) ^ this.v2) ^ this.f17942v3);
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void process(ByteBuffer byteBuffer) {
            this.b += 8;
            processM(byteBuffer.getLong());
        }

        @Override // com.google.common.hash.AbstractStreamingHasher
        public void processRemaining(ByteBuffer byteBuffer) {
            this.b += (long) byteBuffer.remaining();
            int i10 = 0;
            while (byteBuffer.hasRemaining()) {
                this.finalM ^= (((long) byteBuffer.get()) & 255) << i10;
                i10 += 8;
            }
        }
    }

    public SipHashFunction(int i10, int i11, long j10, long j11) {
        Preconditions.checkArgument(i10 > 0, "The number of SipRound iterations (c=%s) during Compression must be positive.", i10);
        Preconditions.checkArgument(i11 > 0, "The number of SipRound iterations (d=%s) during Finalization must be positive.", i11);
        this.f17936c = i10;
        this.d = i11;
        this.f17937k0 = j10;
        this.f17938k1 = j11;
    }

    @Override // com.google.common.hash.HashFunction
    public int bits() {
        return 64;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof SipHashFunction)) {
            return false;
        }
        SipHashFunction sipHashFunction = (SipHashFunction) obj;
        return this.f17936c == sipHashFunction.f17936c && this.d == sipHashFunction.d && this.f17937k0 == sipHashFunction.f17937k0 && this.f17938k1 == sipHashFunction.f17938k1;
    }

    public int hashCode() {
        return (int) ((((long) ((SipHashFunction.class.hashCode() ^ this.f17936c) ^ this.d)) ^ this.f17937k0) ^ this.f17938k1);
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher newHasher() {
        return new SipHasher(this.f17936c, this.d, this.f17937k0, this.f17938k1);
    }

    public String toString() {
        int i10 = this.f17936c;
        int i11 = this.d;
        long j10 = this.f17937k0;
        long j11 = this.f17938k1;
        StringBuilder sb2 = new StringBuilder(81);
        sb2.append("Hashing.sipHash");
        sb2.append(i10);
        sb2.append(i11);
        sb2.append("(");
        sb2.append(j10);
        sb2.append(", ");
        sb2.append(j11);
        sb2.append(")");
        return sb2.toString();
    }
}
