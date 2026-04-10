package miuix.appcompat.internal.view.menu.action;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import bi.l;
import java.util.HashMap;
import miuix.appcompat.internal.view.menu.action.a;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends miuix.appcompat.internal.view.menu.action.a {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public HashMap f25398V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public HashMap f25399W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f25400Y;

    public class a extends miuix.appcompat.internal.view.menu.b implements a.d {
        public a(Context context, miuix.appcompat.internal.view.menu.d dVar, View view, View view2) {
            super(context, dVar, view, view2);
            TypedValue typedValueJ = Zh.d.j(context, C3113a.c.overflowMenuMaxHeight);
            int dimensionPixelSize = (typedValueJ == null || typedValueJ.type != 5) ? 0 : typedValueJ.resourceId > 0 ? context.getResources().getDimensionPixelSize(typedValueJ.resourceId) : TypedValue.complexToDimensionPixelSize(typedValueJ.data, context.getResources().getDisplayMetrics());
            if (dimensionPixelSize > 0) {
                this.f25406h = dimensionPixelSize;
            }
            this.f25405g = e.this.f25382x;
        }

        @Override // miuix.appcompat.internal.view.menu.b, miuix.appcompat.internal.view.menu.action.a.d
        public final void e(boolean z4) {
            if (isShowing()) {
                Dh.e eVar = this.b;
                eVar.f28911u = new l(this, 1);
                eVar.dismiss();
            }
            View view = e.this.f25368i;
            if (view != null) {
                view.setSelected(false);
            }
        }

        @Override // miuix.appcompat.internal.view.menu.action.a.d
        public final void g(miuix.appcompat.internal.view.menu.d dVar) {
        }

        @Override // miuix.appcompat.internal.view.menu.b, android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            super.onDismiss();
            e eVar = e.this;
            eVar.f25293c.close();
            eVar.f25376q = null;
        }
    }

    @Override // miuix.appcompat.internal.view.menu.action.a
    public final a.d k() {
        if (!r()) {
            return super.k();
        }
        a aVar = new a(this.b, this.f25293c, this.f25368i, this.f25381w);
        aVar.f25407i = this.f25398V;
        aVar.f25408j = this.f25399W;
        aVar.f25409k = this.f25400Y;
        return aVar;
    }
}
