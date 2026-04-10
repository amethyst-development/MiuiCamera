package s0;

import android.annotation.SuppressLint;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import java.util.HashMap;
import u0.C3402a;
import u0.C3403b;
import v0.C3445a;
import v0.C3446b;
import w0.C3577a;
import x0.C3612a;
import y0.C3651a;
import y0.C3652b;
import z0.C3732a;

/* JADX INFO: renamed from: s0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3296h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f28117a = new HashMap();

    /* JADX INFO: renamed from: s0.h$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C3296h f28118a = new C3296h();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    @SuppressLint({"ClassSimpleName"})
    public final AbstractC3289a a(C3295g c3295g) {
        AbstractC3289a aVar;
        switch (c3295g.f28114g.ordinal()) {
            case 1:
            case 2:
                float f10 = c3295g.f28112c / c3295g.d;
                if (f10 > 2.6666667f) {
                    aVar = new C3732a();
                } else if (f10 >= 1.7777778f) {
                    aVar = new C3612a();
                } else if (f10 > 1.3333334f) {
                    aVar = new D0.c();
                } else if (f10 == 1.3333334f) {
                    aVar = new B0.a();
                } else {
                    if (f10 <= 1.0f) {
                        throw new IllegalArgumentException(c3295g.toString());
                    }
                    aVar = new C0.a();
                }
                break;
            case 3:
            case 6:
                aVar = new C3446b();
                break;
            case 4:
            case 5:
                aVar = new C3577a();
                break;
            case 7:
                aVar = new C3445a();
                break;
            case 8:
                aVar = new C3402a();
                break;
            case 9:
                aVar = new C3403b();
                break;
            case 10:
                aVar = new y0.c();
                break;
            case 11:
                aVar = new C3651a();
                break;
            case 12:
                aVar = new E0.a();
                break;
            case 13:
                aVar = new C3652b();
                break;
            default:
                throw new IllegalArgumentException(c3295g.toString());
        }
        Log.d("DisplayRectFactory", "create display : " + aVar.getClass().getSimpleName() + ", parameter : " + c3295g + ".", new Object[0]);
        return aVar;
    }
}
