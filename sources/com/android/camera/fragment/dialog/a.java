package com.android.camera.fragment.dialog;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14041a = -1;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f14042c;
    public final /* synthetic */ int d;
    public final /* synthetic */ CinematicNewbieDialogFragment e;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public a(CinematicNewbieDialogFragment cinematicNewbieDialogFragment, int i10) {
        this.e = cinematicNewbieDialogFragment;
        this.d = i10;
        this.f14042c = ViewConfiguration.get(cinematicNewbieDialogFragment.getContext()).getScaledPagingTouchSlop();
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i10;
        int action = motionEvent.getAction();
        CinematicNewbieDialogFragment cinematicNewbieDialogFragment = this.e;
        if (action != 0) {
            if (action == 1 && Math.abs(motionEvent.getX() - this.b) < this.f14042c && (i10 = this.f14041a) >= 0) {
                cinematicNewbieDialogFragment.f14005a.setCurrentItem(i10);
                this.f14041a = -1;
                return true;
            }
        } else {
            if (cinematicNewbieDialogFragment.f14005a == null || cinematicNewbieDialogFragment.f14006c == null) {
                return false;
            }
            float x2 = motionEvent.getX();
            this.b = x2;
            int currentItem = cinematicNewbieDialogFragment.f14005a.getCurrentItem();
            if (x2 <= this.d && currentItem > 0) {
                this.f14041a = currentItem - 1;
            } else if (x2 >= C3294f.f28101g - r4 && currentItem < cinematicNewbieDialogFragment.f14006c.getCount() - 1) {
                this.f14041a = currentItem + 1;
            }
        }
        motionEvent.setLocation((motionEvent.getX() * cinematicNewbieDialogFragment.f14005a.getWidth()) / cinematicNewbieDialogFragment.f14005a.getWidth(), motionEvent.getY());
        cinematicNewbieDialogFragment.f14005a.onTouchEvent(motionEvent);
        return true;
    }
}
