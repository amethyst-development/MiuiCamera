package com.android.camera.module;

import P5.AbstractC0984a;
import V3.InterfaceC1087o0;
import V3.S0;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.module.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1544g implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15652a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1544g(Object obj, int i10) {
        this.f15652a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f15652a) {
            case 0:
                ((BaseModule) this.b).lambda$setFrameAvailable$0((InterfaceC1087o0) obj);
                break;
            case 1:
                ((BaseModule) this.b).lambda$updateFocusDistance$31((AbstractC0984a) obj);
                break;
            default:
                ((S0) obj).t3(VideoModule.this.mModuleIndex, 0, false);
                break;
        }
    }
}
