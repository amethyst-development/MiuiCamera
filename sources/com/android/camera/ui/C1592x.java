package com.android.camera.ui;

/* JADX INFO: renamed from: com.android.camera.ui.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1592x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17099a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f17100c;
    public final int d;

    public C1592x(int i10, int i11) {
        this.f17099a = i10;
        this.b = i11;
        int i12 = (int) (((i11 - i10) / 1.0f) + 1.0f);
        this.f17100c = i12;
        this.d = (i12 - 1) / 2;
    }

    public final int a(Integer num) {
        int iIntValue = num.intValue();
        int i10 = this.b;
        int i11 = this.f17099a;
        if (iIntValue < i11 || iIntValue > i10) {
            iIntValue = (i10 + i11) / 2;
        }
        return (int) (((iIntValue - i11) / 1.0f) + 0.5f);
    }

    public final int b(int i10) {
        if (i10 < 0 || i10 >= this.f17100c) {
            return -1;
        }
        float f10 = (i10 * 1.0f) + this.f17099a;
        return (int) (((double) f10) + (f10 < 0.0f ? -0.5d : 0.5d));
    }
}
