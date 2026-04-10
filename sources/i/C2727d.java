package i;

import java.io.IOException;
import java.io.PushbackReader;

/* JADX INFO: renamed from: i.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2727d extends PushbackReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f22518a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f22519c;

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00d0 A[SYNTHETIC] */
    @Override // java.io.PushbackReader, java.io.FilterReader, java.io.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(char[] cArr, int i10, int i11) throws IOException {
        int i12;
        int i13;
        char[] cArr2 = new char[8];
        int i14 = 1;
        int i15 = i10;
        int i16 = 0;
        int i17 = 0;
        loop0: while (true) {
            i12 = i14;
            while (i12 != 0 && i16 < i11) {
                i12 = super.read(cArr2, i17, i14) == i14 ? i14 : 0;
                if (i12 != 0) {
                    char c6 = cArr2[i17];
                    int i18 = this.f22518a;
                    if (i18 == 0) {
                        if (c6 == '&') {
                            i14 = 1;
                            this.f22518a = 1;
                        }
                        i13 = this.f22518a;
                        if (i13 != 0) {
                            if (C2731h.a(c6)) {
                                c6 = ' ';
                            }
                            cArr[i15] = c6;
                            i16++;
                            i15++;
                        } else {
                            i17++;
                            if (i13 == 5) {
                                unread(cArr2, 0, i17);
                            }
                        }
                        i17 = 0;
                    } else if (i18 != i14) {
                        if (i18 != 2) {
                            if (i18 == 3) {
                                if (('0' <= c6 && c6 <= '9') || (('a' <= c6 && c6 <= 'f') || ('A' <= c6 && c6 <= 'F'))) {
                                    this.b = Character.digit(c6, 16) + (this.b * 16);
                                    int i19 = this.f22519c + 1;
                                    this.f22519c = i19;
                                    if (i19 <= 4) {
                                        this.f22518a = 3;
                                    }
                                } else if (c6 != ';' || !C2731h.a((char) this.b)) {
                                }
                                this.f22518a = 5;
                            } else if (i18 == 4) {
                                if ('0' <= c6 && c6 <= '9') {
                                    this.b = Character.digit(c6, 10) + (this.b * 10);
                                    int i20 = this.f22519c + 1;
                                    this.f22519c = i20;
                                    if (i20 <= 5) {
                                        this.f22518a = 4;
                                    }
                                } else if (c6 == ';' && C2731h.a((char) this.b)) {
                                    this.f22518a = 0;
                                    c6 = (char) this.b;
                                }
                                this.f22518a = 5;
                            } else if (i18 == 5) {
                                this.f22518a = 0;
                            }
                        } else if (c6 == 'x') {
                            this.b = 0;
                            this.f22519c = 0;
                            this.f22518a = 3;
                        } else {
                            if ('0' <= c6 && c6 <= '9') {
                                this.b = Character.digit(c6, 10);
                                this.f22519c = 1;
                                this.f22518a = 4;
                            }
                            this.f22518a = 5;
                        }
                    } else if (c6 == '#') {
                        this.f22518a = 2;
                    } else {
                        this.f22518a = 5;
                    }
                    i14 = 1;
                    i13 = this.f22518a;
                    if (i13 != 0) {
                    }
                    i17 = 0;
                } else if (i17 > 0) {
                    break;
                }
            }
            unread(cArr2, 0, i17);
            this.f22518a = 5;
            i17 = 0;
        }
        if (i16 > 0 || i12 != 0) {
            return i16;
        }
        return -1;
    }
}
