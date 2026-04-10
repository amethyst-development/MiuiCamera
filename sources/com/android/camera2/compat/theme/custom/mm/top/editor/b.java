package com.android.camera2.compat.theme.custom.mm.top.editor;

import V3.InterfaceC1072h;
import V3.Y;
import We.s;
import b0.C1327v;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import lf.l;
import ya.f;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17395a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f17395a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17395a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return FragmentTopEditor.initConfirmBar$lambda$19$lambda$18$lambda$16((FragmentTopEditor) obj2, (C1327v) obj);
            case 1:
                return BaseFragmentV2.registerBackStack$lambda$1((Y) obj2, (InterfaceC1072h) obj);
            default:
                f fVar = (f) obj2;
                fVar.f30349q = false;
                fVar.p((String) obj);
                return s.f9920a;
        }
    }
}
