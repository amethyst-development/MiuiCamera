package Fe;

import A.M;
import androidx.annotation.NonNull;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends A5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f2926c;
    public boolean d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2927f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float[] f2931j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f2933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2935n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f2936o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2937p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c() {
        super(1, false);
        g();
    }

    public final void g() {
        this.f2926c = null;
        this.d = false;
        this.e = 0;
        this.f2927f = 100;
        this.f2928g = false;
        this.f2930i = false;
        this.f2931j = null;
        this.f2932k = false;
        this.f2933l = false;
        this.f2937p = 0;
        this.f2934m = false;
        this.f2935n = false;
        this.f2936o = false;
    }

    @Override // A5.a
    @NonNull
    public final String toString() {
        Locale locale = Locale.ENGLISH;
        String str = this.f2926c;
        int i10 = this.e;
        int i11 = this.f2927f;
        boolean z4 = this.d;
        boolean z7 = this.f2928g;
        boolean z10 = this.f2930i;
        boolean z11 = this.f2932k;
        boolean z12 = this.f2934m;
        boolean z13 = this.f2935n;
        boolean z14 = this.f2936o;
        StringBuilder sbH = M.h("[FilterRendererAttribute] mLookupTableName:(", str, "), mLookupTableSize:(", i10, ")mEffectDegree:(");
        sbH.append(i11);
        sbH.append("), mNeedDark:(");
        sbH.append(z4);
        sbH.append("), mNeedNoise:(");
        sbH.append(z7);
        sbH.append("),mNeedSharpen:(");
        sbH.append(z10);
        sbH.append("),mSupportCloud:(");
        sbH.append(z11);
        sbH.append("),mNeedBlackSoft:(");
        sbH.append(z12);
        sbH.append("),mNeedWhiteSoft:(");
        sbH.append(z13);
        sbH.append("),mNeedSoftFocus:(");
        sbH.append(z14);
        sbH.append(")");
        return sbH.toString();
    }

    public c(De.d dVar) {
        super(1, false);
        this.b = dVar;
        g();
    }
}
