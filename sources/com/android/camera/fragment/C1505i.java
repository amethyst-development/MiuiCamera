package com.android.camera.fragment;

import V3.InterfaceC1065d0;
import V3.InterfaceC1076j;
import V3.InterfaceC1108z0;
import com.android.camera.R;
import com.android.camera.fragment.modeselector.menu.FragmentBottomMenuBase;
import com.android.camera.ui.w0;
import java.util.function.Function;

/* JADX INFO: renamed from: com.android.camera.fragment.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1505i implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14281a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1505i(Object obj, int i10) {
        this.f14281a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f14281a) {
            case 0:
                return ((BasePanelFragment) this.b).lambda$needsContainerShowAnimation$7((InterfaceC1065d0) obj);
            case 1:
                return Boolean.valueOf(((InterfaceC1108z0) obj).p9(w0.this.f17090l));
            default:
                FragmentBottomMenuBase fragmentBottomMenuBase = (FragmentBottomMenuBase) this.b;
                fragmentBottomMenuBase.getClass();
                return Integer.valueOf(((InterfaceC1076j) obj).getHeight() - fragmentBottomMenuBase.getResources().getDimensionPixelSize(R.dimen.dhw));
        }
    }
}
