package O1;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import com.android.camera.fragment.bottom.action.FragmentBottomAction;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5943a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f5943a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.f5943a) {
            case 0:
                if (motionEvent.getAction() == 0) {
                    float x2 = motionEvent.getX();
                    int y10 = (int) motionEvent.getY();
                    if (!((Rect) this.b).contains((int) x2, y10)) {
                    }
                }
                break;
            default:
                FragmentBottomAction fragmentBottomAction = (FragmentBottomAction) this.b;
                ProgressBar progressBar = fragmentBottomAction.f13784W;
                if (progressBar != null && progressBar.getVisibility() == 0) {
                    if (motionEvent.getAction() == 0) {
                        fragmentBottomAction.recordTouchDownTime();
                    }
                    break;
                }
                break;
        }
        return false;
    }
}
