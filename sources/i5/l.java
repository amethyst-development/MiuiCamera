package i5;

import A.C0594m2;
import android.animation.AnimatorSet;
import android.content.Context;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f22627a;
    public AnimatorSet b = new AnimatorSet();

    public l(Context context) {
        w wVar = new w(context);
        this.f22627a = wVar;
        wVar.f(-1);
        wVar.j(-1);
        wVar.e(255);
        wVar.i(255);
        wVar.l(1.0f, C3294f.b(1.33f), -1, 255);
        wVar.h();
    }

    public final void a(int i10) {
        C0594m2.k(i10, "setVisible: ", "CameraFocusEyeDrawable");
        this.f22627a.e = i10;
    }
}
