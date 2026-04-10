package n6;

import android.util.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import f8.C2347b;
import f8.C2348c;
import h.C2661c;
import h.C2663e;
import h.InterfaceC2662d;
import i.C2735l;
import i8.i;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import k6.C2838a;
import kotlin.jvm.internal.l;
import l6.C2888a;
import l6.InterfaceC2890c;
import l6.InterfaceC2892e;
import l6.InterfaceC2893f;
import n6.C2998a;
import o6.C3096b;
import o6.C3097c;

/* JADX INFO: renamed from: n6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3002e implements InterfaceC2892e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2998a f26670a;
    public final C3003f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3004g f26671c;

    public C3002e(int i10, ByteArrayInputStream byteArrayInputStream, C2347b exifInterface) {
        l.f(exifInterface, "exifInterface");
        C2998a c2998a = new C2998a(byteArrayInputStream);
        this.f26670a = c2998a;
        this.b = new C3003f(i10, c2998a, exifInterface);
        this.f26671c = new C3004g(i10, c2998a, exifInterface);
    }

    @Override // l6.InterfaceC2892e
    public final InterfaceC2890c a() {
        return this.f26671c;
    }

    @Override // l6.InterfaceC2892e
    public final void b(C2838a miPropXmp, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        l.f(miPropXmp, "miPropXmp");
        C2998a.C0355a c0355aC = null;
        try {
            c0355aC = this.f26670a.c();
            InputStream inputStream = c0355aC.b;
            l.c(inputStream);
            e(miPropXmp, inputStream, byteArrayOutputStream);
            FileDescriptor fileDescriptor = c0355aC.f26665c;
            if (fileDescriptor != null) {
                C2348c.a(fileDescriptor);
            }
        } catch (Throwable th2) {
            if (c0355aC != null) {
                if (c0355aC.f26664a) {
                    C2348c.b(c0355aC.b);
                }
                FileDescriptor fileDescriptor2 = c0355aC.f26665c;
                if (fileDescriptor2 != null) {
                    C2348c.a(fileDescriptor2);
                }
            }
            throw th2;
        }
    }

    @Override // l6.InterfaceC2892e
    public final InterfaceC2893f c() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    @Override // l6.InterfaceC2892e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2888a d() {
        C3096b c3096b;
        C2735l c2735lX;
        C3003f c3003f = this.b;
        C2347b c2347b = c3003f.f26673c;
        C3097c c3097c = null;
        if (l.a(c2347b.e("motionPhoto"), IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            C2735l c2735lX2 = c2347b.x();
            if (c2735lX2 != null) {
                try {
                    c3096b = new C3096b();
                    c3096b.e = false;
                    c3096b.f27148f = "empty";
                    c3096b.f27149g = true;
                    c3096b.f27150h = null;
                    c3096b.f27151i = null;
                    c3096b.f27146a = c3003f;
                    c3096b.d(c2735lX2);
                } catch (C2661c e) {
                    Log.e("LiveShopDecoderJpeg", "decoder error ", e);
                    c3096b = null;
                }
            }
            C3004g c3004g = this.f26671c;
            c2735lX = c3004g.f26675c.x();
            if (c2735lX != null) {
                c3097c = new C3097c(c3004g);
                c3097c.d(c2735lX);
            }
            return new C2888a(c3096b, c3097c);
        }
        Log.e("LiveShopDecoderJpeg", "decoder error Exif EXIF_TAG_MOTION_PHOTO_VALUE ERROR");
        c3096b = null;
        C3004g c3004g2 = this.f26671c;
        c2735lX = c3004g2.f26675c.x();
        if (c2735lX != null) {
        }
        return new C2888a(c3096b, c3097c);
    }

    public final void e(C2838a c2838a, InputStream inputStream, ByteArrayOutputStream byteArrayOutputStream) throws Throwable {
        C2347b c2347b = c2838a.d;
        c2347b.f22099k = 0;
        C2735l c2735lX = c2347b.x();
        if (c2838a.f23277a.e) {
            c2347b.R("motionPhoto", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        }
        InterfaceC2662d interfaceC2662dC = c2838a.c(c2735lX);
        i iVar = c2347b.f22096h;
        try {
            k.f fVar = new k.f();
            fVar.e(64, true);
            fVar.e(16, true);
            byte[] bArrB = C2663e.b(interfaceC2662dC, fVar);
            if (bArrB.length <= 65502) {
                c2347b.f22094f[0].put("Xmp", new C2347b.d(0L, bArrB, 1, bArrB.length));
                ((i8.b) iVar.f22714a.get(i8.l.class)).h(bArrB);
                c2347b.f22113y = true;
            }
        } catch (C2661c e) {
            Log.d("ExifInterface", "Serialize xmp failed: " + e);
        }
        c2347b.Q(inputStream, byteArrayOutputStream);
        C3097c c3097c = c2838a.b;
        if (c3097c != null) {
            c3097c.e(byteArrayOutputStream);
        }
        C3096b c3096b = c2838a.f23277a;
        if (c3096b != null) {
            c3096b.f(byteArrayOutputStream);
        }
        C3096b c3096b2 = c2838a.f23277a;
        if (c3096b2 != null) {
            c3096b2.e();
        }
    }

    @Override // l6.InterfaceC2892e
    public final void release() throws IOException {
        this.f26670a.f26663a.close();
    }
}
