package zd;

import A.W;
import A.X;
import A3.H2;
import K2.j;
import android.graphics.Bitmap;
import com.faceunity.core.entity.FUBundleData;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList<FUBundleData> f30767a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f30768c;
    public final ArrayList<String> d;
    public final Bitmap e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f30769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f30770g;

    public e() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public e(ArrayList arrayList, ArrayList arrayList2, String str) {
        String key = String.valueOf(System.nanoTime());
        l.f(key, "key");
        this.f30767a = arrayList;
        this.b = str;
        this.f30768c = "";
        this.d = arrayList2;
        this.e = null;
        this.f30769f = true;
        this.f30770g = key;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return l.a(this.f30767a, eVar.f30767a) && l.a(this.b, eVar.b) && l.a(this.f30768c, eVar.f30768c) && l.a(this.d, eVar.d) && l.a(this.e, eVar.e) && this.f30769f == eVar.f30769f && l.a(this.f30770g, eVar.f30770g);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + H2.b(H2.b(this.f30767a.hashCode() * 31, 31, this.b), 31, this.f30768c)) * 31;
        Bitmap bitmap = this.e;
        return this.f30770g.hashCode() + j.e((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31, this.f30769f);
    }

    public final String toString() {
        String str = this.f30768c;
        StringBuilder sb2 = new StringBuilder("SingleItemBean(bundleData=");
        sb2.append(this.f30767a);
        sb2.append(", icon=");
        X.o(sb2, this.b, ", iconUrl=", str, ", filterKeys=");
        sb2.append(this.d);
        sb2.append(", iconBitmap=");
        sb2.append(this.e);
        sb2.append(", enable=");
        sb2.append(this.f30769f);
        sb2.append(", key=");
        return W.h(sb2, this.f30770g, ")");
    }
}
