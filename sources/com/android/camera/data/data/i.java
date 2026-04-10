package com.android.camera.data.data;

import V3.InterfaceC1065d0;
import b0.C1297f0;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12819a;
    public final /* synthetic */ int b;

    public /* synthetic */ i(int i10, int i11) {
        this.f12819a = i11;
        this.b = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f12819a) {
            case 0:
                return Boolean.valueOf(((C1297f0) obj).checkValueValid(this.b, "8,120"));
            default:
                return Boolean.valueOf(((InterfaceC1065d0) obj).Wb(this.b, 179));
        }
    }
}
