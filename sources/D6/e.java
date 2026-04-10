package D6;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends a {
    @Override // D6.a
    public final long b() {
        return Float.floatToRawIntBits(Float.NaN);
    }

    @Override // D6.a
    public final long c() {
        return Float.floatToRawIntBits(Float.NEGATIVE_INFINITY);
    }

    @Override // D6.a
    public final long e() {
        return Float.floatToRawIntBits(Float.POSITIVE_INFINITY);
    }

    @Override // D6.a
    public final long g(String str, int i10, boolean z4, long j10, int i11, boolean z7, int i12) {
        float fA;
        if (j10 == 0) {
            fA = z4 ? -0.0f : 0.0f;
        } else {
            fA = Float.NaN;
            if (z7) {
                if (-45 <= i12 && i12 <= 38) {
                    float fA2 = d.a(i12, z4, j10);
                    float fA3 = d.a(i12, z4, j10 + 1);
                    if (!Float.isNaN(fA2) && fA3 == fA2) {
                        fA = fA2;
                    }
                }
            } else if (-45 <= i11 && i11 <= 38) {
                fA = d.a(i11, z4, j10);
            }
        }
        if (Float.isNaN(fA)) {
            fA = Float.parseFloat(str.subSequence(0, i10).toString());
        }
        return Float.floatToRawIntBits(fA);
    }

    @Override // D6.a
    public final long h(String str, int i10, boolean z4, long j10, int i11, boolean z7, int i12) {
        float fB;
        if (j10 == 0) {
            fB = z4 ? -0.0f : 0.0f;
        } else {
            fB = Float.NaN;
            if (z7) {
                if (-126 <= i12 && i12 <= 127) {
                    float fB2 = d.b(i12, z4, j10);
                    float fB3 = d.b(i12, z4, j10 + 1);
                    if (!Double.isNaN(fB2) && fB3 == fB2) {
                        fB = fB2;
                    }
                }
            } else if (-126 <= i11 && i11 <= 127) {
                fB = d.b(i11, z4, j10);
            }
        }
        if (Float.isNaN(fB)) {
            fB = Float.parseFloat(str.subSequence(0, i10).toString());
        }
        return Float.floatToRawIntBits(fB);
    }
}
