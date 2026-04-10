package miuix.appcompat.internal.app.widget;

import android.R;
import wh.C3607a;
import wh.C3608b;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25251a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g(Object obj, int i10) {
        this.f25251a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f25251a) {
            case 0:
                C3607a c3607a = ((ActionBarView) this.b).f25002C0;
                if (c3607a != null) {
                    c3607a.d.setTextSize(0, c3607a.a());
                }
                break;
            case 1:
                ((ob.m) this.b).f();
                break;
            default:
                C3608b c3608b = (C3608b) this.b;
                c3608b.b.setBackground(Zh.d.g(c3608b.f29956a, R.attr.actionBarItemBackground));
                break;
        }
    }
}
