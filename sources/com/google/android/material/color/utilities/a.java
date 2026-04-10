package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17827a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ a(MaterialDynamicColors materialDynamicColors, int i10) {
        this.f17827a = i10;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10 = this.f17827a;
        MaterialDynamicColors materialDynamicColors = this.b;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i10) {
            case 0:
                return materialDynamicColors.lambda$onSecondary$72(dynamicScheme);
            case 1:
                return materialDynamicColors.lambda$onTertiaryContainer$90(dynamicScheme);
            default:
                return materialDynamicColors.lambda$onTertiary$84(dynamicScheme);
        }
    }
}
