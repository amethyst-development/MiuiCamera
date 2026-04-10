package b8;

import android.view.View;
import androidx.annotation.RestrictTo;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class e extends d {
    public final View b;

    public static final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            l.f(view, "view");
            e.this.a(EnumC1361a.f11459a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            l.f(view, "view");
            e.this.a(EnumC1361a.b);
        }
    }

    public e(View view) {
        l.f(view, "view");
        this.b = view;
        view.addOnAttachStateChangeListener(new a());
    }
}
