package com.android.camera.features.mode.capture;

import V3.InterfaceC1070g;
import V3.c1;
import com.android.camera.module.VideoModule;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class n implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13053a;
    public final /* synthetic */ String b;

    public /* synthetic */ n(String str, int i10) {
        this.f13053a = i10;
        this.b = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f13053a) {
            case 0:
                ((V3.B) obj).B1(248, this.b);
                break;
            case 1:
                ((InterfaceC1070g) obj).E5(this.b, "");
                break;
            case 2:
                VideoModule.lambda$alertExcludeScreenRecoder$14(this.b, (c1) obj);
                break;
            case 3:
                ((c1) obj).alertUpdateValue(1, 0, this.b);
                break;
            case 4:
                ((V3.B) obj).B1(173, this.b);
                break;
            default:
                ((V3.B) obj).O3(this.b);
                break;
        }
    }
}
