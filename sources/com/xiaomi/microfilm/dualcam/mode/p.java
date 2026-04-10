package com.xiaomi.microfilm.dualcam.mode;

import P5.AbstractC0984a;
import V3.N0;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18761a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f18762c;

    public /* synthetic */ p(Object obj, boolean z4, int i10) {
        this.f18761a = i10;
        this.f18762c = obj;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f18761a) {
            case 0:
                ((DualVideoModuleBase) this.f18762c).lambda$cancelFocus$17(this.b, (AbstractC0984a) obj);
                break;
            default:
                ((N0) obj).onCustomWheelScroll((com.android.camera.data.data.c) this.f18762c, this.b);
                break;
        }
    }
}
