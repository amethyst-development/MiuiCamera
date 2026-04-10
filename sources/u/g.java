package u;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import m.C2938j;
import o.C3067c;
import r.C3203e;
import t.o;

/* JADX INFO: loaded from: classes.dex */
public final class g extends b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C3067c f28647v;

    public g(C2938j c2938j, e eVar) {
        super(c2938j, eVar);
        C3067c c3067c = new C3067c(c2938j, this, new o("__container", eVar.f28624a, false));
        this.f28647v = c3067c;
        c3067c.e(Collections.emptyList(), Collections.emptyList());
    }

    @Override // u.b, o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        super.a(rectF, matrix, z4);
        this.f28647v.a(rectF, this.f28603l, z4);
    }

    @Override // u.b
    public final void j(@NonNull Canvas canvas, Matrix matrix, int i10) {
        this.f28647v.c(canvas, matrix, i10);
    }

    @Override // u.b
    public final void n(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        this.f28647v.f(c3203e, i10, arrayList, c3203e2);
    }
}
