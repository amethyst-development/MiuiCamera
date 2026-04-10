package n3;

/* JADX INFO: renamed from: n3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2997b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26661a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26662c;
    public int d;

    public final int a() {
        int i10 = this.f26662c;
        int i11 = this.b;
        String str = C2996a.f26660a;
        int i12 = 2;
        switch (i11) {
            case 1:
            case 2:
            case 6:
            case 7:
                i12 = 1;
                break;
            case 3:
            case 8:
                break;
            case 4:
            case 9:
            case 11:
                i12 = 4;
                break;
            case 5:
            case 10:
            case 12:
                i12 = 8;
                break;
            default:
                throw new RuntimeException("getBytesLengthByFormat unknow format");
        }
        return i10 * i12;
    }
}
