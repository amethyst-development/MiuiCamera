package micamx.compat.ui.widget.bar;

import Zg.d;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f24207a;

    public a(c cVar, ImageView imageView, d dVar) {
        this.f24207a = cVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getAction()) : null;
        c cVar = this.f24207a;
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
