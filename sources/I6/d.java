package I6;

import I6.e;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends e.b {
    public static final d d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3706c;
    public final int b = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char[] f3705a = new char[32];

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        d = new d(property);
    }

    public d(String str) {
        int i10 = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            "  ".getChars(0, 2, this.f3705a, i10);
            i10 += 2;
        }
        this.f3706c = str;
    }

    public final void a(F6.i iVar, int i10) throws IOException {
        iVar.E(this.f3706c);
        if (i10 <= 0) {
            return;
        }
        int length = i10 * this.b;
        while (true) {
            char[] cArr = this.f3705a;
            if (length <= cArr.length) {
                iVar.i0(cArr, length);
                return;
            } else {
                iVar.i0(cArr, cArr.length);
                length -= cArr.length;
            }
        }
    }
}
