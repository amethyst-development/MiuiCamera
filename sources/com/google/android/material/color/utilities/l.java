package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17838a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ l(MaterialDynamicColors materialDynamicColors, int i10) {
        this.f17838a = i10;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10 = this.f17838a;
        MaterialDynamicColors materialDynamicColors = this.b;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i10) {
            case 0:
                return materialDynamicColors.lambda$onTertiaryFixedVariant$144(dynamicScheme);
            case 1:
                return materialDynamicColors.lambda$primaryContainer$60(dynamicScheme);
            case 2:
                return materialDynamicColors.lambda$secondaryFixedDim$122(dynamicScheme);
            default:
                return materialDynamicColors.highestSurface(dynamicScheme);
        }
    }
}
