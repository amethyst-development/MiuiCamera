package W6;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f9820a = new l();

    public static j a(int i10) {
        j[] jVarArr = j.b;
        return (i10 > 10 || i10 < -1) ? new j(i10) : j.b[i10 - (-1)];
    }

    public static u b(String str) {
        u uVar = u.b;
        if (str == null) {
            return null;
        }
        return str.isEmpty() ? u.b : new u(str);
    }
}
