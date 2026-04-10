package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17835a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ i(MaterialDynamicColors materialDynamicColors, int i10) {
        this.f17835a = i10;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10 = this.f17835a;
        MaterialDynamicColors materialDynamicColors = this.b;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i10) {
            case 0:
                return materialDynamicColors.lambda$onPrimaryFixed$112(dynamicScheme);
            case 1:
                return materialDynamicColors.lambda$errorContainer$99(dynamicScheme);
            default:
                return materialDynamicColors.lambda$onPrimaryContainer$62(dynamicScheme);
        }
    }
}
