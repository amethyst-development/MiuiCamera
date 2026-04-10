package g5;

import S3.g;
import com.android.camera.module.E;
import com.android.camera.ui.DragLayout;

/* JADX INFO: renamed from: g5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC2632a extends S3.a {
    static void P3(String str, DragLayout.c cVar) {
        g.a.f8386a.d(InterfaceC2632a.class).ifPresent(new S0.g(4, str, cVar));
    }

    static void cg(String str, DragLayout.c cVar) {
        g.a.f8386a.d(InterfaceC2632a.class).ifPresent(new E(str, cVar));
    }

    void E2(String str, DragLayout.c cVar);

    void p5(String str, DragLayout.c cVar);
}
