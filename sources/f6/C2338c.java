package f6;

import android.graphics.Bitmap;

/* JADX INFO: renamed from: f6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2338c extends n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Bitmap f22006m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2338c(Bitmap bitmap, int i10) {
        this(bitmap);
        this.f22035h = false;
    }

    @Override // f6.n
    public final void l(Bitmap bitmap) {
    }

    @Override // f6.n
    public final Bitmap m() {
        return this.f22006m;
    }

    public C2338c(Bitmap bitmap) {
        boolean z4 = (bitmap == null || bitmap.isRecycled()) ? false : true;
        long[] jArr = o.f22040a;
        if (z4) {
            this.f22006m = bitmap;
            return;
        }
        throw new AssertionError();
    }
}
