package w4;

import Eg.V;
import Ib.f;
import Ib.g;
import P5.C0996g;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.android.camera.data.data.j;
import com.android.camera.fragment.beauty.C1497p;
import f0.d0;
import kotlin.jvm.internal.C2855c;
import kotlin.jvm.internal.l;
import v4.C3484b;

/* JADX INFO: renamed from: w4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3583b implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29827a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u4.a.a():void, v4.a.b(int, boolean, com.android.camera.fragment.beauty.p, long, int):void] */
    public /* synthetic */ C3583b(int i10) {
        this.f29827a = i10;
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f29827a) {
            case 0:
                return "key_beauty";
            default:
                return "key_body_slim";
        }
    }

    @Override // Ib.f
    public final void b(Object obj, g params) {
        switch (this.f29827a) {
            case 0:
                C3582a c3582a = (C3582a) obj;
                l.f(params, "params");
                d0 d0Var = (d0) Z.a.i().v(d0.class);
                l.c(d0Var);
                C0996g c0996g = d0Var.f21801g;
                Object objV = Z.a.i().v(d0.class);
                l.c(objV);
                boolean z4 = ((d0) objV).f21794b0;
                C1497p c1497p = c3582a.f29825a;
                if (z4 && j.A()) {
                    params.a(V.a(j.d()), "attr_ai_beauty_status");
                    params.a("on", "attr_ai_beauty");
                } else {
                    Object objV2 = Z.a.i().v(d0.class);
                    l.c(objV2);
                    if (((d0) objV2).f21794b0) {
                        params.a("off", "attr_ai_beauty");
                    }
                    boolean z7 = false;
                    if (c1497p != null && c1497p.d()) {
                        z7 = true;
                    }
                    if (z7 && TextUtils.equals(d0Var.A(), ExifInterface.GPS_MEASUREMENT_2D)) {
                        l.c(c1497p);
                        params.a(String.valueOf(c1497p.d), "attr_beauty_level");
                    }
                    params.a(V.c(z7), "attr_beauty");
                }
                if (c1497p != null && c0996g != null && c0996g.m() == 2) {
                    C2855c c2855cP = Ae.b.p(X.b.f9953k);
                    while (c2855cP.hasNext()) {
                        String str = (String) c2855cP.next();
                        l.c(str);
                        String str2 = (String) C3484b.f29088a.get(str);
                        if (str2 != null) {
                            params.a(V.l(c1497p.a(str)), str2);
                        }
                    }
                }
                params.a(String.valueOf(c3582a.b), "attr_count");
                params.a(String.valueOf(c3582a.f29826c), "attr_time_stamp");
                break;
            default:
                C1497p c1497p2 = (C1497p) obj;
                l.f(params, "params");
                C2855c c2855cP2 = Ae.b.p(X.b.f9954l);
                while (c2855cP2.hasNext()) {
                    String str3 = (String) c2855cP2.next();
                    l.c(str3);
                    String str4 = (String) C3484b.f29088a.get(str3);
                    if (str4 != null) {
                        params.a(V.l(c1497p2.a(str3)), str4);
                    }
                }
                break;
        }
    }

    @Override // Ib.f
    public final Class c() {
        switch (this.f29827a) {
            case 0:
                return C3582a.class;
            default:
                return C1497p.class;
        }
    }
}
