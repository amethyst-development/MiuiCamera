package d1;

import P5.C0998h;
import c1.AbstractC1412a;
import c1.o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import w7.C3594c;

/* JADX INFO: renamed from: d1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2192b extends AbstractC1412a {
    @Override // c1.AbstractC1412a, c1.AbstractC1415d, c1.m
    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public final int b(o oVar) {
        return (C3594c.f29863i || !C0998h.s1(oVar.d)) ? 0 : 37632;
    }

    @Override // c1.k
    @JacocoForceIgnore
    public final int getModuleId() {
        return 187;
    }
}
