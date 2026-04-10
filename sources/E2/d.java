package E2;

import V3.InterfaceC1105y;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.clone.FragmentCloneProcess;
import com.android.camera.fragment.videoprompter.FragmentVideoPrompter;
import s0.C3299k;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2109a;
    public final /* synthetic */ BaseFragment b;

    public /* synthetic */ d(BaseFragment baseFragment, int i10) {
        this.f2109a = i10;
        this.b = baseFragment;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        float height;
        float x2;
        InterfaceC1105y interfaceC1105yA;
        float height2;
        float y10;
        BaseFragment baseFragment = this.b;
        switch (this.f2109a) {
            case 0:
                FragmentVideoPrompter fragmentVideoPrompter = (FragmentVideoPrompter) baseFragment;
                if (fragmentVideoPrompter.f15001d0 != null) {
                    return true;
                }
                int action = motionEvent.getAction();
                PointF pointF = fragmentVideoPrompter.f14999c;
                if (action == 0) {
                    pointF.set(motionEvent.getRawX(), motionEvent.getRawY());
                    fragmentVideoPrompter.f14998b0 = false;
                } else if (action != 1) {
                    if ((action == 2 || action == 7) && (Math.abs(motionEvent.getRawX() - pointF.x) > 2.0f || Math.abs(motionEvent.getRawY() - pointF.y) > 2.0f)) {
                        fragmentVideoPrompter.f14998b0 = true;
                    }
                } else if (!fragmentVideoPrompter.f14998b0 && fragmentVideoPrompter.f15026y) {
                    fragmentVideoPrompter.wf(false);
                }
                return false;
            default:
                FragmentCloneProcess fragmentCloneProcess = (FragmentCloneProcess) baseFragment;
                fragmentCloneProcess.getClass();
                int i10 = C3299k.f28124a;
                int rotation = view.getDisplay().getRotation();
                if (rotation != 1) {
                    if (rotation != 2) {
                        if (rotation == 3) {
                            height = motionEvent.getY();
                            height2 = view.getWidth();
                            y10 = motionEvent.getX();
                        }
                        if (motionEvent.getActionMasked() == 1 && (interfaceC1105yA = InterfaceC1105y.a()) != null) {
                            interfaceC1105yA.onTouchUp(motionEvent.getX(), motionEvent.getY());
                        }
                        return fragmentCloneProcess.f13889l0.onTouchEvent(motionEvent);
                    }
                    height = view.getWidth() - motionEvent.getX();
                    height2 = view.getHeight();
                    y10 = motionEvent.getY();
                    x2 = height2 - y10;
                } else {
                    height = view.getHeight() - motionEvent.getY();
                    x2 = motionEvent.getX();
                }
                motionEvent = MotionEvent.obtain(motionEvent);
                motionEvent.setLocation(height, x2);
                if (motionEvent.getActionMasked() == 1) {
                    interfaceC1105yA.onTouchUp(motionEvent.getX(), motionEvent.getY());
                }
                return fragmentCloneProcess.f13889l0.onTouchEvent(motionEvent);
        }
    }
}
