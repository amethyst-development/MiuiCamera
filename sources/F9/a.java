package F9;

import I9.c;
import K4.t;
import P8.y;
import P9.B;
import Wb.f;
import com.android.camera.data.data.h;
import com.android.camera.data.data.o;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import za.C3767a;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2831a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [F9.b.<clinit>():void, K4.u.<clinit>():void, z9.a.<clinit>():void] */
    public /* synthetic */ a(int i10) {
        this.f2831a = i10;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f2831a) {
            case 0:
                y moshi = b.f2832a;
                l.e(moshi, "moshi");
                return new G9.b(moshi);
            case 1:
                return new c();
            case 2:
                return Integer.valueOf(h.S());
            case 3:
                return Boolean.valueOf(o.S());
            case 4:
                return Z.a.f().t(C3767a.class).map(new t(new Bg.o(2), 0)).orElse(Boolean.FALSE);
            default:
                return Boolean.valueOf(f.c(B.g(-1898253120, "\uf4a3\uf4a1\uf4ad\uf4a5\uf4b2\uf4a1\uf4ee\uf4b3\uf4ab\uf4b9\uf4a3\uf4af\uf4ae\uf4a6\uf4a9\uf4a7\uf4ee\uf4a4\uf4a5\uf4a2\uf4b5\uf4a7"), false));
        }
    }
}
