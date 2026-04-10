package I2;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class E implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f3655a;
    public final /* synthetic */ View b;

    public E(RecyclerView recyclerView, View view) {
        this.f3655a = recyclerView;
        this.b = view;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    @SuppressLint({"ClickableViewAccessibility"})
    public final void onGlobalLayout() {
        final RecyclerView recyclerView = this.f3655a;
        recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        int[] iArr = new int[2];
        recyclerView.getLocationOnScreen(iArr);
        final float f10 = iArr[1];
        final AtomicInteger atomicInteger = new AtomicInteger();
        final View view = this.b;
        recyclerView.setOnTouchListener(new View.OnTouchListener() { // from class: I2.D
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                if (motionEvent.getAction() == 2) {
                    int[] iArr2 = new int[2];
                    recyclerView.getLocationOnScreen(iArr2);
                    float f11 = iArr2[1];
                    float f12 = f10;
                    AtomicInteger atomicInteger2 = atomicInteger;
                    View view3 = view;
                    if (f11 <= f12) {
                        atomicInteger2.incrementAndGet();
                        if (atomicInteger2.get() > 1) {
                            view3.setVisibility(0);
                        } else {
                            view3.setVisibility(4);
                        }
                    } else {
                        atomicInteger2.set(0);
                        view3.setVisibility(4);
                    }
                }
                return false;
            }
        });
    }
}
