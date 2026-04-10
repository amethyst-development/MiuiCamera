package F1;

import A.C0594m2;
import A.S;
import android.graphics.Bitmap;
import android.net.Uri;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2640a;
    public Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2641c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2642f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Bitmap f2643g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2644h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f2645i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public x() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return this.f2640a == xVar.f2640a && kotlin.jvm.internal.l.a(this.b, xVar.b) && kotlin.jvm.internal.l.a(this.f2641c, xVar.f2641c) && this.d == xVar.d && this.e == xVar.e && this.f2642f == xVar.f2642f && kotlin.jvm.internal.l.a(this.f2643g, xVar.f2643g) && this.f2644h == xVar.f2644h && this.f2645i == xVar.f2645i;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f2640a) * 31;
        Uri uri = this.b;
        int iHashCode2 = (iHashCode + (uri == null ? 0 : uri.hashCode())) * 31;
        String str = this.f2641c;
        int iE = K2.j.e(K2.j.e(K2.j.e((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f2642f);
        Bitmap bitmap = this.f2643g;
        return Boolean.hashCode(this.f2645i) + C0594m2.a(this.f2644h, (iE + (bitmap != null ? bitmap.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        int i10 = this.f2640a;
        Uri uri = this.b;
        String str = this.f2641c;
        boolean z4 = this.d;
        boolean z7 = this.e;
        boolean z10 = this.f2642f;
        Bitmap bitmap = this.f2643g;
        int i11 = this.f2644h;
        StringBuilder sb2 = new StringBuilder("PrintParam(shootOrientation=");
        sb2.append(i10);
        sb2.append(", uri=");
        sb2.append(uri);
        sb2.append(", tempPath=");
        sb2.append(str);
        sb2.append(", waitingResult=");
        sb2.append(z4);
        sb2.append(", printing=");
        sb2.append(z7);
        sb2.append(", pendingPrint=");
        sb2.append(z10);
        sb2.append(", mBitmap=");
        sb2.append(bitmap);
        sb2.append(", jobId=");
        sb2.append(i11);
        sb2.append(", supportWCG=");
        return S.j(sb2, this.f2645i, ")");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public x(int i10) {
        boolean z4 = C3593b.f29847h;
        boolean zW0 = C3593b.C0436b.f29857a.W0();
        this.f2640a = 0;
        this.b = null;
        this.f2641c = null;
        this.d = false;
        this.e = false;
        this.f2642f = false;
        this.f2643g = null;
        this.f2644h = 0;
        this.f2645i = zW0;
    }
}
