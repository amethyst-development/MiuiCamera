package i;

import h.C2661c;

/* JADX INFO: renamed from: i.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2730g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f22520a;
    public int b;

    public final char a() {
        int i10 = this.b;
        String str = this.f22520a;
        if (i10 < str.length()) {
            return str.charAt(this.b);
        }
        return (char) 0;
    }

    public final char b(int i10) {
        String str = this.f22520a;
        if (i10 < str.length()) {
            return str.charAt(i10);
        }
        return (char) 0;
    }

    public final int c(int i10, String str) throws C2661c {
        char cB = b(this.b);
        int i11 = 0;
        boolean z4 = false;
        while ('0' <= cB && cB <= '9') {
            i11 = (i11 * 10) + (cB - '0');
            z4 = true;
            int i12 = this.b + 1;
            this.b = i12;
            cB = b(i12);
        }
        if (!z4) {
            throw new C2661c(str, 5);
        }
        if (i11 > i10) {
            return i10;
        }
        if (i11 < 0) {
            return 0;
        }
        return i11;
    }

    public final boolean d() {
        return this.b < this.f22520a.length();
    }

    public final void e() {
        this.b++;
    }
}
