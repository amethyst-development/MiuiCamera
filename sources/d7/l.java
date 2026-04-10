package d7;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements GestureDetector.OnDoubleTapListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f21504a;

    public l(j jVar) {
        this.f21504a = jVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027 A[Catch: ArrayIndexOutOfBoundsException -> 0x002c, TRY_LEAVE, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x002c, blocks: (B:3:0x0003, B:5:0x0015, B:8:0x001d, B:10:0x0023, B:11:0x0027), top: B:15:0x0003 }] */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        float fD;
        float x2;
        float y10;
        float f10;
        j jVar = this.f21504a;
        try {
            fD = jVar.d();
            x2 = motionEvent.getX();
            y10 = motionEvent.getY();
            f10 = jVar.d;
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        if (fD >= f10) {
            if (fD >= f10) {
                float f11 = jVar.e;
                if (fD < f11) {
                    jVar.e(f11, x2, y10, true);
                } else {
                    jVar.e(jVar.f21477c, x2, y10, true);
                }
            }
            return true;
        }
        jVar.e(f10, x2, y10, true);
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        RectF rectF;
        j jVar = this.f21504a;
        View.OnClickListener onClickListener = jVar.f21488p;
        if (onClickListener != null) {
            onClickListener.onClick(jVar.f21480h);
        }
        jVar.b();
        Matrix matrixC = jVar.c();
        if (jVar.f21480h.getDrawable() != null) {
            rectF = jVar.f21486n;
            rectF.set(0.0f, 0.0f, r1.getIntrinsicWidth(), r1.getIntrinsicHeight());
            matrixC.mapRect(rectF);
        } else {
            rectF = null;
        }
        float x2 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (rectF == null || !rectF.contains(x2, y10)) {
            return false;
        }
        rectF.width();
        rectF.height();
        return true;
    }
}
