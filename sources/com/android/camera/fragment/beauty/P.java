package com.android.camera.fragment.beauty;

import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class P implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13658a;
    public final /* synthetic */ float b;

    public /* synthetic */ P(float f10, int i10) {
        this.f13658a = i10;
        this.b = f10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13658a) {
            case 0:
                ((V3.B) obj).Cc(this.b);
                break;
            default:
                ((W3.a) obj).b9(this.b);
                break;
        }
    }
}
