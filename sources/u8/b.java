package u8;

import Eg.D0;
import Eg.E0;
import Eg.F;
import Eg.X;
import Jg.p;
import Lg.c;
import af.InterfaceC1191h;
import android.util.Log;
import android.view.View;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f28767a = r8.b.view_scope;

    public static final class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f28768a;
        public final /* synthetic */ C3412a b;

        public a(View view, C3412a c3412a) {
            this.f28768a = view;
            this.b = c3412a;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            l.f(view, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            l.f(view, "view");
            View view2 = this.f28768a;
            view2.removeOnAttachStateChangeListener(this);
            view2.setTag(b.f28767a, null);
            this.b.close();
        }
    }

    public static final F a(View view) {
        int i10 = f28767a;
        Object tag = view.getTag(i10);
        if (tag != null) {
            if (tag instanceof F) {
                return (F) tag;
            }
            Log.e("ViewScope", "check why the value of KEY_VIEW_SCOPE is ".concat(tag.getClass().getName()));
        }
        D0 d0A = E0.a();
        c cVar = X.f2441a;
        C3412a c3412a = new C3412a(InterfaceC1191h.a.C0167a.d(d0A, p.f4119a.k()));
        view.setTag(i10, c3412a);
        view.addOnAttachStateChangeListener(new a(view, c3412a));
        return c3412a;
    }
}
