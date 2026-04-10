package L0;

import A.C0597n0;
import A3.C0737w0;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import f6.AbstractC2337b;
import java.util.Optional;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {
    @Nullable
    @JacocoForceIgnore
    public static Rect a(C0914f c0914f, F f10) {
        Q0.n nVarT = c0914f.t();
        AbstractC2337b abstractC2337bC = f10.c("exp");
        if (abstractC2337bC == null) {
            return null;
        }
        Rect rect = new Rect(0, 0, abstractC2337bC.d(), abstractC2337bC.a());
        Rect rect2 = nVarT.b;
        rect.offsetTo(rect2.left + 10, rect2.top + 10);
        rect.offset(24, 24);
        if (((Integer) Optional.ofNullable(u9.a.b()).map(new C0597n0(1)).map(new C0737w0(5)).orElse(0)).intValue() == 0) {
            Rect rect3 = nVarT.b;
            rect.offset(0, ((rect3.height() - ((rect.top - rect3.top) * 2)) - rect.height()) - C3294f.i());
        } else {
            Rect rect4 = nVarT.b;
            rect.offset((rect4.width() - ((rect.left - rect4.left) * 2)) - rect.width(), ((Integer) Optional.ofNullable(u9.a.b()).map(new C0597n0(1)).map(new C0737w0(5)).orElse(0)).intValue() == 180 ? C3294f.i() : 0);
        }
        return rect;
    }

    @Nullable
    public static Rect b(C0914f c0914f, F f10) {
        Q0.n nVarT = c0914f.t();
        AbstractC2337b abstractC2337bC = f10.c("exp");
        if (abstractC2337bC == null) {
            return null;
        }
        Rect rect = new Rect(0, 0, abstractC2337bC.d(), abstractC2337bC.a());
        Rect rect2 = nVarT.b;
        rect.offsetTo(rect2.left, rect2.top);
        rect.offset(10, 10);
        rect.offset(24, 24);
        return rect;
    }
}
