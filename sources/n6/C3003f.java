package n6;

import f8.C2347b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.l;
import l6.InterfaceC2893f;
import o6.C3096b;

/* JADX INFO: renamed from: n6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3003f implements InterfaceC2893f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26672a;
    public final C2998a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2347b f26673c;

    public C3003f(int i10, C2998a c2998a, C2347b exifInterface) {
        l.f(exifInterface, "exifInterface");
        this.f26672a = i10;
        this.b = c2998a;
        this.f26673c = exifInterface;
    }

    @Override // l6.InterfaceC2893f
    public final boolean a(C3096b liveShotProp, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        l.f(liveShotProp, "liveShotProp");
        int i10 = liveShotProp.f27147c;
        this.b.b(byteArrayOutputStream, this.f26672a - i10, i10);
        return true;
    }
}
