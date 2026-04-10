package u8;

import A.C0535a3;
import Eg.F;
import af.InterfaceC1191h;
import java.io.Closeable;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: u8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3412a implements Closeable, F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1191h f28766a;

    public C3412a(InterfaceC1191h context) {
        l.f(context, "context");
        this.f28766a = context;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C0535a3.a(this.f28766a);
    }

    @Override // Eg.F
    public final InterfaceC1191h getCoroutineContext() {
        return this.f28766a;
    }
}
