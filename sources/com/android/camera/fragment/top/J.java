package com.android.camera.fragment.top;

import V3.InterfaceC1064d;
import com.android.camera.shutterstyle.CustomShutterAdapter;

/* JADX INFO: loaded from: classes2.dex */
public final class J implements CustomShutterAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentTopMenu f14829a;

    public J(FragmentTopMenu fragmentTopMenu) {
        this.f14829a = fragmentTopMenu;
    }

    @Override // com.android.camera.shutterstyle.CustomShutterAdapter.a
    public final void C9(int i10, i4.b bVar, boolean z4) {
        this.f14829a.f14810t0.f(i10, z4, true);
        InterfaceC1064d.impl().ifPresent(new Uc.b(15));
    }
}
