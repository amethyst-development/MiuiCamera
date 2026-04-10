package com.android.camera.fragment;

import V3.InterfaceC1065d0;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.fragment.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1508l implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14285a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1508l(Object obj, int i10) {
        this.f14285a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f14285a) {
            case 0:
                InterfaceC1065d0 interfaceC1065d0 = (InterfaceC1065d0) obj;
                BasePanelFragment basePanelFragment = BasePanelFragment.this;
                if (interfaceC1065d0.Wb(basePanelFragment.getContainerType(), basePanelFragment.getB())) {
                    basePanelFragment.loadRequest(interfaceC1065d0, null, 3);
                }
                break;
            default:
                ((Bg.p) this.b).invoke(obj);
                break;
        }
    }
}
