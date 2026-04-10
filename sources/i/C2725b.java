package i;

import com.google.android.exoplayer2.C;

/* JADX INFO: renamed from: i.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2725b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f22515a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f22516c;

    public final void a(int i10) {
        byte[] bArr = this.f22515a;
        if (i10 > bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            this.f22515a = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        }
    }

    public final String b() {
        String str;
        if (this.f22516c == null) {
            int i10 = this.b;
            if (i10 >= 2) {
                byte[] bArr = this.f22515a;
                byte b = bArr[0];
                if (b == 0) {
                    if (i10 < 4 || bArr[1] != 0) {
                        str = "UTF-16BE";
                    } else {
                        if ((bArr[2] & 255) == 254 && (bArr[3] & 255) == 255) {
                            str = "UTF-32BE";
                        }
                        this.f22516c = "UTF-32";
                    }
                    this.f22516c = str;
                } else {
                    if ((b & 255) < 128) {
                        if (bArr[1] == 0) {
                            str = (i10 < 4 || bArr[2] != 0) ? C.UTF16LE_NAME : "UTF-32LE";
                            this.f22516c = str;
                        }
                    } else if ((b & 255) != 239) {
                        if ((b & 255) != 254 && i10 >= 4 && bArr[2] == 0) {
                            this.f22516c = "UTF-32";
                        } else {
                            this.f22516c = C.UTF16_NAME;
                        }
                    }
                    this.f22516c = "UTF-8";
                }
            } else {
                this.f22516c = "UTF-8";
            }
        }
        return this.f22516c;
    }
}
