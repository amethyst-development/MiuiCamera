package com.android.camera.fragment.top;

import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.fragment.top.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1534v implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14944a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14945c;

    public /* synthetic */ C1534v(int i10, String str, int i11) {
        this.f14944a = i11;
        this.b = i10;
        this.f14945c = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        V3.B b = (V3.B) obj;
        switch (this.f14944a) {
            case 0:
                b.B1(this.b, this.f14945c);
                break;
            default:
                b.B1(this.b, this.f14945c);
                break;
        }
    }
}
