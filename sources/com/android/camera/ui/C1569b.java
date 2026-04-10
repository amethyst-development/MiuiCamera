package com.android.camera.ui;

import com.android.camera.ui.ZoomViewMM;
import com.android.camera2.compat.theme.custom.mm.top.extratopbar.StartExtraTopBarSecondPartLayout;
import java.util.ArrayList;
import java.util.function.Consumer;

/* JADX INFO: renamed from: com.android.camera.ui.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1569b implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16831a;
    public final /* synthetic */ ArrayList b;

    public /* synthetic */ C1569b(int i10, ArrayList arrayList) {
        this.f16831a = i10;
        this.b = arrayList;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.extratopbar.StartExtraTopBarSecondPartLayout.b(java.util.ArrayList, r2.g):void */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f16831a) {
            case 0:
                this.b.add((ZoomViewMM.c) obj);
                break;
            default:
                StartExtraTopBarSecondPartLayout.lambda$updateData$0(this.b, (r2.g) obj);
                break;
        }
    }
}
