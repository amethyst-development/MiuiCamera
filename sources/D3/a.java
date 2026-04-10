package D3;

import A.C0594m2;
import B3.e;
import android.graphics.Rect;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f1837a;
    public final Rect b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1838c;

    public a(Boolean bool, Rect rect, float f10) {
        this.f1837a = bool;
        this.b = rect;
        this.f1838c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f1837a, aVar.f1837a) && l.a(this.b, aVar.b) && Float.compare(this.f1838c, aVar.f1838c) == 0;
    }

    public final int hashCode() {
        Boolean bool = this.f1837a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Rect rect = this.b;
        return Float.hashCode(this.f1838c) + ((iHashCode + (rect != null ? rect.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ZoomMapAsdData(isEisEnable=");
        sb2.append(this.f1837a);
        sb2.append(", zoomMapRect=");
        sb2.append(this.b);
        sb2.append(", zoomRatio=");
        return C0594m2.g(sb2, ")", this.f1838c);
    }
}
