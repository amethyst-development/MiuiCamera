package p2;

import android.view.View;
import com.android.camera2.compat.theme.MiThemeCompat;
import p2.d;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends d {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f27419V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f27420W;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f27421x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f27422y;

    public static class a extends d.a {
    }

    public final void c(View view, boolean z4, boolean z7) {
        int animResId = MiThemeCompat.getImpl().getOperationNewTopMenu().getAnimResId(z4, this.f27422y);
        MiThemeCompat.getImpl().getOperationNewTopMenu().updateTipNightLayout(view, z4, z7, this.f27420W, animResId);
        this.f27420W = animResId;
    }
}
