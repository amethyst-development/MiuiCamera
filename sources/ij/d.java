package ij;

import A.P;

/* JADX INFO: loaded from: classes7.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f22817a = 0;

    static {
        "0123456789ABCDEF".toCharArray();
    }

    public static void a(StringBuilder sb2, String str, String[] strArr) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            String str2 = strArr[i10];
            sb2.append(str);
            sb2.append(".\"");
            sb2.append(str2);
            sb2.append('\"');
            sb2.append("=?");
            if (i10 < strArr.length - 1) {
                sb2.append(',');
            }
        }
    }

    public static String b(String str, String[] strArr) {
        StringBuilder sb2 = new StringBuilder("SELECT ");
        int length = strArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            String str2 = strArr[i10];
            sb2.append("T.\"");
            sb2.append(str2);
            sb2.append('\"');
            if (i10 < length - 1) {
                sb2.append(',');
            }
        }
        return P.f(sb2, " FROM \"", str, "\" T ");
    }
}
