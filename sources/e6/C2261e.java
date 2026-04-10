package e6;

import A.C0542c0;
import com.xiaomi.onetrack.util.ab;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: e6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2261e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21611a;
    public a[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f21612c;

    /* JADX INFO: renamed from: e6.e$a */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f21613a;
        public int b;

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(this.f21613a);
            sb2.append(ab.b);
            return C0542c0.k(sb2, "]", this.b);
        }
    }

    public C2261e(byte[] bArr) {
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        int i10 = byteBufferOrder.getInt();
        this.f21611a = i10;
        if (i10 > 0) {
            this.b = new a[i10];
            for (int i11 = 0; i11 < this.f21611a; i11++) {
                a[] aVarArr = this.b;
                a aVar = new a();
                aVarArr[i11] = aVar;
                aVar.f21613a = byteBufferOrder.getInt();
                this.b[i11].b = byteBufferOrder.getInt();
            }
        }
    }

    public final int a() {
        int i10 = this.f21612c;
        if (i10 == 2) {
            a[] aVarArr = this.b;
            if (aVarArr == null) {
                return 0;
            }
            for (a aVar : aVarArr) {
                if (aVar.f21613a == 2) {
                    return aVar.b;
                }
            }
            return 0;
        }
        if (i10 != 1) {
            return b();
        }
        a[] aVarArr2 = this.b;
        if (aVarArr2 == null) {
            return 0;
        }
        for (a aVar2 : aVarArr2) {
            if (aVar2.f21613a == 1) {
                return aVar2.b;
            }
        }
        return 0;
    }

    public final int b() {
        a[] aVarArr = this.b;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                if (aVar.f21613a == 3) {
                    return aVar.b;
                }
            }
        }
        return 0;
    }

    public final String toString() {
        if (this.b == null) {
            return "null";
        }
        StringBuilder sb2 = new StringBuilder("{");
        for (a aVar : this.b) {
            sb2.append(aVar.toString());
        }
        sb2.append(ab.b);
        return C0542c0.k(sb2, "}", this.f21612c);
    }
}
