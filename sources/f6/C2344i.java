package f6;

/* JADX INFO: renamed from: f6.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2344i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f22024a = new int[8];
    public int b = 0;

    public final void a(int i10) {
        int[] iArr = this.f22024a;
        int length = iArr.length;
        int i11 = this.b;
        if (length == i11) {
            int[] iArr2 = new int[i11 + i11];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f22024a = iArr2;
        }
        int[] iArr3 = this.f22024a;
        int i12 = this.b;
        this.b = i12 + 1;
        iArr3[i12] = i10;
    }

    public final int[] b() {
        int i10 = this.b;
        int[] iArr = new int[i10];
        System.arraycopy(this.f22024a, 0, iArr, 0, i10);
        return iArr;
    }
}
