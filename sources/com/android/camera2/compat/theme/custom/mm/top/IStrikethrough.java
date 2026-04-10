package com.android.camera2.compat.theme.custom.mm.top;

import android.graphics.Canvas;
import android.graphics.ColorFilter;

/* JADX INFO: loaded from: classes2.dex */
public interface IStrikethrough {

    public interface IStrikethroughCallable {
        void onShowEnd();
    }

    default void drawStrikethrough(Canvas canvas, ColorFilter colorFilter) {
    }

    default void init() {
    }

    default void reset() {
    }

    void showStrikethrough(IStrikethroughCallable iStrikethroughCallable, int i10);
}
