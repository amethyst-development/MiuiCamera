package com.android.camera.module;

import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: com.android.camera.module.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1557u implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15692a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1557u(Object obj, int i10) {
        this.f15692a = i10;
        this.b = obj;
    }

    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f15692a) {
            case 0:
                return ((Camera2Module) this.b).lambda$generateDecoderParams$19();
            default:
                return new ba.d(((CameraMainViewModel) this.b).getApplication());
        }
    }
}
