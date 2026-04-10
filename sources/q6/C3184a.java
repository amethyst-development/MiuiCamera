package q6;

import androidx.annotation.NonNull;
import kotlin.jvm.internal.l;
import l6.C2889b;
import l6.InterfaceC2891d;

/* JADX INFO: renamed from: q6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3184a implements InterfaceC2891d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27624a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f27625c;
    public byte[] d;
    public C2889b e;

    public C3184a(String dataType) {
        l.f(dataType, "dataType");
        this.f27624a = dataType;
    }

    @Override // l6.InterfaceC2891d
    public final int a() {
        return this.b;
    }

    @Override // l6.InterfaceC2891d
    public final int b() {
        return this.f27625c;
    }

    @Override // l6.InterfaceC2891d
    public final C2889b c() {
        return this.e;
    }

    @Override // l6.InterfaceC2891d
    public final String d() {
        return this.f27624a;
    }

    @Override // l6.InterfaceC2891d
    public final byte[] e() {
        return this.d;
    }

    public final C3184a f() {
        C3184a c3184a = new C3184a(this.f27624a);
        c3184a.b = this.b;
        c3184a.f27625c = this.f27625c;
        return c3184a;
    }

    @NonNull
    public final void g(byte[] bArr) {
        this.b = bArr != null ? bArr.length : 0;
        this.d = bArr;
    }
}
