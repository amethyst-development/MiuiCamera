package com.android.camera2.compat.theme.custom.mm.adapter;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17262a;
    public final /* synthetic */ float b;

    public /* synthetic */ c(float f10, int i10) {
        this.f17262a = i10;
        this.b = f10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f17262a) {
            case 0:
                return HorizontalNonSATTypeZoomSliderDrawAdapter.lambda$initAngle$1(this.b, (Float) obj);
            default:
                return ((Float) obj).floatValue() == this.b;
        }
    }
}
