package v3;

import android.util.Size;
import com.android.camera.log.Log;
import j6.C2796a;
import java.util.Locale;
import v3.C3470n;
import w7.C3593b;

/* JADX INFO: renamed from: v3.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3473q extends C3470n {
    @Override // v3.C3470n
    public final void g() {
        if (this.f28984G.f29016k != null) {
            l();
        } else {
            m();
        }
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.B1()) {
            C3470n.a aVar = this.f28984G;
            u(aVar.b || aVar.f29009a != 0);
        }
    }

    @Override // v3.C3470n
    public final void o() {
        if (this.f28984G.f29010c) {
            this.f28979B = f((Size) this.f28985H.get(C3470n.b.f29030a), this.f28984G.f29016k != null, this.f28981D);
            Locale locale = Locale.ENGLISH;
            String str = C2796a.c(this.f28981D) ? "HEIC" : "JPEG";
            Log.d("LoadStreamSizeMiVi", "updateSize: algoUp output size (" + str + "): " + this.f28979B, new Object[0]);
        }
    }
}
