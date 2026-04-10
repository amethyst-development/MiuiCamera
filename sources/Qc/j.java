package Qc;

import A3.C0668c;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.guide.FragmentSecondScreenNewBieGuide;
import com.xiaomi.milive.music.FragmentMusicPopup;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class j implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8065a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ j(BaseFragment baseFragment, int i10) {
        this.f8065a = i10;
        this.b = baseFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        BaseFragment baseFragment = this.b;
        switch (this.f8065a) {
            case 0:
                FragmentMusicPopup fragmentMusicPopup = (FragmentMusicPopup) baseFragment;
                if (fragmentMusicPopup.f19229j == null) {
                    fragmentMusicPopup.f19229j = VelocityTracker.obtain();
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                int action = motionEvent.getAction();
                if (action == 0) {
                    fragmentMusicPopup.f19229j.addMovement(motionEventObtain);
                    fragmentMusicPopup.f19232m = motionEvent.getRawY();
                    return true;
                }
                if (action == 1) {
                    fragmentMusicPopup.f19229j.addMovement(motionEventObtain);
                    fragmentMusicPopup.f19229j.computeCurrentVelocity(1000, ViewConfiguration.get(view.getContext()).getScaledMaximumFlingVelocity());
                    float f10 = -fragmentMusicPopup.f19229j.getYVelocity(motionEvent.getPointerId(0));
                    if (fragmentMusicPopup.f19230k < 1.0f) {
                        view.setTranslationY(0.0f);
                        return true;
                    }
                    if (!fragmentMusicPopup.f19233n || f10 == 0.0f) {
                        Rc.f.impl().ifPresent(new C0668c(25));
                    } else {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(fragmentMusicPopup.f19226g, "translationY", motionEvent.getRawY() - fragmentMusicPopup.f19232m, 0.0f);
                        objectAnimatorOfFloat.setDuration(100L);
                        objectAnimatorOfFloat.start();
                    }
                    fragmentMusicPopup.f19230k = 0.0f;
                    return true;
                }
                if (action != 2) {
                    fragmentMusicPopup.f19229j.addMovement(motionEventObtain);
                    return true;
                }
                fragmentMusicPopup.f19229j.addMovement(motionEventObtain);
                float rawY = motionEvent.getRawY();
                if (rawY <= fragmentMusicPopup.f19232m) {
                    fragmentMusicPopup.f19230k = 0.0f;
                    view.setTranslationY(0.0f);
                    return false;
                }
                float rawY2 = motionEvent.getRawY();
                float f11 = fragmentMusicPopup.f19232m;
                fragmentMusicPopup.f19230k = rawY2 - f11;
                float f12 = rawY - f11;
                view.setTranslationY(f12);
                fragmentMusicPopup.f19233n = fragmentMusicPopup.f19231l - f12 > 0.0f;
                fragmentMusicPopup.f19231l = f12;
                return true;
            default:
                if (motionEvent.getAction() == 0) {
                    ((FragmentSecondScreenNewBieGuide) baseFragment).onBackEvent(6);
                }
                return false;
        }
    }
}
