package com.google.android.material.color.utilities;

import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17830a;
    public final /* synthetic */ MaterialDynamicColors b;

    public /* synthetic */ d(MaterialDynamicColors materialDynamicColors, int i10) {
        this.f17830a = i10;
        this.b = materialDynamicColors;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i10 = this.f17830a;
        MaterialDynamicColors materialDynamicColors = this.b;
        DynamicScheme dynamicScheme = (DynamicScheme) obj;
        switch (i10) {
            case 0:
                return materialDynamicColors.lambda$onSecondaryFixed$126(dynamicScheme);
            default:
                return materialDynamicColors.lambda$primary$54(dynamicScheme);
        }
    }
}
