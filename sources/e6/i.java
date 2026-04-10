package e6;

import A.C0644w3;
import android.hardware.camera2.CaptureResult;
import com.android.camera.log.LogC;
import d6.I;
import d6.K;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class i {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21620a;
        public int b;

        public final String toString() {
            return this.f21620a + ",,," + this.b;
        }
    }

    public static a[] a(CaptureResult captureResult) {
        a[] aVarArrB = b((byte[]) K.j(captureResult, I.f20852v0, 47806));
        LogC.v("MarshalQueryableASDScene", "parseNonSemanticScene -> " + Arrays.deepToString(aVarArrB), new Object[0]);
        return aVarArrB;
    }

    public static a[] b(byte[] bArr) {
        if (bArr == null || bArr.length < 8) {
            Locale locale = Locale.ENGLISH;
            LogC.v("MarshalQueryableASDScene", C0644w3.i("Expected size should be 8, but got: ", bArr == null ? 0 : bArr.length), new Object[0]);
            return null;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        ArrayList arrayList = new ArrayList();
        while (byteBufferOrder.hasRemaining()) {
            a aVar = new a();
            aVar.f21620a = byteBufferOrder.getInt();
            aVar.b = byteBufferOrder.getInt();
            arrayList.add(aVar);
        }
        a[] aVarArr = new a[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            aVarArr[i10] = (a) arrayList.get(i10);
        }
        return aVarArr;
    }
}
