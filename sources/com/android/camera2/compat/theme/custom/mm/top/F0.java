package com.android.camera2.compat.theme.custom.mm.top;

import android.view.View;
import b0.C1327v;
import com.android.camera2.compat.theme.custom.mm.top.editor.FragmentTopEditor;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F0 implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17325a;
    public final /* synthetic */ Object b;

    public /* synthetic */ F0(Object obj, int i10) {
        this.f17325a = i10;
        this.b = obj;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        int i10 = this.f17325a;
        Object obj2 = this.b;
        switch (i10) {
            case 0:
                return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$467$lambda$465((View) obj2, (V3.e1) obj);
            case 1:
                return TopConfigItemUtil.showTopMenuExtra$lambda$34$lambda$32((View) obj2, (V3.j1) obj);
            default:
                return FragmentTopEditor.initConfirmBar$lambda$19$lambda$9$lambda$5((FragmentTopEditor) obj2, (C1327v) obj);
        }
    }
}
