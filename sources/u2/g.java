package u2;

import A.X;
import A3.H2;
import K2.j;
import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f28673a;
    public final String[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f28674c;
    public final String[] d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28675f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28676g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f28677h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h f28678i;

    public g(String str, String[] entries, String[] strArr, String[] strArr2, String defaultValue, boolean z4, int i10, h hVar, int i11) {
        z4 = (i11 & 32) != 0 ? false : z4;
        hVar = (i11 & 256) != 0 ? null : hVar;
        l.f(entries, "entries");
        l.f(defaultValue, "defaultValue");
        this.f28673a = str;
        this.b = entries;
        this.f28674c = strArr;
        this.d = strArr2;
        this.e = defaultValue;
        this.f28675f = z4;
        this.f28676g = i10;
        this.f28677h = null;
        this.f28678i = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!g.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        l.d(obj, "null cannot be cast to non-null type com.android.camera.fragment.settings.ValueListDataFactory.ValueListData");
        g gVar = (g) obj;
        return l.a(this.f28673a, gVar.f28673a) && Arrays.equals(this.b, gVar.b) && Arrays.equals(this.f28674c, gVar.f28674c) && Arrays.equals(this.d, gVar.d) && l.a(this.e, gVar.e) && this.f28675f == gVar.f28675f && this.f28676g == gVar.f28676g && l.a(this.f28677h, gVar.f28677h);
    }

    public final int hashCode() {
        int iHashCode = ((((this.f28673a.hashCode() * 31) + Arrays.hashCode(this.b)) * 31) + Arrays.hashCode(this.f28674c)) * 31;
        String[] strArr = this.d;
        int iE = (j.e(H2.b((iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31, 31, this.e), 31, this.f28675f) + this.f28676g) * 31;
        String str = this.f28677h;
        int iHashCode2 = (iE + (str != null ? str.hashCode() : 0)) * 31;
        h hVar = this.f28678i;
        return iHashCode2 + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        String string = Arrays.toString(this.b);
        String string2 = Arrays.toString(this.f28674c);
        String string3 = Arrays.toString(this.d);
        StringBuilder sb2 = new StringBuilder("ValueListData(key=");
        X.o(sb2, this.f28673a, ", entries=", string, ", entryValues=");
        X.o(sb2, string2, ", summaries=", string3, ", defaultValue=");
        sb2.append(this.e);
        sb2.append(", enableCardGroup=");
        sb2.append(this.f28675f);
        sb2.append(", fragmentTitle=");
        sb2.append(this.f28676g);
        sb2.append(", fragmentDesc=");
        sb2.append(this.f28677h);
        sb2.append(", listener=");
        sb2.append(this.f28678i);
        sb2.append(")");
        return sb2.toString();
    }
}
