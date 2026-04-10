package t6;

import A.N;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends AbstractC3367a {
    @Override // t6.AbstractC3367a
    public final String i() {
        return "sdcard/DCIM/Camera/evMinusMainImage%s.yuv";
    }

    @Override // t6.AbstractC3367a
    public final String j() {
        return "DepthMinusYuvData";
    }

    @Override // t6.AbstractC3367a
    public final String k() {
        return "evminusyuv";
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DepthMinusYuvData{offset=");
        sb2.append(this.f28522a);
        sb2.append(", length=");
        sb2.append(this.b);
        sb2.append(", width=");
        sb2.append(this.f28523c);
        sb2.append(", height=");
        return N.h(sb2, this.d, '}');
    }
}
