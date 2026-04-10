package com.android.camera2.compat.theme.custom.mm.top;

import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.android.camera.fragment.manually.FragmentProPanel;
import com.google.android.material.color.utilities.DynamicScheme;
import com.google.android.material.color.utilities.MaterialDynamicColors;
import java.util.List;
import java.util.function.Function;
import o3.C3080c;
import o3.C3081d;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17432a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k1(Object obj, int i10) {
        this.f17432a = i10;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f17432a) {
            case 0:
                return TopConfigItemUtil.getPortraitRepairItemBuilder$lambda$302$lambda$300$lambda$299((O1.h) this.b, obj);
            case 1:
                return ((MaterialDynamicColors) this.b).lambda$primaryFixed$105((DynamicScheme) obj);
            case 2:
                return (Fragment) ((List) obj).get(((FragmentProPanel) this.b).e.getCurrentItem());
            case 3:
                C3081d c3081d = (C3081d) obj;
                C3080c c3080c = (C3080c) this.b;
                c3080c.getClass();
                c3081d.f27067h = o3.p.b;
                return Ae.b.h(c3081d, c3080c.f27055c);
            default:
                return Boolean.valueOf(((a4.b) obj).J6((MotionEvent) this.b));
        }
    }
}
