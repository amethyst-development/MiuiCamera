package xa;

import A.C0542c0;
import A.C0594m2;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: xa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3629a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f30014a;

    /* JADX INFO: renamed from: xa.a$a, reason: collision with other inner class name */
    public static final class C0446a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BarcodeScanner f30015a;

        public C0446a() {
            BarcodeScanner client = BarcodeScanning.getClient(new BarcodeScannerOptions.Builder().setBarcodeFormats(256, new int[0]).build());
            l.e(client, "let(...)");
            this.f30015a = client;
        }
    }

    /* JADX INFO: renamed from: xa.a$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ByteBuffer f30016a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f30017c;
        public final int d;

        public b(ByteBuffer byteBuffer, int i10, int i11, int i12) {
            this.f30016a = byteBuffer;
            this.b = i10;
            this.f30017c = i11;
            this.d = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f30016a.equals(bVar.f30016a) && this.b == bVar.b && this.f30017c == bVar.f30017c && this.d == bVar.d;
        }

        public final int hashCode() {
            return Integer.hashCode(17) + C0594m2.a(this.d, C0594m2.a(this.f30017c, C0594m2.a(this.b, this.f30016a.hashCode() * 31, 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ScanFrame(imgBuf=");
            sb2.append(this.f30016a);
            sb2.append(", width=");
            sb2.append(this.b);
            sb2.append(", height=");
            sb2.append(this.f30017c);
            sb2.append(", deviceOrientation=");
            return C0542c0.k(sb2, ", imgFormat=17)", this.d);
        }
    }
}
