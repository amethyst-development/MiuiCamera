package e6;

import A.W;
import androidx.annotation.NonNull;
import com.xiaomi.onetrack.util.ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21614a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Float[] f21615c;

    public static f b(byte[] bArr) {
        if (bArr == null || bArr.length <= 1) {
            return null;
        }
        f fVar = new f();
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        fVar.f21614a = byteBufferOrder.getInt();
        int i10 = byteBufferOrder.getInt();
        fVar.b = i10;
        if (i10 > 0) {
            fVar.f21615c = new Float[i10];
            for (int i11 = 0; i11 < fVar.b; i11++) {
                fVar.f21615c[i11] = Float.valueOf(byteBufferOrder.getFloat());
            }
        }
        return fVar;
    }

    public final boolean a() {
        return this.f21614a == 1;
    }

    @NonNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("{");
        sb2.append(this.f21614a);
        sb2.append(ab.b);
        sb2.append(this.b);
        sb2.append(ab.b);
        return W.h(sb2, Arrays.toString(this.f21615c), "}");
    }
}
