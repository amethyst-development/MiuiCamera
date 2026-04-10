package bc;

import android.view.View;
import bc.AbstractC1368a;
import io.reactivex.Observer;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class i extends AbstractC1368a<b, a> {
    public final View b;

    public static final class a extends AbstractC1368a.AbstractC0189a<b> implements View.OnClickListener {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final View f11491c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(View view, Observer<? super b> observer) {
            super(observer, null);
            l.f(view, "view");
            l.f(observer, "observer");
            this.f11491c = view;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View v2) {
            l.f(v2, "v");
            a(b.f11483a);
        }

        @Override // io.reactivex.android.MainThreadDisposable
        public final void onDispose() {
            this.f11491c.setOnClickListener(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(View view) {
        super(null);
        l.f(view, "view");
        this.b = view;
    }

    @Override // bc.AbstractC1368a
    public final AbstractC1368a.AbstractC0189a a(Observer observer, lf.l lVar) {
        l.f(observer, "observer");
        return new a(this.b, observer);
    }

    @Override // bc.AbstractC1368a
    public final void b(AbstractC1368a.AbstractC0189a abstractC0189a) {
        a listener = (a) abstractC0189a;
        l.f(listener, "listener");
        this.b.setOnClickListener(listener);
    }
}
