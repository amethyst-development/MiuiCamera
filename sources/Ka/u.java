package Ka;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import java.util.concurrent.CountDownLatch;
import o5.InterfaceC3087c;

/* JADX INFO: loaded from: classes5.dex */
public final class u implements InterfaceC3087c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CountDownLatch f4358a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4359c;
    public Bitmap d;
    public byte[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4360f;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public u f4361a;
    }

    @Override // o5.InterfaceC3087c
    public final void a(Bitmap bitmap, int i10, int i11, int i12) {
        this.f4360f = false;
        this.b = i10;
        this.f4359c = i11;
        this.d = bitmap;
        this.f4358a.countDown();
    }

    @Override // o5.InterfaceC3087c
    public final void b(byte[] bArr, int i10, int i11, int i12, ColorSpace colorSpace) {
        this.f4360f = true;
        this.e = bArr;
        this.b = i10;
        this.f4359c = i11;
        this.f4358a.countDown();
    }
}
