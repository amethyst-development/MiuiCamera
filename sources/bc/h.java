package bc;

import android.view.KeyEvent;
import android.widget.TextView;
import bc.AbstractC1368a;
import io.reactivex.Observer;
import lf.l;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends AbstractC1368a<g, a> {
    public final TextView b;

    public static final class a extends AbstractC1368a.AbstractC0189a<g> implements TextView.OnEditorActionListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final TextView f11490c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TextView view, Observer<? super g> observer, l<? super g, Boolean> lVar) {
            super(observer, lVar);
            kotlin.jvm.internal.l.f(view, "view");
            kotlin.jvm.internal.l.f(observer, "observer");
            this.f11490c = view;
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void onDispose() {
            this.f11490c.setOnEditorActionListener(null);
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public final boolean onEditorAction(TextView textView, int i10, KeyEvent keyEvent) {
            kotlin.jvm.internal.l.f(textView, "textView");
            return a(new g(textView, i10, keyEvent));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(TextView view, l<? super g, Boolean> handled) {
        super(handled);
        kotlin.jvm.internal.l.f(view, "view");
        kotlin.jvm.internal.l.f(handled, "handled");
        this.b = view;
    }

    @Override // bc.AbstractC1368a
    public final AbstractC1368a.AbstractC0189a a(Observer observer, l lVar) {
        kotlin.jvm.internal.l.f(observer, "observer");
        return new a(this.b, observer, lVar);
    }

    @Override // bc.AbstractC1368a
    public final void b(AbstractC1368a.AbstractC0189a abstractC0189a) {
        a listener = (a) abstractC0189a;
        kotlin.jvm.internal.l.f(listener, "listener");
        this.b.setOnEditorActionListener(listener);
    }
}
