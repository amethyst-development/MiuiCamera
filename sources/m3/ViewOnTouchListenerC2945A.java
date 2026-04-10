package m3;

import android.view.MotionEvent;
import android.view.View;
import com.android.camera.litegallery.RecyclerImage2ItemHolder;

/* JADX INFO: renamed from: m3.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnTouchListenerC2945A implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24018a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ViewOnTouchListenerC2945A(Object obj, int i10) {
        this.f24018a = i10;
        this.b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Object obj = this.b;
        switch (this.f24018a) {
            case 0:
                int i10 = RecyclerImage2ItemHolder.f15515j;
                if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                    return false;
                }
                ((RecyclerImage2ItemHolder) obj).f();
                return false;
            default:
                ((rh.h) obj).f28044h.onTouchEvent(motionEvent);
                return true;
        }
    }
}
