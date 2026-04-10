package m6;

import A.M;
import android.util.Log;
import com.camera.heif.Heif;
import com.camera.heif.HeifImage;
import com.camera.heif.HeifMetadata;
import com.camera.heif.meta.ExifHeifMetaData;
import h8.InterfaceC2690a;
import java.io.ByteArrayInputStream;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.l;
import n6.C2998a;
import n6.C2999b;

/* JADX INFO: renamed from: m6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2960b implements InterfaceC2690a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Heif f24102a;
    public long b;

    static {
        Log.isLoggable("ExifHeifEditImpl", 3);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v2, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // h8.InterfaceC2690a
    public final void a(ByteArrayInputStream byteArrayInputStream) {
        C2998a c2998a = new C2998a(byteArrayInputStream);
        C c6 = new C();
        c2998a.a(new C2999b(c6));
        c((byte[]) c6.f23410a);
    }

    @Override // h8.InterfaceC2690a
    public final byte[] b() {
        HeifImage primaryImage;
        HeifMetadata exif;
        Heif heif = this.f24102a;
        if (heif == null || (primaryImage = heif.getPrimaryImage()) == null || (exif = primaryImage.getExif()) == null) {
            return null;
        }
        return exif.getData();
    }

    @Override // h8.InterfaceC2690a
    public final void c(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f24102a = new Heif(bArr);
        this.b = (System.currentTimeMillis() - jCurrentTimeMillis) + this.b;
    }

    @Override // h8.InterfaceC2690a
    public final byte[] d(byte[] bArr) {
        Heif heif;
        HeifImage primaryImage;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (bArr != null && (heif = this.f24102a) != null && (primaryImage = heif.getPrimaryImage()) != null) {
            HeifMetadata exif = primaryImage.getExif();
            if (exif == null) {
                exif = new ExifHeifMetaData();
                primaryImage.addMetadata(exif);
            }
            exif.setData(bArr);
            Heif heif2 = this.f24102a;
            bytes = heif2 != null ? heif2.toBytes() : null;
            this.b = (System.currentTimeMillis() - jCurrentTimeMillis) + this.b;
            StringBuilder sb2 = new StringBuilder("do save heif success = ");
            sb2.append(bytes != null);
            sb2.append("  duration = ");
            com.android.camera.log.Log.d("ExifHeifEditImpl", M.e(this.b, " ms", sb2), new Object[0]);
        }
        return bytes;
    }

    public final void e(String filePath) {
        l.f(filePath, "filePath");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f24102a = new Heif(filePath);
        this.b = (System.currentTimeMillis() - jCurrentTimeMillis) + this.b;
    }

    @Override // h8.InterfaceC2690a
    public final void release() {
        Heif heif = this.f24102a;
        if (heif != null) {
            heif.release();
        }
    }
}
