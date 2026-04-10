package Yg;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f10387a;
    public ImageView.ScaleType b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public a() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.a(this.f10387a, aVar.f10387a) && this.b == aVar.b;
    }

    public final int hashCode() {
        Drawable drawable = this.f10387a;
        int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
        ImageView.ScaleType scaleType = this.b;
        return iHashCode + (scaleType != null ? scaleType.hashCode() : 0);
    }

    public final String toString() {
        return "ImageViewAttributes(src=" + this.f10387a + ", scale_Type=" + this.b + ')';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public a(int i10) {
        this.f10387a = null;
        this.b = null;
    }
}
