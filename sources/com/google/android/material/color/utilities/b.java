package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17828a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ b(MaterialDynamicColors materialDynamicColors, int i10) {
        this.f17828a = i10;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10 = this.f17828a;
        MaterialDynamicColors materialDynamicColors = this.b;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i10) {
            case 0:
                return materialDynamicColors.lambda$secondary$69(dynamicScheme);
            case 1:
                return materialDynamicColors.lambda$onSecondaryContainer$78(dynamicScheme);
            case 2:
                return materialDynamicColors.lambda$tertiary$81(dynamicScheme);
            case 3:
                return materialDynamicColors.lambda$onTertiaryFixed$140(dynamicScheme);
            default:
                return materialDynamicColors.lambda$onError$96(dynamicScheme);
        }
    }
}
