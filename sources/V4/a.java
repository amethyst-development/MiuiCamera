package V4;

import A.C0594m2;
import A.S;
import A3.H2;
import K2.j;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8961a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8962c;
    public final String d;
    public final long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f8963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f8964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8966i;

    public a(int i10, boolean z4, int i11, String musicName, long j10, String str, String filterValue, int i12, boolean z7) {
        l.f(musicName, "musicName");
        l.f(filterValue, "filterValue");
        this.f8961a = i10;
        this.b = z4;
        this.f8962c = i11;
        this.d = musicName;
        this.e = j10;
        this.f8963f = str;
        this.f8964g = filterValue;
        this.f8965h = i12;
        this.f8966i = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8961a == aVar.f8961a && this.b == aVar.b && this.f8962c == aVar.f8962c && l.a(this.d, aVar.d) && this.e == aVar.e && l.a(this.f8963f, aVar.f8963f) && l.a(this.f8964g, aVar.f8964g) && this.f8965h == aVar.f8965h && this.f8966i == aVar.f8966i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8966i) + C0594m2.a(this.f8965h, H2.b(H2.b(j.d(H2.b(C0594m2.a(this.f8962c, j.e(Integer.hashCode(this.f8961a) * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31, this.f8963f), 31, this.f8964g), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyMiLiveVideoSegmentBean(quality=");
        sb2.append(this.f8961a);
        sb2.append(", isFrontCamera=");
        sb2.append(this.b);
        sb2.append(", count=");
        sb2.append(this.f8962c);
        sb2.append(", musicName=");
        sb2.append(this.d);
        sb2.append(", totalDuration=");
        sb2.append(this.e);
        sb2.append(", filterName=");
        sb2.append(this.f8963f);
        sb2.append(", filterValue=");
        sb2.append(this.f8964g);
        sb2.append(", speedId=");
        sb2.append(this.f8965h);
        sb2.append(", isFaceBeautyOn=");
        return S.j(sb2, this.f8966i, ")");
    }
}
