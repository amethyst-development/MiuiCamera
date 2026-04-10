package Kb;

import Eg.V;
import Ib.g;
import androidx.core.math.MathUtils;
import androidx.exifinterface.media.ExifInterface;
import c5.C1426a;
import com.android.camera.data.data.m;
import com.android.camera.data.data.v;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import defpackage.C0491;
import f0.C2292E;
import kotlin.jvm.internal.l;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends Ib.a {
    public static boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static int f4362c;
    public static int d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4363a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [u4.a.a():void] */
    public /* synthetic */ a(int i10) {
        this.f4363a = i10;
    }

    @Override // Ib.f
    public final String a() {
        switch (this.f4363a) {
            case 0:
                return "key_thermal_result";
            default:
                return "M_portrait_";
        }
    }

    @Override // Ib.a
    public final void d(g params) {
        int i10;
        int i11;
        int i12 = this.f4363a;
        l.f(params, "params");
        switch (i12) {
            case 0:
                if (b && (i10 = f4362c) != 0 && (i11 = d) != 0) {
                    int i13 = i11 / 1000;
                    params.a(Integer.valueOf(MathUtils.clamp(i13, 25, 53)), "attr_thermal_result_max");
                    params.a(Integer.valueOf(MathUtils.clamp((i13 - i10) / 1000, -28, 28)), "attr_thermal_result_differ");
                    break;
                }
                break;
            default:
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if ((c3593b.i0() || c3593b.S() || c3593b.e.Q0() == C0491.a.b) && !v.u()) {
                    params.a(v.i0(), "attr_bokeh_ratio");
                }
                if (((C2292E) Z.a.i().v(C2292E.class)).f21758g) {
                    params.a(V.c(v.E()), "attr_intelligent_bokeh");
                }
                if (Z.a.f().K() && v.b0()) {
                    params.a(v.c(), "attr_beauty_lens_id");
                } else if (v.D() && m.f()) {
                    String str = C1426a.f11683a;
                    String strE = v.e();
                    params.a(l.a(strE, IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE) ? "swirly_bokeh" : l.a(strE, ExifInterface.GPS_MEASUREMENT_2D) ? "soft_focus" : "none", "attr_beauty_lens_id");
                }
                if (v.d0()) {
                    params.a(v.e(), "attr_cv_lens");
                }
                params.a("photo", "attr_mode");
                break;
        }
    }
}
