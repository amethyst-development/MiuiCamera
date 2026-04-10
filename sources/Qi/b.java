package Qi;

import A.W;
import android.graphics.Paint;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class b<T extends Paint> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f8104a;
    public int[] b = null;

    public b(T t10) {
        this.f8104a = t10;
        t10.setAlpha(255);
    }

    public final boolean a(int[] iArr) {
        this.b = iArr;
        T t10 = this.f8104a;
        int color = t10.getColor();
        t10.setColor(0);
        return color != 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("color=#");
        sb2.append(Integer.toHexString(this.f8104a.getColor()));
        sb2.append(", state=");
        int[] iArr = this.b;
        return W.h(sb2, iArr != null ? Arrays.toString(iArr) : "null", ", colorList=null");
    }
}
