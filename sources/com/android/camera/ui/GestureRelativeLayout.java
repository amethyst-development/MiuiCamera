package com.android.camera.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.android.camera.fragment.bottom.FragmentBottomPopupTips;

/* JADX INFO: loaded from: classes2.dex */
public class GestureRelativeLayout extends RelativeLayout implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public GestureDetector f16327a;
    public FragmentBottomPopupTips.c b;

    public GestureRelativeLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        FragmentBottomPopupTips.c cVar;
        if (this.f16327a == null || (cVar = this.b) == null || !FragmentBottomPopupTips.this.Td(cVar.f13774a)) {
            zOnTouchEvent = false;
        } else {
            zOnTouchEvent = this.f16327a.onTouchEvent(motionEvent);
            if (zOnTouchEvent) {
                FragmentBottomPopupTips.c cVar2 = this.b;
                if (!cVar2.f13774a.f27387o) {
                    FragmentBottomPopupTips fragmentBottomPopupTips = FragmentBottomPopupTips.this;
                    fragmentBottomPopupTips.Lg();
                    fragmentBottomPopupTips.q9();
                }
            }
            if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                ((H1.b) this.b.b).onFling(null, motionEvent, 0.0f, 0.0f);
            }
        }
        return super.dispatchTouchEvent(motionEvent) || zOnTouchEvent;
    }

    @Override // com.android.camera.ui.I
    public final void setGestureDetector(GestureDetector gestureDetector, InterfaceC1594z interfaceC1594z) {
        this.f16327a = gestureDetector;
        this.b = (FragmentBottomPopupTips.c) interfaceC1594z;
    }
}
