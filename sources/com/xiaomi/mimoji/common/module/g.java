package com.xiaomi.mimoji.common.module;

import android.view.MotionEvent;
import java.util.function.Function;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19441a;
    public final /* synthetic */ MotionEvent b;

    public /* synthetic */ g(MotionEvent motionEvent, int i10) {
        this.f19441a = i10;
        this.b = motionEvent;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f19441a) {
            case 0:
                return MimojiVideoModule.lambda$addViewForGestureRecognize$9(this.b, (Yc.b) obj);
            default:
                ((a4.b) obj).D6(this.b);
                return Boolean.TRUE;
        }
    }
}
