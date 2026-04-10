package micamx.compat.ui.widget.bar;

import Zg.d;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f24208a;

    public b(c cVar, TextView textView, d dVar) {
        this.f24208a = cVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        c cVar = this.f24208a;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            cVar.getClass();
            return false;
        }
        if ((numValueOf == null || numValueOf.intValue() != 1) && (numValueOf == null || numValueOf.intValue() != 3)) {
            return false;
        }
        cVar.getClass();
        return false;
    }
}
