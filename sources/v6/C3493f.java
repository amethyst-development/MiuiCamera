package v6;

import A.N;

/* JADX INFO: renamed from: v6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3493f extends C3490c {
    @Override // v6.C3490c, v6.AbstractC3489b
    public final String j() {
        return "timewatermark";
    }

    @Override // v6.C3490c
    public final String l() {
        return "timewatermark";
    }

    @Override // v6.C3490c
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Timewatermark{offset=");
        sb2.append(this.b);
        sb2.append(", length=");
        sb2.append(this.f29093c);
        sb2.append(", width=");
        sb2.append(this.d);
        sb2.append(", height=");
        sb2.append(this.e);
        sb2.append(", paddingX=");
        sb2.append(this.f29094f);
        sb2.append(", paddingY=");
        sb2.append(this.f29095g);
        sb2.append(", isLTR=");
        sb2.append(this.f29096h);
        sb2.append(", dataLength=");
        return N.h(sb2, this.f29093c, '}');
    }
}
