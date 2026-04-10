package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17836a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ j(MaterialDynamicColors materialDynamicColors, int i10) {
        this.f17836a = i10;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10 = this.f17836a;
        MaterialDynamicColors materialDynamicColors = this.b;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i10) {
            case 0:
                return materialDynamicColors.lambda$error$93(dynamicScheme);
            case 1:
                return materialDynamicColors.lambda$tertiaryFixed$133(dynamicScheme);
            case 2:
                return materialDynamicColors.lambda$onTertiaryFixedVariant$143(dynamicScheme);
            default:
                return materialDynamicColors.lambda$tertiaryContainer$87(dynamicScheme);
        }
    }
}
