package Zg;

import A.C0594m2;
import A.Q;
import A3.H2;
import We.s;
import android.graphics.drawable.Drawable;
import androidx.core.view.GravityCompat;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f10620a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10621c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f10622f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f10623g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f10624h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f10625i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f10626j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC2906a<s> f10627k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f10628l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f10629m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d() {
        this(null, null, null, 0, 0, null, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return l.a(this.f10620a, dVar.f10620a) && l.a(this.b, dVar.b) && this.f10621c == dVar.f10621c && this.d == dVar.d && this.e == dVar.e && l.a(this.f10622f, dVar.f10622f) && this.f10623g == dVar.f10623g && this.f10624h == dVar.f10624h && this.f10625i == dVar.f10625i && this.f10626j == dVar.f10626j && l.a(this.f10627k, dVar.f10627k) && this.f10628l == dVar.f10628l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [int] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        Drawable drawable = this.f10620a;
        int iA = C0594m2.a(this.f10624h, C0594m2.a(this.f10623g, H2.b(C0594m2.a(this.e, C0594m2.a(this.d, C0594m2.a(this.f10621c, H2.b((drawable == null ? 0 : drawable.hashCode()) * 31, 31, this.b), 31), 31), 31), 31, this.f10622f), 31), 31);
        boolean z4 = this.f10625i;
        ?? r22 = z4;
        if (z4) {
            r22 = 1;
        }
        int i10 = (iA + r22) * 31;
        boolean z7 = this.f10626j;
        ?? r23 = z7;
        if (z7) {
            r23 = 1;
        }
        int iHashCode = (this.f10627k.hashCode() + ((i10 + r23) * 31)) * 31;
        boolean z10 = this.f10628l;
        return iHashCode + (z10 ? 1 : z10);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MixBarItem(image=");
        sb2.append(this.f10620a);
        sb2.append(", text=");
        sb2.append(this.b);
        sb2.append(", imageResId=");
        sb2.append(this.f10621c);
        sb2.append(", textResId=");
        sb2.append(this.d);
        sb2.append(", contentDescriptionRes=");
        sb2.append(this.e);
        sb2.append(", contentDescription=");
        sb2.append(this.f10622f);
        sb2.append(", gravity=");
        sb2.append(this.f10623g);
        sb2.append(", index=");
        sb2.append(this.f10624h);
        sb2.append(", enable=");
        sb2.append(this.f10625i);
        sb2.append(", divider=");
        sb2.append(this.f10626j);
        sb2.append(", clickListener=");
        sb2.append(this.f10627k);
        sb2.append(", select=");
        return Q.g(sb2, this.f10628l, ')');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r6v1, (wrap:char:SGET), r7v1 */
    public d(Drawable drawable, String text, String contentDescription, int i10, int i11, InterfaceC2906a clickListener, int i12) {
        drawable = (i12 & 1) != 0 ? null : drawable;
        text = (i12 & 2) != 0 ? "" : text;
        contentDescription = (i12 & 32) != 0 ? "" : contentDescription;
        i10 = (i12 & 64) != 0 ? GravityCompat.START : i10;
        i11 = (i12 & 128) != 0 ? 0 : i11;
        clickListener = (i12 & 1024) != 0 ? c.f10619a : clickListener;
        l.f(text, "text");
        l.f(contentDescription, "contentDescription");
        l.f(clickListener, "clickListener");
        this.f10620a = drawable;
        this.b = text;
        this.f10621c = 0;
        this.d = 0;
        this.e = 0;
        this.f10622f = contentDescription;
        this.f10623g = i10;
        this.f10624h = i11;
        this.f10625i = true;
        this.f10626j = false;
        this.f10627k = clickListener;
        this.f10628l = false;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i10);
        sb2.append(NameUtil.HYPHEN);
        sb2.append(i11);
        this.f10629m = sb2.toString();
    }
}
