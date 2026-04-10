package F1;

import A.C0594m2;
import A.P;
import A3.H2;
import android.graphics.Bitmap;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import f8.C2347b;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2631a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2632c;
    public boolean d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2633f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C2347b f2634g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Bitmap f2635h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.l.a(this.f2631a, tVar.f2631a) && kotlin.jvm.internal.l.a(this.b, tVar.b) && this.f2632c == tVar.f2632c && this.d == tVar.d && this.e == tVar.e && this.f2633f == tVar.f2633f && kotlin.jvm.internal.l.a(this.f2634g, tVar.f2634g) && kotlin.jvm.internal.l.a(this.f2635h, tVar.f2635h);
    }

    public final int hashCode() {
        int iE = K2.j.e(K2.j.e(K2.j.e(C0594m2.a(this.f2632c, H2.b(this.f2631a.hashCode() * 31, 31, this.b), 31), 31, this.d), 31, this.e), 31, this.f2633f);
        C2347b c2347b = this.f2634g;
        int iHashCode = (iE + (c2347b == null ? 0 : c2347b.hashCode())) * 31;
        Bitmap bitmap = this.f2635h;
        return iHashCode + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f2631a;
        String str2 = this.b;
        int i10 = this.f2632c;
        boolean z4 = this.d;
        boolean z7 = this.e;
        boolean z10 = this.f2633f;
        C2347b c2347b = this.f2634g;
        Bitmap bitmap = this.f2635h;
        StringBuilder sbG = P.g("PictureEdit(editMenuType=", str, ", pictureFrameType=", str2, ", filterType=");
        sbG.append(i10);
        sbG.append(", isBlackBacground=");
        sbG.append(z4);
        sbG.append(", showWatermarkTime=");
        sbG.append(z7);
        sbG.append(", showWatermarkLocation=");
        sbG.append(z10);
        sbG.append(", exifInfo=");
        sbG.append(c2347b);
        sbG.append(", mPreviewBitmap=");
        sbG.append(bitmap);
        sbG.append(")");
        return sbG.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public t(int i10) {
        int i11 = P0.d.f6479w;
        this.f2631a = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        this.b = IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE;
        this.f2632c = i11;
        this.d = false;
        this.e = false;
        this.f2633f = false;
        this.f2634g = null;
        this.f2635h = null;
    }
}
