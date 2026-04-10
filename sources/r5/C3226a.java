package r5;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import androidx.annotation.DimenRes;
import com.android.camera.R;
import kotlin.jvm.internal.l;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: renamed from: r5.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3226a {
    public static final int a(Context context) {
        l.f(context, "context");
        Resources resources = context.getResources();
        return (resources.getDimensionPixelSize(R.dimen.ddh) + resources.getDimensionPixelSize(R.dimen.d65)) * 5;
    }

    public static final int b(int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15;
        Rect rectP = C3290b.p(i10);
        if (i11 == 0) {
            i13 = rectP.left;
        } else if (i11 != 1) {
            if (i11 == 2) {
                i14 = C3294f.f28101g;
                i15 = rectP.right;
            } else if (i11 != 3) {
                i13 = 0;
            } else {
                i14 = C3294f.f28100f;
                i15 = rectP.bottom;
            }
            i13 = i14 - i15;
        } else {
            i13 = rectP.top;
        }
        int i16 = i13 + i12;
        if (i16 < 0) {
            return 0;
        }
        return i16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static final int c(Context context, @DimenRes int i10) {
        l.f(context, "context");
        ?? r12 = 0;
        r12 = 0;
        if (!C3290b.U()) {
            return 0;
        }
        int dimensionPixelSize = C3290b.e() ? context.getResources().getDimensionPixelSize(i10) : 0;
        if (!C3290b.U()) {
            return 0;
        }
        boolean z4 = C3294f.f28108n;
        if (C3290b.e()) {
            r12 = z4;
        } else if (C3290b.c() && !z4) {
            r12 = 4;
        }
        return b(r12, 3, dimensionPixelSize);
    }

    public static final int d(int i10) {
        if (!C3290b.U()) {
            return 0;
        }
        boolean z4 = C3294f.f28108n;
        return b(C3290b.e() ? !z4 ? 1 : 0 : (C3290b.c() && z4) ? 4 : 0, 0, i10);
    }

    public static final int e(Context context, @DimenRes int i10) {
        l.f(context, "context");
        if (C3290b.U()) {
            return d(C3290b.e() ? context.getResources().getDimensionPixelSize(i10) : 0);
        }
        return 0;
    }

    public static final int f(Context context, boolean z4) {
        l.f(context, "context");
        if (z4) {
            return context.getResources().getDimensionPixelSize(C3290b.e() ? R.dimen.bow : R.dimen.bor);
        }
        return context.getResources().getDimensionPixelSize(R.dimen.bp4);
    }
}
