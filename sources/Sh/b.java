package Sh;

import android.graphics.drawable.Drawable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends a {
    public static final /* synthetic */ int d = 0;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f8485c;

    public b(Drawable drawable) {
        int[] state = drawable.getState();
        Drawable drawable2 = this.f8484a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f8484a = drawable;
        drawable.setCallback(this);
        this.b = new int[0];
        this.f8485c = new int[0];
        a(state);
    }

    public final void a(int[] iArr) {
        if (Arrays.equals(iArr, this.b)) {
            return;
        }
        this.b = iArr;
        int[] iArr2 = this.f8485c;
        int[] iArr3 = new int[iArr2.length + iArr.length];
        System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
        this.f8484a.setState(iArr3);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setState(int[] iArr) {
        if (Arrays.equals(iArr, this.f8485c)) {
            return false;
        }
        this.f8485c = iArr;
        int[] iArr2 = this.b;
        int[] iArr3 = new int[iArr.length + iArr2.length];
        System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        System.arraycopy(iArr, 0, iArr3, iArr2.length, iArr.length);
        return this.f8484a.setState(iArr3);
    }
}
