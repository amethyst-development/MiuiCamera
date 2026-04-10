package n6;

import android.util.Log;
import f8.C2347b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.l;
import l6.C2889b;
import l6.InterfaceC2890c;
import l6.InterfaceC2891d;

/* JADX INFO: renamed from: n6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3004g implements InterfaceC2890c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26674a;
    public final C2998a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2347b f26675c;

    public C3004g(int i10, C2998a c2998a, C2347b exifInterface) {
        l.f(exifInterface, "exifInterface");
        this.f26674a = i10;
        this.b = c2998a;
        this.f26675c = exifInterface;
    }

    @Override // l6.InterfaceC2890c
    public final boolean c(InterfaceC2891d coderData, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        InterfaceC2891d interfaceC2891d;
        l.f(coderData, "coderData");
        if (coderData.e() != null && coderData.a() > 0) {
            byteArrayOutputStream.write(coderData.e());
            return true;
        }
        C2889b c2889bC = coderData.c();
        if (c2889bC == null || (interfaceC2891d = c2889bC.f23832a) == null) {
            return false;
        }
        int iB = interfaceC2891d.b();
        int iA = interfaceC2891d.a();
        InterfaceC2890c interfaceC2890c = c2889bC.b;
        if (interfaceC2890c == null) {
            return false;
        }
        int iD = interfaceC2890c.d();
        C2998a c2998aF = interfaceC2890c.f();
        if (c2998aF != null) {
            c2998aF.b(byteArrayOutputStream, iD - iB, iA);
        }
        return interfaceC2890c.f() != null;
    }

    @Override // l6.InterfaceC2890c
    public final int d() {
        return this.f26674a;
    }

    @Override // l6.InterfaceC2890c
    public final byte[] e(InterfaceC2891d coderData) {
        l.f(coderData, "coderData");
        try {
            int iB = coderData.b();
            int iA = coderData.a();
            byte[] bArr = new byte[iA];
            this.b.a(new C3001d(this.f26674a - iB, bArr));
            return bArr;
        } catch (IOException e) {
            Log.e("MiCameraDecoderJpeg", "decodeWaterData Data error", e);
            return null;
        }
    }

    @Override // l6.InterfaceC2890c
    public final C2998a f() {
        return this.b;
    }
}
