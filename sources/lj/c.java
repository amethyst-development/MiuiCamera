package lj;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f23901a = a("ftyp");
    public static final int b = a("free");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f23902c = a("moov");
    public static final int d = a("mdat");
    public static final int e = a("wide");

    public static int a(String str) {
        byte[] bArrA = sj.a.a(str);
        byte b4 = bArrA[0];
        byte b10 = bArrA[1];
        byte b11 = bArrA[2];
        return (bArrA[3] & 255) | (b4 << 24) | ((b10 & 255) << 16) | ((b11 & 255) << 8);
    }
}
