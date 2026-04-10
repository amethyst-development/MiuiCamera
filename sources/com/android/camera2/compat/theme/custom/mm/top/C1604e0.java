package com.android.camera2.compat.theme.custom.mm.top;

import android.view.MotionEvent;
import com.google.android.material.color.utilities.DynamicColor;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.Hct;
import java.util.function.Function;

/* JADX INFO: renamed from: com.android.camera2.compat.theme.custom.mm.top.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1604e0 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17392a;
    public final /* synthetic */ Object b;

    public /* synthetic */ C1604e0(Object obj, int i10) {
        this.f17392a = i10;
        this.b = obj;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.color.utilities.DynamicColor.a(com.google.android.material.color.utilities.Hct, com.google.android.material.color.utilities.DynamicScheme):java.lang.Double */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f17392a) {
            case 0:
                return TopConfigItemUtil.getConfigEquipStreetItemBuilder$lambda$133$lambda$132((lf.l) this.b, obj);
            case 1:
                return DynamicColor.lambda$fromArgb$1((Hct) this.b, (DynamicScheme) obj);
            default:
                ((a4.b) obj).D6((MotionEvent) this.b);
                return Boolean.TRUE;
        }
    }
}
