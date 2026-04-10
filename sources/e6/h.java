package e6;

import A.B2;
import A.C0644w3;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements Serializable {
    public static final byte[] d = {104, 100, 114, 32};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21618a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f21619c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public h(byte[] bArr, int[] iArr) {
        this(iArr, bArr, false, null);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(16);
        int[] iArr = this.f21619c;
        if (iArr != null && iArr.length > 0) {
            sb2.append("[");
            for (int i10 = 0; i10 < iArr.length; i10++) {
                sb2.append(iArr[i10]);
                if (i10 != iArr.length - 1) {
                    sb2.append(ab.b);
                }
            }
            sb2.append("]");
        }
        return sb2.toString();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public h(int[] iArr, byte[] bArr, boolean z4, byte[] bArr2) {
        this.f21618a = 0;
        this.b = 0;
        this.f21619c = null;
        if (bArr == 0 || bArr.length < 1 || bArr[0] == 0) {
            Log.w("HdrEvValue", "invalid hdr checker value", new Object[0]);
            if (!z4) {
                this.f21619c = iArr;
                this.b = iArr != null ? iArr.length : 0;
                return;
            } else {
                int[] iArr2 = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -6, -12};
                this.f21619c = iArr2;
                this.b = iArr2.length;
                return;
            }
        }
        int i10 = 8;
        if (bArr.length > 8) {
            try {
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
                try {
                    byte[] bArr3 = new byte[4];
                    if (dataInputStream.read(bArr3) == 4) {
                        if (Arrays.equals(bArr3, d)) {
                            dataInputStream.close();
                            Log.d("HdrEvValue", "HdrEvValue is new version, type = " + bArr[4], new Object[0]);
                            if (bArr[4] == 1) {
                                this.f21618a = 1;
                            }
                        }
                    }
                    dataInputStream.close();
                } finally {
                }
            } catch (Exception e) {
                Log.d("HdrEvValue", "Exception parsing hdrCheckerValues type box.", e);
            }
            i10 = 0;
        } else {
            i10 = 0;
        }
        int i11 = bArr[i10];
        if (i11 < 0) {
            Log.e("HdrEvValue", C0644w3.i("invalid sequence num ", i11), new Object[0]);
        }
        int[] iArr3 = new int[i11];
        int i12 = 0;
        while (i12 < i11) {
            int i13 = i12 + 1;
            iArr3[i12] = bArr[(i13 * 4) + i10];
            StringBuilder sbG = Mf.f.g(i12, "HdrEvValue: originEv[", "]=");
            sbG.append(iArr3[i12]);
            Log.d("HdrEvValue", sbG.toString(), new Object[0]);
            i12 = i13;
        }
        if (bArr2 == null) {
            this.b = i11;
            this.f21619c = iArr3;
            return;
        }
        if (bArr2.length < i11) {
            StringBuilder sb2 = new StringBuilder("originEv: ");
            for (int i14 = 0; i14 < i11; i14++) {
                sb2.append(iArr3[i14]);
                sb2.append(" ");
            }
            sb2.append("\r\nexpandRule: ");
            while (i < bArr2.length) {
                sb2.append((int) bArr2[i]);
                sb2.append(" ");
                i++;
            }
            throw new IllegalArgumentException(sb2.toString());
        }
        int i15 = 0;
        for (int i16 = 0; i16 < i11; i16++) {
            i15 += bArr2[i16];
        }
        this.b = i15;
        this.f21619c = new int[i15];
        int i17 = 0;
        for (int i18 = 0; i18 < i11; i18++) {
            byte b = bArr2[i18];
            Log.d("HdrEvValue", B2.e(i18, b, "HdrEvValue: expandRules[", "]="), new Object[0]);
            int i19 = 0;
            while (i19 < b) {
                this.f21619c[i17] = iArr3[i18];
                i19++;
                i17++;
            }
        }
    }
}
