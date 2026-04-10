package ve;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Size;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends C3508a {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Drawable f29397m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Drawable drawable) {
        super(0);
        kotlin.jvm.internal.l.f(drawable, "drawable");
        this.f29397m = drawable;
    }

    @Override // ve.C3508a
    public final void a(Pe.a aVar, String requestLayerGroup) {
        kotlin.jvm.internal.l.f(requestLayerGroup, "requestLayerGroup");
        if (h(requestLayerGroup)) {
            int i10 = this.f29379g;
            int i11 = this.f29380h;
            Drawable drawable = this.f29397m;
            drawable.setBounds(0, 0, i10, i11);
            drawable.draw((Canvas) aVar.f7934a);
        }
    }

    @Override // ve.C3508a
    public final Size f() {
        Drawable drawable = this.f29397m;
        return new Size(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }
}
