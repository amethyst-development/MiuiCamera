package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17834a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ h(MaterialDynamicColors materialDynamicColors, int i10) {
        this.f17834a = i10;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10 = this.f17834a;
        MaterialDynamicColors materialDynamicColors = this.b;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i10) {
            case 0:
                return materialDynamicColors.lambda$onPrimaryFixed$111(dynamicScheme);
            default:
                return materialDynamicColors.lambda$onPrimary$57(dynamicScheme);
        }
    }
}
