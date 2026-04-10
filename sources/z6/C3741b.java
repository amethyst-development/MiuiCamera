package z6;

import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: z6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3741b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3740a f30567a;

    static {
        C3740a c3740a = new C3740a("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, '=', 76);
        f30567a = new C3740a(c3740a);
        byte[] bArr = c3740a.f30561c;
        System.arraycopy(bArr, 0, new byte[64], 0, bArr.length);
        char[] cArr = c3740a.b;
        System.arraycopy(cArr, 0, new char[64], 0, cArr.length);
        int[] iArr = c3740a.f30560a;
        System.arraycopy(iArr, 0, new int[128], 0, iArr.length);
        StringBuilder sb2 = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb2.setCharAt(sb2.indexOf("+"), NameUtil.HYPHEN);
        sb2.setCharAt(sb2.indexOf("/"), NameUtil.USCORE);
        new C3740a("MODIFIED-FOR-URL", sb2.toString(), false, (char) 0, Integer.MAX_VALUE);
    }
}
