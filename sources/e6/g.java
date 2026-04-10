package e6;

import A.C0542c0;
import A.C0644w3;
import android.hardware.camera2.CameraCharacteristics;
import com.android.camera.log.Log;
import d6.C2215h;
import d6.K;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f21616a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21617c;
    public final int d;
    public final int e;

    public g(float f10, int i10, float f11, int i11, int i12) {
        this.f21616a = f10;
        this.b = f11;
        this.f21617c = i10;
        this.d = i11;
        this.e = i12;
    }

    public static g[] a(CameraCharacteristics cameraCharacteristics) {
        g[] gVarArr;
        byte[] bArr = (byte[]) K.g(cameraCharacteristics, C2215h.f21031f2, 47806);
        if (bArr == null || bArr.length < 24) {
            Locale locale = Locale.ENGLISH;
            Log.d("FakeSatStreamConfiguration", C0644w3.i("Expected size should be 24, but got: ", bArr == null ? 0 : bArr.length), new Object[0]);
            gVarArr = null;
        } else {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
            ArrayList arrayList = new ArrayList();
            while (byteBufferOrder.hasRemaining()) {
                float f10 = byteBufferOrder.getFloat();
                float f11 = byteBufferOrder.getFloat();
                int i10 = byteBufferOrder.getInt();
                int i11 = byteBufferOrder.getInt();
                int i12 = byteBufferOrder.getInt();
                byteBufferOrder.getInt();
                arrayList.add(new g(f10, i10, f11, i11, i12));
            }
            gVarArr = new g[arrayList.size()];
            for (int i13 = 0; i13 < arrayList.size(); i13++) {
                gVarArr[i13] = (g) arrayList.get(i13);
            }
        }
        Log.d("FakeSatStreamConfiguration", "parse -> " + Arrays.deepToString(gVarArr), new Object[0]);
        return gVarArr;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FakeSatStreamConfiguration(zoomStart: ");
        sb2.append(this.f21616a);
        sb2.append(", zoomStart: ");
        sb2.append(this.b);
        sb2.append(", type: ");
        sb2.append(this.f21617c);
        sb2.append(", width: ");
        sb2.append(this.d);
        sb2.append(", height = ");
        return C0542c0.k(sb2, ")", this.e);
    }
}
