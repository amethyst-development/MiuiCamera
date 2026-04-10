package bb;

import L2.k;
import S3.g;
import android.graphics.Bitmap;
import android.util.Size;
import androidx.annotation.NonNull;
import gd.h;
import he.C2702a;
import java.util.Optional;

/* JADX INFO: renamed from: bb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public interface InterfaceC1367a extends S3.a {
    static Optional<InterfaceC1367a> impl() {
        return g.a.f8386a.d(InterfaceC1367a.class);
    }

    void P2(boolean z4);

    void jb(k kVar);

    void p3(@NonNull float[] fArr, @NonNull C2702a.b bVar, @NonNull Size size);

    void wa(Bitmap bitmap, float[] fArr, Size size, h hVar);
}
