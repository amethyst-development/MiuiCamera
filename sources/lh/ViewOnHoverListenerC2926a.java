package lh;

import android.view.MotionEvent;
import android.view.View;
import miuix.androidbasewidget.widget.AppCompatCheckedTextView;

/* JADX INFO: renamed from: lh.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class ViewOnHoverListenerC2926a implements View.OnHoverListener {
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        int i10 = AppCompatCheckedTextView.f24290a;
        if (motionEvent.getAction() == 9) {
            view.setHovered(true);
        } else if (motionEvent.getAction() == 10) {
            view.setHovered(false);
        }
        return false;
    }
}
