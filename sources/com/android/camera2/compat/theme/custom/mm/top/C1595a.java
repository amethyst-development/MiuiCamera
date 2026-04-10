package com.android.camera2.compat.theme.custom.mm.top;

import com.android.camera2.compat.theme.custom.mm.top.topbarview.bus.TopBarAdapter;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1595a implements z.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17374a;
    public final /* synthetic */ int b;

    public /* synthetic */ C1595a(int i10, int i11) {
        this.f17374a = i11;
        this.b = i10;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera2.compat.theme.custom.mm.top.BaseExtraTopBarAdapter.f(int, z.b):java.lang.Integer */
    @Override // z.e
    public final Object d(z.b bVar) {
        int i10 = this.f17374a;
        int i11 = this.b;
        switch (i10) {
            case 0:
                return BaseExtraTopBarAdapter.lambda$showJsonAnimation$1(i11, bVar);
            default:
                return TopBarAdapter.lambda$updateThemeColor$5(i11, bVar);
        }
    }
}
