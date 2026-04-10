package i8;

import android.util.Log;
import f8.C2347b;
import java.io.IOException;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    public int a() {
        return Utf8.REPLACEMENT_CODE_POINT - c().length;
    }

    public abstract byte[] b();

    public abstract byte[] c();

    public abstract byte d();

    public abstract String e();

    public boolean f() {
        if (d() < -31) {
            Log.d(e(), "MARKER is an invalid data");
            return false;
        }
        byte[] bArrC = c();
        if (bArrC == null || bArrC.length == 0) {
            Log.d(e(), "identifier is an invalid data");
            return false;
        }
        byte[] bArrB = b();
        if (bArrB != null && bArrB.length != 0) {
            return true;
        }
        Log.d(e(), "content is an invalid data");
        return false;
    }

    public void g(byte[] bArr) {
        h(Arrays.copyOfRange(bArr, c().length, bArr.length));
    }

    public abstract void h(byte[] bArr);

    public void i(C2347b.c cVar) throws IOException {
        byte[] bArrC = c();
        byte[] bArrB = b();
        short length = (short) (2 + bArrC.length + bArrB.length);
        cVar.c(d());
        cVar.c(length);
        cVar.write(bArrC);
        cVar.write(bArrB);
    }
}
