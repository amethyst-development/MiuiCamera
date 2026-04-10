package com.android.camera.ui;

import android.view.MotionEvent;
import miuix.springback.view.SpringBackLayout;

/* JADX INFO: loaded from: classes2.dex */
public class NestedSpringBackLayout extends SpringBackLayout {
    @Override // miuix.springback.view.SpringBackLayout, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (getScrollX() == 0 || motionEvent.getAction() != 0) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }
}
