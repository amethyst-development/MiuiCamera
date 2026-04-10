package Be;

import A.C0589l2;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Size;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Oe.b f1166a;
    public Ge.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ce.b f1167c;
    public Ce.b d;
    public Ge.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f1168f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Size f1169g = new Size(0, 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public De.a f1170h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float[] f1171i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Ge.h f1172j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1173k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1174l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Ce.a f1175m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public RectF f1176n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f1177o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f1178p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public He.a f1179q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public l() {
    }

    public final void a(int i10, Ge.a aVar, Ce.b bVar, Ce.b bVar2, Ge.a aVar2, int i11, int i12, Ge.h hVar, boolean z4, Ce.a aVar3, RectF rectF, boolean z7, boolean z10, He.a aVar4) {
        De.a aVar5 = De.a.f1929a;
        this.f1174l = i10;
        this.b = aVar;
        this.f1167c = bVar;
        this.d = bVar2;
        this.e = aVar2;
        c(i11, i12);
        this.f1170h = aVar5;
        this.f1172j = hVar;
        this.f1173k = z4;
        this.f1175m = aVar3;
        this.f1176n = rectF;
        this.f1177o = z7;
        this.f1178p = z10;
        this.f1179q = aVar4;
    }

    public final void b(Oe.b bVar, Ge.a aVar, Ce.b bVar2, Ce.b bVar3, Ge.a aVar2, int i10, int i11, De.a aVar3, float[] fArr, Ge.h hVar, boolean z4) {
        this.f1166a = bVar;
        this.b = aVar;
        this.f1167c = bVar2;
        this.d = bVar3;
        this.e = aVar2;
        c(i10, i11);
        this.f1170h = aVar3;
        this.f1171i = fArr;
        this.f1172j = hVar;
        this.f1173k = z4;
    }

    public final void c(int i10, int i11) {
        this.f1168f.set(0, 0, i10, i11);
    }

    @NonNull
    public String toString() {
        Locale locale = Locale.ENGLISH;
        int i10 = this.f1166a.b;
        int iA = this.f1167c.a();
        int iA2 = this.d.a();
        Rect rect = this.f1168f;
        int iWidth = rect.width();
        int iHeight = rect.height();
        int iOrdinal = this.f1170h.ordinal();
        boolean z4 = this.f1173k;
        String string = Arrays.toString(this.f1171i);
        StringBuilder sbB = C0589l2.b(i10, iA, "RenderParams: oes(", ") fboIn(", ") fboOut(");
        androidx.concurrent.futures.a.h(sbB, iA2, ") width(", iWidth, ") height(");
        androidx.concurrent.futures.a.h(sbB, iHeight, ") animType(", iOrdinal, ") effect(");
        sbB.append(z4);
        sbB.append(") trans(");
        sbB.append(string);
        sbB.append(")");
        return sbB.toString();
    }

    public l(l lVar) {
        this.f1166a = lVar.f1166a;
        this.b = lVar.b;
        this.f1167c = lVar.f1167c;
        this.d = lVar.d;
        this.e = lVar.e;
        c(lVar.f1168f.width(), lVar.f1168f.height());
        this.f1170h = lVar.f1170h;
        this.f1171i = lVar.f1171i;
        this.f1172j = lVar.f1172j;
        this.f1173k = lVar.f1173k;
    }
}
