package com.android.camera2.compat.theme.custom.mm.cinemaster;

import V3.InterfaceC1098u0;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17271a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ a(int i10, ArrayList arrayList) {
        this.f17271a = i10;
        this.b = arrayList;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.extratopbar.ExtraTopBarLayout.d(java.util.ArrayList, com.android.camera2.compat.theme.custom.mm.top.extratopbar.IExtraTopBarLayout):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10 = this.f17271a;
        ArrayList arrayList = this.b;
        switch (i10) {
            case 0:
                ((InterfaceC1098u0) obj).d9(arrayList);
                break;
            default:
                ((IExtraTopBarLayout) obj).getViews(arrayList);
                break;
        }
    }
}
