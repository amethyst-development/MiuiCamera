package I6;

import java.util.regex.Pattern;
import z6.C3760u;

/* JADX INFO: loaded from: classes2.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f3729a = Pattern.compile("[-_./;:]");

    public static C3760u a(String str, String str2, String str3) {
        String strTrim = str.trim();
        if (strTrim.length() <= 0) {
            return C3760u.f30645g;
        }
        String[] strArrSplit = f3729a.split(strTrim);
        return new C3760u(b(strArrSplit[0]), strArrSplit.length > 1 ? b(strArrSplit[1]) : 0, strArrSplit.length > 3 ? strArrSplit[3] : null, str2, str3, strArrSplit.length > 2 ? b(strArrSplit[2]) : 0);
    }

    public static int b(String str) {
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt > '9' || cCharAt < '0') {
                break;
            }
            i10 = (i10 * 10) + (cCharAt - '0');
        }
        return i10;
    }

    public static final void c() {
        throw new RuntimeException("Internal error: this code path should never get executed");
    }
}
