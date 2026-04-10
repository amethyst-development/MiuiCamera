package e6;

import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.util.ab;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21646a;
    public int[] b;

    public static t a(byte[] bArr, String str, int[] iArr) {
        int[] iArr2;
        int length;
        if (str != null && str.length() > 0) {
            Log.d("SuperNightEvValue", "parseSuperNightEvValue: debugEv = ".concat(str), new Object[0]);
            String[] strArrSplit = str.split(ab.b);
            length = strArrSplit.length;
            iArr2 = new int[length];
            for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                try {
                    iArr2[i10] = Integer.parseInt(strArrSplit[i10]);
                } catch (NumberFormatException e) {
                    Log.w("SuperNightEvValue", e);
                }
            }
        } else if (bArr == 0 || bArr.length <= 0) {
            iArr2 = null;
            length = 0;
        } else {
            length = bArr[0];
            iArr2 = new int[length];
            for (int i11 = 1; i11 < length + 1; i11++) {
                iArr2[i11 - 1] = bArr[i11 * 4];
            }
        }
        if (length == 0) {
            Log.d("SuperNightEvValue", "use default EV values", new Object[0]);
            length = iArr.length;
        } else {
            iArr = iArr2;
        }
        t tVar = new t();
        tVar.f21646a = length;
        tVar.b = iArr;
        return tVar;
    }

    @JacocoForceIgnore
    public final String toString() {
        return "SuperNightEvValue{mSequenceNum=" + this.f21646a + ", mValue=" + Arrays.toString(this.b) + '}';
    }
}
