package Vg;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends r {
    @Override // Vg.r
    public final boolean b() {
        char cCharAt;
        int iS = s();
        String str = this.e;
        return (iS >= str.length() || iS == -1 || (cCharAt = str.charAt(iS)) == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
    }

    @Override // Vg.r
    public final byte e() {
        int iS = s();
        String str = this.e;
        if (iS >= str.length() || iS == -1) {
            return (byte) 10;
        }
        this.f9449a = iS + 1;
        return Ae.b.b(str.charAt(iS));
    }

    @Override // Vg.r
    public final void f(char c6) {
        int iS = s();
        String str = this.e;
        if (iS >= str.length() || iS == -1) {
            this.f9449a = -1;
            v(c6);
            throw null;
        }
        char cCharAt = str.charAt(iS);
        this.f9449a = iS + 1;
        if (cCharAt == c6) {
            return;
        }
        v(c6);
        throw null;
    }

    @Override // Vg.r
    public final byte q() {
        int iS = s();
        String str = this.e;
        if (iS >= str.length() || iS == -1) {
            return (byte) 10;
        }
        this.f9449a = iS;
        return Ae.b.b(str.charAt(iS));
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        r9.f9449a = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        return r0;
     */
    @Override // Vg.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int s() {
        int i10;
        int iV = this.f9449a;
        if (iV == -1) {
            return iV;
        }
        while (true) {
            String str = this.e;
            if (iV >= str.length()) {
                break;
            }
            char cCharAt = str.charAt(iV);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt != '/' || (i10 = iV + 1) >= str.length()) {
                    break;
                }
                char cCharAt2 = str.charAt(i10);
                if (cCharAt2 == '*') {
                    int iW = Cg.p.W(str, "*/", iV + 2, false, 4);
                    if (iW == -1) {
                        this.f9449a = str.length();
                        r.m(this, "Expected end of the block comment: \"*/\", but had EOF instead", 0, null, 6);
                        throw null;
                    }
                    iV = iW + 2;
                } else {
                    if (cCharAt2 != '/') {
                        break;
                    }
                    iV = Cg.p.V(str, '\n', iV + 2, false, 4);
                    if (iV == -1) {
                        iV = str.length();
                    }
                }
            }
            iV++;
        }
    }
}
