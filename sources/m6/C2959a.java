package m6;

import G1.l;
import com.camera.heif.Heif;
import com.camera.heif.HeifImage;
import com.camera.heif.HeifMetadata;
import com.camera.heif.meta.XmpHeifMetaData;
import f8.C2347b;
import h.C2661c;
import h.C2663e;
import h.InterfaceC2662d;
import h8.InterfaceC2690a;
import i.C2735l;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import k.f;
import k6.C2838a;
import l6.C2888a;
import l6.InterfaceC2890c;
import l6.InterfaceC2892e;
import l6.InterfaceC2893f;
import o6.C3096b;
import o6.C3097c;

/* JADX INFO: renamed from: m6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2959a implements InterfaceC2892e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2347b f24100a;
    public final Heif b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f24101c;
    public final C0337a d;

    /* JADX INFO: renamed from: m6.a$a, reason: collision with other inner class name */
    public static final class C0337a implements InterfaceC2893f {
        @Override // l6.InterfaceC2893f
        public final boolean a(C3096b liveShotProp, ByteArrayOutputStream byteArrayOutputStream) {
            kotlin.jvm.internal.l.f(liveShotProp, "liveShotProp");
            return false;
        }
    }

    public C2959a(C2347b exifInterface) {
        kotlin.jvm.internal.l.f(exifInterface, "exifInterface");
        this.f24100a = exifInterface;
        InterfaceC2690a interfaceC2690a = exifInterface.f22097i;
        kotlin.jvm.internal.l.d(interfaceC2690a, "null cannot be cast to non-null type com.camerainfra.xmp.plugins.heif.HeifEditImpl");
        Heif heif = ((C2960b) interfaceC2690a).f24102a;
        this.b = heif;
        kotlin.jvm.internal.l.c(heif);
        this.f24101c = new l(heif, exifInterface);
        this.d = new C0337a();
    }

    @Override // l6.InterfaceC2892e
    public final InterfaceC2890c a() {
        return this.f24101c;
    }

    @Override // l6.InterfaceC2892e
    public final void b(C2838a miPropXmp, ByteArrayOutputStream byteArrayOutputStream) throws IOException, C2661c {
        byte[] data;
        kotlin.jvm.internal.l.f(miPropXmp, "miPropXmp");
        C2735l c2735lA = null;
        Heif heif = this.b;
        HeifImage primaryImage = heif != null ? heif.getPrimaryImage() : null;
        if (primaryImage != null) {
            HeifMetadata xmp = primaryImage.getXMP();
            if (xmp != null && (data = xmp.getData()) != null) {
                c2735lA = C2663e.a(data);
            }
            InterfaceC2662d interfaceC2662dC = miPropXmp.c(c2735lA);
            f fVar = new f();
            fVar.e(64, true);
            fVar.e(16, true);
            byte[] bArrB = C2663e.b(interfaceC2662dC, fVar);
            HeifMetadata xmp2 = primaryImage.getXMP();
            if (xmp2 == null) {
                xmp2 = new XmpHeifMetaData();
                primaryImage.addMetadata(xmp2);
            }
            xmp2.setData(bArrB);
        }
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream(10);
        C3097c c3097c = miPropXmp.b;
        if (c3097c != null) {
            c3097c.e(byteArrayOutputStream2);
        }
        C3096b c3096b = miPropXmp.f23277a;
        if (c3096b != null) {
            c3096b.f(byteArrayOutputStream2);
        }
        C3096b c3096b2 = miPropXmp.f23277a;
        if (c3096b2 != null) {
            c3096b2.e();
        }
        byteArrayOutputStream.write(this.f24100a.P());
    }

    @Override // l6.InterfaceC2892e
    public final InterfaceC2893f c() {
        return this.d;
    }

    @Override // l6.InterfaceC2892e
    public final C2888a d() {
        byte[] data;
        C3097c c3097c;
        this.d.getClass();
        l lVar = this.f24101c;
        HeifMetadata xmp = ((Heif) lVar.b).getPrimaryImage().getXMP();
        if (xmp == null || (data = xmp.getData()) == null) {
            c3097c = null;
        } else {
            c3097c = new C3097c(lVar);
            c3097c.d(C2663e.a(data));
        }
        return new C2888a(null, c3097c);
    }

    @Override // l6.InterfaceC2892e
    public final void release() {
        Heif heif = this.b;
        if (heif != null) {
            heif.release();
        }
        InterfaceC2690a interfaceC2690a = this.f24100a.f22097i;
        if (interfaceC2690a != null) {
            interfaceC2690a.release();
        }
    }
}
