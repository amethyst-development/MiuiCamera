package com.android.camera.ui;

import android.view.MotionEvent;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class x0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17101a;
    public final /* synthetic */ MotionEvent b;

    public /* synthetic */ x0(MotionEvent motionEvent, int i10) {
        this.f17101a = i10;
        this.b = motionEvent;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f17101a) {
            case 0:
                return Boolean.valueOf(((V3.B) obj).C(this.b));
            default:
                MotionEvent motionEvent = this.b;
                return Integer.valueOf(((a4.d) obj).kh((int) motionEvent.getX(), (int) motionEvent.getY()));
        }
    }
}
