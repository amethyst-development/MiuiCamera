package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17832a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ f(MaterialDynamicColors materialDynamicColors, int i10) {
        this.f17832a = i10;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10 = this.f17832a;
        MaterialDynamicColors materialDynamicColors = this.b;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i10) {
            case 0:
                return materialDynamicColors.lambda$onTertiaryContainer$89(dynamicScheme);
            case 1:
                return materialDynamicColors.lambda$onSecondaryFixedVariant$130(dynamicScheme);
            case 2:
                return materialDynamicColors.lambda$secondaryContainer$75(dynamicScheme);
            default:
                return materialDynamicColors.lambda$tertiaryFixedDim$136(dynamicScheme);
        }
    }
}
